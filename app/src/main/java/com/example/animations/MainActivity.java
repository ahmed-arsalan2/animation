package com.example.animations;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    TextView txtanim;
    Button btnrotate, btntranslate, btnscale, btnalpha;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        txtanim = findViewById(R.id.txtanim);
        btnrotate = findViewById(R.id.btnrotate);
        btnalpha = findViewById(R.id.btnalpha);
        btnscale = findViewById(R.id.btnscale);
        btntranslate = findViewById(R.id.btntranslate);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btntranslate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Animation move = AnimationUtils.loadAnimation(getApplicationContext(),R.anim.move);
                txtanim.startAnimation(move);
            }
        });
        btnalpha.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Animation alpha = AnimationUtils.loadAnimation(getApplicationContext(),R.anim.alpha);
                txtanim.startAnimation(alpha);
            }
        });
        btnrotate.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Animation rotate = AnimationUtils.loadAnimation(getApplicationContext(),R.anim.rotate);
                txtanim.startAnimation(rotate);
            }
        });
        btnscale.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Animation scale = AnimationUtils.loadAnimation(getApplicationContext(),R.anim.scale);
                txtanim.startAnimation(scale);
            }
        });

    }
}