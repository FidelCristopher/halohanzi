#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 141 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "不利", "车厢", "充电", "电动",
    "发言", "黄金", "开发", "开幕",
    "开幕式", "开水", "来源", "利用",
    "试用", "押金", "以来", "用户",
    "运用", "展开", "召开", "资源",
]

if __name__ == "__main__":
    verify_bab(141, OFFICIAL_20_WORDS)
