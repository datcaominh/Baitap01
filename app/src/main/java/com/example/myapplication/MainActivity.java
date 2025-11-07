package com.example.baitap01;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // UI components cho bài 5
    private EditText edtInput;
    private Button btnProcess;
    private TextView tvOutput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ===== BÀI 4: XỬ LÝ MẢNG SỐ =====
        ArrayList<Integer> numbers = new ArrayList<>();
        // Thêm dữ liệu mẫu
        numbers.add(10);
        numbers.add(15);
        numbers.add(22);
        numbers.add(33);
        numbers.add(40);

        // Lặp qua mảng và log số chẵn/lẻ
        for (int num : numbers) {
            if (num % 2 == 0) {
                Log.d("SO_CHAN", "Số chẵn: " + num);
            } else {
                Log.d("SO_LE", "Số lẻ: " + num);
            }
        }

        // ===== BÀI 5: NHẬP CHUỖI, ĐẢO NGƯỢC, IN HOA =====
        edtInput = findViewById(R.id.edtInput);
        btnProcess = findViewById(R.id.btnProcess);
        tvOutput = findViewById(R.id.tvOutput);

        btnProcess.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = edtInput.getText().toString().trim();

                // Hiển thị lên TextView
                tvOutput.setText(input);

                // Đảo ngược và in hoa
                String reversed = reverseAndUpper(input);

                // Hiển thị Toast
                Toast.makeText(MainActivity.this, reversed, Toast.LENGTH_LONG).show();
            }
        });
    }

    /**
     * Hàm đảo ngược chuỗi theo từ và in hoa
     * Ví dụ: "I LOVE YOU" -> "YOU LOVE I"
     */
    private String reverseAndUpper(String str) {
        if (str.isEmpty()) return "";

        // Tách chuỗi thành mảng từ
        String[] words = str.split("\\s+");

        // Đảo ngược mảng từ
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i != 0) sb.append(" ");
        }

        // In hoa
        return sb.toString().toUpperCase();
    }
}
