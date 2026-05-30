package com.example.goldzakatcalculator;

import android.os.Bundle;
import android.text.util.Linkify;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class AboutActivity extends AppCompatActivity {

    TextView txtAboutInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        Toolbar aboutToolbar = findViewById(R.id.aboutToolbar);
        setSupportActionBar(aboutToolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        aboutToolbar.setNavigationOnClickListener(v -> finish());

        txtAboutInfo = findViewById(R.id.txtAboutInfo);

        String aboutText =
                "App Name:\n" +
                        "Gold Zakat Calculator\n\n" +

                        "Developer Details:\n" +
                        "Name: NURQISTINA CHE HAMID\n" +
                        "Student Number: 2024943879\n" +
                        "Group: CDCS2405B\n" +
                        "Programme Code: CDCS240\n\n" +

                        "Application Information:\n" +
                        "This mobile application estimates zakat payment for gold keeping and gold wearing. " +
                        "Users enter gold weight, gold type, and current gold value per gram. " +
                        "The app calculates total gold value, zakat payable value, and total zakat.\n\n" +

                        "Formula Used:\n" +
                        "Total Gold Value = Weight x Gold Value per Gram\n" +
                        "Keep Category Uruf = 85 grams\n" +
                        "Wear Category Uruf = 200 grams\n" +
                        "Gold Above Uruf = Weight - Uruf\n" +
                        "If Gold Above Uruf is negative, it becomes 0\n" +
                        "Zakat Payable Value = Gold Above Uruf x Gold Value per Gram\n" +
                        "Total Zakat = Zakat Payable Value x 2.5%\n\n" +

                        "Website / GitHub URL:\n" +
                        "https://github.com/nurqistinachehamid/gold-zakat-calculator\n\n" +

                        "Copyright Statement:\n" +
                        "Copyright © 2026 Gold Zakat Calculator. All rights reserved.";

        txtAboutInfo.setText(aboutText);
        Linkify.addLinks(txtAboutInfo, Linkify.WEB_URLS);
    }
}