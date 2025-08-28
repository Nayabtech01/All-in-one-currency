//package com.nayab.mycurrencyconverter;
//
//import android.os.Bundle;
//
//import androidx.activity.EdgeToEdge;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.core.graphics.Insets;
//import androidx.core.view.ViewCompat;
//import androidx.core.view.WindowInsetsCompat;
//
//public class MainActivity extends AppCompatActivity {
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_main);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.tvTitle), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
//    }
//}



//
//package com.nayab.mycurrencyconverter;
//
//import android.os.Bundle;
//import android.view.View;
//import android.widget.*;
//import androidx.appcompat.app.AppCompatActivity;
//
//import java.util.HashMap;
//
//public class MainActivity extends AppCompatActivity {
//
//    Spinner spinnerFrom, spinnerTo;
//    EditText etAmount;
//    TextView tvResult;
//    ImageButton btnSwap;  // Changed from Button to ImageButton
//    Button btnConvert;
//    ProgressBar progressBar;
//
//    HashMap<String, Double> currencyRates;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_main);
//
//        // Linking views with IDs
//        spinnerFrom = findViewById(R.id.spinnerFrom);
//        spinnerTo = findViewById(R.id.spinnerTo);
//        etAmount = findViewById(R.id.etAmount);
//        tvResult = findViewById(R.id.tvResult);
//        btnSwap = findViewById(R.id.btnSwap); // ImageButton
//        btnConvert = findViewById(R.id.btnConvert);
//        progressBar = findViewById(R.id.progressBar);
//
//        // List of currencies
//        String[] currencies = {"USD", "INR", "PKR", "EUR", "GBP", "AED", "SAR", "JPY", "CNY", "AUD", "CAD", "CHF"};
//
//        // Setting adapter for spinners
//        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, currencies);
//        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
//        spinnerFrom.setAdapter(adapter);
//        spinnerTo.setAdapter(adapter);
//
//        // Currency rates based on USD
//        currencyRates = new HashMap<>();
//        currencyRates.put("USD", 1.0);
//        currencyRates.put("INR", 83.0);
//        currencyRates.put("PKR", 277.0);
//        currencyRates.put("EUR", 0.92);
//        currencyRates.put("GBP", 0.79);
//        currencyRates.put("AED", 3.67);
//        currencyRates.put("SAR", 3.75);
//        currencyRates.put("JPY", 146.0);
//        currencyRates.put("CNY", 7.15);
//        currencyRates.put("AUD", 1.54);
//        currencyRates.put("CAD", 1.35);
//        currencyRates.put("CHF", 0.88);
//
//        // Swap button functionality
//        btnSwap.setOnClickListener(v -> {
//            int fromPos = spinnerFrom.getSelectedItemPosition();
//            int toPos = spinnerTo.getSelectedItemPosition();
//            spinnerFrom.setSelection(toPos);
//            spinnerTo.setSelection(fromPos);
//        });
//
//        // Convert button functionality
//        btnConvert.setOnClickListener(v -> {
//            String amountStr = etAmount.getText().toString().trim();
//            if (amountStr.isEmpty()) {
//                Toast.makeText(MainActivity.this, "Enter amount", Toast.LENGTH_SHORT).show();
//                return;
//            }
//
//            progressBar.setVisibility(View.VISIBLE);
//
//            double amount = Double.parseDouble(amountStr);
//            String fromCurrency = spinnerFrom.getSelectedItem().toString();
//            String toCurrency = spinnerTo.getSelectedItem().toString();
//
//            double fromRate = currencyRates.get(fromCurrency);
//            double toRate = currencyRates.get(toCurrency);
//
//            double result = amount * (toRate / fromRate);
//
//            progressBar.setVisibility(View.GONE);
//            tvResult.setText(String.format("%.2f %s", result, toCurrency));
//
//        });
//    }
//}


package com.nayab.mycurrencyconverter;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerFrom, spinnerTo;
    EditText etAmount;
    TextView tvResult;
    ImageButton btnSwap;
    ProgressBar progressBar;

    HashMap<String, Double> currencyRates;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Linking views with IDs
        spinnerFrom = findViewById(R.id.spinnerFrom);
        spinnerTo = findViewById(R.id.spinnerTo);
        etAmount = findViewById(R.id.etAmount);
        tvResult = findViewById(R.id.tvResult);
        btnSwap = findViewById(R.id.btnSwap);
        progressBar = findViewById(R.id.progressBar);

        // List of currencies
        String[] currencies = {"USD", "INR", "PKR", "EUR", "GBP", "AED", "SAR", "JPY", "CNY", "AUD", "CAD", "CHF"};

        // Setting adapter for spinners
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, currencies);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);

        // Currency rates based on USD
        currencyRates = new HashMap<>();
        currencyRates.put("USD", 1.0);
        currencyRates.put("INR", 83.0);
        currencyRates.put("PKR", 277.0);
        currencyRates.put("EUR", 0.92);
        currencyRates.put("GBP", 0.79);
        currencyRates.put("AED", 3.67);
        currencyRates.put("SAR", 3.75);
        currencyRates.put("JPY", 146.0);
        currencyRates.put("CNY", 7.15);
        currencyRates.put("AUD", 1.54);
        currencyRates.put("CAD", 1.35);
        currencyRates.put("CHF", 0.88);

        // Swap button functionality
        btnSwap.setOnClickListener(v -> {
            int fromPos = spinnerFrom.getSelectedItemPosition();
            int toPos = spinnerTo.getSelectedItemPosition();
            spinnerFrom.setSelection(toPos);
            spinnerTo.setSelection(fromPos);
        });

        // Add TextWatcher for auto conversion on amount change
        etAmount.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateAndDisplayResult();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Spinner change listener
        spinnerFrom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                calculateAndDisplayResult();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        spinnerTo.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                calculateAndDisplayResult();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void calculateAndDisplayResult() {
        String amountStr = etAmount.getText().toString().trim();
        if (amountStr.isEmpty()) {
            tvResult.setText("");
            return;
        }

        progressBar.setVisibility(android.view.View.VISIBLE);

        double amount = Double.parseDouble(amountStr);
        String fromCurrency = spinnerFrom.getSelectedItem().toString();
        String toCurrency = spinnerTo.getSelectedItem().toString();

        double fromRate = currencyRates.get(fromCurrency);
        double toRate = currencyRates.get(toCurrency);

        double result = amount * (toRate / fromRate);

        progressBar.setVisibility(android.view.View.GONE);
        tvResult.setText(String.format("%.2f %s", result, toCurrency));
    }
}