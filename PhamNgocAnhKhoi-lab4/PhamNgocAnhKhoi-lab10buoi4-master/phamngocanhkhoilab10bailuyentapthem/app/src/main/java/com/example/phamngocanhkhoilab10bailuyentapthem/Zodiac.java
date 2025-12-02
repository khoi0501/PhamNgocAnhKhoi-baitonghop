package com.example.phamngocanhkhoilab10bailuyentapthem;

import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;

class Zodiac {

    private final int imageResId;
    private final int nameResId;
    private final int rangeResId;
    private final int descriptionResId;
    @ColorRes
    private final int accentColorResId;

    Zodiac(int imageResId,
           int nameResId,
           int rangeResId,
           int descriptionResId,
           @ColorRes int accentColorResId) {
        this.imageResId = imageResId;
        this.nameResId = nameResId;
        this.rangeResId = rangeResId;
        this.descriptionResId = descriptionResId;
        this.accentColorResId = accentColorResId;
    }

    int getImageResId() {
        return imageResId;
    }

    int getNameResId() {
        return nameResId;
    }

    int getRangeResId() {
        return rangeResId;
    }

    int getDescriptionResId() {
        return descriptionResId;
    }

    @ColorRes
    int getAccentColorResId() {
        return accentColorResId;
    }
}

