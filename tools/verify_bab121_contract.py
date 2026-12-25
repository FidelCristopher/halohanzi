#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 121 (Rules 1-21)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "半夜", "傍晚", "本人", "敌人",
    "独立", "发起", "个别", "个人",
    "了不起", "某", "年夜饭", "人才",
    "人工", "人口", "人群", "守",
    "熟人", "他人", "提起", "行人",
]

if __name__ == "__main__":
    verify_bab(121, OFFICIAL_20_WORDS)
