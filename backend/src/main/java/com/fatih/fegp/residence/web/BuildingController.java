package com.fatih.fegp.residence.web;

import com.fatih.fegp.residence.application.BuildingService;
import com.fatih.fegp.residence.domain.BuildingCategory;
import com.fatih.fegp.residence.domain.BuildingErrors;
import com.fatih.fegp.common.error.domain.DomainException;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/buildings")
public class BuildingController {
    private final BuildingService buildingService;

    public BuildingController(BuildingService buildingService) {
        this.buildingService = buildingService;
    }

    @ModelAttribute("categories")
    public BuildingCategory[] categories() {
        return BuildingCategory.values();
    }

    @GetMapping
    public String index(@RequestParam(defaultValue = "0") int page,
                        @RequestParam(defaultValue = "10") int limit,
                        @RequestParam(name = "q", defaultValue = "") String query,
                        @RequestHeader(name = "HX-Request", defaultValue = "false") boolean partial,
                        HttpServletResponse response, Model model) {
        int pageSize = Math.min(Math.max(1, limit), 50);
        int pageNumber = Math.max(0, page);
        String term = query.strip();
        var results = term.isEmpty() ? buildingService.all(pageNumber, pageSize)
                : buildingService.search(term, pageNumber, pageSize);
        if (results.getTotalPages() > 0 && pageNumber >= results.getTotalPages()) {
            int lastPage = results.getTotalPages() - 1;
            results = term.isEmpty() ? buildingService.all(lastPage, pageSize)
                    : buildingService.search(term, lastPage, pageSize);
        }

        response.addHeader(HttpHeaders.VARY, "HX-Request");
        model.addAttribute("resultsPage", results);
        model.addAttribute("query", term);
        model.addAttribute("listPath", "/buildings");
        return partial ? "buildings/index :: results" : "buildings/index";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("form", new BuildingForm());
        return "buildings/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("form") BuildingForm form, BindingResult binding,
                         RedirectAttributes redirect) {
        if (form.getId() == null || form.getId().isBlank() || form.getId().trim().length() > 10) {
            binding.rejectValue("id", "building.id.invalid");
        }
        if (binding.hasErrors()) {
            return "buildings/form";
        }
        try {
            var building = buildingService.create(form.toData());
            redirect.addAttribute("id", building.id());
            redirect.addFlashAttribute("successMessage", "building.created");
            return "redirect:/buildings/{id}";
        } catch (DomainException exception) {
            if (BuildingErrors.BUILDING_ALREADY_EXISTS.equals(exception.getCode())) {
                binding.rejectValue("id", exception.getCode(), exception.getMessage());
            } else {
                binding.reject(exception.getCode(), exception.getMessage());
            }
            return "buildings/form";
        }
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable String id, Model model) {
        model.addAttribute("building", buildingService.find(id));
        return "buildings/detail";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable String id, Model model) {
        var building = buildingService.find(id);
        model.addAttribute("buildingId", building.id());
        model.addAttribute("form", BuildingForm.from(building));
        return "buildings/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable String id, @Valid @ModelAttribute("form") BuildingForm form,
                         BindingResult binding, Model model, RedirectAttributes redirect) {
        model.addAttribute("buildingId", id);
        if (binding.hasErrors()) {
            return "buildings/form";
        }
        try {
            buildingService.update(id, form.toData());
            redirect.addAttribute("id", id);
            redirect.addFlashAttribute("successMessage", "building.updated");
            return "redirect:/buildings/{id}";
        } catch (DomainException exception) {
            binding.reject(exception.getCode(), exception.getMessage());
            return "buildings/form";
        }
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id, RedirectAttributes redirect) {
        try {
            buildingService.delete(id);
            redirect.addFlashAttribute("successMessage", "building.deleted");
            return "redirect:/buildings";
        } catch (DomainException exception) {
            redirect.addAttribute("id", id);
            redirect.addFlashAttribute("errorMessage", exception.getCode());
            return "redirect:/buildings/{id}";
        }
    }

    //@ExceptionHandler(ResourceNotFoundException.class)
    public ModelAndView handleNotFound() {
        return new ModelAndView("buildings/not-found", HttpStatus.NOT_FOUND);
    }
}
