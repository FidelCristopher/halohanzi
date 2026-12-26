#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 122 (Rules 1-21)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "宝贵", "便利店", "花费", "话费",
    "货物", "买卖", "闹钟", "省",
    "省份", "售价", "挑选", "物价",
    "物品", "消费", "消费者", "用品",
    "运费", "涨价", "折扣", "珍贵",
]

if __name__ == "__main__":
    verify_bab(122, OFFICIAL_20_WORDS)
