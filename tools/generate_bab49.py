#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 49 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Tiupan Angin, Sejuk Udara & Musim Semi (风, 刮, 凉快, 春天)
# =========================================================================
k1_p1_q4 = make_keys("feng")
k1_p1_q8 = make_keys("gua")
k1_p2_q4 = make_keys("liangkuai")
k1_p2_q8 = make_keys("chuntian")

check_tokens("海边 吹 来 一 阵阵 舒适 微风 。", "Hǎibiān chuī lái yí zhènzhèn shūshì wēifēng .")
check_tokens("今天 外面 正 刮 着 刺骨 北风 。", "Jīntiān wàimiàn zhèng guā zhe cìgǔ běifēng .")
check_tokens("天空中 突然 刮 起 了 阵阵 大风 。", "Tiānkōngzhōng tūrán guā qǐ le zhènzhèn dàfēng .")
check_tokens("院子里 悄悄 落下 了 许多 落叶 。", "Yuànzilǐ qiāoqiāo luòxià le xǔduō luòyè .")
check_tokens("湖面上 隐约 泛起 了 层层 涟漪 。", "Húmiànshang yǐnyuē fànqǐ le céngcéng liányī .")
check_tokens("秋风 吹 拂 ， 树木 轻轻 摇晃 。", "Qiūfēng chuī fú , shùmù qīngqīng yáohuàng .")

check_tokens("下雨 之后 天气 变得 非常 凉快 。", "Xiàyǔ zhīhòu tiānqì biànde fēicháng liángkuai .")
check_tokens("春天 是 万物 复苏 的 美丽 季节 。", "Chūntiān shì wànwù fùsū de měilì jìjié .")
check_tokens("大树 底下 的 空气 十分 凉快 舒适 。", "Dàshù dǐxià de kōngqì shífēn liángkuai shūshì .")
check_tokens("竹林 深处 的 环境 格外 清幽 怡人 。", "Zhúlín shēnchù de huánjìng géwài qīngyōu yírén .")
check_tokens("泉水 旁边 的 气候 极其 湿润 惬意 。", "Quánshuǐ pángbiān de qìhòu jíqí shīrùn qièyì .")
check_tokens("春天 到来 ， 人们 去 公园 踏青 。", "Chūntiān dàolái , rénmen qù gōngyuán tàqīng .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (风 -> angin)
    Exercise(
        id = "u49_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s1_p1_opt1", "angin", "", R.drawable.ic_weather_overcast_cloud, true),
            PictureOption("u49_s1_p1_opt2", "matahari", "", R.drawable.ic_sun_morning, false),
            PictureOption("u49_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Di pantai bertiup sepoi angin nyaman.)
    Exercise(
        id = "u49_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dari arah laut bertiup hembusan angin sepoi yang nyaman.",
        targetHanzi = "海边 吹 来 一 阵阵 舒适 微风 。",
        targetPinyin = "Hǎibiān chuī lái yí zhènzhèn shūshì wēifēng .",
        wordChips = listOf("海边:Hǎibiān", "吹:chuī", "来:lái", "一:yí", "阵阵:zhènzhèn", "舒适:shūshì", "微风:wēifēng", "。:."),
        correctAnswer = "海边,吹,来,一,阵阵,舒适,微风,。",
        audioToSpeak = "夏日傍晚海面上吹来了一阵阵舒适宜人的微风。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Angin & Bertiup)
    Exercise(
        id = "u49_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s1_p1_m1", "风", "fēng", "angin"),
            MatchPairItem("u49_s1_p1_m2", "刮", "guā", "bertiup kencang"),
            MatchPairItem("u49_s1_p1_m3", "微风", "wēifēng", "angin sepoi"),
            MatchPairItem("u49_s1_p1_m4", "寒冷", "hánlěng", "dingin membeku")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (angin -> fēng)
    Exercise(
        id = "u49_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "angin",
        sentenceWithBlank = "风 (________)",
        targetHanzi = "风",
        targetPinyin = "fēng",
        correctAnswer = "feng",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "风"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini di luar sedang bertiup angin utara menusuk.",
        targetHanzi = "今天 外面 正 刮 着 刺骨 北风 。",
        targetPinyin = "Jīntiān wàimiàn zhèng guā zhe cìgǔ běifēng .",
        wordChips = listOf("今天:Jīntiān", "外面:wàimiàn", "正:zhèng", "刮:guā", "着:zhe", "刺骨:cìgǔ", "北风:běifēng", "。:."),
        correctAnswer = "今天,外面,正,刮,着,刺骨,北风,。",
        illustrationRes = 0,
        audioToSpeak = "今天气象台发布了寒潮预警，外面正刮着刺骨的北风。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天空中 突然 刮 起 了 阵阵 大风 。",
        targetPinyin = "Tiānkōngzhōng tūrán guā qǐ le zhènzhèn dàfēng .",
        targetTranslation = "Di langit tiba-tiba bertiup kencang hembusan angin besar.",
        correctAnswer = "Tiānkōngzhōng tūrán guā qǐ le zhènzhèn dàfēng .\\n天空中 突然 刮 起 了 阵阵 大风 。",
        options = listOf(
            "Tiānkōngzhōng tūrán guā qǐ le zhènzhèn dàfēng .\\n天空中 突然 刮 起 了 阵阵 大风 。",
            "Yuànzilǐ qiāoqiāo luòxià le xǔduō luòyè .\\n院子里 悄悄 落下 了 许多 落叶 。",
            "Húmiànshang yǐnyuē fànqǐ le céngcéng liányī .\\n湖面上 隐约 泛起 了 层层 涟漪 。"
        ),
        audioToSpeak = "天空中突然刮起了阵阵大风。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (刮 -> bertiup kencang)
    Exercise(
        id = "u49_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup",
        correctAnswer = "bertiup",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s1_p1_opt7_1", "bertiup", "", R.drawable.ic_weather_cold, true),
            PictureOption("u49_s1_p1_opt7_2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u49_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u49_s1_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (bertiup -> guā)
    Exercise(
        id = "u49_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertiup kencang",
        sentenceWithBlank = "刮 (________)",
        targetHanzi = "刮",
        targetPinyin = "guā",
        correctAnswer = "gua",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "刮"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Angin gugur bertiup pohon bergoyang pelan.)
    Exercise(
        id = "u49_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Angin musim gugur berhembus, pepohonan bergoyang pelan.",
        targetHanzi = "秋风 吹 拂 ， 树木 轻轻 摇晃 。",
        targetPinyin = "Qiūfēng chuī fú , shùmù qīngqīng yáohuàng .",
        wordChips = listOf("秋风:Qiūfēng", "吹:chuī", "拂:fú", "，:,", "树木:shùmù", "轻轻:qīngqīng", "摇晃:yáohuàng", "。:."),
        correctAnswer = "秋风,吹,拂,，,树木,轻轻,摇晃,。",
        audioToSpeak = "秋风吹拂，树木轻轻摇晃。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Angin & Tiupan)
    Exercise(
        id = "u49_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s1_p1_m10_1", "风", "fēng", "angin"),
            MatchPairItem("u49_s1_p1_m10_2", "刮", "guā", "bertiup"),
            MatchPairItem("u49_s1_p1_m3", "大风", "dàfēng", "angin kencang"),
            MatchPairItem("u49_s1_p1_m4", "摇晃", "yáohuàng", "bergoyang")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (凉快 -> sejuk menyegarkan)
    Exercise(
        id = "u49_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "凉快",
        targetPinyin = "liángkuai",
        targetTranslation = "sejuk",
        correctAnswer = "sejuk",
        audioToSpeak = "凉快",
        pictureOptions = listOf(
            PictureOption("u49_s1_p2_opt1", "sejuk", "", R.drawable.ic_weather_cold, true),
            PictureOption("u49_s1_p2_opt2", "panas", "", R.drawable.ic_weather_hot, false),
            PictureOption("u49_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Sehabis hujan cuaca jadi sejuk.)
    Exercise(
        id = "u49_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sehabis hujan cuaca menjadi amat sangat sejuk menyegarkan.",
        targetHanzi = "下雨 之后 天气 变得 非常 凉快 。",
        targetPinyin = "Xiàyǔ zhīhòu tiānqì biànde fēicháng liángkuai .",
        wordChips = listOf("下雨:Xiàyǔ", "之后:zhīhòu", "天气:tiānqì", "变得:biànde", "非常:fēicháng", "凉快:liángkuai", "。:."),
        correctAnswer = "下雨,之后,天气,变得,非常,凉快,。",
        audioToSpeak = "暴雨过后，原本炎热闷塞的天气立刻变得凉快起来。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sejuk & Musim Semi)
    Exercise(
        id = "u49_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s1_p2_m1", "凉快", "liángkuai", "sejuk / adem"),
            MatchPairItem("u49_s1_p2_m2", "春天", "chūntiān", "musim semi"),
            MatchPairItem("u49_s1_p2_m3", "万物", "wànwù", "makhluk alam"),
            MatchPairItem("u49_s1_p2_m4", "复苏", "fùsū", "bangkit pulih")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (sejuk -> liángkuai)
    Exercise(
        id = "u49_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejuk / adem",
        sentenceWithBlank = "凉快 (________)",
        targetHanzi = "凉快",
        targetPinyin = "liángkuai",
        correctAnswer = "liangkuai",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "凉快"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi adalah musim indah alam kembali bersemi.",
        targetHanzi = "春天 是 万物 复苏 的 美丽 季节 。",
        targetPinyin = "Chūntiān shì wànwù fùsū de měilì jìjié .",
        wordChips = listOf("春天:Chūntiān", "是:shì", "万物:wànwù", "复苏:fùsū", "的:de", "美丽:měilì", "季节:jìjié", "。:."),
        correctAnswer = "春天,是,万物,复苏,的,美丽,季节,。",
        illustrationRes = 0,
        audioToSpeak = "春天是大自然万物复苏、生机盎然的最美好季节。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大树 底下 的 空气 十分 凉快 舒适 。",
        targetPinyin = "Dàshù dǐxià de kōngqì shífēn liángkuai shūshì .",
        targetTranslation = "Udara di bawah pohon besar amat sejuk nyaman.",
        correctAnswer = "Dàshù dǐxià de kōngqì shífēn liángkuai shūshì .\\n大树 底下 的 空气 十分 凉快 舒适 。",
        options = listOf(
            "Dàshù dǐxià de kōngqì shífēn liángkuai shūshì .\\n大树 底下 的 空气 十分 凉快 舒适 。",
            "Zhúlín shēnchù de huánjìng géwài qīngyōu yírén .\\n竹林 深处 的 环境 格外 清幽 怡人 。",
            "Quánshuǐ pángbiān de qìhòu jíqí shīrùn qièyì .\\n泉水 旁边 的 气候 极其 湿润 惬意 。"
        ),
        audioToSpeak = "大树底下的空气十分凉快舒适。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (春天 -> musim semi)
    Exercise(
        id = "u49_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "春天",
        targetPinyin = "chūntiān",
        targetTranslation = "musim semi",
        correctAnswer = "musim semi",
        audioToSpeak = "春天",
        pictureOptions = listOf(
            PictureOption("u49_s1_p2_opt7_1", "musim semi", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u49_s1_p2_opt7_2", "salju", "", R.drawable.ic_weather_snow, false),
            PictureOption("u49_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u49_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (musim semi -> chūntiān)
    Exercise(
        id = "u49_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim semi",
        sentenceWithBlank = "春天 (________)",
        targetHanzi = "春天",
        targetPinyin = "chūntiān",
        correctAnswer = "chuntian",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "春天"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Musim semi tiba orang pergi tamasya ke taman.)
    Exercise(
        id = "u49_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim semi tiba, orang-orang pergi ke taman bertamasya.",
        targetHanzi = "春天 到来 ， 人们 去 公园 踏青 。",
        targetPinyin = "Chūntiān dàolái , rénmen qù gōngyuán tàqīng .",
        wordChips = listOf("春天:Chūntiān", "到来:dàolái", "，:,", "人们:rénmen", "去:qù", "公园:gōngyuán", "踏青:tàqīng", "。:."),
        correctAnswer = "春天,到来,，,人们,去,公园,踏青,。",
        audioToSpeak = "春天到来，人们去公园踏青。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sejuk & Musim Semi)
    Exercise(
        id = "u49_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s1_p2_m10_1", "凉快", "liángkuai", "sejuk"),
            MatchPairItem("u49_s1_p2_m10_2", "春天", "chūntiān", "musim semi"),
            MatchPairItem("u49_s1_p2_m3", "踏青", "tàqīng", "tamasya semi"),
            MatchPairItem("u49_s1_p2_m4", "空气", "kōngqì", "udara segar")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Musim Panas, Musim Gugur & Musim Dingin (夏天, 秋天, 冬天, 四季)
# =========================================================================
k2_p1_q4 = make_keys("xiatian")
k2_p1_q8 = make_keys("qiutian")
k2_p2_q4 = make_keys("dongtian")
k2_p2_q8 = make_keys("siji")

check_tokens("夏天 很多人 喜欢 去 海边 游泳 。", "Xiàtiān hěnduōrén xǐhuan qù hǎibiān yóuyǒng .")
check_tokens("秋天 是 水果 丰收 的 金色 季节 。", "Qiūtiān shì shuǐguǒ fēngshōu de jīnsè jìjié .")
check_tokens("南方 的 夏天 天气 往往 非常 炎热 。", "Nánfāng de xiàtiān tiānqì wǎngwǎng fēicháng yánrè .")
check_tokens("北方 的 冬季 气候 经常 极其 严寒 。", "Běifāng de dōngjì qìhòu jīngcháng jíqí yánhán .")
check_tokens("高原 的 春季 气温 通常 相当 凉爽 。", "Gāoyuán de chūnjì qìwēn tōngcháng xiāngdāng liángshuǎng .")
check_tokens("秋天 山上 的 枫叶 全部 变红 了 。", "Qiūtiān shānshang de fēngyè quánbù biànhóng le .")

check_tokens("北方 的 冬天 经常 下 鹅毛 大雪 。", "Běifāng de dōngtiān jīngcháng xià émáo dàxuě .")
check_tokens("这座 海滨 城市 一年 四季 气候 宜人 。", "Zhèzuò hǎibīn chéngshì yìnián sìjì qìhòu yírén .")
check_tokens("寒冷 冬天 河面 结 了 厚厚 冰层 。", "Hánlěng dōngtiān hémiàn jié le hòuhòu bīngcéng .")
check_tokens("干燥 季风 林区 积 起 厚厚 枯叶 。", "Gānzào jìfēng línqū jī qǐ hòuhòu kūyè .")
check_tokens("潮湿 雨季 洼地 聚 起 汪汪 水洼 。", "Cháoshī yǔjì wādì jù qǐ wāngwāng shuǐwā .")
check_tokens("一年 四季 展现 出 丰富 迷人 景色 。", "Yìnián sìjì zhǎnxiàn chū fēngfù mírén jǐngsè .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (夏天 -> musim panas)
    Exercise(
        id = "u49_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夏天",
        targetPinyin = "xiàtiān",
        targetTranslation = "musim panas",
        correctAnswer = "musim panas",
        audioToSpeak = "夏天",
        pictureOptions = listOf(
            PictureOption("u49_s2_p1_opt1", "musim panas", "", R.drawable.ic_weather_hot, true),
            PictureOption("u49_s2_p1_opt2", "musim dingin", "", R.drawable.ic_weather_cold, false),
            PictureOption("u49_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Musim panas banyak orang suka berenang di laut.)
    Exercise(
        id = "u49_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim panas banyak orang suka pergi ke pantai berenang.",
        targetHanzi = "夏天 很多人 喜欢 去 海边 游泳 。",
        targetPinyin = "Xiàtiān hěnduōrén xǐhuan qù hǎibiān yóuyǒng .",
        wordChips = listOf("夏天:Xiàtiān", "很多人:hěnduōrén", "喜欢:xǐhuan", "去:qù", "海边:hǎibiān", "游泳:yóuyǒng", "。:."),
        correctAnswer = "夏天,很多人,喜欢,去,海边,游泳,。",
        audioToSpeak = "炎热的夏天，去林木葱郁的森林山区避暑十分惬意。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Panas & Gugur)
    Exercise(
        id = "u49_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s2_p1_m1", "夏天", "xiàtiān", "musim panas"),
            MatchPairItem("u49_s2_p1_m2", "秋天", "qiūtiān", "musim gugur"),
            MatchPairItem("u49_s2_p1_m3", "游泳", "yóuyǒng", "berenang"),
            MatchPairItem("u49_s2_p1_m4", "丰收", "fēngshōu", "panen raya")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (musim panas -> xiàtiān)
    Exercise(
        id = "u49_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim panas",
        sentenceWithBlank = "夏天 (________)",
        targetHanzi = "夏天",
        targetPinyin = "xiàtiān",
        correctAnswer = "xiatian",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "夏天"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim gugur adalah musim keemasan buah-buahan panen raya.",
        targetHanzi = "秋天 是 水果 丰收 的 金色 季节 。",
        targetPinyin = "Qiūtiān shì shuǐguǒ fēngshōu de jīnsè jìjié .",
        wordChips = listOf("秋天:Qiūtiān", "是:shì", "水果:shuǐguǒ", "丰收:fēngshōu", "的:de", "金色:jīnsè", "季节:jìjié", "。:."),
        correctAnswer = "秋天,是,水果,丰收,的,金色,季节,。",
        illustrationRes = 0,
        audioToSpeak = "秋天是农家收获丰硕果实、层林尽染的金色季节。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "南方 的 夏天 天气 往往 非常 炎热 。",
        targetPinyin = "Nánfāng de xiàtiān tiānqì wǎngwǎng fēicháng yánrè .",
        targetTranslation = "Musim panas di selatan cuacanya kerap amat terik.",
        correctAnswer = "Nánfāng de xiàtiān tiānqì wǎngwǎng fēicháng yánrè .\\n南方 的 夏天 天气 往往 非常 炎热 。",
        options = listOf(
            "Nánfāng de xiàtiān tiānqì wǎngwǎng fēicháng yánrè .\\n南方 的 夏天 天气 往往 非常 炎热 。",
            "Běifāng de dōngjì qìhòu jīngcháng jíqí yánhán .\\n北方 的 冬季 气候 经常 极其 严寒 。",
            "Gāoyuán de chūnjì qìwēn tōngcháng xiāngdāng liángshuǎng .\\n高原 的 春季 气温 通常 相当 凉爽 。"
        ),
        audioToSpeak = "南方的夏天天气往往非常炎热。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (秋天 -> musim gugur)
    Exercise(
        id = "u49_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "秋天",
        targetPinyin = "qiūtiān",
        targetTranslation = "musim gugur",
        correctAnswer = "musim gugur",
        audioToSpeak = "秋天",
        pictureOptions = listOf(
            PictureOption("u49_s2_p1_opt7_1", "musim gugur", "", R.drawable.ic_weather_good, true),
            PictureOption("u49_s2_p1_opt7_2", "hujan", "", R.drawable.ic_weather_rain, false),
            PictureOption("u49_s2_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u49_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (musim gugur -> qiūtiān)
    Exercise(
        id = "u49_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim gugur",
        sentenceWithBlank = "秋天 (________)",
        targetHanzi = "秋天",
        targetPinyin = "qiūtiān",
        correctAnswer = "qiutian",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "秋天"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Musim gugur daun maple di gunung memerah.)
    Exercise(
        id = "u49_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim gugur daun maple di bukit semuanya berubah merah.",
        targetHanzi = "秋天 山上 的 枫叶 全部 变红 了 。",
        targetPinyin = "Qiūtiān shānshang de fēngyè quánbù biànhóng le .",
        wordChips = listOf("秋天:Qiūtiān", "山上:shānshang", "的:de", "枫叶:fēngyè", "全部:quánbù", "变红:biànhóng", "了:le", "。:."),
        correctAnswer = "秋天,山上,的,枫叶,全部,变红,了,。",
        audioToSpeak = "秋天山上的枫叶全部变红了。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Panas & Gugur)
    Exercise(
        id = "u49_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s2_p1_m10_1", "夏天", "xiàtiān", "musim panas"),
            MatchPairItem("u49_s2_p1_m10_2", "秋天", "qiūtiān", "musim gugur"),
            MatchPairItem("u49_s2_p1_m3", "枫叶", "fēngyè", "daun maple"),
            MatchPairItem("u49_s2_p1_m4", "炎热", "yánrè", "terik panas")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (冬天 -> musim dingin)
    Exercise(
        id = "u49_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冬天",
        targetPinyin = "dōngtiān",
        targetTranslation = "musim dingin",
        correctAnswer = "musim dingin",
        audioToSpeak = "冬天",
        pictureOptions = listOf(
            PictureOption("u49_s2_p2_opt1", "musim dingin", "", R.drawable.ic_weather_snow, true),
            PictureOption("u49_s2_p2_opt2", "panas", "", R.drawable.ic_weather_hot, false),
            PictureOption("u49_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Musim dingin di utara sering turun salju.)
    Exercise(
        id = "u49_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim dingin di wilayah utara sering turun salju lebat.",
        targetHanzi = "北方 的 冬天 经常 下 鹅毛 大雪 。",
        targetPinyin = "Běifāng de dōngtiān jīngcháng xià émáo dàxuě .",
        wordChips = listOf("北方:Běifāng", "的:de", "冬天:dōngtiān", "经常:jīngcháng", "下:xià", "鹅毛:émáo", "大雪:dàxuě", "。:."),
        correctAnswer = "北方,的,冬天,经常,下,鹅毛,大雪,。",
        audioToSpeak = "北方冬天白雪皑皑，江面被厚实的冰层牢牢冻住。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Dingin & Empat Musim)
    Exercise(
        id = "u49_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s2_p2_m1", "冬天", "dōngtiān", "musim dingin"),
            MatchPairItem("u49_s2_p2_m2", "四季", "sìjì", "empat musim"),
            MatchPairItem("u49_s2_p2_m3", "大雪", "dàxuě", "salju lebat"),
            MatchPairItem("u49_s2_p2_m4", "气候", "qìhòu", "iklim hawa")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (musim dingin -> dōngtiān)
    Exercise(
        id = "u49_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim dingin",
        sentenceWithBlank = "冬天 (________)",
        targetHanzi = "冬天",
        targetPinyin = "dōngtiān",
        correctAnswer = "dongtian",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "冬天"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota pantai ini sepanjang tahun empat musim iklimnya nyaman.",
        targetHanzi = "这座 海滨 城市 一年 四季 气候 宜人 。",
        targetPinyin = "Zhèzuò hǎibīn chéngshì yìnián sìjì qìhòu yírén .",
        wordChips = listOf("这座:Zhèzuò", "海滨:hǎibīn", "城市:chéngshì", "一年:yìnián", "四季:sìjì", "气候:qìhòu", "宜人:yírén", "。:."),
        correctAnswer = "这座,海滨,城市,一年,四季,气候,宜人,。",
        illustrationRes = 0,
        audioToSpeak = "这座海滨花园城市气候温暖湿润，一年四季都绿树成荫。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "寒冷 冬天 河面 结 了 厚厚 冰层 。",
        targetPinyin = "Hánlěng dōngtiān hémiàn jié le hòuhòu bīngcéng .",
        targetTranslation = "Musim dingin permukaan kali membeku es tebal.",
        correctAnswer = "Hánlěng dōngtiān hémiàn jié le hòuhòu bīngcéng .\\n寒冷 冬天 河面 结 了 厚厚 冰层 。",
        options = listOf(
            "Hánlěng dōngtiān hémiàn jié le hòuhòu bīngcéng .\\n寒冷 冬天 河面 结 了 厚厚 冰层 。",
            "Gānzào jìfēng línqū jī qǐ hòuhòu kūyè .\\n干燥 季风 林区 积 起 厚厚 枯叶 。",
            "Cháoshī yǔjì wādì jù qǐ wāngwāng shuǐwā .\\n潮湿 雨季 洼地 聚 起 汪汪 水洼 。"
        ),
        audioToSpeak = "寒冷冬天河面结了厚厚冰层。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (四季 -> empat musim)
    Exercise(
        id = "u49_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "四季",
        targetPinyin = "sìjì",
        targetTranslation = "empat musim",
        correctAnswer = "empat musim",
        audioToSpeak = "四季",
        pictureOptions = listOf(
            PictureOption("u49_s2_p2_opt7_1", "empat musim", "", R.drawable.ic_weather_sunny_clear, true),
            PictureOption("u49_s2_p2_opt7_2", "salju", "", R.drawable.ic_weather_snow, false),
            PictureOption("u49_s2_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u49_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (empat musim -> sìjì)
    Exercise(
        id = "u49_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "empat musim",
        sentenceWithBlank = "四季 (________)",
        targetHanzi = "四季",
        targetPinyin = "sìjì",
        correctAnswer = "siji",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "四季"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Empat musim setahun hadirkan panorama menawan.)
    Exercise(
        id = "u49_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Empat musim setahun menampilkan pemandangan kaya memikat.",
        targetHanzi = "一年 四季 展现 出 丰富 迷人 景色 。",
        targetPinyin = "Yìnián sìjì zhǎnxiàn chū fēngfù mírén jǐngsè .",
        wordChips = listOf("一年:Yìnián", "四季:sìjì", "展现:zhǎnxiàn", "出:chū", "丰富:fēngfù", "迷人:mírén", "景色:jǐngsè", "。:."),
        correctAnswer = "一年,四季,展现,出,丰富,迷人,景色,。",
        audioToSpeak = "一年四季展现出丰富迷人景色。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Dingin & Empat Musim)
    Exercise(
        id = "u49_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s2_p2_m10_1", "冬天", "dōngtiān", "musim dingin"),
            MatchPairItem("u49_s2_p2_m10_2", "四季", "sìjì", "empat musim"),
            MatchPairItem("u49_s2_p2_m3", "景色", "jǐngsè", "pemandangan"),
            MatchPairItem("u49_s2_p2_m4", "宜人", "yírén", "menyenangkan")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Siklus Musiman, Komparasi Relatif & Selisih (季节, 季, 比较, 差)
# =========================================================================
k3_p1_q4 = make_keys("jijie")
k3_p1_q8 = make_keys("ji")
k3_p2_q4 = make_keys("bijiao")
k3_p2_q8 = make_keys("cha")

check_tokens("换季 季节 一定 要 注意 增减 衣物 。", "Huànjì jìjié yídìng yào zhùyì zēngjiǎn yīwù .")
check_tokens("雨 季 来临 前 检查 排水 管道 。", "Yǔ jì láilín qián jiǎnchá páishuǐ guǎndào .")
check_tokens("一年 之中 你 最 喜欢 哪个 季节 ？", "Yìnián zhīzhōng nǐ zuì xǐhuan nǎge jìjié ?")
check_tokens("四季 之中 他 最 适应 何种 气候 ？", "Sìjì zhīzhōng tā zuì shìyìng hézhǒng qìhòu ?")
check_tokens("一生 之中 谁 最 难忘 哪段 年华 ？", "Yìshēng zhīzhōng shuí zuì nánwàng nǎduàn niánhuá ?")
check_tokens("进入 夏季 果园 迎来 丰收 繁忙 景象 。", "Jìnrù xiàjì guǒyuán yínglái fēngshōu fánmáng jǐngxiàng .")

check_tokens("比起 昨天 ， 今天 天气 比较 暖和 。", "Bǐqǐ zuótiān , jīntiān tiānqì bǐjiào nuǎnhuo .")
check_tokens("今天 室外 的 空气 质量 比较 差 。", "Jīntiān shìwài de kōngqì zhìliàng bǐjiào chà .")
check_tokens("他 最近 的 身体 状况 比较 差 。", "Tā zuìjìn de shēntǐ zhuàngkuàng bǐjiào chà .")
check_tokens("她 昨晚 的 睡眠 质量 相对 差 。", "Tā zuówǎn de shuìmián zhìliàng xiāngduì chà .")
check_tokens("小 队 刚才 的 竞技 状态 极其 差 。", "Xiǎo duì gāngcái de jìngjì zhuàngtài jíqí chà .")
check_tokens("两 班 成绩 比较 ， 相差 不 大 。", "Liǎng bān chéngjì bǐjiào , xiāngchà bù dà .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (季节 -> musim / kurun)
    Exercise(
        id = "u49_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "季节",
        targetPinyin = "jìjié",
        targetTranslation = "musim",
        correctAnswer = "musim",
        audioToSpeak = "季节",
        pictureOptions = listOf(
            PictureOption("u49_s3_p1_opt1", "musim", "", R.drawable.ic_weather_really_good, true),
            PictureOption("u49_s3_p1_opt2", "salju", "", R.drawable.ic_weather_snow, false),
            PictureOption("u49_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Ganti musim harus perhatikan pakaian.)
    Exercise(
        id = "u49_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim pergantian cuaca harus perhatikan menyesuaikan pakaian.",
        targetHanzi = "换季 季节 一定 要 注意 增减 衣物 。",
        targetPinyin = "Huànjì jìjié yídìng yào zhùyì zēngjiǎn yīwù .",
        wordChips = listOf("换季:Huànjì", "季节:jìjié", "一定:yídìng", "要:yào", "注意:zhùyì", "增减:zēngjiǎn", "衣物:yīwù", "。:."),
        correctAnswer = "换季,季节,一定,要,注意,增减,衣物,。",
        audioToSpeak = "换季时节早晚温差显著，一定要根据季节变化增减衣物。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Musim & Kurun)
    Exercise(
        id = "u49_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s3_p1_m1", "季节", "jìjié", "musim / kurun"),
            MatchPairItem("u49_s3_p1_m2", "季", "jì", "periode musim"),
            MatchPairItem("u49_s3_p1_m3", "雨季", "yǔjì", "musim hujan"),
            MatchPairItem("u49_s3_p1_m4", "衣物", "yīwù", "pakaian baju")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (musim -> jìjié)
    Exercise(
        id = "u49_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim",
        sentenceWithBlank = "季节 (________)",
        targetHanzi = "季节",
        targetPinyin = "jìjié",
        correctAnswer = "jijie",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "季节"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum musim hujan tiba periksa pipa saluran air.",
        targetHanzi = "雨 季 来临 前 检查 排水 管道 。",
        targetPinyin = "Yǔ jì láilín qián jiǎnchá páishuǐ guǎndào .",
        wordChips = listOf("雨:Yǔ", "季:jì", "来临:láilín", "前:qián", "检查:jiǎnchá", "排水:páishuǐ", "管道:guǎndào", "。:."),
        correctAnswer = "雨,季,来临,前,检查,排水,管道,。",
        illustrationRes = 0,
        audioToSpeak = "雨季来临之前，市政部门对城市所有的排水管道做好了排查。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一年 之中 你 最 喜欢 哪个 季节 ？",
        targetPinyin = "Yìnián zhīzhōng nǐ zuì xǐhuan nǎge jìjié ?",
        targetTranslation = "Dalam setahun musim mana yang paling kamu sukai?",
        correctAnswer = "Yìnián zhīzhōng nǐ zuì xǐhuan nǎge jìjié ?\\n一年 之中 你 最 喜欢 哪个 季节 ？",
        options = listOf(
            "Yìnián zhīzhōng nǐ zuì xǐhuan nǎge jìjié ?\\n一年 之中 你 最 喜欢 哪个 季节 ？",
            "Sìjì zhīzhōng tā zuì shìyìng hézhǒng qìhòu ?\\n四季 之中 他 最 适应 何种 气候 ？",
            "Yìshēng zhīzhōng shuí zuì nánwàng nǎduàn niánhuá ?\\n一生 之中 谁 最 难忘 哪段 年华 ？"
        ),
        audioToSpeak = "一年之中你最喜欢哪个季节？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (季 -> musim periode)
    Exercise(
        id = "u49_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "季",
        targetPinyin = "jì",
        targetTranslation = "musim",
        correctAnswer = "musim",
        audioToSpeak = "季",
        pictureOptions = listOf(
            PictureOption("u49_s3_p1_opt7_1", "musim", "", R.drawable.ic_weather_rain, true),
            PictureOption("u49_s3_p1_opt7_2", "panas", "", R.drawable.ic_weather_hot, false),
            PictureOption("u49_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u49_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (musim periode -> jì)
    Exercise(
        id = "u49_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim / periode",
        sentenceWithBlank = "季 (________)",
        targetHanzi = "季",
        targetPinyin = "jì",
        correctAnswer = "ji",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "季"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Masuk musim panas kebun buah sambut panen.)
    Exercise(
        id = "u49_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masuk musim panas kebun menyambut suasana panen sibuk.",
        targetHanzi = "进入 夏季 果园 迎来 丰收 繁忙 景象 。",
        targetPinyin = "Jìnrù xiàjì guǒyuán yínglái fēngshōu fánmáng jǐngxiàng .",
        wordChips = listOf("进入:Jìnrù", "夏季:xiàjì", "果园:guǒyuán", "迎来:yínglái", "丰收:fēngshōu", "繁忙:fánmáng", "景象:jǐngxiàng", "。:."),
        correctAnswer = "进入,夏季,果园,迎来,丰收,繁忙,景象,。",
        audioToSpeak = "进入夏季果园迎来丰收繁忙景象。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Musim & Kurun)
    Exercise(
        id = "u49_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s3_p1_m10_1", "季节", "jìjié", "musim"),
            MatchPairItem("u49_s3_p1_m10_2", "季", "jì", "periode"),
            MatchPairItem("u49_s3_p1_m3", "景象", "jǐngxiàng", "panorama"),
            MatchPairItem("u49_s3_p1_m4", "管道", "guǎndào", "pipa saluran")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (比较 -> dibandingkan / lumayan)
    Exercise(
        id = "u49_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比较",
        targetPinyin = "bǐjiào",
        targetTranslation = "lumayan",
        correctAnswer = "lumayan",
        audioToSpeak = "比较",
        pictureOptions = listOf(
            PictureOption("u49_s3_p2_opt1", "lumayan", "", R.drawable.ic_weather_forecast, true),
            PictureOption("u49_s3_p2_opt2", "panas", "", R.drawable.ic_weather_hot, false),
            PictureOption("u49_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dibandingkan kemarin hari ini lumayan hangat.)
    Exercise(
        id = "u49_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dibandingkan kemarin, cuaca hari ini lumayan hangat.",
        targetHanzi = "比起 昨天 ， 今天 天气 比较 暖和 。",
        targetPinyin = "Bǐqǐ zuótiān , jīntiān tiānqì bǐjiào nuǎnhuo .",
        wordChips = listOf("比起:Bǐqǐ", "昨天:zuótiān", "，:,", "今天:jīntiān", "天气:tiānqì", "比较:bǐjiào", "暖和:nuǎnhuo", "。:."),
        correctAnswer = "比起,昨天,，,今天,天气,比较,暖和,。",
        audioToSpeak = "今年的冬天比起往年来，气温明显感觉要暖和一些。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lumayan & Kurang Buruk)
    Exercise(
        id = "u49_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s3_p2_m1", "比较", "bǐjiào", "lumayan agak"),
            MatchPairItem("u49_s3_p2_m2", "差", "chà", "kurang / buruk"),
            MatchPairItem("u49_s3_p2_m3_1", "质量", "zhìliàng", "mutu kualitas"),
            MatchPairItem("u49_s3_p2_m4", "暖和", "nuǎnhuo", "hangat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (lumayan agak -> bǐjiào)
    Exercise(
        id = "u49_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dibandingkan / lumayan",
        sentenceWithBlank = "比较 (________)",
        targetHanzi = "比较",
        targetPinyin = "bǐjiào",
        correctAnswer = "bijiao",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "比较"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini mutu udara di luar ruangan relatif kurang baik.",
        targetHanzi = "今天 室外 的 空气 质量 比较 差 。",
        targetPinyin = "Jīntiān shìwài de kōngqì zhìliàng bǐjiào chà .",
        wordChips = listOf("今天:Jīntiān", "室外:shìwài", "的:de", "空气:kōngqì", "质量:zhìliàng", "比较:bǐjiào", "差:chà", "。:."),
        correctAnswer = "今天,室外,的,空气,质量,比较,差,。",
        illustrationRes = 0,
        audioToSpeak = "受寒流影响，今天早晨的室外空气质量比较差。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 最近 的 身体 状况 比较 差 。",
        targetPinyin = "Tā zuìjìn de shēntǐ zhuàngkuàng bǐjiào chà .",
        targetTranslation = "Kondisi tubuhnya akhir-akhir ini lumayan buruk.",
        correctAnswer = "Tā zuìjìn de shēntǐ zhuàngkuàng bǐjiào chà .\\n他 最近 的 身体 状况 比较 差 。",
        options = listOf(
            "Tā zuìjìn de shēntǐ zhuàngkuàng bǐjiào chà .\\n他 最近 的 身体 状况 比较 差 。",
            "Tā zuówǎn de shuìmián zhìliàng xiāngduì chà .\\n她 昨晚 的 睡眠 质量 相对 差 。",
            "Xiǎo duì gāngcái de jìngjì zhuàngtài jíqí chà .\\n小 队 刚才 的 竞技 状态 极其 差 。"
        ),
        audioToSpeak = "他最近的身体状况比较差。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (差 -> kurang memuaskan)
    Exercise(
        id = "u49_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差",
        targetPinyin = "chà",
        targetTranslation = "kurang",
        correctAnswer = "kurang",
        audioToSpeak = "差",
        pictureOptions = listOf(
            PictureOption("u49_s3_p2_opt7_1", "kurang", "", R.drawable.ic_weather_cold, true),
            PictureOption("u49_s3_p2_opt7_2", "cerah", "", R.drawable.ic_weather_sunny_clear, false),
            PictureOption("u49_s3_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u49_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kurang buruk -> chà)
    Exercise(
        id = "u49_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kurang / buruk",
        sentenceWithBlank = "差 (________)",
        targetHanzi = "差",
        targetPinyin = "chà",
        correctAnswer = "cha",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "差"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Nilai dua kelas bila dibanding selisihnya tak jauh.)
    Exercise(
        id = "u49_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nilai dua kelas diperbandingkan, selisihnya tidak besar.",
        targetHanzi = "两 班 成绩 比较 ， 相差 不 大 。",
        targetPinyin = "Liǎng bān chéngjì bǐjiào , xiāngchà bù dà .",
        wordChips = listOf("两:Liǎng", "班:bān", "成绩:chéngjì", "比较:bǐjiào", "，:,", "相差:xiāngchà", "不:bù", "大:dà", "。:."),
        correctAnswer = "两,班,成绩,比较,，,相差,不,大,。",
        audioToSpeak = "两班成绩比较，相差不大。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lumayan & Selisih)
    Exercise(
        id = "u49_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s3_p2_m10_1", "比较", "bǐjiào", "dibandingkan"),
            MatchPairItem("u49_s3_p2_m10_2", "差", "chà", "kurang baik"),
            MatchPairItem("u49_s3_p2_m3", "状况", "zhuàngkuàng", "kondisi"),
            MatchPairItem("u49_s3_p2_m4", "相差", "xiāngchà", "selisih")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Kemiripan Derajat, Perubahan Suhu & Titik Ekstrem (差不多, 变化, 变, 极)
# =========================================================================
k4_p1_q4 = make_keys("chabuduo")
k4_p1_q8 = make_keys("bianhua")
k4_p2_q4 = make_keys("bian")
k4_p2_q8 = make_keys("ji")

check_tokens("最高 气温 差不多 都 在 三十 度 。", "Zuìgāo qìwēn chàbuduō dōu zài sānshí dù .")
check_tokens("高山 上 的 天气 变化 极为 迅速 。", "Gāoshān shang de tiānqì biànhuà jíwéi xùnsù .")
check_tokens("这个 季节 昼夜 温差 变化 非常 明显 。", "Zhège jìjié zhòuyè wēnchā biànhuà fēicháng míngxiǎn .")
check_tokens("那个 地区 四季 降水 波动 相对 剧烈 。", "Nàge dìqū sìjì jiàngshuǐ bōdòng xiāngduì jùliè .")
check_tokens("这条 山脉 东西 植被 分布 极其 悬殊 。", "Zhètiáo shānmài dōngxī zhíbèi fēnbù jíqí xuánshū .")
check_tokens("我们 的 出发 时间 和 他们 差不多 。", "Wǒmen de chūfā shíjiān hé tāmen chàbuduō .")

check_tokens("天色 突然 变 暗 ， 马上 要 下雨 。", "Tiānsè tūrán biàn àn , mǎshàng yào xiàyǔ .")
check_tokens("喝 一 碗 热 汤 感觉 暖和 极了 。", "Hē yì wǎn rè tāng gǎnjué nuǎnhuo jíle .")
check_tokens("外面 寒风 呼啸 ， 气温 真是 冷 极了 。", "Wàimiàn hánfēng hūxiào , qìwēn zhēnshì lěng jíle .")
check_tokens("室内 炉火 熊熊 ， 满屋 真是 暖 极了 。", "Shìnèi lúhuǒ xióngxióng , mǎnwū zhēnshì nuǎn jíle .")
check_tokens("街头 锣鼓 喧天 ， 节日 真是 闹 极了 。", "Jiētóu luógǔ xuāntiān , jiérì zhēnshì nào jíle .")
check_tokens("生活 变得 越来越 美好 ， 幸福 极了 。", "Shēnghuó biànde yuèláiyuè měihǎo , xìngfú jíle .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (差不多 -> hampir sama / mirip)
    Exercise(
        id = "u49_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差不多",
        targetPinyin = "chàbuduō",
        targetTranslation = "hampir sama",
        correctAnswer = "hampir sama",
        audioToSpeak = "差不多",
        pictureOptions = listOf(
            PictureOption("u49_s4_p1_opt1", "hampir sama", "", R.drawable.art_child_boy, true),
            PictureOption("u49_s4_p1_opt2", "dingin", "", R.drawable.ic_weather_cold, false),
            PictureOption("u49_s4_p1_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u49_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Suhu tertinggi hampir sama 30 derajat.)
    Exercise(
        id = "u49_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suhu tertinggi kira-kira hampir sama di kisaran tiga puluh derajat.",
        targetHanzi = "最高 气温 差不多 都 在 三十 度 。",
        targetPinyin = "Zuìgāo qìwēn chàbuduō dōu zài sānshí dù .",
        wordChips = listOf("最高:Zuìgāo", "气温:qìwēn", "差不多:chàbuduō", "都:dōu", "在:zài", "三十:sānshí", "度:dù", "。:."),
        correctAnswer = "最高,气温,差不多,都,在,三十,度,。",
        audioToSpeak = "这两天测量的最高室外气温差不多都在三十度左右。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mirip & Berubah)
    Exercise(
        id = "u49_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s4_p1_m1", "差不多", "chàbuduō", "hampir mirip"),
            MatchPairItem("u49_s4_p1_m2", "变化", "biànhuà", "perubahan"),
            MatchPairItem("u49_s4_p1_m3", "气温", "qìwēn", "suhu temperatur"),
            MatchPairItem("u49_s4_p1_m4", "迅速", "xùnsù", "sangat cepat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (hampir sama -> chàbuduō)
    Exercise(
        id = "u49_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hampir sama / mirip",
        sentenceWithBlank = "差不多 (________)",
        targetHanzi = "差不多",
        targetPinyin = "chàbuduō",
        correctAnswer = "chabuduo",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "差不多"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca di atas pegunungan tinggi berubah amat cepat.",
        targetHanzi = "高山 上 的 天气 变化 极为 迅速 。",
        targetPinyin = "Gāoshān shang de tiānqì biànhuà jíwéi xùnsù .",
        wordChips = listOf("高山:Gāoshān", "上:shang", "的:de", "天气:tiānqì", "变化:biànhuà", "极为:jíwéi", "迅速:xùnsù", "。:."),
        correctAnswer = "高山,上,的,天气,变化,极为,迅速,。",
        illustrationRes = 0,
        audioToSpeak = "高山上的天气变化多端，常常是上午晴朗下午大雪。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 季节 昼夜 温差 变化 非常 明显 。",
        targetPinyin = "Zhège jìjié zhòuyè wēnchā biànhuà fēicháng míngxiǎn .",
        targetTranslation = "Musim ini selisih suhu siang malam berubah nyata.",
        correctAnswer = "Zhège jìjié zhòuyè wēnchā biànhuà fēicháng míngxiǎn .\\n这个 季节 昼夜 温差 变化 非常 明显 。",
        options = listOf(
            "Zhège jìjié zhòuyè wēnchā biànhuà fēicháng míngxiǎn .\\n这个 季节 昼夜 温差 变化 非常 明显 。",
            "Nàge dìqū sìjì jiàngshuǐ bōdòng xiāngduì jùliè .\\n那个 地区 四季 降水 波动 相对 剧烈 。",
            "Zhètiáo shānmài dōngxī zhíbèi fēnbù jíqí xuánshū .\\n这条 山脉 东西 植被 分布 极其 悬殊 。"
        ),
        audioToSpeak = "这个季节昼夜温差变化非常明显。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (变化 -> perubahan iklim)
    Exercise(
        id = "u49_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变化",
        targetPinyin = "biànhuà",
        targetTranslation = "perubahan",
        correctAnswer = "perubahan",
        audioToSpeak = "变化",
        pictureOptions = listOf(
            PictureOption("u49_s4_p1_opt7_1", "perubahan", "", R.drawable.ic_weather_forecast, true),
            PictureOption("u49_s4_p1_opt7_2", "panas", "", R.drawable.ic_weather_hot, false),
            PictureOption("u49_s4_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u49_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (perubahan -> biànhuà)
    Exercise(
        id = "u49_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perubahan",
        sentenceWithBlank = "变化 (________)",
        targetHanzi = "变化",
        targetPinyin = "biànhuà",
        correctAnswer = "bianhua",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "变化"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Waktu berangkat kita kira-kira sama dengan mereka.)
    Exercise(
        id = "u49_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu berangkat kami kira-kira hampir sama dengan mereka.",
        targetHanzi = "我们 的 出发 时间 和 他们 差不多 。",
        targetPinyin = "Wǒmen de chūfā shíjiān hé tāmen chàbuduō .",
        wordChips = listOf("我们:Wǒmen", "的:de", "出发:chūfā", "时间:shíjiān", "和:hé", "他们:tāmen", "差不多:chàbuduō", "。:."),
        correctAnswer = "我们,的,出发,时间,和,他们,差不多,。",
        audioToSpeak = "我们的出发时间和他们差不多。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mirip & Perubahan)
    Exercise(
        id = "u49_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s4_p1_m10_1", "差不多", "chàbuduō", "hampir mirip"),
            MatchPairItem("u49_s4_p1_m10_2", "变化", "biànhuà", "perubahan"),
            MatchPairItem("u49_s4_p1_m3", "温差", "wēnchā", "selisih suhu"),
            MatchPairItem("u49_s4_p1_m4", "明显", "míngxiǎn", "nyata jelas")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (变 -> berubah wujud)
    Exercise(
        id = "u49_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变",
        targetPinyin = "biàn",
        targetTranslation = "berubah",
        correctAnswer = "berubah",
        audioToSpeak = "变",
        pictureOptions = listOf(
            PictureOption("u49_s4_p2_opt1", "berubah", "", R.drawable.ic_weather_overcast_cloud, true),
            PictureOption("u49_s4_p2_opt2", "hangat", "", R.drawable.ic_sun_morning, false),
            PictureOption("u49_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Langit mendadak berubah gelap mau hujan.)
    Exercise(
        id = "u49_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Warna langit mendadak berubah gelap, segera mau turun hujan.",
        targetHanzi = "天色 突然 变 暗 ， 马上 要 下雨 。",
        targetPinyin = "Tiānsè tūrán biàn àn , mǎshàng yào xiàyǔ .",
        wordChips = listOf("天色:Tiānsè", "突然:tūrán", "变:biàn", "暗:àn", "，:,", "马上:mǎshàng", "要:yào", "下雨:xiàyǔ", "。:."),
        correctAnswer = "天色,突然,变,暗,，,马上,要,下雨,。",
        audioToSpeak = "天色突然变暗了，看起来马上就要下一场暴风雨。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Berubah & Amat Sangat)
    Exercise(
        id = "u49_s4_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s4_p2_m1", "变", "biàn", "berubah / menjadi"),
            MatchPairItem("u49_s4_p2_m2", "极", "jí", "amat sangat"),
            MatchPairItem("u49_s4_p2_m3_1", "暖和", "nuǎnhuo", "hangat nyaman"),
            MatchPairItem("u49_s4_p2_m4", "严寒", "yánhán", "dingin beku")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (berubah -> biàn)
    Exercise(
        id = "u49_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berubah / menjadi",
        sentenceWithBlank = "变 (________)",
        targetHanzi = "变",
        targetPinyin = "biàn",
        correctAnswer = "bian",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "变"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minum semangkuk sup panas terasa hangat sekali.",
        targetHanzi = "喝 一 碗 热 汤 感觉 暖和 极了 。",
        targetPinyin = "Hē yì wǎn rè tāng gǎnjué nuǎnhuo jíle .",
        wordChips = listOf("喝:Hē", "一:yì", "碗:wǎn", "热:rè", "汤:tāng", "感觉:gǎnjué", "暖和:nuǎnhuo", "极了:jíle", "。:."),
        correctAnswer = "喝,一,碗,热,汤,感觉,暖和,极了,。",
        illustrationRes = 0,
        audioToSpeak = "在冰雪天地里吃一碗热腾腾的汤面，感觉暖和极了。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 寒风 呼啸 ， 气温 真是 冷 极了 。",
        targetPinyin = "Wàimiàn hánfēng hūxiào , qìwēn zhēnshì lěng jíle .",
        targetTranslation = "Di luar angin menderu, suhu benar-benar amat dingin.",
        correctAnswer = "Wàimiàn hánfēng hūxiào , qìwēn zhēnshì lěng jíle .\\n外面 寒风 呼啸 ， 气温 真是 冷 极了 。",
        options = listOf(
            "Wàimiàn hánfēng hūxiào , qìwēn zhēnshì lěng jíle .\\n外面 寒风 呼啸 ， 气温 真是 冷 极了 。",
            "Shìnèi lúhuǒ xióngxióng , mǎnwū zhēnshì nuǎn jíle .\\n室内 炉火 熊熊 ， 满屋 真是 暖 极了 。",
            "Jiētóu luógǔ xuāntiān , jiérì zhēnshì nào jíle .\\n街头 锣鼓 喧天 ， 节日 真是 闹 极了 。"
        ),
        audioToSpeak = "外面寒风呼啸，气温真是冷极了。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (极 -> amat sangat)
    Exercise(
        id = "u49_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极",
        targetPinyin = "jí",
        targetTranslation = "amat sangat",
        correctAnswer = "amat sangat",
        audioToSpeak = "极",
        pictureOptions = listOf(
            PictureOption("u49_s4_p2_opt7_1", "amat sangat", "", R.drawable.ic_weather_cold, true),
            PictureOption("u49_s4_p2_opt7_2", "cerah", "", R.drawable.ic_weather_sunny_clear, false),
            PictureOption("u49_s4_p2_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u49_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (amat sangat -> jí)
    Exercise(
        id = "u49_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "amat sangat",
        sentenceWithBlank = "极 (________)",
        targetHanzi = "极",
        targetPinyin = "jí",
        correctAnswer = "ji",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "极"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Hidup makin indah, bahagia sekali.)
    Exercise(
        id = "u49_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hidup menjadi makin indah, bahagia amat sangat.",
        targetHanzi = "生活 变得 越来越 美好 ， 幸福 极了 。",
        targetPinyin = "Shēnghuó biànde yuèláiyuè měihǎo , xìngfú jíle .",
        wordChips = listOf("生活:Shēnghuó", "变得:biànde", "越来越:yuèláiyuè", "美好:měihǎo", "，:,", "幸福:xìngfú", "极了:jíle", "。:."),
        correctAnswer = "生活,变得,越来越,美好,，,幸福,极了,。",
        audioToSpeak = "生活变得越来越美好，幸福极了。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Berubah & Amat Sangat)
    Exercise(
        id = "u49_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s4_p2_m10_1", "变", "biàn", "berubah wujud"),
            MatchPairItem("u49_s4_p2_m10_2", "极", "jí", "amat sangat"),
            MatchPairItem("u49_s4_p2_m3", "天色", "tiānsè", "warna langit"),
            MatchPairItem("u49_s4_p2_m4", "呼啸", "hūxiào", "menderu")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Penegasan Derajat, Persepsi Visual & Evaluasi Bab 49 (挺, 更, 好像, 看来)
# =========================================================================
k5_p1_q4 = make_keys("ting")
k5_p1_q8 = make_keys("geng")
k5_p2_q4 = make_keys("haoxiang")
k5_p2_q8 = make_keys("kanlai")

check_tokens("阳光 明媚 ， 今天 的 天气 挺 好 的 。", "Yángguāng míngmèi , jīntiān de tiānqì tǐng hǎo de .")
check_tokens("越 往 山顶 ， 气候 变得 更加 寒冷 。", "Yuè wǎng shāndǐng , qìhòu biànde gèngjiā hánlěng .")
check_tokens("穿上 这 件 大衣 ， 感觉 更加 暖和 。", "Chuānshang zhè jiàn dàyī , gǎnjué gèngjiā nuǎnhuo .")
check_tokens("喝下 这 杯 热茶 ， 心情 更加 舒畅 。", "Hēxià zhè bēi rèchá , xīnqíng gèngjiā shūchàng .")
check_tokens("漫步 这 条 小径 ， 步履 更加 轻盈 。", "Mànbù zhè tiáo xiǎojìng , bùlǚ gèngjiā qīngyíng .")
check_tokens("这 间 房间 挺 宽敞 干净 的 。", "Zhè jiān fángjiān tǐng kuānchang gānjìng de .")

check_tokens("黑云 聚集 ， 好像 马上 要 下 大雨 。", "Hēiyún jùjí , hǎoxiàng mǎshàng yào xià dàyǔ .")
check_tokens("雨 停 了 ， 看来 明天 可以 登山 。", "Yǔ tíng le , kànlái míngtiān kěyǐ dēngshān .")
check_tokens("天晴 了 ， 看来 今天 不会 再 下雨 。", "Tiānqíng le , kànlái jīntiān búhuì zài xiàyǔ .")
check_tokens("风止 了 ， 看来 今晚 不会 再 降温 。", "Fēngzhǐ le , kànlái jīnwǎn búhuì zài jiàngwēn .")
check_tokens("云开 了 ， 看来 午后 不会 再 变天 。", "Yúnkāi le , kànlái wǔhòu búhuì zài biàntiān .")
check_tokens("她 笑 得 好像 春天 的 鲜花 。", "Tā xiào de hǎoxiàng chūntiān de xiānhuā .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (挺 -> cukup / lumayan)
    Exercise(
        id = "u49_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挺",
        targetPinyin = "tǐng",
        targetTranslation = "cukup",
        correctAnswer = "cukup",
        audioToSpeak = "挺",
        pictureOptions = listOf(
            PictureOption("u49_s5_p1_opt1", "cukup", "", R.drawable.ic_weather_really_good, true),
            PictureOption("u49_s5_p1_opt2", "hujan", "", R.drawable.ic_weather_rain, false),
            PictureOption("u49_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Mentari cerah, cuaca hari ini cukup bagus.)
    Exercise(
        id = "u49_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sinar mentari cerah, cuaca hari ini lumayan cukup bagus.",
        targetHanzi = "阳光 明媚 ， 今天 的 天气 挺 好 的 。",
        targetPinyin = "Yángguāng míngmèi , jīntiān de tiānqì tǐng hǎo de .",
        wordChips = listOf("阳光:Yángguāng", "明媚:míngmèi", "，:,", "今天:jīntiān", "的:de", "天气:tiānqì", "挺:tǐng", "好:hǎo", "的:de", "。:."),
        correctAnswer = "阳光,明媚,，,今天,的,天气,挺,好,的,。",
        audioToSpeak = "今天虽然刮了一点微风，但是阳光明媚，天气挺好的。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Cukup & Lebih Lagi)
    Exercise(
        id = "u49_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s5_p1_m1", "挺", "tǐng", "cukup / lumayan"),
            MatchPairItem("u49_s5_p1_m2", "更", "gèng", "makin / lebih lagi"),
            MatchPairItem("u49_s5_p1_m3", "明媚", "míngmèi", "cerah terang"),
            MatchPairItem("u49_s5_p1_m4", "寒冷", "hánlěng", "dingin beku")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (cukup lumayan -> tǐng)
    Exercise(
        id = "u49_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cukup / lumayan sangat",
        sentenceWithBlank = "挺 (________)",
        targetHanzi = "挺",
        targetPinyin = "tǐng",
        correctAnswer = "ting",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "挺"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makin ke puncak gunung iklim menjadi jauh lebih dingin.",
        targetHanzi = "越 往 山顶 ， 气候 变得 更加 寒冷 。",
        targetPinyin = "Yuè wǎng shāndǐng , qìhòu biànde gèngjiā hánlěng .",
        wordChips = listOf("越:Yuè", "往:wǎng", "山顶:shāndǐng", "，:,", "气候:qìhòu", "变得:biànde", "更加:gèngjiā", "寒冷:hánlěng", "。:."),
        correctAnswer = "越,往,山顶,，,气候,变得,更加,寒冷,。",
        illustrationRes = 0,
        audioToSpeak = "随着海拔逐渐升高，山顶的气温变得更加寒冷刺骨。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "穿上 这 件 大衣 ， 感觉 更加 暖和 。",
        targetPinyin = "Chuānshang zhè jiàn dàyī , gǎnjué gèngjiā nuǎnhuo .",
        targetTranslation = "Memakai mantel ini terasa jauh lebih hangat.",
        correctAnswer = "Chuānshang zhè jiàn dàyī , gǎnjué gèngjiā nuǎnhuo .\\n穿上 这 件 大衣 ， 感觉 更加 暖和 。",
        options = listOf(
            "Chuānshang zhè jiàn dàyī , gǎnjué gèngjiā nuǎnhuo .\\n穿上 这 件 大衣 ， 感觉 更加 暖和 。",
            "Hēxià zhè bēi rèchá , xīnqíng gèngjiā shūchàng .\\n喝下 这 杯 热茶 ， 心情 更加 舒畅 。",
            "Mànbù zhè tiáo xiǎojìng , bùlǚ gèngjiā qīngyíng .\\n漫步 这 条 小径 ， 步履 更加 轻盈 。"
        ),
        audioToSpeak = "穿上这件大衣，感觉更加暖和。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (更 -> makin lebih lagi)
    Exercise(
        id = "u49_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "更",
        targetPinyin = "gèng",
        targetTranslation = "makin",
        correctAnswer = "makin",
        audioToSpeak = "更",
        pictureOptions = listOf(
            PictureOption("u49_s5_p1_opt7_1", "makin", "", R.drawable.ic_weather_cold, true),
            PictureOption("u49_s5_p1_opt7_2", "matahari", "", R.drawable.ic_sun_noon, false),
            PictureOption("u49_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u49_s5_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (makin lebih -> gèng)
    Exercise(
        id = "u49_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makin / jauh lebih",
        sentenceWithBlank = "更 (________)",
        targetHanzi = "更",
        targetPinyin = "gèng",
        correctAnswer = "geng",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "更"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kamar ini cukup luas dan bersih.)
    Exercise(
        id = "u49_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamar ini lumayan cukup luas dan bersih rapi.",
        targetHanzi = "这 间 房间 挺 宽敞 干净 的 。",
        targetPinyin = "Zhè jiān fángjiān tǐng kuānchang gānjìng de .",
        wordChips = listOf("这:Zhè", "间:jiān", "房间:fángjiān", "挺:tǐng", "宽敞:kuānchang", "干净:gānjìng", "的:de", "。:."),
        correctAnswer = "这,间,房间,挺,宽敞,干净,的,。",
        audioToSpeak = "这间房间挺宽敞干净的。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Cukup & Makin)
    Exercise(
        id = "u49_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s5_p1_m10_1", "挺", "tǐng", "cukup lumayan"),
            MatchPairItem("u49_s5_p1_m10_2", "更", "gèng", "jauh lebih"),
            MatchPairItem("u49_s5_p1_m3", "大衣", "dàyī", "mantel"),
            MatchPairItem("u49_s5_p1_m4", "宽敞", "kuānchang", "lapang luas")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (好像 -> seolah-olah / tampak)
    Exercise(
        id = "u49_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好像",
        targetPinyin = "hǎoxiàng",
        targetTranslation = "tampaknya",
        correctAnswer = "tampaknya",
        audioToSpeak = "好像",
        pictureOptions = listOf(
            PictureOption("u49_s5_p2_opt1", "tampaknya", "", R.drawable.ic_weather_overcast_cloud, true),
            PictureOption("u49_s5_p2_opt2", "matahari", "", R.drawable.ic_sun_morning, false),
            PictureOption("u49_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Awan hitam kumpul tampaknya mau hujan lebat.)
    Exercise(
        id = "u49_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Awan hitam berkumpul, seolah-olah akan segera turun hujan lebat.",
        targetHanzi = "黑云 聚集 ， 好像 马上 要 下 大雨 。",
        targetPinyin = "Hēiyún jùjí , hǎoxiàng mǎshàng yào xià dàyǔ .",
        wordChips = listOf("黑云:Hēiyún", "聚集:jùjí", "，:,", "好像:hǎoxiàng", "马上:mǎshàng", "要:yào", "下:xià", "大雨:dàyǔ", "。:."),
        correctAnswer = "黑云,聚集,，,好像,马上,要,下,大雨,。",
        audioToSpeak = "天边聚集了厚厚的黑云，好像很快就要下雷阵雨了。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tampaknya & Terlihat)
    Exercise(
        id = "u49_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s5_p2_m1", "好像", "hǎoxiàng", "seolah-olah"),
            MatchPairItem("u49_s5_p2_m2", "看来", "kànlái", "rupanya terlihat"),
            MatchPairItem("u49_s5_p2_m3_1", "聚集", "jùjí", "berkumpul"),
            MatchPairItem("u49_s5_p2_m4", "登山", "dēngshān", "mendaki gunung")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (seolah-olah -> hǎoxiàng)
    Exercise(
        id = "u49_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tampaknya / seolah-olah",
        sentenceWithBlank = "好像 (________)",
        targetHanzi = "好像",
        targetPinyin = "hǎoxiàng",
        correctAnswer = "haoxiang",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "好像"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hujan reda, rupanya esok rencana naik gunung bisa jalan.",
        targetHanzi = "雨 停 了 ， 看来 明天 可以 登山 。",
        targetPinyin = "Yǔ tíng le , kànlái míngtiān kěyǐ dēngshān .",
        wordChips = listOf("雨:Yǔ", "停:tíng", "了:le", "，:,", "看来:kànlái", "明天:míngtiān", "可以:kěyǐ", "登山:dēngshān", "。:."),
        correctAnswer = "雨,停,了,，,看来,明天,可以,登山,。",
        illustrationRes = 0,
        audioToSpeak = "雨势已经彻底停歇了，看来明天的登山计划可以照常进行。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天晴 了 ， 看来 今天 不会 再 下雨 。",
        targetPinyin = "Tiānqíng le , kànlái jīntiān búhuì zài xiàyǔ .",
        targetTranslation = "Langit cerah, rupanya hari ini tak akan hujan lagi.",
        correctAnswer = "Tiānqíng le , kànlái jīntiān búhuì zài xiàyǔ .\\n天晴 了 ， 看来 今天 不会 再 下雨 。",
        options = listOf(
            "Tiānqíng le , kànlái jīntiān búhuì zài xiàyǔ .\\n天晴 了 ， 看来 今天 不会 再 下雨 。",
            "Fēngzhǐ le , kànlái jīnwǎn búhuì zài jiàngwēn .\\n风止 了 ， 看来 今晚 不会 再 降温 。",
            "Yúnkāi le , kànlái wǔhòu búhuì zài biàntiān .\\n云开 了 ， 看来 午后 不会 再 变天 。"
        ),
        audioToSpeak = "天晴了，看来今天不会再下雨。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (看来 -> rupanya terlihat)
    Exercise(
        id = "u49_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看来",
        targetPinyin = "kànlái",
        targetTranslation = "rupanya",
        correctAnswer = "rupanya",
        audioToSpeak = "看来",
        pictureOptions = listOf(
            PictureOption("u49_s5_p2_opt7_1", "rupanya", "", R.drawable.ic_weather_good, true),
            PictureOption("u49_s5_p2_opt7_2", "hujan", "", R.drawable.ic_weather_rain, false),
            PictureOption("u49_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u49_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (rupanya -> kànlái)
    Exercise(
        id = "u49_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rupanya terlihat",
        sentenceWithBlank = "看来 (________)",
        targetHanzi = "看来",
        targetPinyin = "kànlái",
        correctAnswer = "kanlai",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "看来"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia tersenyum seolah bunga mekar di musim semi.)
    Exercise(
        id = "u49_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tersenyum riang, bagaikan bunga mekar musim semi.",
        targetHanzi = "她 笑 得 好像 春天 的 鲜花 。",
        targetPinyin = "Tā xiào de hǎoxiàng chūntiān de xiānhuā .",
        wordChips = listOf("她:Tā", "笑:xiào", "得:de", "好像:hǎoxiàng", "春天:chūntiān", "的:de", "鲜花:xiānhuā", "。:."),
        correctAnswer = "她,笑,得,好像,春天,的,鲜花,。",
        audioToSpeak = "她笑得好像春天的鲜花。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Cuaca Empat Musim Bab 49)
    Exercise(
        id = "u49_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s5_p2_m10_1", "风", "fēng", "hembusan angin"),
            MatchPairItem("u49_s5_p2_m10_2", "四季", "sìjì", "empat musim"),
            MatchPairItem("u49_s5_p2_m3", "好像", "hǎoxiàng", "seolah-olah"),
            MatchPairItem("u49_s5_p2_m4", "看来", "kànlái", "rupanya terlihat")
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
    file_path = os.path.join(base_dir, f"Bab49Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab49Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab49Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 49 Stage 1 to 5 data files generated successfully!")
