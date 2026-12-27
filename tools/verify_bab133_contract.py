#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Contract Validator for New HSK 5 Bab 133 (Rules 1-22)"""

from hsk5_builder_lib import verify_bab

OFFICIAL_20_WORDS = [
    "保险", "车祸", "防", "防止",
    "急忙", "急需", "急诊", "甲",
    "救", "救护车", "抢救", "伤",
    "伤害", "事故", "首次", "危害",
    "围巾", "意外", "有害", "预防",
]

if __name__ == "__main__":
    verify_bab(133, OFFICIAL_20_WORDS)
