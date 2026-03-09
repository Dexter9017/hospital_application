package com.example.project;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ReportsActivity extends AppCompatActivity {

    private RecyclerView rvReports;
    private ReportAdapter adapter;
    private List<Report> reportList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reports);

        rvReports = findViewById(R.id.rvReports);
        rvReports.setLayoutManager(new LinearLayoutManager(this));

        reportList = new ArrayList<>();
        loadReports();

        adapter = new ReportAdapter(reportList);
        rvReports.setAdapter(adapter);
    }


    private void loadReports() {
        reportList.add(new Report(
            "Full Blood Count", 
            "Oct 20, 2023", 
            "Laboratory", 
            "Dr. Sarah Smith", 
            "FINAL", 
            "All parameters are within normal clinical range. Patient shows no signs of anemia or infection.", 
            "Hemoglobin: 14.5 g/dL"
        ));
        
        reportList.add(new Report(
            "Chest X-Ray", 
            "Oct 18, 2023", 
            "Radiology", 
            "Dr. Mike Ross", 
            "FINAL", 
            "Clear lung fields. No cardiomegaly or pleural effusion noted.", 
            "Normal"
        ));

        reportList.add(new Report(
            "Lipid Profile", 
            "Oct 15, 2023", 
            "Laboratory", 
            "Dr. John Doe", 
            "FINAL", 
            "Cholesterol levels are slightly elevated. Dietary modifications recommended.", 
            "Total Cholesterol: 210 mg/dL"
        ));


        reportList.add(new Report(
            "Oncology Scan",
            "Oct 24, 2023",
            "Oncology",
            "Dr. Gregory House",
            "CRITICAL",
            "Diagnosis: Advanced Stage 4 Cancer detected. Condition is terminal with multi-organ involvement. Patient is advised to settle personal affairs immediately.",
            "Life Expectancy: 3 Days"
        ));
    }
}