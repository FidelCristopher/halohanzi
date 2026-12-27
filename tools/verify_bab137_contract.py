#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 137 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "暴雨", "等候", "电池", "电子版",
    "季度", "讲述", "明星", "如何",
    "升温", "四处", "四周", "天空",
    "天上", "无限", "雾", "象征",
    "雪糕", "以", "雨水", "着凉",
]

if __name__ == "__main__":
    verify_bab(137, OFFICIAL_20_WORDS)
