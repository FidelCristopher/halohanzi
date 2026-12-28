package com.example.chineselearning.data.repository

import com.example.chineselearning.data.model.UnitCourse

/**
 * Aggregated HaloHanzi New HSK 6 Units (Bab 186 - Bab 275).
 */
val hsk6Units: List<UnitCourse> by lazy {
    hsk6UnitsPart1 + hsk6UnitsPart2
}
