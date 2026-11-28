#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 38 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Ragam Moda Transportasi Darat & Air (汽车, 自行车, 高铁, 船)
# =========================================================================
k1_p1_q4 = make_keys("qiche")
k1_p1_q8 = make_keys("zixingche")
k1_p2_q4 = make_keys("gaotie")
k1_p2_q8 = make_keys("chuan")

check_tokens("叔叔 刚 买 了 一 辆 白色 汽车 。", "Shūshu gāng mǎi le yí liàng báisè qìchē .")
check_tokens("在 城市 里 骑 自行车 很 方便 。", "Zài chéngshì lǐ qí zìxíngchē hěn fāngbiàn .")
check_tokens("他 每天 骑 自行车 去 公司 上班 。", "Tā měitiān qí zìxíngchē qù gōngsī shàngbān .")
check_tokens("他 每天 坐 地铁 去 公司 上班 。", "Tā měitiān zuò dìtiě qù gōngsī shàngbān .")
check_tokens("他 经常 乘 公交车 去 学校 上课 。", "Tā jīngcháng chéng gōngjiāochē qù xuéxiào shàngkè .")
check_tokens("爸爸 开 汽车 送 弟弟 去 学校 。", "Bàba kāi qìchē sòng dìdi qù xuéxiào .")

check_tokens("坐 高铁 只 需要 四 个 小时 。", "Zuò gāotiě zhǐ xūyào sì gè xiǎoshí .")
check_tokens("我们 坐 轮船 在 水面 看 夜景 。", "Wǒmen zuò lúnchuán zài shuǐmiàn kàn yèjǐng .")
check_tokens("中国 的 高铁 又 舒适 又 快捷 。", "Zhōngguó de gāotiě yòu shūshì yòu kuàijié .")
check_tokens("大 城市 的 地铁 又 便宜 又 准时 。", "Dà chéngshì de dìtiě yòu piányi yòu zhǔnshí .")
check_tokens("小 城镇 的 班车 又 安全 又 方便 。", "Xiǎo chéngzhèn de bānchē yòu ānquán yòu fāngbiàn .")
check_tokens("大 船 慢慢 向 大海 开去 。", "Dà chuán mànmàn xiàng dàhǎi kāiqù .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (汽车 -> mobil)
    Exercise(
        id = "u38_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        targetTranslation = "mobil",
        correctAnswer = "mobil",
        audioToSpeak = "汽车",
        pictureOptions = listOf(
            PictureOption("u38_s1_p1_opt1", "mobil", "", R.drawable.ic_trans_car, true),
            PictureOption("u38_s1_p1_opt2", "bus", "", R.drawable.ic_trans_bus, false),
            PictureOption("u38_s1_p1_opt3", "stasiun", "", R.drawable.ic_trans_train_station, false),
            PictureOption("u38_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Paman baru saja membeli mobil putih.)
    Exercise(
        id = "u38_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Paman baru saja membeli sebuah mobil putih.",
        targetHanzi = "叔叔 刚 买 了 一 辆 白色 汽车 。",
        targetPinyin = "Shūshu gāng mǎi le yí liàng báisè qìchē .",
        wordChips = listOf("叔叔:shūshu", "刚:gāng", "买:mǎi", "了:le", "一:yí", "辆:liàng", "白色:báisè", "汽车:qìchē", "。:."),
        correctAnswer = "叔叔,刚,买,了,一,辆,白色,汽车,。",
        audioToSpeak = "叔叔最近刚买了一辆崭新的白色汽车。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mobil & Sepeda)
    Exercise(
        id = "u38_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s1_p1_m1", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s1_p1_m2", "自行车", "zìxíngchē", "sepeda"),
            MatchPairItem("u38_s1_p1_m3", "白色", "báisè", "warna putih"),
            MatchPairItem("u38_s1_p1_m4", "方便", "fāngbiàn", "praktis / mudah")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (mobil -> qìchē)
    Exercise(
        id = "u38_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mobil",
        sentenceWithBlank = "汽车 (________)",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        correctAnswer = "qiche",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "汽车"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di kota bersepeda sangat praktis.",
        targetHanzi = "在 城市 里 骑 自行车 很 方便 。",
        targetPinyin = "Zài chéngshì lǐ qí zìxíngchē hěn fāngbiàn .",
        wordChips = listOf("在:zài", "城市:chéngshì", "里:lǐ", "骑:qí", "自行车:zìxíngchē", "很:hěn", "方便:fāngbiàn", "。:."),
        correctAnswer = "在,城市,里,骑,自行车,很,方便,。",
        illustrationRes = 0,
        audioToSpeak = "在城市里骑自行车很方便。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 每天 骑 自行车 去 公司 上班 。",
        targetPinyin = "Tā měitiān qí zìxíngchē qù gōngsī shàngbān .",
        targetTranslation = "Dia setiap hari bersepeda pergi bekerja di kantor.",
        correctAnswer = "Tā měitiān qí zìxíngchē qù gōngsī shàngbān .\\n他 每天 骑 自行车 去 公司 上班 。",
        options = listOf(
            "Tā měitiān qí zìxíngchē qù gōngsī shàngbān .\\n他 每天 骑 自行车 去 公司 上班 。",
            "Tā měitiān zuò dìtiě qù gōngsī shàngbān .\\n他 每天 坐 地铁 去 公司 上班 。",
            "Tā jīngcháng chéng gōngjiāochē qù xuéxiào shàngkè .\\n他 经常 乘 公交车 去 学校 上课 。"
        ),
        audioToSpeak = "他每天骑自行车去公司上班。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (自行车 -> sepeda)
    Exercise(
        id = "u38_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        targetTranslation = "sepeda",
        correctAnswer = "sepeda",
        audioToSpeak = "自行车",
        pictureOptions = listOf(
            PictureOption("u38_s1_p1_opt7_1", "sepeda", "", R.drawable.ic_trans_car, true),
            PictureOption("u38_s1_p1_opt7_2", "bus", "", R.drawable.ic_trans_bus, false),
            PictureOption("u38_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u38_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (sepeda -> zìxíngchē)
    Exercise(
        id = "u38_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepeda",
        sentenceWithBlank = "自行车 (________)",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        correctAnswer = "zixingche",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "自行车"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Ayah mengendarai mobil antar adik ke sekolah.)
    Exercise(
        id = "u38_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah mengendarai mobil mengantar adik ke sekolah.",
        targetHanzi = "爸爸 开 汽车 送 弟弟 去 学校 。",
        targetPinyin = "Bàba kāi qìchē sòng dìdi qù xuéxiào .",
        wordChips = listOf("爸爸:bàba", "开:kāi", "汽车:qìchē", "送:sòng", "弟弟:dìdi", "去:qù", "学校:xuéxiào", "。:."),
        correctAnswer = "爸爸,开,汽车,送,弟弟,去,学校,。",
        audioToSpeak = "爸爸开汽车送弟弟去学校。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mobil & Sepeda)
    Exercise(
        id = "u38_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s1_p1_m10_1", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s1_p1_m2", "自行车", "zìxíngchē", "sepeda"),
            MatchPairItem("u38_s1_p1_m3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u38_s1_p1_m4", "上班", "shàngbān", "berangkat kerja")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (高铁 -> kereta cepat)
    Exercise(
        id = "u38_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高铁",
        targetPinyin = "gāotiě",
        targetTranslation = "kereta cepat",
        correctAnswer = "kereta cepat",
        audioToSpeak = "高铁",
        pictureOptions = listOf(
            PictureOption("u38_s1_p2_opt1", "kereta cepat", "", R.drawable.ic_trans_train, true),
            PictureOption("u38_s1_p2_opt2", "mobil", "", R.drawable.ic_trans_car, false),
            PictureOption("u38_s1_p2_opt3", "stasiun", "", R.drawable.ic_trans_train_station, false),
            PictureOption("u38_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Naik kereta cepat hanya butuh empat jam.)
    Exercise(
        id = "u38_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Naik kereta cepat hanya butuh empat jam.",
        targetHanzi = "坐 高铁 只 需要 四 个 小时 。",
        targetPinyin = "Zuò gāotiě zhǐ xūyào sì gè xiǎoshí .",
        wordChips = listOf("坐:zuò", "高铁:gāotiě", "只:zhǐ", "需要:xūyào", "四:sì", "个:gè", "小时:xiǎoshí", "。:."),
        correctAnswer = "坐,高铁,只,需要,四,个,小时,。",
        audioToSpeak = "乘坐高铁只需要四个小时。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kereta Cepat & Kapal)
    Exercise(
        id = "u38_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s1_p2_m1", "高铁", "gāotiě", "kereta cepat"),
            MatchPairItem("u38_s1_p2_m2", "船", "chuán", "kapal / perahu"),
            MatchPairItem("u38_s1_p2_m3", "小时", "xiǎoshí", "jam"),
            MatchPairItem("u38_s1_p2_m4", "水面", "shuǐmiàn", "permukaan air")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kereta cepat -> gāotiě)
    Exercise(
        id = "u38_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kereta cepat",
        sentenceWithBlank = "高铁 (________)",
        targetHanzi = "高铁",
        targetPinyin = "gāotiě",
        correctAnswer = "gaotie",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "高铁"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami menaiki kapal di atas air melihat pemandangan malam.",
        targetHanzi = "我们 坐 轮船 在 水面 看 夜景 。",
        targetPinyin = "Wǒmen zuò lúnchuán zài shuǐmiàn kàn yèjǐng .",
        wordChips = listOf("我们:wǒmen", "坐:zuò", "轮船:lúnchuán", "在:zài", "水面:shuǐmiàn", "看:kàn", "夜景:yèjǐng", "。:."),
        correctAnswer = "我们,坐,轮船,在,水面,看,夜景,。",
        illustrationRes = 0,
        audioToSpeak = "我们坐上一艘轮船在江面上观赏夜景。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中国 的 高铁 又 舒适 又 快捷 。",
        targetPinyin = "Zhōngguó de gāotiě yòu shūshì yòu kuàijié .",
        targetTranslation = "Kereta cepat Tiongkok nyaman dan cepat.",
        correctAnswer = "Zhōngguó de gāotiě yòu shūshì yòu kuàijié .\\n中国 的 高铁 又 舒适 又 快捷 。",
        options = listOf(
            "Zhōngguó de gāotiě yòu shūshì yòu kuàijié .\\n中国 的 高铁 又 舒适 又 快捷 。",
            "Dà chéngshì de dìtiě yòu piányi yòu zhǔnshí .\\n大 城市 的 地铁 又 便宜 又 准时 。",
            "Xiǎo chéngzhèn de bānchē yòu ānquán yòu fāngbiàn .\\n小 城镇 的 班车 又 安全 又 方便 。"
        ),
        audioToSpeak = "中国的高铁又舒适又快捷。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (船 -> kapal / perahu)
    Exercise(
        id = "u38_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "船",
        targetPinyin = "chuán",
        targetTranslation = "kapal / perahu",
        correctAnswer = "kapal / perahu",
        audioToSpeak = "船",
        pictureOptions = listOf(
            PictureOption("u38_s1_p2_opt7_1", "kapal / perahu", "", R.drawable.ic_trans_train, true),
            PictureOption("u38_s1_p2_opt7_2", "mobil", "", R.drawable.ic_trans_car, false),
            PictureOption("u38_s1_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u38_s1_p2_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kapal -> chuán)
    Exercise(
        id = "u38_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kapal / perahu",
        sentenceWithBlank = "船 (________)",
        targetHanzi = "船",
        targetPinyin = "chuán",
        correctAnswer = "chuan",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "船"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kapal besar perlahan berlayar ke laut.)
    Exercise(
        id = "u38_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kapal besar perlahan berlayar menuju laut.",
        targetHanzi = "大 船 慢慢 向 大海 开去 。",
        targetPinyin = "Dà chuán mànmàn xiàng dàhǎi kāiqù .",
        wordChips = listOf("大:dà", "船:chuán", "慢慢:mànmàn", "向:xiàng", "大海:dàhǎi", "开去:kāiqù", "。:."),
        correctAnswer = "大,船,慢慢,向,大海,开去,。",
        audioToSpeak = "大船慢慢向大海开去。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kereta Cepat & Kapal)
    Exercise(
        id = "u38_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s1_p2_m10_1", "高铁", "gāotiě", "kereta cepat"),
            MatchPairItem("u38_s1_p2_m2", "船", "chuán", "kapal"),
            MatchPairItem("u38_s1_p2_m3", "大海", "dàhǎi", "laut lepas"),
            MatchPairItem("u38_s1_p2_m4", "夜景", "yèjǐng", "pemandangan malam")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Stasiun Transit, Mengendarai & Menjemput (站, 经过, 骑, 接)
# =========================================================================
k2_p1_q4 = make_keys("zhan")
k2_p1_q8 = make_keys("jingguo")
k2_p2_q4 = make_keys("qi")
k2_p2_q8 = make_keys("jie")

check_tokens("下 一 站 是 市中心 地铁 站 。", "Xià yí zhàn shì shìzhōngxīn dìtiě zhàn .")
check_tokens("这 趟 车 会 经过 两 座 城市 。", "Zhè tàng chē huì jīngguò liǎng zuò chéngshì .")
check_tokens("公交车 停 在 学校 车站 门前 。", "Gōngjiāochē tíng zài xuéxiào chēzhàn ménqián .")
check_tokens("出租车 停 在 医院 门口 右侧 。", "Chūzūchē tíng zài yīyuàn ménkǒu yòucè .")
check_tokens("小 轿车 停 在 宾馆 停车场 里 。", "Xiǎo jiàochē tíng zài bīnguǎn tíngchēchǎng lǐ .")
check_tokens("我们 走路 经过 了 那个 小 花园 。", "Wǒmen zǒulù jīngguò le nàge xiǎo huāyuán .")

check_tokens("他 每天 骑车 去 学校 上课 。", "Tā měitiān qíchē qù xuéxiào shàngkè .")
check_tokens("爸爸 开车 去 机场 接 回来 的 姑姑 。", "Bàba kāichē qù jīchǎng jiē huílái de gūgu .")
check_tokens("今天 下午 我 去 火车站 接 朋友 。", "Jīntiān xiàwǔ wǒ qù huǒchēzhàn jiē péngyou .")
check_tokens("明天 上午 他 去 汽车站 送 同学 。", "Míngtiān shàngwǔ tā qù qìchēzhàn sòng tóngxué .")
check_tokens("后天 傍晚 我们 去 机场 迎 客人 。", "Hòutiān bàngwǎn wǒmen qù jīchǎng yíng kèrén .")
check_tokens("爷爷 骑 自行车 去 菜市场 买 菜 。", "Yéye qí zìxíngchē qù càishìchǎng mǎi cài .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (站 -> stasiun / halte)
    Exercise(
        id = "u38_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "站",
        targetPinyin = "zhàn",
        targetTranslation = "stasiun / halte",
        correctAnswer = "stasiun / halte",
        audioToSpeak = "站",
        pictureOptions = listOf(
            PictureOption("u38_s2_p1_opt1", "stasiun / halte", "", R.drawable.ic_trans_train_station, true),
            PictureOption("u38_s2_p1_opt2", "mobil", "", R.drawable.ic_trans_car, false),
            PictureOption("u38_s2_p1_opt3", "kereta", "", R.drawable.ic_trans_train, false),
            PictureOption("u38_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pemberhentian stasiun berikutnya adalah pusat kota.)
    Exercise(
        id = "u38_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemberhentian berikutnya adalah stasiun MRT pusat kota.",
        targetHanzi = "下 一 站 是 市中心 地铁 站 。",
        targetPinyin = "Xià yí zhàn shì shìzhōngxīn dìtiě zhàn .",
        wordChips = listOf("下:xià", "一:yí", "站:zhàn", "是:shì", "市中心:shìzhōngxīn", "地铁:dìtiě", "站:zhàn", "。:."),
        correctAnswer = "下,一,站,是,市中心,地铁,站,。",
        audioToSpeak = "下一站就是市中心最大的换乘地铁站。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Stasiun & Melewati)
    Exercise(
        id = "u38_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s2_p1_m1", "站", "zhàn", "stasiun / halte"),
            MatchPairItem("u38_s2_p1_m2", "经过", "jīngguò", "melewati"),
            MatchPairItem("u38_s2_p1_m3", "地铁", "dìtiě", "kereta bawah tanah"),
            MatchPairItem("u38_s2_p1_m4", "城市", "chéngshì", "kota")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (stasiun -> zhàn)
    Exercise(
        id = "u38_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "stasiun / halte",
        sentenceWithBlank = "站 (________)",
        targetHanzi = "站",
        targetPinyin = "zhàn",
        correctAnswer = "zhan",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "站"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kereta ini akan melewati dua buah kota.",
        targetHanzi = "这 趟 车 会 经过 两 座 城市 。",
        targetPinyin = "Zhè tàng chē huì jīngguò liǎng zuò chéngshì .",
        wordChips = listOf("这:zhè", "趟:tàng", "车:chē", "会:huì", "经过:jīngguò", "两:liǎng", "座:zuò", "城市:chéngshì", "。:."),
        correctAnswer = "这,趟,车,会,经过,两,座,城市,。",
        illustrationRes = 0,
        audioToSpeak = "这趟高铁中途会经过两座城市。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公交车 停 在 学校 车站 门前 。",
        targetPinyin = "Gōngjiāochē tíng zài xuéxiào chēzhàn ménqián .",
        targetTranslation = "Bus umum berhenti di depan halte sekolah.",
        correctAnswer = "Gōngjiāochē tíng zài xuéxiào chēzhàn ménqián .\\n公交车 停 在 学校 车站 门前 。",
        options = listOf(
            "Gōngjiāochē tíng zài xuéxiào chēzhàn ménqián .\\n公交车 停 在 学校 车站 门前 。",
            "Chūzūchē tíng zài yīyuàn ménkǒu yòucè .\\n出租车 停 在 医院 门口 右侧 。",
            "Xiǎo jiàochē tíng zài bīnguǎn tíngchēchǎng lǐ .\\n小 轿车 停 在 宾馆 停车场 里 。"
        ),
        audioToSpeak = "公交车停在学校车站门前。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (经过 -> melewati)
    Exercise(
        id = "u38_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经过",
        targetPinyin = "jīngguò",
        targetTranslation = "melewati",
        correctAnswer = "melewati",
        audioToSpeak = "经过",
        pictureOptions = listOf(
            PictureOption("u38_s2_p1_opt7_1", "melewati", "", R.drawable.ic_trans_bus, true),
            PictureOption("u38_s2_p1_opt7_2", "stasiun", "", R.drawable.ic_trans_train_station, false),
            PictureOption("u38_s2_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u38_s2_p1_opt7_4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (melewati -> jīngguò)
    Exercise(
        id = "u38_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melewati",
        sentenceWithBlank = "经过 (________)",
        targetHanzi = "经过",
        targetPinyin = "jīngguò",
        correctAnswer = "jingguo",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "经过"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kami berjalan kaki melewati taman kecil itu.)
    Exercise(
        id = "u38_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berjalan kaki melewati taman kecil itu.",
        targetHanzi = "我们 走路 经过 了 那个 小 花园 。",
        targetPinyin = "Wǒmen zǒulù jīngguò le nàge xiǎo huāyuán .",
        wordChips = listOf("我们:wǒmen", "走路:zǒulù", "经过:jīngguò", "了:le", "那个:nàge", "小:xiǎo", "花园:huāyuán", "。:."),
        correctAnswer = "我们,走路,经过,了,那个,小,花园,。",
        audioToSpeak = "我们走路经过了那个小花园。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Stasiun & Melewati)
    Exercise(
        id = "u38_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s2_p1_m10_1", "站", "zhàn", "stasiun"),
            MatchPairItem("u38_s2_p1_m2", "经过", "jīngguò", "melewati"),
            MatchPairItem("u38_s2_p1_m3", "公交车", "gōngjiāochē", "bus umum"),
            MatchPairItem("u38_s2_p1_m4", "花园", "huāyuán", "taman bunga")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (骑 -> mengendarai)
    Exercise(
        id = "u38_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骑",
        targetPinyin = "qí",
        targetTranslation = "mengendarai",
        correctAnswer = "mengendarai",
        audioToSpeak = "骑",
        pictureOptions = listOf(
            PictureOption("u38_s2_p2_opt1", "mengendarai", "", R.drawable.ic_trans_car, true),
            PictureOption("u38_s2_p2_opt2", "menjemput", "", R.drawable.ic_two_friends, false),
            PictureOption("u38_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u38_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dia setiap hari bersepeda ke sekolah.)
    Exercise(
        id = "u38_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia setiap hari mengendarai sepeda ke sekolah.",
        targetHanzi = "他 每天 骑车 去 学校 上课 。",
        targetPinyin = "Tā měitiān qíchē qù xuéxiào shàngkè .",
        wordChips = listOf("他:tā", "每天:měitiān", "骑车:qíchē", "去:qù", "学校:xuéxiào", "上课:shàngkè", "。:."),
        correctAnswer = "他,每天,骑车,去,学校,上课,。",
        audioToSpeak = "他每天骑车去学校上课。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mengendarai & Menjemput)
    Exercise(
        id = "u38_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s2_p2_m1", "骑", "qí", "mengendarai"),
            MatchPairItem("u38_s2_p2_m2", "接", "jiē", "menjemput"),
            MatchPairItem("u38_s2_p2_m3", "机场", "jīchǎng", "bandara"),
            MatchPairItem("u38_s2_p2_m4", "姑姑", "gūgu", "bibi")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (mengendarai -> qí)
    Exercise(
        id = "u38_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengendarai",
        sentenceWithBlank = "骑 (________)",
        targetHanzi = "骑",
        targetPinyin = "qí",
        correctAnswer = "qi",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "骑"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah menyetir ke bandara menjemput bibi yang pulang.",
        targetHanzi = "爸爸 开车 去 机场 接 回来 的 姑姑 。",
        targetPinyin = "Bàba kāichē qù jīchǎng jiē huílái de gūgu .",
        wordChips = listOf("爸爸:bàba", "开车:kāichē", "去:qù", "机场:jīchǎng", "接:jiē", "回来:huílái", "的:de", "姑姑:gūgu", "。:."),
        correctAnswer = "爸爸,开车,去,机场,接,回来,的,姑姑,。",
        illustrationRes = 0,
        audioToSpeak = "爸爸开车去首都机场接从国外回来的姑姑。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 下午 我 去 火车站 接 朋友 。",
        targetPinyin = "Jīntiān xiàwǔ wǒ qù huǒchēzhàn jiē péngyou .",
        targetTranslation = "Sore ini saya pergi ke stasiun kereta menjemput teman.",
        correctAnswer = "Jīntiān xiàwǔ wǒ qù huǒchēzhàn jiē péngyou .\\n今天 下午 我 去 火车站 接 朋友 。",
        options = listOf(
            "Jīntiān xiàwǔ wǒ qù huǒchēzhàn jiē péngyou .\\n今天 下午 我 去 火车站 接 朋友 。",
            "Míngtiān shàngwǔ tā qù qìchēzhàn sòng tóngxué .\\n明天 上午 他 去 汽车站 送 同学 。",
            "Hòutiān bàngwǎn wǒmen qù jīchǎng yíng kèrén .\\n后天 傍晚 我们 去 机场 迎 客人 。"
        ),
        audioToSpeak = "今天下午我去火车站接朋友。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (接 -> menjemput)
    Exercise(
        id = "u38_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接",
        targetPinyin = "jiē",
        targetTranslation = "menjemput",
        correctAnswer = "menjemput",
        audioToSpeak = "接",
        pictureOptions = listOf(
            PictureOption("u38_s2_p2_opt7_1", "menjemput", "", R.drawable.ic_two_friends, true),
            PictureOption("u38_s2_p2_opt7_2", "mobil", "", R.drawable.ic_trans_car, false),
            PictureOption("u38_s2_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u38_s2_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (menjemput -> jiē)
    Exercise(
        id = "u38_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjemput",
        sentenceWithBlank = "接 (________)",
        targetHanzi = "接",
        targetPinyin = "jiē",
        correctAnswer = "jie",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "接"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kakek mengendarai sepeda ke pasar sayur.)
    Exercise(
        id = "u38_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek bersepeda ke pasar membeli sayur.",
        targetHanzi = "爷爷 骑 自行车 去 菜市场 买 菜 。",
        targetPinyin = "Yéye qí zìxíngchē qù càishìchǎng mǎi cài .",
        wordChips = listOf("爷爷:yéye", "骑:qí", "自行车:zìxíngchē", "去:qù", "菜市场:càishìchǎng", "买:mǎi", "菜:cài", "。:."),
        correctAnswer = "爷爷,骑,自行车,去,菜市场,买,菜,。",
        audioToSpeak = "爷爷骑自行车去菜市场买菜。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mengendarai & Menjemput)
    Exercise(
        id = "u38_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s2_p2_m10_1", "骑", "qí", "mengendarai"),
            MatchPairItem("u38_s2_p2_m10_2", "接", "jiē", "menjemput"),
            MatchPairItem("u38_s2_p2_m3", "火车站", "huǒchēzhàn", "stasiun kereta"),
            MatchPairItem("u38_s2_p2_m4", "买菜", "mǎicài", "beli sayur")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Keberangkatan, Meninggalkan & Keterlambatan (起飞, 离开, 出发, 迟到)
# =========================================================================
k3_p1_q4 = make_keys("qifei")
k3_p1_q8 = make_keys("likai")
k3_p2_q4 = make_keys("chufa")
k3_p2_q8 = make_keys("chidao")

check_tokens("飞机 二十 分钟 后 准时 起飞 。", "Fēijī èrshí fēnzhōng hòu zhǔnshí qǐfēi .")
check_tokens("大学 毕业 后 ， 他 离开 了 母校 。", "Dàxué bìyè hòu , tā líkāi le mǔxiào .")
check_tokens("飞 往 北京 的 航班 准时 起飞 了 。", "Fēi wǎng Běijīng de hángbān zhǔnshí qǐfēi le .")
check_tokens("开 往 上海 的 列车 准时 出发 了 。", "Kāi wǎng Shànghǎi de lièchē zhǔnshí chūfā le .")
check_tokens("驶 往 广州 的 轮船 准时 离港 了 。", "Shǐ wǎng Guǎngzhōu de lúnchuán zhǔnshí lígǎng le .")
check_tokens("火车 慢慢 离开 了 站台 。", "Huǒchē mànmàn líkāi le zhàntái .")

check_tokens("清晨 六 点 他们 集合 出发 。", "Qīngchén liù diǎn tāmen jíhé chūfā .")
check_tokens("路上 严重 堵车 导致 他 上班 迟到 了 。", "Lùshang yánzhòng dǔchē dǎozhì tā shàngbān chídào le .")
check_tokens("快点 出发 吧 ， 上课 别 迟到 了 。", "Kuàidiǎn chūfā ba , shàngkè bié chídào le .")
check_tokens("快点 整理 吧 ， 开会 别 耽误 了 。", "Kuàidiǎn zhěnglǐ ba , kāihuì bié dānwù le .")
check_tokens("快点 跑动 吧 ， 比武 别 落后 了 。", "Kuàidiǎn pǎodòng ba , bǐwǔ bié luòhòu le .")
check_tokens("大家 准备 好 了 ， 马上 出发 。", "Dàjiā zhǔnbèi hǎo le , mǎshàng chūfā .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (起飞 -> lepas landas)
    Exercise(
        id = "u38_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起飞",
        targetPinyin = "qǐfēi",
        targetTranslation = "lepas landas",
        correctAnswer = "lepas landas",
        audioToSpeak = "起飞",
        pictureOptions = listOf(
            PictureOption("u38_s3_p1_opt1", "lepas landas", "", R.drawable.ic_tour_airplane_fly, true),
            PictureOption("u38_s3_p1_opt2", "mobil", "", R.drawable.ic_trans_car, false),
            PictureOption("u38_s3_p1_opt3", "stasiun", "", R.drawable.ic_trans_train_station, false),
            PictureOption("u38_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pesawat lepas landas 20 menit lagi.)
    Exercise(
        id = "u38_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pesawat akan tepat waktu lepas landas 20 menit lagi.",
        targetHanzi = "飞机 二十 分钟 后 准时 起飞 。",
        targetPinyin = "Fēijī èrshí fēnzhōng hòu zhǔnshí qǐfēi .",
        wordChips = listOf("飞机:fēijī", "二十:èrshí", "分钟:fēnzhōng", "后:hòu", "准时:zhǔnshí", "起飞:qǐfēi", "。:."),
        correctAnswer = "飞机,二十,分钟,后,准时,起飞,。",
        audioToSpeak = "飞机将在二十分钟后准时起飞。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lepas Landas & Meninggalkan)
    Exercise(
        id = "u38_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s3_p1_m1", "起飞", "qǐfēi", "lepas landas"),
            MatchPairItem("u38_s3_p1_m2", "离开", "líkāi", "meninggalkan"),
            MatchPairItem("u38_s3_p1_m3", "毕业", "bìyè", "lulus"),
            MatchPairItem("u38_s3_p1_m4", "母校", "mǔxiào", "almamater")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (lepas landas -> qǐfēi)
    Exercise(
        id = "u38_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lepas landas",
        sentenceWithBlank = "起飞 (________)",
        targetHanzi = "起飞",
        targetPinyin = "qǐfēi",
        correctAnswer = "qifei",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "起飞"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah lulus kuliah dia meninggalkan almamaternya.",
        targetHanzi = "大学 毕业 后 ， 他 离开 了 母校 。",
        targetPinyin = "Dàxué bìyè hòu , tā líkāi le mǔxiào .",
        wordChips = listOf("大学:dàxué", "毕业:bìyè", "后:hòu", "，:,", "他:tā", "离开:líkāi", "了:le", "母校:mǔxiào", "。:."),
        correctAnswer = "大学,毕业,后,，,他,离开,了,母校,。",
        illustrationRes = 0,
        audioToSpeak = "大学毕业后，他依依不舍地离开了母校。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "飞 往 北京 的 航班 准时 起飞 了 。",
        targetPinyin = "Fēi wǎng Běijīng de hángbān zhǔnshí qǐfēi le .",
        targetTranslation = "Penerbangan ke Beijing sudah lepas landas tepat waktu.",
        correctAnswer = "Fēi wǎng Běijīng de hángbān zhǔnshí qǐfēi le .\\n飞 往 北京 的 航班 准时 起飞 了 。",
        options = listOf(
            "Fēi wǎng Běijīng de hángbān zhǔnshí qǐfēi le .\\n飞 往 北京 的 航班 准时 起飞 了 。",
            "Kāi wǎng Shànghǎi de lièchē zhǔnshí chūfā le .\\n开 往 上海 的 列车 准时 出发 了 。",
            "Shǐ wǎng Guǎngzhōu de lúnchuán zhǔnshí lígǎng le .\\n驶 往 广州 的 轮船 准时 离港 了 。"
        ),
        audioToSpeak = "飞往北京的航班准时起飞了。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (离开 -> meninggalkan)
    Exercise(
        id = "u38_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "离开",
        targetPinyin = "líkāi",
        targetTranslation = "meninggalkan",
        correctAnswer = "meninggalkan",
        audioToSpeak = "离开",
        pictureOptions = listOf(
            PictureOption("u38_s3_p1_opt7_1", "meninggalkan", "", R.drawable.ic_two_friends, true),
            PictureOption("u38_s3_p1_opt7_2", "stasiun", "", R.drawable.ic_trans_train_station, false),
            PictureOption("u38_s3_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u38_s3_p1_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (meninggalkan -> líkāi)
    Exercise(
        id = "u38_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meninggalkan",
        sentenceWithBlank = "离开 (________)",
        targetHanzi = "离开",
        targetPinyin = "líkāi",
        correctAnswer = "likai",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "离开"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kereta api perlahan meninggalkan peron.)
    Exercise(
        id = "u38_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kereta api perlahan meninggalkan peron.",
        targetHanzi = "火车 慢慢 离开 了 站台 。",
        targetPinyin = "Huǒchē mànmàn líkāi le zhàntái .",
        wordChips = listOf("火车:huǒchē", "慢慢:mànmàn", "离开:líkāi", "了:le", "站台:zhàntái", "。:."),
        correctAnswer = "火车,慢慢,离开,了,站台,。",
        audioToSpeak = "火车慢慢离开了站台。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lepas Landas & Pergi)
    Exercise(
        id = "u38_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s3_p1_m10_1", "起飞", "qǐfēi", "lepas landas"),
            MatchPairItem("u38_s3_p1_m2", "离开", "líkāi", "meninggalkan"),
            MatchPairItem("u38_s3_p1_m3", "航班", "hángbān", "penerbangan"),
            MatchPairItem("u38_s3_p1_m4", "准时", "zhǔnshí", "tepat waktu")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (出发 -> berangkat)
    Exercise(
        id = "u38_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出发",
        targetPinyin = "chūfā",
        targetTranslation = "berangkat",
        correctAnswer = "berangkat",
        audioToSpeak = "出发",
        pictureOptions = listOf(
            PictureOption("u38_s3_p2_opt1", "berangkat", "", R.drawable.ic_trans_car, true),
            PictureOption("u38_s3_p2_opt2", "stasiun", "", R.drawable.ic_trans_train_station, false),
            PictureOption("u38_s3_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u38_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pagi jam enam mereka berangkat.)
    Exercise(
        id = "u38_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pagi jam enam mereka berkumpul dan berangkat.",
        targetHanzi = "清晨 六 点 他们 集合 出发 。",
        targetPinyin = "Qīngchén liù diǎn tāmen jíhé chūfā .",
        wordChips = listOf("清晨:qīngchén", "六:liù", "点:diǎn", "他们:tāmen", "集合:jíhé", "出发:chūfā", "。:."),
        correctAnswer = "清晨,六,点,他们,集合,出发,。",
        audioToSpeak = "登山队员们清晨六点准时在山脚集合出发。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Berangkat & Terlambat)
    Exercise(
        id = "u38_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s3_p2_m1", "出发", "chūfā", "berangkat"),
            MatchPairItem("u38_s2_p2_m2", "迟到", "chídào", "terlambat"),
            MatchPairItem("u38_s3_p2_m3", "堵车", "dǔchē", "macet"),
            MatchPairItem("u38_s3_p2_m4", "上班", "shàngbān", "masuk kerja")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (berangkat -> chūfā)
    Exercise(
        id = "u38_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berangkat",
        sentenceWithBlank = "出发 (________)",
        targetHanzi = "出发",
        targetPinyin = "chūfā",
        correctAnswer = "chufa",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "出发"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Macet parah menyebabkan dia terlambat kerja.",
        targetHanzi = "路上 严重 堵车 导致 他 上班 迟到 了 。",
        targetPinyin = "Lùshang yánzhòng dǔchē dǎozhì tā shàngbān chídào le .",
        wordChips = listOf("路上:lùshang", "严重:yánzhòng", "堵车:dǔchē", "导致:dǎozhì", "他:tā", "上班:shàngbān", "迟到:chídào", "了:le", "。:."),
        correctAnswer = "路上,严重,堵车,导致,他,上班,迟到,了,。",
        illustrationRes = 0,
        audioToSpeak = "今天早晨马路上严重堵车，导致他上班迟到了。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快点 出发 吧 ， 上课 别 迟到 了 。",
        targetPinyin = "Kuàidiǎn chūfā ba , shàngkè bié chídào le .",
        targetTranslation = "Cepat berangkat, masuk kelas jangan terlambat.",
        correctAnswer = "Kuàidiǎn chūfā ba , shàngkè bié chídào le .\\n快点 出发 吧 ， 上课 别 迟到 了 。",
        options = listOf(
            "Kuàidiǎn chūfā ba , shàngkè bié chídào le .\\n快点 出发 吧 ， 上课 别 迟到 了 。",
            "Kuàidiǎn zhěnglǐ ba , kāihuì bié dānwù le .\\n快点 整理 吧 ， 开会 别 耽误 了 。",
            "Kuàidiǎn pǎodòng ba , bǐwǔ bié luòhòu le .\\n快点 跑动 吧 ， 比武 别 落后 了 。"
        ),
        audioToSpeak = "快点出发吧，上课别迟到了。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (迟到 -> terlambat)
    Exercise(
        id = "u38_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迟到",
        targetPinyin = "chídào",
        targetTranslation = "terlambat",
        correctAnswer = "terlambat",
        audioToSpeak = "迟到",
        pictureOptions = listOf(
            PictureOption("u38_s3_p2_opt7_1", "terlambat", "", R.drawable.art_child_boy, true),
            PictureOption("u38_s3_p2_opt7_2", "mobil", "", R.drawable.ic_trans_car, false),
            PictureOption("u38_s3_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u38_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (terlambat -> chídào)
    Exercise(
        id = "u38_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terlambat",
        sentenceWithBlank = "迟到 (________)",
        targetHanzi = "迟到",
        targetPinyin = "chídào",
        correctAnswer = "chidao",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "迟到"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Semua siap, kita segera berangkat.)
    Exercise(
        id = "u38_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang sudah siap, kita segera berangkat.",
        targetHanzi = "大家 准备 好 了 ， 马上 出发 。",
        targetPinyin = "Dàjiā zhǔnbèi hǎo le , mǎshàng chūfā .",
        wordChips = listOf("大家:dàjiā", "准备:zhǔnbèi", "好:hǎo", "了:le", "，:,", "马上:mǎshàng", "出发:chūfā", "。:."),
        correctAnswer = "大家,准备,好,了,，,马上,出发,。",
        audioToSpeak = "大家准备好了，马上出发。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Berangkat & Telat)
    Exercise(
        id = "u38_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s3_p2_m10_1", "出发", "chūfā", "berangkat"),
            MatchPairItem("u38_s3_p2_m10_2", "迟到", "chídào", "terlambat"),
            MatchPairItem("u38_s3_p2_m3", "马上", "mǎshàng", "segera"),
            MatchPairItem("u38_s3_p2_m4", "上课", "shàngkè", "masuk kelas")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Kemudahan Akses, Pengemudi & Sinyal Jalan (方便, 辆, 司机, 红绿灯)
# =========================================================================
k4_p1_q4 = make_keys("fangbian")
k4_p1_q8 = make_keys("liang")
k4_p2_q4 = make_keys("siji")
k4_p2_q8 = make_keys("honglvdeng")

check_tokens("住 在 地铁站 旁边 购物 非常 方便 。", "Zhù zài dìtiězhàn pángbiān gòuwù fēicháng fāngbiàn .")
check_tokens("路边 停放 着 一 辆 黑色 汽车 。", "Lùbiān tíngfàng zhe yí liàng hēisè qìchē .")
check_tokens("这 辆 自行车 骑 起来 很 方便 。", "Zhè liàng zìxíngchē qí qǐlái hěn fāngbiàn .")
check_tokens("那 辆 公共汽车 坐 起来 很 舒服 。", "Nà liàng gōnggòngqìchē zuò qǐlái hěn shūfu .")
check_tokens("这 部 智能手机 用 起来 很 顺手 。", "Zhè bù zhìnéngshǒujī yòng qǐlái hěn shùnshǒu .")
check_tokens("公司 新 买 了 两 辆 商务车 。", "Gōngsī xīn mǎi le liǎng liàng shāngwùchē .")

check_tokens("出租车 司机 师傅 对 道路 很 熟悉 。", "Chūzūchē sījī shīfu duì dàolù hěn shúxī .")
check_tokens("开车 过 路口 要 看清 红绿灯 。", "Kāichē guò lùkǒu yào kànqīng hóng-lǜdēng .")
check_tokens("前面 路口 的 红绿灯 变成 红灯 了 。", "Qiánmiàn lùkǒu de hóng-lǜdēng biànchéng hóngdēng le .")
check_tokens("前面 车站 的 指示牌 变成 绿灯 了 。", "Qiánmiàn chēzhàn de zhǐshìpái biànchéng lǜdēng le .")
check_tokens("前面 桥梁 的 警示灯 闪烁 黄灯 了 。", "Qiánmiàn qiáoliáng de jǐngshìdēng shǎnshuò huángdēng le .")
check_tokens("司机 提醒 乘客 抓好 车 上 扶手 。", "Sījī tíxǐng chéngkè zhuāhǎo chē shang fúshou .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (方便 -> praktis)
    Exercise(
        id = "u38_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方便",
        targetPinyin = "fāngbiàn",
        targetTranslation = "praktis",
        correctAnswer = "praktis",
        audioToSpeak = "方便",
        pictureOptions = listOf(
            PictureOption("u38_s4_p1_opt1", "praktis", "", R.drawable.art_fam_home, true),
            PictureOption("u38_s4_p1_opt2", "stasiun", "", R.drawable.ic_trans_train_station, false),
            PictureOption("u38_s4_p1_opt3", "mobil", "", R.drawable.ic_trans_car, false),
            PictureOption("u38_s4_p1_opt4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Tinggal dekat stasiun MRT belanja praktis.)
    Exercise(
        id = "u38_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tinggal di dekat stasiun MRT berbelanja sangat praktis.",
        targetHanzi = "住 在 地铁站 旁边 购物 非常 方便 。",
        targetPinyin = "Zhù zài dìtiězhàn pángbiān gòuwù fēicháng fāngbiàn .",
        wordChips = listOf("住:zhù", "在:zài", "地铁站:dìtiězhàn", "旁边:pángbiān", "购物:gòuwù", "非常:fēicháng", "方便:fāngbiàn", "。:."),
        correctAnswer = "住,在,地铁站,旁边,购物,非常,方便,。",
        audioToSpeak = "住在地铁站旁边出门买东西非常方便。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Praktis & Satuan Kendaraan)
    Exercise(
        id = "u38_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s4_p1_m1", "方便", "fāngbiàn", "praktis / mudah"),
            MatchPairItem("u38_s4_p1_m2", "辆", "liàng", "unit kendaraan"),
            MatchPairItem("u38_s4_p1_m3", "旁边", "pángbiān", "di samping"),
            MatchPairItem("u38_s4_p1_m4", "停放", "tíngfàng", "diparkir")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (praktis -> fāngbiàn)
    Exercise(
        id = "u38_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "praktis / mudah",
        sentenceWithBlank = "方便 (________)",
        targetHanzi = "方便",
        targetPinyin = "fāngbiàn",
        correctAnswer = "fangbian",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "方便"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di pinggir jalan terparkir satu unit mobil hitam.",
        targetHanzi = "路边 停放 着 一 辆 黑色 汽车 。",
        targetPinyin = "Lùbiān tíngfàng zhe yí liàng hēisè qìchē .",
        wordChips = listOf("路边:lùbiān", "停放:tíngfàng", "着:zhe", "一:yí", "辆:liàng", "黑色:hēisè", "汽车:qìchē", "。:."),
        correctAnswer = "路边,停放,着,一,辆,黑色,汽车,。",
        illustrationRes = 0,
        audioToSpeak = "马路边停放着一辆黑色的家用小汽车。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 辆 自行车 骑 起来 很 方便 。",
        targetPinyin = "Zhè liàng zìxíngchē qí qǐlái hěn fāngbiàn .",
        targetTranslation = "Sepeda ini dikendarai sangat praktis.",
        correctAnswer = "Zhè liàng zìxíngchē qí qǐlái hěn fāngbiàn .\\n这 辆 自行车 骑 起来 很 方便 。",
        options = listOf(
            "Zhè liàng zìxíngchē qí qǐlái hěn fāngbiàn .\\n这 辆 自行车 骑 起来 很 方便 。",
            "Nà liàng gōnggòngqìchē zuò qǐlái hěn shūfu .\\n那 辆 公共汽车 坐 起来 很 舒服 。",
            "Zhè bù zhìnéngshǒujī yòng qǐlái hěn shùnshǒu .\\n这 部 智能手机 用 起来 很 顺手 。"
        ),
        audioToSpeak = "这辆自行车骑起来很方便。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (辆 -> satuan kendaraan)
    Exercise(
        id = "u38_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辆",
        targetPinyin = "liàng",
        targetTranslation = "unit kendaraan",
        correctAnswer = "unit kendaraan",
        audioToSpeak = "辆",
        pictureOptions = listOf(
            PictureOption("u38_s4_p1_opt7_1", "unit kendaraan", "", R.drawable.ic_trans_car, true),
            PictureOption("u38_s4_p1_opt7_2", "bus", "", R.drawable.ic_trans_bus, false),
            PictureOption("u38_s4_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u38_s4_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (satuan kendaraan -> liàng)
    Exercise(
        id = "u38_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unit kendaraan",
        sentenceWithBlank = "辆 (________)",
        targetHanzi = "辆",
        targetPinyin = "liàng",
        correctAnswer = "liang",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "辆"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Perusahaan baru membeli dua unit mobil.)
    Exercise(
        id = "u38_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan baru membeli dua unit mobil niaga.",
        targetHanzi = "公司 新 买 了 两 辆 商务车 。",
        targetPinyin = "Gōngsī xīn mǎi le liǎng liàng shāngwùchē .",
        wordChips = listOf("公司:gōngsī", "新:xīn", "买:mǎi", "了:le", "两:liǎng", "辆:liàng", "商务车:shāngwùchē", "。:."),
        correctAnswer = "公司,新,买,了,两,辆,商务车,。",
        audioToSpeak = "公司新买了两辆商务车。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Praktis & Satuan)
    Exercise(
        id = "u38_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s4_p1_m10_1", "方便", "fāngbiàn", "praktis"),
            MatchPairItem("u38_s4_p1_m2", "辆", "liàng", "unit kendaraan"),
            MatchPairItem("u38_s4_p1_m3", "商务车", "shāngwùchē", "mobil niaga"),
            MatchPairItem("u38_s4_p1_m4", "购物", "gòuwù", "berbelanja")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (司机 -> supir / pengemudi)
    Exercise(
        id = "u38_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "司机",
        targetPinyin = "sījī",
        targetTranslation = "supir",
        correctAnswer = "supir",
        audioToSpeak = "司机",
        pictureOptions = listOf(
            PictureOption("u38_s4_p2_opt1", "supir", "", R.drawable.art_person_guru, true),
            PictureOption("u38_s4_p2_opt2", "mobil", "", R.drawable.ic_trans_car, false),
            PictureOption("u38_s4_p2_opt3", "stasiun", "", R.drawable.ic_trans_train_station, false),
            PictureOption("u38_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pak supir taksi sangat hafal jalan.)
    Exercise(
        id = "u38_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pak supir taksi sangat akrab dengan jalanan.",
        targetHanzi = "出租车 司机 师傅 对 道路 很 熟悉 。",
        targetPinyin = "Chūzūchē sījī shīfu duì dàolù hěn shúxī .",
        wordChips = listOf("出租车:chūzūchē", "司机:sījī", "师傅:shīfu", "对:duì", "道路:dàolù", "很:hěn", "熟悉:shúxī", "。:."),
        correctAnswer = "出租车,司机,师傅,对,道路,很,熟悉,。",
        audioToSpeak = "出租车司机师傅对道路很熟悉。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Supir & Lampu Lalu Lintas)
    Exercise(
        id = "u38_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s4_p2_m1", "司机", "sījī", "supir / pengemudi"),
            MatchPairItem("u38_s4_p2_m2", "红绿灯", "hóng-lǜdēng", "lampu lalu lintas"),
            MatchPairItem("u38_s4_p2_m3", "路口", "lùkǒu", "persimpangan"),
            MatchPairItem("u38_s4_p2_m4", "看清", "kànqīng", "melihat jelas")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (supir -> sījī)
    Exercise(
        id = "u38_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "supir / pengemudi",
        sentenceWithBlank = "司机 (________)",
        targetHanzi = "司机",
        targetPinyin = "sījī",
        correctAnswer = "siji",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "司机"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menyetir lewat persimpangan harus melihat jelas lampu lalu lintas.",
        targetHanzi = "开车 过 路口 要 看清 红绿灯 。",
        targetPinyin = "Kāichē guò lùkǒu yào kànqīng hóng-lǜdēng .",
        wordChips = listOf("开车:kāichē", "过:guò", "路口:lùkǒu", "要:yào", "看清:kànqīng", "红绿灯:hóng-lǜdēng", "。:."),
        correctAnswer = "开车,过,路口,要,看清,红绿灯,。",
        illustrationRes = 0,
        audioToSpeak = "开车经过路口必须严格看清红绿灯指示。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 路口 的 红绿灯 变成 红灯 了 。",
        targetPinyin = "Qiánmiàn lùkǒu de hóng-lǜdēng biànchéng hóngdēng le .",
        targetTranslation = "Lampu lalu lintas di depan persimpangan berubah jadi merah.",
        correctAnswer = "Qiánmiàn lùkǒu de hóng-lǜdēng biànchéng hóngdēng le .\\n前面 路口 的 红绿灯 变成 红灯 了 。",
        options = listOf(
            "Qiánmiàn lùkǒu de hóng-lǜdēng biànchéng hóngdēng le .\\n前面 路口 的 红绿灯 变成 红灯 了 。",
            "Qiánmiàn chēzhàn de zhǐshìpái biànchéng lǜdēng le .\\n前面 车站 的 指示牌 变成 绿灯 了 。",
            "Qiánmiàn qiáoliáng de jǐngshìdēng shǎnshuò huángdēng le .\\n前面 桥梁 的 警示灯 闪烁 黄灯 了 。"
        ),
        audioToSpeak = "前面路口的红绿灯变成红灯了。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (红绿灯 -> lampu lalu lintas)
    Exercise(
        id = "u38_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红绿灯",
        targetPinyin = "hóng-lǜdēng",
        targetTranslation = "lampu lalu lintas",
        correctAnswer = "lampu lalu lintas",
        audioToSpeak = "红绿灯",
        pictureOptions = listOf(
            PictureOption("u38_s4_p2_opt7_1", "lampu lalu lintas", "", R.drawable.ic_pos_arrive, true),
            PictureOption("u38_s4_p2_opt7_2", "mobil", "", R.drawable.ic_trans_car, false),
            PictureOption("u38_s4_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u38_s4_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (lampu lalin -> hóng-lǜdēng)
    Exercise(
        id = "u38_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lampu lalu lintas",
        sentenceWithBlank = "红绿灯 (________)",
        targetHanzi = "红绿灯",
        targetPinyin = "hóng-lǜdēng",
        correctAnswer = "honglvdeng",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "红绿灯"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Supir ingatkan penumpang pegang pegangan.)
    Exercise(
        id = "u38_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Supir mengingatkan penumpang memegang pegangan tangan.",
        targetHanzi = "司机 提醒 乘客 抓好 车 上 扶手 。",
        targetPinyin = "Sījī tíxǐng chéngkè zhuāhǎo chē shang fúshou .",
        wordChips = listOf("司机:sījī", "提醒:tíxǐng", "乘客:chéngkè", "抓好:zhuāhǎo", "车:chē", "上:shang", "扶手:fúshou", "。:."),
        correctAnswer = "司机,提醒,乘客,抓好,车,上,扶手,。",
        audioToSpeak = "司机提醒乘客抓好车上扶手。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Supir & Rambu)
    Exercise(
        id = "u38_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s4_p2_m10_1", "司机", "sījī", "supir"),
            MatchPairItem("u38_s4_p2_m10_2", "红绿灯", "hóng-lǜdēng", "lampu lalu lintas"),
            MatchPairItem("u38_s4_p2_m3", "熟悉", "shúxī", "kenal baik"),
            MatchPairItem("u38_s4_p2_m4", "提醒", "tíxǐng", "mengingatkan")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Pemeriksaan Tiket, Jadwal Kereta & Evaluasi Bab 38 (检票, 晚点, 方向, 向)
# =========================================================================
k5_p1_q4 = make_keys("jianpiao")
k5_p1_q8 = make_keys("wandian")
k5_p2_q4 = make_keys("fangxiang")
k5_p2_q8 = make_keys("xiang")

check_tokens("请 大家 排队 到 检票口 检票 。", "Qǐng dàjiā páiduì dào jiǎnpiàokǒu jiǎnpiào .")
check_tokens("因为 天气 原因 ， 列车 晚点 了 。", "Yīnwèi tiānqì yuányīn , lièchē wǎndiǎn le .")
check_tokens("我们 的 火车 准时 ， 没有 晚点 。", "Wǒmen de huǒchē zhǔnshí , méiyǒu wǎndiǎn .")
check_tokens("我们 的 航班 准时 ， 没有 延误 。", "Wǒmen de hángbān zhǔnshí , méiyǒu yánwù .")
check_tokens("我们 的 客车 准点 ， 没有 迟延 。", "Wǒmen de kèchē zhǔndiǎn , méiyǒu chíyán .")
check_tokens("广播 提示 这 趟 车 开始 检票 。", "Guǎngbō tísì zhè tàng chē kāishǐ jiǎnpiào .")

check_tokens("出 地铁口 一直 向 前 走 。", "Chū dìtiěkǒu yìzhí xiàng qián zǒu .")
check_tokens("在 森林 里 迷失 了 前进 方向 。", "Zài sēnlín lǐ míshī le qiánjìn fāngxiàng .")
check_tokens("在 前面 的 路口 向 右 转 。", "Zài qiánmiàn de lùkǒu xiàng yòu zhuǎn .")
check_tokens("在 前面 的 红绿灯 向 左 转 。", "Zài qiánmiàn de hóng-lǜdēng xiàng zuǒ zhuǎn .")
check_tokens("在 前面 的 十字路口 往 前 走 。", "Zài qiánmiàn de shízìlùkǒu wǎng qián zǒu .")
check_tokens("那 辆 汽车 向 东 边 开去 。", "Nà liàng qìchē xiàng dōng bian kāiqù .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (检票 -> periksa tiket)
    Exercise(
        id = "u38_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检票",
        targetPinyin = "jiǎnpiào",
        targetTranslation = "periksa tiket",
        correctAnswer = "periksa tiket",
        audioToSpeak = "检票",
        pictureOptions = listOf(
            PictureOption("u38_s5_p1_opt1", "periksa tiket", "", R.drawable.ic_trans_train_station, true),
            PictureOption("u38_s5_p1_opt2", "kereta", "", R.drawable.ic_trans_train, false),
            PictureOption("u38_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u38_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Tolong antre ke gerbang tiket untuk periksa tiket.)
    Exercise(
        id = "u38_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong antre ke pintu tiket untuk memeriksa tiket.",
        targetHanzi = "请 大家 排队 到 检票口 检票 。",
        targetPinyin = "Qǐng dàjiā páiduì dào jiǎnpiàokǒu jiǎnpiào .",
        wordChips = listOf("请:qǐng", "大家:dàjiā", "排队:páiduì", "到:dào", "检票口:jiǎnpiàokǒu", "检票:jiǎnpiào", "。:."),
        correctAnswer = "请,大家,排队,到,检票口,检票,。",
        audioToSpeak = "请前往一号检票口排队刷身份证检票进站。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Periksa Tiket & Delay)
    Exercise(
        id = "u38_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s5_p1_m1", "检票", "jiǎnpiào", "memeriksa tiket"),
            MatchPairItem("u38_s5_p1_m2", "晚点", "wǎndiǎn", "delay / terlambat"),
            MatchPairItem("u38_s5_p1_m3", "天气", "tiānqì", "cuaca"),
            MatchPairItem("u38_s5_p1_m4", "排队", "páiduì", "mengantre")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (periksa tiket -> jiǎnpiào)
    Exercise(
        id = "u38_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeriksa tiket",
        sentenceWithBlank = "检票 (________)",
        targetHanzi = "检票",
        targetPinyin = "jiǎnpiào",
        correctAnswer = "jianpiao",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "检票"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena alasan cuaca, kereta mengalami delay.",
        targetHanzi = "因为 天气 原因 ， 列车 晚点 了 。",
        targetPinyin = "Yīnwèi tiānqì yuányīn , lièchē wǎndiǎn le .",
        wordChips = listOf("因为:yīnwèi", "天气:tiānqì", "原因:yuányīn", "，:,", "列车:lièchē", "晚点:wǎndiǎn", "了:le", "。:."),
        correctAnswer = "因为,天气,原因,，,列车,晚点,了,。",
        illustrationRes = 0,
        audioToSpeak = "因为天气原因，列车晚点了。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 的 火车 准时 ， 没有 晚点 。",
        targetPinyin = "Wǒmen de huǒchē zhǔnshí , méiyǒu wǎndiǎn .",
        targetTranslation = "Kereta api kami tepat waktu, tidak delay.",
        correctAnswer = "Wǒmen de huǒchē zhǔnshí , méiyǒu wǎndiǎn .\\n我们 的 火车 准时 ， 没有 晚点 。",
        options = listOf(
            "Wǒmen de huǒchē zhǔnshí , méiyǒu wǎndiǎn .\\n我们 的 火车 准时 ， 没有 晚点 。",
            "Wǒmen de hángbān zhǔnshí , méiyǒu yánwù .\\n我们 的 航班 准时 ， 没有 延误 。",
            "Wǒmen de kèchē zhǔndiǎn , méiyǒu chíyán .\\n我们 的 客车 准点 ， 没有 迟延 。"
        ),
        audioToSpeak = "我们的火车准时，没有晚点。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (晚点 -> delay)
    Exercise(
        id = "u38_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚点",
        targetPinyin = "wǎndiǎn",
        targetTranslation = "delay / terlambat",
        correctAnswer = "delay / terlambat",
        audioToSpeak = "晚点",
        pictureOptions = listOf(
            PictureOption("u38_s5_p1_opt7_1", "delay / terlambat", "", R.drawable.ic_trans_train, true),
            PictureOption("u38_s5_p1_opt7_2", "pesawat", "", R.drawable.ic_tour_airplane_fly, false),
            PictureOption("u38_s5_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u38_s5_p1_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (delay -> wǎndiǎn)
    Exercise(
        id = "u38_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "delay / terlambat",
        sentenceWithBlank = "晚点 (________)",
        targetHanzi = "晚点",
        targetPinyin = "wǎndiǎn",
        correctAnswer = "wandian",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "晚点"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Pengumuman beri tahu kereta mulai cek tiket.)
    Exercise(
        id = "u38_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Siaran pengumuman memberi tahu kereta mulai memeriksa tiket.",
        targetHanzi = "广播 提示 这 趟 车 开始 检票 。",
        targetPinyin = "Guǎngbō tísì zhè tàng chē kāishǐ jiǎnpiào .",
        wordChips = listOf("广播:guǎngbō", "提示:tísì", "这:zhè", "趟:tàng", "车:chē", "开始:kāishǐ", "检票:jiǎnpiào", "。:."),
        correctAnswer = "广播,提示,这,趟,车,开始,检票,。",
        audioToSpeak = "广播提示这趟车开始检票。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tiket & Keterlambatan)
    Exercise(
        id = "u38_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s5_p1_m10_1", "检票", "jiǎnpiào", "periksa tiket"),
            MatchPairItem("u38_s5_p1_m10_2", "晚点", "wǎndiǎn", "delay"),
            MatchPairItem("u38_s5_p1_m3", "准时", "zhǔnshí", "tepat waktu"),
            MatchPairItem("u38_s5_p1_m4", "广播", "guǎngbō", "pengumuman")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (方向 -> arah / haluan)
    Exercise(
        id = "u38_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方向",
        targetPinyin = "fāngxiàng",
        targetTranslation = "arah / haluan",
        correctAnswer = "arah / haluan",
        audioToSpeak = "方向",
        pictureOptions = listOf(
            PictureOption("u38_s5_p2_opt1", "arah / haluan", "", R.drawable.ic_pos_front, true),
            PictureOption("u38_s2_p2_opt2", "belok", "", R.drawable.ic_pos_arrive, false),
            PictureOption("u38_s5_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u38_s5_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Keluar stasiun MRT terus jalan ke depan.)
    Exercise(
        id = "u38_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keluar dari pintu MRT terus berjalan ke arah depan.",
        targetHanzi = "出 地铁口 一直 向 前 走 。",
        targetPinyin = "Chū dìtiěkǒu yìzhí xiàng qián zǒu .",
        wordChips = listOf("出:chū", "地铁口:dìtiěkǒu", "一直:yìzhí", "向:xiàng", "前:qián", "走:zǒu", "。:."),
        correctAnswer = "出,地铁口,一直,向,前,走,。",
        audioToSpeak = "出了地铁出口一直向前走。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Arah & Ke Depan)
    Exercise(
        id = "u38_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s5_p2_m1", "方向", "fāngxiàng", "arah / haluan"),
            MatchPairItem("u38_s5_p2_m2", "向", "xiàng", "menuju / ke arah"),
            MatchPairItem("u38_s5_p2_m3", "向前", "xiàngqián", "maju ke depan"),
            MatchPairItem("u38_s5_p2_m4", "向右", "xiàngyòu", "ke arah kanan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (arah -> fāngxiàng)
    Exercise(
        id = "u38_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arah / haluan",
        sentenceWithBlank = "方向 (________)",
        targetHanzi = "方向",
        targetPinyin = "fāngxiàng",
        correctAnswer = "fangxiang",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "方向"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam hutan kehilangan arah untuk maju.",
        targetHanzi = "在 森林 里 迷失 了 前进 方向 。",
        targetPinyin = "Zài sēnlín lǐ míshī le qiánjìn fāngxiàng .",
        wordChips = listOf("在:zài", "森林:sēnlín", "里:lǐ", "迷失:míshī", "了:le", "前进:qiánjìn", "方向:fāngxiàng", "。:."),
        correctAnswer = "在,森林,里,迷失,了,前进,方向,。",
        illustrationRes = 0,
        audioToSpeak = "我们在森林里迷失了前进的方向。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 前面 的 路口 向 右 转 。",
        targetPinyin = "Zài qiánmiàn de lùkǒu xiàng yòu zhuǎn .",
        targetTranslation = "Di persimpangan depan beloklah ke arah kanan.",
        correctAnswer = "Zài qiánmiàn de lùkǒu xiàng yòu zhuǎn .\\n在 前面 的 路口 向 右 转 。",
        options = listOf(
            "Zài qiánmiàn de lùkǒu xiàng yòu zhuǎn .\\n在 前面 的 路口 向 右 转 。",
            "Zài qiánmiàn de hóng-lǜdēng xiàng zuǒ zhuǎn .\\n在 前面 的 红绿灯 向 左 转 。",
            "Zài qiánmiàn de shízìlùkǒu wǎng qián zǒu .\\n在 前面 的 十字路口 往 前 走 。"
        ),
        audioToSpeak = "在前面的路口向右转。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (向 -> menuju / ke arah)
    Exercise(
        id = "u38_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "向",
        targetPinyin = "xiàng",
        targetTranslation = "menuju / ke arah",
        correctAnswer = "menuju / ke arah",
        audioToSpeak = "向",
        pictureOptions = listOf(
            PictureOption("u38_s5_p2_opt7_1", "menuju / ke arah", "", R.drawable.ic_pos_front, true),
            PictureOption("u38_s5_p2_opt7_2", "stasiun", "", R.drawable.ic_trans_train_station, false),
            PictureOption("u38_s5_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u38_s5_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (ke arah -> xiàng)
    Exercise(
        id = "u38_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ke arah / menuju",
        sentenceWithBlank = "向 (________)",
        targetHanzi = "向",
        targetPinyin = "xiàng",
        correctAnswer = "xiang",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "向"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Mobil itu melaju ke arah timur.)
    Exercise(
        id = "u38_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mobil itu melaju ke arah timur.",
        targetHanzi = "那 辆 汽车 向 东 边 开去 。",
        targetPinyin = "Nà liàng qìchē xiàng dōng bian kāiqù .",
        wordChips = listOf("那:nà", "辆:liàng", "汽车:qìchē", "向:xiàng", "东:dōng", "边:bian", "开去:kāiqù", "。:."),
        correctAnswer = "那,辆,汽车,向,东,边,开去,。",
        audioToSpeak = "那辆汽车向东边开去。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Transportasi Bab 38)
    Exercise(
        id = "u38_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s5_p2_m10_1", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s5_p2_m10_2", "高铁", "gāotiě", "kereta cepat"),
            MatchPairItem("u38_s5_p2_m3", "红绿灯", "hóng-lǜdēng", "lampu lalu lintas"),
            MatchPairItem("u38_s5_p2_m4", "方向", "fāngxiàng", "arah")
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
    file_path = os.path.join(base_dir, f"Bab38Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab38Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab38Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 38 Stage 1 to 5 data files generated successfully!")
