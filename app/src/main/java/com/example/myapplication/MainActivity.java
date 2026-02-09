package com.example.myapplication;

import android.os.Bundle;
import android.util.Log;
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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btn = findViewById(R.id.calc);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                doSolve();
            }
        });

    }

    public void doSolve() {
        TextView textView = findViewById(R.id.result);
        EditText editA = findViewById(R.id.editTextA);
        EditText editB = findViewById(R.id.editTextB);
        EditText editC = findViewById(R.id.editTextC);
        String string_a = editA.getText().toString();
        String string_b = editB.getText().toString();
        String string_c = editC.getText().toString();
        double a = 0;
        if(string_a.isEmpty()) {
            Toast.makeText(this, "Empty a!", Toast.LENGTH_LONG).show();
        } else if(string_b.isEmpty()) {
            Toast.makeText(this, "Empty b!", Toast.LENGTH_LONG).show();
        } else if(string_c.isEmpty()) {
            Toast.makeText(this, "Empty c!", Toast.LENGTH_LONG).show();
        } else {
            a = Double.parseDouble(string_a);  // 10.0
            // Log.d("RRRRR","double = "+a);
            double b = Double.parseDouble(string_b);
            double c = Double.parseDouble(string_c);
            double d = b * b - 4 * a * c;
            if (d > 0) {
                double x1 = -b + Math.sqrt(d) / (2 * a);
                double x2 = -b - Math.sqrt(d) / (2 * a);
                textView.setText("x1 = " + x1 + ",\n x2 = " + x2);
            } else if (d == 0) {
                double x = -b / (2 * a);
                textView.setText("x = " + x);
            } else {
                textView.setText(R.string.not_solve);
            }
        }
    }

}