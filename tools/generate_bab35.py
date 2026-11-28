#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 35 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Ruang Hunian & Tata Ruang Kamar (房子, 屋子, 卫生间, 室)
# =========================================================================
k1_p1_q4 = make_keys("fangzi")
k1_p1_q8 = make_keys("wuzi")
k1_p2_q4 = make_keys("weishengjian")
k1_p2_q8 = make_keys("shi")

check_tokens("他们 在 学校 附近 租 了 房子 。", "Tāmen zài xuéxiào fùjìn zū le fángzi .")
check_tokens("这 间 屋子 很 温暖 ， 很 干净 。", "Zhè jiān wūzi hěn wēnnuǎn , hěn gānjìng .")
check_tokens("这 间 屋子 打扫 得 非常 干净 。", "Zhè jiān wūzi dǎsǎo de fēicháng gānjìng .")
check_tokens("那 间 教室 收拾 得 非常 整齐 。", "Nà jiān jiàoshì shōushi de fēicháng zhěngqí .")
check_tokens("这 套 房子 装修 得 非常 漂亮 。", "Zhè tào fángzi zhuāngxiū de fēicháng piàoliang .")
check_tokens("他们 的 新 房子 又 大 又 明亮 。", "Tāmen de xīn fángzi yòu dà yòu míngliàng .")

check_tokens("卫生间 里 准备 好 了 干净 毛巾 。", "Wèishēngjiān lǐ zhǔnbèi hǎo le gānjìng máojīn .")
check_tokens("这 套 房子 包含 两 个 卧 室 。", "Zhè tào fángzi bāohán liǎng gè wò shì .")
check_tokens("请问 卫生间 在 大楼 的 几 层 ？", "Qǐngwèn wèishēngjiān zài dàlóu de jǐ céng ?")
check_tokens("请问 洗手间 在 超市 的 哪 边 ？", "Qǐngwèn xǐshǒujiān zài chāoshì de nǎ biān ?")
check_tokens("请问 会议室 在 图书馆 的 几 楼 ？", "Qǐngwèn huìyìshì zài túshūguǎn de jǐ lóu ?")
check_tokens("会议 设 在 三 楼 的 会议 室 。", "Huìyì shè zài sān lóu de huìyì shì .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (房子 -> rumah)
    Exercise(
        id = "u35_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah",
        correctAnswer = "rumah",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s1_p1_opt1", "rumah", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s1_p1_opt2", "kamar", "", R.drawable.ic_fam_room, false),
            PictureOption("u35_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u35_s1_p1_opt4", "sofa", "", R.drawable.ic_fam_chair, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Mereka menyewa rumah di dekat sekolah.)
    Exercise(
        id = "u35_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka menyewa rumah di dekat sekolah.",
        targetHanzi = "他们 在 学校 附近 租 了 房子 。",
        targetPinyin = "Tāmen zài xuéxiào fùjìn zū le fángzi .",
        wordChips = listOf("他们:tāmen", "在:zài", "学校:xuéxiào", "附近:fùjìn", "租:zū", "了:le", "房子:fángzi", "。:."),
        correctAnswer = "他们,在,学校,附近,租,了,房子,。",
        audioToSpeak = "他们在学校附近租了房子。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Rumah & Kamar)
    Exercise(
        id = "u35_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s1_p1_m1", "房子", "fángzi", "rumah"),
            MatchPairItem("u35_s1_p1_m2", "屋子", "wūzi", "ruangan / kamar"),
            MatchPairItem("u35_s1_p1_m3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u35_s1_p1_m4", "附近", "fùjìn", "dekat / sekitar")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (rumah -> fángzi)
    Exercise(
        id = "u35_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumah",
        sentenceWithBlank = "房子 (________)",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        correctAnswer = "fangzi",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "房子"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamar ini sangat hangat dan sangat bersih.",
        targetHanzi = "这 间 屋子 很 温暖 ， 很 干净 。",
        targetPinyin = "Zhè jiān wūzi hěn wēnnuǎn , hěn gānjìng .",
        wordChips = listOf("这:zhè", "间:jiān", "屋子:wūzi", "很:hěn", "温暖:wēnnuǎn", "，:,", "很:hěn", "干净:gānjìng", "。:."),
        correctAnswer = "这,间,屋子,很,温暖,，,很,干净,。",
        illustrationRes = 0,
        audioToSpeak = "这间屋子的采光非常好，很温暖。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 间 屋子 打扫 得 非常 干净 。",
        targetPinyin = "Zhè jiān wūzi dǎsǎo de fēicháng gānjìng .",
        targetTranslation = "Kamar ini dibersihkan dengan sangat rapi dan bersih.",
        correctAnswer = "Zhè jiān wūzi dǎsǎo de fēicháng gānjìng .\\n这 间 屋子 打扫 得 非常 干净 。",
        options = listOf(
            "Zhè jiān wūzi dǎsǎo de fēicháng gānjìng .\\n这 间 屋子 打扫 得 非常 干净 。",
            "Nà jiān jiàoshì shōushi de fēicháng zhěngqí .\\n那 间 教室 收拾 得 非常 整齐 。",
            "Zhè tào fángzi zhuāngxiū de fēicháng piàoliang .\\n这 套 房子 装修 得 非常 漂亮 。"
        ),
        audioToSpeak = "这间屋子打扫得非常干净。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (屋子 -> kamar / ruangan)
    Exercise(
        id = "u35_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "kamar / ruangan",
        correctAnswer = "kamar / ruangan",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s1_p1_opt7_1", "kamar / ruangan", "", R.drawable.ic_fam_room, true),
            PictureOption("u35_s1_p1_opt7_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u35_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u35_s1_p1_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kamar -> wūzi)
    Exercise(
        id = "u35_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamar / ruangan",
        sentenceWithBlank = "屋子 (________)",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        correctAnswer = "wuzi",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "屋子"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Rumah baru mereka besar dan terang.)
    Exercise(
        id = "u35_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rumah baru mereka sangat luas dan terang.",
        targetHanzi = "他们 的 新 房子 又 大 又 明亮 。",
        targetPinyin = "Tāmen de xīn fángzi yòu dà yòu míngliàng .",
        wordChips = listOf("他们:tāmen", "的:de", "新:xīn", "房子:fángzi", "又:yòu", "大:dà", "又:yòu", "明亮:míngliàng", "。:."),
        correctAnswer = "他们,的,新,房子,又,大,又,明亮,。",
        audioToSpeak = "他们的新房子又大又明亮。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Rumah & Kamar)
    Exercise(
        id = "u35_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s1_p1_m10_1", "房子", "fángzi", "rumah"),
            MatchPairItem("u35_s1_p1_m10_2", "屋子", "wūzi", "kamar / ruangan"),
            MatchPairItem("u35_s1_p1_m3", "温暖", "wēnnuǎn", "hangat"),
            MatchPairItem("u35_s1_p1_m4", "明亮", "míngliàng", "terang")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (卫生间 -> kamar mandi)
    Exercise(
        id = "u35_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卫生间",
        targetPinyin = "wèishēngjiān",
        targetTranslation = "kamar mandi",
        correctAnswer = "kamar mandi",
        audioToSpeak = "卫生间",
        pictureOptions = listOf(
            PictureOption("u35_s1_p2_opt1", "kamar mandi", "", R.drawable.ic_loc_toilet, true),
            PictureOption("u35_s1_p2_opt2", "kamar", "", R.drawable.ic_fam_room, false),
            PictureOption("u35_s1_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u35_s1_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Di kamar mandi disiapkan handuk bersih.)
    Exercise(
        id = "u35_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam kamar mandi telah disiapkan handuk yang bersih.",
        targetHanzi = "卫生间 里 准备 好 了 干净 毛巾 。",
        targetPinyin = "Wèishēngjiān lǐ zhǔnbèi hǎo le gānjìng máojīn .",
        wordChips = listOf("卫生间:wèishēngjiān", "里:lǐ", "准备:zhǔnbèi", "好:hǎo", "了:le", "干净:gānjìng", "毛巾:máojīn", "。:."),
        correctAnswer = "卫生间,里,准备,好,了,干净,毛巾,。",
        audioToSpeak = "卫生间里准备好了干净的毛巾。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Toilet & Kamar Ruangan)
    Exercise(
        id = "u35_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s1_p2_m1", "卫生间", "wèishēngjiān", "toilet / kamar mandi"),
            MatchPairItem("u35_s1_p2_m2", "室", "shì", "ruangan / kamar"),
            MatchPairItem("u35_s1_p2_m3", "毛巾", "máojīn", "handuk"),
            MatchPairItem("u35_s1_p2_m4", "准备", "zhǔnbèi", "menyiapkan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (toilet -> wèishēngjiān)
    Exercise(
        id = "u35_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "toilet / kamar mandi",
        sentenceWithBlank = "卫生间 (________)",
        targetHanzi = "卫生间",
        targetPinyin = "wèishēngjiān",
        correctAnswer = "weishengjian",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "卫生间"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apartemen ini memiliki dua kamar tidur.",
        targetHanzi = "这 套 房子 包含 两 个 卧 室 。",
        targetPinyin = "Zhè tào fángzi bāohán liǎng gè wò shì .",
        wordChips = listOf("这:zhè", "套:tào", "房子:fángzi", "包含:bāohán", "两:liǎng", "个:gè", "卧:wò", "室:shì", "。:."),
        correctAnswer = "这,套,房子,包含,两,个,卧,室,。",
        illustrationRes = 0,
        audioToSpeak = "这套房子包含两个卧室。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 卫生间 在 大楼 的 几 层 ？",
        targetPinyin = "Qǐngwèn wèishēngjiān zài dàlóu de jǐ céng ?",
        targetTranslation = "Permisi, toilet ada di lantai berapa gedung ini?",
        correctAnswer = "Qǐngwèn wèishēngjiān zài dàlóu de jǐ céng ?\\n请问 卫生间 在 大楼 的 几 层 ？",
        options = listOf(
            "Qǐngwèn wèishēngjiān zài dàlóu de jǐ céng ?\\n请问 卫生间 在 大楼 的 几 层 ？",
            "Qǐngwèn xǐshǒujiān zài chāoshì de nǎ biān ?\\n请问 洗手间 在 超市 的 哪 边 ？",
            "Qǐngwèn huìyìshì zài túshūguǎn de jǐ lóu ?\\n请问 会议室 在 图书馆 的 几 楼 ？"
        ),
        audioToSpeak = "请问卫生间在大楼的几层？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (室 -> kamar / ruangan)
    Exercise(
        id = "u35_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "室",
        targetPinyin = "shì",
        targetTranslation = "kamar / ruangan",
        correctAnswer = "kamar / ruangan",
        audioToSpeak = "室",
        pictureOptions = listOf(
            PictureOption("u35_s1_p2_opt7_1", "kamar / ruangan", "", R.drawable.ic_fam_room, true),
            PictureOption("u35_s1_p2_opt7_2", "toilet", "", R.drawable.ic_loc_toilet, false),
            PictureOption("u35_s1_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u35_s1_p2_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kamar -> shì)
    Exercise(
        id = "u35_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamar / ruangan",
        sentenceWithBlank = "室 (________)",
        targetHanzi = "室",
        targetPinyin = "shì",
        correctAnswer = "shi",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "室"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Rapat di ruang rapat lantai tiga.)
    Exercise(
        id = "u35_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rapat diadakan di ruang rapat lantai tiga.",
        targetHanzi = "会议 设 在 三 楼 的 会议 室 。",
        targetPinyin = "Huìyì shè zài sān lóu de huìyì shì .",
        wordChips = listOf("会议:huìyì", "设:shè", "在:zài", "三:sān", "楼:lóu", "的:de", "会议:huìyì", "室:shì", "。:."),
        correctAnswer = "会议,设,在,三,楼,的,会议,室,。",
        audioToSpeak = "会议设在三楼的会议室。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Toilet & Ruang)
    Exercise(
        id = "u35_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s1_p2_m10_1", "卫生间", "wèishēngjiān", "toilet"),
            MatchPairItem("u35_s1_p2_m10_2", "室", "shì", "ruangan"),
            MatchPairItem("u35_s1_p2_m3", "会议室", "huìyìshì", "ruang rapat"),
            MatchPairItem("u35_s1_p2_m4", "毛巾", "máojīn", "handuk")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Furnitur Ruang Tamu & Sumber Cahaya Listrik (沙发, 灯, 电, 空调)
# =========================================================================
k2_p1_q4 = make_keys("shafa")
k2_p1_q8 = make_keys("deng")
k2_p2_q4 = make_keys("dian")
k2_p2_q8 = make_keys("kongtiao")

check_tokens("爷爷 喜欢 坐 在 客厅 沙发 上 看 报纸 。", "Yéye xǐhuan zuò zài kètīng shāfā shang kàn bàozhǐ .")
check_tokens("睡觉 之前 请 把 房间 的 台灯 关 掉 。", "Shuìjiào zhīqián qǐng bǎ fángjiān de táidēng guān diào .")
check_tokens("客厅 里 的 沙发 又 软 又 舒服 。", "Kètīng lǐ de shāfā yòu ruǎn yòu shūfu .")
check_tokens("卧室 里 的 床铺 又 大 又 暖和 。", "Wòshì lǐ de chuángpù yòu dà yòu nuǎnhuo .")
check_tokens("书房 里 的 椅子 又 高 又 结实 。", "Shūfáng lǐ de yǐzi yòu gāo yòu jiēshi .")
check_tokens("屋子 里 太 暗 ， 快 把 灯 打开 吧 。", "Wūzi lǐ tài àn , kuài bǎ dēng dǎkāi ba .")

check_tokens("手机 快 没 电 了 ， 得 马上 充电 。", "Shǒujī kuài méi diàn le , děi mǎshàng chōngdiàn .")
check_tokens("夏天 屋子 太 热 ， 快 把 空调 打开 。", "Xiàtiān wūzi tài rè , kuài bǎ kōngtiáo dǎkāi .")
check_tokens("出门 之前 别 忘 了 关掉 空调 。", "Chūmén zhīqián bié wàng le guāndiào kōngtiáo .")
check_tokens("离开 之前 别 忘 了 锁上 门窗 。", "Líkāi zhīqián bié wàng le suǒshang ménchuāng .")
check_tokens("睡觉 之前 别 忘 了 关上 电灯 。", "Shuìjiào zhīqián bié wàng le guānshang diàndēng .")
check_tokens("房间 停 电 了 ， 不 能 开 空调 。", "Fángjiān tíng diàn le , bù néng kāi kōngtiáo .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (沙发 -> sofa)
    Exercise(
        id = "u35_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沙发",
        targetPinyin = "shāfā",
        targetTranslation = "sofa",
        correctAnswer = "sofa",
        audioToSpeak = "沙发",
        pictureOptions = listOf(
            PictureOption("u35_s2_p1_opt1", "sofa", "", R.drawable.ic_fam_chair, true),
            PictureOption("u35_s2_p1_opt2", "meja", "", R.drawable.ic_fam_table, false),
            PictureOption("u35_s2_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u35_s2_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kakek duduk di sofa ruang tamu baca koran.)
    Exercise(
        id = "u35_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek suka duduk di sofa ruang tamu membaca koran.",
        targetHanzi = "爷爷 喜欢 坐 在 客厅 沙发 上 看 报纸 。",
        targetPinyin = "Yéye xǐhuan zuò zài kètīng shāfā shang kàn bàozhǐ .",
        wordChips = listOf("爷爷:yéye", "喜欢:xǐhuan", "坐:zuò", "在:zài", "客厅:kètīng", "沙发:shāfā", "上:shang", "看:kàn", "报纸:bàozhǐ", "。:."),
        correctAnswer = "爷爷,喜欢,坐,在,客厅,沙发,上,看,报纸,。",
        audioToSpeak = "爷爷喜欢坐在客厅沙发上看报纸。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sofa & Lampu)
    Exercise(
        id = "u35_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s2_p1_m1", "沙发", "shāfā", "sofa"),
            MatchPairItem("u35_s2_p1_m2", "灯", "dēng", "lampu"),
            MatchPairItem("u35_s2_p1_m3", "客厅", "kètīng", "ruang tamu"),
            MatchPairItem("u35_s2_p1_m4", "报纸", "bàozhǐ", "koran")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (sofa -> shāfā)
    Exercise(
        id = "u35_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sofa",
        sentenceWithBlank = "沙发 (________)",
        targetHanzi = "沙发",
        targetPinyin = "shāfā",
        correctAnswer = "shafa",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "沙发"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum tidur tolong matikan lampu meja di kamar.",
        targetHanzi = "睡觉 之前 请 把 房间 的 台灯 关 掉 。",
        targetPinyin = "Shuìjiào zhīqián qǐng bǎ fángjiān de táidēng guān diào .",
        wordChips = listOf("睡觉:shuìjiào", "之前:zhīqián", "请:qǐng", "把:bǎ", "房间:fángjiān", "的:de", "台灯:táidēng", "关:guān", "掉:diào", "。:."),
        correctAnswer = "睡觉,之前,请,把,房间,的,台灯,关,掉,。",
        illustrationRes = 0,
        audioToSpeak = "睡觉之前请把房间里的台灯关掉。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客厅 里 的 沙发 又 软 又 舒服 。",
        targetPinyin = "Kètīng lǐ de shāfā yòu ruǎn yòu shūfu .",
        targetTranslation = "Sofa di ruang tamu sangat empuk dan nyaman.",
        correctAnswer = "Kètīng lǐ de shāfā yòu ruǎn yòu shūfu .\\n客厅 里 的 沙发 又 软 又 舒服 。",
        options = listOf(
            "Kètīng lǐ de shāfā yòu ruǎn yòu shūfu .\\n客厅 里 的 沙发 又 软 又 舒服 。",
            "Wòshì lǐ de chuángpù yòu dà yòu nuǎnhuo .\\n卧室 里 的 床铺 又 大 又 暖和 。",
            "Shūfáng lǐ de yǐzi yòu gāo yòu jiēshi .\\n书房 里 的 椅子 又 高 又 结实 。"
        ),
        audioToSpeak = "客厅里的沙发又软又舒服。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (灯 -> lampu)
    Exercise(
        id = "u35_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灯",
        targetPinyin = "dēng",
        targetTranslation = "lampu",
        correctAnswer = "lampu",
        audioToSpeak = "灯",
        pictureOptions = listOf(
            PictureOption("u35_s2_p1_opt7_1", "lampu", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s2_p1_opt7_2", "sofa", "", R.drawable.ic_fam_chair, false),
            PictureOption("u35_s2_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u35_s2_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (lampu -> dēng)
    Exercise(
        id = "u35_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lampu",
        sentenceWithBlank = "灯 (________)",
        targetHanzi = "灯",
        targetPinyin = "dēng",
        correctAnswer = "deng",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "灯"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kamar gelap, cepat nyalakan lampu.)
    Exercise(
        id = "u35_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamar gelap sekali, cepat nyalakan lampu.",
        targetHanzi = "屋子 里 太 暗 ， 快 把 灯 打开 吧 。",
        targetPinyin = "Wūzi lǐ tài àn , kuài bǎ dēng dǎkāi ba .",
        wordChips = listOf("屋子:wūzi", "里:lǐ", "太:tài", "暗:àn", "，:,", "快:kuài", "把:bǎ", "灯:dēng", "打开:dǎkāi", "吧:ba", "。:."),
        correctAnswer = "屋子,里,太,暗,，,快,把,灯,打开,吧,。",
        audioToSpeak = "屋子里太暗，快把灯打开吧。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sofa & Lampu)
    Exercise(
        id = "u35_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s2_p1_m10_1", "沙发", "shāfā", "sofa"),
            MatchPairItem("u35_s2_p1_m2", "灯", "dēng", "lampu"),
            MatchPairItem("u35_s2_p1_m3", "关掉", "guāndiào", "mematikan"),
            MatchPairItem("u35_s2_p1_m4", "打开", "dǎkāi", "menyalakan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (空调 -> AC)
    Exercise(
        id = "u35_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空调",
        targetPinyin = "kōngtiáo",
        targetTranslation = "AC / pendingin",
        correctAnswer = "AC / pendingin",
        audioToSpeak = "空调",
        pictureOptions = listOf(
            PictureOption("u35_s2_p2_opt1", "AC / pendingin", "", R.drawable.ic_weather_cold, true),
            PictureOption("u35_s2_p2_opt2", "sofa", "", R.drawable.ic_fam_chair, false),
            PictureOption("u35_s2_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u35_s2_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Ponsel hampir habis baterai, harus cas.)
    Exercise(
        id = "u35_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ponsel hampir habis daya baterai, harus segera dicas.",
        targetHanzi = "手机 快 没 电 了 ， 得 马上 充电 。",
        targetPinyin = "Shǒujī kuài méi diàn le , děi mǎshàng chōngdiàn .",
        wordChips = listOf("手机:shǒujī", "快:kuài", "没:méi", "电:diàn", "了:le", "，:,", "得:děi", "马上:mǎshàng", "充电:chōngdiàn", "。:."),
        correctAnswer = "手机,快,没,电,了,，,得,马上,充电,。",
        audioToSpeak = "手机快要没电了，得马上充电。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Listrik & AC)
    Exercise(
        id = "u35_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s2_p2_m1", "电", "diàn", "listrik / daya"),
            MatchPairItem("u35_s2_p2_m2", "空调", "kōngtiáo", "AC / pendingin"),
            MatchPairItem("u35_s2_p2_m3", "手机", "shǒujī", "ponsel"),
            MatchPairItem("u35_s2_p2_m4", "夏天", "xiàtiān", "musim panas")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (listrik -> diàn)
    Exercise(
        id = "u35_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "listrik / daya",
        sentenceWithBlank = "电 (________)",
        targetHanzi = "电",
        targetPinyin = "diàn",
        correctAnswer = "dian",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "电"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas kamar panas, cepat nyalakan AC.",
        targetHanzi = "夏天 屋子 太 热 ， 快 把 空调 打开 。",
        targetPinyin = "Xiàtiān wūzi tài rè , kuài bǎ kōngtiáo dǎkāi .",
        wordChips = listOf("夏天:xiàtiān", "屋子:wūzi", "太:tài", "热:rè", "，:,", "快:kuài", "把:bǎ", "空调:kōngtiáo", "打开:dǎkāi", "。:."),
        correctAnswer = "夏天,屋子,太,热,，,快,把,空调,打开,。",
        illustrationRes = 0,
        audioToSpeak = "夏天屋子里太热，快把空调打开。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 之前 别 忘 了 关掉 空调 。",
        targetPinyin = "Chūmén zhīqián bié wàng le guāndiào kōngtiáo .",
        targetTranslation = "Sebelum keluar jangan lupa matikan pendingin AC.",
        correctAnswer = "Chūmén zhīqián bié wàng le guāndiào kōngtiáo .\\n出门 之前 别 忘 了 关掉 空调 。",
        options = listOf(
            "Chūmén zhīqián bié wàng le guāndiào kōngtiáo .\\n出门 之前 别 忘 了 关掉 空调 。",
            "Líkāi zhīqián bié wàng le suǒshang ménchuāng .\\n离开 之前 别 忘 了 锁上 门窗 。",
            "Shuìjiào zhīqián bié wàng le guānshang diàndēng .\\n睡觉 之前 别 忘 了 关上 电灯 。"
        ),
        audioToSpeak = "出门之前别忘了关掉空调。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (电 -> listrik / daya)
    Exercise(
        id = "u35_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电",
        targetPinyin = "diàn",
        targetTranslation = "listrik / daya",
        correctAnswer = "listrik / daya",
        audioToSpeak = "电",
        pictureOptions = listOf(
            PictureOption("u35_s2_p2_opt7_1", "listrik / daya", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s2_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u35_s2_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u35_s2_p2_opt7_4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (AC -> kōngtiáo)
    Exercise(
        id = "u35_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "AC / pendingin",
        sentenceWithBlank = "空调 (________)",
        targetHanzi = "空调",
        targetPinyin = "kōngtiáo",
        correctAnswer = "kongtiao",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "空调"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kamar mati listrik, tidak bisa menyalakan AC.)
    Exercise(
        id = "u35_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamar mati listrik, tidak bisa menyalakan pendingin AC.",
        targetHanzi = "房间 停 电 了 ， 不 能 开 空调 。",
        targetPinyin = "Fángjiān tíng diàn le , bù néng kāi kōngtiáo .",
        wordChips = listOf("房间:fángjiān", "停:tíng", "电:diàn", "了:le", "，:,", "不:bù", "能:néng", "开:kāi", "空调:kōngtiáo", "。:."),
        correctAnswer = "房间,停,电,了,，,不,能,开,空调,。",
        audioToSpeak = "房间停电了，不能开空调。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Listrik & AC)
    Exercise(
        id = "u35_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s2_p2_m10_1", "电", "diàn", "listrik"),
            MatchPairItem("u35_s2_p2_m10_2", "空调", "kōngtiáo", "AC"),
            MatchPairItem("u35_s2_p2_m3", "关掉", "guāndiào", "mematikan"),
            MatchPairItem("u35_s2_p2_m4", "马上", "mǎshàng", "segera")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Peralatan Elektronik Dapur & Laundry (冰箱, 洗衣机, 打扫, 扫)
# =========================================================================
k3_p1_q4 = make_keys("bingxiang")
k3_p1_q8 = make_keys("xiyiji")
k3_p2_q4 = make_keys("dasao")
k3_p2_q8 = make_keys("sao")

check_tokens("吃 不 完 的 饭菜 要 放 进 冰箱 。", "Chī bù wán de fàncài yào fàng jìn bīngxiāng .")
check_tokens("把 换 下来 的 脏 衣服 放 进 洗衣机 。", "Bǎ huàn xiàlái de zāng yīfu fàng jìn xǐyījī .")
check_tokens("我们 家 的 洗衣机 用 起来 很 省电 。", "Wǒmen jiā de xǐyījī yòng qǐlái hěn shěngdiàn .")
check_tokens("我们 家 的 电冰箱 用 起来 很 方便 。", "Wǒmen jiā de diànbīngxiāng yòng qǐlái hěn fāngbiàn .")
check_tokens("他们 家 的 电视机 看 起来 很 清楚 。", "Tāmen jiā de diànshìjī kàn qǐlái hěn qīngchu .")
check_tokens("冰箱 里 有 很多 新鲜 的 水果 饮料 。", "Bīngxiāng lǐ yǒu hěnduō xīnxiān de shuǐguǒ yǐnliào .")

check_tokens("周末 全 家人 一起 动手 打扫 房间 。", "Zhōumò quán jiārén yìqǐ dòngshǒu dǎsǎo fángjiān .")
check_tokens("请 你 把 地上 的 灰尘 扫 干净 。", "Qǐng nǐ bǎ dìshang de huīchén sǎo gānjìng .")
check_tokens("我们 的 教室 打扫 得 干干净净 。", "Wǒmen de jiàoshì dǎsǎo de gāngānjìngjìng .")
check_tokens("他们 的 宿舍 收拾 得 整整齐齐 。", "Tāmen de sùshè shōushi de zhěngzhěngqíqí .")
check_tokens("大家 的 衣服 洗 得 干干净净 。", "Dàjiā de yīfu xǐ de gāngānjìngjìng .")
check_tokens("每天 放学 后 我们 负责 扫 地 。", "Měitiān fàngxué hòu wǒmen fùzé sǎo dì .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (冰箱 -> kulkas)
    Exercise(
        id = "u35_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冰箱",
        targetPinyin = "bīngxiāng",
        targetTranslation = "kulkas",
        correctAnswer = "kulkas",
        audioToSpeak = "冰箱",
        pictureOptions = listOf(
            PictureOption("u35_s3_p1_opt1", "kulkas", "", R.drawable.ic_weather_cold, true),
            PictureOption("u35_s3_p1_opt2", "toilet", "", R.drawable.ic_loc_toilet, false),
            PictureOption("u35_s3_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u35_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Makanan sisa harus ditaruh di kulkas.)
    Exercise(
        id = "u35_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makanan yang belum habis harus dimasukkan ke dalam kulkas.",
        targetHanzi = "吃 不 完 的 饭菜 要 放 进 冰箱 。",
        targetPinyin = "Chī bù wán de fàncài yào fàng jìn bīngxiāng .",
        wordChips = listOf("吃:chī", "不:bù", "完:wán", "的:de", "饭菜:fàncài", "要:yào", "放:fàng", "进:jìn", "冰箱:bīngxiāng", "。:."),
        correctAnswer = "吃,不,完,的,饭菜,要,放,进,冰箱,。",
        audioToSpeak = "吃不完的新鲜饭菜要放进冰箱保鲜。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kulkas & Mesin Cuci)
    Exercise(
        id = "u35_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s3_p1_m1", "冰箱", "bīngxiāng", "kulkas"),
            MatchPairItem("u35_s3_p1_m2", "洗衣机", "xǐyījī", "mesin cuci"),
            MatchPairItem("u35_s3_p1_m3", "饭菜", "fàncài", "masakan"),
            MatchPairItem("u35_s3_p1_m4", "衣服", "yīfu", "pakaian")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kulkas -> bīngxiāng)
    Exercise(
        id = "u35_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kulkas",
        sentenceWithBlank = "冰箱 (________)",
        targetHanzi = "冰箱",
        targetPinyin = "bīngxiāng",
        correctAnswer = "bingxiang",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "冰箱"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masukkan baju kotor yang diganti ke mesin cuci.",
        targetHanzi = "把 换 下来 的 脏 衣服 放 进 洗衣机 。",
        targetPinyin = "Bǎ huàn xiàlái de zāng yīfu fàng jìn xǐyījī .",
        wordChips = listOf("把:bǎ", "换:huàn", "下来:xiàlái", "的:de", "脏:zāng", "衣服:yīfu", "放:fàng", "进:jìn", "洗衣机:xǐyījī", "。:."),
        correctAnswer = "把,换,下来,的,脏,衣服,放,进,洗衣机,。",
        illustrationRes = 0,
        audioToSpeak = "把换下来的脏衣服放进洗衣机。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 家 的 洗衣机 用 起来 很 省电 。",
        targetPinyin = "Wǒmen jiā de xǐyījī yòng qǐlái hěn shěngdiàn .",
        targetTranslation = "Mesin cuci di rumah kami sangat hemat listrik.",
        correctAnswer = "Wǒmen jiā de xǐyījī yòng qǐlái hěn shěngdiàn .\\n我们 家 的 洗衣机 用 起来 很 省电 。",
        options = listOf(
            "Wǒmen jiā de xǐyījī yòng qǐlái hěn shěngdiàn .\\n我们 家 的 洗衣机 用 起来 很 省电 。",
            "Wǒmen jiā de diànbīngxiāng yòng qǐlái hěn fāngbiàn .\\n我们 家 的 电冰箱 用 起来 很 方便 。",
            "Tāmen jiā de diànshìjī kàn qǐlái hěn qīngchu .\\n他们 家 的 电视机 看 起来 很 清楚 。"
        ),
        audioToSpeak = "我们家的洗衣机用起来很省电。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (洗衣机 -> mesin cuci)
    Exercise(
        id = "u35_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洗衣机",
        targetPinyin = "xǐyījī",
        targetTranslation = "mesin cuci",
        correctAnswer = "mesin cuci",
        audioToSpeak = "洗衣机",
        pictureOptions = listOf(
            PictureOption("u35_s3_p1_opt7_1", "mesin cuci", "", R.drawable.ic_shop_clothes, true),
            PictureOption("u35_s3_p1_opt7_2", "kulkas", "", R.drawable.ic_weather_cold, false),
            PictureOption("u35_s3_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u35_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mesin cuci -> xǐyījī)
    Exercise(
        id = "u35_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mesin cuci",
        sentenceWithBlank = "洗衣机 (________)",
        targetHanzi = "洗衣机",
        targetPinyin = "xǐyījī",
        correctAnswer = "xiyiji",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "洗衣机"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Di kulkas ada buah dan minuman segar.)
    Exercise(
        id = "u35_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam kulkas ada banyak buah-buahan dan minuman segar.",
        targetHanzi = "冰箱 里 有 很多 新鲜 的 水果 饮料 。",
        targetPinyin = "Bīngxiāng lǐ yǒu hěnduō xīnxiān de shuǐguǒ yǐnliào .",
        wordChips = listOf("冰箱:bīngxiāng", "里:lǐ", "有:yǒu", "很多:hěnduō", "新鲜:xīnxiān", "的:de", "水果:shuǐguǒ", "饮料:yǐnliào", "。:."),
        correctAnswer = "冰箱,里,有,很多,新鲜,的,水果,饮料,。",
        audioToSpeak = "冰箱里有很多新鲜的水果饮料。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kulkas & Mesin Cuci)
    Exercise(
        id = "u35_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s3_p1_m10_1", "冰箱", "bīngxiāng", "kulkas"),
            MatchPairItem("u35_s3_p1_m10_2", "洗衣机", "xǐyījī", "mesin cuci"),
            MatchPairItem("u35_s3_p1_m3", "脏衣服", "zāng yīfu", "baju kotor"),
            MatchPairItem("u35_s3_p1_m4", "水果", "shuǐguǒ", "buah-buahan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (打扫 -> membersihkan)
    Exercise(
        id = "u35_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打扫",
        targetPinyin = "dǎsǎo",
        targetTranslation = "membersihkan",
        correctAnswer = "membersihkan",
        audioToSpeak = "打扫",
        pictureOptions = listOf(
            PictureOption("u35_s3_p2_opt1", "membersihkan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s3_p2_opt2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u35_s3_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u35_s3_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Akhir pekan sekeluarga membersihkan kamar.)
    Exercise(
        id = "u35_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan sekeluarga bersama-sama membersihkan kamar.",
        targetHanzi = "周末 全 家人 一起 动手 打扫 房间 。",
        targetPinyin = "Zhōumò quán jiārén yìqǐ dòngshǒu dǎsǎo fángjiān .",
        wordChips = listOf("周末:zhōumò", "全:quán", "家人:jiārén", "一起:yìqǐ", "动手:dòngshǒu", "打扫:dǎsǎo", "房间:fángjiān", "。:."),
        correctAnswer = "周末,全,家人,一起,动手,打扫,房间,。",
        audioToSpeak = "周末全家人一起动手彻底打扫房间。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Membersihkan & Menyapu)
    Exercise(
        id = "u35_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s3_p2_m1", "打扫", "dǎsǎo", "membersihkan"),
            MatchPairItem("u35_s3_p2_m2", "扫", "sǎo", "menyapu"),
            MatchPairItem("u35_s3_p2_m3", "地上", "dìshang", "di lantai"),
            MatchPairItem("u35_s3_p2_m4", "干净", "gānjìng", "bersih")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (membersihkan -> dǎsǎo)
    Exercise(
        id = "u35_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membersihkan",
        sentenceWithBlank = "打扫 (________)",
        targetHanzi = "打扫",
        targetPinyin = "dǎsǎo",
        correctAnswer = "dasao",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "打扫"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong sapu debu di lantai sampai bersih.",
        targetHanzi = "请 你 把 地上 的 灰尘 扫 干净 。",
        targetPinyin = "Qǐng nǐ bǎ dìshang de huīchén sǎo gānjìng .",
        wordChips = listOf("请:qǐng", "你:nǐ", "把:bǎ", "地上:dìshang", "的:de", "灰尘:huīchén", "扫:sǎo", "干净:gānjìng", "。:."),
        correctAnswer = "请,你,把,地上,的,灰尘,扫,干净,。",
        illustrationRes = 0,
        audioToSpeak = "请你把地上的灰尘扫干净。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 的 教室 打扫 得 干干净净 。",
        targetPinyin = "Wǒmen de jiàoshì dǎsǎo de gāngānjìngjìng .",
        targetTranslation = "Kelas kami dibersihkan dengan sangat rapi dan bersih.",
        correctAnswer = "Wǒmen de jiàoshì dǎsǎo de gāngānjìngjìng .\\n我们 的 教室 打扫 得 干干净净 。",
        options = listOf(
            "Wǒmen de jiàoshì dǎsǎo de gāngānjìngjìng .\\n我们 的 教室 打扫 得 干干净净 。",
            "Tāmen de sùshè shōushi de zhěngzhěngqíqí .\\n他们 的 宿舍 收拾 得 整整齐齐 。",
            "Dàjiā de yīfu xǐ de gāngānjìngjìng .\\n大家 的 衣服 洗 得 干干净净 。"
        ),
        audioToSpeak = "我们的教室打扫得干干净净。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (扫 -> menyapu)
    Exercise(
        id = "u35_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扫",
        targetPinyin = "sǎo",
        targetTranslation = "menyapu",
        correctAnswer = "menyapu",
        audioToSpeak = "扫",
        pictureOptions = listOf(
            PictureOption("u35_s3_p2_opt7_1", "menyapu", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u35_s3_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u35_s3_p2_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (menyapu -> sǎo)
    Exercise(
        id = "u35_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyapu",
        sentenceWithBlank = "扫 (________)",
        targetHanzi = "扫",
        targetPinyin = "sǎo",
        correctAnswer = "sao",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "扫"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Tiap hari pulang sekolah kami menyapu lantai.)
    Exercise(
        id = "u35_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap hari setelah pulang sekolah kami bertugas menyapu lantai.",
        targetHanzi = "每天 放学 后 我们 负责 扫 地 。",
        targetPinyin = "Měitiān fàngxué hòu wǒmen fùzé sǎo dì .",
        wordChips = listOf("每天:měitiān", "放学:fàngxué", "后:hòu", "我们:wǒmen", "负责:fùzé", "扫:sǎo", "地:dì", "。:."),
        correctAnswer = "每天,放学,后,我们,负责,扫,地,。",
        audioToSpeak = "每天放学后我们负责扫地。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Membersihkan & Menyapu)
    Exercise(
        id = "u35_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s3_p2_m10_1", "打扫", "dǎsǎo", "membersihkan"),
            MatchPairItem("u35_s3_p2_m10_2", "扫", "sǎo", "menyapu"),
            MatchPairItem("u35_s3_p2_m3", "放学", "fàngxué", "pulang sekolah"),
            MatchPairItem("u35_s3_p2_m4", "负责", "fùzé", "bertanggung jawab")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Aktivitas Memindahkan, Menaruh & Mematikan (搬, 搬家, 放, 关)
# =========================================================================
k4_p1_q4 = make_keys("ban")
k4_p1_q8 = make_keys("banjia")
k4_p2_q4 = make_keys("fang")
k4_p2_q8 = make_keys("guan")

check_tokens("两 个 人 把 这 张 木桌 搬 出去 。", "Liǎng gè rén bǎ zhè zhāng mùzhuō bān chūqù .")
check_tokens("下 个 星期日 我们 全家 准备 搬家 。", "Xià gè xīngqīrì wǒmen quánjiā zhǔnbèi bānjiā .")
check_tokens("朋友 们 来 帮 我们 搬 东西 。", "Péngyou men lái bāng wǒmen bān dōngxi .")
check_tokens("同学 们 来 帮 老师 拿 书本 。", "Tóngxué men lái bāng lǎoshī ná shūběn .")
check_tokens("邻居 们 来 帮 我们 种 花草 。", "Línjū men lái bāng wǒmen zhòng huācǎo .")
check_tokens("搬家 到 新 地方 需要 很多 准备 。", "Bānjiā dào xīn dìfang xūyào hěnduō zhǔnbèi .")

check_tokens("请 把 看 完 的 书本 放 回去 。", "Qǐng bǎ kàn wán de shūběn fàng huíqù .")
check_tokens("离开 办公室 前 别 忘 了 关 门窗 。", "Líkāi bàngōngshì qián bié wàng le guān ménchuāng .")
check_tokens("走出 房间 的 时候 请 把 灯 关上 。", "Zǒuchū fángjiān de shíhou qǐng bǎ dēng guānshang .")
check_tokens("离开 教室 的 时候 请 把 门 锁上 。", "Líkāi jiàoshì de shíhou qǐng bǎ mén suǒshang .")
check_tokens("睡觉 之前 的 时候 请 把 窗 关好 。", "Shuìjiào zhīqián de shíhou qǐng bǎ chuāng guānhǎo .")
check_tokens("你 把 房间 的 钥匙 放 在 哪里 了 ？", "Nǐ bǎ fángjiān de yàoshi fàng zài nǎlǐ le ?")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (搬 -> memindahkan barang)
    Exercise(
        id = "u35_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搬",
        targetPinyin = "bān",
        targetTranslation = "memindahkan",
        correctAnswer = "memindahkan",
        audioToSpeak = "搬",
        pictureOptions = listOf(
            PictureOption("u35_s4_p1_opt1", "memindahkan", "", R.drawable.ic_cloth_bag, true),
            PictureOption("u35_s4_p1_opt2", "meja", "", R.drawable.ic_fam_table, false),
            PictureOption("u35_s4_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u35_s4_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dua orang memindahkan meja kayu keluar.)
    Exercise(
        id = "u35_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dua orang memindahkan meja kayu ini ke luar.",
        targetHanzi = "两 个 人 把 这 张 木桌 搬 出去 。",
        targetPinyin = "Liǎng gè rén bǎ zhè zhāng mùzhuō bān chūqù .",
        wordChips = listOf("两:liǎng", "个:gè", "人:rén", "把:bǎ", "这:zhè", "张:zhāng", "木桌:mùzhuō", "搬:bān", "出去:chūqù", "。:."),
        correctAnswer = "两,个,人,把,这,张,木桌,搬,出去,。",
        audioToSpeak = "两个人合力把这张木桌搬出去。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Memindahkan & Pindah Rumah)
    Exercise(
        id = "u35_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s4_p1_m1", "搬", "bān", "mengangkat / memindahkan"),
            MatchPairItem("u35_s4_p1_m2", "搬家", "bānjiā", "pindah rumah"),
            MatchPairItem("u35_s4_p1_m3", "出去", "chūqù", "ke luar"),
            MatchPairItem("u35_s4_p1_m4", "准备", "zhǔnbèi", "bersiap")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (memindahkan -> bān)
    Exercise(
        id = "u35_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memindahkan",
        sentenceWithBlank = "搬 (________)",
        targetHanzi = "搬",
        targetPinyin = "bān",
        correctAnswer = "ban",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "搬"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari Minggu depan sekeluarga kami bersiap pindah rumah.",
        targetHanzi = "下 个 星期日 我们 全家 准备 搬家 。",
        targetPinyin = "Xià gè xīngqīrì wǒmen quánjiā zhǔnbèi bānjiā .",
        wordChips = listOf("下:xià", "个:gè", "星期日:xīngqīrì", "我们:wǒmen", "全家:quánjiā", "准备:zhǔnbèi", "搬家:bānjiā", "。:."),
        correctAnswer = "下,个,星期日,我们,全家,准备,搬家,。",
        illustrationRes = 0,
        audioToSpeak = "下个星期日我们全家准备搬家。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 们 来 帮 我们 搬 东西 。",
        targetPinyin = "Péngyou men lái bāng wǒmen bān dōngxi .",
        targetTranslation = "Teman-teman datang membantu kami memindahkan barang.",
        correctAnswer = "Péngyou men lái bāng wǒmen bān dōngxi .\\n朋友 们 来 帮 我们 搬 东西 。",
        options = listOf(
            "Péngyou men lái bāng wǒmen bān dōngxi .\\n朋友 们 来 帮 我们 搬 东西 。",
            "Tóngxué men lái bāng lǎoshī ná shūběn .\\n同学 们 来 帮 老师 拿 书本 。",
            "Línjū men lái bāng wǒmen zhòng huācǎo .\\n邻居 们 来 帮 我们 种 花草 。"
        ),
        audioToSpeak = "朋友们来帮我们搬东西。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (搬家 -> pindah rumah)
    Exercise(
        id = "u35_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搬家",
        targetPinyin = "bānjiā",
        targetTranslation = "pindah rumah",
        correctAnswer = "pindah rumah",
        audioToSpeak = "搬家",
        pictureOptions = listOf(
            PictureOption("u35_s4_p1_opt7_1", "pindah rumah", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s4_p1_opt7_2", "koper", "", R.drawable.ic_cloth_bag, false),
            PictureOption("u35_s4_p1_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u35_s4_p1_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (pindah rumah -> bānjiā)
    Exercise(
        id = "u35_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pindah rumah",
        sentenceWithBlank = "搬家 (________)",
        targetHanzi = "搬家",
        targetPinyin = "bānjiā",
        correctAnswer = "banjia",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "搬家"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Pindah ke tempat baru butuh persiapan.)
    Exercise(
        id = "u35_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pindah rumah ke tempat baru memerlukan banyak persiapan.",
        targetHanzi = "搬家 到 新 地方 需要 很多 准备 。",
        targetPinyin = "Bānjiā dào xīn dìfang xūyào hěnduō zhǔnbèi .",
        wordChips = listOf("搬家:bānjiā", "到:dào", "新:xīn", "地方:dìfang", "需要:xūyào", "很多:hěnduō", "准备:zhǔnbèi", "。:."),
        correctAnswer = "搬家,到,新,地方,需要,很多,准备,。",
        audioToSpeak = "搬家到新地方需要很多准备。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Memindahkan & Pindah)
    Exercise(
        id = "u35_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s4_p1_m10_1", "搬", "bān", "memindahkan"),
            MatchPairItem("u35_s4_p1_m10_2", "搬家", "bānjiā", "pindah rumah"),
            MatchPairItem("u35_s4_p1_m3", "全家", "quánjiā", "seluruh keluarga"),
            MatchPairItem("u35_s4_p1_m4", "需要", "xūyào", "membutuhkan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (放 -> menaruh)
    Exercise(
        id = "u35_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放",
        targetPinyin = "fàng",
        targetTranslation = "menaruh",
        correctAnswer = "menaruh",
        audioToSpeak = "放",
        pictureOptions = listOf(
            PictureOption("u35_s4_p2_opt1", "menaruh", "", R.drawable.ic_fam_table, true),
            PictureOption("u35_s4_p2_opt2", "kamar", "", R.drawable.ic_fam_room, false),
            PictureOption("u35_s4_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u35_s4_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Taruh buku kembali ke tempat semula.)
    Exercise(
        id = "u35_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong taruh buku yang sudah selesai dibaca kembali.",
        targetHanzi = "请 把 看 完 的 书本 放 回去 。",
        targetPinyin = "Qǐng bǎ kàn wán de shūběn fàng huíqù .",
        wordChips = listOf("请:qǐng", "把:bǎ", "看:kàn", "完:wán", "的:de", "书本:shūběn", "放:fàng", "回去:huíqù", "。:."),
        correctAnswer = "请,把,看,完,的,书本,放,回去,。",
        audioToSpeak = "请把看完了的书本放回原来的书架上。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menaruh & Menutup)
    Exercise(
        id = "u35_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s4_p2_m1", "放", "fàng", "meletakkan / menaruh"),
            MatchPairItem("u35_s4_p2_m2", "关", "guān", "menutup / mematikan"),
            MatchPairItem("u35_s4_p2_m3", "回去", "huíqù", "kembali"),
            MatchPairItem("u35_s4_p2_m4", "离开", "líkāi", "meninggalkan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (menaruh -> fàng)
    Exercise(
        id = "u35_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meletakkan / menaruh",
        sentenceWithBlank = "放 (________)",
        targetHanzi = "放",
        targetPinyin = "fàng",
        correctAnswer = "fang",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "放"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum meninggalkan kantor jangan lupa menutup pintu dan jendela.",
        targetHanzi = "离开 办公室 前 别 忘 了 关 门窗 。",
        targetPinyin = "Líkāi bàngōngshì qián bié wàng le guān ménchuāng .",
        wordChips = listOf("离开:líkāi", "办公室:bàngōngshì", "前:qián", "别:bié", "忘:wàng", "了:le", "关:guān", "门窗:ménchuāng", "。:."),
        correctAnswer = "离开,办公室,前,别,忘,了,关,门窗,。",
        illustrationRes = 0,
        audioToSpeak = "离开办公室前别忘了关门窗。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "走出 房间 的 时候 请 把 灯 关上 。",
        targetPinyin = "Zǒuchū fángjiān de shíhou qǐng bǎ dēng guānshang .",
        targetTranslation = "Saat keluar ruangan tolong matikan lampunya.",
        correctAnswer = "Zǒuchū fángjiān de shíhou qǐng bǎ dēng guānshang .\\n走出 房间 的 时候 请 把 灯 关上 。",
        options = listOf(
            "Zǒuchū fángjiān de shíhou qǐng bǎ dēng guānshang .\\n走出 房间 的 时候 请 把 灯 关上 。",
            "Líkāi jiàoshì de shíhou qǐng bǎ mén suǒshang .\\n离开 教室 的 时候 请 把 门 锁上 。",
            "Shuìjiào zhīqián de shíhou qǐng bǎ chuāng guānhǎo .\\n睡觉 之前 的 时候 请 把 窗 关好 。"
        ),
        audioToSpeak = "走出房间的时候请把灯关上。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (关 -> menutup / mematikan)
    Exercise(
        id = "u35_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关",
        targetPinyin = "guān",
        targetTranslation = "menutup / mematikan",
        correctAnswer = "menutup / mematikan",
        audioToSpeak = "关",
        pictureOptions = listOf(
            PictureOption("u35_s4_p2_opt7_1", "menutup / mematikan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s4_p2_opt7_2", "toilet", "", R.drawable.ic_loc_toilet, false),
            PictureOption("u35_s4_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u35_s4_p2_opt7_4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (menutup -> guān)
    Exercise(
        id = "u35_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menutup / mematikan",
        sentenceWithBlank = "关 (________)",
        targetHanzi = "关",
        targetPinyin = "guān",
        correctAnswer = "guan",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "关"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Di mana kamu menaruh kunci kamar?)
    Exercise(
        id = "u35_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu meletakkan kunci kamar di mana?",
        targetHanzi = "你 把 房间 的 钥匙 放 在 哪里 了 ？",
        targetPinyin = "Nǐ bǎ fángjiān de yàoshi fàng zài nǎlǐ le ?",
        wordChips = listOf("你:nǐ", "把:bǎ", "房间:fángjiān", "的:de", "钥匙:yàoshi", "放:fàng", "在:zài", "哪里:nǎlǐ", "了:le", "？:?"),
        correctAnswer = "你,把,房间,的,钥匙,放,在,哪里,了,？",
        audioToSpeak = "你把房间的钥匙放在哪里了？"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menaruh & Menutup)
    Exercise(
        id = "u35_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s4_p2_m10_1", "放", "fàng", "menaruh"),
            MatchPairItem("u35_s4_p2_m10_2", "关", "guān", "menutup / matikan"),
            MatchPairItem("u35_s4_p2_m3", "门窗", "ménchuāng", "pintu dan jendela"),
            MatchPairItem("u35_s4_p2_m4", "钥匙", "yàoshi", "kunci")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Pinjam-Meminjam, Kebiasaan Hidup & Evaluasi Bab 35 (借, 还, 生活, 习惯)
# =========================================================================
k5_p1_q4 = make_keys("jie")
k5_p1_q8 = make_keys("huan")
k5_p2_q4 = make_keys("shenghuo")
k5_p2_q8 = make_keys("xiguan")

check_tokens("我 想 向 你 借 这 本 字典 一下 。", "Wǒ xiǎng xiàng nǐ jiè zhè běn zìdiǎn yíxià .")
check_tokens("借 了 别人 的 东西 要 按时 还 给 他 。", "Jiè le biérén de dōngxi yào ànshí huán gěi tā .")
check_tokens("从 图书馆 借 的 书 昨天 还 了 。", "Cóng túshūguǎn jiè de shū zuótiān huán le .")
check_tokens("从 老师 借 的 字典 今天 还 了 。", "Cóng lǎoshī jiè de zìdiǎn jīntiān huán le .")
check_tokens("从 朋友 借 的 自行车 已经 还 了 。", "Cóng péngyou jiè de zìxíngchē yǐjīng huán le .")
check_tokens("他 借 走 一百 块 钱 ， 明天 会 还 。", "Tā jiè zǒu yìbǎi kuài qián , míngtiān huì huán .")

check_tokens("他 在 中国 留学 期间 的 生活 很 充实 。", "Tā zài Zhōngguó liúxué qījiān de shēnghuó hěn chōngshí .")
check_tokens("早睡 早起 是 对 身体 很好 的 好 习惯 。", "Zǎoshuì zǎoqǐ shì duì shēntǐ hěnhǎo de hǎo xíguàn .")
check_tokens("他 已经 习惯 了 这里 的 气候 生活 。", "Tā yǐjīng xíguàn le zhèlǐ de qìhòu shēnghuó .")
check_tokens("我 已经 适应 了 学校 的 饮食 习惯 。", "Wǒ yǐjīng shìyìng le xuéxiào de yǐnshí xíguàn .")
check_tokens("大家 已经 熟悉 了 城市 的 交通 环境 。", "Dàjiā yǐjīng shúxī le chéngshì de jiāotōng huánjìng .")
check_tokens("我们 应该 养成 每天 看书 的 好 习惯 。", "Wǒmen yīnggāi yǎngchéng měitiān kànshū de hǎo xíguàn .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (借 -> meminjam)
    Exercise(
        id = "u35_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "借",
        targetPinyin = "jiè",
        targetTranslation = "meminjam",
        correctAnswer = "meminjam",
        audioToSpeak = "借",
        pictureOptions = listOf(
            PictureOption("u35_s5_p1_opt1", "meminjam", "", R.drawable.ic_two_friends, true),
            PictureOption("u35_s5_p1_opt2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u35_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u35_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Saya ingin meminjam kamus darimu.)
    Exercise(
        id = "u35_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya ingin meminjam kamus ini darimu sebentar.",
        targetHanzi = "我 想 向 你 借 这 本 字典 一下 。",
        targetPinyin = "Wǒ xiǎng xiàng nǐ jiè zhè běn zìdiǎn yíxià .",
        wordChips = listOf("我:wǒ", "想:xiǎng", "向:xiàng", "你:nǐ", "借:jiè", "这:zhè", "本:běn", "字典:zìdiǎn", "一下:yíxià", "。:."),
        correctAnswer = "我,想,向,你,借,这,本,字典,一下,。",
        audioToSpeak = "我想向你借这本字典一下。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Meminjam & Mengembalikan)
    Exercise(
        id = "u35_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s5_p1_m1", "借", "jiè", "meminjam"),
            MatchPairItem("u35_s5_p1_m2", "还", "huán", "mengembalikan"),
            MatchPairItem("u35_s5_p1_m3", "按时", "ànshí", "tepat waktu"),
            MatchPairItem("u35_s5_p1_m4", "字典", "zìdiǎn", "kamus")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (meminjam -> jiè)
    Exercise(
        id = "u35_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meminjam",
        sentenceWithBlank = "借 (________)",
        targetHanzi = "借",
        targetPinyin = "jiè",
        correctAnswer = "jie",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "借"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meminjam barang orang lain harus dikembalikan tepat waktu.",
        targetHanzi = "借 了 别人 的 东西 要 按时 还 给 他 。",
        targetPinyin = "Jiè le biérén de dōngxi yào ànshí huán gěi tā .",
        wordChips = listOf("借:jiè", "了:le", "别人:biérén", "的:de", "东西:dōngxi", "要:yào", "按时:ànshí", "还:huán", "给:gěi", "他:tā", "。:."),
        correctAnswer = "借,了,别人,的,东西,要,按时,还,给,他,。",
        illustrationRes = 0,
        audioToSpeak = "借了别人的东西要按时还给他。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从 图书馆 借 的 书 昨天 还 了 。",
        targetPinyin = "Cóng túshūguǎn jiè de shū zuótiān huán le .",
        targetTranslation = "Buku yang dipinjam dari perpustakaan kemarin sudah dikembalikan.",
        correctAnswer = "Cóng túshūguǎn jiè de shū zuótiān huán le .\\n从 图书馆 借 的 书 昨天 还 了 。",
        options = listOf(
            "Cóng túshūguǎn jiè de shū zuótiān huán le .\\n从 图书馆 借 的 书 昨天 还 了 。",
            "Cóng lǎoshī jiè de zìdiǎn jīntiān huán le .\\n从 老师 借 的 字典 今天 还 了 。",
            "Cóng péngyou jiè de zìxíngchē yǐjīng huán le .\\n从 朋友 借 的 自行车 已经 还 了 。"
        ),
        audioToSpeak = "从图书馆借的书昨天还了。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (还 -> mengembalikan)
    Exercise(
        id = "u35_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "还",
        targetPinyin = "huán",
        targetTranslation = "mengembalikan",
        correctAnswer = "mengembalikan",
        audioToSpeak = "还",
        pictureOptions = listOf(
            PictureOption("u35_s5_p1_opt7_1", "mengembalikan", "", R.drawable.ic_two_friends, true),
            PictureOption("u35_s5_p1_opt7_2", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u35_s5_p1_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u35_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mengembalikan -> huán)
    Exercise(
        id = "u35_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengembalikan",
        sentenceWithBlank = "还 (________)",
        targetHanzi = "还",
        targetPinyin = "huán",
        correctAnswer = "huan",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "还"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia pinjam 100 yuan, besok akan kembalikan.)
    Exercise(
        id = "u35_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia meminjam seratus yuan, besok akan mengembalikannya.",
        targetHanzi = "他 借 走 一百 块 钱 ， 明天 会 还 。",
        targetPinyin = "Tā jiè zǒu yìbǎi kuài qián , míngtiān huì huán .",
        wordChips = listOf("他:tā", "借:jiè", "走:zǒu", "一百:yìbǎi", "块:kuài", "钱:qián", "，:,", "明天:míngtiān", "会:huì", "还:huán", "。:."),
        correctAnswer = "他,借,走,一百,块,钱,，,明天,会,还,。",
        audioToSpeak = "他借走一百块钱，明天会还。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pinjam & Kembalikan)
    Exercise(
        id = "u35_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s5_p1_m10_1", "借", "jiè", "meminjam"),
            MatchPairItem("u35_s5_p1_m10_2", "还", "huán", "mengembalikan"),
            MatchPairItem("u35_s5_p1_m3", "东西", "dōngxi", "barang"),
            MatchPairItem("u35_s5_p1_m4", "图书馆", "túshūguǎn", "perpustakaan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (生活 -> kehidupan)
    Exercise(
        id = "u35_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生活",
        targetPinyin = "shēnghuó",
        targetTranslation = "kehidupan",
        correctAnswer = "kehidupan",
        audioToSpeak = "生活",
        pictureOptions = listOf(
            PictureOption("u35_s5_p2_opt1", "kehidupan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s2_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u35_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u35_s5_p2_opt4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kehidupannya saat studi sangat bermakna.)
    Exercise(
        id = "u35_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kehidupannya selama belajar di Tiongkok sangat bermakna.",
        targetHanzi = "他 在 中国 留学 期间 的 生活 很 充实 。",
        targetPinyin = "Tā zài Zhōngguó liúxué qījiān de shēnghuó hěn chōngshí .",
        wordChips = listOf("他:tā", "在:zài", "中国:Zhōngguó", "留学:liúxué", "期间:qījiān", "的:de", "生活:shēnghuó", "很:hěn", "充实:chōngshí", "。:."),
        correctAnswer = "他,在,中国,留学,期间,的,生活,很,充实,。",
        audioToSpeak = "他在中国留学期间的生活很充实。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kehidupan & Kebiasaan)
    Exercise(
        id = "u35_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s5_p2_m1", "生活", "shēnghuó", "kehidupan"),
            MatchPairItem("u35_s5_p2_m2", "习惯", "xíguàn", "kebiasaan"),
            MatchPairItem("u35_s5_p2_m3", "身体", "shēntǐ", "badan / tubuh"),
            MatchPairItem("u35_s5_p2_m4", "健康", "jiànkāng", "sehat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kehidupan -> shēnghuó)
    Exercise(
        id = "u35_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kehidupan",
        sentenceWithBlank = "生活 (________)",
        targetHanzi = "生活",
        targetPinyin = "shēnghuó",
        correctAnswer = "shenghuo",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "生活"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tidur awal bangun pagi adalah kebiasaan baik bagi tubuh.",
        targetHanzi = "早睡 早起 是 对 身体 很好 的 好 习惯 。",
        targetPinyin = "Zǎoshuì zǎoqǐ shì duì shēntǐ hěnhǎo de hǎo xíguàn .",
        wordChips = listOf("早睡:zǎoshuì", "早起:zǎoqǐ", "是:shì", "对:duì", "身体:shēntǐ", "很好:hěnhǎo", "的:de", "好:hǎo", "习惯:xíguàn", "。:."),
        correctAnswer = "早睡,早起,是,对,身体,很好,的,好,习惯,。",
        illustrationRes = 0,
        audioToSpeak = "早睡早起是对身体很好的好习惯。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 已经 习惯 了 这里 的 气候 生活 。",
        targetPinyin = "Tā yǐjīng xíguàn le zhèlǐ de qìhòu shēnghuó .",
        targetTranslation = "Dia sudah terbiasa dengan iklim dan kehidupan di sini.",
        correctAnswer = "Tā yǐjīng xíguàn le zhèlǐ de qìhòu shēnghuó .\\n他 已经 习惯 了 这里 的 气候 生活 。",
        options = listOf(
            "Tā yǐjīng xíguàn le zhèlǐ de qìhòu shēnghuó .\\n他 已经 习惯 了 这里 的 气候 生活 。",
            "Wǒ yǐjīng shìyìng le xuéxiào de yǐnshí xíguàn .\\n我 已经 适应 了 学校 的 饮食 习惯 。",
            "Dàjiā yǐjīng shúxī le chéngshì de jiāotōng huánjìng .\\n大家 已经 熟悉 了 城市 的 交通 环境 。"
        ),
        audioToSpeak = "他已经习惯了这里的气候生活。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (习惯 -> kebiasaan)
    Exercise(
        id = "u35_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "习惯",
        targetPinyin = "xíguàn",
        targetTranslation = "kebiasaan",
        correctAnswer = "kebiasaan",
        audioToSpeak = "习惯",
        pictureOptions = listOf(
            PictureOption("u35_s5_p2_opt7_1", "kebiasaan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s5_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u35_s5_p2_opt7_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u35_s5_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kebiasaan -> xíguàn)
    Exercise(
        id = "u35_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebiasaan",
        sentenceWithBlank = "习惯 (________)",
        targetHanzi = "习惯",
        targetPinyin = "xíguàn",
        correctAnswer = "xiguan",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "习惯"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kita harus membiasakan diri membaca tiap hari.)
    Exercise(
        id = "u35_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus membiasakan diri membaca buku setiap hari.",
        targetHanzi = "我们 应该 养成 每天 看书 的 好 习惯 。",
        targetPinyin = "Wǒmen yīnggāi yǎngchéng měitiān kànshū de hǎo xíguàn .",
        wordChips = listOf("我们:wǒmen", "应该:yīnggāi", "养成:yǎngchéng", "每天:měitiān", "看书:kànshū", "的:de", "好:hǎo", "习惯:xíguàn", "。:."),
        correctAnswer = "我们,应该,养成,每天,看书,的,好,习惯,。",
        audioToSpeak = "我们应该养成每天看书的好习惯。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Rumah Tangga Bab 35)
    Exercise(
        id = "u35_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s5_p2_m10_1", "房子", "fángzi", "rumah"),
            MatchPairItem("u35_s5_p2_m10_2", "沙发", "shāfā", "sofa"),
            MatchPairItem("u35_s5_p2_m10_3", "冰箱", "bīngxiāng", "kulkas"),
            MatchPairItem("u35_s5_p2_m10_4", "习惯", "xíguàn", "kebiasaan")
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
    file_path = os.path.join(base_dir, f"Bab35Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab35Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab35Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 35 Stage 1 to 5 data files generated successfully!")
