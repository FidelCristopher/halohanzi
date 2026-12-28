#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 140 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "车库", "倒", "地震", "独自",
    "改天", "果然", "滑", "居然",
    "偶然", "破坏", "亲自", "损害",
    "台阶", "显然", "消极", "迅速",
    "依然", "站台", "挣", "自动",
]

if __name__ == "__main__":
    verify_bab(140, OFFICIAL_20_WORDS)
