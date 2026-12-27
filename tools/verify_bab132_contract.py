#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 132 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "比分", "裁判", "场所", "动画",
    "冠军", "决赛", "拼", "拼音",
    "请教", "赛场", "胜", "胜利",
    "熟练", "桃", "体现", "幸运",
    "需", "训练", "直", "职场",
]

if __name__ == "__main__":
    verify_bab(132, OFFICIAL_20_WORDS)
