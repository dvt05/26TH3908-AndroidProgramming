package com.example.tinhtong;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void XuLyCong(View view) {
        EditText edtA = findViewById(R.id.edtA);
        EditText edtB = findViewById(R.id.edtB);
        EditText edtKQ = findViewById(R.id.edtKQ);

        String strA = edtA.getText().toString().trim();
        String strB = edtB.getText().toString().trim();

        if (strA.isEmpty() || strB.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ số a và b", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double soA = Double.parseDouble(strA);
            double soB = Double.parseDouble(strB);
            double tong = soA + soB;
            edtKQ.setText(String.valueOf(tong));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Dữ liệu không hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }
}
