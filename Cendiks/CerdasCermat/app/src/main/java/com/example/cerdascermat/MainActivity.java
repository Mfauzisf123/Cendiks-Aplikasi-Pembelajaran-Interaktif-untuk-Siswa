package com.example.cerdascermat;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button btnMulai, btnTryOut;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnMulai = findViewById(R.id.btnMulai);
        btnTryOut = findViewById(R.id.btnTryOut);

        btnMulai.setOnClickListener(v ->
                Toast.makeText(this, "Mulai permainan!", Toast.LENGTH_SHORT).show());

        btnTryOut.setOnClickListener(v ->
                Toast.makeText(this, "Masuk ke mode Try Out!", Toast.LENGTH_SHORT).show());
    }
}
