package com.example.goldzakatcalculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    EditText edtWeight, edtGoldValue;
    RadioButton radioKeep, radioWear;
    Button btnCalculate, btnReset;
    TextView txtResult;

    String appUrl = "https://github.com/nurqistinachehamid/gold-zakat-calculator";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        edtWeight = findViewById(R.id.edtWeight);
        edtGoldValue = findViewById(R.id.edtGoldValue);
        radioKeep = findViewById(R.id.radioKeep);
        radioWear = findViewById(R.id.radioWear);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset = findViewById(R.id.btnReset);
        txtResult = findViewById(R.id.txtResult);

        btnCalculate.setOnClickListener(v -> calculateZakat());

        btnReset.setOnClickListener(v -> {
            edtWeight.setText("");
            edtGoldValue.setText("");
            radioKeep.setChecked(false);
            radioWear.setChecked(false);
            txtResult.setText("Result will appear here after calculation.");
        });
    }

    private void calculateZakat() {
        String weightText = edtWeight.getText().toString().trim();
        String valueText = edtGoldValue.getText().toString().trim();

        if (weightText.isEmpty()) {
            edtWeight.setError("Please enter gold weight.");
            Toast.makeText(this, "Please enter gold weight.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (valueText.isEmpty()) {
            edtGoldValue.setError("Please enter current gold value.");
            Toast.makeText(this, "Please enter current gold value.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!radioKeep.isChecked() && !radioWear.isChecked()) {
            Toast.makeText(this, "Please select gold type: Keep or Wear.", Toast.LENGTH_SHORT).show();
            return;
        }

        double weight = Double.parseDouble(weightText);
        double pricePerGram = Double.parseDouble(valueText);

        if (weight <= 0) {
            edtWeight.setError("Weight must be greater than 0.");
            return;
        }

        if (pricePerGram <= 0) {
            edtGoldValue.setError("Gold value must be greater than 0.");
            return;
        }

        String type;
        double uruf;

        if (radioKeep.isChecked()) {
            type = "Keep";
            uruf = 85;
        } else {
            type = "Wear";
            uruf = 200;
        }

        double totalGoldValue = weight * pricePerGram;
        double goldAboveUruf = weight - uruf;

        if (goldAboveUruf < 0) {
            goldAboveUruf = 0;
        }

        double zakatPayableValue = goldAboveUruf * pricePerGram;
        double totalZakat = zakatPayableValue * 0.025;

        DecimalFormat df = new DecimalFormat("#,##0.00");

        String result =
                "Gold Type: " + type + "\n\n" +
                        "Total Gold Value:\nRM " + df.format(totalGoldValue) + "\n\n" +
                        "Gold Above Uruf:\n" + df.format(goldAboveUruf) + " gram\n\n" +
                        "Zakat Payable Value:\nRM " + df.format(zakatPayableValue) + "\n\n" +
                        "Total Zakat:\nRM " + df.format(totalZakat);

        txtResult.setText(result);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_share) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT,
                    "Check out my Gold Zakat Calculator app: " + appUrl);
            startActivity(Intent.createChooser(shareIntent, "Share Application URL"));
            return true;
        }

        if (id == R.id.menu_about) {
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}