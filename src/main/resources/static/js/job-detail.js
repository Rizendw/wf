/* --------- helpers --------- */
const $ = (sel) => document.querySelector(sel);
const $$ = (sel) => Array.from(document.querySelectorAll(sel));

function lastPathSegment() {
  // expects /jobs/{id}
  const parts = window.location.pathname.split("/").filter(Boolean);
  return parts[parts.length - 1];
}

function formatSalary(currency, min, max) {
  try {
    const fmt = new Intl.NumberFormat(undefined, { style: "currency", currency });
    const a = min != null ? fmt.format(min) : "";
    const b = max != null ? fmt.format(max) : "";
    return a && b ? `${a} - ${b}` : (a || b || "—");
  } catch {
    // fallback
    return `${currency || ""} ${min ?? ""}${max ? " - " + max : ""}`.trim();
  }
}

function setLogo(logoUrl) {
  const box = $("#companyLogo");
  if (logoUrl) {
    const img = new Image();
    img.alt = "Company logo";
    img.src = logoUrl;
    box.textContent = "";
    box.appendChild(img);
  }
}

function chips(container, items, mapFn) {
  container.innerHTML = "";
  if (!items || items.length === 0) {
    const s = document.createElement("span");
    s.className = "muted";
    s.textContent = "No skills specified.";
    container.appendChild(s);
    return;
  }
  items.forEach((it) => {
    const span = document.createElement("span");
    span.className = "chip";
    span.textContent = mapFn ? mapFn(it) : String(it);
    container.appendChild(span);
  });
}

function brify(text) {
  if (!text) return "";
  return text.replace(/\n/g, "<br/>");
}

/* --------- main render --------- */
async function loadAndRender() {
  const jobId = lastPathSegment();
  const apiUrl = `/api/jobs/${jobId}`;

  let data;
  try {
    const r = await fetch(apiUrl, { credentials: "same-origin" });
    const text = await r.text();
    console.log("Raw response:", text);
    if (!r.ok) throw new Error(`GET ${apiUrl} -> ${r.status}`);
    data = JSON.parse(text)
  } catch (e) {
    // Developer-friendly fallback for local testing
    console.warn("Falling back to mock data:", e.message);
    data = {
      profileComplete: false,
      missingSkills: true,
      missingResume: false,
      missingExperience: false,
      job: {
        id: Number(jobId) || 1,
        jobTitle: "Engineering Manager, Infrastructure",
        jobDescription:
          "Lead and grow an infrastructure team.\nOwn reliability, scale, and developer productivity.",
        jobPositionType: "Full Time",
        primaryRole: "Engineering Manager",
        workExperience: 6.0,
        isRelocationAllowed: true,
        relocationAssistance: false,
        offerVisaSponsorship: false,
        remotePolicy: "Remote (Everywhere) or Onsite",
        allowAnyLocation: true,
        preferredLocation: "London",
        remoteCulture: true,
        timeZone: "Europe/London",
        startCollaborationTime: "09:00",
        endCollaborationTime: "17:00",
        currency: "GBP",
        minSalaryRange: 115000,
        maxSalaryRange: 135000,
        minEquity: 0.0,
        maxEquity: 0.0,
        primaryRecruitingContact: "Alice Lloyd",
        companySize: "100-250",
        company: { companyName: "Permutive", logoUrl: "" },
        skills: [{ name: "Kubernetes" }, { name: "AWS" }, { name: "Terraform" }],
        location: { city: "London" }
      }
    };
  }

  const { job, profileComplete, missingSkills, missingResume, missingExperience } = data;

  // Title + company
  document.title = `${job.company?.companyName ?? "Company"} — ${job.jobTitle ?? "Job"}`;
  $("#companyName").textContent = job.company?.companyName ?? "Company";
  $("#applyCompanyName").textContent = job.company?.companyName ?? "Company";
  setLogo(job.company?.logoUrl);

  // Job title + meta
  $("#jobTitle").textContent = job.jobTitle ?? "Job Title";
  const salary = formatSalary(job.currency, job.minSalaryRange, job.maxSalaryRange);
  const remote = job.remotePolicy ?? "Remote";
  const loc = job.location?.city ?? "—";
  const type = job.jobPositionType ?? "—";
  $("#metaLine").textContent = `${salary} | ${remote} | ${loc} | ${type}`;

  // Summary grid
  $("#jobLocation").textContent = loc;
  $("#remotePolicy").textContent = remote;
  $("#hiresRemotelyIn").textContent = job.allowAnyLocation ? "Everywhere" : (job.preferredLocation || "—");
  $("#visa").textContent = job.offerVisaSponsorship ? "Available" : "Not Available";
  $("#relocation").textContent = job.isRelocationAllowed ? "Allowed" : "Not allowed";
  $("#relocationAssist").hidden = !job.relocationAssistance;
  $("#hiringContact").textContent = job.primaryRecruitingContact || "Hiring Team";

  // Description
  $("#jobDescription").innerHTML = brify(job.jobDescription || "");

  // Skills
  const skillsArr = (job.skills || []).map(s => s.name ?? s);
  chips($("#skillsChips"), skillsArr);

  // Profile alert + disable form
  const alertBox = $("#profileAlert");
  const missingList = $("#missingList");
  if (!profileComplete) {
    alertBox.hidden = false;
    missingList.innerHTML = "";
    if (missingSkills) addLI("Skills");
    if (missingResume) addLI("Resume");
    if (missingExperience) addLI("Experience");
    if (!missingSkills && !missingResume && !missingExperience) addLI("Required profile fields");
    disableForm(true);
  } else {
    alertBox.hidden = true;
    disableForm(false);
  }

  function addLI(text){
    const li = document.createElement("li");
    li.textContent = text;
    missingList.appendChild(li);
  }

  function disableForm(disabled){
    const form = $("#applyForm");
    $$("#applyForm input, #applyForm select, #applyForm textarea, #applyForm button")
      .forEach(el => el.disabled = disabled);
    if (disabled) $("#applyBtn").textContent = "Apply now";
  }

  // Scroll to apply
  $("#scrollToApply").addEventListener("click", (e) => {
    e.preventDefault();
    document.getElementById("apply-card").scrollIntoView({ behavior: "smooth" });
  });

  // Share (simple copy link)
  $("#shareBtn").addEventListener("click", async () => {
    try {
      await navigator.clipboard.writeText(location.href);
      alert("Link copied!");
    } catch { alert("Copy failed. You can copy the URL from the address bar."); }
  });

  // Form submit
  $("#applyForm").addEventListener("submit", async (e) => {
    e.preventDefault();
    const btn = $("#applyBtn");
    btn.disabled = true; btn.textContent = "Submitting…";

    const fd = new FormData(e.currentTarget);
    fd.append("jobId", job.id);

    try {
      const res = await fetch(`/jobs/${job.id}/apply`, { method: "POST", body: fd, credentials: "same-origin" });
      if (!res.ok) throw new Error(await res.text() || "Failed to apply");
      btn.textContent = "Applied ✓";
    } catch (err) {
      btn.disabled = false; btn.textContent = "Apply now";
      alert(err.message || "Something went wrong.");
    }
  });
}

document.addEventListener("DOMContentLoaded", loadAndRender);
