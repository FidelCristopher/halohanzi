#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 142 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "保", "保存", "本质", "出自",
    "独特", "返回", "各自", "功能",
    "环节", "回收", "节省", "能干",
    "青", "确保", "收集", "性质",
    "犹豫", "撞", "自从", "自由",
]

if __name__ == "__main__":
    verify_bab(142, OFFICIAL_20_WORDS)
