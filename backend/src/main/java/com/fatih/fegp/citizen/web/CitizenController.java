package com.fatih.fegp.citizen.web;

import com.fatih.fegp.citizen.application.CitizenService;
import com.fatih.fegp.citizen.domain.Citizen;
import com.fatih.fegp.common.error.domain.DomainException;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/citizens")
public class CitizenController {
    private final CitizenService citizenService;

    public CitizenController(CitizenService citizenService) {
        this.citizenService = citizenService;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "") String query,
                       @RequestParam(defaultValue = "1") int page,
                       @RequestParam(defaultValue = "10") int size,
                       Model model) {
        int safePage = Math.max(0, page - 1);
        int safeSize = Math.min(Math.max(1, size), 100);
        query = query.trim();
        Page<Citizen> citizens;
        if (query.isEmpty()){
            citizens = citizenService.all(safePage, safeSize);
        } else {
            citizens = citizenService.search(query, safePage, safeSize);
        }
        model.addAttribute("citizens", citizens.map(CitizenResponseDto::from));
        model.addAttribute("query", query);
        model.addAttribute("size", safeSize);
        model.addAttribute("page", safePage + 1);
        return "citizens/index";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        if (!model.containsAttribute("form")) {
            model.addAttribute("form", new CitizenForm());
        }
        return "citizens/create";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("form") CitizenForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        try {
            if (bindingResult.hasErrors()) {
                return "citizens/create";
            }
            Citizen created = citizenService.insert(
                    form.getId(),
                    form.getFirstName(),
                    form.getLastName(),
                    form.getBirthDate(),
                    form.getStatus()
            );
            redirectAttributes.addFlashAttribute("successMessage", "Vatandaş kaydı oluşturuldu.");
            return "redirect:/citizens/" + created.getId();
        } catch (DomainException e) {
            bindingResult.reject(e.getCode(), e.getMessage());
            return "citizens/create";
        }
    }

    @GetMapping("/{id}")
    public String show(@PathVariable String id, Model model) {
        Citizen citizen = citizenService.findByCitizenId(id);
        model.addAttribute("citizen", CitizenResponseDto.from(citizen));
        if (!model.containsAttribute("form")) {
            model.addAttribute("form", CitizenForm.from(CitizenResponseDto.from(citizen)));
        }
        return "citizens/show";
    }

    @PostMapping("/{id}/update")
    public String update(@PathVariable String id,
                         @Valid @ModelAttribute("form") CitizenForm form,
                         BindingResult bindingResult,
                         Model model,
                         HttpServletResponse response,
                         RedirectAttributes redirectAttributes) {

        CitizenResponseDto citizenResponseDto = CitizenResponseDto.from(citizenService.findByCitizenId(id));

        if (bindingResult.hasErrors()) {
            model.addAttribute("citizen", citizenResponseDto);
            return "citizens/" + id;
        }

        try {
            citizenService.update(
                    id,
                    form.getFirstName(),
                    form.getLastName(),
                    form.getBirthDate(),
                    form.getStatus()
            );
            redirectAttributes.addFlashAttribute("successMessage", "Bilgiler güncellendi.");
            response.setHeader("HX-Redirect", "/citizens/" + id);
            return "redirect:/citizens/" + id;
        } catch (DomainException e) {
            bindingResult.reject(e.getCode(), e.getMessage());
            model.addAttribute("citizen", citizenResponseDto);
            return "citizens/" + id;
        }
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id,
                         HttpServletResponse response,
                         RedirectAttributes redirectAttributes) {
        citizenService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Kayıt silindi.");
        response.setHeader("HX-Redirect", "/citizens");
        return "redirect:/citizens";
    }

    @PostMapping("/{id}/activate")
    public String activate(@PathVariable String id,
                           HttpServletResponse response,
                           RedirectAttributes redirectAttributes) {
        citizenService.activate(id);
        redirectAttributes.addFlashAttribute("successMessage", "Kayıt aktifleştirildi.");
        response.setHeader("HX-Redirect", "/citizens/show");
        return "redirect:/citizens/" + id;
    }

    @PostMapping("/{id}/suspend")
    public String suspend(@PathVariable String id,
                         HttpServletResponse response,
                         RedirectAttributes redirectAttributes) {
        citizenService.suspend(id);
        redirectAttributes.addFlashAttribute("successMessage", "Kayıt pasifleştirildi.");
        response.setHeader("HX-Redirect", "/citizens/show");
        return "redirect:/citizens/" + id;
    }

    @PostMapping("/{id}/markAsDead")
    public String markAsDead(@PathVariable String id,
                           HttpServletResponse response,
                           RedirectAttributes redirectAttributes) {
        citizenService.markAsDead(id);
        redirectAttributes.addFlashAttribute("successMessage", "Kayıt ölü olarak işaretlendi.");
        response.setHeader("HX-Redirect", "/citizens/show");
        return "redirect:/citizens/" + id;
    }
}
