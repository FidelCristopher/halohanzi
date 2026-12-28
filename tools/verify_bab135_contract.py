#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 135 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "称", "非洲", "恢复", "捡",
    "精力", "具体", "力", "连忙",
    "全力", "人力", "神话", "神秘",
    "失眠", "睡眠", "体力", "尾巴",
    "寻找", "有力", "在于", "至",
]

if __name__ == "__main__":
    verify_bab(135, OFFICIAL_20_WORDS)
