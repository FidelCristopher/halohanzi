#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 120 (Rules 1-21)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "拨打", "打扮", "打包", "打断",
    "打破", "打听", "服装", "滚",
    "画面", "克服", "毛笔", "秘书",
    "面积", "说服", "搜", "调皮",
    "拖鞋", "显示", "橡皮", "形容",
]

if __name__ == "__main__":
    verify_bab(120, OFFICIAL_20_WORDS)
