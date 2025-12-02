package com.example.phamngocanhkhoilab10bailuyentapthem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class ZodiacRepository {

    private ZodiacRepository() {
    }

    static List<Zodiac> getAll() {
        List<Zodiac> result = new ArrayList<>();
        result.add(new Zodiac(
                R.drawable.hinhcungbachduong,
                R.string.zodiac_name_aries,
                R.string.zodiac_range_aries,
                R.string.zodiac_desc_aries,
                R.color.zodiacAries));
        result.add(new Zodiac(
                R.drawable.hinhcungkimnguu,
                R.string.zodiac_name_taurus,
                R.string.zodiac_range_taurus,
                R.string.zodiac_desc_taurus,
                R.color.zodiacTaurus));
        result.add(new Zodiac(
                R.drawable.hinhcungsontu,
                R.string.zodiac_name_gemini,
                R.string.zodiac_range_gemini,
                R.string.zodiac_desc_gemini,
                R.color.zodiacGemini));
        result.add(new Zodiac(
                R.drawable.hinhcungcugiai,
                R.string.zodiac_name_cancer,
                R.string.zodiac_range_cancer,
                R.string.zodiac_desc_cancer,
                R.color.zodiacCancer));
        result.add(new Zodiac(
                R.drawable.hinhanhcungsutu,
                R.string.zodiac_name_leo,
                R.string.zodiac_range_leo,
                R.string.zodiac_desc_leo,
                R.color.zodiacLeo));
        result.add(new Zodiac(
                R.drawable.hinhanhcungxunu,
                R.string.zodiac_name_virgo,
                R.string.zodiac_range_virgo,
                R.string.zodiac_desc_virgo,
                R.color.zodiacVirgo));
        result.add(new Zodiac(
                R.drawable.hinhanhcungthienbinh,
                R.string.zodiac_name_libra,
                R.string.zodiac_range_libra,
                R.string.zodiac_desc_libra,
                R.color.zodiacLibra));
        result.add(new Zodiac(
                R.drawable.hinhanhcungbocap,
                R.string.zodiac_name_scorpio,
                R.string.zodiac_range_scorpio,
                R.string.zodiac_desc_scorpio,
                R.color.zodiacScorpio));
        result.add(new Zodiac(
                R.drawable.hinhanhcungnhanma,
                R.string.zodiac_name_sagittarius,
                R.string.zodiac_range_sagittarius,
                R.string.zodiac_desc_sagittarius,
                R.color.zodiacSagittarius));
        result.add(new Zodiac(
                R.drawable.hinhanhcungmaket,
                R.string.zodiac_name_capricorn,
                R.string.zodiac_range_capricorn,
                R.string.zodiac_desc_capricorn,
                R.color.zodiacCapricorn));
        result.add(new Zodiac(
                R.drawable.hinhanhcungbaobinh,
                R.string.zodiac_name_aquarius,
                R.string.zodiac_range_aquarius,
                R.string.zodiac_desc_aquarius,
                R.color.zodiacAquarius));
        result.add(new Zodiac(
                R.drawable.hinhsongngu,
                R.string.zodiac_name_pisces,
                R.string.zodiac_range_pisces,
                R.string.zodiac_desc_pisces,
                R.color.zodiacPisces));
        return Collections.unmodifiableList(result);
    }
}

