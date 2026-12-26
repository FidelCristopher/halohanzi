#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 127 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "抽", "促使", "动人", "挥",
    "摸", "拍摄", "碰", "抢",
    "群体", "摔", "提倡", "跳高",
    "跳远", "弯", "摇", "移",
    "移动", "主动", "抓", "姿势",
]

if __name__ == "__main__":
    verify_bab(127, OFFICIAL_20_WORDS)
