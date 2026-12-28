#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 138 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "熬夜", "刺激", "根本", "捐",
    "满足", "陌生", "木头", "农民",
    "农业", "品种", "如此", "生物",
    "生肖", "树木", "随后", "县",
    "拥抱", "种类", "种子", "种植",
]

if __name__ == "__main__":
    verify_bab(138, OFFICIAL_20_WORDS)
