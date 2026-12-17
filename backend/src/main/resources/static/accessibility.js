const errorSummary = document.querySelector("[data-error-summary]");

if (errorSummary) {
    errorSummary.focus();
}

document.querySelectorAll(".skip-link, [data-error-summary] a[href^='#']").forEach((link) => {
    link.addEventListener("click", () => {
        document.getElementById(link.hash.slice(1))?.focus();
    });
});
