#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 126 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "背", "背后", "大脑", "低头",
    "机构", "机器人", "肌肉", "建造",
    "里头", "前往", "人类", "人体",
    "傻", "石头", "手指", "头",
    "往返", "胃", "牙齿", "腰",
]

if __name__ == "__main__":
    verify_bab(126, OFFICIAL_20_WORDS)
