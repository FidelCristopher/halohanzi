#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 125 (Rules 1-21)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "安全带", "包裹", "包含", "包括",
    "包装", "保安", "补充", "二维码",
    "工具", "家务", "开通", "漏",
    "平安", "穷", "锁", "填",
    "维修", "无关", "拥有", "邮寄",
]

if __name__ == "__main__":
    verify_bab(125, OFFICIAL_20_WORDS)
