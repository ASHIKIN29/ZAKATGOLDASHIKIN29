package com.example.zakatgold;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

public class MainActivity extends AppCompatActivity {


    EditText etGoldWeight, etGoldValue;
    Button btnCalculate, btnReset;
    TextView tvResult;

    Spinner spinnerGoldType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        etGoldWeight = findViewById(R.id.etGoldWeight);
        etGoldValue = findViewById(R.id.etGoldValue);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset = findViewById(R.id.btnReset);
        tvResult = findViewById(R.id.tvResult);

        spinnerGoldType = findViewById(R.id.spinnerGoldType);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.gold_types,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGoldType.setAdapter(adapter);



        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateGold();
            }
        });


        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    // In MainActivity.java

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if (itemId == R.id.menu_about) {
            // THIS IS THE CODE TO START THE ABOUT ACTIVITY
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
            return true; // Return true to indicate the click was handled

        } else if (itemId == R.id.menu_share) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Check out this Zakat Gold Calculator app! https://github.com/ASHIKIN29/ZAKATGOLDASHIKIN29");
            startActivity(Intent.createChooser(shareIntent, "Share using"));
            return true;
        } else {
            return super.onOptionsItemSelected(item);
        }
    }


    private void calculateGold() {

        String goldWeightStr = etGoldWeight.getText().toString();
        String goldValueStr = etGoldValue.getText().toString();


        if (!goldWeightStr.isEmpty() && !goldValueStr.isEmpty()) {

            double goldWeight = Double.parseDouble(goldWeightStr);
            double goldValue = Double.parseDouble(goldValueStr);


            double totalValue = goldWeight * goldValue;

            // Get selected type
            String type = spinnerGoldType.getSelectedItem().toString();

            // Determine uruf (X)
            double uruf = type.equalsIgnoreCase("Keep") ? 85 : 200;

            // Calculate gold above uruf
            double goldAboveUruf = goldWeight - uruf;
            if (goldAboveUruf < 0) goldAboveUruf = 0;

            // Calculate zakat payable & total zakat
            double zakatPayable = goldAboveUruf * goldValue;
            double totalZakat = zakatPayable * 0.025;



            tvResult.setText(
                    "Total Gold Value: RM " + totalValue +
                    "\nGold Above Uruf: " + goldAboveUruf + " g" +
                    "\nZakat Payable Value: RM " + zakatPayable +
                    "\nTotal Zakat (2.5%): RM " + totalZakat
            );

        } else {

            tvResult.setText("Please enter both gold weight and value.");
        }
    }


    private void resetFields() {
        // Clear the input fields and result TextView
        etGoldWeight.setText("");
        etGoldValue.setText("");
        tvResult.setText("");
    }
}
