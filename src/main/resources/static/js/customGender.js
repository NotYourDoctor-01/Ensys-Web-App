const genderSelect = document.getElementById("selectGender");
const customGender = document.getElementById("customGender");

genderSelect.addEventListener("change", () => {
    if (genderSelect.value === "Other") {
        customGender.style.display = "inline-block";
        customGender.required = true;
    } else {
        customGender.style.display = "none";
        customGender.required = false;
        customGender.value = "";
    }
});