package com.example.tinhbmi;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText edtWeight;
    private EditText edtHeight;
    private Button btnCalculate;
    private TextView tvBmi;
    private TextView tvCategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtWeight = findViewById(R.id.edtWeight);
        edtHeight = findViewById(R.id.edtHeight);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvBmi = findViewById(R.id.tvBmi);
        tvCategory = findViewById(R.id.tvCategory);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String strWeight = edtWeight.getText().toString().trim();
                String strHeight = edtHeight.getText().toString().trim();

                if (strWeight.isEmpty() || strHeight.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Vui lòng nhập cân nặng và chiều cao", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    double weightKg = Double.parseDouble(strWeight);
                    double heightCm = Double.parseDouble(strHeight);

                    if (weightKg <= 0 || heightCm <= 0) {
                        Toast.makeText(MainActivity.this, "Cân nặng và chiều cao phải lớn hơn 0", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    double heightM = heightCm / 100.0;
                    double bmi = weightKg / (heightM * heightM);

                    tvBmi.setText(String.format(Locale.US, "%.2f", bmi));
                    tvCategory.setText(phanLoaiWHO(bmi));
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Dữ liệu không hợp lệ", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private String phanLoaiWHO(double bmi) {
        if (bmi < 18.5) {
            return "Cân nặng thấp (gầy)";
        } else if (bmi < 25.0) {
            return "Bình thường";
        } else if (bmi < 30.0) {
            return "Tiền béo phì (Thừa cân)";
        } else if (bmi < 35.0) {
            return "Béo phì độ I";
        } else if (bmi < 40.0) {
            return "Béo phì độ II";
        } else {
            return "Béo phì độ III";
        }
    }
}
