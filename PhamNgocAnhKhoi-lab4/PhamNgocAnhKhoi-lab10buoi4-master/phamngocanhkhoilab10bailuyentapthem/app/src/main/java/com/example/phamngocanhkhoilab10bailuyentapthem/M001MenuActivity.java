package com.example.phamngocanhkhoilab10bailuyentapthem;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;

import java.util.List;

public class M001MenuActivity extends AppCompatActivity {

    private final List<Zodiac> zodiacList = ZodiacRepository.getAll();
    private ImageView imgSelected;
    private TextView tvSelectedName;
    private TextView tvSelectedRange;
    private TextView tvSelectedDescription;
    private Button btnSeeMore;
    private ImageView[] circleViews;
    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.m001_act_menu);
        bindViews();
        setupCircleClicks();
        showZodiac(0);
        btnSeeMore.setOnClickListener(v -> openDetailScreen(zodiacList.get(currentIndex)));
    }

    private void bindViews() {
        imgSelected = findViewById(R.id.imgSelectedZodiac);
        tvSelectedName = findViewById(R.id.tvSelectedName);
        tvSelectedRange = findViewById(R.id.tvSelectedRange);
        tvSelectedDescription = findViewById(R.id.tvSelectedDescription);
        btnSeeMore = findViewById(R.id.btnSeeMore);
    }

    private void setupCircleClicks() {
        int[] ids = {
                R.id.imgAries,
                R.id.imgTaurus,
                R.id.imgGemini,
                R.id.imgCancer,
                R.id.imgLeo,
                R.id.imgVirgo,
                R.id.imgLibra,
                R.id.imgScorpio,
                R.id.imgSagittarius,
                R.id.imgCapricorn,
                R.id.imgAquarius,
                R.id.imgPisces
        };
        circleViews = new ImageView[ids.length];
        for (int i = 0; i < ids.length; i++) {
            final int index = i;
            ImageView view = findViewById(ids[i]);
            circleViews[i] = view;
            view.setImageResource(zodiacList.get(i).getImageResId());
            view.setOnClickListener(v -> showZodiac(index));
        }
    }

    private void showZodiac(int index) {
        currentIndex = index;
        Zodiac zodiac = zodiacList.get(index);
        imgSelected.setImageResource(zodiac.getImageResId());
        tvSelectedName.setText(zodiac.getNameResId());
        tvSelectedRange.setText(zodiac.getRangeResId());
        tvSelectedDescription.setText(zodiac.getDescriptionResId());
        tintAsBadge(imgSelected, zodiac.getAccentColorResId());
        updateCircleStates(index);
    }

    private void updateCircleStates(int indexSelected) {
        for (int i = 0; i < circleViews.length; i++) {
            ImageView view = circleViews[i];
            view.setAlpha(i == indexSelected ? 1f : 0.45f);
            view.setScaleX(i == indexSelected ? 1.1f : 1f);
            view.setScaleY(i == indexSelected ? 1.1f : 1f);
        }
    }

    private void tintAsBadge(ImageView imageView, int colorRes) {
        Drawable background = ContextCompat.getDrawable(this, R.drawable.zodiac_circle_bg);
        if (background == null) {
            return;
        }
        Drawable wrapped = DrawableCompat.wrap(background.mutate());
        DrawableCompat.setTint(wrapped, ContextCompat.getColor(this, colorRes));
        imageView.setBackground(wrapped);
    }

    private void openDetailScreen(Zodiac zodiac) {
        Intent intent = new Intent(this, M002DetailActivity.class);
        intent.putExtra(M002DetailActivity.EXTRA_IMAGE_RES, zodiac.getImageResId());
        intent.putExtra(M002DetailActivity.EXTRA_NAME_RES, zodiac.getNameResId());
        intent.putExtra(M002DetailActivity.EXTRA_RANGE_RES, zodiac.getRangeResId());
        intent.putExtra(M002DetailActivity.EXTRA_DESCRIPTION_RES, zodiac.getDescriptionResId());
        intent.putExtra(M002DetailActivity.EXTRA_COLOR_RES, zodiac.getAccentColorResId());
        startActivity(intent);
    }
}

