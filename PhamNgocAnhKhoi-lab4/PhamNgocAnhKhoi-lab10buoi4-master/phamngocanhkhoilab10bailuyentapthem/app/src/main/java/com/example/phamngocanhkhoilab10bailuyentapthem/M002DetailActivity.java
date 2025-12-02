package com.example.phamngocanhkhoilab10bailuyentapthem;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.ColorRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;

public class M002DetailActivity extends AppCompatActivity {

    public static final String EXTRA_IMAGE_RES = "extra_image_res";
    public static final String EXTRA_NAME_RES = "extra_name_res";
    public static final String EXTRA_RANGE_RES = "extra_range_res";
    public static final String EXTRA_DESCRIPTION_RES = "extra_description_res";
    public static final String EXTRA_COLOR_RES = "extra_color_res";

    private ImageView imgDetail;
    private TextView tvName;
    private TextView tvRange;
    private TextView tvDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.m002_act_detail);
        bindViews();
        renderFromIntent();
    }

    private void bindViews() {
        imgDetail = findViewById(R.id.imgDetailZodiac);
        tvName = findViewById(R.id.tvDetailName);
        tvRange = findViewById(R.id.tvDetailRange);
        tvDescription = findViewById(R.id.tvDetailDescription);
        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());
    }

    private void renderFromIntent() {
        int imageRes = getIntent().getIntExtra(EXTRA_IMAGE_RES, R.drawable.ic_zodiac_symbol);
        int nameRes = getIntent().getIntExtra(EXTRA_NAME_RES, R.string.zodiac_name_aries);
        int rangeRes = getIntent().getIntExtra(EXTRA_RANGE_RES, R.string.zodiac_range_aries);
        int descriptionRes = getIntent().getIntExtra(EXTRA_DESCRIPTION_RES, R.string.zodiac_desc_aries);
        @ColorRes int colorRes = getIntent().getIntExtra(EXTRA_COLOR_RES, R.color.zodiacAries);

        imgDetail.setImageResource(imageRes);
        tintImage(imgDetail, colorRes);
        tvName.setText(nameRes);
        tvRange.setText(rangeRes);
        tvDescription.setText(descriptionRes);
    }

    private void tintImage(ImageView view, @ColorRes int colorRes) {
        if (view == null) return;
        view.setBackground(ContextCompat.getDrawable(this, R.drawable.zodiac_circle_bg));
        if (view.getBackground() != null) {
            DrawableCompat.setTint(view.getBackground().mutate(), ContextCompat.getColor(this, colorRes));
        }
    }
}

