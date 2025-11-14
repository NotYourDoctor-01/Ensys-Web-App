// package com.ensys.service;

// import java.util.*;

// public class ProgramsData {

//         public static Map<String, Map<String, List<String>>> getPrograms() {
//                 Map<String, Map<String, List<String>>> programs = new HashMap<>();

//                 // ========== BSCS ==========
//                 Map<String, List<String>> bscs = new HashMap<>();
//                 bscs.put("11", Arrays.asList(
//                                 "CS Inst 1 - Climate Change and Disaster Risk Managemnet",
//                                 "GEC 3 - Mathematics in the Modern World",
//                                 "GEC 4 - Purposive Communication",
//                                 "GE Elec CS 1 - Health and Wellness Science",
//                                 "GE Elec CS 2 - Gender and Society",
//                                 "CS 111 - Introduction to Computing",
//                                 "CS 112 - Fundamentals of Programming",
//                                 "PE 1 - Physical Activity Towards Health Fitness I (Movement Enhancement)",
//                                 "NSTP 1- CWTS/LTS/MS 1"));
//                 bscs.put("12", Arrays.asList(
//                                 "GEC 1 - Understanding the Self",
//                                 "GEC 2 - Readings in Philippine History",
//                                 "GEC 5 - Art Appreciation",
//                                 "GE Elec CS 3 - Foreign Language 1",
//                                 "CS 121 - Discrete Structures",
//                                 "CS 122 - Intermediate Programming",
//                                 "PE 2 - Physical Activity Towards Health Fitness II (Fitness Exercise)",
//                                 "NSTP 2 - CWTS/LTS/MS 2"));
//                 bscs.put("21", Arrays.asList(
//                                 "GEC 6 - Science, Technology, and Society",
//                                 "GEC 8 - The Contemporary World",
//                                 "CS Inst 2 - Creative and Critical Thinking",
//                                 "CS 211 - Discrete Structures 2",
//                                 "CS 212 - Object-Oriented Programming",
//                                 "CS 213 - Data Structures and Algorithms",
//                                 "CS 214 - Calculus with Analytics Geometry",
//                                 "CS Elec 1 - CS Elective 1",
//                                 "PE 3 - Physical Activity Towards Health and Fitness III (Dance & Indiv/Dual Sports)"));
//                 bscs.put("22", Arrays.asList(
//                                 "GEC 7 - Ethics",
//                                 "GEC 9 - Life and Works of Rizal",
//                                 "CS GE Elec 1 - The Entrepreneurial Mind",
//                                 "CS GE Elec 4 - Technical Writing",
//                                 "CS 221 - Algorithms and Complexity",
//                                 "CS 222 - Information and Management",
//                                 "CS DM 1 - Statistical Methods for Data Analysis and Inference",
//                                 "CS DM 2 - Data Preparation and Analysis",
//                                 "PE 4 - Physical Activity Towards Health and Fitness IV (Team Sports/Outdoor & Adventure Activities/Dance)"));
//                 bscs.put("31", Arrays.asList(
//                                 "CS 311 - Automata Theory and Formal Languages",
//                                 "CS 312 - Architecture and Organization",
//                                 "CS 313 - Information Assurance and Security",
//                                 "CS 314 - Software Engineering",
//                                 "CS 315 - Social and Professional Issues",
//                                 "CS DM 3 - Data Mining Techniques and Tools",
//                                 "CS DM 4 - Data Mining Applications"));
//                 bscs.put("32", Arrays.asList(
//                                 "CS 321 - CS Thesis Writing 1",
//                                 "CS 322 - Software Engineering 2",
//                                 "CS 323 - Application Development and Emerging Technologies",
//                                 "CS 324 - Programming Languages",
//                                 "CS Elec 2 - CS Elective 2",
//                                 "CS DM 5 - Algorithms for Data Mining",
//                                 "CS DM 6 - Data Mining Methodology"));
//                 bscs.put("33", Arrays.asList(
//                                 "CS Elec 3 - CS Elective 3",
//                                 "CS GE Elec 2 - Multi-Cultural Education",
//                                 "CS GE Elec 3 - Leadership and Management in the Profession"));
//                 bscs.put("41", Arrays.asList(
//                                 "CS 411 - CS Thesis Writing 2",
//                                 "CS 412 - Human-Computer Interaction",
//                                 "CS 413 - Networks and Communications",
//                                 "CS 414 - Operating Systems"));
//                 bscs.put("42", Arrays.asList("CS 421 - Practicum (486 Hours)"));
//                 programs.put("BSCS", bscs);

//                 // ========== BSDSA ==========
//                 Map<String, List<String>> bsds = new HashMap<>();
//                 bsds.put("11", Arrays.asList(
//                                 "DSA 111 - Fundamentals of Programming",
//                                 "DSA 112 - Discrete Structures",
//                                 "DSA 113 - Calculus 1",
//                                 "GEC 1 - Understanding the Self",
//                                 "GEC 2 - Readings in Philippine History",
//                                 "GEC 3 - Mathematics in the Modern World",
//                                 "PE 1 - Physical Activity Towards Health Fitness I (Movement Patterns)",
//                                 "NSTP 1- CWTS/LTS/MS 1"));
//                 bsds.put("12", Arrays.asList(
//                                 "DSA 121 - Intermediate Programming",
//                                 "DSA 122 - Calculus 2",
//                                 "DSA 123 - Introduction to Statistics",
//                                 "DSA 124 - Introduction to Data Science",
//                                 "GEC 4 - Purposive Communication",
//                                 "GEC 5 - Art Appreciation",
//                                 "PE 2 - Physical Activity Towards Health Fitness II (Exercise Program Based)",
//                                 "NSTP 2 - CWTS/LTS/MS 2"));
//                 bsds.put("21", Arrays.asList(
//                                 "DSA 211 - Data Structures and Algorithms",
//                                 "DSA 212 - Linear Algebra for Data Science",
//                                 "DSA 213 - Computer-Aided Statistical Inference",
//                                 "DSA 214 - Programming for Data Science",
//                                 "GEC 6 - Science, Technology, and Society",
//                                 "GEC 7 - Ethics",
//                                 "DSA Inst 1 - Climate Change and Disaster Risk Management",
//                                 "PE 3 - Physical Activity Towards Health Fitness III (PATH-Fit)"));
//                 bsds.put("22", Arrays.asList(
//                                 "DSA 221 - Information Management",
//                                 "DSA 222 - Algorithm and Complexity",
//                                 "DSA 223 - Artificial Intelligence",
//                                 "DSA 224 - Information Presentation and Visualization",
//                                 "GEC 8 - The Contemporary World",
//                                 "GEC 9 - Life and Works of Rizal",
//                                 "DSA Inst 2 - Entrepreneurial Management",
//                                 "PE 4 - Physical Activity Towards Health Fitness IV (PATH-Fit)"));
//                 bsds.put("31", Arrays.asList(
//                                 "DSA 311 - Computational Statistics",
//                                 "DSA 312 - Exploratory Data Analysis",
//                                 "DSA 313 - Business Intelligence",
//                                 "DSA 314 - Machine Learning & Data Mining 1",
//                                 "DSA 315 - Data Management and Warehousing",
//                                 "DSA 316 - Elective 1",
//                                 "DSA Inst 3 - Creative and Critical Thinking Skills"));
//                 bsds.put("32", Arrays.asList(
//                                 "DSA 321 - Principles of Big Data",
//                                 "DSA 322 - Information Security and Data Privacy",
//                                 "DSA 323 - Special Topics in Data Science",
//                                 "DSA 324 - Research Methods",
//                                 "DSA Elec 1 - Environmental Science",
//                                 "DSA 325 - Elective 2"));
//                 bsds.put("41", Arrays.asList(
//                                 "DSA 411 - Social Issues and Professional Practice 1",
//                                 "DSA 412 - Capstone Project",
//                                 "DSA 413 - Elective 3",
//                                 "DSA 414 - Elective 4",
//                                 "DSA Elec 2 - Gender and Society",
//                                 "DSA Elec 3 - Foreign Language"));
//                 bsds.put("42", Arrays.asList("DSA 421 - On The Job Training (486 Hours)"));
//                 programs.put("BSDSA", bsds);

//                 // ========== BSIS ==========
//                 Map<String, List<String>> bsis = new HashMap<>();
//                 bsis.put("11", Arrays.asList(
//                                 "GEC 4 - Purposive Communication",
//                                 "GEC 5 - Art Appreciation",
//                                 "IS 111 - Introduction to Computing",
//                                 "IS 112 - Computer Programming 1",
//                                 "IS GE Elec 1 - Health and Wellness Science",
//                                 "IS GE Elec 2 - Multicultural Education",
//                                 "PE 1 - Physical Activity Towards Health Fitness I (Movement Patterns)",
//                                 "NSTP 1- CWTS/LTS/MS 1"));
//                 bsis.put("12", Arrays.asList(
//                                 "GEC 1 - Understanding the Self",
//                                 "GEC 2 - Readings in Philippine History",
//                                 "GEC 3 - Mathematics in the Modern World",
//                                 "IS GE Elec 2 - Gender and Society",
//                                 "IS Inst 1 - Climate Change and Disaster Risk Management",
//                                 "IS 121 - Fundamentals of Programming 2",
//                                 "IS 122 - Computer Programming 2",
//                                 "PE 2 - Physical Activity Towards Health Fitness II (Exercise Program)",
//                                 "NSTP 2 - CWTS/LTS/MS 2"));
//                 bsis.put("21", Arrays.asList(
//                                 "GEC 6 - Science, Technology, and Society",
//                                 "GEC 8 - The Contemporary World",
//                                 "IS Inst 2 - Creative and Critical Thinking",
//                                 "IS 211 - Data Structures and Algorithms",
//                                 "IS 212 - Professional Issues in Information Systems",
//                                 "IS 213 - IT Infrastructure and Network Technologies",
//                                 "IS 214 - Organization and Management Concepts",
//                                 "PE 3 - Physical Activity Towards Health Fitness III (Dance, Sports, Group Exercise, Outdoor Adventure Activities)",
//                                 "IS BPO 211 - Business Communication for BPO"));
//                 bsis.put("22", Arrays.asList(
//                                 "GEC 7 - Ethics",
//                                 "GEC 9 - Life and Works of Rizal",
//                                 "IS GE Elec 1 - Entrepreneurial Mind",
//                                 "IS 221 - Systems Analysis and Design",
//                                 "IS 222 - Financial Management",
//                                 "IS Elec 1 - IT Audit and Controls",
//                                 "PE 4 - Physical Activity Towards Health Fitness IV (Dance, Sports, Group Exercise, Outdoor Adventure Activities)",
//                                 "IS BPO 221 - Service Culture"));
//                 bsis.put("31", Arrays.asList(
//                                 "IS 311 - Information Management",
//                                 "IS 312 - Enterprise Architecture",
//                                 "IS 313 - Business Process Management",
//                                 "IS 314 - Quantitative Methods",
//                                 "IS Elec 2 - Data Mining",
//                                 "IS BPO 311 - fundamentals of Business Process Outsourcing",
//                                 "IS BPO 312 - Principles of Systems Thinking"));

//                 bsis.put("32", Arrays.asList(
//                                 "IS GE Elec 3 - Foreign Language 1",
//                                 "IS 321 - IS Project Management 1",
//                                 "IS 322 - Evaluation of Business Performance",
//                                 "IS 323 - Capstone Project 1",
//                                 "IS Elec 3 - IT Security and Risks Management",
//                                 "IS GE Elec 3 - Leadership and Management in the Profession",
//                                 "IS BPO 321 - Fundamentals of Business Process Outsourcing 102"));

//                 // 41
//                 bsis.put("41", Arrays.asList(
//                                 "IS 411 - IS Strategy, Management, and Acquisition",
//                                 "IS 412 - Applications Development and Emerging Technologies",
//                                 "IS 413 - Capstone Project 2",
//                                 "IS Elec 4 - IS Innovations and New Technologies",
//                                 "IS FOR 411 - Foreign Language"));

//                 // 42
//                 bsis.put("42", Arrays.asList(
//                                 "IS 421 - Practicum for Information Systems/Internship Program (486 Hours)"));

//                 Map<String, List<String>> bsitWMAD = new HashMap<>();

//                 // 1st Year - 1st Semester (11)
//                 bsitWMAD.put("11", Arrays.asList(
//                                 "GEC 4 - Purposive Communication",
//                                 "GEC 5 - Art Appreciation",
//                                 "IT INST 1 - Climate Change and Disaster Risk Management",
//                                 "IT GE ELEC 1 - Health and Wellness Science",
//                                 "IS GE Elec 2 - Foreign Language 1",
//                                 "IT 111 - Introduction to Computing",
//                                 "IT 112 - Computer Programming 1",
//                                 "PE 1 - Physical Activity Towards Health Fitness I (Movement Patterns)",
//                                 "NSTP 1 - CWTS/LTS/MS 1"));

//                 // 1st Year - 2nd Semester (12)
//                 bsitWMAD.put("12", Arrays.asList(
//                                 "GEC 1 - Understanding the Self",
//                                 "GEC 2 - Readings in Philippine History",
//                                 "GEC 3 - Mathematics in the Modern World",
//                                 "GEC 7 - Ethics",
//                                 "IT 121 - Computer Programming 2",
//                                 "IT 122 - Human-Computer Interaction 1",
//                                 "IT 123 - Discrete Mathematics",
//                                 "PE 2 - Physical Activity Towards Health Fitness II (Fitness Exercise)",
//                                 "NSTP 2 - CWTS/LTS/MS 2"));

//                 // 2nd Year - 1st Semester (21)
//                 bsitWMAD.put("21", Arrays.asList(
//                                 "GEC 6 - Science, Technology, and Society",
//                                 "GEC 8 - The Contemporary World",
//                                 "IT Inst 2 - Creative and Critical Thinking",
//                                 "IT GE ELEC 3 - Foreign Language 2",
//                                 "IT 211 - Data Structures and Algorithms",
//                                 "IT ELEC 1 - Platform Technologies",
//                                 "IT ELEC 2 - Object-Oriented Programming",
//                                 "IT BPO 1 - Business Communication",
//                                 "PE 3 - Physical Activity Towards Health Fitness III (Dance and Individual/Dual Sports)"));

//                 // 2nd Year - 2nd Semester (22)
//                 bsitWMAD.put("22", Arrays.asList(
//                                 "IT GE ELEC 4 - The Entrepreneurial Mind",
//                                 "GEC 9 - The Life and Works of Rizal",
//                                 "IT 221 - Information Management",
//                                 "IT 222 - Networking 1",
//                                 "IT 223 - Quantitative Methods (Including Modeling and Simulation)",
//                                 "IT 224 - Integrative Programming and Technologies",
//                                 "IT 225 - Accounting for Information Technology",
//                                 "IT APPDEV 1 - Fundamentals of Mobile Technology",
//                                 "PE 4 - Physical Activity Towards Health Fitness IV (Dance, Team Sports, Outdoor and Adventure Activities)"));

//                 // Midyear (23)
//                 bsitWMAD.put("23", Arrays.asList(
//                                 "IT 226 - Applications Development and Emerging Technologies",
//                                 "IT Elec 3 - Web Systems and Technologies"));

//                 // 3rd Year - 1st Semester (31)
//                 bsitWMAD.put("31", Arrays.asList(
//                                 "IT Inst 3 - Data Science and Analytics",
//                                 "IT 311 - Advanced Database Systems",
//                                 "IT 312 - Networking 2",
//                                 "IT 313 - System Integration and Architecture",
//                                 "IT 314 - Information Assurance and Security 1",
//                                 "IT APPDEV 2 - Web Applications",
//                                 "IT APPDEV 3 - Mobile Applications"));

//                 // 3rd Year - 2nd Semester (32)
//                 bsitWMAD.put("32", Arrays.asList(
//                                 "IT GE ELEC 5 - Multicultural Education",
//                                 "IT 321 - Information Assurance and Security 2",
//                                 "IT 322 - Social and Professional Issues",
//                                 "IT 323 - Capstone Project and Research 1",
//                                 "IT APPDEV 4 - Game Development",
//                                 "IT APPDEV 5 - Cloud Computing"));

//                 // 4th Year - 1st Semester (41)
//                 bsitWMAD.put("41", Arrays.asList(
//                                 "IT GE ELEC 6 - Leadership and Management in the Profession",
//                                 "IT 411 - System Administration and Maintenance",
//                                 "IT Elec 4 - Human-Computer Interaction 2",
//                                 "IT 412 - Capstone Project and Research 2"));

//                 // 4th Year - 2nd Semester (42)
//                 bsitWMAD.put("42", Arrays.asList(
//                                 "IT 421 - Internship/OJT/Practicum (486 Hours)"));

//                 Map<String, List<String>> bsitNs = new HashMap<>();

//                 // 1st Year - 1st Semester (11)
//                 bsitNs.put("11", Arrays.asList(
//                                 "GEC 1 - Understanding the Self",
//                                 "GEC 4 - Purposive Communication",
//                                 "GEC 3 - Mathematics in the Modern World",
//                                 "GE ELEC IT 1 - Health and Wellness",
//                                 "IT 111 - Introduction to Computing",
//                                 "IT 112 - Computer Programming 1",
//                                 "PE 1 - Physical Activity Towards Health Fitness 1 (Movement Patterns)",
//                                 "NSTP 1 - Civic Welfare Training Service 1"));

//                 // 1st Year - 2nd Semester (12)
//                 bsitNs.put("12", Arrays.asList(
//                                 "GEC 2 - Readings in Philippine History",
//                                 "GEC 8 - The Contemporary World",
//                                 "GE ELEC IT 2 - Foreign Language 1",
//                                 "IT 121 - Computer Programming 2",
//                                 "IT 122 - Human-Computer Interaction 1",
//                                 "IT 123 - Discrete Mathematics",
//                                 "PE 2 - Physical Activity Towards Health Fitness 2 (Exercise Program)",
//                                 "NSTP 2 - Civic Welfare Training Service 2"));

//                 // 2nd Year - 1st Semester (21)
//                 bsitNs.put("21", Arrays.asList(
//                                 "GEC 6 - Science, Technology, and Society",
//                                 "GEC 7 - Ethics",
//                                 "GEC 5 - Art Appreciation",
//                                 "IT 211 - Data Structures and Algorithms",
//                                 "IT ELEC 1 - Platform Technologies",
//                                 "IT ELEC 2 - Object-Oriented Programming",
//                                 "IT BPO 1 - Business Communication",
//                                 "PE 3 - Physical Activity Towards Health Fitness 3 (Dance, Sports, Group Exercise, Outdoor Adventure Activities)"));

//                 // 2nd Year - 2nd Semester (22)
//                 bsitNs.put("22", Arrays.asList(
//                                 "IT INST 1 - The Entrepreneurial Mind",
//                                 "GE ELEC IT 3 - The Life and Works of Rizal",
//                                 "IT 221 - Information Management",
//                                 "IT 222 - Networking 1",
//                                 "IT 223 - Quantitative Methods (Including Modeling and Simulation)",
//                                 "IT 224 - Integrative Programming and Technologies",
//                                 "IT 225 - Accounting for Information Technology",
//                                 "IT NS 1 - Cybersecurity Principles and Emerging Challenges",
//                                 "PE 4 - Physical Activity Towards Health Fitness IV (Dance, Sports, Group Exercise, Outdoor Adventure Activities)"));

//                 // Midyear (23)
//                 bsitNs.put("23", Arrays.asList(
//                                 "IT 226 - Applications Development and Emerging Technologies",
//                                 "IT Elec 3 - Web Systems and Technologies"));

//                 // 3rd Year - 1st Semester (31)
//                 bsitNs.put("31", Arrays.asList(
//                                 "IT GE ELEC 1 - The Entrepreneurial Mind",
//                                 "IT 311 - Advanced Database Systems",
//                                 "IT 312 - Networking 2",
//                                 "IT 313 - System Integration and Architecture",
//                                 "IT 314 - Information Assurance and Security 1",
//                                 "IT NS 2 - Virtual Systems and Services"));

//                 // 3rd Year - 2nd Semester (32)
//                 bsitNs.put("32", Arrays.asList(
//                                 "GEC 9 - Life and Works of Rizal",
//                                 "IT GE ELEC 2 - Multicultural Education",
//                                 "IT 321 - Information Assurance and Security 2",
//                                 "IT 322 - Social and Professional Issues",
//                                 "IT 323 - Capstone Project and Research 1",
//                                 "IT NS 3 - Applied Networks",
//                                 "IT NS 4 - Internet of Things"));

//                 // 4th Year - 1st Semester (41)
//                 bsitNs.put("41", Arrays.asList(
//                                 "IT GE ELEC 6 - Leadership and Management in the Profession",
//                                 "IT 411 - System Administration and Maintenance",
//                                 "IT Elec 4 - Human-Computer Interaction 2",
//                                 "IT 412 - Capstone Project and Research 2",
//                                 "IT NS 5 - Introduction to Network and Career Certification"));

//                 // 4th Year - 2nd Semester (42)
//                 bsitNs.put("42", Arrays.asList(
//                                 "IT 421 - Internship/OJT/Practicum (486 Hours)"));

//                 Map<String, List<String>> mit = new HashMap<>();

//                 // Under Bridge Program (10)
//                 mit.put("10", Arrays.asList(
//                                 "IT 101 - Structured Programming Languages",
//                                 "IT 102 - Database Management Analysis",
//                                 "IT 103 - Operating Systems",
//                                 "IT 104 - Data Communications and Computer Networks"));

//                 // MIT 1st Year - 1st Semester (11)
//                 mit.put("11", Arrays.asList(
//                                 "MIT 201 - Advanced Data Structure and Algorithm Analysis",
//                                 "MIT 202 - Data Warehousing And Data Mining",
//                                 "MIT 203 - Advanced Database Systems",
//                                 "MIT 204 - Advanced Systems Design and Implementation"));

//                 // MIT 1st Year - 2nd Semester (12)
//                 mit.put("12", Arrays.asList(
//                                 "MIT 211 - IT Project Management",
//                                 "MIT 212 - Web-Based Application Development and Management",
//                                 "MIT 213 - Distributed Database System",
//                                 "MIT 214 - Security Management in Information System"));

//                 // MIT Midyear (13)
//                 mit.put("13", Arrays.asList(
//                                 "IT 215 - Cloud Computing",
//                                 "IT 216 - Applied Machine Learning"));

//                 // MIT 2nd Year - 1st Semester (21)
//                 mit.put("21", Arrays.asList(
//                                 "MIT Inst 1 - Climate Change and Disaster Risk Management",
//                                 "MIT 301 - Capstone in Information Technology 1"));

//                 // MIT 2nd Year - 2nd Semester (22)
//                 mit.put("22", Arrays.asList(
//                                 "MIT 302 - Capstone in Information Technology 2"));

//                 Map<String, List<String>> blis = new HashMap<>();

//                 blis.put("11", Arrays.asList(
//                                 "GEC 4 - Purposive Communication",
//                                 "GEC 5 - Art Appreciation",
//                                 "LIS 111 - Introduction to Library and Information Science",
//                                 "LIS Spt 1 - School/Academic Librarianship",
//                                 "LIS ICT 111 - Information Processing and Handling in Libraries and Information Centers",
//                                 "LIS ICT 112 - Office Productivity",
//                                 "PE 1 - Physical Activity Towards Health and Fitness 1 (Movement Patterns)",
//                                 "NSTP 1 - CWTS/LTS/MS1"));

//                 blis.put("12", Arrays.asList(
//                                 "GEC 1 - Understanding the Self",
//                                 "GEC 2 - Readings in Philippine History",
//                                 "GEC 3 - Mathematics in the Modern World",
//                                 "LIS 121 - collection Management of Information Resources",
//                                 "LIS Spt 2 - Special/Public Librarianship",
//                                 "LIS ICT 121 - Web Technologies in Libraries and Information Science",
//                                 "LIS ICT 122 - Programming Fundamentals 1",
//                                 "PE 2 - Physical Activity Towards Health and Fitness 2 (Exercise Program Based)",
//                                 "NSTP 2 - CWTS/LTS/MS 2"));
//                 blis.put("21", Arrays.asList(
//                         "GEC 6 - Science, Technology, and Society",
//                         "GEC 8 - The Contemporary World",
//                         "LIS Inst 2 - Creative and Critical Thinking",
//                         "LIS GE Elec 1 - The Entrepreneurial Mind",
//                         "LIS 211 - Informatoin Resources and Services I",
//                         "LIS 212 - Organization of Information Resources I",
//                         "LIS Spt 3 - Preservation of Information Resources",
//                         "LIS ICT 221 - Programming Fundamentals 2",
//                         "PE 3 - Physical Activity Towards Health and Fitness 3 (PATH-Fit)"));
//                 blis.put("22", Arrays.asList(
//                         "GEC 7 - Ethics",
//                         "GEC 9 - The Life and Works of Rizal",
//                         "LIS GE Elec 2 - Leadership and Management in the Profession",
//                         "LIS 221 - Information Resources and Servicess II",
//                         "LIS 222 - Organization of Information Resourcess II",
//                         "LIS 223 - Library Materials for Children and Young Adults",
//                         "LIS ICT 211 - Digital Libraries and Resources",
//                         "LIS Spt 4 - Philosophies and Principles of Teaching",
//                         "PE 4 - Physical Activity Towards Health and Fitness 4 (PATH-Fit)"));
//                 blis.put("31", Arrays.asList(
//                    "LIS - Indexing and Abstracting",
//                    "LIS 312 - Introduction to Records Management and Archives",
//                    "LIS 313 - Library and Information Management in Academic Libraries",
//                    "LIS ICT 311 - Systems Analysis and Design in Libraries and Information Centers",
//                    "LIS GE Elec 3 - Environmental Science",
//                    "LIS Spt 5 - Educational Technology",
//                    "LIS Spt 6 - Indigenous Knowledge and Multi-Culturalism"
//                 ));

//                 blis.put("32", Arrays.asList(
//                         "LIS 321 - Management of Libraries and Information Centers",
//                         "LIS 322 - Information Literacy",
//                         "LIS 323 - Information Sources and Services in Academic Librarianship",
//                         "LIS ICT 321 - Database Design ofr Libraries",
//                         "LIS ICT 322 - Introduction to Data Science",
//                         "LIS Spt 7 - Seminar in Library and Information Science",
//                         "LIS Spt 8 - Foreign Language"
//                 ));
//                 blis.put("41", Arrays.asList(
//                         "LIS 411 - Research Methods in Library and Information Science",
//                         "LIS 412 - Library Practice I (200 Hours)",
//                         "LIS ICT 411 - Internet Technologies and Information Services",
//                         "LIS ICT 412 - Data Science 2"
//                 ));

//                 blis.put("42", Arrays.asList(
//                         "LIS 421 - Thesis/Research Writing",
//                         "LIS 422 - Library Practice II (200 Hours)",
//                         "LIS ICT 421 - Project Management"
//                 ));

//                 return programs;

//         }

//         public static List<String> getSubjects(String course, String yearLevel, String semester) {
//                 Map<String, Map<String, List<String>>> programs = getPrograms();

//                 // Encode year + semester into key format like "11", "12", "21", etc.
//                 String key = yearLevel.charAt(0) + semester.substring(0, 1);
//                 // Example: "1st Year" + "1st Semester" → "11"

//                 if (programs.containsKey(course)) {
//                         Map<String, List<String>> yearSemMap = programs.get(course);
//                         return yearSemMap.getOrDefault(key, Arrays.asList("No subjects found for this combination."));
//                 } else {
//                         return Arrays.asList("Course not found.");
//                 }

//         }

// }
