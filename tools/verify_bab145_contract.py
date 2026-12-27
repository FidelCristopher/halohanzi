#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 145 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "暗", "白", "彩色", "藏",
    "灯光", "躲", "光明", "光线",
    "黑", "红", "黄瓜", "灰",
    "灰色", "脸色", "迷", "闹",
    "色彩", "响声", "音量", "紫",
]

if __name__ == "__main__":
    verify_bab(145, OFFICIAL_20_WORDS)
