#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 48 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Dunia Satwa, Kebun Binatang & Ikon Panda (动物, 动物园, 大熊猫, 养)
# =========================================================================
k1_p1_q4 = make_keys("dongwu")
k1_p1_q8 = make_keys("dongwuyuan")
k1_p2_q4 = make_keys("daxiongmao")
k1_p2_q8 = make_keys("yang")

check_tokens("保护 野生 动物 是 大家 的 责任 。", "Bǎohù yěshēng dòngwù shì dàjiā de zérèn .")
check_tokens("周末 爸爸 带 我 去 动物园 玩耍 。", "Zhōumò bàba dài wǒ qù dòngwùyuán wánshuǎ .")
check_tokens("动物园 里 有 许多 珍稀 的 动物 。", "Dòngwùyuán lǐ yǒu xǔduō zhēnxī de dòngwù .")
check_tokens("森林 里 有 各种 活泼 的 鸟类 。", "Sēnlín lǐ yǒu gèzhǒng huópo de niǎolèi .")
check_tokens("海洋 中 有 丰富 奇妙 的 生物 。", "Hǎiyáng zhōng yǒu fēngfù qímiào de shēngwù .")
check_tokens("孩子们 喜欢 观察 各种 动物 生活 习性 。", "Háizimen xǐhuan guānchá gèzhǒng dòngwù shēnghuó xíxìng .")

check_tokens("大熊猫 是 世界 喜爱 的 珍贵 国宝 。", "Dàxióngmāo shì shìjiè xǐ’ài de zhēnguì guóbǎo .")
check_tokens("奶奶 在 院子 里 养 了 小狗 。", "Nǎinai zài yuànzi lǐ yǎng le xiǎogǒu .")
check_tokens("大熊猫 喜欢 坐着 吃 新鲜 的 竹子 。", "Dàxióngmāo xǐhuan zuòzhe chī xīnxiān de zhúzi .")
check_tokens("小松鼠 喜欢 敏捷 采摘 甜美 的 果实 。", "Xiǎosōngshǔ xǐhuan mǐnjié cǎizhāi tiánměi de guǒshí .")
check_tokens("大白鹅 喜欢 悠闲 游弋 清澈 的 湖水 。", "Dàbái'é xǐhuan yōuxián yóuyì qīngchè de húshuǐ .")
check_tokens("养 宠物 需要 足够 的 爱心 与 耐心 。", "Yǎng chǒngwù xūyào zúgòu de àixīn yǔ nàixīn .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (动物 -> satwa / hewan)
    Exercise(
        id = "u48_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "satwa",
        correctAnswer = "satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s1_p1_opt1", "satwa", "", R.drawable.ic_nature_bird_singing, true),
            PictureOption("u48_s1_p1_opt2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u48_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Melindungi satwa liar adalah tanggung jawab bersama.)
    Exercise(
        id = "u48_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melindungi satwa liar adalah tanggung jawab kita semua.",
        targetHanzi = "保护 野生 动物 是 大家 的 责任 。",
        targetPinyin = "Bǎohù yěshēng dòngwù shì dàjiā de zérèn .",
        wordChips = listOf("保护:Bǎohù", "野生:yěshēng", "动物:dòngwù", "是:shì", "大家:dàjiā", "的:de", "责任:zérèn", "。:."),
        correctAnswer = "保护,野生,动物,是,大家,的,责任,。",
        audioToSpeak = "保护野生动物及其栖息环境是全人类共同的重大责任。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Satwa & Kebun Binatang)
    Exercise(
        id = "u48_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s1_p1_m1", "动物", "dòngwù", "satwa / hewan"),
            MatchPairItem("u48_s1_p1_m2", "动物园", "dòngwùyuán", "kebun binatang"),
            MatchPairItem("u48_s1_p1_m3", "保护", "bǎohù", "melindungi"),
            MatchPairItem("u48_s1_p1_m4", "野生", "yěshēng", "satwa liar")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (satwa -> dòngwù)
    Exercise(
        id = "u48_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satwa / hewan",
        sentenceWithBlank = "动物 (________)",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        correctAnswer = "dongwu",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "动物"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan ayah mengajak saya ke kebun binatang.",
        targetHanzi = "周末 爸爸 带 我 去 动物园 玩耍 。",
        targetPinyin = "Zhōumò bàba dài wǒ qù dòngwùyuán wánshuǎ .",
        wordChips = listOf("周末:Zhōumò", "爸爸:bàba", "带:dài", "我:wǒ", "去:qù", "动物园:dòngwùyuán", "玩耍:wánshuǎ", "。:."),
        correctAnswer = "周末,爸爸,带,我,去,动物园,玩耍,。",
        illustrationRes = 0,
        audioToSpeak = "周末爸爸带小明去北京动物园看孔雀和长颈鹿。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "动物园 里 有 许多 珍稀 的 动物 。",
        targetPinyin = "Dòngwùyuán lǐ yǒu xǔduō zhēnxī de dòngwù .",
        targetTranslation = "Di dalam kebun binatang ada banyak satwa langka.",
        correctAnswer = "Dòngwùyuán lǐ yǒu xǔduō zhēnxī de dòngwù .\\n动物园 里 有 许多 珍稀 的 动物 。",
        options = listOf(
            "Dòngwùyuán lǐ yǒu xǔduō zhēnxī de dòngwù .\\n动物园 里 有 许多 珍稀 的 动物 。",
            "Sēnlín lǐ yǒu gèzhǒng huópo de niǎolèi .\\n森林 里 有 各种 活泼 的 鸟类 。",
            "Hǎiyáng zhōng yǒu fēngfù qímiào de shēngwù .\\n海洋 中 有 丰富 奇妙 的 生物 。"
        ),
        audioToSpeak = "动物园里有许多珍稀的动物。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (动物园 -> kebun binatang)
    Exercise(
        id = "u48_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s1_p1_opt7_1", "kebun binatang", "", R.drawable.img_shifu_kungfu_panda, true),
            PictureOption("u48_s1_p1_opt7_2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u48_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u48_s1_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kebun binatang -> dòngwùyuán)
    Exercise(
        id = "u48_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebun binatang",
        sentenceWithBlank = "动物园 (________)",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        correctAnswer = "dongwuyuan",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "动物园"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Anak-anak suka mengamati perilaku satwa.)
    Exercise(
        id = "u48_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak-anak suka mengamati aneka kebiasaan hidup satwa.",
        targetHanzi = "孩子们 喜欢 观察 各种 动物 生活 习性 。",
        targetPinyin = "Háizimen xǐhuan guānchá gèzhǒng dòngwù shēnghuó xíxìng .",
        wordChips = listOf("孩子们:Háizimen", "喜欢:xǐhuan", "观察:guānchá", "各种:gèzhǒng", "动物:dòngwù", "生活:shēnghuó", "习性:xíxìng", "。:."),
        correctAnswer = "孩子们,喜欢,观察,各种,动物,生活,习性,。",
        audioToSpeak = "孩子们喜欢观察各种动物生活习性。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Satwa & Kebun Binatang)
    Exercise(
        id = "u48_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s1_p1_m10_1", "动物", "dòngwù", "satwa"),
            MatchPairItem("u48_s1_p1_m10_2", "动物园", "dòngwùyuán", "kebun binatang"),
            MatchPairItem("u48_s1_p1_m3", "观察", "guānchá", "mengamati"),
            MatchPairItem("u48_s1_p1_m4", "珍稀", "zhēnxī", "langka berharga")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (大熊猫 -> panda raksasa)
    Exercise(
        id = "u48_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大熊猫",
        targetPinyin = "dàxióngmāo",
        targetTranslation = "panda raksasa",
        correctAnswer = "panda raksasa",
        audioToSpeak = "大熊猫",
        pictureOptions = listOf(
            PictureOption("u48_s1_p2_opt1", "panda raksasa", "", R.drawable.img_shifu_kungfu_panda, true),
            PictureOption("u48_s1_p2_opt2", "kucing", "", R.drawable.ic_pet_cat, false),
            PictureOption("u48_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Panda raksasa adalah harta berharga dunia.)
    Exercise(
        id = "u48_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Panda raksasa adalah harta berharga yang disukai dunia.",
        targetHanzi = "大熊猫 是 世界 喜爱 的 珍贵 国宝 。",
        targetPinyin = "Dàxióngmāo shì shìjiè xǐ’ài de zhēnguì guóbǎo .",
        wordChips = listOf("大熊猫:Dàxióngmāo", "是:shì", "世界:shìjiè", "喜爱:xǐ’ài", "的:de", "珍贵:zhēnguì", "国宝:guóbǎo", "。:."),
        correctAnswer = "大熊猫,是,世界,喜爱,的,珍贵,国宝,。",
        audioToSpeak = "憨态可掬的大熊猫是深受全世界人民喜爱的中国国宝。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Panda & Memelihara)
    Exercise(
        id = "u48_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s1_p2_m1", "大熊猫", "dàxióngmāo", "panda raksasa"),
            MatchPairItem("u48_s1_p2_m2", "养", "yǎng", "memelihara"),
            MatchPairItem("u48_s1_p2_m3", "竹子", "zhúzi", "pohon bambu"),
            MatchPairItem("u48_s1_p2_m4", "宠物", "chǒngwù", "hewan peliharaan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (panda raksasa -> dàxióngmāo)
    Exercise(
        id = "u48_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panda raksasa",
        sentenceWithBlank = "大熊猫 (________)",
        targetHanzi = "大熊猫",
        targetPinyin = "dàxióngmāo",
        correctAnswer = "daxiongmao",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "大熊猫"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nenek di pekarangan memelihara seekor anak anjing.",
        targetHanzi = "奶奶 在 院子 里 养 了 小狗 。",
        targetPinyin = "Nǎinai zài yuànzi lǐ yǎng le xiǎogǒu .",
        wordChips = listOf("奶奶:Nǎinai", "在:zài", "院子:yuànzi", "里:lǐ", "养:yǎng", "了:le", "小狗:xiǎogǒu", "。:."),
        correctAnswer = "奶奶,在,院子,里,养,了,小狗,。",
        illustrationRes = 0,
        audioToSpeak = "奶奶在农家小院里养了几只温顺可爱的小动物。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大熊猫 喜欢 坐着 吃 新鲜 的 竹子 。",
        targetPinyin = "Dàxióngmāo xǐhuan zuòzhe chī xīnxiān de zhúzi .",
        targetTranslation = "Panda suka duduk makan bambu segar.",
        correctAnswer = "Dàxióngmāo xǐhuan zuòzhe chī xīnxiān de zhúzi .\\n大熊猫 喜欢 坐着 吃 新鲜 的 竹子 。",
        options = listOf(
            "Dàxióngmāo xǐhuan zuòzhe chī xīnxiān de zhúzi .\\n大熊猫 喜欢 坐着 吃 新鲜 的 竹子 。",
            "Xiǎosōngshǔ xǐhuan mǐnjié cǎizhāi tiánměi de guǒshí .\\n小松鼠 喜欢 敏捷 采摘 甜美 的 果实 。",
            "Dàbái'é xǐhuan yōuxián yóuyì qīngchè de húshuǐ .\\n大白鹅 喜欢 悠闲 游弋 清澈 的 湖水 。"
        ),
        audioToSpeak = "大熊猫喜欢坐着吃新鲜的竹子。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (养 -> memelihara)
    Exercise(
        id = "u48_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "养",
        targetPinyin = "yǎng",
        targetTranslation = "memelihara",
        correctAnswer = "memelihara",
        audioToSpeak = "养",
        pictureOptions = listOf(
            PictureOption("u48_s1_p2_opt7_1", "memelihara", "", R.drawable.ic_pet_dog, true),
            PictureOption("u48_s1_p2_opt7_2", "burung", "", R.drawable.ic_nature_bird_singing, false),
            PictureOption("u48_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u48_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (memelihara -> yǎng)
    Exercise(
        id = "u48_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memelihara / rawat",
        sentenceWithBlank = "养 (________)",
        targetHanzi = "养",
        targetPinyin = "yǎng",
        correctAnswer = "yang",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "养"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Memelihara hewan butuh kasih sayang dan kesabaran.)
    Exercise(
        id = "u48_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memelihara satwa peliharaan perlu kasih sayang dan sabar.",
        targetHanzi = "养 宠物 需要 足够 的 爱心 与 耐心 。",
        targetPinyin = "Yǎng chǒngwù xūyào zúgòu de àixīn yǔ nàixīn .",
        wordChips = listOf("养:Yǎng", "宠物:chǒngwù", "需要:xūyào", "足够:zúgòu", "的:de", "爱心:àixīn", "与:yǔ", "耐心:nàixīn", "。:."),
        correctAnswer = "养,宠物,需要,足够,的,爱心,与,耐心,。",
        audioToSpeak = "养宠物需要足够的爱心与耐心。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Panda & Pelihara)
    Exercise(
        id = "u48_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s1_p2_m10_1", "大熊猫", "dàxióngmāo", "panda raksasa"),
            MatchPairItem("u48_s1_p2_m10_2", "养", "yǎng", "memelihara"),
            MatchPairItem("u48_s1_p2_m3", "新鲜", "xīnxiān", "segar bugar"),
            MatchPairItem("u48_s1_p2_m4", "耐心", "nàixīn", "kesabaran")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Karakter Lucu, Mekar Bunga & Surya Mentari (可爱, 开花, 太阳, 月亮)
# =========================================================================
k2_p1_q4 = make_keys("keai")
k2_p1_q8 = make_keys("kaihua")
k2_p2_q4 = make_keys("taiyang")
k2_p2_q8 = make_keys("yueliang")

check_tokens("地毯 上 的 小猫 样子 非常 可爱 。", "Dìtǎn shang de xiǎomāo yàngzi fēicháng kě’ài .")
check_tokens("春天 到来 ， 公园 的 树木 开花 了 。", "Chūntiān dàolái , gōngyuán de shùmù kāihuā le .")
check_tokens("院子 里 的 红色 玫瑰 渐渐 开花 。", "Yuànzi lǐ de hóngsè méigui jiànjiàn kāihuā .")
check_tokens("山坡 上 的 野生 兰草 悄悄 吐蕊 。", "Shānpō shang de yěshēng láncǎo qiāoqiāo tǔruǐ .")
check_tokens("河岸 边 的 翠绿 垂柳 慢慢 发芽 。", "Hé’àn biān de cuìlǜ chuíliǔ mànmàn fāyá .")
check_tokens("看 鲜花 开花 让人 感觉 特别 舒适 。", "Kàn xiānhuā kāihuā ràngrén gǎnjué tèbié shūshì .")

check_tokens("早晨 温暖 的 太阳 照耀 着 大地 。", "Zǎochen wēnnuǎn de tàiyáng zhàoyào zhe dàdì .")
check_tokens("夜空 中 的 月亮 又 圆 又 明亮 。", "Yèkōng zhōng de yuèliang yòu yuán yòu míngliàng .")
check_tokens("傍晚 太阳 落下 ， 天边 一片 金黄 。", "Bàngwǎn tàiyáng luòxià , tiānbiān yípiàn jīnhuáng .")
check_tokens("清晨 浓雾 散尽 ， 眼前 一片 晴朗 。", "Qīngchén nóngwù sànjìn , yǎnqián yípiàn qínglǎng .")
check_tokens("深秋 枫叶 飘落 ， 地上 一片 火红 。", "Shēnqiū fēngyè piāoluò , dìshang yípiàn huǒhóng .")
check_tokens("在 明亮 月亮 下 我们 散步 聊天 。", "Zài míngliàng yuèliang xià wǒmen sànbù liáotiān .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (可爱 -> lucu menggemaskan)
    Exercise(
        id = "u48_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可爱",
        targetPinyin = "kě’ài",
        targetTranslation = "lucu",
        correctAnswer = "lucu",
        audioToSpeak = "可爱",
        pictureOptions = listOf(
            PictureOption("u48_s2_p1_opt1", "lucu", "", R.drawable.ic_pet_cat, true),
            PictureOption("u48_s2_p1_opt2", "matahari", "", R.drawable.ic_sun_morning, false),
            PictureOption("u48_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kucing di atas karpet sangat menggemaskan.)
    Exercise(
        id = "u48_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kucing di karpet tampangnya sangat lucu menggemaskan.",
        targetHanzi = "地毯 上 的 小猫 样子 非常 可爱 。",
        targetPinyin = "Dìtǎn shang de xiǎomāo yàngzi fēicháng kě’ài .",
        wordChips = listOf("地毯:Dìtǎn", "上:shang", "的:de", "小猫:xiǎomāo", "样子:yàngzi", "非常:fēicháng", "可爱:kě’ài", "。:."),
        correctAnswer = "地毯,上,的,小猫,样子,非常,可爱,。",
        audioToSpeak = "那只刚满月的小猫咪趴在毛毯上，样子特别可爱。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lucu & Mekar Bunga)
    Exercise(
        id = "u48_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s2_p1_m1", "可爱", "kě’ài", "lucu menggemaskan"),
            MatchPairItem("u48_s2_p1_m2", "开花", "kāihuā", "berbunga / mekar"),
            MatchPairItem("u48_s2_p1_m3", "春天", "chūntiān", "musim semi"),
            MatchPairItem("u48_s2_p1_m4", "地毯", "dìtǎn", "karpet permadani")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (lucu -> kě’ài)
    Exercise(
        id = "u48_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lucu / menggemaskan",
        sentenceWithBlank = "可爱 (________)",
        targetHanzi = "可爱",
        targetPinyin = "kě’ài",
        correctAnswer = "keai",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "可爱"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi tiba, pepohonan taman berbunga mekar.",
        targetHanzi = "春天 到来 ， 公园 的 树木 开花 了 。",
        targetPinyin = "Chūntiān dàolái , gōngyuán de shùmù kāihuā le .",
        wordChips = listOf("春天:Chūntiān", "到来:dàolái", "，:,", "公园:gōngyuán", "的:de", "树木:shùmù", "开花:kāihuā", "了:le", "。:."),
        correctAnswer = "春天,到来,，,公园,的,树木,开花,了,。",
        illustrationRes = 0,
        audioToSpeak = "春风吹拂大地，公园里的红桃花和白梨花竞相开花。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "院子 里 的 红色 玫瑰 渐渐 开花 。",
        targetPinyin = "Yuànzi lǐ de hóngsè méigui jiànjiàn kāihuā .",
        targetTranslation = "Mawar merah di halaman perlahan berbunga mekar.",
        correctAnswer = "Yuànzi lǐ de hóngsè méigui jiànjiàn kāihuā .\\n院子 里 的 红色 玫瑰 渐渐 开花 。",
        options = listOf(
            "Yuànzi lǐ de hóngsè méigui jiànjiàn kāihuā .\\n院子 里 的 红色 玫瑰 渐渐 开花 。",
            "Shānpō shang de yěshēng láncǎo qiāoqiāo tǔruǐ .\\n山坡 上 的 野生 兰草 悄悄 吐蕊 。",
            "Hé’àn biān de cuìlǜ chuíliǔ mànmàn fāyá .\\n河岸 边 的 翠绿 垂柳 慢慢 发芽 。"
        ),
        audioToSpeak = "院子里的红色玫瑰渐渐开花。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (开花 -> berbunga mekar)
    Exercise(
        id = "u48_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开花",
        targetPinyin = "kāihuā",
        targetTranslation = "berbunga",
        correctAnswer = "berbunga",
        audioToSpeak = "开花",
        pictureOptions = listOf(
            PictureOption("u48_s2_p1_opt7_1", "berbunga", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u48_s2_p1_opt7_2", "kucing", "", R.drawable.ic_pet_cat, false),
            PictureOption("u48_s2_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u48_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (berbunga -> kāihuā)
    Exercise(
        id = "u48_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbunga / mekar",
        sentenceWithBlank = "开花 (________)",
        targetHanzi = "开花",
        targetPinyin = "kāihuā",
        correctAnswer = "kaihua",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "开花"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Melihat bunga mekar membuat rasa nyaman.)
    Exercise(
        id = "u48_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menonton bunga mekar membuat orang merasa sangat nyaman.",
        targetHanzi = "看 鲜花 开花 让人 感觉 特别 舒适 。",
        targetPinyin = "Kàn xiānhuā kāihuā ràngrén gǎnjué tèbié shūshì .",
        wordChips = listOf("看:Kàn", "鲜花:xiānhuā", "开花:kāihuā", "让人:ràngrén", "感觉:gǎnjué", "特别:tèbié", "舒适:shūshì", "。:."),
        correctAnswer = "看,鲜花,开花,让人,感觉,特别,舒适,。",
        audioToSpeak = "看鲜花开花让人感觉特别舒适。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lucu & Berbunga)
    Exercise(
        id = "u48_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s2_p1_m10_1", "可爱", "kě’ài", "lucu"),
            MatchPairItem("u48_s2_p1_m10_2", "开花", "kāihuā", "mekar berbunga"),
            MatchPairItem("u48_s2_p1_m3", "鲜花", "xiānhuā", "bunga segar"),
            MatchPairItem("u48_s2_p1_m4", "舒适", "shūshì", "nyaman")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (太阳 -> matahari / mentari)
    Exercise(
        id = "u48_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "太阳",
        targetPinyin = "tàiyáng",
        targetTranslation = "matahari",
        correctAnswer = "matahari",
        audioToSpeak = "太阳",
        pictureOptions = listOf(
            PictureOption("u48_s2_p2_opt1", "matahari", "", R.drawable.ic_sun_morning, true),
            PictureOption("u48_s2_p2_opt2", "bulan", "", R.drawable.ic_moon_night, false),
            PictureOption("u48_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Matahari pagi menyinari bumi dengan hangat.)
    Exercise(
        id = "u48_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Matahari pagi yang hangat menyinari persada bumi.",
        targetHanzi = "早晨 温暖 的 太阳 照耀 着 大地 。",
        targetPinyin = "Zǎochen wēnnuǎn de tàiyáng zhàoyào zhe dàdì .",
        wordChips = listOf("早晨:Zǎochen", "温暖:wēnnuǎn", "的:de", "太阳:tàiyáng", "照耀:zhàoyào", "着:zhe", "大地:dàdì", "。:."),
        correctAnswer = "早晨,温暖,的,太阳,照耀,着,大地,。",
        audioToSpeak = "温暖明亮的太阳驱散了清晨笼罩在山林间的浓浓晨雾。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Surya & Rembulan)
    Exercise(
        id = "u48_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s2_p2_m1", "太阳", "tàiyáng", "matahari / mentari"),
            MatchPairItem("u48_s2_p2_m2", "月亮", "yuèliang", "bulan purnama"),
            MatchPairItem("u48_s2_p2_m3", "照耀", "zhàoyào", "menyinari"),
            MatchPairItem("u48_s2_p2_m4", "大地", "dàdì", "persada bumi")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (matahari -> tàiyáng)
    Exercise(
        id = "u48_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "matahari",
        sentenceWithBlank = "太阳 (________)",
        targetHanzi = "太阳",
        targetPinyin = "tàiyáng",
        correctAnswer = "taiyang",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "太阳"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bulan di langit malam bulat dan amat terang.",
        targetHanzi = "夜空 中 的 月亮 又 圆 又 明亮 。",
        targetPinyin = "Yèkōng zhōng de yuèliang yòu yuán yòu míngliàng .",
        wordChips = listOf("夜空:Yèkōng", "中:zhōng", "的:de", "月亮:yuèliang", "又:yòu", "圆:yuán", "又:yòu", "明亮:míngliàng", "。:."),
        correctAnswer = "夜空,中,的,月亮,又,圆,又,明亮,。",
        illustrationRes = 0,
        audioToSpeak = "农历八月十五的月亮又圆又大，照亮了整个大地。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚 太阳 落下 ， 天边 一片 金黄 。",
        targetPinyin = "Bàngwǎn tàiyáng luòxià , tiānbiān yípiàn jīnhuáng .",
        targetTranslation = "Kala senja mentari tenggelam, langit keemasan.",
        correctAnswer = "Bàngwǎn tàiyáng luòxià , tiānbiān yípiàn jīnhuáng .\\n傍晚 太阳 落下 ， 天边 一片 金黄 。",
        options = listOf(
            "Bàngwǎn tàiyáng luòxià , tiānbiān yípiàn jīnhuáng .\\n傍晚 太阳 落下 ， 天边 一片 金黄 。",
            "Qīngchén nóngwù sànjìn , yǎnqián yípiàn qínglǎng .\\n清晨 浓雾 散尽 ， 眼前 一片 晴朗 。",
            "Shēnqiū fēngyè piāoluò , dìshang yípiàn huǒhóng .\\n深秋 枫叶 飘落 ， 地上 一片 火红 。"
        ),
        audioToSpeak = "傍晚太阳落下，天边一片金黄。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (月亮 -> bulan malam)
    Exercise(
        id = "u48_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月亮",
        targetPinyin = "yuèliang",
        targetTranslation = "bulan",
        correctAnswer = "bulan",
        audioToSpeak = "月亮",
        pictureOptions = listOf(
            PictureOption("u48_s2_p2_opt7_1", "bulan", "", R.drawable.ic_moon_night, true),
            PictureOption("u48_s2_p2_opt7_2", "matahari", "", R.drawable.ic_sun_morning, false),
            PictureOption("u48_s2_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u48_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (bulan -> yuèliang)
    Exercise(
        id = "u48_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bulan",
        sentenceWithBlank = "月亮 (________)",
        targetHanzi = "月亮",
        targetPinyin = "yuèliang",
        correctAnswer = "yueliang",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "月亮"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Di bawah sinar rembulan kami berjalan santai.)
    Exercise(
        id = "u48_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di bawah terang rembulan kami berjalan santai mengobrol.",
        targetHanzi = "在 明亮 月亮 下 我们 散步 聊天 。",
        targetPinyin = "Zài míngliàng yuèliang xià wǒmen sànbù liáotiān .",
        wordChips = listOf("在:Zài", "明亮:míngliàng", "月亮:yuèliang", "下:xià", "我们:wǒmen", "散步:sànbù", "聊天:liáotiān", "。:."),
        correctAnswer = "在,明亮,月亮,下,我们,散步,聊天,。",
        audioToSpeak = "在明亮月亮下我们散步聊天。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mentari & Rembulan)
    Exercise(
        id = "u48_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s2_p2_m10_1", "太阳", "tàiyáng", "matahari"),
            MatchPairItem("u48_s2_p2_m10_2", "月亮", "yuèliang", "bulan"),
            MatchPairItem("u48_s2_p2_m3", "夜空", "yèkōng", "langit malam"),
            MatchPairItem("u48_s2_p2_m4", "散步", "sànbù", "jalan santai")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Lanskap Pegunungan, Aliran Sungai & Samudra (山, 河, 海, 地)
# =========================================================================
k3_p1_q4 = make_keys("shan")
k3_p1_q8 = make_keys("he")
k3_p2_q4 = make_keys("hai")
k3_p2_q8 = make_keys("di")

check_tokens("远方 的 高 山 显得 格外 壮观 。", "Yuǎnfāng de gāo shān xiǎnde géwài zhuàngguān .")
check_tokens("一条 小 河 从 山 脚下 流过 。", "Yìtiáo xiǎo hé cóng shān jiǎoxià liúguò .")
check_tokens("这条 河水 非常 清澈 ， 味道 清凉 。", "Zhètiáo héshuǐ fēicháng qīngchè , wèidào qīngliáng .")
check_tokens("那片 湖泊 十分 宁静 ， 倒影 秀美 。", "Nàpiàn húpō shífēn níngjìng , dàoyǐng xiùměi .")
check_tokens("那条 小溪 极其 甘甜 ， 水草 丰茂 。", "Nàtiáo xiǎoxī jíqí gāntián , shuǐcǎo fēngmào .")
check_tokens("大家 喜欢 爬 山 和 亲近 河流 。", "Dàjiā xǐhuan pá shān hé qīnjìn héliú .")

check_tokens("站 在 海边 远望 蔚蓝 的 大海 。", "Zhàn zài hǎibiān yuǎnwàng wèilán de dàhǎi .")
check_tokens("肥沃 的 黑 土地 上 麦浪 翻滚 。", "Féiwò de hēi tǔdì shang màilàng fāngǔn .")
check_tokens("海浪 轻轻 拍打 着 金色 的 沙滩 。", "Hǎilàng qīngqīng pāidǎ zhe jīnsè de shātān .")
check_tokens("微风 微微 吹拂 着 嫩绿 的 树梢 。", "Wēifēng wēiwēi chuīfú zhe nènlǜ de shùshāo .")
check_tokens("细雨 缓缓 滋润 着 干燥 的 泥土 。", "Xìyǔ huǎnhuǎn zīrùn zhe gānzào de nítǔ .")
check_tokens("这 片 土地 孕育 着 丰富 生命 。", "Zhè piàn tǔdì yùnyù zhe fēngfù shēngmìng .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (山 -> gunung / bukit)
    Exercise(
        id = "u48_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "山",
        targetPinyin = "shān",
        targetTranslation = "gunung",
        correctAnswer = "gunung",
        audioToSpeak = "山",
        pictureOptions = listOf(
            PictureOption("u48_s3_p1_opt1", "gunung", "", R.drawable.ic_hobby_painting, true),
            PictureOption("u48_s3_p1_opt2", "burung", "", R.drawable.ic_nature_bird_singing, false),
            PictureOption("u48_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Gunung tinggi di kejauhan tampak megah.)
    Exercise(
        id = "u48_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gunung tinggi di kejauhan tampak amat megah mengagumkan.",
        targetHanzi = "远方 的 高 山 显得 格外 壮观 。",
        targetPinyin = "Yuǎnfāng de gāo shān xiǎnde géwài zhuàngguān .",
        wordChips = listOf("远方:Yuǎnfāng", "的:de", "高:gāo", "山:shān", "显得:xiǎnde", "格外:géwài", "壮观:zhuàngguān", "。:."),
        correctAnswer = "远方,的,高,山,显得,格外,壮观,。",
        audioToSpeak = "远处的群山在晚霞的映衬下显得格外巍峨雄壮。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Gunung & Sungai)
    Exercise(
        id = "u48_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s3_p1_m1", "山", "shān", "gunung / bukit"),
            MatchPairItem("u48_s3_p1_m2", "河", "hé", "sungai / kali"),
            MatchPairItem("u48_s3_p1_m3", "清澈", "qīngchè", "jernih bening"),
            MatchPairItem("u48_s3_p1_m4", "壮观", "zhuàngguān", "megah memesona")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (gunung -> shān)
    Exercise(
        id = "u48_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gunung",
        sentenceWithBlank = "山 (________)",
        targetHanzi = "山",
        targetPinyin = "shān",
        correctAnswer = "shan",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "山"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebuah sungai kecil mengalir di kaki bukit gunung.",
        targetHanzi = "一条 小 河 从 山 脚下 流过 。",
        targetPinyin = "Yìtiáo xiǎo hé cóng shān jiǎoxià liúguò .",
        wordChips = listOf("一条:Yìtiáo", "小:xiǎo", "河:hé", "从:cóng", "山:shān", "脚下:jiǎoxià", "流过:liúguò", "。:."),
        correctAnswer = "一条,小,河,从,山,脚下,流过,。",
        illustrationRes = 0,
        audioToSpeak = "一条清澈见底的小河蜿蜒从群山峡谷间穿流而过。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 河水 非常 清澈 ， 味道 清凉 。",
        targetPinyin = "Zhètiáo héshuǐ fēicháng qīngchè , wèidào qīngliáng .",
        targetTranslation = "Air sungai ini amat jernih dan berasa sejuk.",
        correctAnswer = "Zhètiáo héshuǐ fēicháng qīngchè , wèidào qīngliáng .\\n这条 河水 非常 清澈 ， 味道 清凉 。",
        options = listOf(
            "Zhètiáo héshuǐ fēicháng qīngchè , wèidào qīngliáng .\\n这条 河水 非常 清澈 ， 味道 清凉 。",
            "Nàpiàn húpō shífēn níngjìng , dàoyǐng xiùměi .\\n那片 湖泊 十分 宁静 ， 倒影 秀美 。",
            "Nàtiáo xiǎoxī jíqí gāntián , shuǐcǎo fēngmào .\\n那条 小溪 极其 甘甜 ， 水草 丰茂 。"
        ),
        audioToSpeak = "这条河水非常清澈，味道清凉。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (河 -> sungai / kali)
    Exercise(
        id = "u48_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "河",
        targetPinyin = "hé",
        targetTranslation = "sungai",
        correctAnswer = "sungai",
        audioToSpeak = "河",
        pictureOptions = listOf(
            PictureOption("u48_s3_p1_opt7_1", "sungai", "", R.drawable.ic_hobby_painting, true),
            PictureOption("u48_s3_p1_opt7_2", "matahari", "", R.drawable.ic_sun_morning, false),
            PictureOption("u48_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u48_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (sungai -> hé)
    Exercise(
        id = "u48_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sungai",
        sentenceWithBlank = "河 (________)",
        targetHanzi = "河",
        targetPinyin = "hé",
        correctAnswer = "he",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "河"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Semua orang suka mendaki gunung dan dekati sungai.)
    Exercise(
        id = "u48_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang suka naik gunung dan menikmati sungai.",
        targetHanzi = "大家 喜欢 爬 山 和 亲近 河流 。",
        targetPinyin = "Dàjiā xǐhuan pá shān hé qīnjìn héliú .",
        wordChips = listOf("大家:Dàjiā", "喜欢:xǐhuan", "爬:pá", "山:shān", "和:hé", "亲近:qīnjìn", "河流:héliú", "。:."),
        correctAnswer = "大家,喜欢,爬,山,和,亲近,河流,。",
        audioToSpeak = "大家喜欢爬山和亲近河流。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Gunung & Sungai)
    Exercise(
        id = "u48_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s3_p1_m10_1", "山", "shān", "gunung"),
            MatchPairItem("u48_s3_p1_m10_2", "河", "hé", "sungai"),
            MatchPairItem("u48_s3_p1_m3", "河流", "héliú", "aliran sungai"),
            MatchPairItem("u48_s3_p1_m4", "脚下", "jiǎoxià", "kaki bukit")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (海 -> laut / samudra)
    Exercise(
        id = "u48_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海",
        targetPinyin = "hǎi",
        targetTranslation = "laut",
        correctAnswer = "laut",
        audioToSpeak = "海",
        pictureOptions = listOf(
            PictureOption("u48_s3_p2_opt1", "laut", "", R.drawable.ic_hobby_painting, true),
            PictureOption("u48_s3_p2_opt2", "bulan", "", R.drawable.ic_moon_night, false),
            PictureOption("u48_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Berdiri di pantai memandang samudra biru.)
    Exercise(
        id = "u48_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berdiri di tepi pantai memandang luasnya lautan biru.",
        targetHanzi = "站 在 海边 远望 蔚蓝 的 大海 。",
        targetPinyin = "Zhàn zài hǎibiān yuǎnwàng wèilán de dàhǎi .",
        wordChips = listOf("站:Zhàn", "在:zài", "海边:hǎibiān", "远望:yuǎnwàng", "蔚蓝:wèilán", "的:de", "大海:dàhǎi", "。:."),
        correctAnswer = "站,在,海边,远望,蔚蓝,的,大海,。",
        audioToSpeak = "站在高高的海边悬崖上，眼前是一望无际的蔚蓝大海。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lautan & Daratan Bumi)
    Exercise(
        id = "u48_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s3_p2_m1", "海", "hǎi", "laut / samudra"),
            MatchPairItem("u48_s3_p2_m2", "地", "dì", "tanah daratan bumi"),
            MatchPairItem("u48_s3_p2_m3", "蔚蓝", "wèilán", "biru membentang"),
            MatchPairItem("u48_s3_p2_m4", "肥沃", "féiwò", "subur makmur")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (laut -> hǎi)
    Exercise(
        id = "u48_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "laut",
        sentenceWithBlank = "海 (________)",
        targetHanzi = "海",
        targetPinyin = "hǎi",
        correctAnswer = "hai",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "海"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di atas tanah subur ombak gandum bergelombang.",
        targetHanzi = "肥沃 的 黑 土地 上 麦浪 翻滚 。",
        targetPinyin = "Féiwò de hēi tǔdì shang màilàng fāngǔn .",
        wordChips = listOf("肥沃:Féiwò", "的:de", "黑:hēi", "土地:tǔdì", "上:shang", "麦浪:màilàng", "翻滚:fāngǔn", "。:."),
        correctAnswer = "肥沃,的,黑,土地,上,麦浪,翻滚,。",
        illustrationRes = 0,
        audioToSpeak = "肥沃广袤的黑土地上丰收着沉甸甸的小麦和玉米。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "海浪 轻轻 拍打 着 金色 的 沙滩 。",
        targetPinyin = "Hǎilàng qīngqīng pāidǎ zhe jīnsè de shātān .",
        targetTranslation = "Ombak laut pelan memukul pantai keemasan.",
        correctAnswer = "Hǎilàng qīngqīng pāidǎ zhe jīnsè de shātān .\\n海浪 轻轻 拍打 着 金色 的 沙滩 。",
        options = listOf(
            "Hǎilàng qīngqīng pāidǎ zhe jīnsè de shātān .\\n海浪 轻轻 拍打 着 金色 的 沙滩 。",
            "Wēifēng wēiwēi chuīfú zhe nènlǜ de shùshāo .\\n微风 微微 吹拂 着 嫩绿 的 树梢 。",
            "Xìyǔ huǎnhuǎn zīrùn zhe gānzào de nítǔ .\\n细雨 缓缓 滋润 着 干燥 的 泥土 。"
        ),
        audioToSpeak = "海浪轻轻拍打着金色的沙滩。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (地 -> tanah daratan)
    Exercise(
        id = "u48_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地",
        targetPinyin = "dì",
        targetTranslation = "tanah",
        correctAnswer = "tanah",
        audioToSpeak = "地",
        pictureOptions = listOf(
            PictureOption("u48_s3_p2_opt7_1", "tanah", "", R.drawable.art_fam_home, true),
            PictureOption("u48_s3_p2_opt7_2", "matahari", "", R.drawable.ic_sun_morning, false),
            PictureOption("u48_s3_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u48_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (tanah -> dì)
    Exercise(
        id = "u48_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanah / daratan bumi",
        sentenceWithBlank = "地 (________)",
        targetHanzi = "地",
        targetPinyin = "dì",
        correctAnswer = "di",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "地"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Hamparan bumi merawat kehidupan yang kaya.)
    Exercise(
        id = "u48_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bumi ini menumbuhkan kehidupan yang sangat kaya.",
        targetHanzi = "这 片 土地 孕育 着 丰富 生命 。",
        targetPinyin = "Zhè piàn tǔdì yùnyù zhe fēngfù shēngmìng .",
        wordChips = listOf("这:Zhè", "片:piàn", "土地:tǔdì", "孕育:yùnyù", "着:zhe", "丰富:fēngfù", "生命:shēngmìng", "。:."),
        correctAnswer = "这,片,土地,孕育,着,丰富,生命,。",
        audioToSpeak = "这片土地孕育着丰富生命。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Laut & Daratan)
    Exercise(
        id = "u48_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s3_p2_m10_1", "海", "hǎi", "laut"),
            MatchPairItem("u48_s3_p2_m10_2", "地", "dì", "tanah daratan"),
            MatchPairItem("u48_s3_p2_m3", "沙滩", "shātān", "pantai pasir"),
            MatchPairItem("u48_s3_p2_m4", "土地", "tǔdì", "tanah bumi")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Peta Geografis, Persebaran Luas & Akhiran Nama (地图, 到处, 子, 带)
# =========================================================================
k4_p1_q4 = make_keys("ditu")
k4_p1_q8 = make_keys("daochu")
k4_p2_q4 = make_keys("zi")
k4_p2_q8 = make_keys("dai")

check_tokens("出发 前 请 仔细 查看 交通 地图 。", "Chūfā qián qǐng zǐxì chákàn jiāotōng dìtú .")
check_tokens("春天 树林 里 到处 飘 着 花香 。", "Chūntiān shùlín lǐ dàochù piāo zhe huāxiāng .")
check_tokens("这 家 书店 摆放 着 各种 地图 。", "Zhè jiā shūdiàn bǎifàng zhe gèzhǒng dìtú .")
check_tokens("那 间 展厅 陈列 着 各类 画卷 。", "Nà jiān zhǎntīng chénliè zhe gèlèi huàjuàn .")
check_tokens("那 座 库房 储藏 着 多量 标本 。", "Nà zuò kùfáng chǔcáng zhe duōliàng biāoběn .")
check_tokens("动物园 里 到处 是 欢乐 的 游人 。", "Dòngwùyuán lǐ dàochù shì huānlè de yóurén .")

check_tokens("出门 旅行 记得 随身 带 一 把 伞 。", "Chūmén lǚxíng jìde suíshēn dài yì bǎ sǎn .")
check_tokens("孩子们 在 草地 拾起 松 果子 。", "Háizimen zài cǎodì shíqǐ sōng guǒzi .")
check_tokens("请 把 这个 杯子 带 到 餐厅 去 。", "Qǐng bǎ zhège bēizi dài dào cāntīng qù .")
check_tokens("请 把 那份 报刊 递 到 客厅 来 。", "Qǐng bǎ nàfèn bàokān dì dào kètīng lái .")
check_tokens("请 将 这本 字典 送 到 书房 中 。", "Qǐng jiāng zhèběn zìdiǎn sòng dào shūfáng zhōng .")
check_tokens("妈妈 带 着 孩子 在 湖边 散步 。", "Māma dài zhe háizi zài húbiān sànbù .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (地图 -> peta geografis)
    Exercise(
        id = "u48_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地图",
        targetPinyin = "dìtú",
        targetTranslation = "peta",
        correctAnswer = "peta",
        audioToSpeak = "地图",
        pictureOptions = listOf(
            PictureOption("u48_s4_p1_opt1", "peta", "", R.drawable.ic_tour_flight_ticket, true),
            PictureOption("u48_s4_p1_opt2", "buku", "", R.drawable.ic_story_book_open, false),
            PictureOption("u48_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Sebelum berangkat periksa peta jalan.)
    Exercise(
        id = "u48_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum berangkat silakan cermati peta transportasi.",
        targetHanzi = "出发 前 请 仔细 查看 交通 地图 。",
        targetPinyin = "Chūfā qián qǐng zǐxì chákàn jiāotōng dìtú .",
        wordChips = listOf("出发:Chūfā", "前:qián", "请:qǐng", "仔细:zǐxì", "查看:chákàn", "交通:jiāotōng", "地图:dìtú", "。:."),
        correctAnswer = "出发,前,请,仔细,查看,交通,地图,。",
        audioToSpeak = "出发前大家围在桌前仔细查看路线详细的全国交通地图。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Peta & Di Mana-mana)
    Exercise(
        id = "u48_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s4_p1_m1", "地图", "dìtú", "peta geografis"),
            MatchPairItem("u48_s4_p1_m2", "到处", "dàochù", "di mana-mana"),
            MatchPairItem("u48_s4_p1_m3", "交通", "jiāotōng", "lalu lintas"),
            MatchPairItem("u48_s4_p1_m4", "花香", "huāxiāng", "wangi bunga")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (peta -> dìtú)
    Exercise(
        id = "u48_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peta",
        sentenceWithBlank = "地图 (________)",
        targetHanzi = "地图",
        targetPinyin = "dìtú",
        correctAnswer = "ditu",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "地图"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi di hutan di mana-mana tercium wangi bunga.",
        targetHanzi = "春天 树林 里 到处 飘 着 花香 。",
        targetPinyin = "Chūntiān shùlín lǐ dàochù piāo zhe huāxiāng .",
        wordChips = listOf("春天:Chūntiān", "树林:shùlín", "里:lǐ", "到处:dàochù", "飘:piāo", "着:zhe", "花香:huāxiāng", "。:."),
        correctAnswer = "春天,树林,里,到处,飘,着,花香,。",
        illustrationRes = 0,
        audioToSpeak = "春天百花盛开，田野郊外到处弥漫着醉人的芳香。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 书店 摆放 着 各种 地图 。",
        targetPinyin = "Zhè jiā shūdiàn bǎifàng zhe gèzhǒng dìtú .",
        targetTranslation = "Toko buku ini memajang aneka ragam peta.",
        correctAnswer = "Zhè jiā shūdiàn bǎifàng zhe gèzhǒng dìtú .\\n这 家 书店 摆放 着 各种 地图 。",
        options = listOf(
            "Zhè jiā shūdiàn bǎifàng zhe gèzhǒng dìtú .\\n这 家 书店 摆放 着 各种 地图 。",
            "Nà jiān zhǎntīng chénliè zhe gèlèi huàjuàn .\\n那 间 展厅 陈列 着 各类 画卷 。",
            "Nà zuò kùfáng chǔcáng zhe duōliàng biāoběn .\\n那 座 库房 储藏 着 多量 标本 。"
        ),
        audioToSpeak = "这家书店摆放着各种地图。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (到处 -> di mana-mana)
    Exercise(
        id = "u48_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到处",
        targetPinyin = "dàochù",
        targetTranslation = "di mana-mana",
        correctAnswer = "di mana-mana",
        audioToSpeak = "到处",
        pictureOptions = listOf(
            PictureOption("u48_s4_p1_opt7_1", "di mana-mana", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u48_s4_p1_opt7_2", "tiket", "", R.drawable.ic_tour_flight_ticket, false),
            PictureOption("u48_s4_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u48_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (di mana-mana -> dàochù)
    Exercise(
        id = "u48_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di mana-mana",
        sentenceWithBlank = "到处 (________)",
        targetHanzi = "到处",
        targetPinyin = "dàochù",
        correctAnswer = "daochu",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "到处"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Di kebun binatang di mana-mana ada wisatawan gembira.)
    Exercise(
        id = "u48_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di kebun binatang di segala penjuru dipenuhi pengunjung riang.",
        targetHanzi = "动物园 里 到处 是 欢乐 的 游人 。",
        targetPinyin = "Dòngwùyuán lǐ dàochù shì huānlè de yóurén .",
        wordChips = listOf("动物园:Dòngwùyuán", "里:lǐ", "到处:dàochù", "是:shì", "欢乐:huānlè", "的:de", "游人:yóurén", "。:."),
        correctAnswer = "动物园,里,到处,是,欢乐,的,游人,。",
        audioToSpeak = "动物园里到处是欢乐的游人。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Peta & Persebaran)
    Exercise(
        id = "u48_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s4_p1_m10_1", "地图", "dìtú", "peta"),
            MatchPairItem("u48_s4_p1_m10_2", "到处", "dàochù", "di mana-mana"),
            MatchPairItem("u48_s4_p1_m3", "游人", "yóurén", "pengunjung"),
            MatchPairItem("u48_s4_p1_m4", "查看", "chákàn", "memeriksa")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (带 -> membawa)
    Exercise(
        id = "u48_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "带",
        targetPinyin = "dài",
        targetTranslation = "membawa",
        correctAnswer = "membawa",
        audioToSpeak = "带",
        pictureOptions = listOf(
            PictureOption("u48_s4_p2_opt1", "membawa", "", R.drawable.ic_tour_flight_ticket, true),
            PictureOption("u48_s4_p2_opt2", "kucing", "", R.drawable.ic_pet_cat, false),
            PictureOption("u48_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Bepergian ingatlah bawa payung.)
    Exercise(
        id = "u48_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bepergian ke luar ingat bawa serta sebuah payung.",
        targetHanzi = "出门 旅行 记得 随身 带 一 把 伞 。",
        targetPinyin = "Chūmén lǚxíng jìde suíshēn dài yì bǎ sǎn .",
        wordChips = listOf("出门:Chūmén", "旅行:lǚxíng", "记得:jìde", "随身:suíshēn", "带:dài", "一:yì", "把:bǎ", "伞:sǎn", "。:."),
        correctAnswer = "出门,旅行,记得,随身,带,一,把,伞,。",
        audioToSpeak = "去热带雨林考察务必要随身带足应急物品。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Akhiran Benda & Membawa)
    Exercise(
        id = "u48_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s4_p2_m1", "子", "zi", "akhiran benda"),
            MatchPairItem("u48_s4_p2_m2", "带", "dài", "membawa"),
            MatchPairItem("u48_s4_p2_m3", "杯子", "bēizi", "cangkir gelas"),
            MatchPairItem("u48_s4_p2_m4", "果子", "guǒzi", "buah biji")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (akhiran benda -> zi)
    Exercise(
        id = "u48_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhiran benda",
        sentenceWithBlank = "子 (________)",
        targetHanzi = "子",
        targetPinyin = "zi",
        correctAnswer = "zi",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "子"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak memungut biji buah pohon di padang rumput.",
        targetHanzi = "孩子们 在 草地 拾起 松 果子 。",
        targetPinyin = "Háizimen zài cǎodì shíqǐ sōng guǒzi .",
        wordChips = listOf("孩子们:Háizimen", "在:zài", "草地:cǎodì", "拾起:shíqǐ", "松:sōng", "果子:guǒzi", "。:."),
        correctAnswer = "孩子们,在,草地,拾起,松,果子,。",
        illustrationRes = 0,
        audioToSpeak = "孩子们在草地上捡起许多掉落的小树枝和松果子。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 这个 杯子 带 到 餐厅 去 。",
        targetPinyin = "Qǐng bǎ zhège bēizi dài dào cāntīng qù .",
        targetTranslation = "Tolong bawa cangkir ini ke ruang makan.",
        correctAnswer = "Qǐng bǎ zhège bēizi dài dào cāntīng qù .\\n请 把 这个 杯子 带 到 餐厅 去 。",
        options = listOf(
            "Qǐng bǎ zhège bēizi dài dào cāntīng qù .\\n请 把 这个 杯子 带 到 餐厅 去 。",
            "Qǐng bǎ nàfèn bàokān dì dào kètīng lái .\\n请 把 那份 报刊 递 到 客厅 来 。",
            "Qǐng jiāng zhèběn zìdiǎn sòng dào shūfáng zhōng .\\n请 将 这本 字典 送 到 书房 中 。"
        ),
        audioToSpeak = "请把这个杯子带到餐厅去。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (子 -> akhiran nomina benda)
    Exercise(
        id = "u48_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "子",
        targetPinyin = "zi",
        targetTranslation = "akhiran kata",
        correctAnswer = "akhiran kata",
        audioToSpeak = "子",
        pictureOptions = listOf(
            PictureOption("u48_s4_p2_opt7_1", "akhiran kata", "", R.drawable.ic_edu_study, true),
            PictureOption("u48_s4_p2_opt7_2", "burung", "", R.drawable.ic_nature_bird_singing, false),
            PictureOption("u48_s4_p2_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u48_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (membawa -> dài)
    Exercise(
        id = "u48_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membawa",
        sentenceWithBlank = "带 (________)",
        targetHanzi = "带",
        targetPinyin = "dài",
        correctAnswer = "dai",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "带"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Ibu membawa anak berjalan di tepi danau.)
    Exercise(
        id = "u48_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu membawa serta anak berjalan santai di tepi danau.",
        targetHanzi = "妈妈 带 着 孩子 在 湖边 散步 。",
        targetPinyin = "Māma dài zhe háizi zài húbiān sànbù .",
        wordChips = listOf("妈妈:Māma", "带:dài", "着:zhe", "孩子:háizi", "在:zài", "湖边:húbiān", "散步:sànbù", "。:."),
        correctAnswer = "妈妈,带,着,孩子,在,湖边,散步,。",
        audioToSpeak = "妈妈带着孩子在湖边散步。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Akhiran & Membawa)
    Exercise(
        id = "u48_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s4_p2_m10_1", "子", "zi", "akhiran nomina"),
            MatchPairItem("u48_s4_p2_m10_2", "带", "dài", "membawa"),
            MatchPairItem("u48_s4_p2_m3", "湖边", "húbiān", "tepi danau"),
            MatchPairItem("u48_s4_p2_m4", "随身", "suíshēn", "pada diri")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Di Hadapan Mata, Asal Wilayah & Evaluasi Bab 48 (面前, 来自, 常用, 以下)
# =========================================================================
k5_p1_q4 = make_keys("mianqian")
k5_p1_q8 = make_keys("laizi")
k5_p2_q4 = make_keys("changyong")
k5_p2_q8 = make_keys("yixia")

check_tokens("在 大自然 面前 我们 应当 保持 谦逊 。", "Zài dàzìrán miànqián wǒmen yīngdāng bǎochí qiānxùn .")
check_tokens("保护 动物 志愿者 来自 各 个 国家 。", "Bǎohù dòngwù zhìyuànzhě láizì gè gè guójiā .")
check_tokens("那只 小 猫 乖巧 地 坐在 我 面前 。", "Nàzhī xiǎo māo guāiqiǎo de zuòzài wǒ miànqián .")
check_tokens("这匹 骏 马 威武 地 站立 敌 阵前 。", "Zhèpǐ jùn mǎ wēiwǔ de zhànlì dí zhènqián .")
check_tokens("那只 白 鹤 优雅 地 落在 溪 流边 。", "Nàzhī bái hè yōuyǎ de luòzài xī liúbiān .")
check_tokens("这 种 稀有 植物 来自 南方 雨林 。", "Zhè zhǒng xīyǒu zhíwù láizì nánfāng yǔlín .")

check_tokens("掌握 常用 词汇 有助 于 日常 交流 。", "Zhǎngwò chángyòng cíhuì yǒuzhù yú rìcháng jiāoliú .")
check_tokens("一 米 以下 的 儿童 可以 免费 入园 。", "Yì mǐ yǐxià de értóng kěyǐ miǎnfèi rùyuán .")
check_tokens("山区 的 夜间 气温 降 到 十 度 以下 。", "Shānqū de yèjiān qìwēn jiàng dào shí dù yǐxià .")
check_tokens("林区 的 午后 湿度 升 到 百 分 之九十 。", "Línqū de wǔhòu shīdù shēng dào bǎi fēn zhījiǔshí .")
check_tokens("海面 的 拂晓 风速 达 到 八 级 之多 。", "Hǎimiàn de fúxiǎo fēngsù dá dào bā jí zhīduō .")
check_tokens("这 本 书 收录 常用 汉字 五百 个 。", "Zhè běn shū shōulù chángyòng hànzì wǔbǎi gè .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (面前 -> di hadapan)
    Exercise(
        id = "u48_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面前",
        targetPinyin = "miànqián",
        targetTranslation = "di hadapan",
        correctAnswer = "di hadapan",
        audioToSpeak = "面前",
        pictureOptions = listOf(
            PictureOption("u48_s5_p1_opt1", "di hadapan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u48_s5_p1_opt2", "burung", "", R.drawable.ic_nature_bird_singing, false),
            PictureOption("u48_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Di depan alam semesta kita patut rendah hati.)
    Exercise(
        id = "u48_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di hadapan alam semesta kita seharusnya bersikap rendah hati.",
        targetHanzi = "在 大自然 面前 我们 应当 保持 谦逊 。",
        targetPinyin = "Zài dàzìrán miànqián wǒmen yīngdāng bǎochí qiānxùn .",
        wordChips = listOf("在:Zài", "大自然:dàzìrán", "面前:miànqián", "我们:wǒmen", "应当:yīngdāng", "保持:bǎochí", "谦逊:qiānxùn", "。:."),
        correctAnswer = "在,大自然,面前,我们,应当,保持,谦逊,。",
        audioToSpeak = "在崇高的大自然面前，人类应当始终心存敬畏与谦逊。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Di Hadapan & Berasal Dari)
    Exercise(
        id = "u48_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s5_p1_m1", "面前", "miànqián", "di hadapan / depan"),
            MatchPairItem("u48_s5_p1_m2", "来自", "láizì", "berasal dari"),
            MatchPairItem("u48_s5_p1_m3", "自然", "zìrán", "alam semesta"),
            MatchPairItem("u48_s5_p1_m4", "志愿", "zhìyuàn", "sukarelawan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (di hadapan -> miànqián)
    Exercise(
        id = "u48_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di hadapan / depan mata",
        sentenceWithBlank = "面前 (________)",
        targetHanzi = "面前",
        targetPinyin = "miànqián",
        correctAnswer = "mianqian",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "面前"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Relawan pelindung satwa berasal dari aneka negara.",
        targetHanzi = "保护 动物 志愿者 来自 各 个 国家 。",
        targetPinyin = "Bǎohù dòngwù zhìyuànzhě láizì gè gè guójiā .",
        wordChips = listOf("保护:Bǎohù", "动物:dòngwù", "志愿者:zhìyuànzhě", "来自:láizì", "各:gè", "个:gè", "国家:guójiā", "。:."),
        correctAnswer = "保护,动物,志愿者,来自,各,个,国家,。",
        illustrationRes = 0,
        audioToSpeak = "这批热情的国际志愿者来自世界十多个不同的国家。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那只 小 猫 乖巧 地 坐在 我 面前 。",
        targetPinyin = "Nàzhī xiǎo māo guāiqiǎo de zuòzài wǒ miànqián .",
        targetTranslation = "Anak kucing penurut duduk manis di depan saya.",
        correctAnswer = "Nàzhī xiǎo māo guāiqiǎo de zuòzài wǒ miànqián .\\n那只 小 猫 乖巧 地 坐在 我 面前 。",
        options = listOf(
            "Nàzhī xiǎo māo guāiqiǎo de zuòzài wǒ miànqián .\\n那只 小 猫 乖巧 地 坐在 我 面前 。",
            "Zhèpǐ jùn mǎ wēiwǔ de zhànlì dí zhènqián .\\n这匹 骏 马 威武 地 站立 敌 阵前 。",
            "Nàzhī bái hè yōuyǎ de luòzài xī liúbiān .\\n那只 白 鹤 优雅 地 落在 溪 流边 。"
        ),
        audioToSpeak = "那只小猫乖巧地坐在我面前。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (来自 -> berasal dari)
    Exercise(
        id = "u48_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来自",
        targetPinyin = "láizì",
        targetTranslation = "berasal dari",
        correctAnswer = "berasal dari",
        audioToSpeak = "来自",
        pictureOptions = listOf(
            PictureOption("u48_s5_p1_opt7_1", "berasal dari", "", R.drawable.ic_tour_flight_ticket, true),
            PictureOption("u48_s5_p1_opt7_2", "kucing", "", R.drawable.ic_pet_cat, false),
            PictureOption("u48_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u48_s5_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (berasal dari -> láizì)
    Exercise(
        id = "u48_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berasal dari",
        sentenceWithBlank = "来自 (________)",
        targetHanzi = "来自",
        targetPinyin = "láizì",
        correctAnswer = "laizi",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "来自"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Tanaman langka ini berasal dari hutan tropis selatan.)
    Exercise(
        id = "u48_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jenis tanaman langka ini berasal dari hutan hujan selatan.",
        targetHanzi = "这 种 稀有 植物 来自 南方 雨林 。",
        targetPinyin = "Zhè zhǒng xīyǒu zhíwù láizì nánfāng yǔlín .",
        wordChips = listOf("这:Zhè", "种:zhǒng", "稀有:xīyǒu", "植物:zhíwù", "来自:láizì", "南方:nánfāng", "雨林:yǔlín", "。:."),
        correctAnswer = "这,种,稀有,植物,来自,南方,雨林,。",
        audioToSpeak = "这种稀有植物来自南方雨林。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Hadapan & Sumber Asal)
    Exercise(
        id = "u48_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s5_p1_m10_1", "面前", "miànqián", "di hadapan"),
            MatchPairItem("u48_s5_p1_m10_2", "来自", "láizì", "berasal dari"),
            MatchPairItem("u48_s5_p1_m3", "植物", "zhíwù", "tumbuhan flora"),
            MatchPairItem("u48_s5_p1_m4", "雨林", "yǔlín", "hutan hujan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (常用 -> lazim digunakan)
    Exercise(
        id = "u48_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常用",
        targetPinyin = "chángyòng",
        targetTranslation = "lazim",
        correctAnswer = "lazim",
        audioToSpeak = "常用",
        pictureOptions = listOf(
            PictureOption("u48_s5_p2_opt1", "lazim", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u48_s2_p2_opt2", "matahari", "", R.drawable.ic_sun_morning, false),
            PictureOption("u48_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Menguasai kosakata umum membantu komunikasi.)
    Exercise(
        id = "u48_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menguasai kosakata umum lazim membantu komunikasi sehari-hari.",
        targetHanzi = "掌握 常用 词汇 有助 于 日常 交流 。",
        targetPinyin = "Zhǎngwò chángyòng cíhuì yǒuzhù yú rìcháng jiāoliú .",
        wordChips = listOf("掌握:Zhǎngwò", "常用:chángyòng", "词汇:cíhuì", "有助:yǒuzhù", "于:yú", "日常:rìcháng", "交流:jiāoliú", "。:."),
        correctAnswer = "掌握,常用,词汇,有助,于,日常,交流,。",
        audioToSpeak = "掌握这五百个核心常用汉字能够满足基本生活阅读交流。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lazim & Kurang Dari)
    Exercise(
        id = "u48_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s5_p2_m1", "常用", "chángyòng", "lazim digunakan"),
            MatchPairItem("u48_s5_p2_m2", "以下", "yǐxià", "di bawah batasan"),
            MatchPairItem("u48_s5_p2_m3_1", "词汇", "cíhuì", "kosakata bahasa"),
            MatchPairItem("u48_s5_p2_m4", "免费", "miǎnfèi", "bebas biaya")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (lazim digunakan -> chángyòng)
    Exercise(
        id = "u48_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lazim digunakan",
        sentenceWithBlank = "常用 (________)",
        targetHanzi = "常用",
        targetPinyin = "chángyòng",
        correctAnswer = "changyong",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "常用"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak di bawah satu meter gratis masuk kebun binatang.",
        targetHanzi = "一 米 以下 的 儿童 可以 免费 入园 。",
        targetPinyin = "Yì mǐ yǐxià de értóng kěyǐ miǎnfèi rùyuán .",
        wordChips = listOf("一:Yì", "米:mǐ", "以下:yǐxià", "的:de", "儿童:értóng", "可以:kěyǐ", "免费:miǎnfèi", "入园:rùyuán", "。:."),
        correctAnswer = "一,米,以下,的,儿童,可以,免费,入园,。",
        illustrationRes = 0,
        audioToSpeak = "身高一米二以下的小朋友在家长陪同下可免费入园。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "山区 的 夜间 气温 降 到 十 度 以下 。",
        targetPinyin = "Shānqū de yèjiān qìwēn jiàng dào shí dù yǐxià .",
        targetTranslation = "Suhu malam di pegunungan turun ke bawah sepuluh derajat.",
        correctAnswer = "Shānqū de yèjiān qìwēn jiàng dào shí dù yǐxià .\\n山区 的 夜间 气温 降 到 十 度 以下 。",
        options = listOf(
            "Shānqū de yèjiān qìwēn jiàng dào shí dù yǐxià .\\n山区 的 夜间 气温 降 到 十 度 以下 。",
            "Línqū de wǔhòu shīdù shēng dào bǎi fēn zhījiǔshí .\\n林区 的 午后 湿度 升 到 百 分 之九十 。",
            "Hǎimiàn de fúxiǎo fēngsù dá dào bā jí zhīduō .\\n海面 的 拂晓 风速 达 到 八 级 之多 。"
        ),
        audioToSpeak = "山区的夜间气温降到十度以下。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (以下 -> batas bawah / kurang dari)
    Exercise(
        id = "u48_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以下",
        targetPinyin = "yǐxià",
        targetTranslation = "kurang dari",
        correctAnswer = "kurang dari",
        audioToSpeak = "以下",
        pictureOptions = listOf(
            PictureOption("u48_s5_p2_opt7_1", "kurang dari", "", R.drawable.art_body_height, true),
            PictureOption("u48_s5_p2_opt7_2", "panda", "", R.drawable.img_shifu_kungfu_panda, false),
            PictureOption("u48_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u48_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kurang dari -> yǐxià)
    Exercise(
        id = "u48_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di bawah batas / kurang dari",
        sentenceWithBlank = "以下 (________)",
        targetHanzi = "以下",
        targetPinyin = "yǐxià",
        correctAnswer = "yixia",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "以下"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Buku ini mencatat lima ratus hanzi lazim dipakai.)
    Exercise(
        id = "u48_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku ini merangkum lima ratus huruf Hanzi yang umum dipakai.",
        targetHanzi = "这 本 书 收录 常用 汉字 五百 个 。",
        targetPinyin = "Zhè běn shū shōulù chángyòng hànzì wǔbǎi gè .",
        wordChips = listOf("这:Zhè", "本:běn", "书:shū", "收录:shōulù", "常用:chángyòng", "汉字:hànzì", "五百:wǔbǎi", "个:gè", "。:."),
        correctAnswer = "这,本,书,收录,常用,汉字,五百,个,。",
        audioToSpeak = "这本书收录常用汉字五百个。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Fauna Flora Bab 48)
    Exercise(
        id = "u48_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s5_p2_m10_1", "动物", "dòngwù", "satwa hewan"),
            MatchPairItem("u48_s5_p2_m10_2", "大熊猫", "dàxióngmāo", "panda raksasa"),
            MatchPairItem("u48_s5_p2_m3", "常用", "chángyòng", "lazim dipakai"),
            MatchPairItem("u48_s5_p2_m4", "以下", "yǐxià", "di bawah batas")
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
    file_path = os.path.join(base_dir, f"Bab48Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab48Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab48Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 48 Stage 1 to 5 data files generated successfully!")
