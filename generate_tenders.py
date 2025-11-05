import csv
import random
from datetime import datetime, timedelta

# Categories and their related data
categories = {
    "Healthcare": {
        "keywords": ["hospital", "medical", "healthcare", "clinic", "treatment", "diagnostic", "pharmaceutical", "telemedicine"],
        "departments": ["Ministry of Health", "Ministry of AYUSH", "Department of Health Services"],
        "titles": ["Hospital Construction", "Medical Equipment Procurement", "Telemedicine Platform", "Healthcare Management System", 
                  "Diagnostic Center Setup", "Pharmaceutical Supply", "Medical Research Facility", "Health Insurance Platform"]
    },
    "IT Services": {
        "keywords": ["software", "digital", "platform", "cloud", "database", "application", "portal", "cybersecurity"],
        "departments": ["Ministry of Electronics and IT", "Ministry of Communications", "UIDAI", "National Informatics Centre"],
        "titles": ["E-Governance Portal", "Digital Platform Development", "Cybersecurity Infrastructure", "Cloud Migration",
                  "Data Center Setup", "Mobile Application", "AI/ML Platform", "Blockchain Implementation"]
    },
    "Construction": {
        "keywords": ["construction", "building", "infrastructure", "civil", "structural", "architecture", "engineering"],
        "departments": ["Ministry of Housing", "Ministry of Urban Development", "Ministry of Road Transport", "PWD"],
        "titles": ["Highway Construction", "Bridge Development", "Building Construction", "Infrastructure Development",
                  "Metro Rail Project", "Airport Terminal", "Stadium Construction", "Government Complex"]
    },
    "Education": {
        "keywords": ["education", "school", "university", "training", "learning", "academic", "student", "teaching"],
        "departments": ["Ministry of Education", "Ministry of Skill Development", "UGC", "AICTE"],
        "titles": ["School Modernization", "University Infrastructure", "Skill Development Centers", "Digital Library",
                  "Smart Classroom Technology", "Training Institute", "Research Center", "Educational Platform"]
    },
    "Transportation": {
        "keywords": ["transport", "vehicle", "traffic", "logistics", "mobility", "fleet", "railway", "aviation"],
        "departments": ["Ministry of Transport", "Ministry of Railways", "Ministry of Civil Aviation", "Ministry of Shipping"],
        "titles": ["Electric Bus Fleet", "Railway Modernization", "Airport Development", "Port Infrastructure",
                  "Traffic Management System", "Logistics Hub", "Vehicle Procurement", "Transport Network"]
    },
    "Energy": {
        "keywords": ["energy", "power", "electricity", "renewable", "solar", "wind", "grid", "generation"],
        "departments": ["Ministry of Power", "Ministry of New and Renewable Energy", "NTPC", "Power Grid Corporation"],
        "titles": ["Solar Power Plant", "Wind Farm Development", "Hydroelectric Project", "Smart Grid Implementation",
                  "Power Distribution", "Energy Storage System", "Nuclear Power Plant", "Transmission Infrastructure"]
    },
    "Agriculture": {
        "keywords": ["agriculture", "farming", "crop", "irrigation", "rural", "organic", "livestock", "agritech"],
        "departments": ["Ministry of Agriculture", "Ministry of Rural Development", "ICAR", "Agricultural Marketing Board"],
        "titles": ["Irrigation System", "Agricultural Market Platform", "Organic Farming Promotion", "Crop Insurance Platform",
                  "Farm Mechanization", "Cold Storage Facility", "Agritech Implementation", "Rural Development"]
    },
    "Technology": {
        "keywords": ["technology", "innovation", "research", "iot", "ai", "automation", "robotics", "satellite"],
        "departments": ["ISRO", "DRDO", "Ministry of Science", "Department of Space", "CSIR"],
        "titles": ["Satellite Communication", "Drone Technology", "AI Research Center", "IoT Implementation",
                  "Robotics Development", "Space Technology", "Quantum Computing", "Biotechnology Research"]
    },
    "Infrastructure": {
        "keywords": ["infrastructure", "development", "facility", "utilities", "water", "sanitation", "waste"],
        "departments": ["Ministry of Jal Shakti", "Ministry of Environment", "NHAI", "Municipal Corporations"],
        "titles": ["Water Treatment Plant", "Waste Management System", "Industrial Park", "Logistics Park",
                  "Smart City Infrastructure", "Sanitation Facility", "Coastal Development", "Urban Infrastructure"]
    },
    "Manufacturing": {
        "keywords": ["manufacturing", "production", "factory", "industrial", "processing", "assembly", "fabrication"],
        "departments": ["Ministry of Heavy Industries", "Ministry of MSME", "Ministry of Textiles", "Make in India"],
        "titles": ["Manufacturing Unit Setup", "Industrial Automation", "Production Facility", "Processing Plant",
                  "Assembly Line", "Textile Manufacturing", "Electronics Fabrication", "Automotive Plant"]
    }
}

locations = ["New Delhi", "Mumbai", "Bangalore", "Chennai", "Kolkata", "Hyderabad", "Pune", "Ahmedabad", 
             "Jaipur", "Lucknow", "Chandigarh", "Bhopal", "Indore", "Kochi", "Thiruvananthapuram",
             "Visakhapatnam", "Nagpur", "Surat", "Vadodara", "Coimbatore", "Multiple Cities", "Pan India"]

requirements_templates = [
    "ISO 9001, {0}+ years experience, {1} certification",
    "ISO 27001, CMMI Level {2}, experience in {3}",
    "ISO 45001, safety certifications, {0}+ years in {4}",
    "International standards, {1} compliance, proven track record",
    "ISO 14001, environmental clearance, {0}+ years experience",
    "Quality certifications, {2}+ years experience, {3} expertise",
    "ISO 13485, regulatory compliance, {4} experience",
    "CMMI Level {2}, ISO 27001, {0}+ years in {3}",
]

def generate_tender(index, category):
    data = categories[category]
    
    # Generate title
    title_template = random.choice(data["titles"])
    title = f"{title_template} - Phase {random.randint(1, 3)}" if random.random() > 0.7 else title_template
    
    # Generate description
    desc_actions = ["Development of", "Implementation of", "Construction of", "Establishment of", 
                    "Supply and installation of", "Modernization of", "Upgrade of", "Procurement of"]
    desc_details = ["with modern facilities", "including advanced technology", "with state-of-the-art equipment",
                   "featuring innovative solutions", "with sustainable design", "incorporating best practices"]
    description = f"{random.choice(desc_actions)} {title.lower()} {random.choice(desc_details)}"
    
    # Other fields
    department = random.choice(data["departments"])
    estimated_value = random.randint(10, 1000) * 100000
    
    # Dates
    publish_date = datetime(2024, 10, random.randint(1, 30))
    deadline_days = random.randint(30, 180)
    deadline = publish_date + timedelta(days=deadline_days)
    
    status = random.choice(["Open", "Open", "Open", "Closed", "Awarded"])  # More open tenders
    
    # Requirements
    years = random.choice([3, 5, 7, 10, 15])
    cert_level = random.choice([3, 4, 5])
    req_keywords = random.sample(data["keywords"], min(2, len(data["keywords"])))
    requirements = random.choice(requirements_templates).format(
        years, random.choice(["ISO 9001", "ISO 27001", "ISO 45001"]), 
        cert_level, req_keywords[0] if req_keywords else category.lower(),
        category.lower()
    )
    
    location = random.choice(locations)
    keywords = ",".join(random.sample(data["keywords"], min(4, len(data["keywords"]))))
    
    return {
        "title": title,
        "description": description,
        "governmentDepartment": department,
        "category": category,
        "estimatedValue": estimated_value,
        "publishDate": publish_date.strftime("%Y-%m-%d"),
        "deadline": deadline.strftime("%Y-%m-%d"),
        "status": status,
        "requirements": requirements,
        "location": location,
        "keywords": keywords
    }

# Generate 150+ tenders
tenders = []
tenders_per_category = 15  # 10 categories * 15 = 150 tenders

for category in categories.keys():
    for i in range(tenders_per_category):
        tender = generate_tender(len(tenders) + 1, category)
        tenders.append(tender)

# Write to CSV
with open('src/main/resources/tenders_dataset.csv', 'w', newline='', encoding='utf-8') as csvfile:
    fieldnames = ["title", "description", "governmentDepartment", "category", "estimatedValue", 
                  "publishDate", "deadline", "status", "requirements", "location", "keywords"]
    writer = csv.DictWriter(csvfile, fieldnames=fieldnames)
    
    writer.writeheader()
    for tender in tenders:
        writer.writerow(tender)

print(f"Generated {len(tenders)} tenders across {len(categories)} categories")
print(f"CSV file created at: src/main/resources/tenders_dataset.csv")
