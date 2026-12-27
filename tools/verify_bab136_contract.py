#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 136 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "充满", "洞", "海关", "海鲜",
    "好奇", "河流", "湖", "剪",
    "流传", "陆地", "陆续", "奇迹",
    "沙漠", "沙子", "山区", "土地",
    "为", "伟大", "咬", "咨询",
]

if __name__ == "__main__":
    verify_bab(136, OFFICIAL_20_WORDS)
