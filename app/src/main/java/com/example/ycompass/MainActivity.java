package com.example.ycompass;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText txtPrelim, txtMidterm, txtPreFinal, txtFinal;
    private TextView tvGWA;
    private Button btnCompute, btnClear;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtPrelim = findViewById(R.id.txtPrelim);
        txtMidterm = findViewById(R.id.txtMidterm);
        txtPreFinal = findViewById(R.id.txtPreFinal);
        txtFinal = findViewById(R.id.txtFinal);
        tvGWA = findViewById(R.id.tvGWA);
        btnCompute = findViewById(R.id.btnCompute);
        btnClear = findViewById(R.id.btnClear);


        btnCompute.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateGWA();
            }
        });


        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtPrelim.setText("");
                txtMidterm.setText("");
                txtPreFinal.setText("");
                txtFinal.setText("");
                tvGWA.setText("");
            }
        });
    }

    private void calculateGWA() {
        try {
            double prelim = Double.parseDouble(txtPrelim.getText().toString());
            double midterm = Double.parseDouble(txtMidterm.getText().toString());
            double prefinal = Double.parseDouble(txtPreFinal.getText().toString());
            double Final = Double.parseDouble(txtFinal.getText().toString());

            double result = (prelim * 0.20) + (midterm * 0.20) + (prefinal * 0.20) + (Final * 0.40) ;

            tvGWA.setText(String.format("%.2f", result));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid grades in all fields", Toast.LENGTH_SHORT).show();
        }
    }
}