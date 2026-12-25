#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 124 (Rules 1-21)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "充值", "大型", "大于", "当年",
    "告别", "恭喜", "国庆", "巨大",
    "立刻", "年初", "浅", "如今",
    "深刻", "省会", "时刻", "细节",
    "斜", "元旦", "赠", "赠送",
]

if __name__ == "__main__":
    verify_bab(124, OFFICIAL_20_WORDS)
