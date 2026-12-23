package com.example.chineselearning.data.repository

import com.example.chineselearning.data.model.UnitCourse

/**
 * Aggregated HaloHanzi New HSK 5 Units (Bab 106 - Bab 185).
 */
val hsk5Units: List<UnitCourse> by lazy {
    hsk5UnitsPart1 + hsk5UnitsPart2
}
