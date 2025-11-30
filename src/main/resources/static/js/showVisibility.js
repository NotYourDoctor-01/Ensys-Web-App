const programSelect = document.getElementById("program");
const yearSelect = document.getElementById("year");
const semesterSelect = document.getElementById("semester");

const thirdYear = document.getElementById("3rd");
const fourthYear = document.getElementById("4th");
const midyear = document.getElementById("midyear");

midyear.hidden = false;

function updateVisibility() {
    const isMIT = programSelect.value === "MIT";
    const isITNS = programSelect.value === "BSIT-NS";
    const isITWMAD = programSelect.value === "BSIT-WMAD";
    const isCS = programSelect.value === "BSCS";
    const isFirstYear = yearSelect.value === "1";
    const isSecondYear = yearSelect.value === "2";
    const isThirdYear = yearSelect.value === "3";
    const isMidyear = semester.value === "Midyear";


    if (isMIT && isFirstYear) {
        midyear.hidden = false;
        thirdYear.hidden = true;
        fourthYear.hidden = true;
    } else if (isITNS || isITWMAD) {
        if (isSecondYear) {
            midyear.hidden = false;
        }
        else {
            midyear.hidden = true;

            if (isMidyear) {
                semester.value = "1";
            }
        }
    } else if (isCS && isThirdYear) {
        midyear.hidden = false;
    } else {
        midyear.hidden = true;
        fourthYear.hidden = false;
        thirdYear.hidden = false;

        if (isMidyear) {
            semester.value = "1";
        }
    }
}

programSelect.addEventListener("change", updateVisibility);
yearSelect.addEventListener("change", updateVisibility);

updateVisibility();