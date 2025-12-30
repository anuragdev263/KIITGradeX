package com.anurag.kiitgradex;



import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etSubjects, etCredits, etGradePoints, etPrevCGPA;
    Button btnCalculate;
    TextView tvResult;

    @SuppressLint("DefaultLocale")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etSubjects = findViewById(R.id.etSubjects);
        etCredits = findViewById(R.id.etCredits);
        etGradePoints = findViewById(R.id.etGradePoints);
        etPrevCGPA = findViewById(R.id.etPrevCGPA);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);

        btnCalculate.setOnClickListener(v -> {

            if (etCredits.getText().toString().isEmpty() ||
                    etGradePoints.getText().toString().isEmpty()) {
                Toast.makeText(MainActivity.this,
                        "Please enter all required fields",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            double totalCredits = Double.parseDouble(etCredits.getText().toString());
            double totalGradePoints = Double.parseDouble(etGradePoints.getText().toString());

            double gpa = totalGradePoints / totalCredits;

            String result = "GPA: " + String.format("%.2f", gpa);

            // CGPA Prediction (simple average model)
            if (!etPrevCGPA.getText().toString().isEmpty()) {
                double prevCGPA = Double.parseDouble(etPrevCGPA.getText().toString());
                double predictedCGPA = (prevCGPA + gpa) / 2;
                result += "\nPredicted CGPA: " + String.format("%.2f", predictedCGPA);
            }

            tvResult.setText(result);
        });
    }
}
