const listRequests = new WeakSet();

document.addEventListener("htmx:beforeRequest", ({ detail }) => {
    if (detail.elt.matches("[data-page-link]")) {
        listRequests.add(detail.xhr);
    }
});

document.addEventListener("htmx:afterSettle", ({ detail }) => {
    if (detail.target.id !== "list-results") {
        return;
    }

    const results = document.getElementById("list-results");
    const count = results.querySelector("[data-list-count]");
    const announcement = document.getElementById("list-announcement");
    announcement.replaceChildren(document.createTextNode(count.textContent));

    if (listRequests.has(detail.xhr)) {
        results.focus();
    }
});
