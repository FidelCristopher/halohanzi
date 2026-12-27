#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 143 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "表面", "差距", "长途", "超速",
    "彻底", "处", "当中", "地理",
    "地位", "方", "久远", "距",
    "空间", "空中", "面", "深远",
    "位于", "位置", "沿", "中心",
]

if __name__ == "__main__":
    verify_bab(143, OFFICIAL_20_WORDS)
