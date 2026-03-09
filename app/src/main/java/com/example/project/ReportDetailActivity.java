package com.example.project;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;

public class ReportDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_detail);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        Report report = (Report) getIntent().getSerializableExtra("report");

        if (report != null) {
            TextView tvTitle = findViewById(R.id.tvDetailTitle);
            TextView tvDate = findViewById(R.id.tvDetailDate);
            TextView tvStatus = findViewById(R.id.tvDetailStatus);
            TextView tvDoctor = findViewById(R.id.tvDetailDoctor);
            TextView tvValue = findViewById(R.id.tvDetailValue);
            TextView tvDescription = findViewById(R.id.tvDetailDescription);
            MaterialButton btnDownload = findViewById(R.id.btnDownloadReport);
            LinearLayout layoutGraveyards = findViewById(R.id.layoutGraveyards);
            LinearLayout listGraveyards = findViewById(R.id.listGraveyards);

            tvTitle.setText(report.getTitle());
            tvDate.setText(report.getDate());
            tvStatus.setText(report.getStatus());
            tvDoctor.setText(report.getDoctorName());
            tvValue.setText(report.getResultValue());
            tvDescription.setText(report.getDescription());

            // Handle critical warning logic
            if ("CRITICAL".equals(report.getStatus())) {
                tvStatus.setTextColor(Color.RED);
                tvValue.setTextColor(Color.RED);
                btnDownload.setBackgroundColor(Color.RED);
                btnDownload.setText("WARNING: 3 DAYS TO LIVE");
                
                // Show graveyards with map buttons
                layoutGraveyards.setVisibility(View.VISIBLE);
                listGraveyards.removeAllViews(); // Clear existing if any
                addGraveyardRow(listGraveyards, "Kalpalli Cemetery", "Cantonment, Bangalore");
                addGraveyardRow(listGraveyards, "Hosur Road Cemetery", "Lakkasandra, Bangalore");
                addGraveyardRow(listGraveyards, "Wilson Garden Cemetery", "Wilson Garden, Bangalore");
                addGraveyardRow(listGraveyards, "Mysore Road Cemetery", "Mysore Road, Bangalore");
                addGraveyardRow(listGraveyards, "Hebbal Cemetery", "Hebbal, Bangalore");
                addGraveyardRow(listGraveyards, "Chamarajpet Burial Ground", "Chamarajpet, Bangalore");

                btnDownload.setOnClickListener(v -> {
                    Toast.makeText(this, "EMERGENCY: Contact Dr. House immediately!", Toast.LENGTH_LONG).show();
                });
            } else {
                layoutGraveyards.setVisibility(View.GONE);
                btnDownload.setOnClickListener(v -> {
                    Toast.makeText(this, "Downloading PDF...", Toast.LENGTH_SHORT).show();
                });
            }
        }
    }

    private void addGraveyardRow(LinearLayout container, String name, String location) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(0, 12, 0, 12);
        row.setGravity(Gravity.CENTER_VERTICAL);

        TextView tv = new TextView(this);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f);
        tv.setLayoutParams(params);
        tv.setText("• " + name + "\n  " + location);
        tv.setTextColor(Color.BLACK);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        
        MaterialButton btnMap = new MaterialButton(this, null, com.google.android.material.R.attr.materialButtonOutlinedStyle);
        btnMap.setText("Locate");
        btnMap.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        btnMap.setPadding(12, 0, 12, 0);
        btnMap.setStrokeColorResource(android.R.color.holo_red_dark);
        btnMap.setTextColor(Color.RED);
        
        btnMap.setOnClickListener(v -> {
            Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(name + " " + location));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            startActivity(mapIntent);
        });

        row.addView(tv);
        row.addView(btnMap);
        container.addView(row);
    }
}