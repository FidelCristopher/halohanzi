#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 139 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "避免", "虫子", "宠物", "存在",
    "大象", "猴子", "蝴蝶", "宽",
    "昆虫", "灵活", "牛仔裤", "去世",
    "忍", "蛇", "生动", "现象",
    "相册", "愿", "早已", "猪",
]

if __name__ == "__main__":
    verify_bab(139, OFFICIAL_20_WORDS)
