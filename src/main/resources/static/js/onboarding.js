// Debounce function
function debounce(func, delay) {
  let timeoutId;
  return function (...args) {
    clearTimeout(timeoutId);
    timeoutId = setTimeout(() => func.apply(this, args), delay);
  };
}

async function searchCompanies(query) {
  const response = await fetch(`http://localhost:8080/api/companies/search?query=${encodeURIComponent(query)}`);
  console.log('Search response:', response);
  if (!response.ok) throw new Error('Search failed');
  return await response.json();
}

// Create or get dropdown
function getDropdown() {
  let dropdown = document.querySelector('.search-dropdown');
  if (!dropdown) {
    dropdown = document.createElement('ul');
    dropdown.className = 'search-dropdown';
    document.querySelector('.search-box').appendChild(dropdown);
  }
  return dropdown;
}

// Update dropdown with results
function updateDropdown(results, query) {
  const dropdown = getDropdown();
  dropdown.innerHTML = '';

  // Show "Create new company" only if user typed something
  const showCreateOption = query.length > 0;

  // Add company results
  results.forEach((company) => {
    const li = document.createElement('li');
    li.className = 'dropdown-item company-card';
    li.innerHTML = `
      <img style="width:48px" src="${company.logoUrl}" alt="${company.companyName}" class="dropdown-logo" />
      <span>${company.companyName}</span>
    `;
    li.addEventListener('click', () => selectCompany(company));
    dropdown.appendChild(li);
  });

  // Add "Create new company" option at the end if query exists
  if (showCreateOption) {
    const createLi = document.createElement('li');
    createLi.className = 'dropdown-item create-new company-card';
    createLi.innerHTML = `
      <span>Create new company "${query}"</span>
    `;
    createLi.addEventListener('click', () => createNewCompany(query));
    dropdown.appendChild(createLi);
  }

  // Show dropdown only if there are results or query is non-empty
  dropdown.style.display = results.length > 0 || showCreateOption ? 'block' : 'none';
}

// Select existing company
function selectCompany(company) {
  document.getElementById('companySearchInput').value = company.companyName;
  document.getElementById('companyName').textContent = company.companyName;
  document.getElementById('companyLogo').src = company.logoUrl;
  document.getElementById('companyUrl').href = company.url;
  document.getElementById('companyUrl').textContent = company.url;

  getDropdown().style.display = 'none';
  goToStep(2);
}

// Create new company
function createNewCompany(companyName) {
  document.getElementById('newCompanyName').value = companyName;
  getDropdown().style.display = 'none';
  goToStep(3);
}

// Handle search input
const handleSearchInput = debounce(async function(e) {
  const query = e.target.value.trim();

  if (query.length === 0) {
    updateDropdown([], '');
    return;
  }

  try {
    const results = await searchCompanies(query);
    updateDropdown(results, query);
  } catch (error) {
    console.error('Search error:', error);
  }
}, 300);

// Navigate to step
function goToStep(stepNumber) {
  document.querySelectorAll('.step-content').forEach(step => {
    step.classList.remove('active');
  });

  document.getElementById(`step${stepNumber}`).classList.add('active');
  updateSidebarNav(stepNumber);
  window.scrollTo(0, 0);
}

// Update sidebar navigation
function updateSidebarNav(currentStep) {
  document.querySelectorAll('.nav-step').forEach((nav, index) => {
    const bullet = nav.querySelector('.step-bullet');

    if (index + 2 <= currentStep) {
      nav.classList.add('active');
      bullet.classList.add('filled');
    } else {
      nav.classList.remove('active');
      bullet.classList.remove('filled');
    }
  });
}

// Handle Step 2 submission
function handleStep2(event) {
  event.preventDefault();
  const roles = Array.from(document.querySelectorAll('input[name="roles"]:checked')).map(cb => cb.value);
  const funding = document.querySelector('input[name="funding"]:checked').value;

  console.log('Roles:', roles, 'Funding:', funding);
  alert('Moving to next step: Invite your team');
  window.location.href = "/onboarding/invite";
}

// Update character count
function updateCharCount(input) {
  const remaining = input.maxLength - input.value.length;
  document.getElementById('charCount').textContent = remaining;
}

// Photo upload preview
document.addEventListener('DOMContentLoaded', () => {
  const searchInput = document.getElementById('companySearchInput');
  searchInput.addEventListener('input', handleSearchInput);

  // Close dropdown when clicking outside
  document.addEventListener('click', (e) => {
    if (!e.target.closest('.search-box')) {
      const dropdown = document.querySelector('.search-dropdown');
      if (dropdown) dropdown.style.display = 'none';
    }
  });

  // Photo upload preview
  document.getElementById('photoUpload')?.addEventListener('change', function(e) {
    const file = e.target.files[0];
    if (file) {
      const reader = new FileReader();
      reader.onload = function(e) {
        document.querySelector('.avatar-placeholder').innerHTML =
          `<img src="${e.target.result}" style="width: 100%; height: 100%; object-fit: cover; border-radius: 50%;" alt="Avatar" />`;
      };
      reader.readAsDataURL(file);
    }
  });

  goToStep(1);
});

function getLocationDropdown() {
  let dropdown = document.querySelector('.location-dropdown');
  if (!dropdown) {
    dropdown = document.createElement('ul');
    dropdown.className = 'location-dropdown';
    const container = document.querySelector('input[name="location"]').parentElement;
    container.appendChild(dropdown);
  }
  return dropdown;
}

// Handle location input typing (debounced)
const handleLocationInput = debounce(async function(e) {
  const query = e.target.value.trim();
  const dropdown = getLocationDropdown();
  dropdown.innerHTML = '';
  dropdown.style.display = 'none';

  if (query.length < 2) return;

  try {
    const response = await fetch(`https://nominatim.openstreetmap.org/search?format=json&q=${encodeURIComponent(query)}&addressdetails=1&limit=5`);

    const results = await response.json();

    if (results.length > 0) {
      results.forEach(item => {
        const li = document.createElement('li');
        li.className = 'dropdown-item';
        li.textContent = item.display_name;
        li.addEventListener('click', () => selectLocation(item));
        dropdown.appendChild(li);
      });
      dropdown.style.display = 'block';
    }
  } catch (err) {
    console.error('Location search error:', err);
  }
}, 300);

// When a user selects a location suggestion
function selectLocation(item) {
  const input = document.querySelector('input[name="location"]');
  input.value = item.display_name;
  input.dataset.city = item.address.city || item.address.town || item.address.village || '';
  input.dataset.state = item.address.state || '';
  input.dataset.country = item.address.country || '';
  getLocationDropdown().style.display = 'none';
}

// Close dropdown when clicking outside
document.addEventListener('click', (e) => {
  if (!e.target.closest('.search-box-simple')) {
    const dropdown = document.querySelector('.location-dropdown');
    if (dropdown) dropdown.style.display = 'none';
  }
});

//when the upload input changes, update the hint text
document.getElementById('logoUpload').addEventListener('change', function(e) {
  const file = e.target.files[0];
  let temp = document.getElementsByClassName('upload-hint')[0];
  if (file) {
    temp.textContent = `Selected file: ${file.name}`;
  } else {
    temp.textContent = 'No file selected';
  }
});

document.getElementById('photoUpload').addEventListener('change', function(e) {
  const file = e.target.files[0];
  let temp = document.getElementsByClassName('temp')[0];
  if (file) {
    temp.textContent = `Selected file: ${file.name}`;
  } else {
    temp.textContent = 'No file selected';
  }
});

// Attach listener to location input
document.addEventListener('DOMContentLoaded', () => {
  const locationInput = document.querySelector('input[name="location"]');
  if (locationInput) {
    locationInput.addEventListener('input', handleLocationInput);
  }
});

async function handleStep3(event) {
  event.preventDefault();
  const form = event.target;
  const formData = new FormData(form);

  // ===== Handle Logo Upload (similar to toastui addImageBlobHook) =====
  const input = document.getElementById('logoUpload');
  const file = input?.files?.[0];

  if (file) {
    try {
      const logoData = new FormData();
      logoData.append('image', file);

      const response = await fetch('/api/images/upload', {
        method: 'POST',
        body: logoData
      });

      if (!response.ok) throw new Error('Logo upload failed');

      const data = await response.json();

      if (data.url) {
        // Save uploaded image URL in form
        formData.append('logoUrl', data.url);
      } else {
        alert('Upload succeeded but no URL returned from server.');
      }
    } catch (err) {
      console.error('Logo upload error:', err);
      alert('Logo upload failed. Please try again.');
    }
  }

    const photoInput = document.getElementById('photoUpload');
    const photoFile = photoInput?.files?.[0];

    if (photoFile) {
      try {
        const photoData = new FormData();
        photoData.append('image', photoFile);

        const response = await fetch('/api/images/upload', {
          method: 'POST',
          body: photoData
        });

        if (!response.ok) throw new Error('Photo upload failed');
        const data = await response.json();

        if (data.url) {
          formData.append('profileUrl', data.url);
        } else {
          alert('Upload succeeded but no photo URL returned.');
        }
      } catch (err) {
        console.error('Photo upload error:', err);
        alert('Photo upload failed. Please try again.');
      }
    }

  // ===== Handle Location Fields =====
  const locationInput = document.querySelector('input[name="location"]');
  let city = locationInput?.dataset.city || '';
  let state = locationInput?.dataset.state || '';
  let country = locationInput?.dataset.country || '';

  // Fallback if dataset empty but manual text entered
  if (!city && !state && !country && locationInput?.value) {
    const parts = locationInput.value.split(',').map(s => s.trim());
    city = parts[0] || '';
    state = parts[1] || '';
    country = parts[2] || '';
  }

  // Ensure fields are present in DOM for form.submit()
  ['city', 'state', 'country'].forEach(field => {
    let hidden = form.querySelector(`input[name="${field}"]`);
    if (!hidden) {
      hidden = document.createElement('input');
      hidden.type = 'hidden';
      hidden.name = field;
      form.appendChild(hidden);
    }
    hidden.value = { city, state, country }[field];
  });

  // ===== Submit to backend =====
  form.action = '/onboarding/save';
  form.method = 'POST';

  console.log('📦 New company data being sent:', Object.fromEntries(formData));
  form.submit();
}
