----------------------------------------------------------
-- master_currency
----------------------------------------------------------
INSERT INTO master_currency (currency) VALUES
('USD'),
('EUR'),
('GBP'),
('INR'),
('JPY'),
('AUD'),
('CAD');

----------------------------------------------------------
-- master_timezone
----------------------------------------------------------
INSERT INTO master_timezone (zone) VALUES
('UTC'),
('America/New_York'),
('Europe/London'),
('Asia/Kolkata'),
('Asia/Tokyo'),
('Australia/Sydney');

----------------------------------------------------------
-- master_skill
----------------------------------------------------------
INSERT INTO master_skill (name) VALUES
('Java'),
('Spring Boot'),
('Python'),
('JavaScript'),
('React'),
('Node.js'),
('SQL'),
('AWS'),
('Docker'),
('Kubernetes');


----------------------------------------------------------
-- master_job_role
----------------------------------------------------------
INSERT INTO master_job_role (id, role, parent_id) VALUES
(1, 'Engineering', NULL),
(2, 'Software Engineer', 1),
(3, 'Frontend Developer', 2),
(4, 'Backend Developer', 2),
(5, 'Full Stack Developer', 2),
(6, 'DevOps Engineer', 1),
(7, 'QA Engineer', 1),
(8, 'Product Manager', NULL),
(9, 'UI/UX Designer', NULL);

----------------------------------------------------------
-- market
----------------------------------------------------------
INSERT INTO master_market (market_name) VALUES
('Technology'),
('Healthcare'),
('Finance'),
('Education'),
('Retail'),
('Entertainment');

----------------------------------------------------------
-- master_availability_status
----------------------------------------------------------
INSERT INTO availability_status (name) VALUES
('ready to interview'),
('open to offer'),
('closed to offer');

----------------------------------------------------------
-- master_ethnicity
----------------------------------------------------------
INSERT INTO master_ethnicity (name) VALUES
('Black / African-American'),
('East Asian (including Chinese, Japanese, Korean, and Mongolian)'),
('Hispanic or Latino/a/x'),
('Middle Eastern'),
('Native American or Alaskan Native'),
('Pacific Islander'),
('South Asian (including Bangladeshi, Bhutanese, Indian, Nepali, Pakistani, and Sri Lankan)'),
('Southeast Asian (including Burmese, Cambodian, Filipino, Hmong, Indonesian, Laotian, Malaysian, Mien, Singaporean, Thai, and Vietnamese)'),
('White'),
('Prefer not to say'),
('Self-describe');

----------------------------------------------------------
-- master_work_environment
----------------------------------------------------------
INSERT INTO master_work_environment (description) VALUES
('Clear role and set of responsibilities. Consistent feedback from management.'),
('Employees wear a lot of hats. Assignments often require employees to "figure it out" on their own.');

----------------------------------------------------------
-- master_job_priority
----------------------------------------------------------
INSERT INTO master_job_priority (description) VALUES
('Having a say in what I work on and how I work'),
('Opportunities to progress within the company'),
('Team members I can learn from'),
('A company with a good growth trajectory'),
('Having a say in the company''s and/or my team''s direction'),
('Mentorship opportunities'),
('Learn new things and develop my skills'),
('Challenging problems to work on'),
('A diverse team');

----------------------------------------------------------
-- master_position_type
----------------------------------------------------------
INSERT INTO master_position_type (name) VALUES
('FOUNDER'),
('MEMBER');