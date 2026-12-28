#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 134 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "成年", "成人", "成熟", "成员",
    "成长", "冲", "代", "浇",
    "阶段", "近年来", "老百姓", "命",
    "命运", "年代", "年纪", "擅长",
    "生长", "延长", "一代", "悠久",
]

if __name__ == "__main__":
    verify_bab(134, OFFICIAL_20_WORDS)
