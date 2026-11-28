#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 39 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Akomodasi Hotel & Identitas Perjalanan (宾馆, 护照, 游客, 客人)
# =========================================================================
k1_p1_q4 = make_keys("binguan")
k1_p1_q8 = make_keys("huzhao")
k1_p2_q4 = make_keys("youke")
k1_p2_q8 = make_keys("keren")

check_tokens("这 家 宾馆 的 服务 质量 很 好 。", "Zhè jiā bīnguǎn de fúwù zhìliàng hěn hǎo .")
check_tokens("出国 旅游 必须 出示 有效 护照 。", "Chūguó lǚyóu bìxū chūshì yǒuxiào hùzhào .")
check_tokens("宾馆 的 房间 又 干净 又 安静 。", "Bīnguǎn de fángjiān yòu gānjìng yòu ānjìng .")
check_tokens("酒店 的 大堂 又 宽敞 又 明亮 。", "Jiǔdiàn de dàtáng yòu kuānchang yòu míngliàng .")
check_tokens("饭店 的 菜肴 又 美味 又 可口 。", "Fàndiàn de càiyáo yòu měiwèi yòu kěkǒu .")
check_tokens("带 好 你 的 护照 ， 别 弄 丢 了 。", "Dài hǎo nǐ de hùzhào , bié nòng diū le .")

check_tokens("很多 外国 游客 来 长城 参观 旅游 。", "Hěnduō wàiguó yóukè lái Chángchéng cānguān lǚyóu .")
check_tokens("家里 来了 一 位 远方 的 客人 。", "Jiālǐ láile yí wèi yuǎnfāng de kèrén .")
check_tokens("游客 们 都 很 喜欢 这里的 风景 。", "Yóukè men dōu hěn xǐhuan zhèlǐde fēngjǐng .")
check_tokens("客人 们 都 很 满意 这里的 服务 。", "Kèrén men dōu hěn mǎnyì zhèlǐde fúwù .")
check_tokens("朋友 们 都 很 享受 这里的 假期 。", "Péngyou men dōu hěn xiǎngshòu zhèlǐde jiàqī .")
check_tokens("妈妈 热情 招待 来访 的 客人 。", "Māma rèqíng zhāodài láifǎng de kèrén .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (宾馆 -> hotel)
    Exercise(
        id = "u39_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel",
        correctAnswer = "hotel",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s1_p1_opt1", "hotel", "", R.drawable.ic_tour_hotel, true),
            PictureOption("u39_s1_p1_opt2", "paspor", "", R.drawable.ic_tour_passport_abroad, false),
            PictureOption("u39_s1_p1_opt3", "koper", "", R.drawable.ic_cloth_bag, false),
            PictureOption("u39_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pelayanan hotel ini sangat baik.)
    Exercise(
        id = "u39_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelayanan hotel ini kualitasnya sangat baik.",
        targetHanzi = "这 家 宾馆 的 服务 质量 很 好 。",
        targetPinyin = "Zhè jiā bīnguǎn de fúwù zhìliàng hěn hǎo .",
        wordChips = listOf("这:zhè", "家:jiā", "宾馆:bīnguǎn", "的:de", "服务:fúwù", "质量:zhìliàng", "很:hěn", "好:hǎo", "。:."),
        correctAnswer = "这,家,宾馆,的,服务,质量,很,好,。",
        audioToSpeak = "这家宾馆的服务质量很好。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Hotel & Paspor)
    Exercise(
        id = "u39_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s1_p1_m1", "宾馆", "bīnguǎn", "hotel / penginapan"),
            MatchPairItem("u39_s1_p1_m2", "护照", "hùzhào", "paspor"),
            MatchPairItem("u39_s1_p1_m3", "服务", "fúwù", "pelayanan"),
            MatchPairItem("u39_s1_p1_m4", "出国", "chūguó", "ke luar negeri")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (hotel -> bīnguǎn)
    Exercise(
        id = "u39_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hotel / penginapan",
        sentenceWithBlank = "宾馆 (________)",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        correctAnswer = "binguan",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "宾馆"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pergi wisata ke luar negeri harus menunjukkan paspor yang berlaku.",
        targetHanzi = "出国 旅游 必须 出示 有效 护照 。",
        targetPinyin = "Chūguó lǚyóu bìxū chūshì yǒuxiào hùzhào .",
        wordChips = listOf("出国:chūguó", "旅游:lǚyóu", "必须:bìxū", "出示:chūshì", "有效:yǒuxiào", "护照:hùzhào", "。:."),
        correctAnswer = "出国,旅游,必须,出示,有效,护照,。",
        illustrationRes = 0,
        audioToSpeak = "出国旅游必须出示有效护照。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "宾馆 的 房间 又 干净 又 安静 。",
        targetPinyin = "Bīnguǎn de fángjiān yòu gānjìng yòu ānjìng .",
        targetTranslation = "Kamar di hotel sangat bersih dan tenang.",
        correctAnswer = "Bīnguǎn de fángjiān yòu gānjìng yòu ānjìng .\\n宾馆 的 房间 又 干净 又 安静 。",
        options = listOf(
            "Bīnguǎn de fángjiān yòu gānjìng yòu ānjìng .\\n宾馆 的 房间 又 干净 又 安静 。",
            "Jiǔdiàn de dàtáng yòu kuānchang yòu míngliàng .\\n酒店 的 大堂 又 宽敞 又 明亮 。",
            "Fàndiàn de càiyáo yòu měiwèi yòu kěkǒu .\\n饭店 的 菜肴 又 美味 又 可口 。"
        ),
        audioToSpeak = "宾馆的房间又干净又安静。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (护照 -> paspor)
    Exercise(
        id = "u39_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s1_p1_opt7_1", "paspor", "", R.drawable.ic_tour_passport_abroad, true),
            PictureOption("u39_s1_p1_opt7_2", "hotel", "", R.drawable.ic_tour_hotel, false),
            PictureOption("u39_s1_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u39_s1_p1_opt7_4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (paspor -> hùzhào)
    Exercise(
        id = "u39_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paspor",
        sentenceWithBlank = "护照 (________)",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        correctAnswer = "huzhao",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "护照"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Bawa paspormu baik-baik, jangan sampai hilang.)
    Exercise(
        id = "u39_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bawa paspor Anda dengan baik, jangan sampai hilang.",
        targetHanzi = "带 好 你 的 护照 ， 别 弄 丢 了 。",
        targetPinyin = "Dài hǎo nǐ de hùzhào , bié nòng diū le .",
        wordChips = listOf("带:dài", "好:hǎo", "你:nǐ", "的:de", "护照:hùzhào", "，:,", "别:bié", "弄:nòng", "丢:diū", "了:le", "。:."),
        correctAnswer = "带,好,你,的,护照,，,别,弄,丢,了,。",
        audioToSpeak = "带好你的护照，别弄丢了。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Hotel & Paspor)
    Exercise(
        id = "u39_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s1_p1_m10_1", "宾馆", "bīnguǎn", "hotel"),
            MatchPairItem("u39_s1_p1_m10_2", "护照", "hùzhào", "paspor"),
            MatchPairItem("u39_s1_p1_m3", "旅游", "lǚyóu", "wisata"),
            MatchPairItem("u39_s1_p1_m4", "房间", "fángjiān", "kamar")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (游客 -> wisatawan)
    Exercise(
        id = "u39_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游客",
        targetPinyin = "yóukè",
        targetTranslation = "wisatawan",
        correctAnswer = "wisatawan",
        audioToSpeak = "游客",
        pictureOptions = listOf(
            PictureOption("u39_s1_p2_opt1", "wisatawan", "", R.drawable.ic_tour_travel, true),
            PictureOption("u39_s1_p2_opt2", "tamu", "", R.drawable.ic_two_friends, false),
            PictureOption("u39_s1_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u39_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Banyak turis asing berkunjung ke Tembok Besar.)
    Exercise(
        id = "u39_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak turis asing datang ke Tembok Besar bertamasya.",
        targetHanzi = "很多 外国 游客 来 长城 参观 旅游 。",
        targetPinyin = "Hěnduō wàiguó yóukè lái Chángchéng cānguān lǚyóu .",
        wordChips = listOf("很多:hěnduō", "外国:wàiguó", "游客:yóukè", "来:lái", "长城:Chángchéng", "参观:cānguān", "旅游:lǚyóu", "。:."),
        correctAnswer = "很多,外国,游客,来,长城,参观,旅游,。",
        audioToSpeak = "很多外国游客来长城参观旅游。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Turis & Tamu)
    Exercise(
        id = "u39_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s1_p2_m1", "游客", "yóukè", "wisatawan / turis"),
            MatchPairItem("u39_s1_p2_m2", "客人", "kèrén", "tamu / pengunjung"),
            MatchPairItem("u39_s1_p2_m3", "参观", "cānguān", "berkunjung"),
            MatchPairItem("u39_s1_p2_m4", "家里", "jiālǐ", "di rumah")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (turis -> yóukè)
    Exercise(
        id = "u39_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wisatawan",
        sentenceWithBlank = "游客 (________)",
        targetHanzi = "游客",
        targetPinyin = "yóukè",
        correctAnswer = "youke",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "游客"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di rumah kedatangan seorang tamu dari jauh.",
        targetHanzi = "家里 来了 一 位 远方 的 客人 。",
        targetPinyin = "Jiālǐ láile yí wèi yuǎnfāng de kèrén .",
        wordChips = listOf("家里:jiālǐ", "来了:láile", "一:yí", "位:wèi", "远方:yuǎnfāng", "的:de", "客人:kèrén", "。:."),
        correctAnswer = "家里,来了,一,位,远方,的,客人,。",
        illustrationRes = 0,
        audioToSpeak = "家里来了一位远道而来的珍贵客人。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "游客 们 都 很 喜欢 这里的 风景 。",
        targetPinyin = "Yóukè men dōu hěn xǐhuan zhèlǐde fēngjǐng .",
        targetTranslation = "Para turis sangat menyukai pemandangan di sini.",
        correctAnswer = "Yóukè men dōu hěn xǐhuan zhèlǐde fēngjǐng .\\n游客 们 都 很 喜欢 这里的 风景 。",
        options = listOf(
            "Yóukè men dōu hěn xǐhuan zhèlǐde fēngjǐng .\\n游客 们 都 很 喜欢 这里的 风景 。",
            "Kèrén men dōu hěn mǎnyì zhèlǐde fúwù .\\n客人 们 都 很 满意 这里的 服务 。",
            "Péngyou men dōu hěn xiǎngshòu zhèlǐde jiàqī .\\n朋友 们 都 很 享受 这里的 假期 。"
        ),
        audioToSpeak = "游客们都很喜欢这里的风景。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (客人 -> tamu)
    Exercise(
        id = "u39_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客人",
        targetPinyin = "kèrén",
        targetTranslation = "tamu",
        correctAnswer = "tamu",
        audioToSpeak = "客人",
        pictureOptions = listOf(
            PictureOption("u39_s1_p2_opt7_1", "tamu", "", R.drawable.ic_two_friends, true),
            PictureOption("u39_s1_p2_opt7_2", "turis", "", R.drawable.ic_tour_travel, false),
            PictureOption("u39_s1_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u39_s1_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (tamu -> kèrén)
    Exercise(
        id = "u39_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tamu",
        sentenceWithBlank = "客人 (________)",
        targetHanzi = "客人",
        targetPinyin = "kèrén",
        correctAnswer = "keren",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "客人"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Ibu menyambut tamu yang datang berkunjung.)
    Exercise(
        id = "u39_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu dengan hangat menyambut tamu yang datang.",
        targetHanzi = "妈妈 热情 招待 来访 的 客人 。",
        targetPinyin = "Māma rèqíng zhāodài láifǎng de kèrén .",
        wordChips = listOf("妈妈:māma", "热情:rèqíng", "招待:zhāodài", "来访:láifǎng", "的:de", "客人:kèrén", "。:."),
        correctAnswer = "妈妈,热情,招待,来访,的,客人,。",
        audioToSpeak = "妈妈热情招待来访的客人。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Turis & Tamu)
    Exercise(
        id = "u39_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s1_p2_m10_1", "游客", "yóukè", "turis"),
            MatchPairItem("u39_s1_p2_m10_2", "客人", "kèrén", "tamu"),
            MatchPairItem("u39_s1_p2_m3", "风景", "fēngjǐng", "pemandangan"),
            MatchPairItem("u39_s1_p2_m4", "热情", "rèqíng", "hangat")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Etiket Bertamu, Menjamu & Keramahan (做客, 请客, 欢迎, 礼物)
# =========================================================================
k2_p1_q4 = make_keys("zuoke")
k2_p1_q8 = make_keys("qingke")
k2_p2_q4 = make_keys("huanying")
k2_p2_q8 = make_keys("liwu")

check_tokens("周六 晚上 我 去 朋友 家 做客 。", "Zhōuliù wǎnshang wǒ qù péngyou jiā zuòkè .")
check_tokens("今天 考完 试 ， 我 来 请客 吃饭 。", "Jīntiān kǎowán shì , wǒ lái qǐngkè chīfàn .")
check_tokens("欢迎 你们 常 来 我们 家 做客 。", "Huānyíng nǐmen cháng lái wǒmen jiā zuòkè .")
check_tokens("欢迎 你们 常 来 我们 学校 参观 。", "Huānyíng nǐmen cháng lái wǒmen xuéxiào cānguān .")
check_tokens("欢迎 你们 常 来 我们 城市 旅游 。", "Huānyíng nǐmen cháng lái wǒmen chéngshì lǚyóu .")
check_tokens("周末 叔叔 请客 带 我们 吃 烤鸭 。", "Zhōumò shūshu qǐngkè dài wǒmen chī kǎoyā .")

check_tokens("热烈 欢迎 新 同学 来到 我们 班 。", "Rèliè huānyíng xīn tóngxué láidào wǒmen bān .")
check_tokens("这是 我 专程 带 回来 的 礼物 。", "Zhèshì wǒ zhuānchéng dài huílái de lǐwù .")
check_tokens("大家 鼓掌 热情 欢迎 新 老师 。", "Dàjiā gǔzhǎng rèqíng huānyíng xīn lǎoshī .")
check_tokens("大家 起立 礼貌 问候 老 校长 。", "Dàjiā qǐlì lǐmào wènhòu lǎo xiàozhǎng .")
check_tokens("大家 微笑 诚恳 欢迎 新 朋友 。", "Dàjiā wēixiào chéngkěn huānyíng xīn péngyou .")
check_tokens("我 为 妈妈 准备 了 生日 礼物 。", "Wǒ wèi māma zhǔnbèi le shēngrì lǐwù .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (做客 -> bertamu)
    Exercise(
        id = "u39_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "做客",
        targetPinyin = "zuòkè",
        targetTranslation = "bertamu",
        correctAnswer = "bertamu",
        audioToSpeak = "做客",
        pictureOptions = listOf(
            PictureOption("u39_s2_p1_opt1", "bertamu", "", R.drawable.ic_etq_welcome_door, true),
            PictureOption("u39_s2_p1_opt2", "mentraktir", "", R.drawable.ic_food_restaurant, false),
            PictureOption("u39_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u39_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Malam Minggu saya pergi bertamu ke rumah teman.)
    Exercise(
        id = "u39_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam Sabtu saya pergi bertamu ke rumah teman.",
        targetHanzi = "周六 晚上 我 去 朋友 家 做客 。",
        targetPinyin = "Zhōuliù wǎnshang wǒ qù péngyou jiā zuòkè .",
        wordChips = listOf("周六:Zhōuliù", "晚上:wǎnshang", "我:wǒ", "去:qù", "朋友:péngyou", "家:jiā", "做客:zuòkè", "。:."),
        correctAnswer = "周六,晚上,我,去,朋友,家,做客,。",
        audioToSpeak = "这个星期六晚上我打算去朋友家做客。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bertamu & Mentraktir)
    Exercise(
        id = "u39_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s2_p1_m1", "做客", "zuòkè", "bertamu"),
            MatchPairItem("u39_s2_p1_m2", "请客", "qǐngkè", "mentraktir"),
            MatchPairItem("u39_s2_p1_m3", "朋友", "péngyou", "teman"),
            MatchPairItem("u39_s2_p1_m4", "考试", "kǎoshì", "ujian")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (bertamu -> zuòkè)
    Exercise(
        id = "u39_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertamu",
        sentenceWithBlank = "做客 (________)",
        targetHanzi = "做客",
        targetPinyin = "zuòkè",
        correctAnswer = "zuoke",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "做客"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selesai ujian hari ini, saya yang mentraktir makan.",
        targetHanzi = "今天 考完 试 ， 我 来 请客 吃饭 。",
        targetPinyin = "Jīntiān kǎowán shì , wǒ lái qǐngkè chīfàn .",
        wordChips = listOf("今天:jīntiān", "考完:kǎowán", "试:shì", "，:,", "我:wǒ", "来:lái", "请客:qǐngkè", "吃饭:chīfàn", "。:."),
        correctAnswer = "今天,考完,试,，,我,来,请客,吃饭,。",
        illustrationRes = 0,
        audioToSpeak = "今天考完试，我来请客吃饭。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "欢迎 你们 常 来 我们 家 做客 。",
        targetPinyin = "Huānyíng nǐmen cháng lái wǒmen jiā zuòkè .",
        targetTranslation = "Selamat datang sering datang ke rumah kami bertamu.",
        correctAnswer = "Huānyíng nǐmen cháng lái wǒmen jiā zuòkè .\\n欢迎 你们 常 来 我们 家 做客 。",
        options = listOf(
            "Huānyíng nǐmen cháng lái wǒmen jiā zuòkè .\\n欢迎 你们 常 来 我们 家 做客 。",
            "Huānyíng nǐmen cháng lái wǒmen xuéxiào cānguān .\\n欢迎 你们 常 来 我们 学校 参观 。",
            "Huānyíng nǐmen cháng lái wǒmen chéngshì lǚyóu .\\n欢迎 你们 常 来 我们 城市 旅游 。"
        ),
        audioToSpeak = "欢迎你们常来我们家做客。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (请客 -> mentraktir)
    Exercise(
        id = "u39_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请客",
        targetPinyin = "qǐngkè",
        targetTranslation = "mentraktir",
        correctAnswer = "mentraktir",
        audioToSpeak = "请客",
        pictureOptions = listOf(
            PictureOption("u39_s2_p1_opt7_1", "mentraktir", "", R.drawable.ic_food_restaurant, true),
            PictureOption("u39_s2_p1_opt7_2", "bertamu", "", R.drawable.ic_etq_welcome_door, false),
            PictureOption("u39_s2_p1_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u39_s2_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mentraktir -> qǐngkè)
    Exercise(
        id = "u39_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mentraktir",
        sentenceWithBlank = "请客 (________)",
        targetHanzi = "请客",
        targetPinyin = "qǐngkè",
        correctAnswer = "qingke",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "请客"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Paman mentraktir kami makan bebek panggang.)
    Exercise(
        id = "u39_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan paman mentraktir kami makan bebek panggang.",
        targetHanzi = "周末 叔叔 请客 带 我们 吃 烤鸭 。",
        targetPinyin = "Zhōumò shūshu qǐngkè dài wǒmen chī kǎoyā .",
        wordChips = listOf("周末:zhōumò", "叔叔:shūshu", "请客:qǐngkè", "带:dài", "我们:wǒmen", "吃:chī", "烤鸭:kǎoyā", "。:."),
        correctAnswer = "周末,叔叔,请客,带,我们,吃,烤鸭,。",
        audioToSpeak = "周末叔叔请客带我们吃烤鸭。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bertamu & Traktir)
    Exercise(
        id = "u39_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s2_p1_m10_1", "做客", "zuòkè", "bertamu"),
            MatchPairItem("u39_s2_p1_m10_2", "请客", "qǐngkè", "mentraktir"),
            MatchPairItem("u39_s2_p1_m3", "烤鸭", "kǎoyā", "bebek panggang"),
            MatchPairItem("u39_s2_p1_m4", "经常", "jīngcháng", "sering")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (欢迎 -> menyambut)
    Exercise(
        id = "u39_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欢迎",
        targetPinyin = "huānyíng",
        targetTranslation = "menyambut",
        correctAnswer = "menyambut",
        audioToSpeak = "欢迎",
        pictureOptions = listOf(
            PictureOption("u39_s2_p2_opt1", "menyambut", "", R.drawable.ic_etq_welcome, true),
            PictureOption("u39_s2_p2_opt2", "kado", "", R.drawable.ic_etq_gift_giving, false),
            PictureOption("u39_s2_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u39_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Menyambut murid baru di kelas kami.)
    Exercise(
        id = "u39_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menyambut hangat murid baru datang ke kelas kami.",
        targetHanzi = "热烈 欢迎 新 同学 来到 我们 班 。",
        targetPinyin = "Rèliè huānyíng xīn tóngxué láidào wǒmen bān .",
        wordChips = listOf("热烈:rèliè", "欢迎:huānyíng", "新:xīn", "同学:tóngxué", "来到:láidào", "我们:wǒmen", "班:bān", "。:."),
        correctAnswer = "热烈,欢迎,新,同学,来到,我们,班,。",
        audioToSpeak = "热烈欢迎新同学们加入我们这个优秀的班集体。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menyambut & Hadiah)
    Exercise(
        id = "u39_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s2_p2_m1", "欢迎", "huānyíng", "menyambut"),
            MatchPairItem("u39_s2_p2_m2", "礼物", "lǐwù", "kado / hadiah"),
            MatchPairItem("u39_s2_p2_m3", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u39_s2_p2_m4", "生日", "shēngrì", "ulang tahun")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (menyambut -> huānyíng)
    Exercise(
        id = "u39_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyambut",
        sentenceWithBlank = "欢迎 (________)",
        targetHanzi = "欢迎",
        targetPinyin = "huānyíng",
        correctAnswer = "huanying",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "欢迎"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah hadiah yang saya bawa pulang.",
        targetHanzi = "这是 我 专程 带 回来 的 礼物 。",
        targetPinyin = "Zhèshì wǒ zhuānchéng dài huílái de lǐwù .",
        wordChips = listOf("这是:zhèshì", "我:wǒ", "专程:zhuānchéng", "带:dài", "回来:huílái", "的:de", "礼物:lǐwù", "。:."),
        correctAnswer = "这是,我,专程,带,回来,的,礼物,。",
        illustrationRes = 0,
        audioToSpeak = "这是我专门从云南带回来的特色伴手礼礼物。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 鼓掌 热情 欢迎 新 老师 。",
        targetPinyin = "Dàjiā gǔzhǎng rèqíng huānyíng xīn lǎoshī .",
        targetTranslation = "Semua bertepuk tangan menyambut guru baru.",
        correctAnswer = "Dàjiā gǔzhǎng rèqíng huānyíng xīn lǎoshī .\\n大家 鼓掌 热情 欢迎 新 老师 。",
        options = listOf(
            "Dàjiā gǔzhǎng rèqíng huānyíng xīn lǎoshī .\\n大家 鼓掌 热情 欢迎 新 老师 。",
            "Dàjiā qǐlì lǐmào wènhòu lǎo xiàozhǎng .\\n大家 起立 礼貌 问候 老 校长 。",
            "Dàjiā wēixiào chéngkěn huānyíng xīn péngyou .\\n大家 微笑 诚恳 欢迎 新 朋友 。"
        ),
        audioToSpeak = "大家鼓掌热情欢迎新老师。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (礼物 -> kado / hadiah)
    Exercise(
        id = "u39_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "礼物",
        targetPinyin = "lǐwù",
        targetTranslation = "kado / hadiah",
        correctAnswer = "kado / hadiah",
        audioToSpeak = "礼物",
        pictureOptions = listOf(
            PictureOption("u39_s2_p2_opt7_1", "kado / hadiah", "", R.drawable.ic_etq_gift_giving, true),
            PictureOption("u39_s2_p2_opt7_2", "menyambut", "", R.drawable.ic_etq_welcome, false),
            PictureOption("u39_s2_p2_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u39_s2_p2_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (hadiah -> lǐwù)
    Exercise(
        id = "u39_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kado / hadiah",
        sentenceWithBlank = "礼物 (________)",
        targetHanzi = "礼物",
        targetPinyin = "lǐwù",
        correctAnswer = "liwu",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "礼物"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Saya menyiapkan hadiah ulang tahun untuk ibu.)
    Exercise(
        id = "u39_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menyiapkan kado ulang tahun untuk ibu.",
        targetHanzi = "我 为 妈妈 准备 了 生日 礼物 。",
        targetPinyin = "Wǒ wèi māma zhǔnbèi le shēngrì lǐwù .",
        wordChips = listOf("我:wǒ", "为:wèi", "妈妈:māma", "准备:zhǔnbèi", "了:le", "生日:shēngrì", "礼物:lǐwù", "。:."),
        correctAnswer = "我,为,妈妈,准备,了,生日,礼物,。",
        audioToSpeak = "我为妈妈准备了生日礼物。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menyambut & Hadiah)
    Exercise(
        id = "u39_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s2_p2_m10_1", "欢迎", "huānyíng", "menyambut"),
            MatchPairItem("u39_s2_p2_m10_2", "礼物", "lǐwù", "kado"),
            MatchPairItem("u39_s2_p2_m3", "准备", "zhǔnbèi", "menyiapkan"),
            MatchPairItem("u39_s2_p2_m4", "热烈", "rèliè", "meriah")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Seni Fotografi & Dokumentasi Visual (照, 照相, 照片, 相机)
# =========================================================================
k3_p1_q4 = make_keys("zhao")
k3_p1_q8 = make_keys("zhaoxiang")
k3_p2_q4 = make_keys("zhaopian")
k3_p2_q8 = make_keys("xiangji")

check_tokens("大家 靠 近 点 ， 我 照 张 合影 。", "Dàjiā kào jìn diǎn , wǒ zhào zhāng héyǐng .")
check_tokens("站 在 长城 上 大家 停下 照相 。", "Zhàn zài Chángchéng shang dàjiā tíngxià zhàoxiàng .")
check_tokens("这里的 风景 很 美 ， 我们 照相 吧 。", "Zhèlǐde fēngjǐng hěn měi , wǒmen zhàoxiàng ba .")
check_tokens("那里的 建筑 很 奇 ， 我们 摄影 吧 。", "Nàlǐde jiànzhù hěn qí , wǒmen shèyǐng ba .")
check_tokens("这里的 湖水 很 清 ， 我们 留影 吧 。", "Zhèlǐde húshuǐ hěn qīng , wǒmen liúyǐng ba .")
check_tokens("小 妹妹 喜欢 在 花园 前 照相 。", "Xiǎo mèimei xǐhuan zài huāyuán qián zhàoxiàng .")

check_tokens("相册 里 保存 很多 童年 的 照片 。", "Xiàngcè lǐ bǎocún hěnduō tóngnián de zhàopiàn .")
check_tokens("他 用 相机 记录 旅途 的 风景 。", "Tā yòng xiàngjī jìlù lǚtú de fēngjǐng .")
check_tokens("这 台 相机 拍 的 照片 非常 清楚 。", "Zhè tái xiàngjī pāi de zhàopiàn fēicháng qīngchu .")
check_tokens("那 部 手机 录 的 视频 非常 逼真 。", "Nà bù shǒujī lù de shìpín fēicháng bīzhēn .")
check_tokens("这 台 机器 印 的 画册 非常 精美 。", "Zhè tái jīqì yìn de huàcè fēicháng jīngměi .")
check_tokens("爸爸 买 的 新 相机 拍照 很 棒 。", "Bàba mǎi de xīn xiàngjī pāizhào hěn bàng .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (照 -> memotret)
    Exercise(
        id = "u39_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "照",
        targetPinyin = "zhào",
        targetTranslation = "memotret",
        correctAnswer = "memotret",
        audioToSpeak = "照",
        pictureOptions = listOf(
            PictureOption("u39_s3_p1_opt1", "memotret", "", R.drawable.ic_digi_camera_photo, true),
            PictureOption("u39_s3_p1_opt2", "kado", "", R.drawable.ic_etq_gift_giving, false),
            PictureOption("u39_s3_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u39_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Ayo mendekat, saya motret foto bersama.)
    Exercise(
        id = "u39_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayo merapat sedikit, saya potretkan foto bersama.",
        targetHanzi = "大家 靠 近 点 ， 我 照 张 合影 。",
        targetPinyin = "Dàjiā kào jìn diǎn , wǒ zhào zhāng héyǐng .",
        wordChips = listOf("大家:dàjiā", "靠:kào", "近:jìn", "点:diǎn", "，:,", "我:wǒ", "照:zhào", "张:zhāng", "合影:héyǐng", "。:."),
        correctAnswer = "大家,靠,近,点,，,我,照,张,合影,。",
        audioToSpeak = "来，大家靠近一点儿，我给你们照一张合影。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Memotret & Berfoto)
    Exercise(
        id = "u39_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s3_p1_m1", "照", "zhào", "memotret"),
            MatchPairItem("u39_s3_p1_m2", "照相", "zhàoxiàng", "berfoto"),
            MatchPairItem("u39_s3_p1_m3", "长城", "Chángchéng", "Tembok Besar"),
            MatchPairItem("u39_s3_p1_m4", "风景", "fēngjǐng", "pemandangan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (memotret -> zhào)
    Exercise(
        id = "u39_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memotret",
        sentenceWithBlank = "照 (________)",
        targetHanzi = "照",
        targetPinyin = "zhào",
        correctAnswer = "zhao",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "照"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berdiri di Tembok Besar semua orang berhenti berfoto.",
        targetHanzi = "站 在 长城 上 大家 停下 照相 。",
        targetPinyin = "Zhàn zài Chángchéng shang dàjiā tíngxià zhàoxiàng .",
        wordChips = listOf("站:zhàn", "在:zài", "长城:Chángchéng", "上:shang", "大家:dàjiā", "停下:tíngxià", "照相:zhàoxiàng", "。:."),
        correctAnswer = "站,在,长城,上,大家,停下,照相,。",
        illustrationRes = 0,
        audioToSpeak = "站在长城上大家都忍不住停下来拍照照相。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里的 风景 很 美 ， 我们 照相 吧 。",
        targetPinyin = "Zhèlǐde fēngjǐng hěn měi , wǒmen zhàoxiàng ba .",
        targetTranslation = "Pemandangan di sini sangat indah, mari kita berfoto.",
        correctAnswer = "Zhèlǐde fēngjǐng hěn měi , wǒmen zhàoxiàng ba .\\n这里的 风景 很 美 ， 我们 照相 吧 。",
        options = listOf(
            "Zhèlǐde fēngjǐng hěn měi , wǒmen zhàoxiàng ba .\\n这里的 风景 很 美 ， 我们 照相 吧 。",
            "Nàlǐde jiànzhù hěn qí , wǒmen shèyǐng ba .\\n那里的 建筑 很 奇 ， 我们 摄影 吧 。",
            "Zhèlǐde húshuǐ hěn qīng , wǒmen liúyǐng ba .\\n这里的 湖水 很 清 ， 我们 留影 吧 。"
        ),
        audioToSpeak = "这里的风景很美，我们照相吧。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (照相 -> berfoto)
    Exercise(
        id = "u39_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "照相",
        targetPinyin = "zhàoxiàng",
        targetTranslation = "berfoto",
        correctAnswer = "berfoto",
        audioToSpeak = "照相",
        pictureOptions = listOf(
            PictureOption("u39_s3_p1_opt7_1", "berfoto", "", R.drawable.ic_digi_camera_photo, true),
            PictureOption("u39_s3_p1_opt7_2", "turis", "", R.drawable.ic_tour_travel, false),
            PictureOption("u39_s3_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u39_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (berfoto -> zhàoxiàng)
    Exercise(
        id = "u39_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berfoto",
        sentenceWithBlank = "照相 (________)",
        targetHanzi = "照相",
        targetPinyin = "zhàoxiàng",
        correctAnswer = "zhaoxiang",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "照相"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Adik suka berfoto di depan taman bunga.)
    Exercise(
        id = "u39_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuan suka berfoto di depan taman bunga.",
        targetHanzi = "小 妹妹 喜欢 在 花园 前 照相 。",
        targetPinyin = "Xiǎo mèimei xǐhuan zài huāyuán qián zhàoxiàng .",
        wordChips = listOf("小:xiǎo", "妹妹:mèimei", "喜欢:xǐhuan", "在:zài", "花园:huāyuán", "前:qián", "照相:zhàoxiàng", "。:."),
        correctAnswer = "小,妹妹,喜欢,在,花园,前,照相,。",
        audioToSpeak = "小妹妹喜欢在花园前照相。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Memotret & Berfoto)
    Exercise(
        id = "u39_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s3_p1_m10_1", "照", "zhào", "memotret"),
            MatchPairItem("u39_s3_p1_m10_2", "照相", "zhàoxiàng", "berfoto"),
            MatchPairItem("u39_s3_p1_m3", "合影", "héyǐng", "foto bersama"),
            MatchPairItem("u39_s3_p1_m4", "停下", "tíngxià", "berhenti")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (照片 -> foto potret)
    Exercise(
        id = "u39_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "照片",
        targetPinyin = "zhàopiàn",
        targetTranslation = "foto",
        correctAnswer = "foto",
        audioToSpeak = "照片",
        pictureOptions = listOf(
            PictureOption("u39_s3_p2_opt1", "foto", "", R.drawable.ic_digi_camera_photo, true),
            PictureOption("u39_s3_p2_opt2", "hotel", "", R.drawable.ic_tour_hotel, false),
            PictureOption("u39_s3_p2_opt3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u39_s3_p2_opt4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Di album tersimpan banyak foto masa kecil.)
    Exercise(
        id = "u39_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di album tersimpan banyak foto masa kecil.",
        targetHanzi = "相册 里 保存 很多 童年 的 照片 。",
        targetPinyin = "Xiàngcè lǐ bǎocún hěnduō tóngnián de zhàopiàn .",
        wordChips = listOf("相册:xiàngcè", "里:lǐ", "保存:bǎocún", "很多:hěnduō", "童年:tóngnián", "的:de", "照片:zhàopiàn", "。:."),
        correctAnswer = "相册,里,保存,很多,童年,的,照片,。",
        audioToSpeak = "这本相册里保存着许多童年时代的珍贵照片。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Foto & Kamera)
    Exercise(
        id = "u39_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s3_p2_m1", "照片", "zhàopiàn", "foto potret"),
            MatchPairItem("u39_s3_p2_m2", "相机", "xiàngjī", "kamera"),
            MatchPairItem("u39_s3_p2_m3", "数码", "shùmǎ", "digital"),
            MatchPairItem("u39_s3_p2_m4", "相册", "xiàngcè", "album foto")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (foto -> zhàopiàn)
    Exercise(
        id = "u39_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "foto",
        sentenceWithBlank = "照片 (________)",
        targetHanzi = "照片",
        targetPinyin = "zhàopiàn",
        correctAnswer = "zhaopian",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "照片"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memakai kamera merekam pemandangan perjalanan.",
        targetHanzi = "他 用 相机 记录 旅途 的 风景 。",
        targetPinyin = "Tā yòng xiàngjī jìlù lǚtú de fēngjǐng .",
        wordChips = listOf("他:tā", "用:yòng", "相机:xiàngjī", "记录:jìlù", "旅途:lǚtú", "的:de", "风景:fēngjǐng", "。:."),
        correctAnswer = "他,用,相机,记录,旅途,的,风景,。",
        illustrationRes = 0,
        audioToSpeak = "他用专业数码相机记录下了旅途中的美丽风景。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 台 相机 拍 的 照片 非常 清楚 。",
        targetPinyin = "Zhè tái xiàngjī pāi de zhàopiàn fēicháng qīngchu .",
        targetTranslation = "Foto jepretan kamera ini sangat jernih.",
        correctAnswer = "Zhè tái xiàngjī pāi de zhàopiàn fēicháng qīngchu .\\n这 台 相机 拍 的 照片 非常 清楚 。",
        options = listOf(
            "Zhè tái xiàngjī pāi de zhàopiàn fēicháng qīngchu .\\n这 台 相机 拍 的 照片 非常 清楚 。",
            "Nà bù shǒujī lù de shìpín fēicháng bīzhēn .\\n那 部 手机 录 的 视频 非常 逼真 。",
            "Zhè tái jīqì yìn de huàcè fēicháng jīngměi .\\n这 台 机器 印 的 画册 非常 精美 。"
        ),
        audioToSpeak = "这台相机拍的照片非常清楚。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (相机 -> kamera)
    Exercise(
        id = "u39_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相机",
        targetPinyin = "xiàngjī",
        targetTranslation = "kamera",
        correctAnswer = "kamera",
        audioToSpeak = "相机",
        pictureOptions = listOf(
            PictureOption("u39_s3_p2_opt7_1", "kamera", "", R.drawable.ic_digi_camera_photo, true),
            PictureOption("u39_s3_p2_opt7_2", "paspor", "", R.drawable.ic_tour_passport_abroad, false),
            PictureOption("u39_s3_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u39_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kamera -> xiàngjī)
    Exercise(
        id = "u39_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamera",
        sentenceWithBlank = "相机 (________)",
        targetHanzi = "相机",
        targetPinyin = "xiàngjī",
        correctAnswer = "xiangji",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "相机"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kamera baru ayah jepretannya mantap.)
    Exercise(
        id = "u39_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamera baru yang dibeli ayah jepretannya mantap.",
        targetHanzi = "爸爸 买 的 新 相机 拍照 很 棒 。",
        targetPinyin = "Bàba mǎi de xīn xiàngjī pāizhào hěn bàng .",
        wordChips = listOf("爸爸:bàba", "买:mǎi", "的:de", "新:xīn", "相机:xiàngjī", "拍照:pāizhào", "很:hěn", "棒:bàng", "。:."),
        correctAnswer = "爸爸,买,的,新,相机,拍照,很,棒,。",
        audioToSpeak = "爸爸买的新相机拍照很棒。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Foto & Kamera)
    Exercise(
        id = "u39_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s3_p2_m10_1", "照片", "zhàopiàn", "foto"),
            MatchPairItem("u39_s3_p2_m10_2", "相机", "xiàngjī", "kamera"),
            MatchPairItem("u39_s3_p2_m3", "记录", "jìlù", "merekam"),
            MatchPairItem("u39_s3_p2_m4", "旅途", "lǚtú", "perjalanan")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Mengambil Gambar, Negara & Destinasi Global (拍照, 国家, 世界, 外地)
# =========================================================================
k4_p1_q4 = make_keys("paizhao")
k4_p1_q8 = make_keys("guojia")
k4_p2_q4 = make_keys("shijie")
k4_p2_q8 = make_keys("waidi")

check_tokens("很多 人 停 下来 在 树 下 拍照 。", "Hěnduō rén tíng xiàlái zài shù xià pāizhào .")
check_tokens("不同 国家 有 各自 特色 的 文化 习俗 。", "Bùtóng guójiā yǒu gèzì tèsè de wénhuà xísú .")
check_tokens("请问 我 能 和 您 一起 拍照 吗 ？", "Qǐngwèn wǒ néng hé nín yìqǐ pāizhào ma ?")
check_tokens("请问 我 能 和 你们 一起 合影 吗 ？", "Qǐngwèn wǒ néng hé nǐmen yìqǐ héyǐng ma ?")
check_tokens("请问 我 能 和 他们 一起 交流 吗 ？", "Qǐngwèn wǒ néng hé tāmen yìqǐ jiāoliú ma ?")
check_tokens("他 去 过 世界 上 很多 国家 旅游 。", "Tā qù guo shìjiè shang hěnduō guójiā lǚyóu .")

check_tokens("年轻人 要 出去 看看 精彩 的 世界 。", "Niánqīngrén yào chūqù kànkan jīngcǎi de shìjiè .")
check_tokens("他 从 外地 出差 带 回来 了 特产 。", "Tā cóng wàidì chūchāi dài huílái le tèchǎn .")
check_tokens("很多 朋友 从 外地 来到 这里 学习 。", "Hěnduō péngyou cóng wàidì láidào zhèlǐ xuéxí .")
check_tokens("很多 同学 从 远方 来到 这里 念书 。", "Hěnduō tóngxué cóng yuǎnfāng láidào zhèlǐ niànshū .")
check_tokens("很多 游客 从 外省 来到 这里 游玩 。", "Hěnduō yóukè cóng wàishěng láidào zhèlǐ yóuwán .")
check_tokens("全 世界 都 有 人 在 学习 汉语 。", "Quán shìjiè dōu yǒu rén zài xuéxí Hànyǔ .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (拍照 -> memotret)
    Exercise(
        id = "u39_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拍照",
        targetPinyin = "pāizhào",
        targetTranslation = "memotret",
        correctAnswer = "memotret",
        audioToSpeak = "拍照",
        pictureOptions = listOf(
            PictureOption("u39_s4_p1_opt1", "memotret", "", R.drawable.ic_digi_camera_photo, true),
            PictureOption("u39_s4_p1_opt2", "turis", "", R.drawable.ic_tour_travel, false),
            PictureOption("u39_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u39_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Banyak orang berhenti berfoto di bawah pohon.)
    Exercise(
        id = "u39_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak orang berhenti memotret di bawah pohon.",
        targetHanzi = "很多 人 停 下来 在 树 下 拍照 。",
        targetPinyin = "Hěnduō rén tíng xiàlái zài shù xià pāizhào .",
        wordChips = listOf("很多:hěnduō", "人:rén", "停:tíng", "下来:xiàlái", "在:zài", "树:shù", "下:xià", "拍照:pāizhào", "。:."),
        correctAnswer = "很多,人,停,下来,在,树,下,拍照,。",
        audioToSpeak = "很多人停下来在树下拍照。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Memotret & Negara)
    Exercise(
        id = "u39_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s4_p1_m1", "拍照", "pāizhào", "mengambil foto"),
            MatchPairItem("u39_s4_p1_m2", "国家", "guójiā", "negara"),
            MatchPairItem("u39_s4_p1_m3", "文化", "wénhuà", "kebudayaan"),
            MatchPairItem("u39_s4_p1_m4", "习俗", "xísú", "adat istiadat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (memotret -> pāizhào)
    Exercise(
        id = "u39_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengambil foto",
        sentenceWithBlank = "拍照 (________)",
        targetHanzi = "拍照",
        targetPinyin = "pāizhào",
        correctAnswer = "paizhao",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "拍照"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Negara berbeda memiliki ciri budaya dan adat istiadat.",
        targetHanzi = "不同 国家 有 各自 特色 的 文化 习俗 。",
        targetPinyin = "Bùtóng guójiā yǒu gèzì tèsè de wénhuà xísú .",
        wordChips = listOf("不同:bùtóng", "国家:guójiā", "有:yǒu", "各自:gèzì", "特色:tèsè", "的:de", "文化:wénhuà", "习俗:xísú", "。:."),
        correctAnswer = "不同,国家,有,各自,特色,的,文化,习俗,。",
        illustrationRes = 0,
        audioToSpeak = "不同国家有着各自特色的传统文化习俗。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 我 能 和 您 一起 拍照 吗 ？",
        targetPinyin = "Qǐngwèn wǒ néng hé nín yìqǐ pāizhào ma ?",
        targetTranslation = "Bolehkah saya berfoto bersama Anda?",
        correctAnswer = "Qǐngwèn wǒ néng hé nín yìqǐ pāizhào ma ?\\n请问 我 能 和 您 一起 拍照 吗 ？",
        options = listOf(
            "Qǐngwèn wǒ néng hé nín yìqǐ pāizhào ma ?\\n请问 我 能 和 您 一起 拍照 吗 ？",
            "Qǐngwèn wǒ néng hé nǐmen yìqǐ héyǐng ma ?\\n请问 我 能 和 你们 一起 合影 吗 ？",
            "Qǐngwèn wǒ néng hé tāmen yìqǐ jiāoliú ma ?\\n请问 我 能 和 他们 一起 交流 吗 ？"
        ),
        audioToSpeak = "请问我能和您一起拍照吗？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (国家 -> negara)
    Exercise(
        id = "u39_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国家",
        targetPinyin = "guójiā",
        targetTranslation = "negara",
        correctAnswer = "negara",
        audioToSpeak = "国家",
        pictureOptions = listOf(
            PictureOption("u39_s4_p1_opt7_1", "negara", "", R.drawable.ic_tour_travel, true),
            PictureOption("u39_s4_p1_opt7_2", "paspor", "", R.drawable.ic_tour_passport_abroad, false),
            PictureOption("u39_s4_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u39_s4_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (negara -> guójiā)
    Exercise(
        id = "u39_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "negara",
        sentenceWithBlank = "国家 (________)",
        targetHanzi = "国家",
        targetPinyin = "guójiā",
        correctAnswer = "guojia",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "国家"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia pernah ke banyak negara di dunia.)
    Exercise(
        id = "u39_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia pernah pergi ke banyak negara di dunia berwisata.",
        targetHanzi = "他 去 过 世界 上 很多 国家 旅游 。",
        targetPinyin = "Tā qù guo shìjiè shang hěnduō guójiā lǚyóu .",
        wordChips = listOf("他:tā", "去:qù", "过:guo", "世界:shìjiè", "上:shang", "很多:hěnduō", "国家:guójiā", "旅游:lǚyóu", "。:."),
        correctAnswer = "他,去,过,世界,上,很多,国家,旅游,。",
        audioToSpeak = "他去过世界上很多国家旅游。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Foto & Negara)
    Exercise(
        id = "u39_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s4_p1_m10_1", "拍照", "pāizhào", "memotret"),
            MatchPairItem("u39_s4_p1_m10_2", "国家", "guójiā", "negara"),
            MatchPairItem("u39_s4_p1_m3", "特色", "tèsè", "keunikan khas"),
            MatchPairItem("u39_s4_p1_m4", "世界", "shìjiè", "dunia")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (世界 -> dunia)
    Exercise(
        id = "u39_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "世界",
        targetPinyin = "shìjiè",
        targetTranslation = "dunia",
        correctAnswer = "dunia",
        audioToSpeak = "世界",
        pictureOptions = listOf(
            PictureOption("u39_s4_p2_opt1", "dunia", "", R.drawable.ic_tour_travel, true),
            PictureOption("u39_s4_p2_opt2", "hotel", "", R.drawable.ic_tour_hotel, false),
            PictureOption("u39_s4_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u39_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kaum muda perlu melihat indahnya dunia.)
    Exercise(
        id = "u39_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kaum muda harus pergi keluar melihat indahnya dunia.",
        targetHanzi = "年轻人 要 出去 看看 精彩 的 世界 。",
        targetPinyin = "Niánqīngrén yào chūqù kànkan jīngcǎi de shìjiè .",
        wordChips = listOf("年轻人:niánqīngrén", "要:yào", "出去:chūqù", "看看:kànkan", "精彩:jīngcǎi", "的:de", "世界:shìjiè", "。:."),
        correctAnswer = "年轻人,要,出去,看看,精彩,的,世界,。",
        audioToSpeak = "年轻人应该多出去走走，看看外面精彩的大千世界。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Dunia & Luar Kota)
    Exercise(
        id = "u39_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s4_p2_m1", "世界", "shìjiè", "dunia"),
            MatchPairItem("u39_s4_p2_m2", "外地", "wàidì", "luar kota"),
            MatchPairItem("u39_s4_p2_m3", "出差", "chūchāi", "dinas luar"),
            MatchPairItem("u39_s4_p2_m4", "特产", "tèchǎn", "oleh-oleh khas")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (dunia -> shìjiè)
    Exercise(
        id = "u39_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dunia",
        sentenceWithBlank = "世界 (________)",
        targetHanzi = "世界",
        targetPinyin = "shìjiè",
        correctAnswer = "shijie",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "世界"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia dinas luar kota membawa pulang oleh-oleh.",
        targetHanzi = "他 从 外地 出差 带 回来 了 特产 。",
        targetPinyin = "Tā cóng wàidì chūchāi dài huílái le tèchǎn .",
        wordChips = listOf("他:tā", "从:cóng", "外地:wàidì", "出差:chūchāi", "带:dài", "回来:huílái", "了:le", "特产:tèchǎn", "。:."),
        correctAnswer = "他,从,外地,出差,带,回来,了,特产,。",
        illustrationRes = 0,
        audioToSpeak = "他刚从外地出差回来，带了不少当地特产。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "很多 朋友 从 外地 来到 这里 学习 。",
        targetPinyin = "Hěnduō péngyou cóng wàidì láidào zhèlǐ xuéxí .",
        targetTranslation = "Banyak teman dari luar kota datang ke sini belajar.",
        correctAnswer = "Hěnduō péngyou cóng wàidì láidào zhèlǐ xuéxí .\\n很多 朋友 从 外地 来到 这里 学习 。",
        options = listOf(
            "Hěnduō péngyou cóng wàidì láidào zhèlǐ xuéxí .\\n很多 朋友 从 外地 来到 这里 学习 。",
            "Hěnduō tóngxué cóng yuǎnfāng láidào zhèlǐ niànshū .\\n很多 同学 从 远方 来到 这里 念书 。",
            "Hěnduō yóukè cóng wàishěng láidào zhèlǐ yóuwán .\\n很多 游客 从 外省 来到 这里 游玩 。"
        ),
        audioToSpeak = "很多朋友从外地来到这里学习。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (外地 -> luar kota)
    Exercise(
        id = "u39_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外地",
        targetPinyin = "wàidì",
        targetTranslation = "luar kota",
        correctAnswer = "luar kota",
        audioToSpeak = "外地",
        pictureOptions = listOf(
            PictureOption("u39_s4_p2_opt7_1", "luar kota", "", R.drawable.ic_tour_airplane_fly, true),
            PictureOption("u39_s4_p2_opt7_2", "mobil", "", R.drawable.ic_trans_car, false),
            PictureOption("u39_s4_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u39_s4_p2_opt7_4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (luar kota -> wàidì)
    Exercise(
        id = "u39_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luar kota",
        sentenceWithBlank = "外地 (________)",
        targetHanzi = "外地",
        targetPinyin = "wàidì",
        correctAnswer = "waidi",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "外地"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Seluruh dunia ada orang belajar bahasa Mandarin.)
    Exercise(
        id = "u39_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di seluruh dunia ada orang yang belajar bahasa Mandarin.",
        targetHanzi = "全 世界 都 有 人 在 学习 汉语 。",
        targetPinyin = "Quán shìjiè dōu yǒu rén zài xuéxí Hànyǔ .",
        wordChips = listOf("全:quán", "世界:shìjiè", "都:dōu", "有:yǒu", "人:rén", "在:zài", "学习:xuéxí", "汉语:Hànyǔ", "。:."),
        correctAnswer = "全,世界,都,有,人,在,学习,汉语,。",
        audioToSpeak = "全世界都有人在学习汉语。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Dunia & Luar Kota)
    Exercise(
        id = "u39_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s4_p2_m10_1", "世界", "shìjiè", "dunia"),
            MatchPairItem("u39_s4_p2_m10_2", "外地", "wàidì", "luar kota"),
            MatchPairItem("u39_s4_p2_m3", "精彩", "jīngcǎi", "luar biasa"),
            MatchPairItem("u39_s4_p2_m4", "学习", "xuéxí", "belajar")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Masa Liburan, Perayaan Tradisi & Evaluasi Bab 39 (假期, 放假, 过节, 节日)
# =========================================================================
k5_p1_q4 = make_keys("jiaqi")
k5_p1_q8 = make_keys("fangjia")
k5_p2_q4 = make_keys("guojie")
k5_p2_q8 = make_keys("jieri")

check_tokens("趁 着 难得 假期 ， 全家 去 旅游 。", "Chèn zhe nándé jiàqī , quánjiā qù lǚyóu .")
check_tokens("下 个 星期五 学校 开始 正式 放假 。", "Xià gè xīngqīwǔ xuéxiào kāishǐ zhèngshì fàngjià .")
check_tokens("这个 暑假 假期 我 打算 去 公司 实习 。", "Zhège shǔjià jiàqī wǒ dǎsuàn qù gōngsī shíxí .")
check_tokens("这个 寒假 假期 他 打算 去 农村 探亲 。", "Zhège hánjià jiàqī tā dǎsuàn qù nóngcūn tànqīn .")
check_tokens("这个 国庆 假期 我们 打算 去 森林 露营 。", "Zhège guóqìng jiàqī wǒmen dǎsuàn qù sēnlín lùyíng .")
check_tokens("放假 之后 ， 咱们 一起 去 海边 玩 。", "Fàngjià zhīhòu , zánmen yìqǐ qù hǎibiān wán .")

check_tokens("过节 时 一家 人 团聚 最 幸福 。", "Guòjié shí yìjiā rén tuánjù zuì xìngfú .")
check_tokens("中秋节 是 中国 非常 重要 的 传统 节日 。", "Zhōngqiūjié shì Zhōngguó fēicháng zhòngyào de chuántǒng jiérì .")
check_tokens("每 逢 过节 家里 到处 充满 欢笑 。", "Měi féng guòjié jiālǐ dàochù chōngmǎn huānxiào .")
check_tokens("每 逢 佳节 街上 到处 挂满 彩灯 。", "Měi féng jiājié jiēshang dàochù guàmǎn cǎidēng .")
check_tokens("每 逢 新年 院里 到处 贴满 春联 。", "Měi féng xīnnián yuànlǐ dàochù tiēmǎn chūnlián .")
check_tokens("春节 是 中国 最 热闹 的 盛大 节日 。", "Chūnjié shì Zhōngguó zuì rènao de shèngdà jiérì .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (假期 -> masa liburan)
    Exercise(
        id = "u39_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假期",
        targetPinyin = "jiàqī",
        targetTranslation = "masa liburan",
        correctAnswer = "masa liburan",
        audioToSpeak = "假期",
        pictureOptions = listOf(
            PictureOption("u39_s5_p1_opt1", "masa liburan", "", R.drawable.ic_tour_travel, true),
            PictureOption("u39_s5_p1_opt2", "hotel", "", R.drawable.ic_tour_hotel, false),
            PictureOption("u39_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u39_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Memanfaatkan liburan sekeluarga berwisata.)
    Exercise(
        id = "u39_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memanfaatkan masa liburan yang berharga, sekeluarga pergi wisata.",
        targetHanzi = "趁 着 难得 假期 ， 全家 去 旅游 。",
        targetPinyin = "Chèn zhe nándé jiàqī , quánjiā qù lǚyóu .",
        wordChips = listOf("趁:chèn", "着:zhe", "难得:nándé", "假期:jiàqī", "，:,", "全家:quánjiā", "去:qù", "旅游:lǚyóu", "。:."),
        correctAnswer = "趁,着,难得,假期,，,全家,去,旅游,。",
        audioToSpeak = "趁着难得的国庆节长假期，我们全家决定去自驾游。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Masa Libur & Mulai Libur)
    Exercise(
        id = "u39_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s5_p1_m1", "假期", "jiàqī", "masa liburan"),
            MatchPairItem("u39_s5_p1_m2", "放假", "fàngjià", "mulai libur"),
            MatchPairItem("u39_s5_p1_m3", "寒假", "hánjià", "libur musim dingin"),
            MatchPairItem("u39_s5_p1_m4", "学校", "xuéxiào", "sekolah")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (liburan -> jiàqī)
    Exercise(
        id = "u39_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa liburan",
        sentenceWithBlank = "假期 (________)",
        targetHanzi = "假期",
        targetPinyin = "jiàqī",
        correctAnswer = "jiaqi",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "假期"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jumat depan sekolah secara resmi mulai libur.",
        targetHanzi = "下 个 星期五 学校 开始 正式 放假 。",
        targetPinyin = "Xià gè xīngqīwǔ xuéxiào kāishǐ zhèngshì fàngjià .",
        wordChips = listOf("下:xià", "个:gè", "星期五:xīngqīwǔ", "学校:xuéxiào", "开始:kāishǐ", "正式:zhèngshì", "放假:fàngjià", "。:."),
        correctAnswer = "下,个,星期五,学校,开始,正式,放假,。",
        illustrationRes = 0,
        audioToSpeak = "下个星期五学校开始正式放寒假。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 暑假 假期 我 打算 去 公司 实习 。",
        targetPinyin = "Zhège shǔjià jiàqī wǒ dǎsuàn qù gōngsī shíxí .",
        targetTranslation = "Liburan musim panas ini saya berencana magang di kantor.",
        correctAnswer = "Zhège shǔjià jiàqī wǒ dǎsuàn qù gōngsī shíxí .\\n这个 暑假 假期 我 打算 去 公司 实习 。",
        options = listOf(
            "Zhège shǔjià jiàqī wǒ dǎsuàn qù gōngsī shíxí .\\n这个 暑假 假期 我 打算 去 公司 实习 。",
            "Zhège hánjià jiàqī tā dǎsuàn qù nóngcūn tànqīn .\\n这个 寒假 假期 他 打算 去 农村 探亲 。",
            "Zhège guóqìng jiàqī wǒmen dǎsuàn qù sēnlín lùyíng .\\n这个 国庆 假期 我们 打算 去 森林 露营 。"
        ),
        audioToSpeak = "这个暑假假期我打算去公司实习。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (放假 -> libur / cuti)
    Exercise(
        id = "u39_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放假",
        targetPinyin = "fàngjià",
        targetTranslation = "libur / cuti",
        correctAnswer = "libur / cuti",
        audioToSpeak = "放假",
        pictureOptions = listOf(
            PictureOption("u39_s5_p1_opt7_1", "libur / cuti", "", R.drawable.ic_tour_travel, true),
            PictureOption("u39_s5_p1_opt7_2", "stasiun", "", R.drawable.ic_trans_train_station, false),
            PictureOption("u39_s5_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u39_s5_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (libur -> fàngjià)
    Exercise(
        id = "u39_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "libur / cuti",
        sentenceWithBlank = "放假 (________)",
        targetHanzi = "放假",
        targetPinyin = "fàngjià",
        correctAnswer = "fangjia",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "放假"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Setelah libur, kita bersama pergi ke pantai.)
    Exercise(
        id = "u39_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah libur, kita bersama pergi main ke pantai.",
        targetHanzi = "放假 之后 ， 咱们 一起 去 海边 玩 。",
        targetPinyin = "Fàngjià zhīhòu , zánmen yìqǐ qù hǎibiān wán .",
        wordChips = listOf("放假:fàngjià", "之后:zhīhòu", "，:,", "咱们:zánmen", "一起:yìqǐ", "去:qù", "海边:hǎibiān", "玩:wán", "。:."),
        correctAnswer = "放假,之后,，,咱们,一起,去,海边,玩,。",
        audioToSpeak = "放假之后，咱们一起去海边玩。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Liburan & Mulai Libur)
    Exercise(
        id = "u39_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s5_p1_m10_1", "假期", "jiàqī", "masa liburan"),
            MatchPairItem("u39_s5_p1_m10_2", "放假", "fàngjià", "libur"),
            MatchPairItem("u39_s5_p1_m3", "正式", "zhèngshì", "resmi"),
            MatchPairItem("u39_s5_p1_m4", "海边", "hǎibiān", "tepi laut")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (节日 -> hari raya / festival)
    Exercise(
        id = "u39_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节日",
        targetPinyin = "jiérì",
        targetTranslation = "hari raya",
        correctAnswer = "hari raya",
        audioToSpeak = "节日",
        pictureOptions = listOf(
            PictureOption("u39_s5_p2_opt1", "hari raya", "", R.drawable.ic_etq_gift_giving, true),
            PictureOption("u39_s5_p2_opt2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u39_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u39_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Saat perayaan keluarga kumpul paling bahagia.)
    Exercise(
        id = "u39_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat hari raya sekeluarga berkumpul paling bahagia.",
        targetHanzi = "过节 时 一家 人 团聚 最 幸福 。",
        targetPinyin = "Guòjié shí yìjiā rén tuánjù zuì xìngfú .",
        wordChips = listOf("过节:guòjié", "时:shí", "一家:yìjiā", "人:rén", "团聚:tuánjù", "最:zuì", "幸福:xìngfú", "。:."),
        correctAnswer = "过节,时,一家,人,团聚,最,幸福,。",
        audioToSpeak = "过节的时候一家人围坐在一起吃团圆饭是最幸福的。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Merayakan & Hari Raya)
    Exercise(
        id = "u39_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s5_p2_m1", "过节", "guòjié", "merayakan festival"),
            MatchPairItem("u39_s5_p2_m2", "节日", "jiérì", "hari raya / festival"),
            MatchPairItem("u39_s5_p2_m3", "中秋节", "Zhōngqiūjié", "Festival Kue Bulan"),
            MatchPairItem("u39_s5_p2_m4", "传统", "chuántǒng", "tradisional")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (merayakan hari raya -> guòjié)
    Exercise(
        id = "u39_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merayakan hari raya",
        sentenceWithBlank = "过节 (________)",
        targetHanzi = "过节",
        targetPinyin = "guòjié",
        correctAnswer = "guojie",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "过节"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Festival Musim Gugur adalah festival tradisional yang sangat penting.",
        targetHanzi = "中秋节 是 中国 非常 重要 的 传统 节日 。",
        targetPinyin = "Zhōngqiūjié shì Zhōngguó fēicháng zhòngyào de chuántǒng jiérì .",
        wordChips = listOf("中秋节:Zhōngqiūjié", "是:shì", "中国:Zhōngguó", "非常:fēicháng", "重要:zhòngyào", "的:de", "传统:chuántǒng", "节日:jiérì", "。:."),
        correctAnswer = "中秋节,是,中国,非常,重要,的,传统,节日,。",
        illustrationRes = 0,
        audioToSpeak = "中秋节是中国一个非常重要而温馨的传统节日。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每 逢 过节 家里 到处 充满 欢笑 。",
        targetPinyin = "Měi féng guòjié jiālǐ dàochù chōngmǎn huānxiào .",
        targetTranslation = "Setiap hari raya di rumah selalu penuh tawa.",
        correctAnswer = "Měi féng guòjié jiālǐ dàochù chōngmǎn huānxiào .\\n每 逢 过节 家里 到处 充满 欢笑 。",
        options = listOf(
            "Měi féng guòjié jiālǐ dàochù chōngmǎn huānxiào .\\n每 逢 过节 家里 到处 充满 欢笑 。",
            "Měi féng jiājié jiēshang dàochù guàmǎn cǎidēng .\\n每 逢 佳节 街上 到处 挂满 彩灯 。",
            "Měi féng xīnnián yuànlǐ dàochù tiēmǎn chūnlián .\\n每 逢 新年 院里 到处 贴满 春联 。"
        ),
        audioToSpeak = "每逢过节家里到处充满欢笑。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (过节 -> merayakan festival)
    Exercise(
        id = "u39_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过节",
        targetPinyin = "guòjié",
        targetTranslation = "merayakan hari raya",
        correctAnswer = "merayakan hari raya",
        audioToSpeak = "过节",
        pictureOptions = listOf(
            PictureOption("u39_s5_p2_opt7_1", "merayakan hari raya", "", R.drawable.ic_etq_welcome_door, true),
            PictureOption("u39_s5_p2_opt7_2", "kado", "", R.drawable.ic_etq_gift_giving, false),
            PictureOption("u39_s5_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u39_s5_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (festival -> jiérì)
    Exercise(
        id = "u39_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "festival / hari raya",
        sentenceWithBlank = "节日 (________)",
        targetHanzi = "节日",
        targetPinyin = "jiérì",
        correctAnswer = "jieri",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "节日"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Tahun Baru Imlek adalah festival meriah.)
    Exercise(
        id = "u39_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun Baru Imlek adalah festival perayaan paling meriah di Tiongkok.",
        targetHanzi = "春节 是 中国 最 热闹 的 盛大 节日 。",
        targetPinyin = "Chūnjié shì Zhōngguó zuì rènao de shèngdà jiérì .",
        wordChips = listOf("春节:Chūnjié", "是:shì", "中国:Zhōngguó", "最:zuì", "热闹:rènao", "的:de", "盛大:shèngdà", "节日:jiérì", "。:."),
        correctAnswer = "春节,是,中国,最,热闹,的,盛大,节日,。",
        audioToSpeak = "春节是中国最热闹的盛大节日。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pariwisata Bab 39)
    Exercise(
        id = "u39_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s5_p2_m10_1", "宾馆", "bīnguǎn", "hotel"),
            MatchPairItem("u39_s5_p2_m10_2", "护照", "hùzhào", "paspor"),
            MatchPairItem("u39_s5_p2_m3", "照相", "zhàoxiàng", "berfoto"),
            MatchPairItem("u39_s5_p2_m4", "节日", "jiérì", "hari raya")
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
    file_path = os.path.join(base_dir, f"Bab39Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab39Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab39Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 39 Stage 1 to 5 data files generated successfully!")
