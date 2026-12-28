#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 128 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "病情", "不幸", "不得了", "不符",
    "不良", "不足", "从不", "淡",
    "反", "反而", "反应", "疾病",
    "集体", "毛病", "燃烧", "弱",
    "舍不得", "适当", "疼痛", "违反",
]

if __name__ == "__main__":
    verify_bab(128, OFFICIAL_20_WORDS)
