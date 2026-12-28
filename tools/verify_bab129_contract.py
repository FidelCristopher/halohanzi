#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 129 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "断", "二手", "含有", "门诊",
    "湿", "手段", "手术", "手套",
    "手续", "威胁", "握手", "选手",
    "药品", "药物", "医疗", "医学",
    "展示", "诊断", "治", "治疗",
]

if __name__ == "__main__":
    verify_bab(129, OFFICIAL_20_WORDS)
