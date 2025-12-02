package com.example.phamngocanhkhoilab2bt1;

import android.os.Bundle;
import android.graphics.Color;
import android.widget.ImageView;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        View root = findViewById(R.id.main);
        ImageView iconView = findViewById(R.id.iconView);

        int[] backgroundColors = new int[] {
                Color.parseColor("#F44336"),
                Color.parseColor("#9C27B0"),
                Color.parseColor("#03A9F4"),
                Color.parseColor("#4CAF50"),
                Color.parseColor("#FFC107")
        };

        int[] iconResIds = new int[] {
                R.drawable.cho,
                R.drawable.meo,
                R.drawable.chim
        };

        Random random = new Random();
        int color = backgroundColors[random.nextInt(backgroundColors.length)];
        int icon = iconResIds[random.nextInt(iconResIds.length)];

        root.setBackgroundColor(color);
        iconView.setImageResource(icon);
    }
}