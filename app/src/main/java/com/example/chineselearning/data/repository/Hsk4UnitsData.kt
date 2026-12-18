package com.example.chineselearning.data.repository

import com.example.chineselearning.data.model.UnitCourse

/**
 * Aggregated HaloHanzi New HSK 4 Units (Bab 56 - Bab 105).
 */
val hsk4Units: List<UnitCourse> by lazy {
    hsk4UnitsPart1 + hsk4UnitsPart2
}
