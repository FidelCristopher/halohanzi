#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 44 Kotlin Data Files (Stage 1 to Stage 5)
Follows docs/EXERCISE_CONTRACT.md strictly:
- Rule 10: Listening exercises must have illustrationRes = 0
- Rule 13: Zero emoji (""), zero generic placeholders
- Rule 14: Use 2D cartoon expressive illustrations (art_*) and semantic icons
- Exact 1-to-1 token symmetry between targetHanzi and targetPinyin
"""

import os

extra_distractors = ['a', 'e', 'i', 'o', 'u', 'b', 'd', 'g', 'h', 'j', 'l', 'm', 'n', 'q', 'r', 's', 't', 'w', 'x', 'y', 'z']

def make_keys(ans):
    ans_clean = ans.lower().strip()
    needed = [c for c in ans_clean if c.isalpha()]
    keys = list(dict.fromkeys(needed))
    for d in extra_distractors:
        if d not in keys:
            keys.append(d)
        if len(keys) >= 12:
            break
    return "listOf(" + ", ".join(f'"{k}"' for k in keys) + ")"

def check_tokens(h, p):
    h_tokens = [t for t in h.split() if t.strip()]
    p_tokens = [t for t in p.split() if t.strip()]
    assert len(h_tokens) == len(p_tokens), f"Token mismatch: '{h}' ({len(h_tokens)}) vs '{p}' ({len(p_tokens)})"

stages = {}

# =========================================================================
# STAGE 1: Lembaga Perbankan & Kartu Pembayaran (银行, 银行卡, 信用卡, 卡)
# =========================================================================
k1_p1_q4 = make_keys("yinhang")
k1_p1_q8 = make_keys("yinhangka")
k1_p2_q4 = make_keys("xinyongka")
k1_p2_q8 = make_keys("ka")

check_tokens("我 想 去 银行 换 零钱 。", "Wǒ xiǎng qù yínháng huàn língqián .")
check_tokens("出门 刷 银行卡 购物 非常 快捷 。", "Chūmén shuā yínhángkǎ gòuwù fēicháng kuàijié .")
check_tokens("马路 对面 有 一 家 银行 。", "Mǎlù duìmiàn yǒu yì jiā yínháng .")
check_tokens("医院 旁边 有 一 家 药店 。", "Yīyuàn pángbiān yǒu yì jiā yàodiàn .")
check_tokens("车站 附近 有 一 家 宾馆 。", "Chēzhàn fùjìn yǒu yì jiā bīnguǎn .")
check_tokens("我 忘 了 银行卡 的 密码 。", "Wǒ wàng le yínhángkǎ de mìmǎ .")

check_tokens("大 商场 支持 使用 信用卡 结账 。", "Dà shāngchǎng zhīchí shǐyòng xìnyòngkǎ jiézhàng .")
check_tokens("进出 大门 请 刷 门禁 卡 。", "Jìnchū dàmén qǐng shuā ménjìn kǎ .")
check_tokens("请问 我 能 刷 信用卡 吗 ？", "Qǐngwèn wǒ néng shuā xìnyòngkǎ ma ?")
check_tokens("请问 我 能 付 纸 钞票 吗 ？", "Qǐngwèn wǒ néng fù zhǐ chāopiào ma ?")
check_tokens("请问 我 能 扫 手机 码 吗 ？", "Qǐngwèn wǒ néng sǎo shǒujī mǎ ma ?")
check_tokens("我 的 学生 卡 忘在 教室 了 。", "Wǒ de xuésheng kǎ wàngzài jiàoshì le .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (银行 -> bank)
    Exercise(
        id = "u44_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        targetTranslation = "bank",
        correctAnswer = "bank",
        audioToSpeak = "银行",
        pictureOptions = listOf(
            PictureOption("u44_s1_p1_opt1", "bank", "", R.drawable.ic_shop_mall_plaza, true),
            PictureOption("u44_s1_p1_opt2", "dompet", "", R.drawable.ic_money_pouch, false),
            PictureOption("u44_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u44_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Saya ingin pergi ke bank tukar receh.)
    Exercise(
        id = "u44_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya ingin pergi ke bank menukar uang receh.",
        targetHanzi = "我 想 去 银行 换 零钱 。",
        targetPinyin = "Wǒ xiǎng qù yínháng huàn língqián .",
        wordChips = listOf("我:wǒ", "想:xiǎng", "去:qù", "银行:yínháng", "换:huàn", "零钱:língqián", "。:."),
        correctAnswer = "我,想,去,银行,换,零钱,。",
        audioToSpeak = "我想去街角那家银行换一些零钱。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bank & Kartu Bank)
    Exercise(
        id = "u44_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s1_p1_m1", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s1_p1_m2", "银行卡", "yínhángkǎ", "kartu bank / debit"),
            MatchPairItem("u44_s1_p1_m3", "零钱", "língqián", "uang receh"),
            MatchPairItem("u44_s1_p1_m4", "现金", "xiànjīn", "uang tunai")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (bank -> yínháng)
    Exercise(
        id = "u44_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bank",
        sentenceWithBlank = "银行 (________)",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        correctAnswer = "yinhang",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "银行"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belanja dengan kartu bank sangat praktis dan cepat.",
        targetHanzi = "出门 刷 银行卡 购物 非常 快捷 。",
        targetPinyin = "Chūmén shuā yínhángkǎ gòuwù fēicháng kuàijié .",
        wordChips = listOf("出门:chūmén", "刷:shuā", "银行卡:yínhángkǎ", "购物:gòuwù", "非常:fēicháng", "快捷:kuàijié", "。:."),
        correctAnswer = "出门,刷,银行卡,购物,非常,快捷,。",
        illustrationRes = 0,
        audioToSpeak = "出门刷银行卡购物非常快捷。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "马路 对面 有 一 家 银行 。",
        targetPinyin = "Mǎlù duìmiàn yǒu yì jiā yínháng .",
        targetTranslation = "Di seberang jalan ada sebuah bank.",
        correctAnswer = "Mǎlù duìmiàn yǒu yì jiā yínháng .\\n马路 对面 有 一 家 银行 。",
        options = listOf(
            "Mǎlù duìmiàn yǒu yì jiā yínháng .\\n马路 对面 有 一 家 银行 。",
            "Yīyuàn pángbiān yǒu yì jiā yàodiàn .\\n医院 旁边 有 一 家 药店 。",
            "Chēzhàn fùjìn yǒu yì jiā bīnguǎn .\\n车站 附近 有 一 家 宾馆 。"
        ),
        audioToSpeak = "马路对面有一家银行。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (银行卡 -> kartu debit / bank)
    Exercise(
        id = "u44_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        targetTranslation = "kartu bank",
        correctAnswer = "kartu bank",
        audioToSpeak = "银行卡",
        pictureOptions = listOf(
            PictureOption("u44_s1_p1_opt7_1", "kartu bank", "", R.drawable.ic_money_pouch, true),
            PictureOption("u44_s1_p1_opt7_2", "supermarket", "", R.drawable.ic_shop_supermarket, false),
            PictureOption("u44_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u44_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kartu bank -> yínhángkǎ)
    Exercise(
        id = "u44_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kartu bank / debit",
        sentenceWithBlank = "银行卡 (________)",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        correctAnswer = "yinhangka",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "银行卡"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Saya lupa kata sandi kartu bank.)
    Exercise(
        id = "u44_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya lupa kata sandi kartu bank saya.",
        targetHanzi = "我 忘 了 银行卡 的 密码 。",
        targetPinyin = "Wǒ wàng le yínhángkǎ de mìmǎ .",
        wordChips = listOf("我:wǒ", "忘:wàng", "了:le", "银行卡:yínhángkǎ", "的:de", "密码:mìmǎ", "。:."),
        correctAnswer = "我,忘,了,银行卡,的,密码,。",
        audioToSpeak = "我忘了银行卡的密码。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bank & Kartu)
    Exercise(
        id = "u44_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s1_p1_m10_1", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s1_p1_m10_2", "银行卡", "yínhángkǎ", "kartu bank"),
            MatchPairItem("u44_s1_p1_m3", "密码", "mìmǎ", "kata sandi"),
            MatchPairItem("u44_s1_p1_m4", "快捷", "kuàijié", "cepat tanggap")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (信用卡 -> kartu kredit)
    Exercise(
        id = "u44_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信用卡",
        targetPinyin = "xìnyòngkǎ",
        targetTranslation = "kartu kredit",
        correctAnswer = "kartu kredit",
        audioToSpeak = "信用卡",
        pictureOptions = listOf(
            PictureOption("u44_s1_p2_opt1", "kartu kredit", "", R.drawable.ic_money_pouch, true),
            PictureOption("u44_s1_p2_opt2", "belanja", "", R.drawable.ic_shop_buy, false),
            PictureOption("u44_s1_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u44_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Mall mendukung bayar pakai kartu kredit.)
    Exercise(
        id = "u44_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mall besar mendukung penggunaan kartu kredit untuk bayar.",
        targetHanzi = "大 商场 支持 使用 信用卡 结账 。",
        targetPinyin = "Dà shāngchǎng zhīchí shǐyòng xìnyòngkǎ jiézhàng .",
        wordChips = listOf("大:Dà", "商场:shāngchǎng", "支持:zhīchí", "使用:shǐyòng", "信用卡:xìnyòngkǎ", "结账:jiézhàng", "。:."),
        correctAnswer = "大,商场,支持,使用,信用卡,结账,。",
        audioToSpeak = "很多大型商场都支持使用信用卡结账。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kartu Kredit & Kartu Akses)
    Exercise(
        id = "u44_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s1_p2_m1", "信用卡", "xìnyòngkǎ", "kartu kredit"),
            MatchPairItem("u44_s1_p2_m2", "卡", "kǎ", "kartu"),
            MatchPairItem("u44_s1_p2_m3", "结账", "jiézhàng", "bayar tagihan"),
            MatchPairItem("u44_s1_p2_m4", "门禁", "ménjìn", "akses pintu")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kartu kredit -> xìnyòngkǎ)
    Exercise(
        id = "u44_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kartu kredit",
        sentenceWithBlank = "信用卡 (________)",
        targetHanzi = "信用卡",
        targetPinyin = "xìnyòngkǎ",
        correctAnswer = "xinyongka",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "信用卡"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keluar masuk pintu gerbang tolong tap kartu akses.",
        targetHanzi = "进出 大门 请 刷 门禁 卡 。",
        targetPinyin = "Jìnchū dàmén qǐng shuā ménjìn kǎ .",
        wordChips = listOf("进出:Jìnchū", "大门:dàmén", "请:qǐng", "刷:shuā", "门禁:ménjìn", "卡:kǎ", "。:."),
        correctAnswer = "进出,大门,请,刷,门禁,卡,。",
        illustrationRes = 0,
        audioToSpeak = "进出大门请刷门禁卡确认身份。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 我 能 刷 信用卡 吗 ？",
        targetPinyin = "Qǐngwèn wǒ néng shuā xìnyòngkǎ ma ?",
        targetTranslation = "Bolehkah saya menggesek kartu kredit?",
        correctAnswer = "Qǐngwèn wǒ néng shuā xìnyòngkǎ ma ?\\n请问 我 能 刷 信用卡 吗 ？",
        options = listOf(
            "Qǐngwèn wǒ néng shuā xìnyòngkǎ ma ?\\n请问 我 能 刷 信用卡 吗 ？",
            "Qǐngwèn wǒ néng fù zhǐ chāopiào ma ?\\n请问 我 能 付 纸 钞票 吗 ？",
            "Qǐngwèn wǒ néng sǎo shǒujī mǎ ma ?\\n请问 我 能 扫 手机 码 吗 ？"
        ),
        audioToSpeak = "请问我能刷信用卡吗？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (卡 -> kartu)
    Exercise(
        id = "u44_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卡",
        targetPinyin = "kǎ",
        targetTranslation = "kartu",
        correctAnswer = "kartu",
        audioToSpeak = "卡",
        pictureOptions = listOf(
            PictureOption("u44_s1_p2_opt7_1", "kartu", "", R.drawable.ic_money_pouch, true),
            PictureOption("u44_s1_p2_opt7_2", "toko", "", R.drawable.ic_shop_store, false),
            PictureOption("u44_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u44_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kartu -> kǎ)
    Exercise(
        id = "u44_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kartu",
        sentenceWithBlank = "卡 (________)",
        targetHanzi = "卡",
        targetPinyin = "kǎ",
        correctAnswer = "ka",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "卡"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kartu pelajar saya ketinggalan di kelas.)
    Exercise(
        id = "u44_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kartu pelajar saya tertinggal di dalam kelas.",
        targetHanzi = "我 的 学生 卡 忘在 教室 了 。",
        targetPinyin = "Wǒ de xuésheng kǎ wàngzài jiàoshì le .",
        wordChips = listOf("我:wǒ", "的:de", "学生:xuésheng", "卡:kǎ", "忘在:wàngzài", "教室:jiàoshì", "了:le", "。:."),
        correctAnswer = "我,的,学生,卡,忘在,教室,了,。",
        audioToSpeak = "我的学生卡忘在教室了。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kredit & Kartu)
    Exercise(
        id = "u44_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s1_p2_m10_1", "信用卡", "xìnyòngkǎ", "kartu kredit"),
            MatchPairItem("u44_s1_p2_m10_2", "卡", "kǎ", "kartu"),
            MatchPairItem("u44_s1_p2_m3", "学生卡", "xuéshengkǎ", "kartu pelajar"),
            MatchPairItem("u44_s1_p2_m4", "商场", "shāngchǎng", "mall / plaza")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Satuan Ukur Bobot & Nilai Nominal Uang (斤, 公斤, 角, 毛)
# =========================================================================
k2_p1_q4 = make_keys("jin")
k2_p1_q8 = make_keys("gongjin")
k2_p2_q4 = make_keys("jiao")
k2_p2_q8 = make_keys("mao")

check_tokens("新鲜 西红柿 五 块 钱 一 斤 。", "Xīnxiān xīhóngshì wǔ kuài qián yì jīn .")
check_tokens("这 箱 水果 大约 有 五 公斤 。", "Zhè xiāng shuǐguǒ dàyuē yǒu wǔ gōngjīn .")
check_tokens("请 帮 我 称 三 斤 苹果 。", "Qǐng bāng wǒ chēng sān jīn píngguǒ .")
check_tokens("请 帮 我 挑 两 斤 香蕉 。", "Qǐng bāng wǒ tiāo liǎng jīn xiāngjiāo .")
check_tokens("请 帮 我 称 四 斤 葡萄 。", "Qǐng bāng wǒ chēng sì jīn pútáo .")
check_tokens("一 公斤 正好 等于 两 斤 重 。", "Yì gōngjīn zhènghǎo děngyú liǎng jīn zhòng .")

check_tokens("这 支 铅笔 卖 一 块 五 角 。", "Zhè zhī qiānbǐ mài yí kuài wǔ jiǎo .")
check_tokens("菜市场 里 五 毛 钱 能 找零 。", "Càishìchǎng lǐ wǔ máo qián néng zhǎolíng .")
check_tokens("这个 本子 三 块 八 毛 钱 。", "Zhège běnzi sān kuài bā máo qián .")
check_tokens("这支 钢笔 六 块 九 毛 钱 。", "Zhèzhī gāngbǐ liù kuài jiǔ máo qián .")
check_tokens("这瓶 饮料 四 块 两 毛 钱 。", "Zhèpíng yǐnliào sì kuài liǎng máo qián .")
check_tokens("一 角 钱 口语 里 叫 一 毛 。", "Yì jiǎo qián kǒuyǔ lǐ jiào yì máo .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (斤 -> jin / 500g)
    Exercise(
        id = "u44_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "斤",
        targetPinyin = "jīn",
        targetTranslation = "jin (500g)",
        correctAnswer = "jin (500g)",
        audioToSpeak = "斤",
        pictureOptions = listOf(
            PictureOption("u44_s2_p1_opt1", "jin (500g)", "", R.drawable.ic_price_tag, true),
            PictureOption("u44_s2_p1_opt2", "supermarket", "", R.drawable.ic_shop_supermarket, false),
            PictureOption("u44_s2_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u44_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Tomat segar lima yuan satu jin.)
    Exercise(
        id = "u44_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tomat segar harganya lima yuan satu jin.",
        targetHanzi = "新鲜 西红柿 五 块 钱 一 斤 。",
        targetPinyin = "Xīnxiān xīhóngshì wǔ kuài qián yì jīn .",
        wordChips = listOf("新鲜:Xīnxiān", "西红柿:xīhóngshì", "五:wǔ", "块:kuài", "钱:qián", "一:yì", "斤:jīn", "。:."),
        correctAnswer = "新鲜,西红柿,五,块,钱,一,斤,。",
        audioToSpeak = "新鲜西红柿五块钱一斤。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Jin & Kilogram)
    Exercise(
        id = "u44_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s2_p1_m1", "斤", "jīn", "jin (setengah kilo)"),
            MatchPairItem("u44_s2_p1_m2", "公斤", "gōngjīn", "kilogram (kg)"),
            MatchPairItem("u44_s2_p1_m3", "西红柿", "xīhóngshì", "tomat"),
            MatchPairItem("u44_s2_p1_m4", "水果", "shuǐguǒ", "buah-buahan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (jin -> jīn)
    Exercise(
        id = "u44_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jin (500 gram)",
        sentenceWithBlank = "斤 (________)",
        targetHanzi = "斤",
        targetPinyin = "jīn",
        correctAnswer = "jin",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "斤"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekotak buah ini beratnya sekitar lima kilogram.",
        targetHanzi = "这 箱 水果 大约 有 五 公斤 。",
        targetPinyin = "Zhè xiāng shuǐguǒ dàyuē yǒu wǔ gōngjīn .",
        wordChips = listOf("这:zhè", "箱:xiāng", "水果:shuǐguǒ", "大约:dàyuē", "有:yǒu", "五:wǔ", "公斤:gōngjīn", "。:."),
        correctAnswer = "这,箱,水果,大约,有,五,公斤,。",
        illustrationRes = 0,
        audioToSpeak = "这箱进口水果的毛重大约有五公斤左右。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮 我 称 三 斤 苹果 。",
        targetPinyin = "Qǐng bāng wǒ chēng sān jīn píngguǒ .",
        targetTranslation = "Tolong timbang tiga jin buah apel ini.",
        correctAnswer = "Qǐng bāng wǒ chēng sān jīn píngguǒ .\\n请 帮 我 称 三 斤 苹果 。",
        options = listOf(
            "Qǐng bāng wǒ chēng sān jīn píngguǒ .\\n请 帮 我 称 三 斤 苹果 。",
            "Qǐng bāng wǒ tiāo liǎng jīn xiāngjiāo .\\n请 帮 我 挑 两 斤 香蕉 。",
            "Qǐng bāng wǒ chēng sì jīn pútáo .\\n请 帮 我 称 四 斤 葡萄 。"
        ),
        audioToSpeak = "请帮我称三斤苹果。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (公斤 -> kilogram)
    Exercise(
        id = "u44_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公斤",
        targetPinyin = "gōngjīn",
        targetTranslation = "kilogram",
        correctAnswer = "kilogram",
        audioToSpeak = "公斤",
        pictureOptions = listOf(
            PictureOption("u44_s2_p1_opt7_1", "kilogram", "", R.drawable.ic_price_tag, true),
            PictureOption("u44_s2_p1_opt7_2", "apel", "", R.drawable.ic_food_apple, false),
            PictureOption("u44_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u44_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kilogram -> gōngjīn)
    Exercise(
        id = "u44_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kilogram",
        sentenceWithBlank = "公斤 (________)",
        targetHanzi = "公斤",
        targetPinyin = "gōngjīn",
        correctAnswer = "gongjin",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "公斤"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Satu kilogram persis sama dengan dua jin.)
    Exercise(
        id = "u44_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Satu kilogram tepat sama dengan berat dua jin.",
        targetHanzi = "一 公斤 正好 等于 两 斤 重 。",
        targetPinyin = "Yì gōngjīn zhènghǎo děngyú liǎng jīn zhòng .",
        wordChips = listOf("一:Yì", "公斤:gōngjīn", "正好:zhènghǎo", "等于:děngyú", "两:liǎng", "斤:jīn", "重:zhòng", "。:."),
        correctAnswer = "一,公斤,正好,等于,两,斤,重,。",
        audioToSpeak = "一公斤正好等于两斤重。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jin & Kilogram)
    Exercise(
        id = "u44_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s2_p1_m10_1", "斤", "jīn", "jin"),
            MatchPairItem("u44_s2_p1_m10_2", "公斤", "gōngjīn", "kilogram"),
            MatchPairItem("u44_s2_p1_m3", "苹果", "píngguǒ", "apel"),
            MatchPairItem("u44_s2_p1_m4", "大约", "dàyuē", "kira-kira")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (角 -> jiao)
    Exercise(
        id = "u44_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "角",
        targetPinyin = "jiǎo",
        targetTranslation = "jiao (uang)",
        correctAnswer = "jiao (uang)",
        audioToSpeak = "角",
        pictureOptions = listOf(
            PictureOption("u44_s2_p2_opt1", "jiao (uang)", "", R.drawable.ic_two_yuan, true),
            PictureOption("u44_s2_p2_opt2", "dompet", "", R.drawable.ic_money_pouch, false),
            PictureOption("u44_s2_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u44_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pensil ini harganya satu yuan lima jiao.)
    Exercise(
        id = "u44_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pensil ini dijual satu yuan lima jiao.",
        targetHanzi = "这 支 铅笔 卖 一 块 五 角 。",
        targetPinyin = "Zhè zhī qiānbǐ mài yí kuài wǔ jiǎo .",
        wordChips = listOf("这:zhè", "支:zhī", "铅笔:qiānbǐ", "卖:mài", "一:yí", "块:kuài", "五:wǔ", "角:jiǎo", "。:."),
        correctAnswer = "这,支,铅笔,卖,一,块,五,角,。",
        audioToSpeak = "这支铅笔的价格是一块五角钱。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Jiao & Mao)
    Exercise(
        id = "u44_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s2_p2_m1", "角", "jiǎo", "jiao (formal)"),
            MatchPairItem("u44_s2_p2_m2", "毛", "máo", "mao (lisan)"),
            MatchPairItem("u44_s2_p2_m3", "铅笔", "qiānbǐ", "pensil"),
            MatchPairItem("u44_s2_p2_m4", "零钱", "língqián", "uang receh")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (jiao -> jiǎo)
    Exercise(
        id = "u44_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jiao",
        sentenceWithBlank = "角 (________)",
        targetHanzi = "角",
        targetPinyin = "jiǎo",
        correctAnswer = "jiao",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "角"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di pasar lima mao uang pun bisa dikembalikan.",
        targetHanzi = "菜市场 里 五 毛 钱 能 找零 。",
        targetPinyin = "Càishìchǎng lǐ wǔ máo qián néng zhǎolíng .",
        wordChips = listOf("菜市场:Càishìchǎng", "里:lǐ", "五:wǔ", "毛:máo", "钱:qián", "能:néng", "找零:zhǎolíng", "。:."),
        correctAnswer = "菜市场,里,五,毛,钱,能,找零,。",
        illustrationRes = 0,
        audioToSpeak = "在农贸市场买菜，五毛钱也可以找零。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 本子 三 块 八 毛 钱 。",
        targetPinyin = "Zhège běnzi sān kuài bā máo qián .",
        targetTranslation = "Buku catatan ini tiga yuan delapan mao.",
        correctAnswer = "Zhège běnzi sān kuài bā máo qián .\\n这个 本子 三 块 八 毛 钱 。",
        options = listOf(
            "Zhège běnzi sān kuài bā máo qián .\\n这个 本子 三 块 八 毛 钱 。",
            "Zhèzhī gāngbǐ liù kuài jiǔ máo qián .\\n这支 钢笔 六 块 九 毛 钱 。",
            "Zhèpíng yǐnliào sì kuài liǎng máo qián .\\n这瓶 饮料 四 块 两 毛 钱 。"
        ),
        audioToSpeak = "这个本子三块八毛钱。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (毛 -> mao uang)
    Exercise(
        id = "u44_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛",
        targetPinyin = "máo",
        targetTranslation = "mao (uang)",
        correctAnswer = "mao (uang)",
        audioToSpeak = "毛",
        pictureOptions = listOf(
            PictureOption("u44_s2_p2_opt7_1", "mao (uang)", "", R.drawable.ic_two_yuan, true),
            PictureOption("u44_s2_p2_opt7_2", "dompet", "", R.drawable.ic_money_pouch, false),
            PictureOption("u44_s2_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u44_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mao -> máo)
    Exercise(
        id = "u44_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mao (satuan uang)",
        sentenceWithBlank = "毛 (________)",
        targetHanzi = "毛",
        targetPinyin = "máo",
        correctAnswer = "mao",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "毛"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Satu jiao dalam lisan disebut satu mao.)
    Exercise(
        id = "u44_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Satu jiao di ragam lisan disebut satu mao.",
        targetHanzi = "一 角 钱 口语 里 叫 一 毛 。",
        targetPinyin = "Yì jiǎo qián kǒuyǔ lǐ jiào yì máo .",
        wordChips = listOf("一:Yì", "角:jiǎo", "钱:qián", "口语:kǒuyǔ", "里:lǐ", "叫:jiào", "一:yì", "毛:máo", "。:."),
        correctAnswer = "一,角,钱,口语,里,叫,一,毛,。",
        audioToSpeak = "一角钱口语里叫一毛。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jiao & Mao)
    Exercise(
        id = "u44_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s2_p2_m10_1", "角", "jiǎo", "jiao"),
            MatchPairItem("u44_s2_p2_m10_2", "毛", "máo", "mao"),
            MatchPairItem("u44_s2_p2_m3", "找零", "zhǎolíng", "kembalian"),
            MatchPairItem("u44_s2_p2_m4", "本子", "běnzi", "buku catatan")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Kategori Ragam, Kesegaran & Barang Lama (种, 新鲜, 旧, 外卖)
# =========================================================================
k3_p1_q4 = make_keys("zhong")
k3_p1_q8 = make_keys("xinxian")
k3_p2_q4 = make_keys("jiu")
k3_p2_q8 = make_keys("waimai")

check_tokens("刚 摘 的 蔬菜 特别 新鲜 水灵 。", "Gāng zhāi de shūcài tèbié xīnxiān shuǐlíng .")
check_tokens("超市 里 摆放 着 各种 新鲜 水果 。", "Chāoshì lǐ bǎifàng zhe gèzhǒng xīnxiān shuǐguǒ .")
check_tokens("今天 早上 买 的 鱼 非常 新鲜 。", "Jīntiān zǎoshang mǎi de yú fēicháng xīnxiān .")
check_tokens("今天 下午 买 的 虾 非常 活泼 。", "Jīntiān xiàwǔ mǎi de xiā fēicháng huópō .")
check_tokens("今天 傍晚 买 的 菜 非常 脆嫩 。", "Jīntiān bàngwǎn mǎi de cài fēicháng cuìnèn .")
check_tokens("这家 店 卖 很多 种 传统 点心 。", "Zhèjiā diàn mài hěnduō zhǒng chuántǒng diǎnxin .")

check_tokens("这 辆 自行车 虽然 旧 但 好骑 。", "Zhè liàng zìxíngchē suīrán jiù dàn hǎoqí .")
check_tokens("加班 晚 了 他 用 手机 点 外卖 。", "Jiābān wǎn le tā yòng shǒujī diǎn wàimài .")
check_tokens("二手 市场 上 的 旧 书 价格 便宜 。", "Èrshǒu shìchǎng shang de jiù shū jiàgé piányi .")
check_tokens("旧货 店铺里 的 旧 桌 质量 结实 。", "Jiùhuò diànpùlǐ de jiù zhuō zhìliàng jiēshi .")
check_tokens("古玩 街市里 的 旧 瓷 年代 久远 。", "Gǔwán jiēshìlǐ de jiù cí niándài jiǔyuǎn .")
check_tokens("外卖员 很快 送 来 了 热 饭菜 。", "Wàimàiyuán hěnkuài sòng lái le rè fàncài .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (新鲜 -> segar)
    Exercise(
        id = "u44_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新鲜",
        targetPinyin = "xīnxiān",
        targetTranslation = "segar",
        correctAnswer = "segar",
        audioToSpeak = "新鲜",
        pictureOptions = listOf(
            PictureOption("u44_s3_p1_opt1", "segar", "", R.drawable.ic_food_vegetables, true),
            PictureOption("u44_s3_p1_opt2", "apel", "", R.drawable.ic_food_apple, false),
            PictureOption("u44_s3_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u44_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Sayur baru petik sangat segar.)
    Exercise(
        id = "u44_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sayuran yang baru dipetik sangat segar.",
        targetHanzi = "刚 摘 的 蔬菜 特别 新鲜 水灵 。",
        targetPinyin = "Gāng zhāi de shūcài tèbié xīnxiān shuǐlíng .",
        wordChips = listOf("刚:Gāng", "摘:zhāi", "的:de", "蔬菜:shūcài", "特别:tèbié", "新鲜:xīnxiān", "水灵:shuǐlíng", "。:."),
        correctAnswer = "刚,摘,的,蔬菜,特别,新鲜,水灵,。",
        audioToSpeak = "刚从菜园采摘下来的黄瓜蔬菜特别新鲜水灵。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Macam & Segar)
    Exercise(
        id = "u44_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s3_p1_m1", "种", "zhǒng", "macam / jenis"),
            MatchPairItem("u44_s3_p1_m2", "新鲜", "xīnxiān", "segar"),
            MatchPairItem("u44_s3_p1_m3", "蔬菜", "shūcài", "sayur-mayur"),
            MatchPairItem("u44_s3_p1_m4", "超市", "chāoshì", "supermarket")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (macam -> zhǒng)
    Exercise(
        id = "u44_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "macam / jenis",
        sentenceWithBlank = "种 (________)",
        targetHanzi = "种",
        targetPinyin = "zhǒng",
        correctAnswer = "zhong",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "种"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di supermarket tertata berbagai macam buah segar.",
        targetHanzi = "超市 里 摆放 着 各种 新鲜 水果 。",
        targetPinyin = "Chāoshì lǐ bǎifàng zhe gèzhǒng xīnxiān shuǐguǒ .",
        wordChips = listOf("超市:Chāoshì", "里:lǐ", "摆放:bǎifàng", "着:zhe", "各种:gèzhǒng", "新鲜:xīnxiān", "水果:shuǐguǒ", "。:."),
        correctAnswer = "超市,里,摆放,着,各种,新鲜,水果,。",
        illustrationRes = 0,
        audioToSpeak = "这家超市里摆满了各种各样的新鲜水果。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 早上 买 的 鱼 非常 新鲜 。",
        targetPinyin = "Jīntiān zǎoshang mǎi de yú fēicháng xīnxiān .",
        targetTranslation = "Ikan yang dibeli pagi ini sangat segar.",
        correctAnswer = "Jīntiān zǎoshang mǎi de yú fēicháng xīnxiān .\\n今天 早上 买 的 鱼 非常 新鲜 。",
        options = listOf(
            "Jīntiān zǎoshang mǎi de yú fēicháng xīnxiān .\\n今天 早上 买 的 鱼 非常 新鲜 。",
            "Jīntiān xiàwǔ mǎi de xiā fēicháng huópō .\\n今天 下午 买 的 虾 非常 活泼 。",
            "Jīntiān bàngwǎn mǎi de cài fēicháng cuìnèn .\\n今天 傍晚 买 的 菜 非常 脆嫩 。"
        ),
        audioToSpeak = "今天早上买的鱼非常新鲜。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (种 -> macam / ragam)
    Exercise(
        id = "u44_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种",
        targetPinyin = "zhǒng",
        targetTranslation = "macam / ragam",
        correctAnswer = "macam / ragam",
        audioToSpeak = "种",
        pictureOptions = listOf(
            PictureOption("u44_s3_p1_opt7_1", "macam / ragam", "", R.drawable.ic_shop_goods, true),
            PictureOption("u44_s3_p1_opt7_2", "supermarket", "", R.drawable.ic_shop_supermarket, false),
            PictureOption("u44_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u44_s3_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (segar -> xīnxiān)
    Exercise(
        id = "u44_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segar",
        sentenceWithBlank = "新鲜 (________)",
        targetHanzi = "新鲜",
        targetPinyin = "xīnxiān",
        correctAnswer = "xinxian",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "新鲜"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Toko ini menjual puluhan macam jajanan.)
    Exercise(
        id = "u44_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko ini menjual berbagai macam jajanan tradisional.",
        targetHanzi = "这家 店 卖 很多 种 传统 点心 。",
        targetPinyin = "Zhèjiā diàn mài hěnduō zhǒng chuántǒng diǎnxin .",
        wordChips = listOf("这家:Zhèjiā", "店:diàn", "卖:mài", "很多:hěnduō", "种:zhǒng", "传统:chuántǒng", "点心:diǎnxin", "。:."),
        correctAnswer = "这家,店,卖,很多,种,传统,点心,。",
        audioToSpeak = "这家店卖很多种传统点心。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Ragam & Segar)
    Exercise(
        id = "u44_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s3_p1_m10_1", "种", "zhǒng", "macam / ragam"),
            MatchPairItem("u44_s3_p1_m10_2", "新鲜", "xīnxiān", "segar"),
            MatchPairItem("u44_s3_p1_m3", "点心", "diǎnxin", "jajanan"),
            MatchPairItem("u44_s3_p1_m4", "摆放", "bǎifàng", "ditata")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (外卖 -> makanan pesan-antar)
    Exercise(
        id = "u44_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外卖",
        targetPinyin = "wàimài",
        targetTranslation = "makanan pesan-antar",
        correctAnswer = "makanan pesan-antar",
        audioToSpeak = "外卖",
        pictureOptions = listOf(
            PictureOption("u44_s3_p2_opt1", "makanan pesan-antar", "", R.drawable.ic_food_chinese_cuisine, true),
            PictureOption("u44_s3_p2_opt2", "barang bekas", "", R.drawable.ic_shop_goods, false),
            PictureOption("u44_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u44_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Walau sepeda ini lama tapi enak dinaiki.)
    Exercise(
        id = "u44_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Walaupun sepeda ini usang tapi enak dikendarai.",
        targetHanzi = "这 辆 自行车 虽然 旧 但 好骑 。",
        targetPinyin = "Zhè liàng zìxíngchē suīrán jiù dàn hǎoqí .",
        wordChips = listOf("这:Zhè", "辆:liàng", "自行车:zìxíngchē", "虽然:suīrán", "旧:jiù", "但:dàn", "好骑:hǎoqí", "。:."),
        correctAnswer = "这,辆,自行车,虽然,旧,但,好骑,。",
        audioToSpeak = "这辆自行车虽然显得有点儿旧，但骑起来很好。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lama/Usang & Makanan Antar)
    Exercise(
        id = "u44_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s3_p2_m1", "旧", "jiù", "lama / bekas"),
            MatchPairItem("u44_s3_p2_m2", "外卖", "wàimài", "makanan pesan-antar"),
            MatchPairItem("u44_s3_p2_m3_1", "加班", "jiābān", "lembur kerja"),
            MatchPairItem("u44_s3_p2_m4", "手机", "shǒujī", "ponsel")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (lama/usang -> jiù)
    Exercise(
        id = "u44_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lama / usang",
        sentenceWithBlank = "旧 (________)",
        targetHanzi = "旧",
        targetPinyin = "jiù",
        correctAnswer = "jiu",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "旧"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lembur malam dia pesan makanan antar pakai ponsel.",
        targetHanzi = "加班 晚 了 他 用 手机 点 外卖 。",
        targetPinyin = "Jiābān wǎn le tā yòng shǒujī diǎn wàimài .",
        wordChips = listOf("加班:Jiābān", "晚:wǎn", "了:le", "他:tā", "用:yòng", "手机:shǒujī", "点:diǎn", "外卖:wàimài", "。:."),
        correctAnswer = "加班,晚,了,他,用,手机,点,外卖,。",
        illustrationRes = 0,
        audioToSpeak = "下班太晚没时间做饭，他用手机点了一份热外卖。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "二手 市场 上 的 旧 书 价格 便宜 。",
        targetPinyin = "Èrshǒu shìchǎng shang de jiù shū jiàgé piányi .",
        targetTranslation = "Buku bekas di pasar loak harganya murah.",
        correctAnswer = "Èrshǒu shìchǎng shang de jiù shū jiàgé piányi .\\n二手 市场 上 的 旧 书 价格 便宜 。",
        options = listOf(
            "Èrshǒu shìchǎng shang de jiù shū jiàgé piányi .\\n二手 市场 上 的 旧 书 价格 便宜 。",
            "Jiùhuò diànpùlǐ de jiù zhuō zhìliàng jiēshi .\\n旧货 店铺里 的 旧 桌 质量 结实 。",
            "Gǔwán jiēshìlǐ de jiù cí niándài jiǔyuǎn .\\n古玩 街市里 的 旧 瓷 年代 久远 。"
        ),
        audioToSpeak = "二手市场上的旧书价格便宜。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (旧 -> bekas / usang)
    Exercise(
        id = "u44_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旧",
        targetPinyin = "jiù",
        targetTranslation = "bekas / usang",
        correctAnswer = "bekas / usang",
        audioToSpeak = "旧",
        pictureOptions = listOf(
            PictureOption("u44_s3_p2_opt7_1", "bekas / usang", "", R.drawable.ic_shop_goods, true),
            PictureOption("u44_s3_p2_opt7_2", "makanan antar", "", R.drawable.ic_food_chinese_cuisine, false),
            PictureOption("u44_s3_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u44_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (makanan antar -> wàimài)
    Exercise(
        id = "u44_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makanan pesan-antar",
        sentenceWithBlank = "外卖 (________)",
        targetHanzi = "外卖",
        targetPinyin = "wàimài",
        correctAnswer = "waimai",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "外卖"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kurir makanan lekas mengantar makanan hangat.)
    Exercise(
        id = "u44_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kurir dengan cepat mengantar makanan hangat.",
        targetHanzi = "外卖员 很快 送 来 了 热 饭菜 。",
        targetPinyin = "Wàimàiyuán hěnkuài sòng lái le rè fàncài .",
        wordChips = listOf("外卖员:Wàimàiyuán", "很快:hěnkuài", "送:sòng", "来:lái", "了:le", "热:rè", "饭菜:fàncài", "。:."),
        correctAnswer = "外卖员,很快,送,来,了,热,饭菜,。",
        audioToSpeak = "外卖员很快送来了热饭菜。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bekas & Makanan Antar)
    Exercise(
        id = "u44_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s3_p2_m10_1", "旧", "jiù", "bekas / usang"),
            MatchPairItem("u44_s3_p2_m10_2", "外卖", "wàimài", "makanan antar"),
            MatchPairItem("u44_s3_p2_m3", "便宜", "piányi", "murah"),
            MatchPairItem("u44_s3_p2_m4", "饭菜", "fàncài", "hidangan makanan")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Rencana Pembelian, Pangan Pokok & Buah Segar (打算, 米, 西瓜, 香蕉)
# =========================================================================
k4_p1_q4 = make_keys("dasuan")
k4_p1_q8 = make_keys("mi")
k4_p2_q4 = make_keys("xigua")
k4_p2_q8 = make_keys("xiangjiao")

check_tokens("周末 我 打算 去 超市 购买 东西 。", "Zhōumò wǒ dǎsuàn qù chāoshì gòumǎi dōngxi .")
check_tokens("北方人 喜 面食 ， 南方人 偏爱 大米 。", "Běifāngrén xǐ miànshí , nánfāngrén piān'ài dàmǐ .")
check_tokens("妈妈 买 了 一 袋 优质 大米 。", "Māma mǎi le yí dài yōuzhì dàmǐ .")
check_tokens("爸爸 买 了 一 袋 甜美 苹果 。", "Bàba mǎi le yí dài tiánměi píngguǒ .")
check_tokens("姐姐 买 了 一 袋 新鲜 蔬菜 。", "Jiějie mǎi le yí dài xīnxiān shūcài .")
check_tokens("这个 暑假 你 打算 去 哪里 旅游 ？", "Zhège shǔjià nǐ dǎsuàn qù nǎlǐ lǚyóu ?")

check_tokens("炎热 夏天 吃 冰镇 西瓜 特别 解渴 。", "Yánrè xiàtiān chī bīngzhèn xīguā tèbié jiěkě .")
check_tokens("盘子 里 摆 着 几个 甜 香蕉 。", "Pánzi lǐ bǎi zhe jǐge tián xiāngjiāo .")
check_tokens("这个 西瓜 又 大 又 甜 很 好吃 。", "Zhège xīguā yòu dà yòu tián hěn hǎochī .")
check_tokens("那个 菠萝 又 香 又 甜 很 可口 。", "Nàge bōluó yòu xiāng yòu tián hěn kěkǒu .")
check_tokens("这把 香蕉 又 软 又 糯 很 好嚼 。", "Zhèbǎ xiāngjiāo yòu ruǎn yòu nuò hěn hǎojiáo .")
check_tokens("动物园 的 猴子 极 喜欢 吃 香蕉 。", "Dòngwùyuán de hóuzi jí xǐhuan chī xiāngjiāo .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (米 -> beras)
    Exercise(
        id = "u44_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "米",
        targetPinyin = "mǐ",
        targetTranslation = "beras",
        correctAnswer = "beras",
        audioToSpeak = "米",
        pictureOptions = listOf(
            PictureOption("u44_s4_p1_opt1", "beras", "", R.drawable.ic_food_rice, true),
            PictureOption("u44_s4_p1_opt2", "supermarket", "", R.drawable.ic_shop_supermarket, false),
            PictureOption("u44_s4_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u44_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Akhir pekan saya berencana ke supermarket belanja.)
    Exercise(
        id = "u44_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan saya berencana ke supermarket membeli barang.",
        targetHanzi = "周末 我 打算 去 超市 购买 东西 。",
        targetPinyin = "Zhōumò wǒ dǎsuàn qù chāoshì gòumǎi dōngxi .",
        wordChips = listOf("周末:Zhōumò", "我:wǒ", "打算:dǎsuàn", "去:qù", "超市:chāoshì", "购买:gòumǎi", "东西:dōngxi", "。:."),
        correctAnswer = "周末,我,打算,去,超市,购买,东西,。",
        audioToSpeak = "周末我打算去市中心的商业步行街选购衣服。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Rencana & Beras)
    Exercise(
        id = "u44_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s4_p1_m1", "打算", "dǎsuàn", "berencana / niat"),
            MatchPairItem("u44_s4_p1_m2", "米", "mǐ", "beras / nasi"),
            MatchPairItem("u44_s4_p1_m3", "面食", "miànshí", "olahan tepung"),
            MatchPairItem("u44_s4_p1_m4", "优质", "yōuzhì", "bermutu unggul")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (berencana -> dǎsuàn)
    Exercise(
        id = "u44_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berencana",
        sentenceWithBlank = "打算 (________)",
        targetHanzi = "打算",
        targetPinyin = "dǎsuàn",
        correctAnswer = "dasuan",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "打算"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang utara suka olahan mie, orang selatan suka beras.",
        targetHanzi = "北方人 喜 面食 ， 南方人 偏爱 大米 。",
        targetPinyin = "Běifāngrén xǐ miànshí , nánfāngrén piān'ài dàmǐ .",
        wordChips = listOf("北方人:Běifāngrén", "喜:xǐ", "面食:miànshí", "，:,", "南方人:nánfāngrén", "偏爱:piān'ài", "大米:dàmǐ", "。:."),
        correctAnswer = "北方人,喜,面食,，,南方人,偏爱,大米,。",
        illustrationRes = 0,
        audioToSpeak = "北方人喜欢吃面食，而南方人更偏爱吃优质大米。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 买 了 一 袋 优质 大米 。",
        targetPinyin = "Māma mǎi le yí dài yōuzhì dàmǐ .",
        targetTranslation = "Ibu membeli sekantong beras berkualitas unggul.",
        correctAnswer = "Māma mǎi le yí dài yōuzhì dàmǐ .\\n妈妈 买 了 一 袋 优质 大米 。",
        options = listOf(
            "Māma mǎi le yí dài yōuzhì dàmǐ .\\n妈妈 买 了 一 袋 优质 大米 。",
            "Bàba mǎi le yí dài tiánměi píngguǒ .\\n爸爸 买 了 一 袋 甜美 苹果 。",
            "Jiějie mǎi le yí dài xīnxiān shūcài .\\n姐姐 买 了 一 袋 新鲜 蔬菜 。"
        ),
        audioToSpeak = "妈妈买了一袋优质大米。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (打算 -> berencana)
    Exercise(
        id = "u44_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打算",
        targetPinyin = "dǎsuàn",
        targetTranslation = "berencana",
        correctAnswer = "berencana",
        audioToSpeak = "打算",
        pictureOptions = listOf(
            PictureOption("u44_s4_p1_opt7_1", "berencana", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u44_s4_p1_opt7_2", "beras", "", R.drawable.ic_food_rice, false),
            PictureOption("u44_s4_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u44_s4_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (beras -> mǐ)
    Exercise(
        id = "u44_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beras / nasi",
        sentenceWithBlank = "米 (________)",
        targetHanzi = "米",
        targetPinyin = "mǐ",
        correctAnswer = "mi",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "米"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Liburan ini kamu berencana wisata ke mana?)
    Exercise(
        id = "u44_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Liburan musim panas ini kamu berencana wisata ke mana?",
        targetHanzi = "这个 暑假 你 打算 去 哪里 旅游 ？",
        targetPinyin = "Zhège shǔjià nǐ dǎsuàn qù nǎlǐ lǚyóu ?",
        wordChips = listOf("这个:Zhège", "暑假:shǔjià", "你:nǐ", "打算:dǎsuàn", "去:qù", "哪里:nǎlǐ", "旅游:lǚyóu", "？:?"),
        correctAnswer = "这个,暑假,你,打算,去,哪里,旅游,？",
        audioToSpeak = "这个暑假你打算去哪里旅游？"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Rencana & Beras)
    Exercise(
        id = "u44_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s4_p1_m10_1", "打算", "dǎsuàn", "berencana"),
            MatchPairItem("u44_s4_p1_m10_2", "米", "mǐ", "beras"),
            MatchPairItem("u44_s4_p1_m3", "大米", "dàmǐ", "beras putih"),
            MatchPairItem("u44_s4_p1_m4", "暑假", "shǔjià", "libur musim panas")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (西瓜 -> semangka)
    Exercise(
        id = "u44_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西瓜",
        targetPinyin = "xīguā",
        targetTranslation = "semangka",
        correctAnswer = "semangka",
        audioToSpeak = "西瓜",
        pictureOptions = listOf(
            PictureOption("u44_s4_p2_opt1", "semangka", "", R.drawable.ic_food_fruits, true),
            PictureOption("u44_s4_p2_opt2", "pisang", "", R.drawable.ic_food_apple, false),
            PictureOption("u44_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u44_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Hari panas makan semangka dingin sangat segar.)
    Exercise(
        id = "u44_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim panas terik makan semangka dingin sangat segar.",
        targetHanzi = "炎热 夏天 吃 冰镇 西瓜 特别 解渴 。",
        targetPinyin = "Yánrè xiàtiān chī bīngzhèn xīguā tèbié jiěkě .",
        wordChips = listOf("炎热:Yánrè", "夏天:xiàtiān", "吃:chī", "冰镇:bīngzhèn", "西瓜:xīguā", "特别:tèbié", "解渴:jiěkě", "。:."),
        correctAnswer = "炎热,夏天,吃,冰镇,西瓜,特别,解渴,。",
        audioToSpeak = "炎热的夏日里，切开一个冰镇西瓜格外解渴。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Semangka & Pisang)
    Exercise(
        id = "u44_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s4_p2_m1", "西瓜", "xīguā", "semangka"),
            MatchPairItem("u44_s4_p2_m2", "香蕉", "xiāngjiāo", "pisang"),
            MatchPairItem("u44_s4_p2_m3", "盘子", "pánzi", "piring"),
            MatchPairItem("u44_s4_p2_m4", "金黄", "jīnhuáng", "keemasan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (semangka -> xīguā)
    Exercise(
        id = "u44_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semangka",
        sentenceWithBlank = "西瓜 (________)",
        targetHanzi = "西瓜",
        targetPinyin = "xīguā",
        correctAnswer = "xigua",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "西瓜"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di piring tertata beberapa buah pisang manis.",
        targetHanzi = "盘子 里 摆 着 几个 甜 香蕉 。",
        targetPinyin = "Pánzi lǐ bǎi zhe jǐge tián xiāngjiāo .",
        wordChips = listOf("盘子:Pánzi", "里:lǐ", "摆:bǎi", "着:zhe", "几个:jǐge", "甜:tián", "香蕉:xiāngjiāo", "。:."),
        correctAnswer = "盘子,里,摆,着,几个,甜,香蕉,。",
        illustrationRes = 0,
        audioToSpeak = "桌上的盘子里摆放着几个金黄成熟的甜香蕉。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 西瓜 又 大 又 甜 很 好吃 。",
        targetPinyin = "Zhège xīguā yòu dà yòu tián hěn hǎochī .",
        targetTranslation = "Semangka ini besar dan manis sangat enak.",
        correctAnswer = "Zhège xīguā yòu dà yòu tián hěn hǎochī .\\n这个 西瓜 又 大 又 甜 很 好吃 。",
        options = listOf(
            "Zhège xīguā yòu dà yòu tián hěn hǎochī .\\n这个 西瓜 又 大 又 甜 很 好吃 。",
            "Nàge bōluó yòu xiāng yòu tián hěn kěkǒu .\\n那个 菠萝 又 香 又 甜 很 可口 。",
            "Zhèbǎ xiāngjiāo yòu ruǎn yòu nuò hěn hǎojiáo .\\n这把 香蕉 又 软 又 糯 很 好嚼 。"
        ),
        audioToSpeak = "这个西瓜又大又甜很好吃。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (香蕉 -> pisang)
    Exercise(
        id = "u44_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "香蕉",
        targetPinyin = "xiāngjiāo",
        targetTranslation = "pisang",
        correctAnswer = "pisang",
        audioToSpeak = "香蕉",
        pictureOptions = listOf(
            PictureOption("u44_s4_p2_opt7_1", "pisang", "", R.drawable.ic_food_fruits, true),
            PictureOption("u44_s4_p2_opt7_2", "semangka", "", R.drawable.ic_food_apple, false),
            PictureOption("u44_s4_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u44_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (pisang -> xiāngjiāo)
    Exercise(
        id = "u44_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pisang",
        sentenceWithBlank = "香蕉 (________)",
        targetHanzi = "香蕉",
        targetPinyin = "xiāngjiāo",
        correctAnswer = "xiangjiao",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "香蕉"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Monyet di kebun binatang suka makan pisang.)
    Exercise(
        id = "u44_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Monyet di kebun binatang sangat gemar makan pisang.",
        targetHanzi = "动物园 的 猴子 极 喜欢 吃 香蕉 。",
        targetPinyin = "Dòngwùyuán de hóuzi jí xǐhuan chī xiāngjiāo .",
        wordChips = listOf("动物园:Dòngwùyuán", "的:de", "猴子:hóuzi", "极:jí", "喜欢:xǐhuan", "吃:chī", "香蕉:xiāngjiāo", "。:."),
        correctAnswer = "动物园,的,猴子,极,喜欢,吃,香蕉,。",
        audioToSpeak = "动物园的猴子极喜欢吃香蕉。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Semangka & Pisang)
    Exercise(
        id = "u44_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s4_p2_m10_1", "西瓜", "xīguā", "semangka"),
            MatchPairItem("u44_s4_p2_m10_2", "香蕉", "xiāngjiāo", "pisang"),
            MatchPairItem("u44_s4_p2_m3", "解渴", "jiěkě", "pelepas dahaga"),
            MatchPairItem("u44_s4_p2_m4", "猴子", "hóuzi", "monyet / kera")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Ternak Daging, Seleksi Pilihan & Evaluasi Bab 44 (羊, 鸡, 牛, 选)
# =========================================================================
k5_p1_q4 = make_keys("yang")
k5_p1_q8 = make_keys("ji")
k5_p2_q4 = make_keys("niu")
k5_p2_q8 = make_keys("xuan")

check_tokens("草原 上 群 羊 悠闲 吃 草 。", "Cǎoyuán shang qún yáng yōuxián chī cǎo .")
check_tokens("农场 的 公鸡 清晨 啼鸣 叫醒 农人 。", "Nóngchǎng de gōngjī qīngchén tímíng jiàoxǐng nóngrén .")
check_tokens("这家 饭馆 的 烤 羊肉 很 好吃 。", "Zhèjiā fànguǎn de kǎo yángròu hěn hǎochī .")
check_tokens("那家 餐馆 的 酱 牛肉 很 地道 。", "Nàjiā cānguǎn de jiàng niúròu hěn dìdao .")
check_tokens("这间 食堂 的 白 切鸡 很 鲜美 。", "Zhèjiān shítáng de bái qiējī hěn xiānměi .")
check_tokens("热 鸡汤 对 恢复 身体 很 有益 。", "Rè jītāng duì huīfù shēntǐ hěn yǒuyì .")

check_tokens("老 黄牛 在 农田 努力 耕地 。", "Lǎo huángniú zài nóngtián nǔlì gēngdì .")
check_tokens("顾客 在 水果摊 挑选 最 好 苹果 。", "Gùkè zài shuǐguǒtān tiāoxuǎn zuì hǎo píngguǒ .")
check_tokens("超市 卖 的 新鲜 牛肉 质量 很 棒 。", "Chāoshì mài de xīnxiān niúròu zhìliàng hěn bàng .")
check_tokens("市场 卖 的 新鲜 活鱼 味道 很 鲜 。", "Shìchǎng mài de xīnxiān huóyú wèidào hěn xiān .")
check_tokens("商铺 卖 的 农家 鸡蛋 营养 很 高 。", "Shāngpù mài de nóngjiā jīdàn yíngyǎng hěn gāo .")
check_tokens("请 帮 我 选 一 个 甜 西瓜 。", "Qǐng bāng wǒ xuǎn yí gè tián xīguā .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (羊 -> domba / kambing)
    Exercise(
        id = "u44_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "羊",
        targetPinyin = "yáng",
        targetTranslation = "kambing",
        correctAnswer = "kambing",
        audioToSpeak = "羊",
        pictureOptions = listOf(
            PictureOption("u44_s5_p1_opt1", "kambing", "", R.drawable.ic_food_meat, true),
            PictureOption("u44_s5_p1_opt2", "ayam", "", R.drawable.ic_food_fish, false),
            PictureOption("u44_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u44_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kawanan domba makan rumput di padang.)
    Exercise(
        id = "u44_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di padang rumput kawanan domba santai makan rumput.",
        targetHanzi = "草原 上 群 羊 悠闲 吃 草 。",
        targetPinyin = "Cǎoyuán shang qún yáng yōuxián chī cǎo .",
        wordChips = listOf("草原:Cǎoyuán", "上:shang", "群:qún", "羊:yáng", "悠闲:yōuxián", "吃:chī", "草:cǎo", "。:."),
        correctAnswer = "草原,上,群,羊,悠闲,吃,草,。",
        audioToSpeak = "大草原上成群的白羊在悠闲自在地啃食青草。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kambing & Ayam)
    Exercise(
        id = "u44_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s5_p1_m1", "羊", "yáng", "kambing / domba"),
            MatchPairItem("u44_s5_p1_m2", "鸡", "jī", "ayam"),
            MatchPairItem("u44_s5_p1_m3", "公鸡", "gōngjī", "ayam jantan"),
            MatchPairItem("u44_s5_p1_m4", "草原", "cǎoyuán", "padang rumput")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kambing -> yáng)
    Exercise(
        id = "u44_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kambing / domba",
        sentenceWithBlank = "羊 (________)",
        targetHanzi = "羊",
        targetPinyin = "yáng",
        correctAnswer = "yang",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "羊"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayam jantan berkokok membangunkan petani.",
        targetHanzi = "农场 的 公鸡 清晨 啼鸣 叫醒 农人 。",
        targetPinyin = "Nóngchǎng de gōngjī qīngchén tímíng jiàoxǐng nóngrén .",
        wordChips = listOf("农场:Nóngchǎng", "的:de", "公鸡:gōngjī", "清晨:qīngchén", "啼鸣:tímíng", "叫醒:jiàoxǐng", "农人:nóngrén", "。:."),
        correctAnswer = "农场,的,公鸡,清晨,啼鸣,叫醒,农人,。",
        illustrationRes = 0,
        audioToSpeak = "农场里的公鸡清晨啼鸣，叫醒了辛勤的农人。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 饭馆 的 烤 羊肉 很 好吃 。",
        targetPinyin = "Zhèjiā fànguǎn de kǎo yángròu hěn hǎochī .",
        targetTranslation = "Daging domba panggang restoran ini sangat enak.",
        correctAnswer = "Zhèjiā fànguǎn de kǎo yángròu hěn hǎochī .\\n这家 饭馆 的 烤 羊肉 很 好吃 。",
        options = listOf(
            "Zhèjiā fànguǎn de kǎo yángròu hěn hǎochī .\\n这家 饭馆 的 烤 羊肉 很 好吃 。",
            "Nàjiā cānguǎn de jiàng niúròu hěn dìdao .\\n那家 餐馆 的 酱 牛肉 很 地道 。",
            "Zhèjiān shítáng de bái qiējī hěn xiānměi .\\n这间 食堂 的 白 切鸡 很 鲜美 。"
        ),
        audioToSpeak = "这家饭馆的烤羊肉很好吃。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (鸡 -> ayam)
    Exercise(
        id = "u44_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鸡",
        targetPinyin = "jī",
        targetTranslation = "ayam",
        correctAnswer = "ayam",
        audioToSpeak = "鸡",
        pictureOptions = listOf(
            PictureOption("u44_s5_p1_opt7_1", "ayam", "", R.drawable.ic_food_fish, true),
            PictureOption("u44_s5_p1_opt7_2", "kambing", "", R.drawable.ic_food_meat, false),
            PictureOption("u44_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u44_s5_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (ayam -> jī)
    Exercise(
        id = "u44_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ayam",
        sentenceWithBlank = "鸡 (________)",
        targetHanzi = "鸡",
        targetPinyin = "jī",
        correctAnswer = "ji",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "鸡"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Sup ayam hangat bermanfaat bagi badan.)
    Exercise(
        id = "u44_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sup ayam hangat sangat bermanfaat bagi tubuh.",
        targetHanzi = "热 鸡汤 对 恢复 身体 很 有益 。",
        targetPinyin = "Rè jītāng duì huīfù shēntǐ hěn yǒuyì .",
        wordChips = listOf("热:Rè", "鸡汤:jītāng", "对:duì", "恢复:huīfù", "身体:shēntǐ", "很:hěn", "有益:yǒuyì", "。:."),
        correctAnswer = "热,鸡汤,对,恢复,身体,很,有益,。",
        audioToSpeak = "热鸡汤对恢复身体很有益。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Ternak Daging)
    Exercise(
        id = "u44_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s5_p1_m10_1", "羊", "yáng", "kambing"),
            MatchPairItem("u44_s5_p1_m10_2", "鸡", "jī", "ayam"),
            MatchPairItem("u44_s5_p1_m3", "鸡汤", "jītāng", "sup ayam"),
            MatchPairItem("u44_s5_p1_m4", "烤羊肉", "kǎoyángròu", "daging kambing panggang")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (牛 -> sapi / lembu)
    Exercise(
        id = "u44_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牛",
        targetPinyin = "niú",
        targetTranslation = "sapi",
        correctAnswer = "sapi",
        audioToSpeak = "牛",
        pictureOptions = listOf(
            PictureOption("u44_s5_p2_opt1", "sapi", "", R.drawable.ic_food_meat, true),
            PictureOption("u44_s5_p2_opt2", "pasar", "", R.drawable.ic_shop_supermarket, false),
            PictureOption("u44_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u44_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Lembu tua rajin membajak sawah.)
    Exercise(
        id = "u44_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lembu tua rajin membajak sawah di ladang.",
        targetHanzi = "老 黄牛 在 农田 努力 耕地 。",
        targetPinyin = "Lǎo huángniú zài nóngtián nǔlì gēngdì .",
        wordChips = listOf("老:Lǎo", "黄牛:huángniú", "在:zài", "农田:nóngtián", "努力:nǔlì", "耕地:gēngdì", "。:."),
        correctAnswer = "老,黄牛,在,农田,努力,耕地,。",
        audioToSpeak = "老黄牛在农田里努力耕地。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sapi & Memilih)
    Exercise(
        id = "u44_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s5_p2_m1", "牛", "niú", "sapi / lembu"),
            MatchPairItem("u44_s5_p2_m2", "选", "xuǎn", "memilih"),
            MatchPairItem("u44_s5_p2_m3_1", "挑选", "tiāoxuǎn", "memilih-milih"),
            MatchPairItem("u44_s5_p2_m4", "新鲜", "xīnxiān", "segar")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (sapi -> niú)
    Exercise(
        id = "u44_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sapi / lembu",
        sentenceWithBlank = "牛 (________)",
        targetHanzi = "牛",
        targetPinyin = "niú",
        correctAnswer = "niu",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "牛"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelanggan di kios buah memilih apel terbaik.",
        targetHanzi = "顾客 在 水果摊 挑选 最 好 苹果 。",
        targetPinyin = "Gùkè zài shuǐguǒtān tiāoxuǎn zuì hǎo píngguǒ .",
        wordChips = listOf("顾客:Gùkè", "在:zài", "水果摊:shuǐguǒtān", "挑选:tiāoxuǎn", "最:zuì", "好:hǎo", "苹果:píngguǒ", "。:."),
        correctAnswer = "顾客,在,水果摊,挑选,最,好,苹果,。",
        illustrationRes = 0,
        audioToSpeak = "顾客在水果摊前自由挑选最好的苹果。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "超市 卖 的 新鲜 牛肉 质量 很 棒 。",
        targetPinyin = "Chāoshì mài de xīnxiān niúròu zhìliàng hěn bàng .",
        targetTranslation = "Daging sapi segar di supermarket sangat bagus.",
        correctAnswer = "Chāoshì mài de xīnxiān niúròu zhìliàng hěn bàng .\\n超市 卖 的 新鲜 牛肉 质量 很 棒 。",
        options = listOf(
            "Chāoshì mài de xīnxiān niúròu zhìliàng hěn bàng .\\n超市 卖 的 新鲜 牛肉 质量 很 棒 。",
            "Shìchǎng mài de xīnxiān huóyú wèidào hěn xiān .\\n市场 卖 的 新鲜 活鱼 味道 很 鲜 。",
            "Shāngpù mài de nóngjiā jīdàn yíngyǎng hěn gāo .\\n商铺 卖 的 农家 鸡蛋 营养 很 高 。"
        ),
        audioToSpeak = "超市卖的新鲜牛肉质量很棒。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (选 -> memilih)
    Exercise(
        id = "u44_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "选",
        targetPinyin = "xuǎn",
        targetTranslation = "memilih",
        correctAnswer = "memilih",
        audioToSpeak = "选",
        pictureOptions = listOf(
            PictureOption("u44_s5_p2_opt7_1", "memilih", "", R.drawable.ic_shop_buy, true),
            PictureOption("u44_s5_p2_opt7_2", "sapi", "", R.drawable.ic_food_meat, false),
            PictureOption("u44_s5_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u44_s5_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (memilih -> xuǎn)
    Exercise(
        id = "u44_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memilih / menyeleksi",
        sentenceWithBlank = "选 (________)",
        targetHanzi = "选",
        targetPinyin = "xuǎn",
        correctAnswer = "xuan",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "选"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Tolong bantu saya pilih sebuah semangka manis.)
    Exercise(
        id = "u44_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong bantu saya memilih sebuah semangka yang manis.",
        targetHanzi = "请 帮 我 选 一 个 甜 西瓜 。",
        targetPinyin = "Qǐng bāng wǒ xuǎn yí gè tián xīguā .",
        wordChips = listOf("请:Qǐng", "帮:bāng", "我:wǒ", "选:xuǎn", "一:yí", "个:gè", "甜:tián", "西瓜:xīguā", "。:."),
        correctAnswer = "请,帮,我,选,一,个,甜,西瓜,。",
        audioToSpeak = "请帮我选一个甜西瓜。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Belanja & Pembayaran Bab 44)
    Exercise(
        id = "u44_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s5_p2_m10_1", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s5_p2_m10_2", "斤", "jīn", "jin (setengah kilo)"),
            MatchPairItem("u44_s5_p2_m3", "西瓜", "xīguā", "semangka"),
            MatchPairItem("u44_s5_p2_m4", "选", "xuǎn", "memilih")
        )
    )"""
    ]
}

# Output to files
base_dir = "/mnt/c/Users/Pongo/AndroidStudioProjects/halohanzi-part1/app/src/main/java/com/example/chineselearning/data/repository"

header = """package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption
"""

for s_num in range(1, 6):
    file_path = os.path.join(base_dir, f"Bab44Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab44Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab44Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 44 Stage 1 to 5 data files generated successfully!")
