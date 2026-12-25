#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 123 (Rules 1-21)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "沉默", "发挥", "含", "脚步",
    "居民", "乐趣", "欧洲", "晒",
    "赏", "随", "玩具", "围绕",
    "闲", "向上", "欣赏", "休闲",
    "业余", "娱乐", "逐步", "专家",
]

if __name__ == "__main__":
    verify_bab(123, OFFICIAL_20_WORDS)
