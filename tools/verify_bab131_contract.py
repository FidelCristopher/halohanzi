#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 131 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "存放", "激烈", "紧", "紧急",
    "紧密", "精神", "静", "开放",
    "力量", "平静", "情感", "情绪",
    "实力", "舒适", "心理", "压岁钱",
    "在乎", "抓紧", "状况", "状态",
]

if __name__ == "__main__":
    verify_bab(131, OFFICIAL_20_WORDS)
