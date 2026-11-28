#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 34 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Sensasi Tubuh & Kudapan Manis (蛋糕, 饱, 渴, 饿)
# =========================================================================
k1_p1_q4 = make_keys("dangao")
k1_p1_q8 = make_keys("bao")
k1_p2_q4 = make_keys("ke")
k1_p2_q8 = make_keys("e")

check_tokens("朋友 们 为 他 定做 了 一 个 大 蛋糕 。", "Péngyou men wèi tā dìngzuò le yí gè dà dàngāo .")
check_tokens("今天 中午 吃 了 三 碗 米饭 ， 吃 得 很 饱 。", "Jīntiān zhōngwǔ chī le sān wǎn mǐfàn , chī de hěn bǎo .")
check_tokens("这 块 巧克力 蛋糕 的 味道 很 好吃 。", "Zhè kuài qiǎokèlì dàngāo de wèidào hěn hǎochī .")
check_tokens("那 块 水果 蛋糕 的 味道 也 很 甜 。", "Nà kuài shuǐguǒ dàngāo de wèidào yě hěn tián .")
check_tokens("这 碗 热 牛肉面 的 味道 很 好喝 。", "Zhè wǎn rè niúròumiàn de wèidào hěn hǎohē .")
check_tokens("我们 都 吃 饱 了 ， 吃 不 下 了 。", "Wǒmen dōu chī bǎo le , chī bú xià le .")

check_tokens("跑步 之后 很 渴 ， 想 喝 一 大 杯 水 。", "Pǎobù zhīhòu hěn kě , xiǎng hē yí dà bēi shuǐ .")
check_tokens("忙 了 一整天 没 吃 东西 ， 肚子 饿 了 。", "Máng le yìzhěngtiān méi chī dōngxi , dùzi è le .")
check_tokens("走 了 一 下午 ， 我 又 渴 又 饿 。", "Zǒu le yí xiàwǔ , wǒ yòu kě yòu è .")
check_tokens("游 了 一 上午 ， 他 又 累 又 困 。", "Yóu le yí shàngwǔ , tā yòu lèi yòu kùn .")
check_tokens("跑 了 一 整天 ， 他 浑身 都 没有 力气 。", "Pǎo le yì zhěngtiān , tā húnshēn dōu méiyǒu lìqi .")
check_tokens("如果 你 饿 了 ， 桌 上 有 面包 和 苹果 。", "Rúguǒ nǐ è le , zhuō shang yǒu miànbāo hé píngguǒ .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (蛋糕 -> kue bolu / tart)
    Exercise(
        id = "u34_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        targetTranslation = "kue tart",
        correctAnswer = "kue tart",
        audioToSpeak = "蛋糕",
        pictureOptions = listOf(
            PictureOption("u34_s1_p1_opt1", "kue tart", "", R.drawable.ic_birthday_cake, true),
            PictureOption("u34_s1_p1_opt2", "roti", "", R.drawable.ic_food_bread, false),
            PictureOption("u34_s1_p1_opt3", "teh", "", R.drawable.ic_food_tea, false),
            PictureOption("u34_s1_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Teman-teman memesan kue ulang tahun besar.)
    Exercise(
        id = "u34_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teman-teman memesan sebuah kue ulang tahun besar untuknya.",
        targetHanzi = "朋友 们 为 他 定做 了 一 个 大 蛋糕 。",
        targetPinyin = "Péngyou men wèi tā dìngzuò le yí gè dà dàngāo .",
        wordChips = listOf("朋友:péngyou", "们:men", "为:wèi", "他:tā", "定做:dìngzuò", "了:le", "一:yí", "个:gè", "大:dà", "蛋糕:dàngāo", "。:."),
        correctAnswer = "朋友,们,为,他,定做,了,一,个,大,蛋糕,。",
        audioToSpeak = "朋友们为他定做了一个大蛋糕。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kue Tart & Kenyang)
    Exercise(
        id = "u34_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s1_p1_m1", "蛋糕", "dàngāo", "kue tart"),
            MatchPairItem("u34_s1_p1_m2", "饱", "bǎo", "kenyang"),
            MatchPairItem("u34_s1_p1_m3", "米饭", "mǐfàn", "nasi putih"),
            MatchPairItem("u34_s1_p1_m4", "今天", "jīntiān", "hari ini")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kue tart -> dàngāo)
    Exercise(
        id = "u34_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kue tart",
        sentenceWithBlank = "蛋糕 (________)",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        correctAnswer = "dangao",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "蛋糕"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makan siang tiga mangkuk nasi, makan sangat kenyang.",
        targetHanzi = "今天 中午 吃 了 三 碗 米饭 ， 吃 得 很 饱 。",
        targetPinyin = "Jīntiān zhōngwǔ chī le sān wǎn mǐfàn , chī de hěn bǎo .",
        wordChips = listOf("今天:jīntiān", "中午:zhōngwǔ", "吃:chī", "了:le", "三:sān", "碗:wǎn", "米饭:mǐfàn", "，:,", "吃:chī", "得:de", "很:hěn", "饱:bǎo", "。:."),
        correctAnswer = "今天,中午,吃,了,三,碗,米饭,，,吃,得,很,饱,。",
        illustrationRes = 0,
        audioToSpeak = "今天中午吃了三碗米饭，吃得很饱。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 块 巧克力 蛋糕 的 味道 很 好吃 。",
        targetPinyin = "Zhè kuài qiǎokèlì dàngāo de wèidào hěn hǎochī .",
        targetTranslation = "Kue cokelat ini rasanya sangat enak.",
        correctAnswer = "Zhè kuài qiǎokèlì dàngāo de wèidào hěn hǎochī .\\n这 块 巧克力 蛋糕 的 味道 很 好吃 。",
        options = listOf(
            "Zhè kuài qiǎokèlì dàngāo de wèidào hěn hǎochī .\\n这 块 巧克力 蛋糕 的 味道 很 好吃 。",
            "Nà kuài shuǐguǒ dàngāo de wèidào yě hěn tián .\\n那 块 水果 蛋糕 的 味道 也 很 甜 。",
            "Zhè wǎn rè niúròumiàn de wèidào hěn hǎohē .\\n这 碗 热 牛肉面 的 味道 很 好喝 。"
        ),
        audioToSpeak = "这块巧克力蛋糕的味道很好吃。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (饱 -> kenyang)
    Exercise(
        id = "u34_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        targetTranslation = "kenyang",
        correctAnswer = "kenyang",
        audioToSpeak = "饱",
        pictureOptions = listOf(
            PictureOption("u34_s1_p1_opt7_1", "kenyang", "", R.drawable.ic_food_delicious, true),
            PictureOption("u34_s1_p1_opt7_2", "lapar", "", R.drawable.ic_food_want_to_eat, false),
            PictureOption("u34_s1_p1_opt7_3", "kue", "", R.drawable.ic_birthday_cake, false),
            PictureOption("u34_s1_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kenyang -> bǎo)
    Exercise(
        id = "u34_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kenyang",
        sentenceWithBlank = "饱 (________)",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        correctAnswer = "bao",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "饱"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kami sudah kenyang, tidak bisa makan lagi.)
    Exercise(
        id = "u34_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami semua sudah makan kenyang, tidak bisa makan lagi.",
        targetHanzi = "我们 都 吃 饱 了 ， 吃 不 下 了 。",
        targetPinyin = "Wǒmen dōu chī bǎo le , chī bú xià le .",
        wordChips = listOf("我们:wǒmen", "都:dōu", "吃:chī", "饱:bǎo", "了:le", "，:,", "吃:chī", "不:bú", "下:xià", "了:le", "。:."),
        correctAnswer = "我们,都,吃,饱,了,，,吃,不,下,了,。",
        audioToSpeak = "我们都吃饱了，吃不下了。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kue & Kenyang)
    Exercise(
        id = "u34_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s1_p1_m10_1", "蛋糕", "dàngāo", "kue tart"),
            MatchPairItem("u34_s1_p1_m10_2", "饱", "bǎo", "kenyang"),
            MatchPairItem("u34_s1_p1_m10_3", "味道", "wèidào", "cita rasa"),
            MatchPairItem("u34_s1_p1_m10_4", "好吃", "hǎochī", "enak")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (渴 -> haus)
    Exercise(
        id = "u34_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "渴",
        targetPinyin = "kě",
        targetTranslation = "haus",
        correctAnswer = "haus",
        audioToSpeak = "渴",
        pictureOptions = listOf(
            PictureOption("u34_s1_p2_opt1", "haus", "", R.drawable.ic_food_water, true),
            PictureOption("u34_s1_p2_opt2", "makan", "", R.drawable.ic_action_eat, false),
            PictureOption("u34_s1_p2_opt3", "roti", "", R.drawable.ic_food_bread, false),
            PictureOption("u34_s1_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Setelah lari sangat haus, ingin minum air.)
    Exercise(
        id = "u34_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah berlari sangat haus, ingin minum segelas besar air.",
        targetHanzi = "跑步 之后 很 渴 ， 想 喝 一 大 杯 水 。",
        targetPinyin = "Pǎobù zhīhòu hěn kě , xiǎng hē yí dà bēi shuǐ .",
        wordChips = listOf("跑步:pǎobù", "之后:zhīhòu", "很:hěn", "渴:kě", "，:,", "想:xiǎng", "喝:hē", "一:yí", "大:dà", "杯:bēi", "水:shuǐ", "。:."),
        correctAnswer = "跑步,之后,很,渴,，,想,喝,一,大,杯,水,。",
        audioToSpeak = "跑步之后很渴，想喝一大杯水。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Haus & Lapar)
    Exercise(
        id = "u34_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s1_p2_m1", "渴", "kě", "haus"),
            MatchPairItem("u34_s1_p2_m2", "饿", "è", "lapar"),
            MatchPairItem("u34_s1_p2_m3", "喝水", "hēshuǐ", "minum air"),
            MatchPairItem("u34_s1_p2_m4", "吃饭", "chīfàn", "makan nasi")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (haus -> kě)
    Exercise(
        id = "u34_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "haus",
        sentenceWithBlank = "渴 (________)",
        targetHanzi = "渴",
        targetPinyin = "kě",
        correctAnswer = "ke",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "渴"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seharian tidak makan, perut sudah lapar sekali.",
        targetHanzi = "忙 了 一整天 没 吃 东西 ， 肚子 饿 了 。",
        targetPinyin = "Máng le yìzhěngtiān méi chī dōngxi , dùzi è le .",
        wordChips = listOf("忙:máng", "了:le", "一整天:yìzhěngtiān", "没:méi", "吃:chī", "东西:dōngxi", "，:,", "肚子:dùzi", "饿:è", "了:le", "。:."),
        correctAnswer = "忙,了,一整天,没,吃,东西,，,肚子,饿,了,。",
        illustrationRes = 0,
        audioToSpeak = "忙了一整天没吃东西，肚子饿了。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "走 了 一 下午 ， 我 又 渴 又 饿 。",
        targetPinyin = "Zǒu le yí xiàwǔ , wǒ yòu kě yòu è .",
        targetTranslation = "Berjalan sepanjang sore, saya merasa haus sekaligus lapar.",
        correctAnswer = "Zǒu le yí xiàwǔ , wǒ yòu kě yòu è .\\n走 了 一 下午 ， 我 又 渴 又 饿 。",
        options = listOf(
            "Zǒu le yí xiàwǔ , wǒ yòu kě yòu è .\\n走 了 一 下午 ， 我 又 渴 又 饿 。",
            "Yóu le yí shàngwǔ , tā yòu lèi yòu kùn .\\n游 了 一 上午 ， 他 又 累 又 困 。",
            "Pǎo le yì zhěngtiān , tā húnshēn dōu méiyǒu lìqi .\\n跑 了 一 整天 ， 他 浑身 都 没有 力气 。"
        ),
        audioToSpeak = "走了一下午，我又渴又饿。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (饿 -> lapar)
    Exercise(
        id = "u34_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饿",
        targetPinyin = "è",
        targetTranslation = "lapar",
        correctAnswer = "lapar",
        audioToSpeak = "饿",
        pictureOptions = listOf(
            PictureOption("u34_s1_p2_opt7_1", "lapar", "", R.drawable.ic_food_want_to_eat, true),
            PictureOption("u34_s1_p2_opt7_2", "minum", "", R.drawable.ic_action_drink, false),
            PictureOption("u34_s1_p2_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u34_s1_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (lapar -> è)
    Exercise(
        id = "u34_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lapar",
        sentenceWithBlank = "饿 (________)",
        targetHanzi = "饿",
        targetPinyin = "è",
        correctAnswer = "e",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "饿"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kalau kamu lapar, di meja ada roti.)
    Exercise(
        id = "u34_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika kamu lapar, di atas meja ada roti dan apel.",
        targetHanzi = "如果 你 饿 了 ， 桌 上 有 面包 和 苹果 。",
        targetPinyin = "Rúguǒ nǐ è le , zhuō shang yǒu miànbāo hé píngguǒ .",
        wordChips = listOf("如果:rúguǒ", "你:nǐ", "饿:è", "了:le", "，:,", "桌:zhuō", "上:shang", "有:yǒu", "面包:miànbāo", "和:hé", "苹果:píngguǒ", "。:."),
        correctAnswer = "如果,你,饿,了,，,桌,上,有,面包,和,苹果,。",
        audioToSpeak = "如果你饿了，桌上有面包和苹果。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Haus & Lapar)
    Exercise(
        id = "u34_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s1_p2_m10_1", "渴", "kě", "haus"),
            MatchPairItem("u34_s1_p2_m10_2", "饿", "è", "lapar"),
            MatchPairItem("u34_s1_p2_m10_3", "面包", "miànbāo", "roti"),
            MatchPairItem("u34_s1_p2_m10_4", "苹果", "píngguǒ", "apel")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Cita Rasa & Membaca Menu (甜, 糖, 尝, 菜单)
# =========================================================================
k2_p1_q4 = make_keys("tian")
k2_p1_q8 = make_keys("tang")
k2_p2_q4 = make_keys("chang")
k2_p2_q8 = make_keys("caidan")

check_tokens("这个 西瓜 水分 很 多 ， 味道 非常 甜 。", "Zhège xīguā shuǐfèn hěn duō , wèidào fēicháng tián .")
check_tokens("小 孩子 睡觉 前 别 吃 太 多 糖 。", "Xiǎo háizi shuìjiào qián bié chī tài duō táng .")
check_tokens("这 杯 咖啡 没 放 糖 ， 有点儿 苦 。", "Zhè bēi kāfēi méi fàng táng , yǒudiǎnr kǔ .")
check_tokens("这 碗 绿茶 没 放 糖 ， 有点儿 涩 。", "Zhè wǎn lǜchá méi fàng táng , yǒudiǎnr sè .")
check_tokens("这 盘 苦瓜 没 放 糖 ， 有点儿 难吃 。", "Zhè pán kǔguā méi fàng táng , yǒudiǎnr nánchī .")
check_tokens("这个 蛋糕 很 甜 ， 小孩 很 喜欢 吃 。", "Zhège dàngāo hěn tián , xiǎohái hěn xǐhuan chī .")

check_tokens("这是 我 刚 做 的 菜 ， 快 来 尝尝 。", "Zhèshì wǒ gāng zuò de cài , kuài lái chángchang .")
check_tokens("服务员 ， 请 给 我们 拿 一 份 菜单 。", "Fúwùyuán , qǐng gěi wǒmen ná yí fèn càidān .")
check_tokens("菜单 上 有 很多 中国 特色 菜 。", "Càidān shang yǒu hěnduō Zhōngguó tèsè cài .")
check_tokens("书架 上 有 很多 古代 历史 书 。", "Shūjià shang yǒu hěnduō gǔdài lìshǐ shū .")
check_tokens("桌子 上 有 很多 新鲜 热 饭菜 。", "Zhuōzi shang yǒu hěnduō xīnxiān rè fàncài .")
check_tokens("你 尝 过 北京 烤鸭 的 味道 没有 ？", "Nǐ cháng guo Běijīng kǎoyā de wèidào méiyǒu ?")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (甜 -> manis)
    Exercise(
        id = "u34_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "甜",
        targetPinyin = "tián",
        targetTranslation = "manis",
        correctAnswer = "manis",
        audioToSpeak = "甜",
        pictureOptions = listOf(
            PictureOption("u34_s2_p1_opt1", "manis", "", R.drawable.ic_food_fruits, true),
            PictureOption("u34_s2_p1_opt2", "air", "", R.drawable.ic_food_water, false),
            PictureOption("u34_s2_p1_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u34_s2_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Semangka ini airnya banyak rasanya manis.)
    Exercise(
        id = "u34_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semangka ini kandungan airnya banyak, rasanya sangat manis.",
        targetHanzi = "这个 西瓜 水分 很 多 ， 味道 非常 甜 。",
        targetPinyin = "Zhège xīguā shuǐfèn hěn duō , wèidào fēicháng tián .",
        wordChips = listOf("这个:zhège", "西瓜:xīguā", "水分:shuǐfèn", "很:hěn", "多:duō", "，:,", "味道:wèidào", "非常:fēicháng", "甜:tián", "。:."),
        correctAnswer = "这个,西瓜,水分,很,多,，,味道,非常,甜,。",
        audioToSpeak = "这个西瓜水分很多，味道非常甜。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Manis & Gula)
    Exercise(
        id = "u34_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s2_p1_m1", "甜", "tián", "manis"),
            MatchPairItem("u34_s2_p1_m2", "糖", "táng", "gula / permen"),
            MatchPairItem("u34_s2_p1_m3", "西瓜", "xīguā", "semangka"),
            MatchPairItem("u34_s2_p1_m4", "睡觉", "shuìjiào", "tidur")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (manis -> tián)
    Exercise(
        id = "u34_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "manis",
        sentenceWithBlank = "甜 (________)",
        targetHanzi = "甜",
        targetPinyin = "tián",
        correctAnswer = "tian",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "甜"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak sebelum tidur jangan makan terlalu banyak permen.",
        targetHanzi = "小 孩子 睡觉 前 别 吃 太 多 糖 。",
        targetPinyin = "Xiǎo háizi shuìjiào qián bié chī tài duō táng .",
        wordChips = listOf("小:xiǎo", "孩子:háizi", "睡觉:shuìjiào", "前:qián", "别:bié", "吃:chī", "太:tài", "多:duō", "糖:táng", "。:."),
        correctAnswer = "小,孩子,睡觉,前,别,吃,太,多,糖,。",
        illustrationRes = 0,
        audioToSpeak = "小孩子睡觉前别吃太多糖。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 杯 咖啡 没 放 糖 ， 有点儿 苦 。",
        targetPinyin = "Zhè bēi kāfēi méi fàng táng , yǒudiǎnr kǔ .",
        targetTranslation = "Secangkir kopi ini tidak diberi gula, terasa agak pahit.",
        correctAnswer = "Zhè bēi kāfēi méi fàng táng , yǒudiǎnr kǔ .\\n这 杯 咖啡 没 放 糖 ， 有点儿 苦 。",
        options = listOf(
            "Zhè bēi kāfēi méi fàng táng , yǒudiǎnr kǔ .\\n这 杯 咖啡 没 放 糖 ， 有点儿 苦 。",
            "Zhè wǎn lǜchá méi fàng táng , yǒudiǎnr sè .\\n这 碗 绿茶 没 放 糖 ， 有点儿 涩 。",
            "Zhè pán kǔguā méi fàng táng , yǒudiǎnr nánchī .\\n这 盘 苦瓜 没 放 糖 ， 有点儿 难吃 。"
        ),
        audioToSpeak = "这杯咖啡没放糖，有点儿苦。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (糖 -> gula / permen)
    Exercise(
        id = "u34_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "糖",
        targetPinyin = "táng",
        targetTranslation = "gula / permen",
        correctAnswer = "gula / permen",
        audioToSpeak = "糖",
        pictureOptions = listOf(
            PictureOption("u34_s2_p1_opt7_1", "gula / permen", "", R.drawable.ic_food_apple, true),
            PictureOption("u34_s2_p1_opt7_2", "kopi", "", R.drawable.ic_drink_coffee, false),
            PictureOption("u34_s2_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u34_s2_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (gula -> táng)
    Exercise(
        id = "u34_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gula / permen",
        sentenceWithBlank = "糖 (________)",
        targetHanzi = "糖",
        targetPinyin = "táng",
        correctAnswer = "tang",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "糖"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kue ini sangat manis, anak-anak suka.)
    Exercise(
        id = "u34_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kue ini sangat manis, anak-anak suka makan.",
        targetHanzi = "这个 蛋糕 很 甜 ， 小孩 很 喜欢 吃 。",
        targetPinyin = "Zhège dàngāo hěn tián , xiǎohái hěn xǐhuan chī .",
        wordChips = listOf("这个:zhège", "蛋糕:dàngāo", "很:hěn", "甜:tián", "，:,", "小孩:xiǎohái", "很:hěn", "喜欢:xǐhuan", "吃:chī", "。:."),
        correctAnswer = "这个,蛋糕,很,甜,，,小孩,很,喜欢,吃,。",
        audioToSpeak = "这个蛋糕很甜，小孩很喜欢吃。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Manis & Gula)
    Exercise(
        id = "u34_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s2_p1_m10_1", "甜", "tián", "manis"),
            MatchPairItem("u34_s2_p1_m2", "糖", "táng", "gula / permen"),
            MatchPairItem("u34_s2_p1_m3", "咖啡", "kāfēi", "kopi"),
            MatchPairItem("u34_s2_p1_m4", "蛋糕", "dàngāo", "kue bolu / tart")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (尝 -> mencicipi)
    Exercise(
        id = "u34_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尝",
        targetPinyin = "cháng",
        targetTranslation = "mencicipi",
        correctAnswer = "mencicipi",
        audioToSpeak = "尝",
        pictureOptions = listOf(
            PictureOption("u34_s2_p2_opt1", "mencicipi", "", R.drawable.ic_food_delicious, true),
            PictureOption("u34_s2_p2_opt2", "menu", "", R.drawable.ic_food_restaurant, false),
            PictureOption("u34_s2_p2_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u34_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Ini masakan baru saya, cepat cicipi.)
    Exercise(
        id = "u34_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah masakan yang baru saya buat, cepatlah datang cicipi.",
        targetHanzi = "这是 我 刚 做 的 菜 ， 快 来 尝尝 。",
        targetPinyin = "Zhèshì wǒ gāng zuò de cài , kuài lái chángchang .",
        wordChips = listOf("这是:zhèshì", "我:wǒ", "刚:gāng", "做:zuò", "的:de", "菜:cài", "，:,", "快:kuài", "来:lái", "尝尝:chángchang", "。:."),
        correctAnswer = "这是,我,刚,做,的,菜,，,快,来,尝尝,。",
        audioToSpeak = "这是我刚做的菜，快来尝尝。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mencicipi & Menu)
    Exercise(
        id = "u34_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s2_p2_m1", "尝", "cháng", "mencicipi"),
            MatchPairItem("u34_s2_p2_m2", "菜单", "càidān", "daftar menu"),
            MatchPairItem("u34_s2_p2_m3", "服务员", "fúwùyuán", "pelayan restoran"),
            MatchPairItem("u34_s2_p2_m4", "点菜", "diǎncài", "memesan makanan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (mencicipi -> cháng)
    Exercise(
        id = "u34_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencicipi",
        sentenceWithBlank = "尝 (________)",
        targetHanzi = "尝",
        targetPinyin = "cháng",
        correctAnswer = "chang",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "尝"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelayan, tolong ambilkan kami satu buku menu.",
        targetHanzi = "服务员 ， 请 给 我们 拿 一 份 菜单 。",
        targetPinyin = "Fúwùyuán , qǐng gěi wǒmen ná yí fèn càidān .",
        wordChips = listOf("服务员:fúwùyuán", "，:,", "请:qǐng", "给:gěi", "我们:wǒmen", "拿:ná", "一:yí", "份:fèn", "菜单:càidān", "。:."),
        correctAnswer = "服务员,，,请,给,我们,拿,一,份,菜单,。",
        illustrationRes = 0,
        audioToSpeak = "服务员，请给我们拿一份菜单。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "菜单 上 有 很多 中国 特色 菜 。",
        targetPinyin = "Càidān shang yǒu hěnduō Zhōngguó tèsè cài .",
        targetTranslation = "Di buku menu ada banyak masakan khas Tiongkok.",
        correctAnswer = "Càidān shang yǒu hěnduō Zhōngguó tèsè cài .\\n菜单 上 有 很多 中国 特色 菜 。",
        options = listOf(
            "Càidān shang yǒu hěnduō Zhōngguó tèsè cài .\\n菜单 上 有 很多 中国 特色 菜 。",
            "Shūjià shang yǒu hěnduō gǔdài lìshǐ shū .\\n书架 上 有 很多 古代 历史 书 。",
            "Zhuōzi shang yǒu hěnduō xīnxiān rè fàncài .\\n桌子 上 有 很多 新鲜 热 饭菜 。"
        ),
        audioToSpeak = "菜单上有很多中国特色菜。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (菜单 -> daftar menu)
    Exercise(
        id = "u34_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "菜单",
        targetPinyin = "càidān",
        targetTranslation = "daftar menu",
        correctAnswer = "daftar menu",
        audioToSpeak = "菜单",
        pictureOptions = listOf(
            PictureOption("u34_s2_p2_opt7_1", "daftar menu", "", R.drawable.ic_food_restaurant, true),
            PictureOption("u34_s2_p2_opt7_2", "cangkir", "", R.drawable.ic_food_cup, false),
            PictureOption("u34_s2_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u34_s2_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (daftar menu -> càidān)
    Exercise(
        id = "u34_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daftar menu",
        sentenceWithBlank = "菜单 (________)",
        targetHanzi = "菜单",
        targetPinyin = "càidān",
        correctAnswer = "caidan",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "菜单"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kamu pernah cicipi bebek panggang Beijing?)
    Exercise(
        id = "u34_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu pernah mencicipi rasa bebek panggang Beijing tidak?",
        targetHanzi = "你 尝 过 北京 烤鸭 的 味道 没有 ？",
        targetPinyin = "Nǐ cháng guo Běijīng kǎoyā de wèidào méiyǒu ?",
        wordChips = listOf("你:nǐ", "尝:cháng", "过:guo", "北京:Běijīng", "烤鸭:kǎoyā", "的:de", "味道:wèidào", "没有:méiyǒu", "？:?"),
        correctAnswer = "你,尝,过,北京,烤鸭,的,味道,没有,？",
        audioToSpeak = "你尝过北京烤鸭的味道没有？"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Cicipi & Menu)
    Exercise(
        id = "u34_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s2_p2_m10_1", "尝", "cháng", "mencicipi"),
            MatchPairItem("u34_s2_p2_m10_2", "菜单", "càidān", "daftar menu"),
            MatchPairItem("u34_s2_p2_m3", "烤鸭", "kǎoyā", "bebek panggang"),
            MatchPairItem("u34_s2_p2_m4", "特色", "tèsè", "khas / unik")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Peralatan Makan di Meja Hidangan (筷子, 碗, 勺子, 盘子)
# =========================================================================
k3_p1_q4 = make_keys("kuaizi")
k3_p1_q8 = make_keys("wan")
k3_p2_q4 = make_keys("shaozi")
k3_p2_q8 = make_keys("panzi")

check_tokens("很多 留学生 都 学会 了 用 筷子 吃饭 。", "Hěnduō liúxuéshēng dōu xuéhuì le yòng kuàizi chīfàn .")
check_tokens("我 每天 早晨 都 要 喝 一 碗 热 牛奶 。", "Wǒ měitiān zǎochen dōu yào hē yì wǎn rè niúnǎi .")
check_tokens("请 给 我 一 双 筷子 和 一 个 小 碗 。", "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè xiǎo wǎn .")
check_tokens("请 给 我 一 把 勺子 和 一 个 大 盘 。", "Qǐng gěi wǒ yì bǎ sháozi hé yí gè dà pán .")
check_tokens("请 给 他 一 双 筷子 和 一 把 叉子 。", "Qǐng gěi tā yì shuāng kuàizi hé yì bǎ chāzi .")
check_tokens("他 一口气 吃 了 两 碗 牛肉 面 。", "Tā yìkǒuqì chī le liǎng wǎn niúròu miàn .")

check_tokens("喝 汤 的 时候 可以 用 桌 上 的 小 勺子 。", "Hē tāng de shíhou kěyǐ yòng zhuō shang de xiǎo sháozi .")
check_tokens("服务员 端 上来 一 个 装 满 菜 的 大 盘子 。", "Fúwùyuán duān shànglái yí gè zhuāng mǎn cài de dà pánzi .")
check_tokens("盘子 里 放 着 三 个 红 苹果 。", "Pánzi lǐ fàng zhe sān gè hóng píngguǒ .")
check_tokens("盘子 里 放 着 两 个 黄 香蕉 。", "Pánzi lǐ fàng zhe liǎng gè huáng xiāngjiāo .")
check_tokens("盘子 里 放 着 一 块 甜 蛋糕 。", "Pánzi lǐ fàng zhe yí kuài tián dàngāo .")
check_tokens("小 孩子 喜欢 用 小 勺子 吃饭 。", "Xiǎo háizi xǐhuan yòng xiǎo sháozi chīfàn .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (筷子 -> sumpit)
    Exercise(
        id = "u34_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "筷子",
        targetPinyin = "kuàizi",
        targetTranslation = "sumpit",
        correctAnswer = "sumpit",
        audioToSpeak = "筷子",
        pictureOptions = listOf(
            PictureOption("u34_s3_p1_opt1", "sumpit", "", R.drawable.ic_food_noodles, true),
            PictureOption("u34_s3_p1_opt2", "nasi", "", R.drawable.ic_food_rice, false),
            PictureOption("u34_s3_p1_opt3", "piring", "", R.drawable.ic_food_baozi, false),
            PictureOption("u34_s3_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Mahasiswa asing belajar pakai sumpit.)
    Exercise(
        id = "u34_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak mahasiswa asing telah belajar menggunakan sumpit makan.",
        targetHanzi = "很多 留学生 都 学会 了 用 筷子 吃饭 。",
        targetPinyin = "Hěnduō liúxuéshēng dōu xuéhuì le yòng kuàizi chīfàn .",
        wordChips = listOf("很多:hěnduō", "留学生:liúxuéshēng", "都:dōu", "学会:xuéhuì", "了:le", "用:yòng", "筷子:kuàizi", "吃饭:chīfàn", "。:."),
        correctAnswer = "很多,留学生,都,学会,了,用,筷子,吃饭,。",
        audioToSpeak = "很多留学生都学会了用筷子吃饭。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sumpit & Mangkuk)
    Exercise(
        id = "u34_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s3_p1_m1", "筷子", "kuàizi", "sumpit"),
            MatchPairItem("u34_s3_p1_m2", "碗", "wǎn", "mangkuk"),
            MatchPairItem("u34_s3_p1_m3", "牛奶", "niúnǎi", "susu"),
            MatchPairItem("u34_s3_p1_m4", "早晨", "zǎochen", "pagi hari")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (sumpit -> kuàizi)
    Exercise(
        id = "u34_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumpit",
        sentenceWithBlank = "筷子 (________)",
        targetHanzi = "筷子",
        targetPinyin = "kuàizi",
        correctAnswer = "kuaizi",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "筷子"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya setiap pagi selalu minum semangkuk susu panas.",
        targetHanzi = "我 每天 早晨 都 要 喝 一 碗 热 牛奶 。",
        targetPinyin = "Wǒ měitiān zǎochen dōu yào hē yì wǎn rè niúnǎi .",
        wordChips = listOf("我:wǒ", "每天:měitiān", "早晨:zǎochen", "都:dōu", "要:yào", "喝:hē", "一:yì", "碗:wǎn", "热:rè", "牛奶:niúnǎi", "。:."),
        correctAnswer = "我,每天,早晨,都,要,喝,一,碗,热,牛奶,。",
        illustrationRes = 0,
        audioToSpeak = "我每天早晨都要喝一碗热牛奶。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 给 我 一 双 筷子 和 一 个 小 碗 。",
        targetPinyin = "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè xiǎo wǎn .",
        targetTranslation = "Tolong beri saya sepasang sumpit dan sebuah mangkuk kecil.",
        correctAnswer = "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè xiǎo wǎn .\\n请 给 我 一 双 筷子 和 一 个 小 碗 。",
        options = listOf(
            "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè xiǎo wǎn .\\n请 给 我 一 双 筷子 和 一 个 小 碗 。",
            "Qǐng gěi wǒ yì bǎ sháozi hé yí gè dà pán .\\n请 给 我 一 把 勺子 和 一 个 大 盘 。",
            "Qǐng gěi tā yì shuāng kuàizi hé yì bǎ chāzi .\\n请 给 他 一 双 筷子 和 一 把 叉子 。"
        ),
        audioToSpeak = "请给我一双筷子和一个小碗。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (碗 -> mangkuk)
    Exercise(
        id = "u34_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "碗",
        targetPinyin = "wǎn",
        targetTranslation = "mangkuk",
        correctAnswer = "mangkuk",
        audioToSpeak = "碗",
        pictureOptions = listOf(
            PictureOption("u34_s3_p1_opt7_1", "mangkuk", "", R.drawable.ic_food_rice, true),
            PictureOption("u34_s3_p1_opt7_2", "sumpit", "", R.drawable.ic_food_noodles, false),
            PictureOption("u34_s3_p1_opt7_3", "roti", "", R.drawable.ic_food_bread, false),
            PictureOption("u34_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mangkuk -> wǎn)
    Exercise(
        id = "u34_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mangkuk",
        sentenceWithBlank = "碗 (________)",
        targetHanzi = "碗",
        targetPinyin = "wǎn",
        correctAnswer = "wan",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "碗"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia makan dua mangkuk mie daging sapi.)
    Exercise(
        id = "u34_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia makan dua mangkuk mie daging sapi.",
        targetHanzi = "他 一口气 吃 了 两 碗 牛肉 面 。",
        targetPinyin = "Tā yìkǒuqì chī le liǎng wǎn niúròu miàn .",
        wordChips = listOf("他:tā", "一口气:yìkǒuqì", "吃:chī", "了:le", "两:liǎng", "碗:wǎn", "牛肉:niúròu", "面:miàn", "。:."),
        correctAnswer = "他,一口气,吃,了,两,碗,牛肉,面,。",
        audioToSpeak = "他一口气吃了两碗牛肉面。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sumpit & Mangkuk)
    Exercise(
        id = "u34_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s3_p1_m10_1", "筷子", "kuàizi", "sumpit"),
            MatchPairItem("u34_s3_p1_m10_2", "碗", "wǎn", "mangkuk"),
            MatchPairItem("u34_s3_p1_m10_3", "留学生", "liúxuéshēng", "mahasiswa asing"),
            MatchPairItem("u34_s3_p1_m10_4", "牛肉面", "niúròumiàn", "mie daging sapi")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (勺子 -> sendok)
    Exercise(
        id = "u34_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勺子",
        targetPinyin = "sháozi",
        targetTranslation = "sendok",
        correctAnswer = "sendok",
        audioToSpeak = "勺子",
        pictureOptions = listOf(
            PictureOption("u34_s3_p2_opt1", "sendok", "", R.drawable.ic_food_cup, true),
            PictureOption("u34_s3_p2_opt2", "piring", "", R.drawable.ic_food_baozi, false),
            PictureOption("u34_s3_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u34_s3_p2_opt4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Minum sup bisa pakai sendok di meja.)
    Exercise(
        id = "u34_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika minum sup bisa memakai sendok kecil di atas meja.",
        targetHanzi = "喝 汤 的 时候 可以 用 桌 上 的 小 勺子 。",
        targetPinyin = "Hē tāng de shíhou kěyǐ yòng zhuō shang de xiǎo sháozi .",
        wordChips = listOf("喝:hē", "汤:tāng", "的:de", "时候:shíhou", "可以:kěyǐ", "用:yòng", "桌:zhuō", "上:shang", "的:de", "小:xiǎo", "勺子:sháozi", "。:."),
        correctAnswer = "喝,汤,的,时候,可以,用,桌,上,的,小,勺子,。",
        audioToSpeak = "喝汤的时候可以用桌上的小勺子。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sendok & Piring)
    Exercise(
        id = "u34_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s3_p2_m1", "勺子", "sháozi", "sendok"),
            MatchPairItem("u34_s3_p2_m2", "盘子", "pánzi", "piring"),
            MatchPairItem("u34_s3_p2_m3", "喝汤", "hētāng", "minum sup"),
            MatchPairItem("u34_s3_p2_m4", "热菜", "rècài", "masakan hangat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (sendok -> sháozi)
    Exercise(
        id = "u34_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sendok",
        sentenceWithBlank = "勺子 (________)",
        targetHanzi = "勺子",
        targetPinyin = "sháozi",
        correctAnswer = "shaozi",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "勺子"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelayan membawakan piring besar penuh masakan.",
        targetHanzi = "服务员 端 上来 一 个 装 满 菜 的 大 盘子 。",
        targetPinyin = "Fúwùyuán duān shànglái yí gè zhuāng mǎn cài de dà pánzi .",
        wordChips = listOf("服务员:fúwùyuán", "端:duān", "上来:shànglái", "一:yí", "个:gè", "装:zhuāng", "满:mǎn", "菜:cài", "的:de", "大:dà", "盘子:pánzi", "。:."),
        correctAnswer = "服务员,端,上来,一,个,装,满,菜,的,大,盘子,。",
        illustrationRes = 0,
        audioToSpeak = "服务员端上来一个装满菜的大盘子。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "盘子 里 放 着 三 个 红 苹果 。",
        targetPinyin = "Pánzi lǐ fàng zhe sān gè hóng píngguǒ .",
        targetTranslation = "Di dalam piring ada tiga buah apel merah.",
        correctAnswer = "Pánzi lǐ fàng zhe sān gè hóng píngguǒ .\\n盘子 里 放 着 三 个 红 苹果 。",
        options = listOf(
            "Pánzi lǐ fàng zhe sān gè hóng píngguǒ .\\n盘子 里 放 着 三 个 红 苹果 。",
            "Pánzi lǐ fàng zhe liǎng gè huáng xiāngjiāo .\\n盘子 里 放 着 两 个 黄 香蕉 。",
            "Pánzi lǐ fàng zhe yí kuài tián dàngāo .\\n盘子 里 放 着 一 块 甜 蛋糕 。"
        ),
        audioToSpeak = "盘子里放着三个红苹果。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (盘子 -> piring)
    Exercise(
        id = "u34_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盘子",
        targetPinyin = "pánzi",
        targetTranslation = "piring",
        correctAnswer = "piring",
        audioToSpeak = "盘子",
        pictureOptions = listOf(
            PictureOption("u34_s3_p2_opt7_1", "piring", "", R.drawable.ic_food_baozi, true),
            PictureOption("u34_s3_p2_opt7_2", "cangkir", "", R.drawable.ic_food_cup, false),
            PictureOption("u34_s3_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u34_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (piring -> pánzi)
    Exercise(
        id = "u34_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "piring",
        sentenceWithBlank = "盘子 (________)",
        targetHanzi = "盘子",
        targetPinyin = "pánzi",
        correctAnswer = "panzi",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "盘子"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Anak kecil suka pakai sendok untuk makan.)
    Exercise(
        id = "u34_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak kecil suka menggunakan sendok untuk makan.",
        targetHanzi = "小 孩子 喜欢 用 小 勺子 吃饭 。",
        targetPinyin = "Xiǎo háizi xǐhuan yòng xiǎo sháozi chīfàn .",
        wordChips = listOf("小:xiǎo", "孩子:háizi", "喜欢:xǐhuan", "用:yòng", "小:xiǎo", "勺子:sháozi", "吃饭:chīfàn", "。:."),
        correctAnswer = "小,孩子,喜欢,用,小,勺子,吃饭,。",
        audioToSpeak = "小孩子喜欢用小勺子吃饭。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sendok & Piring)
    Exercise(
        id = "u34_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s3_p2_m10_1", "勺子", "sháozi", "sendok"),
            MatchPairItem("u34_s3_p2_m10_2", "盘子", "pánzi", "piring"),
            MatchPairItem("u34_s3_p2_m3", "苹果", "píngguǒ", "apel"),
            MatchPairItem("u34_s3_p2_m4", "端上来", "duān shànglái", "membawakan masakan")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Wadah Minuman & Bir Tradisional (瓶子, 饮料, 啤酒, 酒)
# =========================================================================
k4_p1_q4 = make_keys("pingzi")
k4_p1_q8 = make_keys("yinliao")
k4_p2_q4 = make_keys("pijiu")
k4_p2_q8 = make_keys("jiu")

check_tokens("请 把 喝 完 的 空 瓶子 扔 进 垃圾桶 。", "Qǐng bǎ hē wán de kōng píngzi rēng jìn lājītǒng .")
check_tokens("冰箱 里 有 果汁 和 各 种 各 样 的 饮料 。", "Bīngxiāng lǐ yǒu guǒzhī hé gè zhǒng gè yàng de yǐnliào .")
check_tokens("你 想要 喝 什么 样 的 饮料 ？", "Nǐ xiǎngyào hē shénme yàng de yǐnliào ?")
check_tokens("他 想要 吃 什么 样 的 面包 ？", "Tā xiǎngyào chī shénme yàng de miànbāo ?")
check_tokens("你 想要 买 什么 样 的 衣服 ？", "Nǐ xiǎngyào mǎi shénme yàng de yīfu ?")
check_tokens("桌 上 放 着 两 瓶 新鲜 的 饮料 。", "Zhuō shang fàng zhe liǎng píng xīnxiān de yǐnliào .")

check_tokens("看 球赛 的 时候 喝 一 杯 冰 啤酒 很 过瘾 。", "Kàn qiúsài de shíhou hē yì bēi bīng píjiǔ hěn guòyǐn .")
check_tokens("开车 的 时候 绝对 不 能 喝 含有 酒精 的 酒 。", "Kāichē de shíhou juéduì bù néng hē hányǒu jiǔjīng de jiǔ .")
check_tokens("爸爸 在 婚礼 上 喝 了 一点儿 红酒 。", "Bàba zài hūnlǐ shang hē le yìdiǎnr hóngjiǔ .")
check_tokens("哥哥 在 聚会 上 喝 了 一点儿 白酒 。", "Gēge zài jùhuì shang hē le yìdiǎnr báijiǔ .")
check_tokens("爷爷 在 晚宴 上 喝 了 一点儿 热茶 。", "Yéye zài wǎnyàn shang hē le yìdiǎnr rèchá .")
check_tokens("今天 晚上 我们 点 了 两 瓶 冰 啤酒 。", "Jīntiān wǎnshang wǒmen diǎn le liǎng píng bīng píjiǔ .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (瓶子 -> botol)
    Exercise(
        id = "u34_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "瓶子",
        targetPinyin = "píngzi",
        targetTranslation = "botol",
        correctAnswer = "botol",
        audioToSpeak = "瓶子",
        pictureOptions = listOf(
            PictureOption("u34_s4_p1_opt1", "botol", "", R.drawable.ic_food_water, true),
            PictureOption("u34_s4_p1_opt2", "teh", "", R.drawable.ic_food_tea, false),
            PictureOption("u34_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u34_s4_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Buang botol kosong ke tempat sampah.)
    Exercise(
        id = "u34_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong buang botol kosong yang sudah diminum ke tong sampah.",
        targetHanzi = "请 把 喝 完 的 空 瓶子 扔 进 垃圾桶 。",
        targetPinyin = "Qǐng bǎ hē wán de kōng píngzi rēng jìn lājītǒng .",
        wordChips = listOf("请:qǐng", "把:bǎ", "喝:hē", "完:wán", "的:de", "空:kōng", "瓶子:píngzi", "扔:rēng", "进:jìn", "垃圾桶:lājītǒng", "。:."),
        correctAnswer = "请,把,喝,完,的,空,瓶子,扔,进,垃圾桶,。",
        audioToSpeak = "请把喝完的空瓶子扔进垃圾桶。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Botol & Minuman)
    Exercise(
        id = "u34_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s4_p1_m1", "瓶子", "píngzi", "botol"),
            MatchPairItem("u34_s4_p1_m2", "饮料", "yǐnliào", "minuman"),
            MatchPairItem("u34_s4_p1_m3", "冰箱", "bīngxiāng", "kulkas"),
            MatchPairItem("u34_s4_p1_m4", "果汁", "guǒzhī", "jus buah")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (botol -> píngzi)
    Exercise(
        id = "u34_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "botol",
        sentenceWithBlank = "瓶子 (________)",
        targetHanzi = "瓶子",
        targetPinyin = "píngzi",
        correctAnswer = "pingzi",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "瓶子"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam kulkas ada jus buah dan bermacam-macam minuman.",
        targetHanzi = "冰箱 里 有 果汁 和 各 种 各 样 的 饮料 。",
        targetPinyin = "Bīngxiāng lǐ yǒu guǒzhī hé gè zhǒng gè yàng de yǐnliào .",
        wordChips = listOf("冰箱:bīngxiāng", "里:lǐ", "有:yǒu", "果汁:guǒzhī", "和:hé", "各:gè", "种:zhǒng", "各:gè", "样:yàng", "的:de", "饮料:yǐnliào", "。:."),
        correctAnswer = "冰箱,里,有,果汁,和,各,种,各,样,的,饮料,。",
        illustrationRes = 0,
        audioToSpeak = "冰箱里有果汁和各种各样的冷饮饮料。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 想要 喝 什么 样 的 饮料 ？",
        targetPinyin = "Nǐ xiǎngyào hē shénme yàng de yǐnliào ?",
        targetTranslation = "Kamu ingin minum minuman jenis apa?",
        correctAnswer = "Nǐ xiǎngyào hē shénme yàng de yǐnliào ?\\n你 想要 喝 什么 样 的 饮料 ？",
        options = listOf(
            "Nǐ xiǎngyào hē shénme yàng de yǐnliào ?\\n你 想要 喝 什么 样 的 饮料 ？",
            "Tā xiǎngyào chī shénme yàng de miànbāo ?\\n他 想要 吃 什么 样 的 面包 ？",
            "Nǐ xiǎngyào mǎi shénme yàng de yīfu ?\\n你 想要 买 什么 样 的 衣服 ？"
        ),
        audioToSpeak = "你想要喝什么样的饮料？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (饮料 -> minuman)
    Exercise(
        id = "u34_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饮料",
        targetPinyin = "yǐnliào",
        targetTranslation = "minuman",
        correctAnswer = "minuman",
        audioToSpeak = "饮料",
        pictureOptions = listOf(
            PictureOption("u34_s4_p1_opt7_1", "minuman", "", R.drawable.ic_food_water, true),
            PictureOption("u34_s4_p1_opt7_2", "roti", "", R.drawable.ic_food_bread, false),
            PictureOption("u34_s4_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u34_s4_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (minuman -> yǐnliào)
    Exercise(
        id = "u34_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minuman",
        sentenceWithBlank = "饮料 (________)",
        targetHanzi = "饮料",
        targetPinyin = "yǐnliào",
        correctAnswer = "yinliao",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "饮料"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Di atas meja ada dua botol minuman segar.)
    Exercise(
        id = "u34_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja ada dua botol minuman segar.",
        targetHanzi = "桌 上 放 着 两 瓶 新鲜 的 饮料 。",
        targetPinyin = "Zhuō shang fàng zhe liǎng píng xīnxiān de yǐnliào .",
        wordChips = listOf("桌:zhuō", "上:shang", "放:fàng", "着:zhe", "两:liǎng", "瓶:píng", "新鲜:xīnxiān", "的:de", "饮料:yǐnliào", "。:."),
        correctAnswer = "桌,上,放,着,两,瓶,新鲜,的,饮料,。",
        audioToSpeak = "桌上放着两瓶新鲜的饮料。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Botol & Minuman)
    Exercise(
        id = "u34_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s4_p1_m10_1", "瓶子", "píngzi", "botol"),
            MatchPairItem("u34_s4_p1_m2", "饮料", "yǐnliào", "minuman"),
            MatchPairItem("u34_s4_p1_m3", "垃圾桶", "lājītǒng", "tempat sampah"),
            MatchPairItem("u34_s4_p1_m4", "新鲜", "xīnxiān", "segar")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (啤酒 -> bir)
    Exercise(
        id = "u34_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "啤酒",
        targetPinyin = "píjiǔ",
        targetTranslation = "bir",
        correctAnswer = "bir",
        audioToSpeak = "啤酒",
        pictureOptions = listOf(
            PictureOption("u34_s4_p2_opt1", "bir", "", R.drawable.ic_drink_green_tea, true),
            PictureOption("u34_s4_p2_opt2", "kopi", "", R.drawable.ic_drink_coffee, false),
            PictureOption("u34_s4_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u34_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Nonton bola minum bir dingin sangat nikmat.)
    Exercise(
        id = "u34_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat nonton bola minum segelas bir dingin sangat nikmat.",
        targetHanzi = "看 球赛 的 时候 喝 一 杯 冰 啤酒 很 过瘾 。",
        targetPinyin = "Kàn qiúsài de shíhou hē yì bēi bīng píjiǔ hěn guòyǐn .",
        wordChips = listOf("看:kàn", "球赛:qiúsài", "的:de", "时候:shíhou", "喝:hē", "一:yì", "杯:bēi", "冰:bīng", "啤酒:píjiǔ", "很:hěn", "过瘾:guòyǐn", "。:."),
        correctAnswer = "看,球赛,的,时候,喝,一,杯,冰,啤酒,很,过瘾,。",
        audioToSpeak = "看球赛的时候喝一杯冰啤酒很过瘾。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bir & Alkohol)
    Exercise(
        id = "u34_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s4_p2_m1", "啤酒", "píjiǔ", "bir"),
            MatchPairItem("u34_s4_p2_m2", "酒", "jiǔ", "arak / alkohol"),
            MatchPairItem("u34_s4_p2_m3", "开车", "kāichē", "mengemudi mobil"),
            MatchPairItem("u34_s4_p2_m4", "球赛", "qiúsài", "pertandingan bola")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (bir -> píjiǔ)
    Exercise(
        id = "u34_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bir",
        sentenceWithBlank = "啤酒 (________)",
        targetHanzi = "啤酒",
        targetPinyin = "píjiǔ",
        correctAnswer = "pijiu",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "啤酒"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menyetir sama sekali tidak boleh minum alkohol.",
        targetHanzi = "开车 的 时候 绝对 不 能 喝 含有 酒精 的 酒 。",
        targetPinyin = "Kāichē de shíhou juéduì bù néng hē hányǒu jiǔjīng de jiǔ .",
        wordChips = listOf("开车:kāichē", "的:de", "时候:shíhou", "绝对:juéduì", "不:bù", "能:néng", "喝:hē", "含有:hányǒu", "酒精:jiǔjīng", "的:de", "酒:jiǔ", "。:."),
        correctAnswer = "开车,的,时候,绝对,不,能,喝,含有,酒精,的,酒,。",
        illustrationRes = 0,
        audioToSpeak = "开车的时候绝对不能喝含有酒精的酒。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 在 婚礼 上 喝 了 一点儿 红酒 。",
        targetPinyin = "Bàba zài hūnlǐ shang hē le yìdiǎnr hóngjiǔ .",
        targetTranslation = "Ayah di pernikahan minum sedikit anggur merah.",
        correctAnswer = "Bàba zài hūnlǐ shang hē le yìdiǎnr hóngjiǔ .\\n爸爸 在 婚礼 上 喝 了 一点儿 红酒 。",
        options = listOf(
            "Bàba zài hūnlǐ shang hē le yìdiǎnr hóngjiǔ .\\n爸爸 在 婚礼 上 喝 了 一点儿 红酒 。",
            "Gēge zài jùhuì shang hē le yìdiǎnr báijiǔ .\\n哥哥 在 聚会 上 喝 了 一点儿 白酒 。",
            "Yéye zài wǎnyàn shang hē le yìdiǎnr rèchá .\\n爷爷 在 晚宴 上 喝 了 一点儿 热茶 。"
        ),
        audioToSpeak = "爸爸在婚礼上喝了一点儿红酒。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (酒 -> minuman beralkohol)
    Exercise(
        id = "u34_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酒",
        targetPinyin = "jiǔ",
        targetTranslation = "minuman beralkohol",
        correctAnswer = "minuman beralkohol",
        audioToSpeak = "酒",
        pictureOptions = listOf(
            PictureOption("u34_s4_p2_opt7_1", "minuman beralkohol", "", R.drawable.ic_drink_black_tea, true),
            PictureOption("u34_s4_p2_opt7_2", "teh", "", R.drawable.ic_food_tea, false),
            PictureOption("u34_s4_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u34_s4_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (alkohol -> jiǔ)
    Exercise(
        id = "u34_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minuman beralkohol",
        sentenceWithBlank = "酒 (________)",
        targetHanzi = "酒",
        targetPinyin = "jiǔ",
        correctAnswer = "jiu",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "酒"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Malam ini kami memesan dua botol bir dingin.)
    Exercise(
        id = "u34_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam ini kami memesan dua botol bir dingin.",
        targetHanzi = "今天 晚上 我们 点 了 两 瓶 冰 啤酒 。",
        targetPinyin = "Jīntiān wǎnshang wǒmen diǎn le liǎng píng bīng píjiǔ .",
        wordChips = listOf("今天:jīntiān", "晚上:wǎnshang", "我们:wǒmen", "点:diǎn", "了:le", "两:liǎng", "瓶:píng", "冰:bīng", "啤酒:píjiǔ", "。:."),
        correctAnswer = "今天,晚上,我们,点,了,两,瓶,冰,啤酒,。",
        audioToSpeak = "今天晚上我们点了两瓶冰啤酒。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bir & Alkohol)
    Exercise(
        id = "u34_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s4_p2_m10_1", "啤酒", "píjiǔ", "bir"),
            MatchPairItem("u34_s4_p2_m10_2", "酒", "jiǔ", "minuman beralkohol"),
            MatchPairItem("u34_s4_p2_m3", "绝对", "juéduì", "mutlak / sama sekali"),
            MatchPairItem("u34_s4_p2_m4", "冰啤酒", "bīngpíjiǔ", "bir dingin es")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Air Segar, Makanan Cepat Saji, Es Krim & Evaluasi Bab 34
# =========================================================================
k5_p1_q4 = make_keys("kuangquanshui")
k5_p1_q8 = make_keys("fangbianmian")
k5_p2_q4 = make_keys("bing")
k5_p2_q8 = make_keys("bingjiling")

check_tokens("登山 前 书包 里 一定 要 带 两 瓶 矿泉水 。", "Dēngshān qián shūbāo lǐ yídìng yào dài liǎng píng kuàngquánshuǐ .")
check_tokens("加班 太 晚 的 时候 他 常 在 办公室 吃 方便面 。", "Jiābān tài wǎn de shíhou tā cháng zài bàngōngshì chī fāngbiànmiàn .")
check_tokens("请 给 我 来 一 瓶 常温 的 矿泉水 。", "Qǐng gěi wǒ lái yì píng chángwēn de kuàngquánshuǐ .")
check_tokens("请 给 他 来 一 碗 热腾腾 的 牛肉面 。", "Qǐng gěi tā lái yì wǎn rèténgténg de niúròumiàn .")
check_tokens("请 给 我 来 一 杯 冰凉 的 柠檬水 。", "Qǐng gěi wǒ lái yì bēi bīngliáng de níngméngshuǐ .")
check_tokens("煮 一 碗 热 方便面 只 需要 三 分钟 。", "Zhǔ yì wǎn rè fāngbiànmiàn zhǐ xūyào sān fēnzhōng .")

check_tokens("天 太 热 了 ， 请 在 红茶 里 加 点儿 冰 。", "Tiān tài rè le , qǐng zài hóngchá lǐ jiā diǎnr bīng .")
check_tokens("夏天 孩子 们 最 喜欢 吃 巧克力 冰激凌 。", "Xiàtiān háizi men zuì xǐhuan chī qiǎokèlì bīngjīlíng .")
check_tokens("加 了 冰 的 冷饮 非常 解渴 舒服 。", "Jiā le bīng de lěngyǐn fēicháng jiěkě shūfu .")
check_tokens("加 了 糖 的 咖啡 非常 甜美 可口 。", "Jiā le táng de kāfēi fēicháng tiánměi kěkǒu .")
check_tokens("煮 好 的 绿茶 非常 清香 怡人 。", "Zhǔ hǎo de lǜchá fēicháng qīngxiāng yírén .")
check_tokens("妹妹 买 了 一 个 甜 甜 的 冰激凌 。", "Mèimei mǎi le yí gè tián tián de bīngjīlíng .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (矿泉水 -> air mineral)
    Exercise(
        id = "u34_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矿泉水",
        targetPinyin = "kuàngquánshuǐ",
        targetTranslation = "air mineral",
        correctAnswer = "air mineral",
        audioToSpeak = "矿泉水",
        pictureOptions = listOf(
            PictureOption("u34_s5_p1_opt1", "air mineral", "", R.drawable.ic_food_water, true),
            PictureOption("u34_s5_p1_opt2", "mi", "", R.drawable.ic_food_noodles, false),
            PictureOption("u34_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u34_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Sebelum mendaki bawa dua botol air mineral.)
    Exercise(
        id = "u34_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum mendaki di tas harus bawa dua botol air mineral.",
        targetHanzi = "登山 前 书包 里 一定 要 带 两 瓶 矿泉水 。",
        targetPinyin = "Dēngshān qián shūbāo lǐ yídìng yào dài liǎng píng kuàngquánshuǐ .",
        wordChips = listOf("登山:dēngshān", "前:qián", "书包:shūbāo", "里:lǐ", "一定:yídìng", "要:yào", "带:dài", "两:liǎng", "瓶:píng", "矿泉水:kuàngquánshuǐ", "。:."),
        correctAnswer = "登山,前,书包,里,一定,要,带,两,瓶,矿泉水,。",
        audioToSpeak = "登山前书包里一定要带两瓶矿泉水。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Air Mineral & Mi Instan)
    Exercise(
        id = "u34_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s5_p1_m1", "矿泉水", "kuàngquánshuǐ", "air mineral"),
            MatchPairItem("u34_s5_p1_m2", "方便面", "fāngbiànmiàn", "mi instan"),
            MatchPairItem("u34_s5_p1_m3", "登山", "dēngshān", "mendaki gunung"),
            MatchPairItem("u34_s5_p1_m4", "加班", "jiābān", "lembur kerja")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (air mineral -> kuàngquánshuǐ)
    Exercise(
        id = "u34_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air mineral",
        sentenceWithBlank = "矿泉水 (________)",
        targetHanzi = "矿泉水",
        targetPinyin = "kuàngquánshuǐ",
        correctAnswer = "kuangquanshui",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "矿泉水"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lembur terlalu malam dia sering makan mi instan di kantor.",
        targetHanzi = "加班 太 晚 的 时候 他 常 在 办公室 吃 方便面 。",
        targetPinyin = "Jiābān tài wǎn de shíhou tā cháng zài bàngōngshì chī fāngbiànmiàn .",
        wordChips = listOf("加班:jiābān", "太:tài", "晚:wǎn", "的:de", "时候:shíhou", "他:tā", "常:cháng", "在:zài", "办公室:bàngōngshì", "吃:chī", "方便面:fāngbiànmiàn", "。:."),
        correctAnswer = "加班,太,晚,的,时候,他,常,在,办公室,吃,方便面,。",
        illustrationRes = 0,
        audioToSpeak = "加班太晚的时候他常在办公室吃方便面。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 给 我 来 一 瓶 常温 的 矿泉水 。",
        targetPinyin = "Qǐng gěi wǒ lái yì píng chángwēn de kuàngquánshuǐ .",
        targetTranslation = "Tolong beri saya sebotol air mineral suhu normal.",
        correctAnswer = "Qǐng gěi wǒ lái yì píng chángwēn de kuàngquánshuǐ .\\n请 给 我 来 一 瓶 常温 的 矿泉水 。",
        options = listOf(
            "Qǐng gěi wǒ lái yì píng chángwēn de kuàngquánshuǐ .\\n请 给 我 来 一 瓶 常温 的 矿泉水 。",
            "Qǐng gěi tā lái yì wǎn rèténgténg de niúròumiàn .\\n请 给 他 来 一 碗 热腾腾 的 牛肉面 。",
            "Qǐng gěi wǒ lái yì bēi bīngliáng de níngméngshuǐ .\\n请 给 我 来 一 杯 冰凉 的 柠檬水 。"
        ),
        audioToSpeak = "请给我来一瓶常温的矿泉水。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (方便面 -> mi instan)
    Exercise(
        id = "u34_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方便面",
        targetPinyin = "fāngbiànmiàn",
        targetTranslation = "mi instan",
        correctAnswer = "mi instan",
        audioToSpeak = "方便面",
        pictureOptions = listOf(
            PictureOption("u34_s5_p1_opt7_1", "mi instan", "", R.drawable.ic_food_noodles, true),
            PictureOption("u34_s5_p1_opt7_2", "air", "", R.drawable.ic_food_water, false),
            PictureOption("u34_s5_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u34_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mi instan -> fāngbiànmiàn)
    Exercise(
        id = "u34_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mi instan",
        sentenceWithBlank = "方便面 (________)",
        targetHanzi = "方便面",
        targetPinyin = "fāngbiànmiàn",
        correctAnswer = "fangbianmian",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "方便面"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Masak mi instan hanya butuh 3 menit.)
    Exercise(
        id = "u34_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memasak semangkuk mi instan panas hanya butuh tiga menit.",
        targetHanzi = "煮 一 碗 热 方便面 只 需要 三 分钟 。",
        targetPinyin = "Zhǔ yì wǎn rè fāngbiànmiàn zhǐ xūyào sān fēnzhōng .",
        wordChips = listOf("煮:zhǔ", "一:yì", "碗:wǎn", "热:rè", "方便面:fāngbiànmiàn", "只:zhǐ", "需要:xūyào", "三:sān", "分钟:fēnzhōng", "。:."),
        correctAnswer = "煮,一,碗,热,方便面,只,需要,三,分钟,。",
        audioToSpeak = "煮一碗热方便面只需要三分钟。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Air Mineral & Mi)
    Exercise(
        id = "u34_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s5_p1_m10_1", "矿泉水", "kuàngquánshuǐ", "air mineral"),
            MatchPairItem("u34_s5_p1_m2", "方便面", "fāngbiànmiàn", "mi instan"),
            MatchPairItem("u34_s5_p1_m3", "办公室", "bàngōngshì", "kantor"),
            MatchPairItem("u34_s5_p1_m4", "分钟", "fēnzhōng", "menit")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (冰 -> es batu / dingin)
    Exercise(
        id = "u34_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冰",
        targetPinyin = "bīng",
        targetTranslation = "es batu / dingin",
        correctAnswer = "es batu / dingin",
        audioToSpeak = "冰",
        pictureOptions = listOf(
            PictureOption("u34_s5_p2_opt1", "es batu / dingin", "", R.drawable.ic_weather_cold, true),
            PictureOption("u34_s5_p2_opt2", "teh", "", R.drawable.ic_food_tea, false),
            PictureOption("u34_s5_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u34_s5_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Hari panas, tambahkan es di teh hitam.)
    Exercise(
        id = "u34_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari terlalu panas, tolong tambahkan sedikit es di teh hitam.",
        targetHanzi = "天 太 热 了 ， 请 在 红茶 里 加 点儿 冰 。",
        targetPinyin = "Tiān tài rè le , qǐng zài hóngchá lǐ jiā diǎnr bīng .",
        wordChips = listOf("天:tiān", "太:tài", "热:rè", "了:le", "，:,", "请:qǐng", "在:zài", "红茶:hóngchá", "里:lǐ", "加:jiā", "点儿:diǎnr", "冰:bīng", "。:."),
        correctAnswer = "天,太,热,了,，,请,在,红茶,里,加,点儿,冰,。",
        audioToSpeak = "天太热了，请在红茶里加点儿冰。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Es & Es Krim)
    Exercise(
        id = "u34_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s5_p2_m1", "冰", "bīng", "es / dingin"),
            MatchPairItem("u34_s5_p2_m2", "冰激凌", "bīngjīlíng", "es krim"),
            MatchPairItem("u34_s5_p2_m3", "红茶", "hóngchá", "teh hitam"),
            MatchPairItem("u34_s5_p2_m4", "巧克力", "qiǎokèlì", "cokelat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (es -> bīng)
    Exercise(
        id = "u34_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "es / dingin",
        sentenceWithBlank = "冰 (________)",
        targetHanzi = "冰",
        targetPinyin = "bīng",
        correctAnswer = "bing",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "冰"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas anak-anak paling suka makan es krim cokelat.",
        targetHanzi = "夏天 孩子 们 最 喜欢 吃 巧克力 冰激凌 。",
        targetPinyin = "Xiàtiān háizi men zuì xǐhuan chī qiǎokèlì bīngjīlíng .",
        wordChips = listOf("夏天:xiàtiān", "孩子:háizi", "们:men", "最:zuì", "喜欢:xǐhuan", "吃:chī", "巧克力:qiǎokèlì", "冰激凌:bīngjīlíng", "。:."),
        correctAnswer = "夏天,孩子,们,最,喜欢,吃,巧克力,冰激凌,。",
        illustrationRes = 0,
        audioToSpeak = "夏天孩子们最喜欢吃巧克力冰激凌。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "加 了 冰 的 冷饮 非常 解渴 舒服 。",
        targetPinyin = "Jiā le bīng de lěngyǐn fēicháng jiěkě shūfu .",
        targetTranslation = "Minuman dingin dengan es sangat melegakan dahaga.",
        correctAnswer = "Jiā le bīng de lěngyǐn fēicháng jiěkě shūfu .\\n加 了 冰 的 冷饮 非常 解渴 舒服 。",
        options = listOf(
            "Jiā le bīng de lěngyǐn fēicháng jiěkě shūfu .\\n加 了 冰 的 冷饮 非常 解渴 舒服 。",
            "Jiā le táng de kāfēi fēicháng tiánměi kěkǒu .\\n加 了 糖 的 咖啡 非常 甜美 可口 。",
            "Zhǔ hǎo de lǜchá fēicháng qīngxiāng yírén .\\n煮 好 的 绿茶 非常 清香 怡人 。"
        ),
        audioToSpeak = "加了冰的冷饮非常解渴舒服。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (冰激凌 -> es krim)
    Exercise(
        id = "u34_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冰激凌",
        targetPinyin = "bīngjīlíng",
        targetTranslation = "es krim",
        correctAnswer = "es krim",
        audioToSpeak = "冰激凌",
        pictureOptions = listOf(
            PictureOption("u34_s5_p2_opt7_1", "es krim", "", R.drawable.ic_birthday_cake, true),
            PictureOption("u34_s5_p2_opt7_2", "teh", "", R.drawable.ic_food_tea, false),
            PictureOption("u34_s5_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u34_s5_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (es krim -> bīngjīlíng)
    Exercise(
        id = "u34_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "es krim",
        sentenceWithBlank = "冰激凌 (________)",
        targetHanzi = "冰激凌",
        targetPinyin = "bīngjīlíng",
        correctAnswer = "bingjiling",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "冰激凌"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Adik membeli es krim yang manis.)
    Exercise(
        id = "u34_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuan membeli sebuah es krim yang manis.",
        targetHanzi = "妹妹 买 了 一 个 甜 甜 的 冰激凌 。",
        targetPinyin = "Mèimei mǎi le yí gè tián tián de bīngjīlíng .",
        wordChips = listOf("妹妹:mèimei", "买:mǎi", "了:le", "一:yí", "个:gè", "甜:tián", "甜:tián", "的:de", "冰激凌:bīngjīlíng", "。:."),
        correctAnswer = "妹妹,买,了,一,个,甜,甜,的,冰激凌,。",
        audioToSpeak = "妹妹买了一个甜甜的冰激凌。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kuliner Bab 34)
    Exercise(
        id = "u34_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s5_p2_m10_1", "蛋糕", "dàngāo", "kue tart"),
            MatchPairItem("u34_s5_p2_m10_2", "筷子", "kuàizi", "sumpit"),
            MatchPairItem("u34_s5_p2_m10_3", "啤酒", "píjiǔ", "bir"),
            MatchPairItem("u34_s5_p2_m10_4", "冰激凌", "bīngjīlíng", "es krim")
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
    file_path = os.path.join(base_dir, f"Bab34Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab34Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab34Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 34 Stage 1 to 5 data files generated successfully!")
