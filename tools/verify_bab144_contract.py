#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 144 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "本地", "当地", "地面", "地区",
    "地下", "厚度", "颗", "平台",
    "气球", "轻重", "事物", "特征",
    "团", "外形", "物质", "形式",
    "形状", "硬", "圆", "重量",
]

if __name__ == "__main__":
    verify_bab(144, OFFICIAL_20_WORDS)
