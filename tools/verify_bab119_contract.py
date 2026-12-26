#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 119 (Rules 1-21)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "餐饮", "炒", "点心", "盒饭",
    "艰苦", "口味", "粮食", "玫瑰",
    "美味", "烧", "烧烤", "食用",
    "甜品", "西餐", "显得", "饮食",
    "炸", "煮", "主食", "主席",
]

if __name__ == "__main__":
    verify_bab(119, OFFICIAL_20_WORDS)
