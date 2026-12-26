#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 130 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "保质期", "呼吸", "挤", "坚强",
    "经营", "浓", "跑道", "培养",
    "强大", "身份", "生存", "收获",
    "宿舍", "吸管", "吸收", "享受",
    "消化", "营养", "涨", "总之",
]

if __name__ == "__main__":
    verify_bab(130, OFFICIAL_20_WORDS)
