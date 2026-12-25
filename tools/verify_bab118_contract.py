#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 118 (Rules 1-21)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "大米", "豆腐", "豆浆", "纷纷",
    "贡献", "果实", "教材", "厘米",
    "忙碌", "汽油", "强调", "上下",
    "舍得", "身材", "蔬菜", "停留",
    "土豆", "意味着", "油条", "玉米",
]

if __name__ == "__main__":
    verify_bab(118, OFFICIAL_20_WORDS)
