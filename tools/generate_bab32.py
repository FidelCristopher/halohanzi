#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 32 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Postur Tubuh & Proporsi Fisik (矮, 胖, 瘦, 身高)
# =========================================================================
k1_p1_q4 = make_keys("ai")
k1_p1_q8 = make_keys("pang")
k1_p2_q4 = make_keys("shou")
k1_p2_q8 = make_keys("shengao")

check_tokens("哥哥 比 弟弟 矮 了 一点儿 。", "Gēge bǐ dìdi ǎi le yìdiǎnr .")
check_tokens("最近 吃 得 太 多 ， 感觉 自己 变 胖 了 。", "Zuìjìn chī de tài duō , gǎnjué zìjǐ biàn pàng le .")
check_tokens("小 猫 吃 得 太 胖 了 。", "Xiǎo māo chī de tài pàng le .")
check_tokens("小 狗 跑 得 太 慢 了 。", "Xiǎo gǒu pǎo de tài màn le .")
check_tokens("小 鸟 飞 得 太 高 了 。", "Xiǎo niǎo fēi de tài gāo le .")
check_tokens("那个 男人 长 得 又 矮 又 胖 。", "Nàge nánrén zhǎng de yòu ǎi yòu pàng .")

check_tokens("他 生病 之后 整 个 人 瘦 了 不少 。", "Tā shēngbìng zhīhòu zhěng gè rén shòu le bùshǎo .")
check_tokens("他 的 身高 有 一 米 八 二 。", "Tā de shēngāo yǒu yì mǐ bā èr .")
check_tokens("你 弟弟 的 身高 是 多少 ？", "Nǐ dìdi de shēngāo shì duōshao ?")
check_tokens("你 哥哥 的 体重 是 多少 ？", "Nǐ gēge de tǐzhòng shì duōshao ?")
check_tokens("你 朋友 的 成绩 是 多少 ？", "Nǐ péngyou de chéngjì shì duōshao ?")
check_tokens("他 最近 工作 很 忙 ， 瘦 了 很多 。", "Tā zuìjìn gōngzuò hěn máng , shòu le hěnduō .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (矮 -> pendek)
    Exercise(
        id = "u32_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        targetTranslation = "pendek",
        correctAnswer = "pendek",
        audioToSpeak = "矮",
        pictureOptions = listOf(
            PictureOption("u32_s1_p1_opt1", "pendek", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s1_p1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u32_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u32_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kakak laki-laki lebih pendek sedikit dari adik.)
    Exercise(
        id = "u32_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak laki-laki lebih pendek sedikit daripada adik.",
        targetHanzi = "哥哥 比 弟弟 矮 了 一点儿 。",
        targetPinyin = "Gēge bǐ dìdi ǎi le yìdiǎnr .",
        wordChips = listOf("哥哥:gēge", "比:bǐ", "弟弟:dìdi", "矮:ǎi", "了:le", "一点儿:yìdiǎnr", "。:.", "胖:pàng"),
        correctAnswer = "哥哥,比,弟弟,矮,了,一点儿,。",
        audioToSpeak = "哥哥比弟弟矮了一点儿。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Pendek & Gemuk)
    Exercise(
        id = "u32_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s1_p1_m1", "矮", "ǎi", "pendek / rendah"),
            MatchPairItem("u32_s1_p1_m2", "胖", "pàng", "gemuk"),
            MatchPairItem("u32_s1_p1_m3", "哥哥", "gēge", "kakak laki-laki"),
            MatchPairItem("u32_s1_p1_m4", "弟弟", "dìdi", "adik laki-laki")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (pendek -> ǎi)
    Exercise(
        id = "u32_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pendek",
        sentenceWithBlank = "矮 (________)",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        correctAnswer = "ai",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "矮"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir-akhir ini makan terlalu banyak, merasa diri sendiri bertambah gemuk.",
        targetHanzi = "最近 吃 得 太 多 ， 感觉 自己 变 胖 了 。",
        targetPinyin = "Zuìjìn chī de tài duō , gǎnjué zìjǐ biàn pàng le .",
        wordChips = listOf("最近:zuìjìn", "吃:chī", "得:de", "太:tài", "多:duō", "，:,", "感觉:gǎnjué", "自己:zìjǐ", "变:biàn", "胖:pàng", "了:le", "。:."),
        correctAnswer = "最近,吃,得,太,多,，,感觉,自己,变,胖,了,。",
        illustrationRes = 0,
        audioToSpeak = "最近吃得太多，感觉自己变胖了。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小 猫 吃 得 太 胖 了 。",
        targetPinyin = "Xiǎo māo chī de tài pàng le .",
        targetTranslation = "Kucing kecil itu makan terlalu gemuk.",
        correctAnswer = "Xiǎo māo chī de tài pàng le .\\n小 猫 吃 得 太 胖 了 。",
        options = listOf(
            "Xiǎo māo chī de tài pàng le .\\n小 猫 吃 得 太 胖 了 。",
            "Xiǎo gǒu pǎo de tài màn le .\\n小 狗 跑 得 太 慢 了 。",
            "Xiǎo niǎo fēi de tài gāo le .\\n小 鸟 飞 得 太 高 了 。"
        ),
        audioToSpeak = "小猫吃得太胖了。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (胖 -> gemuk)
    Exercise(
        id = "u32_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s1_p1_opt7_1", "gemuk", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u32_s1_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u32_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (gemuk -> pàng)
    Exercise(
        id = "u32_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gemuk",
        sentenceWithBlank = "胖 (________)",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        correctAnswer = "pang",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "胖"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Pria itu bertubuh agak pendek dan gemuk.)
    Exercise(
        id = "u32_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pria itu bertubuh agak pendek dan gemuk.",
        targetHanzi = "那个 男人 长 得 又 矮 又 胖 。",
        targetPinyin = "Nàge nánrén zhǎng de yòu ǎi yòu pàng .",
        wordChips = listOf("那个:nàge", "男人:nánrén", "长:zhǎng", "得:de", "又:yòu", "矮:ǎi", "又:yòu", "胖:pàng", "。:.", "瘦:shòu"),
        correctAnswer = "那个,男人,长,得,又,矮,又,胖,。",
        audioToSpeak = "那个男人长得又矮又胖。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pendek & Gemuk)
    Exercise(
        id = "u32_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s1_p1_m10_1", "矮", "ǎi", "pendek"),
            MatchPairItem("u32_s1_p1_m10_2", "胖", "pàng", "gemuk"),
            MatchPairItem("u32_s1_p1_m10_3", "变胖", "biàn pàng", "menjadi gemuk"),
            MatchPairItem("u32_s1_p1_m10_4", "感觉", "gǎnjué", "merasa")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (瘦 -> kurus)
    Exercise(
        id = "u32_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "瘦",
        targetPinyin = "shòu",
        targetTranslation = "kurus",
        correctAnswer = "kurus",
        audioToSpeak = "瘦",
        pictureOptions = listOf(
            PictureOption("u32_s1_p2_opt1", "kurus", "", R.drawable.art_person_guru, true),
            PictureOption("u32_s1_p2_opt2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u32_s1_p2_opt3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u32_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dia setelah sakit menjadi kurus banyak.)
    Exercise(
        id = "u32_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia setelah sakit badannya menjadi kurus banyak.",
        targetHanzi = "他 生病 之后 整 个 人 瘦 了 不少 。",
        targetPinyin = "Tā shēngbìng zhīhòu zhěng gè rén shòu le bùshǎo .",
        wordChips = listOf("他:tā", "生病:shēngbìng", "之后:zhīhòu", "整:zhěng", "个:gè", "人:rén", "瘦:shòu", "了:le", "不少:bùshǎo", "。:.", "胖:pàng"),
        correctAnswer = "他,生病,之后,整,个,人,瘦,了,不少,。",
        audioToSpeak = "他生病之后整个人瘦了不少。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kurus & Tinggi Badan)
    Exercise(
        id = "u32_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s1_p2_m1", "瘦", "shòu", "kurus"),
            MatchPairItem("u32_s1_p2_m2", "身高", "shēngāo", "tinggi badan"),
            MatchPairItem("u32_s1_p2_m3", "生病", "shēngbìng", "jatuh sakit"),
            MatchPairItem("u32_s1_p2_m4", "不少", "bùshǎo", "tidak sedikit / banyak")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kurus -> shòu)
    Exercise(
        id = "u32_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kurus",
        sentenceWithBlank = "瘦 (________)",
        targetHanzi = "瘦",
        targetPinyin = "shòu",
        correctAnswer = "shou",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "瘦"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tinggi badannya ada satu meter delapan puluh dua.",
        targetHanzi = "他 的 身高 有 一 米 八 二 。",
        targetPinyin = "Tā de shēngāo yǒu yì mǐ bā èr .",
        wordChips = listOf("他:tā", "的:de", "身高:shēngāo", "有:yǒu", "一:yì", "米:mǐ", "八:bā", "二:èr", "。:.", "瘦:shòu"),
        correctAnswer = "他,的,身高,有,一,米,八,二,。",
        illustrationRes = 0,
        audioToSpeak = "他的身高有一米八二。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 弟弟 的 身高 是 多少 ？",
        targetPinyin = "Nǐ dìdi de shēngāo shì duōshao ?",
        targetTranslation = "Berapa tinggi badan adik laki-lakimu?",
        correctAnswer = "Nǐ dìdi de shēngāo shì duōshao ?\\n你 弟弟 的 身高 是 多少 ？",
        options = listOf(
            "Nǐ dìdi de shēngāo shì duōshao ?\\n你 弟弟 的 身高 是 多少 ？",
            "Nǐ gēge de tǐzhòng shì duōshao ?\\n你 哥哥 的 体重 是 多少 ？",
            "Nǐ péngyou de chéngjì shì duōshao ?\\n你 朋友 的 成绩 是 多少 ？"
        ),
        audioToSpeak = "你弟弟的身高是多少？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (身高 -> tinggi badan)
    Exercise(
        id = "u32_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身高",
        targetPinyin = "shēngāo",
        targetTranslation = "tinggi badan",
        correctAnswer = "tinggi badan",
        audioToSpeak = "身高",
        pictureOptions = listOf(
            PictureOption("u32_s1_p2_opt7_1", "tinggi badan", "", R.drawable.art_person_guru, true),
            PictureOption("u32_s1_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s1_p2_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s1_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (tinggi badan -> shēngāo)
    Exercise(
        id = "u32_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tinggi badan",
        sentenceWithBlank = "身高 (________)",
        targetHanzi = "身高",
        targetPinyin = "shēngāo",
        correctAnswer = "shengao",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "身高"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia akhir-akhir ini sibuk kerja, kurus banyak.)
    Exercise(
        id = "u32_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia akhir-akhir ini sibuk kerja, kurus cukup banyak.",
        targetHanzi = "他 最近 工作 很 忙 ， 瘦 了 很多 。",
        targetPinyin = "Tā zuìjìn gōngzuò hěn máng , shòu le hěnduō .",
        wordChips = listOf("他:tā", "最近:zuìjìn", "工作:gōngzuò", "很:hěn", "忙:máng", "，:,", "瘦:shòu", "了:le", "很多:hěnduō", "。:.", "胖:pàng"),
        correctAnswer = "他,最近,工作,很,忙,，,瘦,了,很多,。",
        audioToSpeak = "他最近工作很忙，瘦了很多。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kurus & Tinggi Badan)
    Exercise(
        id = "u32_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s1_p2_m10_1", "瘦", "shòu", "kurus"),
            MatchPairItem("u32_s1_p2_m10_2", "身高", "shēngāo", "tinggi badan"),
            MatchPairItem("u32_s1_p2_m10_3", "工作", "gōngzuò", "bekerja"),
            MatchPairItem("u32_s1_p2_m10_4", "很多", "hěnduō", "banyak")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Wajah, Rambut & Panca Indra (头发, 脸, 耳朵, 嘴)
# =========================================================================
k2_p1_q4 = make_keys("toufa")
k2_p1_q8 = make_keys("lian")
k2_p2_q4 = make_keys("erduo")
k2_p2_q8 = make_keys("zui")

check_tokens("姐姐 留 着 长长 的 黑 头发 。", "Jiějie liú zhe chángcháng de hēi tóufa .")
check_tokens("运动 完 洗 个 脸 ， 感觉 特别 舒服 。", "Yùndòng wán xǐ gè liǎn , gǎnjué tèbié shūfu .")
check_tokens("那个 小孩 的 脸 圆圆 的 ， 很 可爱 。", "Nàge xiǎohái de liǎn yuányuán de , hěn kě'ài .")
check_tokens("那个 女孩 的 眼睛 大大 的 ， 很 漂亮 。", "Nàge nǚhái de yǎnjing dàdà de , hěn piàoliang .")
check_tokens("那个 男孩 的 个子 高高 的 ， 很 帅气 。", "Nàge nánhái de gèzi gāogāo de , hěn shuàiqì .")
check_tokens("弟弟 的 头发 剪 得 很 短 。", "Dìdi de tóufa jiǎn de hěn duǎn .")

check_tokens("小白兔 的 两 只 耳朵 长长 的 。", "Xiǎobáitù de liǎng zhī ěrduo chángcháng de .")
check_tokens("医生 让 他 张开 嘴 检查 身体 。", "Yīshēng ràng tā zhāngkāi zuǐ jiǎnchá shēntǐ .")
check_tokens("别 用 脏 手 去 碰 嘴巴 。", "Bié yòng zāng shǒu qù pèng zuǐba .")
check_tokens("别 用 脏 手 去 碰 眼睛 。", "Bié yòng zāng shǒu qù pèng yǎnjing .")
check_tokens("别 用 湿 手 去 碰 电源 。", "Bié yòng shī shǒu qù pèng diànyuán .")
check_tokens("爷爷 的 耳朵 听力 非常 好 。", "Yéye de ěrduo tīnglì fēicháng hǎo .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (头发 -> rambut)
    Exercise(
        id = "u32_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头发",
        targetPinyin = "tóufa",
        targetTranslation = "rambut",
        correctAnswer = "rambut",
        audioToSpeak = "头发",
        pictureOptions = listOf(
            PictureOption("u32_s2_p1_opt1", "rambut", "", R.drawable.art_child_girl, true),
            PictureOption("u32_s2_p1_opt2", "wajah", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s2_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kakak perempuan memiliki rambut panjang hitam.)
    Exercise(
        id = "u32_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak perempuan memiliki rambut panjang yang hitam.",
        targetHanzi = "姐姐 留 着 长长 的 黑 头发 。",
        targetPinyin = "Jiějie liú zhe chángcháng de hēi tóufa .",
        wordChips = listOf("姐姐:jiějie", "留:liú", "着:zhe", "长长:chángcháng", "的:de", "黑:hēi", "头发:tóufa", "。:.", "短:duǎn"),
        correctAnswer = "姐姐,留,着,长长,的,黑,头发,。",
        audioToSpeak = "姐姐留着长长的黑头发。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Rambut & Wajah)
    Exercise(
        id = "u32_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s2_p1_m1", "头发", "tóufa", "rambut"),
            MatchPairItem("u32_s2_p1_m2", "脸", "liǎn", "wajah / muka"),
            MatchPairItem("u32_s2_p1_m3", "黑色", "hēisè", "warna hitam"),
            MatchPairItem("u32_s2_p1_m4", "洗脸", "xǐliǎn", "cuci muka")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (rambut -> tóufa)
    Exercise(
        id = "u32_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rambut",
        sentenceWithBlank = "头发 (________)",
        targetHanzi = "头发",
        targetPinyin = "tóufa",
        correctAnswer = "toufa",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "头发"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah berolahraga mencuci muka, terasa sangat nyaman.",
        targetHanzi = "运动 完 洗 个 脸 ， 感觉 特别 舒服 。",
        targetPinyin = "Yùndòng wán xǐ gè liǎn , gǎnjué tèbié shūfu .",
        wordChips = listOf("运动:yùndòng", "完:wán", "洗:xǐ", "个:gè", "脸:liǎn", "，:,", "感觉:gǎnjué", "特别:tèbié", "舒服:shūfu", "。:."),
        correctAnswer = "运动,完,洗,个,脸,，,感觉,特别,舒服,。",
        illustrationRes = 0,
        audioToSpeak = "运动完洗个脸，感觉特别舒服。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那个 小孩 的 脸 圆圆 的 ， 很 可爱 。",
        targetPinyin = "Nàge xiǎohái de liǎn yuányuán de , hěn kě'ài .",
        targetTranslation = "Wajah anak kecil itu bundar dan sangat menggemaskan.",
        correctAnswer = "Nàge xiǎohái de liǎn yuányuán de , hěn kě'ài .\\n那个 小孩 的 脸 圆圆 的 ， 很 可爱 。",
        options = listOf(
            "Nàge xiǎohái de liǎn yuányuán de , hěn kě'ài .\\n那个 小孩 的 脸 圆圆 的 ， 很 可爱 。",
            "Nàge nǚhái de yǎnjing dàdà de , hěn piàoliang .\\n那个 女孩 的 眼睛 大大 的 ， 很 漂亮 。",
            "Nàge nánhái de gèzi gāogāo de , hěn shuàiqì .\\n那个 男孩 的 个子 高高 的 ， 很 帅气 。"
        ),
        audioToSpeak = "那个小孩的脸圆圆的，很可爱。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (脸 -> wajah / muka)
    Exercise(
        id = "u32_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脸",
        targetPinyin = "liǎn",
        targetTranslation = "wajah / muka",
        correctAnswer = "wajah / muka",
        audioToSpeak = "脸",
        pictureOptions = listOf(
            PictureOption("u32_s2_p1_opt7_1", "wajah / muka", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s2_p1_opt7_2", "rambut", "", R.drawable.art_child_girl, false),
            PictureOption("u32_s2_p1_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u32_s2_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (wajah -> liǎn)
    Exercise(
        id = "u32_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wajah / muka",
        sentenceWithBlank = "脸 (________)",
        targetHanzi = "脸",
        targetPinyin = "liǎn",
        correctAnswer = "lian",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "脸"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Rambut adik laki-laki dipotong pendek.)
    Exercise(
        id = "u32_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rambut adik laki-laki dipotong sangat pendek.",
        targetHanzi = "弟弟 的 头发 剪 得 很 短 。",
        targetPinyin = "Dìdi de tóufa jiǎn de hěn duǎn .",
        wordChips = listOf("弟弟:dìdi", "的:de", "头发:tóufa", "剪:jiǎn", "得:de", "很:hěn", "短:duǎn", "。:.", "长:cháng"),
        correctAnswer = "弟弟,的,头发,剪,得,很,短,。",
        audioToSpeak = "弟弟的头发剪得很短。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Rambut & Wajah)
    Exercise(
        id = "u32_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s2_p1_m10_1", "头发", "tóufa", "rambut"),
            MatchPairItem("u32_s2_p1_m10_2", "脸", "liǎn", "wajah / muka"),
            MatchPairItem("u32_s2_p1_m10_3", "舒服", "shūfu", "nyaman"),
            MatchPairItem("u32_s2_p1_m10_4", "可爱", "kě'ài", "lucu menggemaskan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (耳朵 -> telinga)
    Exercise(
        id = "u32_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "耳朵",
        targetPinyin = "ěrduo",
        targetTranslation = "telinga",
        correctAnswer = "telinga",
        audioToSpeak = "耳朵",
        pictureOptions = listOf(
            PictureOption("u32_s2_p2_opt1", "telinga", "", R.drawable.ic_body_eye, true),
            PictureOption("u32_s2_p2_opt2", "wajah", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s2_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kedua telinga kelinci putih kecil panjang sekali.)
    Exercise(
        id = "u32_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua telinga kelinci putih kecil panjang sekali.",
        targetHanzi = "小白兔 的 两 只 耳朵 长长 的 。",
        targetPinyin = "Xiǎobáitù de liǎng zhī ěrduo chángcháng de .",
        wordChips = listOf("小白兔:xiǎobáitù", "的:de", "两:liǎng", "只:zhī", "耳朵:ěrduo", "长长:chángcháng", "的:de", "。:.", "短:duǎn"),
        correctAnswer = "小白兔,的,两,只,耳朵,长长,的,。",
        audioToSpeak = "小白兔的两只耳朵长长的。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Telinga & Mulut)
    Exercise(
        id = "u32_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s2_p2_m1", "耳朵", "ěrduo", "telinga"),
            MatchPairItem("u32_s2_p2_m2", "嘴", "zuǐ", "mulut"),
            MatchPairItem("u32_s2_p2_m3", "长长的", "chángcháng de", "panjang-panjang"),
            MatchPairItem("u32_s2_p2_m4", "张开", "zhāngkāi", "membuka lebar")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (telinga -> ěrduo)
    Exercise(
        id = "u32_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "telinga",
        sentenceWithBlank = "耳朵 (________)",
        targetHanzi = "耳朵",
        targetPinyin = "ěrduo",
        correctAnswer = "erduo",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "耳朵"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dokter menyuruhnya membuka mulut memeriksa tubuh.",
        targetHanzi = "医生 让 他 张开 嘴 检查 身体 。",
        targetPinyin = "Yīshēng ràng tā zhāngkāi zuǐ jiǎnchá shēntǐ .",
        wordChips = listOf("医生:yīshēng", "让:ràng", "他:tā", "张开:zhāngkāi", "嘴:zuǐ", "检查:jiǎnchá", "身体:shēntǐ", "。:.", "耳朵:ěrduo"),
        correctAnswer = "医生,让,他,张开,嘴,检查,身体,。",
        illustrationRes = 0,
        audioToSpeak = "医生让他张开嘴检查身体。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 用 脏 手 去 碰 嘴巴 。",
        targetPinyin = "Bié yòng zāng shǒu qù pèng zuǐba .",
        targetTranslation = "Jangan gunakan tangan kotor menyentuh mulut.",
        correctAnswer = "Bié yòng zāng shǒu qù pèng zuǐba .\\n别 用 脏 手 去 碰 嘴巴 。",
        options = listOf(
            "Bié yòng zāng shǒu qù pèng zuǐba .\\n别 用 脏 手 去 碰 嘴巴 。",
            "Bié yòng zāng shǒu qù pèng yǎnjing .\\n别 用 脏 手 去 碰 眼睛 。",
            "Bié yòng shī shǒu qù pèng diànyuán .\\n别 用 湿 手 去 碰 电源 。"
        ),
        audioToSpeak = "别用脏手去碰嘴巴。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (嘴 -> mulut)
    Exercise(
        id = "u32_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嘴",
        targetPinyin = "zuǐ",
        targetTranslation = "mulut",
        correctAnswer = "mulut",
        audioToSpeak = "嘴",
        pictureOptions = listOf(
            PictureOption("u32_s2_p2_opt7_1", "mulut", "", R.drawable.art_person_murid, true),
            PictureOption("u32_s2_p2_opt7_2", "telinga", "", R.drawable.ic_body_eye, false),
            PictureOption("u32_s2_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u32_s2_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mulut -> zuǐ)
    Exercise(
        id = "u32_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mulut",
        sentenceWithBlank = "嘴 (________)",
        targetHanzi = "嘴",
        targetPinyin = "zuǐ",
        correctAnswer = "zui",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "嘴"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Pendengaran telinga kakek sangat baik.)
    Exercise(
        id = "u32_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Telinga kakek pendengarannya sangat baik.",
        targetHanzi = "爷爷 的 耳朵 听力 非常 好 。",
        targetPinyin = "Yéye de ěrduo tīnglì fēicháng hǎo .",
        wordChips = listOf("爷爷:yéye", "的:de", "耳朵:ěrduo", "听力:tīnglì", "非常:fēicháng", "好:hǎo", "。:.", "眼睛:yǎnjing"),
        correctAnswer = "爷爷,的,耳朵,听力,非常,好,。",
        audioToSpeak = "爷爷的耳朵听力非常好。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Telinga & Mulut)
    Exercise(
        id = "u32_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s2_p2_m10_1", "耳朵", "ěrduo", "telinga"),
            MatchPairItem("u32_s2_p2_m10_2", "嘴", "zuǐ", "mulut"),
            MatchPairItem("u32_s2_p2_m10_3", "检查", "jiǎnchá", "memeriksa"),
            MatchPairItem("u32_s2_p2_m10_4", "听力", "tīnglì", "pendengaran")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Gigi, Kaki & Tungkai Gerak (牙, 脚, 腿, 大小)
# =========================================================================
k3_p1_q4 = make_keys("ya")
k3_p1_q8 = make_keys("jiao")
k3_p2_q4 = make_keys("tui")
k3_p2_q8 = make_keys("daxiao")

check_tokens("每天 坚持 刷牙 ， 牙齿 才 会 健康 。", "Měitiān jiānchí shuāyá , yáchǐ cái huì jiànkāng .")
check_tokens("在 山路 上 走 了 半天 ， 脚 走酸 了 。", "Zài shānlù shang zǒu le bàntiān , jiǎo zǒusuān le .")
check_tokens("我 的 牙 有点儿 疼 ， 今天 要 去 医院 。", "Wǒ de yá yǒudiǎnr téng , jīntiān yào qù yīyuàn .")
check_tokens("我 的 脚 有点儿 酸 ， 今天 想 在 家 休息 。", "Wǒ de jiǎo yǒudiǎnr suān , jīntiān xiǎng zài jiā xiūxi .")
check_tokens("我 的 头 有点儿 晕 ， 今天 想 在 宿舍 睡觉 。", "Wǒ de tóu yǒudiǎnr yūn , jīntiān xiǎng zài sùshè shuìjiào .")
check_tokens("那个 小孩 的 脚 上 穿 着 白 鞋 。", "Nàge xiǎohái de jiǎo shang chuān zhe bái xié .")

check_tokens("踢球 的 时候 他 不 小心 碰伤 了 腿 。", "Tīqiú de shíhou tā bù xiǎoxīn pèngshāng le tuǐ .")
check_tokens("这 双 新 鞋 的 大小 正 合适 。", "Zhè shuāng xīn xié de dàxiǎo zhèng héshì .")
check_tokens("他 的 腿 很 长 ， 跑步 跑 得 很 快 。", "Tā de tuǐ hěn cháng , pǎobù pǎo de hěn kuài .")
check_tokens("他 的 手 很 大 ， 打球 打 得 很 好 。", "Tā de shǒu hěn dà , dǎqiú dǎ de hěn hǎo .")
check_tokens("他 的 个 很 高 ， 跳高 跳 得 很 远 。", "Tā de gè hěn gāo , tiàogāo tiào de hěn yuǎn .")
check_tokens("请问 我 能 试 一下 这 件 衣服 的 大小 吗 ？", "Qǐngwèn wǒ néng shì yíxià zhè jiàn yīfu de dàxiǎo ma ?")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (牙 -> gigi)
    Exercise(
        id = "u32_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牙",
        targetPinyin = "yá",
        targetTranslation = "gigi",
        correctAnswer = "gigi",
        audioToSpeak = "牙",
        pictureOptions = listOf(
            PictureOption("u32_s3_p1_opt1", "gigi", "", R.drawable.art_person_dokter, true),
            PictureOption("u32_s3_p1_opt2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s3_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u32_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Setiap hari rajin sikat gigi, gigi sehat.)
    Exercise(
        id = "u32_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap hari rajin sikat gigi, gigi baru bisa sehat.",
        targetHanzi = "每天 坚持 刷牙 ， 牙齿 才 会 健康 。",
        targetPinyin = "Měitiān jiānchí shuāyá , yáchǐ cái huì jiànkāng .",
        wordChips = listOf("每天:měitiān", "坚持:jiānchí", "刷牙:shuāyá", "，:,", "牙齿:yáchǐ", "才:cái", "会:huì", "健康:jiànkāng", "。:.", "脚:jiǎo"),
        correctAnswer = "每天,坚持,刷牙,，,牙齿,才,会,健康,。",
        audioToSpeak = "每天坚持刷牙，牙齿才会健康。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Gigi & Kaki)
    Exercise(
        id = "u32_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s3_p1_m1", "牙", "yá", "gigi"),
            MatchPairItem("u32_s3_p1_m2", "脚", "jiǎo", "kaki / telapak kaki"),
            MatchPairItem("u32_s3_p1_m3", "刷牙", "shuāyá", "menyikat gigi"),
            MatchPairItem("u32_s3_p1_m4", "健康", "jiànkāng", "sehat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (gigi -> yá)
    Exercise(
        id = "u32_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gigi",
        sentenceWithBlank = "牙 (________)",
        targetHanzi = "牙",
        targetPinyin = "yá",
        correctAnswer = "ya",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "牙"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di jalan gunung berjalan setengah hari, kaki terasa pegal.",
        targetHanzi = "在 山路 上 走 了 半天 ， 脚 走酸 了 。",
        targetPinyin = "Zài shānlù shang zǒu le bàntiān , jiǎo zǒusuān le .",
        wordChips = listOf("在:zài", "山路:shānlù", "上:shang", "走:zǒu", "了:le", "半天:bàntiān", "，:,", "脚:jiǎo", "走酸:zǒusuān", "了:le", "。:."),
        correctAnswer = "在,山路,上,走,了,半天,，,脚,走酸,了,。",
        illustrationRes = 0,
        audioToSpeak = "在山路上走了半天，脚走酸了。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 的 牙 有点儿 疼 ， 今天 要 去 医院 。",
        targetPinyin = "Wǒ de yá yǒudiǎnr téng , jīntiān yào qù yīyuàn .",
        targetTranslation = "Gigi saya agak sakit, hari ini harus pergi ke rumah sakit.",
        correctAnswer = "Wǒ de yá yǒudiǎnr téng , jīntiān yào qù yīyuàn .\\n我 的 牙 有点儿 疼 ， 今天 要 去 医院 。",
        options = listOf(
            "Wǒ de yá yǒudiǎnr téng , jīntiān yào qù yīyuàn .\\n我 的 牙 有点儿 疼 ， 今天 要 去 医院 。",
            "Wǒ de jiǎo yǒudiǎnr suān , jīntiān xiǎng zài jiā xiūxi .\\n我 的 脚 有点儿 酸 ， 今天 想 在 家 休息 。",
            "Wǒ de tóu yǒudiǎnr yūn , jīntiān xiǎng zài sùshè shuìjiào .\\n我 的 头 有点儿 晕 ， 今天 想 在 宿舍 睡觉 。"
        ),
        audioToSpeak = "我的牙有点儿疼，今天要去医院。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (脚 -> kaki / telapak kaki)
    Exercise(
        id = "u32_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脚",
        targetPinyin = "jiǎo",
        targetTranslation = "kaki / telapak kaki",
        correctAnswer = "kaki / telapak kaki",
        audioToSpeak = "脚",
        pictureOptions = listOf(
            PictureOption("u32_s3_p1_opt7_1", "kaki / telapak kaki", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s3_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s3_p1_opt7_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u32_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kaki -> jiǎo)
    Exercise(
        id = "u32_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaki / telapak kaki",
        sentenceWithBlank = "脚 (________)",
        targetHanzi = "脚",
        targetPinyin = "jiǎo",
        correctAnswer = "jiao",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "脚"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kaki anak itu memakai sepatu putih.)
    Exercise(
        id = "u32_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kaki anak kecil itu memakai sepasang sepatu putih.",
        targetHanzi = "那个 小孩 的 脚 上 穿 着 白 鞋 。",
        targetPinyin = "Nàge xiǎohái de jiǎo shang chuān zhe bái xié .",
        wordChips = listOf("那个:nàge", "小孩:xiǎohái", "的:de", "脚:jiǎo", "上:shang", "穿:chuān", "着:zhe", "白:bái", "鞋:xié", "。:.", "手:shǒu"),
        correctAnswer = "那个,小孩,的,脚,上,穿,着,白,鞋,。",
        audioToSpeak = "那个小孩的脚上穿着白鞋。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Gigi & Kaki)
    Exercise(
        id = "u32_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s3_p1_m10_1", "牙", "yá", "gigi"),
            MatchPairItem("u32_s3_p1_m10_2", "脚", "jiǎo", "kaki / telapak kaki"),
            MatchPairItem("u32_s3_p1_m10_3", "半天", "bàntiān", "lama / setengah hari"),
            MatchPairItem("u32_s3_p1_m10_4", "白鞋", "bái xié", "sepatu putih")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (腿 -> tungkai kaki)
    Exercise(
        id = "u32_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "腿",
        targetPinyin = "tuǐ",
        targetTranslation = "tungkai kaki",
        correctAnswer = "tungkai kaki",
        audioToSpeak = "腿",
        pictureOptions = listOf(
            PictureOption("u32_s3_p2_opt1", "tungkai kaki", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s3_p2_opt2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u32_s3_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u32_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Saat main bola dia terbentur tungkai kaki.)
    Exercise(
        id = "u32_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika main bola dia tidak sengaja terbentur kakinya.",
        targetHanzi = "踢球 的 时候 他 不 小心 碰伤 了 腿 。",
        targetPinyin = "Tīqiú de shíhou tā bù xiǎoxīn pèngshāng le tuǐ .",
        wordChips = listOf("踢球:tīqiú", "的:de", "时候:shíhou", "他:tā", "不:bù", "小心:xiǎoxīn", "碰伤:pèngshāng", "了:le", "腿:tuǐ", "。:.", "脚:jiǎo"),
        correctAnswer = "踢球,的,时候,他,不,小心,碰伤,了,腿,。",
        audioToSpeak = "踢球的时候他不小心碰伤了腿。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tungkai & Ukuran)
    Exercise(
        id = "u32_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s3_p2_m1", "腿", "tuǐ", "tungkai kaki"),
            MatchPairItem("u32_s3_p2_m2", "大小", "dàxiǎo", "ukuran / besar-kecil"),
            MatchPairItem("u32_s3_p2_m3", "踢球", "tīqiú", "bermain bola"),
            MatchPairItem("u32_s3_p2_m4", "合适", "héshì", "pas / cocok")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tungkai kaki -> tuǐ)
    Exercise(
        id = "u32_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tungkai kaki",
        sentenceWithBlank = "腿 (________)",
        targetHanzi = "腿",
        targetPinyin = "tuǐ",
        correctAnswer = "tui",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "腿"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ukuran sepasang sepatu baru ini pas sekali.",
        targetHanzi = "这 双 新 鞋 的 大小 正 合适 。",
        targetPinyin = "Zhè shuāng xīn xié de dàxiǎo zhèng héshì .",
        wordChips = listOf("这:zhè", "双:shuāng", "新:xīn", "鞋:xié", "的:de", "大小:dàxiǎo", "正:zhèng", "合适:héshì", "。:.", "腿:tuǐ"),
        correctAnswer = "这,双,新,鞋,的,大小,正,合适,。",
        illustrationRes = 0,
        audioToSpeak = "这双新鞋的大小正合适。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 腿 很 长 ， 跑步 跑 得 很 快 。",
        targetPinyin = "Tā de tuǐ hěn cháng , pǎobù pǎo de hěn kuài .",
        targetTranslation = "Kakinya sangat panjang, berlarinya sangat kencang.",
        correctAnswer = "Tā de tuǐ hěn cháng , pǎobù pǎo de hěn kuài .\\n他 的 腿 很 长 ， 跑步 跑 得 很 快 。",
        options = listOf(
            "Tā de tuǐ hěn cháng , pǎobù pǎo de hěn kuài .\\n他 的 腿 很 长 ， 跑步 跑 得 很 快 。",
            "Tā de shǒu hěn dà , dǎqiú dǎ de hěn hǎo .\\n他 的 手 很 大 ， 打球 打 得 很 好 。",
            "Tā de gè hěn gāo , tiàogāo tiào de hěn yuǎn .\\n他 的 个 很 高 ， 跳高 跳 得 很 远 。"
        ),
        audioToSpeak = "他的腿很长，跑步跑得很快。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (大小 -> ukuran)
    Exercise(
        id = "u32_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大小",
        targetPinyin = "dàxiǎo",
        targetTranslation = "ukuran",
        correctAnswer = "ukuran",
        audioToSpeak = "大小",
        pictureOptions = listOf(
            PictureOption("u32_s3_p2_opt7_1", "ukuran", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s3_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s3_p2_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u32_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (ukuran -> dàxiǎo)
    Exercise(
        id = "u32_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ukuran",
        sentenceWithBlank = "大小 (________)",
        targetHanzi = "大小",
        targetPinyin = "dàxiǎo",
        correctAnswer = "daxiao",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "大小"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Bolehkah saya mencoba ukuran baju ini?)
    Exercise(
        id = "u32_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bolehkah saya mencoba ukuran pakaian ini?",
        targetHanzi = "请问 我 能 试 一下 这 件 衣服 的 大小 吗 ？",
        targetPinyin = "Qǐngwèn wǒ néng shì yíxià zhè jiàn yīfu de dàxiǎo ma ?",
        wordChips = listOf("请问:qǐngwèn", "我:wǒ", "能:néng", "试:shì", "一下:yíxià", "这:zhè", "件:jiàn", "衣服:yīfu", "的:de", "大小:dàxiǎo", "吗？:ma?", "鞋:xié"),
        correctAnswer = "请问,我,能,试,一下,这,件,衣服,的,大小,吗？",
        audioToSpeak = "请问我能试一下这件衣服的大小吗？"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tungkai & Ukuran)
    Exercise(
        id = "u32_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s3_p2_m10_1", "腿", "tuǐ", "tungkai kaki"),
            MatchPairItem("u32_s3_p2_m10_2", "大小", "dàxiǎo", "ukuran"),
            MatchPairItem("u32_s3_p2_m3", "新鞋", "xīn xié", "sepatu baru"),
            MatchPairItem("u32_s3_p2_m4", "试一下", "shì yíxià", "mencoba sebentar")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Suara & Evaluasi Audio-Visual (声音, 声, 难看, 难听)
# =========================================================================
k4_p1_q4 = make_keys("shengyin")
k4_p1_q8 = make_keys("sheng")
k4_p2_q4 = make_keys("nankan")
k4_p2_q8 = make_keys("nanting")

check_tokens("外面 传来 了 非常 好听 的 唱歌 声音 。", "Wàimiàn chuánlái le fēicháng hǎotīng de chànggē shēngyīn .")
check_tokens("老师 大 声 提醒 大家 要 注意 安全 。", "Lǎoshī dà shēng tíxǐng dàjiā yào zhùyì ānquán .")
check_tokens("他 说话 的 声音 很 小 ， 我 没 听 清 。", "Tā shuōhuà de shēngyīn hěn xiǎo , wǒ méi tīng qīng .")
check_tokens("他 说话 的 声音 很 大 ， 我 听 得 懂 。", "Tā shuōhuà de shēngyīn hěn dà , wǒ tīng de dǒng .")
check_tokens("他 唱歌 的 声音 很 美 ， 我 很 喜欢 听 。", "Tā chànggē de shēngyīn hěn měi , wǒ hěn xǐhuan tīng .")
check_tokens("请 你 说话 的 声 大 一点儿 。", "Qǐng nǐ shuōhuà de shēng dà yìdiǎnr .")

check_tokens("这 件 衣服 的 颜色 搭配 得 很 难看 。", "Zhè jiàn yīfu de yánsè dāpèi de hěn nánkàn .")
check_tokens("机器 发出 的 声音 声音 真 难听 。", "Jīqì fāchū de shēngyīn shēngyīn zhēn nántīng .")
check_tokens("他 写 的 汉字 不 难看 ， 很 整齐 。", "Tā xiě de Hànzì bù nánkàn , hěn zhěngqí .")
check_tokens("他 画 的 画儿 不 难看 ， 很 漂亮 。", "Tā huà de huàr bù nánkàn , hěn piàoliang .")
check_tokens("他 做 的 菜肴 不 难吃 ， 很 美味 。", "Tā zuò de càiyáo bù nánchī , hěn měiwèi .")
check_tokens("他 唱歌 有点儿 难听 ， 但是 他 很 自信 。", "Tā chànggē yǒudiǎnr nántīng , dànshì tā hěn zìxìn .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (声音 -> suara / bunyi)
    Exercise(
        id = "u32_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "声音",
        targetPinyin = "shēngyīn",
        targetTranslation = "suara / bunyi",
        correctAnswer = "suara / bunyi",
        audioToSpeak = "声音",
        pictureOptions = listOf(
            PictureOption("u32_s4_p1_opt1", "suara / bunyi", "", R.drawable.art_child_girl, true),
            PictureOption("u32_s4_p1_opt2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s4_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dari luar terdengar suara nyanyian merdu.)
    Exercise(
        id = "u32_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dari luar terdengar suara nyanyian yang sangat merdu.",
        targetHanzi = "外面 传来 了 非常 好听 的 唱歌 声音 。",
        targetPinyin = "Wàimiàn chuánlái le fēicháng hǎotīng de chànggē shēngyīn .",
        wordChips = listOf("外面:wàimiàn", "传来:chuánlái", "了:le", "非常:fēicháng", "好听:hǎotīng", "的:de", "唱歌:chànggē", "声音:shēngyīn", "。:.", "难听:nántīng"),
        correctAnswer = "外面,传来,了,非常,好听,的,唱歌,声音,。",
        audioToSpeak = "外面传来了非常好听的唱歌声音。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Suara & Bunyi)
    Exercise(
        id = "u32_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s4_p1_m1", "声音", "shēngyīn", "suara / bunyi"),
            MatchPairItem("u32_s4_p1_m2", "声", "shēng", "suara / nada"),
            MatchPairItem("u32_s4_p1_m3", "大声", "dàshēng", "suara keras"),
            MatchPairItem("u32_s4_p1_m4", "好听", "hǎotīng", "merdu didengar")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (suara -> shēngyīn)
    Exercise(
        id = "u32_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suara / bunyi",
        sentenceWithBlank = "声音 (________)",
        targetHanzi = "声音",
        targetPinyin = "shēngyīn",
        correctAnswer = "shengyin",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "声音"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru dengan suara keras mengingatkan agar menjaga keselamatan.",
        targetHanzi = "老师 大 声 提醒 大家 要 注意 安全 。",
        targetPinyin = "Lǎoshī dà shēng tíxǐng dàjiā yào zhùyì ānquán .",
        wordChips = listOf("老师:lǎoshī", "大:dà", "声:shēng", "提醒:tíxǐng", "大家:dàjiā", "要:yào", "注意:zhùyì", "安全:ānquán", "。:."),
        correctAnswer = "老师,大,声,提醒,大家,要,注意,安全,。",
        illustrationRes = 0,
        audioToSpeak = "老师大声提醒大家要注意安全。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 说话 的 声音 很 小 ， 我 没 听 清 。",
        targetPinyin = "Tā shuōhuà de shēngyīn hěn xiǎo , wǒ méi tīng qīng .",
        targetTranslation = "Suara bicaranya sangat kecil, saya tidak mendengar dengan jelas.",
        correctAnswer = "Tā shuōhuà de shēngyīn hěn xiǎo , wǒ méi tīng qīng .\\n他 说话 的 声音 很 小 ， 我 没 听 清 。",
        options = listOf(
            "Tā shuōhuà de shēngyīn hěn xiǎo , wǒ méi tīng qīng .\\n他 说话 的 声音 很 小 ， 我 没 听 清 。",
            "Tā shuōhuà de shēngyīn hěn dà , wǒ tīng de dǒng .\\n他 说话 的 声音 很 大 ， 我 听 得 懂 。",
            "Tā chànggē de shēngyīn hěn měi , wǒ hěn xǐhuan tīng .\\n他 唱歌 的 声音 很 美 ， 我 很 喜欢 听 。"
        ),
        audioToSpeak = "他说话的声音很小，我没听清。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (声 -> suara / nada)
    Exercise(
        id = "u32_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "声",
        targetPinyin = "shēng",
        targetTranslation = "suara / nada",
        correctAnswer = "suara / nada",
        audioToSpeak = "声",
        pictureOptions = listOf(
            PictureOption("u32_s4_p1_opt7_1", "suara / nada", "", R.drawable.art_person_guru, true),
            PictureOption("u32_s4_p1_opt7_2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s4_p1_opt7_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u32_s4_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (suara/nada -> shēng)
    Exercise(
        id = "u32_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suara / nada",
        sentenceWithBlank = "声 (________)",
        targetHanzi = "声",
        targetPinyin = "shēng",
        correctAnswer = "sheng",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "声"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Tolong berbicara dengan suara lebih keras sedikit.)
    Exercise(
        id = "u32_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong bicaramu bersuara lebih keras sedikit.",
        targetHanzi = "请 你 说话 的 声 大 一点儿 。",
        targetPinyin = "Qǐng nǐ shuōhuà de shēng dà yìdiǎnr .",
        wordChips = listOf("请:qǐng", "你:nǐ", "说话:shuōhuà", "的:de", "声:shēng", "大:dà", "一点儿:yìdiǎnr", "。:.", "小:xiǎo"),
        correctAnswer = "请,你,说话,的,声,大,一点儿,。",
        audioToSpeak = "请你说话的声大一点儿。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Suara & Nada)
    Exercise(
        id = "u32_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s4_p1_m10_1", "声音", "shēngyīn", "suara / bunyi"),
            MatchPairItem("u32_s4_p1_m10_2", "声", "shēng", "suara / nada"),
            MatchPairItem("u32_s4_p1_m10_3", "提醒", "tíxǐng", "mengingatkan"),
            MatchPairItem("u32_s4_p1_m10_4", "清楚", "qīngchu", "jelas")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (难看 -> jelek dipandang)
    Exercise(
        id = "u32_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难看",
        targetPinyin = "nánkàn",
        targetTranslation = "jelek dipandang",
        correctAnswer = "jelek dipandang",
        audioToSpeak = "难看",
        pictureOptions = listOf(
            PictureOption("u32_s4_p2_opt1", "jelek dipandang", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s4_p2_opt2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u32_s4_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Warna baju ini tampak jelek sekali.)
    Exercise(
        id = "u32_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Paduan warna pakaian ini tampak sangat jelek.",
        targetHanzi = "这 件 衣服 的 颜色 搭配 得 很 难看 。",
        targetPinyin = "Zhè jiàn yīfu de yánsè dāpèi de hěn nánkàn .",
        wordChips = listOf("这:zhè", "件:jiàn", "衣服:yīfu", "的:de", "颜色:yánsè", "搭配:dāpèi", "得:de", "很:hěn", "难看:nánkàn", "。:.", "好看:hǎokàn"),
        correctAnswer = "这,件,衣服,的,颜色,搭配,得,很,难看,。",
        audioToSpeak = "这件衣服的颜色搭配得很难看。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Jelek & Sumbang)
    Exercise(
        id = "u32_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s4_p2_m1", "难看", "nánkàn", "jelek dipandang"),
            MatchPairItem("u32_s4_p2_m2", "难听", "nántīng", "sumbang didengar"),
            MatchPairItem("u32_s4_p2_m3", "衣服", "yīfu", "pakaian"),
            MatchPairItem("u32_s4_p2_m4", "噪音", "zàoyīn", "kebisingan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (jelek dipandang -> nánkàn)
    Exercise(
        id = "u32_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelek dipandang",
        sentenceWithBlank = "难看 (________)",
        targetHanzi = "难看",
        targetPinyin = "nánkàn",
        correctAnswer = "nankan",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "难看"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bunyi yang dikeluarkan mesin sungguh tidak enak didengar.",
        targetHanzi = "机器 发出 的 声音 声音 真 难听 。",
        targetPinyin = "Jīqì fāchū de shēngyīn shēngyīn zhēn nántīng .",
        wordChips = listOf("机器:jīqì", "发出:fāchū", "的:de", "声音:shēngyīn", "声音:shēngyīn", "真:zhēn", "难听:nántīng", "。:.", "好听:hǎotīng"),
        correctAnswer = "机器,发出,的,声音,声音,真,难听,。",
        illustrationRes = 0,
        audioToSpeak = "机器发出的声音声音真难听。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 写 的 汉字 不 难看 ， 很 整齐 。",
        targetPinyin = "Tā xiě de Hànzì bù nánkàn , hěn zhěngqí .",
        targetTranslation = "Karakter Hanzi tulisannya tidak jelek, sangat rapi.",
        correctAnswer = "Tā xiě de Hànzì bù nánkàn , hěn zhěngqí .\\n他 写 的 汉字 不 难看 ， 很 整齐 。",
        options = listOf(
            "Tā xiě de Hànzì bù nánkàn , hěn zhěngqí .\\n他 写 的 汉字 不 难看 ， 很 整齐 。",
            "Tā huà de huàr bù nánkàn , hěn piàoliang .\\n他 画 的 画儿 不 难看 ， 很 漂亮 。",
            "Tā zuò de càiyáo bù nánchī , hěn měiwèi .\\n他 做 的 菜肴 不 难吃 ， 很 美味 。"
        ),
        audioToSpeak = "他写的汉字不难看，很整齐。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (难听 -> sumbang didengar)
    Exercise(
        id = "u32_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难听",
        targetPinyin = "nántīng",
        targetTranslation = "sumbang didengar",
        correctAnswer = "sumbang didengar",
        audioToSpeak = "难听",
        pictureOptions = listOf(
            PictureOption("u32_s4_p2_opt7_1", "sumbang didengar", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s4_p2_opt7_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u32_s4_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u32_s4_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (sumbang didengar -> nántīng)
    Exercise(
        id = "u32_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumbang didengar",
        sentenceWithBlank = "难听 (________)",
        targetHanzi = "难听",
        targetPinyin = "nántīng",
        correctAnswer = "nanting",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "难听"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia bernyanyi agak sumbang tetapi percaya diri.)
    Exercise(
        id = "u32_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bernyanyi agak sumbang, tetapi dia sangat percaya diri.",
        targetHanzi = "他 唱歌 有点儿 难听 ， 但是 他 很 自信 。",
        targetPinyin = "Tā chànggē yǒudiǎnr nántīng , dànshì tā hěn zìxìn .",
        wordChips = listOf("他:tā", "唱歌:chànggē", "有点儿:yǒudiǎnr", "难听:nántīng", "，:,", "但是:dànshì", "他:tā", "很:hěn", "自信:zìxìn", "。:."),
        correctAnswer = "他,唱歌,有点儿,难听,，,但是,他,很,自信,。",
        audioToSpeak = "他唱歌有点儿难听，但是他很自信。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jelek & Sumbang)
    Exercise(
        id = "u32_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s4_p2_m10_1", "难看", "nánkàn", "jelek dipandang"),
            MatchPairItem("u32_s4_p2_m10_2", "难听", "nántīng", "sumbang didengar"),
            MatchPairItem("u32_s4_p2_m10_3", "汉字", "Hànzì", "karakter Hanzi"),
            MatchPairItem("u32_s4_p2_m10_4", "整齐", "zhěngqí", "rapi teratur")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Kebersihan, Pertumbuhan & Evaluasi Bab 32 (干净, 脏, 长, 像)
# =========================================================================
k5_p1_q4 = make_keys("ganjing")
k5_p1_q8 = make_keys("zang")
k5_p2_q4 = make_keys("zhang")
k5_p2_q8 = make_keys("xiang")

check_tokens("同学 们 把 教室 打扫 得 干干净净 。", "Tóngxué men bǎ jiàoshì dǎsǎo de gāngānjìngjìng .")
check_tokens("这 件 白 衬衫 脏 了 ， 要 赶紧 洗 。", "Zhè jiàn bái chènshān zāng le , yào gǎnjǐn xǐ .")
check_tokens("他 的 房间 收拾 得 非常 干净 。", "Tā de fángjiān shōushi de fēicháng gānjìng .")
check_tokens("他 的 桌子 整理 得 非常 整齐 。", "Tā de zhuōzi zhěnglǐ de fēicháng zhěngqí .")
check_tokens("他 的 衣服 洗 得 非常 干净 。", "Tā de yīfu xǐ de fēicháng gānjìng .")
check_tokens("你 的 手 脏 了 ， 吃饭 前 要 洗手 。", "Nǐ de shǒu zāng le , chīfàn qián yào xǐshǒu .")

check_tokens("几 年 不 见 ， 这个 男孩 长 得 很 高 。", "Jǐ nián bú jiàn , zhège nánhái zhǎng de hěn gāo .")
check_tokens("小 女儿 的 眼睛 长 得 很 像 母亲 。", "Xiǎo nǚ'ér de yǎnjing zhǎng de hěn xiàng mǔqīn .")
check_tokens("弟弟 长 得 越来越 像 爸爸 了 。", "Dìdi zhǎng de yuèláiyuè xiàng bàba le .")
check_tokens("妹妹 长 得 越来越 像 妈妈 了 。", "Mèimei zhǎng de yuèláiyuè xiàng māma le .")
check_tokens("哥哥 长 得 越来越 像 爷爷 了 。", "Gēge zhǎng de yuèláiyuè xiàng yéye le .")
check_tokens("这个 小 孩子 长 得 真 讨人 喜欢 。", "Zhège xiǎo háizi zhǎng de zhēn tǎorén xǐhuan .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (干净 -> bersih)
    Exercise(
        id = "u32_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干净",
        targetPinyin = "gānjìng",
        targetTranslation = "bersih",
        correctAnswer = "bersih",
        audioToSpeak = "干净",
        pictureOptions = listOf(
            PictureOption("u32_s5_p1_opt1", "bersih", "", R.drawable.art_fam_home, true),
            PictureOption("u32_s5_p1_opt2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s5_p1_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Murid membersihkan kelas hingga bersih rapi.)
    Exercise(
        id = "u32_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Murid-murid membersihkan ruang kelas hingga bersih rapi.",
        targetHanzi = "同学 们 把 教室 打扫 得 干干净净 。",
        targetPinyin = "Tóngxué men bǎ jiàoshì dǎsǎo de gāngānjìngjìng .",
        wordChips = listOf("同学:tóngxué", "们:men", "把:bǎ", "教室:jiàoshì", "打扫:dǎsǎo", "得:de", "干干净净:gāngānjìngjìng", "。:.", "脏:zāng"),
        correctAnswer = "同学,们,把,教室,打扫,得,干干净净,。",
        audioToSpeak = "同学们把教室打扫得干干净净。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bersih & Kotor)
    Exercise(
        id = "u32_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s5_p1_m1", "干净", "gānjìng", "bersih"),
            MatchPairItem("u32_s5_p1_m2", "脏", "zāng", "kotor"),
            MatchPairItem("u32_s5_p1_m3", "打扫", "dǎsǎo", "membersihkan"),
            MatchPairItem("u32_s5_p1_m4", "教室", "jiàoshì", "ruang kelas")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (bersih -> gānjìng)
    Exercise(
        id = "u32_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersih",
        sentenceWithBlank = "干净 (________)",
        targetHanzi = "干净",
        targetPinyin = "gānjìng",
        correctAnswer = "ganjing",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "干净"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemeja putih ini sudah kotor, harus lekas dicuci.",
        targetHanzi = "这 件 白 衬衫 脏 了 ， 要 赶紧 洗 。",
        targetPinyin = "Zhè jiàn bái chènshān zāng le , yào gǎnjǐn xǐ .",
        wordChips = listOf("这:zhè", "件:jiàn", "白:bái", "衬衫:chènshān", "脏:zāng", "了:le", "，:,", "要:yào", "赶紧:gǎnjǐn", "洗:xǐ", "。:."),
        correctAnswer = "这,件,白,衬衫,脏,了,，,要,赶紧,洗,。",
        illustrationRes = 0,
        audioToSpeak = "这件白衬衫脏了，要赶紧洗。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 房间 收拾 得 非常 干净 。",
        targetPinyin = "Tā de fángjiān shōushi de fēicháng gānjìng .",
        targetTranslation = "Kamarnya dibereskan dengan sangat bersih.",
        correctAnswer = "Tā de fángjiān shōushi de fēicháng gānjìng .\\n他 的 房间 收拾 得 非常 干净 。",
        options = listOf(
            "Tā de fángjiān shōushi de fēicháng gānjìng .\\n他 的 房间 收拾 得 非常 干净 。",
            "Tā de zhuōzi zhěnglǐ de fēicháng zhěngqí .\\n他 的 桌子 整理 得 非常 整齐 。",
            "Tā de yīfu xǐ de fēicháng gānjìng .\\n他 的 衣服 洗 得 非常 干净 。"
        ),
        audioToSpeak = "他的房间收拾得非常干净。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (脏 -> kotor)
    Exercise(
        id = "u32_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脏",
        targetPinyin = "zāng",
        targetTranslation = "kotor",
        correctAnswer = "kotor",
        audioToSpeak = "脏",
        pictureOptions = listOf(
            PictureOption("u32_s5_p1_opt7_1", "kotor", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s5_p1_opt7_2", "bersih", "", R.drawable.art_fam_home, false),
            PictureOption("u32_s5_p1_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u32_s5_p1_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kotor -> zāng)
    Exercise(
        id = "u32_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kotor",
        sentenceWithBlank = "脏 (________)",
        targetHanzi = "脏",
        targetPinyin = "zāng",
        correctAnswer = "zang",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "脏"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Tanganmu kotor, sebelum makan cuci tangan.)
    Exercise(
        id = "u32_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tanganmu kotor, sebelum makan harus cuci tangan.",
        targetHanzi = "你 的 手 脏 了 ， 吃饭 前 要 洗手 。",
        targetPinyin = "Nǐ de shǒu zāng le , chīfàn qián yào xǐshǒu .",
        wordChips = listOf("你:nǐ", "的:de", "手:shǒu", "脏:zāng", "了:le", "，:,", "吃饭:chīfàn", "前:qián", "要:yào", "洗手:xǐshǒu", "。:."),
        correctAnswer = "你,的,手,脏,了,，,吃饭,前,要,洗手,。",
        audioToSpeak = "你的手脏了，吃饭前要洗手。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bersih & Kotor)
    Exercise(
        id = "u32_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s5_p1_m10_1", "干净", "gānjìng", "bersih"),
            MatchPairItem("u32_s5_p1_m10_2", "脏", "zāng", "kotor"),
            MatchPairItem("u32_s5_p1_m10_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u32_s5_p1_m10_4", "洗手", "xǐshǒu", "cuci tangan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (长 -> tumbuh / beranjak)
    Exercise(
        id = "u32_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长",
        targetPinyin = "zhǎng",
        targetTranslation = "tumbuh / beranjak",
        correctAnswer = "tumbuh / beranjak",
        audioToSpeak = "长",
        pictureOptions = listOf(
            PictureOption("u32_s5_p2_opt1", "tumbuh / beranjak", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s5_p2_opt2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u32_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u32_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Beberapa tahun tak bertemu, anak ini tumbuh tinggi.)
    Exercise(
        id = "u32_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beberapa tahun tak bertemu, anak ini tumbuh sangat tinggi.",
        targetHanzi = "几 年 不 见 ， 这个 男孩 长 得 很 高 。",
        targetPinyin = "Jǐ nián bú jiàn , zhège nánhái zhǎng de hěn gāo .",
        wordChips = listOf("几:jǐ", "年:nián", "不:bú", "见:jiàn", "，:,", "这个:zhège", "男孩:nánhái", "长:zhǎng", "得:de", "很:hěn", "高:gāo", "。:."),
        correctAnswer = "几,年,不,见,，,这个,男孩,长,得,很,高,。",
        audioToSpeak = "几年不见，这个男孩长得很高。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tumbuh & Mirip)
    Exercise(
        id = "u32_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s5_p2_m1", "长", "zhǎng", "tumbuh / beranjak"),
            MatchPairItem("u32_s5_p2_m2", "像", "xiàng", "mirip / seperti"),
            MatchPairItem("u32_s5_p2_m3", "眼睛", "yǎnjing", "mata"),
            MatchPairItem("u32_s5_p2_m4", "笑容", "xiàoróng", "senyuman")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tumbuh -> zhǎng)
    Exercise(
        id = "u32_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tumbuh / beranjak",
        sentenceWithBlank = "长 (________)",
        targetHanzi = "长",
        targetPinyin = "zhǎng",
        correctAnswer = "zhang",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "长"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mata anak perempuan kecil itu tumbuh sangat mirip ibunya.",
        targetHanzi = "小 女儿 的 眼睛 长 得 很 像 母亲 。",
        targetPinyin = "Xiǎo nǚ'ér de yǎnjing zhǎng de hěn xiàng mǔqīn .",
        wordChips = listOf("小:xiǎo", "女儿:nǚ'ér", "的:de", "眼睛:yǎnjing", "长:zhǎng", "得:de", "很:hěn", "像:xiàng", "母亲:mǔqīn", "。:."),
        correctAnswer = "小,女儿,的,眼睛,长,得,很,像,母亲,。",
        illustrationRes = 0,
        audioToSpeak = "小女儿的眼睛长得很像母亲。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 长 得 越来越 像 爸爸 了 。",
        targetPinyin = "Dìdi zhǎng de yuèláiyuè xiàng bàba le .",
        targetTranslation = "Adik laki-laki tumbuh semakin mirip ayahnya.",
        correctAnswer = "Dìdi zhǎng de yuèláiyuè xiàng bàba le .\\n弟弟 长 得 越来越 像 爸爸 了 。",
        options = listOf(
            "Dìdi zhǎng de yuèláiyuè xiàng bàba le .\\n弟弟 长 得 越来越 像 爸爸 了 。",
            "Mèimei zhǎng de yuèláiyuè xiàng māma le .\\n妹妹 长 得 越来越 像 妈妈 了 。",
            "Gēge zhǎng de yuèláiyuè xiàng yéye le .\\n哥哥 长 得 越来越 像 爷爷 了 。"
        ),
        audioToSpeak = "弟弟长得越来越像爸爸了。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (像 -> mirip / seperti)
    Exercise(
        id = "u32_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "像",
        targetPinyin = "xiàng",
        targetTranslation = "mirip / seperti",
        correctAnswer = "mirip / seperti",
        audioToSpeak = "像",
        pictureOptions = listOf(
            PictureOption("u32_s5_p2_opt7_1", "mirip / seperti", "", R.drawable.art_rel_couple, true),
            PictureOption("u32_s5_p2_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u32_s5_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u32_s5_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mirip -> xiàng)
    Exercise(
        id = "u32_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mirip / seperti",
        sentenceWithBlank = "像 (________)",
        targetHanzi = "像",
        targetPinyin = "xiàng",
        correctAnswer = "xiang",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "像"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Anak kecil ini tampak sangat menyenangkan.)
    Exercise(
        id = "u32_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bocah ini tumbuh tampak sangat menggemaskan.",
        targetHanzi = "这个 小 孩子 长 得 真 讨人 喜欢 。",
        targetPinyin = "Zhège xiǎo háizi zhǎng de zhēn tǎorén xǐhuan .",
        wordChips = listOf("这个:zhège", "小:xiǎo", "孩子:háizi", "长:zhǎng", "得:de", "真:zhēn", "讨人:tǎorén", "喜欢:xǐhuan", "。:."),
        correctAnswer = "这个,小,孩子,长,得,真,讨人,喜欢,。",
        audioToSpeak = "这个小孩子长得真讨人喜欢。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Fisik Bab 32)
    Exercise(
        id = "u32_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s5_p2_m10_1", "矮", "ǎi", "pendek"),
            MatchPairItem("u32_s5_p2_m10_2", "干净", "gānjìng", "bersih"),
            MatchPairItem("u32_s5_p2_m10_3", "长", "zhǎng", "tumbuh"),
            MatchPairItem("u32_s5_p2_m10_4", "像", "xiàng", "mirip / seperti")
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
    file_path = os.path.join(base_dir, f"Bab32Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab32Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab32Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 32 Stage 1 to 5 data files generated successfully!")
