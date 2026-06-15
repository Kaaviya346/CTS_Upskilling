// ========== COMMUNITY PORTAL - MAIN JAVASCRIPT ==========
// All interactive features: image zoom, form validation, card quick-select, smooth scroll

document.addEventListener("DOMContentLoaded", () => {
    console.log("🎉 Community Portal loaded — clean, professional contact section");

    // ---- IMAGE ZOOM (double-click toggle) ----
    const allEventImages = document.querySelectorAll(".event-img");
    allEventImages.forEach(img => {
        img.style.transition = "transform 0.2s ease";
        img.ondblclick = (e) => {
            e.stopPropagation();
            if (img.style.transform === "scale(1.2)") {
                img.style.transform = "scale(1)";
            } else {
                img.style.transform = "scale(1.2)";
            }
            console.log(`🔍 Zoom toggled on event image`);
        };
    });

    // ---- FORM HANDLING with validation ----
    const form = document.getElementById("eventForm");
    const outputDiv = document.getElementById("output");

    // Helper: escape HTML to prevent XSS
    function escapeHtml(str) {
        if (!str) return '';
        return str.replace(/[&<>]/g, function(m) {
            if (m === '&') return '&amp;';
            if (m === '<') return '&lt;';
            if (m === '>') return '&gt;';
            return m;
        });
    }

    function showConfirmationMessage(name, eventOption) {
        outputDiv.innerHTML = `✅ <strong>Registration successful!</strong><br>🙌 Thanks ${escapeHtml(name)}, you're registered for <strong>${escapeHtml(eventOption)}</strong>.<br>📩 A confirmation email has been sent (demo).`;
        outputDiv.style.background = "#e6f7e6";
        outputDiv.style.borderLeft = "4px solid #2e7d32";
        outputDiv.style.color = "#14532d";
    }

    function showErrorMessage(msg) {
        outputDiv.innerHTML = `⚠️ ${escapeHtml(msg)}`;
        outputDiv.style.background = "#ffe6e6";
        outputDiv.style.borderLeft = "4px solid #d32f2f";
        outputDiv.style.color = "#b91c1c";
    }

    function showInfoMessage(msg) {
        outputDiv.innerHTML = `${escapeHtml(msg)}`;
        outputDiv.style.background = "#fef9e6";
        outputDiv.style.borderLeft = "4px solid #f97316";
        outputDiv.style.color = "#7c2d12";
    }

    form.addEventListener("submit", function (e) {
        e.preventDefault();
        const nameInput = document.getElementById("regName");
        const emailInput = document.getElementById("regEmail");
        const eventSelect = document.getElementById("eventType");
        
        const name = nameInput.value.trim();
        const email = emailInput.value.trim();
        const selectedEvent = eventSelect.value;

        if (name === "") {
            showErrorMessage("Please enter your full name.");
            nameInput.focus();
            return;
        }
        if (email === "") {
            showErrorMessage("Email address is required.");
            emailInput.focus();
            return;
        }
        const emailPattern = /^[^\s@]+@([^\s@.,]+\.)+[^\s@.,]{2,}$/;
        if (!emailPattern.test(email)) {
            showErrorMessage("Please enter a valid email address (e.g., name@domain.com).");
            emailInput.focus();
            return;
        }

        showConfirmationMessage(name, selectedEvent);
        console.log(`🎫 Registration: ${name}, ${email}, Event: ${selectedEvent}`);
        outputDiv.scrollIntoView({ behavior: "smooth", block: "nearest" });
    });

    // ---- REAL-TIME FEEDBACK: textarea key logging ----
    const textareaElem = document.querySelector("#regMessage");
    if (textareaElem) {
        textareaElem.addEventListener("keydown", () => {
            console.log("✏️ User typing in message field...");
        });
    }

    // ---- EVENT SELECT CHANGE logging ----
    const eventTypeSelect = document.getElementById("eventType");
    if (eventTypeSelect) {
        eventTypeSelect.addEventListener("change", function () {
            console.log(`🎧 Event selected: ${this.value}`);
        });
    }

    // ---- EVENT CARD CLICK: quick-select for registration dropdown ----
    const cards = document.querySelectorAll(".eventCard");
    cards.forEach(card => {
        card.addEventListener("click", (e) => {
            // Avoid conflict when double-clicking image for zoom
            if (e.target.tagName === "IMG") return;
            const eventAttr = card.getAttribute("data-event");
            const selectElem = document.getElementById("eventType");
            if (selectElem && eventAttr) {
                if (eventAttr === "music") selectElem.value = "Music Night";
                else if (eventAttr === "tech") selectElem.value = "Tech Workshop";
                else if (eventAttr === "food") selectElem.value = "Food Festival";
                
                // Visual feedback on select
                selectElem.style.backgroundColor = "#fff3e0";
                setTimeout(() => { selectElem.style.backgroundColor = ""; }, 400);
                
                showInfoMessage(`🎯 "${selectElem.options[selectElem.selectedIndex].text}" selected — fill your details above.`);
                console.log(`Quick-select: event card ${eventAttr} updated registration dropdown`);
                // Smooth scroll to register section
                document.getElementById("register").scrollIntoView({ behavior: "smooth" });
            }
        });
    });

    // ---- SMOOTH SCROLL FOR NAVIGATION LINKS (prevent default jump) ----
    const allNavLinks = document.querySelectorAll(".nav-links a");
    allNavLinks.forEach(link => {
        link.addEventListener("click", function(event) {
            const targetId = this.getAttribute("href");
            if (targetId && targetId !== "#") {
                const targetElement = document.querySelector(targetId);
                if (targetElement) {
                    event.preventDefault();
                    targetElement.scrollIntoView({ behavior: "smooth", block: "start" });
                    console.log(`Navigating to ${targetId}`);
                }
            }
        });
    });

    // ---- DYNAMIC YEAR IN FOOTER ----
    const footerPara = document.querySelector(".footer-note p");
    if (footerPara) {
        const year = new Date().getFullYear();
        footerPara.innerHTML = footerPara.innerHTML.replace("2025", year);
    }
    
    // ---- SET PLACEHOLDER HINTS if empty ----
    const nameField = document.getElementById("regName");
    if (nameField && !nameField.value) nameField.placeholder = "e.g., Alex Johnson";
    const emailField = document.getElementById("regEmail");
    if (emailField) emailField.placeholder = "hello@example.com";
    
    // ---- INITIAL FRIENDLY MESSAGE (if output is empty) ----
    if (outputDiv.innerHTML === "") {
        outputDiv.style.background = "#eef2ff";
        outputDiv.innerHTML = "✨ Fill the form and register for an event!";
        outputDiv.style.borderLeft = "none";
    }
    
    console.log("✨ Professional contact grid ready — clean, card-based layout, all features active");
});