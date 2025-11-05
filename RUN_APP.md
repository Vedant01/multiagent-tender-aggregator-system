# How to Run the Tender Aggregator Application

## ✅ Easiest Method: Use VS Code/Windsurf Java Extension

### Step 1: Install Extension Pack for Java
1. Open VS Code/Windsurf
2. Go to Extensions (Cmd+Shift+X)
3. Search for "Extension Pack for Java"
4. Click Install

### Step 2: Run the Application
1. Open the file: `src/main/java/com/tenderaggregator/TenderAggregatorApplication.java`
2. You'll see a **"Run | Debug"** link above the `main` method
3. Click **"Run"**
4. Wait for the application to start (you'll see "Started TenderAggregatorApplication" in the terminal)
5. Open your browser and go to: **http://localhost:8080**

## 🎨 What You'll See

Once the application starts, you'll see the beautiful new UI with:
- **Purple gradient backgrounds**
- **Modern card designs** with shadows
- **Smooth animations** on hover
- **Interactive navigation** bar
- **Color-coded categories**
- **Professional typography**
- **Responsive layout**

## 📝 Alternative: Command Line (if Java extension doesn't work)

The application was previously running successfully. To restart it:

1. Look for the **Run** button or configuration in your IDE
2. Or use the terminal command that was working before

## 🔧 Troubleshooting

If you see the old black/white UI:
1. Make sure the application has fully restarted
2. **Hard refresh** your browser (Cmd+Shift+R on Mac)
3. Clear browser cache
4. Check that you're accessing `http://localhost:8080` (not a different port)

## ✨ Features to Explore

1. **Home Page** - Dashboard with stats
2. **Tenders** - Browse all government tenders
3. **Companies** - View company profiles
4. **Tender Details** - Click any tender to see full details and matching companies
5. **Company Details** - Click any company to see their profile and relevant tenders

The CSS and JavaScript files are ready at:
- `/src/main/resources/static/css/style.css`
- `/src/main/resources/static/js/main.js`

They just need the application to restart to load them!
