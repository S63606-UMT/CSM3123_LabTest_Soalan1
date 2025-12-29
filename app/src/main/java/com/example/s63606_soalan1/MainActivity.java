package com.example.s63606_soalan1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etBillAmount;
    private RadioGroup rgTipPercent;
    private Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        etBillAmount = findViewById(R.id.etBillAmount);
        rgTipPercent = findViewById(R.id.rgTipPercent);
        btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTip();
            }
        });
    }

    private void calculateTip() {
        String billStr = etBillAmount.getText().toString();
        if (billStr.isEmpty()) {
            Toast.makeText(this, "Please enter a bill amount", Toast.LENGTH_SHORT).show();
            return;
        }
        double billAmount = Double.parseDouble(billStr);
        if (billAmount <= 0) {
            Toast.makeText(this, "Bill amount must be greater than 0.", Toast.LENGTH_SHORT).show();
            return;
        }
        int selectedId = rgTipPercent.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Please select a tip percentage", Toast.LENGTH_SHORT).show();
            return;
        }

        double percentage = 0;
        if (selectedId == R.id.rb5) {
            percentage = 0.05;
        } else if (selectedId == R.id.rb10) {
            percentage = 0.10;
        } else if (selectedId == R.id.rb15) {
            percentage = 0.15;
        }
        double tipAmount = billAmount * percentage;

        String result = "Tip Amount: $" + tipAmount;
        Toast.makeText(this, result, Toast.LENGTH_SHORT).show();
    }
}