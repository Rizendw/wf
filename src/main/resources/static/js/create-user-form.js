// Global user data
const userData = {
  password: "",
  resumeUrl: "",
  linkedin: "",
  portfolio: "",
  fullName: "",
  email: "",
  phone: "",
  location: "",
  headline: "",
  bio: "",
  roles: [],
  experience: "",
  workType: "",
  stage: "",
  industry: [],
  benefits: []
};

let currentStep = 1;

// ---------------- Step Navigation ----------------
function goToStep(step) {
  const target = Math.max(1, Math.min(6, Number(step) || 1));

  // Hide all sections, show current
  document.querySelectorAll(".section").forEach(s => s.classList.remove("active"));
  const sectionEl = document.getElementById(`section-${target}`);
  if (sectionEl) sectionEl.classList.add("active");

  updateStepper(target);
  currentStep = target;
  window.scrollTo({ top: 0, behavior: "smooth" });
}

function updateStepper(activeStep) {
  const steps = Array.from(document.querySelectorAll(".stepper .step"));
  steps.forEach((el, idx) => {
    const num = idx + 1;
    el.classList.remove("active", "completed");
    el.setAttribute("aria-current", "false");

    if (num < activeStep) {
      el.classList.add("completed");
    } else if (num === activeStep && num !== 6) {
      el.classList.add("active");
      el.setAttribute("aria-current", "step");
    }
  });
}

// ---------------- DOM Loaded ----------------
 document.addEventListener("DOMContentLoaded", async() => {
  goToStep(1);

  // ---------- Step 1: Password ----------
  const verifyBtn = document.getElementById("verifyBtn");
  const passwordInput = document.getElementById("verificationCode");

  verifyBtn.addEventListener("click", () => {
    const password = passwordInput.value.trim();
    if (!password) return alert("Please enter a password");
    userData.password = password;
    goToStep(2);
  });

  // ---------- Step 2: Profile ----------
  const profileForm = document.getElementById("profileForm");
  profileForm.addEventListener("submit", (e) => {
    e.preventDefault();
    const formData = new FormData(profileForm);
    userData.fullName = formData.get("fullName");
    userData.email = formData.get("email");
    userData.phone = formData.get("phone");
    userData.location = formData.get("location");
    userData.headline = formData.get("headline");
    userData.bio = formData.get("bio");
    goToStep(3);
  });

  // ---------- Step 3: Preferences ----------
  const preferencesForm = document.getElementById("preferencesForm");
  preferencesForm.addEventListener("submit", (e) => {
    e.preventDefault();
    const formData = new FormData(preferencesForm);
    userData.roles = formData.getAll("roles");
    userData.experience = formData.get("experience");
    userData.workType = formData.get("workType");
    goToStep(4);
  });

  // ---------- Step 4: Culture ----------
  const cultureForm = document.getElementById("cultureForm");
  cultureForm.addEventListener("submit", (e) => {
    e.preventDefault();
    const formData = new FormData(cultureForm);
    userData.stage = formData.get("stage");
    userData.industry = formData.getAll("industry");
    userData.benefits = formData.getAll("benefits");
    goToStep(5);
  });

  // ---------- Step 5: Resume ----------
  const resumeForm = document.getElementById("resumeForm");
  const uploadArea = document.getElementById("uploadArea");
  const fileInput = document.getElementById("resumeFile");

  const titleEl = uploadArea.querySelector(".upload-title");
  const subtitleEl = uploadArea.querySelector(".upload-subtitle");
  const hintEl = uploadArea.querySelector(".upload-hint");

  // Click triggers file input
  uploadArea.addEventListener("click", (e) => {
    fileInput.click();
  });

  // File selected
  fileInput.addEventListener("change", () => {
    const file = fileInput.files[0];
    var resume1=null;
    if (file) {
      resume1 = file;
      titleEl.textContent = `✅ ${file.name}`;
      subtitleEl.textContent = "File selected successfully";
      hintEl.textContent = "Click here to choose another file";
      uploadArea.classList.add("file-selected");
    } else {
      resume1 = null;
      titleEl.textContent = "Drag and drop your file here";
      subtitleEl.textContent = "or click to browse";
      hintEl.textContent = "PDF, DOC, DOCX (Max 5MB)";
      uploadArea.classList.remove("file-selected");
    }
  });

  // Submit Step 5
  resumeForm.addEventListener("submit", async(e) => {
    e.preventDefault();
    const formData = new FormData(resumeForm);
    userData.linkedin = formData.get("linkedin");
    userData.portfolio = formData.get("portfolio");

    const resumeInput = document.getElementById("resumeFile");
    if (!resumeInput.files || resumeInput.files.length === 0) {
      alert("Add the resume")
      goToStep(5);
      return;
    }

    await updateResumeUrl();

    // ---------- Final Object ----------
    console.log("Final User Data:", userData);
    const response = await fetch("/api/profile/save", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(userData)
    });

    if (!response.ok) throw new Error("Resume upload failed");
    else console.log("data saved successfully");

    // Move to done
    goToStep(6);
  });

  // ---------- Back Buttons ----------
  document.querySelectorAll(".btn-secondary").forEach(btn => {
    btn.addEventListener("click", () => {
      const prev = btn.dataset.prev;
      if (prev) goToStep(prev);
    });
  });
});

async function updateResumeUrl() {
  console.log("Uploading resume...");

  // Get the file input element
  const resumeInput = document.getElementById("resumeFile");
  const resumeFile = resumeInput?.files?.[0];

  if (!resumeFile) {
    alert("Please select a resume file before uploading.");
    return;
  }

  try {
    const formData = new FormData();
    formData.append("resume", resumeFile);

    const response = await fetch("/api/resume/upload", {
      method: "POST",
      body: formData
    });

    if (!response.ok) throw new Error("Resume upload failed");

    const data = await response.json();

    if (data.url) {
      const match = data.url.match(/secureUrl=(https:\/\/[^,]+)/);
        if (match && match[1]) {
          userData.resumeUrl = match[1];
          console.log("✅ Extracted resume URL:", userData.resumeUrl);
          }
      console.log("Url does not find");
    } else {
      alert("Upload succeeded but no URL returned from server.");
    }
  } catch (err) {
    console.error("Resume upload error:", err);
    alert("Resume upload failed. Please try again.");
  }


}
