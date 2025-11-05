# 🔄 Restart Instructions - Load 18 Companies

## Current Status
- ✅ Code updated with 18 companies (6 original + 12 new)
- ✅ Logging added to track initialization
- ⏳ Need to restart backend to load new companies

---

## Step-by-Step Restart

### 1. Stop Backend (if running)
```bash
# In the terminal where backend is running, press:
Ctrl + C
```

### 2. Clean Build (Optional but Recommended)
```bash
cd /Users/ishaanyadav/CascadeProjects/windsurf-project
mvn clean compile
```

### 3. Start Backend
**Option A: From IDE (Recommended)**
1. Open: `src/main/java/com/tenderaggregator/TenderAggregatorApplication.java`
2. Click the green "Run" button
3. Wait for startup

**Option B: From Terminal**
```bash
cd /Users/ishaanyadav/CascadeProjects/windsurf-project
mvn spring-boot:run
```

### 4. Verify in Console
You should see these messages in order:
```
Loading tenders from CSV...
Loaded 150 tenders from CSV
Initializing companies...
Initialized 18 companies successfully
```

**If you see:** `Companies already exist, skipping initialization`
- This means the H2 database wasn't cleared
- Solution: Stop backend, delete target folder, rebuild

### 5. Start Frontend
```bash
cd /Users/ishaanyadav/CascadeProjects/windsurf-project/frontend
npm run dev
```

### 6. Verify in Browser
1. Go to http://localhost:5174/companies
2. You should see **18 companies** total
3. Filter by category to verify:
   - **Energy**: 2 companies (GreenPower, PowerGrid)
   - **Agriculture**: 2 companies (AgriTech, FarmInfra)
   - **Technology**: 6 companies
   - **Infrastructure**: 4 companies
   - **Manufacturing**: 3 companies

---

## Expected Companies List (18 Total)

### Original 6:
1. InfraBuild Solutions (Healthcare, Construction)
2. TechNova Systems (IT Services)
3. EduTech Builders (Education, Construction)
4. SmartTransit Solutions (Transportation)
5. MegaInfra Corp (Construction, Transportation)
6. HealthCare Infra Ltd (Healthcare, Construction)

### New 12:
7. GreenPower Energy Solutions (Energy, Technology)
8. PowerGrid Innovations (Energy, Infrastructure, Technology)
9. AgriTech Innovations (Agriculture, Technology)
10. FarmInfra Solutions (Agriculture, Infrastructure, Construction)
11. AI Dynamics Labs (Technology, IT Services)
12. Quantum Computing Systems (Technology)
13. UrbanDev Infrastructure (Infrastructure, Construction)
14. Coastal Development Corp (Infrastructure, Transportation)
15. AutoMotive Manufacturing Ltd (Manufacturing, Technology)
16. Industrial Automation Systems (Manufacturing, Technology)
17. Textile Manufacturing Solutions (Manufacturing)
18. CyberSec Solutions (IT Services, Technology)

---

## Troubleshooting

### Problem: Still seeing only 6 companies

**Solution 1: Force Clean Build**
```bash
cd /Users/ishaanyadav/CascadeProjects/windsurf-project
rm -rf target/
mvn clean package
mvn spring-boot:run
```

**Solution 2: Check H2 Database**
1. While backend is running, go to: http://localhost:8080/h2-console
2. JDBC URL: `jdbc:h2:mem:tenderdb`
3. Username: `sa`
4. Password: (leave empty)
5. Click "Connect"
6. Run query: `SELECT COUNT(*) FROM COMPANIES;`
7. Should return: 18

**Solution 3: Check Console Logs**
Look for error messages during company initialization. If you see any exceptions, the companies weren't saved.

### Problem: Console shows "Companies already exist"

This means the database wasn't cleared. H2 is in-memory, so this shouldn't happen unless:
- Backend didn't fully restart
- Database persistence is enabled somewhere

**Solution:**
```bash
# Kill all Java processes
pkill -9 java
# Wait 5 seconds
# Start backend again
```

### Problem: Frontend shows error when clicking company

**Possible causes:**
- Company ID doesn't exist
- Backend not running
- CORS issue

**Solution:**
1. Check browser console for errors
2. Verify backend is running on port 8080
3. Check network tab for failed API calls

---

## API Test Commands

### Get All Companies
```bash
curl http://localhost:8080/api/companies
```
Should return JSON array with 18 companies.

### Get Companies by Category
```bash
# Energy companies
curl http://localhost:8080/api/companies/category/Energy

# Agriculture companies
curl http://localhost:8080/api/companies/category/Agriculture

# Technology companies
curl http://localhost:8080/api/companies/category/Technology

# Manufacturing companies
curl http://localhost:8080/api/companies/category/Manufacturing
```

### Get Company Details with Matching Tenders
```bash
# GreenPower Energy (should be ID 7)
curl http://localhost:8080/api/matching/company/7

# AgriTech Innovations (should be ID 9)
curl http://localhost:8080/api/matching/company/9
```

---

## Quick Verification Checklist

After restart, verify:
- [ ] Backend console shows "Initialized 18 companies successfully"
- [ ] Frontend Companies page shows 18 companies
- [ ] Filter by "Energy" shows 2 companies
- [ ] Filter by "Agriculture" shows 2 companies
- [ ] Filter by "Technology" shows 6 companies
- [ ] Filter by "Manufacturing" shows 3 companies
- [ ] Click "GreenPower Energy" → Detail page loads
- [ ] GreenPower detail page shows matching Energy tenders
- [ ] Similarity scores and progress bars visible
- [ ] All navigation links work

---

## If All Else Fails

**Nuclear Option - Complete Reset:**
```bash
# 1. Stop everything
pkill -9 java
pkill -9 node

# 2. Clean everything
cd /Users/ishaanyadav/CascadeProjects/windsurf-project
rm -rf target/
rm -rf frontend/node_modules/.vite

# 3. Rebuild backend
mvn clean install

# 4. Start backend
mvn spring-boot:run

# 5. In new terminal, start frontend
cd frontend
npm run dev
```

---

## Success Indicators

✅ **Backend Console:**
```
Loading tenders from CSV...
Loaded 150 tenders from CSV
Initializing companies...
Initialized 18 companies successfully
Started TenderAggregatorApplication in X.XXX seconds
```

✅ **Frontend:**
- Companies page shows 18 cards
- Each category filter shows correct number
- Company detail pages load
- Matching tenders appear with scores

✅ **API Response:**
```json
{
  "id": 7,
  "name": "GreenPower Energy Solutions",
  "categories": ["Energy", "Technology"],
  "employeeCount": 950,
  ...
}
```

---

**Once you see "Initialized 18 companies successfully" in the console, everything should work!** 🎉
