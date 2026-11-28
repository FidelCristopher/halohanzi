#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 43 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Portal Web, Bacaan Digital & Media Berita (网站, 电子书, 耳机, 报纸)
# =========================================================================
k1_p1_q4 = make_keys("wangzhan")
k1_p1_q8 = make_keys("dianzishu")
k1_p2_q4 = make_keys("erji")
k1_p2_q8 = make_keys("baozhi")

check_tokens("你 能 登录 我们 学校 的 官方 网站 。", "Nǐ néng dēnglù wǒmen xuéxiào de guānfāng wǎngzhàn .")
check_tokens("看 电子书 随身 携带 起来 非常 轻便 。", "Kàn diànzǐshū suíshēn xiédài qǐlái fēicháng qīngbiàn .")
check_tokens("这个 网站 有 很多 汉语 学习 资料 。", "Zhège wǎngzhàn yǒu hěnduō Hànyǔ xuéxí zīliào .")
check_tokens("那个 平台 有 很多 英语 视听 资源 。", "Nàge píngtái yǒu hěnduō Yīngyǔ shìtīng zīyuán .")
check_tokens("这家 论坛 有 很多 科学 讨论 贴文 。", "Zhèjiā lùntán yǒu hěnduō kēxué tǎolùn tiēwén .")
check_tokens("我 在 网上 下载 了 新 电子书 。", "Wǒ zài wǎngshang xiàzài le xīn diànzǐshū .")

check_tokens("在 安静 的 地方 听歌 请 戴 耳机 。", "Zài ānjìng de dìfang tīnggē qǐng dài ěrjī .")
check_tokens("爷爷 每天 早晨 喝 茶 的 时候 读 报纸 。", "Yéye měitiān zǎochen hē chá de shíhou dú bàozhǐ .")
check_tokens("这 副 新 耳机 的 音质 非常 清楚 。", "Zhè fù xīn ěrjī de yīnzhì fēicháng qīngchu .")
check_tokens("那 台 新 电脑 的 屏幕 非常 明亮 。", "Nà tái xīn diànnǎo de píngmù fēicháng míngliàng .")
check_tokens("这 部 新 手机 的 反应 非常 灵敏 。", "Zhè bù xīn shǒujī de fǎnyìng fēicháng língmǐn .")
check_tokens("桌 上 放 着 今天的 报纸 和 茶 。", "Zhuō shang fàng zhe jīntiānde bàozhǐ hé chá .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (网站 -> situs web)
    Exercise(
        id = "u43_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s1_p1_opt1", "situs web", "", R.drawable.ic_work_computer, true),
            PictureOption("u43_s1_p1_opt2", "buku", "", R.drawable.ic_edu_notebook, false),
            PictureOption("u43_s1_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u43_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kamu bisa login ke website resmi sekolah.)
    Exercise(
        id = "u43_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu bisa masuk ke website resmi sekolah kami.",
        targetHanzi = "你 能 登录 我们 学校 的 官方 网站 。",
        targetPinyin = "Nǐ néng dēnglù wǒmen xuéxiào de guānfāng wǎngzhàn .",
        wordChips = listOf("你:nǐ", "能:néng", "登录:dēnglù", "我们:wǒmen", "学校:xuéxiào", "的:de", "官方:guānfāng", "网站:wǎngzhàn", "。:."),
        correctAnswer = "你,能,登录,我们,学校,的,官方,网站,。",
        audioToSpeak = "你可以登录我们学校的官方网站查询招生简章。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Website & E-Book)
    Exercise(
        id = "u43_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s1_p1_m1", "网站", "wǎngzhàn", "situs web / website"),
            MatchPairItem("u43_s1_p1_m2", "电子书", "diànzǐshū", "buku elektronik / e-book"),
            MatchPairItem("u43_s1_p1_m3", "官方", "guānfāng", "resmi"),
            MatchPairItem("u43_s1_p1_m4", "轻便", "qīngbiàn", "ringan praktis")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (situs web -> wǎngzhàn)
    Exercise(
        id = "u43_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "situs web",
        sentenceWithBlank = "网站 (________)",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        correctAnswer = "wangzhan",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "网站"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membaca e-book di tablet sangat ringan dan praktis.",
        targetHanzi = "看 电子书 随身 携带 起来 非常 轻便 。",
        targetPinyin = "Kàn diànzǐshū suíshēn xiédài qǐlái fēicháng qīngbiàn .",
        wordChips = listOf("看:kàn", "电子书:diànzǐshū", "随身:suíshēn", "携带:xiédài", "起来:qǐlái", "非常:fēicháng", "轻便:qīngbiàn", "。:."),
        correctAnswer = "看,电子书,随身,携带,起来,非常,轻便,。",
        illustrationRes = 0,
        audioToSpeak = "在平板电脑上看电子书携带起来非常轻便。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 网站 有 很多 汉语 学习 资料 。",
        targetPinyin = "Zhège wǎngzhàn yǒu hěnduō Hànyǔ xuéxí zīliào .",
        targetTranslation = "Website ini memiliki banyak materi belajar bahasa Mandarin.",
        correctAnswer = "Zhège wǎngzhàn yǒu hěnduō Hànyǔ xuéxí zīliào .\\n这个 网站 有 很多 汉语 学习 资料 。",
        options = listOf(
            "Zhège wǎngzhàn yǒu hěnduō Hànyǔ xuéxí zīliào .\\n这个 网站 有 很多 汉语 学习 资料 。",
            "Nàge píngtái yǒu hěnduō Yīngyǔ shìtīng zīyuán .\\n那个 平台 有 很多 英语 视听 资源 。",
            "Zhèjiā lùntán yǒu hěnduō kēxué tǎolùn tiēwén .\\n这家 论坛 有 很多 科学 讨论 贴文 。"
        ),
        audioToSpeak = "这个网站有很多汉语学习资料。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (电子书 -> buku elektronik)
    Exercise(
        id = "u43_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "e-book",
        correctAnswer = "e-book",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s1_p1_opt7_1", "e-book", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u43_s1_p1_opt7_2", "komputer", "", R.drawable.ic_work_computer, false),
            PictureOption("u43_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s1_p1_opt7_4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (buku elektronik -> diànzǐshū)
    Exercise(
        id = "u43_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku elektronik / e-book",
        sentenceWithBlank = "电子书 (________)",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        correctAnswer = "dianzishu",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "电子书"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Saya mengunduh e-book baru di internet.)
    Exercise(
        id = "u43_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mengunduh e-book baru di internet.",
        targetHanzi = "我 在 网上 下载 了 新 电子书 。",
        targetPinyin = "Wǒ zài wǎngshang xiàzài le xīn diànzǐshū .",
        wordChips = listOf("我:wǒ", "在:zài", "网上:wǎngshang", "下载:xiàzài", "了:le", "新:xīn", "电子书:diànzǐshū", "。:."),
        correctAnswer = "我,在,网上,下载,了,新,电子书,。",
        audioToSpeak = "我在网上下载了新电子书。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Website & E-Book)
    Exercise(
        id = "u43_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s1_p1_m10_1", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s1_p1_m10_2", "电子书", "diànzǐshū", "e-book"),
            MatchPairItem("u43_s1_p1_m3", "下载", "xiàzài", "mengunduh"),
            MatchPairItem("u43_s1_p1_m4", "资料", "zīliào", "materi data")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (耳机 -> headphone)
    Exercise(
        id = "u43_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "耳机",
        targetPinyin = "ěrjī",
        targetTranslation = "headphone",
        correctAnswer = "headphone",
        audioToSpeak = "耳机",
        pictureOptions = listOf(
            PictureOption("u43_s1_p2_opt1", "headphone", "", R.drawable.ic_digi_music_sing, true),
            PictureOption("u43_s1_p2_opt2", "koran", "", R.drawable.ic_edu_notebook, false),
            PictureOption("u43_s1_p2_opt3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u43_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Di tempat tenang dengar lagu pakailah earphone.)
    Exercise(
        id = "u43_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di tempat tenang saat dengar lagu tolong pakai earphone.",
        targetHanzi = "在 安静 的 地方 听歌 请 戴 耳机 。",
        targetPinyin = "Zài ānjìng de dìfang tīnggē qǐng dài ěrjī .",
        wordChips = listOf("在:zài", "安静:ānjìng", "的:de", "地方:dìfang", "听歌:tīnggē", "请:qǐng", "戴:dài", "耳机:ěrjī", "。:."),
        correctAnswer = "在,安静,的,地方,听歌,请,戴,耳机,。",
        audioToSpeak = "在安静的公共场所听音乐时请自觉佩戴耳机。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Earphone & Koran)
    Exercise(
        id = "u43_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s1_p2_m1", "耳机", "ěrjī", "earphone / headphone"),
            MatchPairItem("u43_s1_p2_m2", "报纸", "bàozhǐ", "koran / surat kabar"),
            MatchPairItem("u43_s1_p2_m3", "喝茶", "hēchá", "minum teh"),
            MatchPairItem("u43_s1_p2_m4", "戴上", "dàishang", "mengenakan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (headphone -> ěrjī)
    Exercise(
        id = "u43_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "earphone / headphone",
        sentenceWithBlank = "耳机 (________)",
        targetHanzi = "耳机",
        targetPinyin = "ěrjī",
        correctAnswer = "erji",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "耳机"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek tiap pagi saat minum teh membaca koran.",
        targetHanzi = "爷爷 每天 早晨 喝 茶 的 时候 读 报纸 。",
        targetPinyin = "Yéye měitiān zǎochen hē chá de shíhou dú bàozhǐ .",
        wordChips = listOf("爷爷:yéye", "每天:měitiān", "早晨:zǎochen", "喝:hē", "茶:chá", "的:de", "时候:shíhou", "读:dú", "报纸:bàozhǐ", "。:."),
        correctAnswer = "爷爷,每天,早晨,喝,茶,的,时候,读,报纸,。",
        illustrationRes = 0,
        audioToSpeak = "爷爷每天早晨喝茶的时候喜欢浏览当天的报纸。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 副 新 耳机 的 音质 非常 清楚 。",
        targetPinyin = "Zhè fù xīn ěrjī de yīnzhì fēicháng qīngchu .",
        targetTranslation = "Headphone baru ini kualitas suaranya sangat jernih.",
        correctAnswer = "Zhè fù xīn ěrjī de yīnzhì fēicháng qīngchu .\\n这 副 新 耳机 的 音质 非常 清楚 。",
        options = listOf(
            "Zhè fù xīn ěrjī de yīnzhì fēicháng qīngchu .\\n这 副 新 耳机 的 音质 非常 清楚 。",
            "Nà tái xīn diànnǎo de píngmù fēicháng míngliàng .\\n那 台 新 电脑 的 屏幕 非常 明亮 。",
            "Zhè bù xīn shǒujī de fǎnyìng fēicháng língmǐn .\\n这 部 新 手机 的 反应 非常 灵敏 。"
        ),
        audioToSpeak = "这副新耳机的音质非常清楚。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (报纸 -> koran)
    Exercise(
        id = "u43_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报纸",
        targetPinyin = "bàozhǐ",
        targetTranslation = "koran",
        correctAnswer = "koran",
        audioToSpeak = "报纸",
        pictureOptions = listOf(
            PictureOption("u43_s1_p2_opt7_1", "koran", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u43_s1_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u43_s1_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s1_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (koran -> bàozhǐ)
    Exercise(
        id = "u43_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "koran",
        sentenceWithBlank = "报纸 (________)",
        targetHanzi = "报纸",
        targetPinyin = "bàozhǐ",
        correctAnswer = "baozhi",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "报纸"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Di atas meja ada koran hari ini dan teh.)
    Exercise(
        id = "u43_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja ada koran hari ini dan secangkir teh.",
        targetHanzi = "桌 上 放 着 今天的 报纸 和 茶 。",
        targetPinyin = "Zhuō shang fàng zhe jīntiānde bàozhǐ hé chá .",
        wordChips = listOf("桌:zhuō", "上:shang", "放:fàng", "着:zhe", "今天的:jīntiānde", "报纸:bàozhǐ", "和:hé", "茶:chá", "。:."),
        correctAnswer = "桌,上,放,着,今天的,报纸,和,茶,。",
        audioToSpeak = "桌上放着今天的报纸和茶。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Headphone & Koran)
    Exercise(
        id = "u43_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s1_p2_m10_1", "耳机", "ěrjī", "earphone"),
            MatchPairItem("u43_s1_p2_m10_2", "报纸", "bàozhǐ", "koran"),
            MatchPairItem("u43_s1_p2_m3", "音质", "yīnzhì", "kualitas suara"),
            MatchPairItem("u43_s1_p2_m4", "今天", "jīntiān", "hari ini")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Warta Berita & Korespondensi Surat-Menyurat (新闻, 信, 封, 邮件)
# =========================================================================
k2_p1_q4 = make_keys("xinwen")
k2_p1_q8 = make_keys("xin")
k2_p2_q4 = make_keys("feng")
k2_p2_q8 = make_keys("youjian")

check_tokens("每天 晚上 一家 人 收看 电视 新闻 。", "Měitiān wǎnshang yìjiā rén shōukàn diànshì xīnwén .")
check_tokens("他 收到 了 好友 寄 来 的 信 。", "Tā shōudào le hǎoyǒu jì lái de xìn .")
check_tokens("广播 新闻 播报 了 今天 的 天气 。", "Guǎngbō xīnwén bōbào le jīntiān de tiānqì .")
check_tokens("电视 报道 播发 了 昨夜 的 战况 。", "Diànshì bàodào bōfā le zuóyè de zhànkuàng .")
check_tokens("网络 媒体 推送 了 突发 的 消息 。", "Wǎngluò méitǐ tuīsòng le tūfā de xiāoxi .")
check_tokens("我 想 给 老师 写 一 封 回信 。", "Wǒ xiǎng gěi lǎoshī xiě yì fēng huíxìn .")

check_tokens("昨天 我 给 老师 写 了 一 封 信 。", "Zuótiān wǒ gěi lǎoshī xiě le yì fēng xìn .")
check_tokens("重要 资料 请 发 电子 邮件 给我 。", "Zhòngyào zīliào qǐng fā diànzǐ yóujiàn gěiwǒ .")
check_tokens("我 刚 给 经理 发 了 一 封 邮件 。", "Wǒ gāng gěi jīnglǐ fā le yì fēng yóujiàn .")
check_tokens("他 刚 给 客户 寄 了 一 份 报价 。", "Tā gāng gěi kèhù jì le yí fèn bàojià .")
check_tokens("她 刚 给 主管 报 了 一 张 账目 。", "Tā gāng gěi zhǔguǎn bào le yì zhāng zhàngmù .")
check_tokens("请 查收 我 发 的 电子 邮件 。", "Qǐng cháshōu wǒ fā de diànzǐ yóujiàn .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (新闻 -> berita)
    Exercise(
        id = "u43_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新闻",
        targetPinyin = "xīnwén",
        targetTranslation = "berita",
        correctAnswer = "berita",
        audioToSpeak = "新闻",
        pictureOptions = listOf(
            PictureOption("u43_s2_p1_opt1", "berita", "", R.drawable.ic_hobby_tv, true),
            PictureOption("u43_s2_p1_opt2", "surat", "", R.drawable.ic_edu_notebook, false),
            PictureOption("u43_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Tiap malam sekeluarga menonton berita TV.)
    Exercise(
        id = "u43_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tiap malam sekeluarga menonton siaran berita TV.",
        targetHanzi = "每天 晚上 一家 人 收看 电视 新闻 。",
        targetPinyin = "Měitiān wǎnshang yìjiā rén shōukàn diànshì xīnwén .",
        wordChips = listOf("每天:měitiān", "晚上:wǎnshang", "一家:yìjiā", "人:rén", "收看:shōukàn", "电视:diànshì", "新闻:xīnwén", "。:."),
        correctAnswer = "每天,晚上,一家,人,收看,电视,新闻,。",
        audioToSpeak = "每天晚上七点全家人都会收看全国电视新闻。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Berita & Surat)
    Exercise(
        id = "u43_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s2_p1_m1", "新闻", "xīnwén", "berita / warta"),
            MatchPairItem("u43_s2_p1_m2", "信", "xìn", "surat pos"),
            MatchPairItem("u43_s2_p1_m3", "电视", "diànshì", "televisi"),
            MatchPairItem("u43_s2_p1_m4", "手写", "shǒuxiě", "tulisan tangan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (berita -> xīnwén)
    Exercise(
        id = "u43_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berita",
        sentenceWithBlank = "新闻 (________)",
        targetHanzi = "新闻",
        targetPinyin = "xīnwén",
        correctAnswer = "xinwen",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "新闻"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menerima surat yang dikirim dari sahabatnya.",
        targetHanzi = "他 收到 了 好友 寄 来 的 信 。",
        targetPinyin = "Tā shōudào le hǎoyǒu jì lái de xìn .",
        wordChips = listOf("他:tā", "收到:shōudào", "了:le", "好友:hǎoyǒu", "寄:jì", "来:lái", "的:de", "信:xìn", "。:."),
        correctAnswer = "他,收到,了,好友,寄,来,的,信,。",
        illustrationRes = 0,
        audioToSpeak = "他收到了一封从远方好友那里寄来的手写信。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "广播 新闻 播报 了 今天 的 天气 。",
        targetPinyin = "Guǎngbō xīnwén bōbào le jīntiān de tiānqì .",
        targetTranslation = "Berita radio menyiarkan cuaca hari ini.",
        correctAnswer = "Guǎngbō xīnwén bōbào le jīntiān de tiānqì .\\n广播 新闻 播报 了 今天 的 天气 。",
        options = listOf(
            "Guǎngbō xīnwén bōbào le jīntiān de tiānqì .\\n广播 新闻 播报 了 今天 的 天气 。",
            "Diànshì bàodào bōfā le zuóyè de zhànkuàng .\\n电视 报道 播发 了 昨夜 的 战况 。",
            "Wǎngluò méitǐ tuīsòng le tūfā de xiāoxi .\\n网络 媒体 推送 了 突发 的 消息 。"
        ),
        audioToSpeak = "广播新闻播报了今天的天气。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (信 -> surat)
    Exercise(
        id = "u43_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信",
        targetPinyin = "xìn",
        targetTranslation = "surat pos",
        correctAnswer = "surat pos",
        audioToSpeak = "信",
        pictureOptions = listOf(
            PictureOption("u43_s2_p1_opt7_1", "surat pos", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u43_s2_p1_opt7_2", "telepon", "", R.drawable.ic_comm_phone, false),
            PictureOption("u43_s2_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u43_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (surat -> xìn)
    Exercise(
        id = "u43_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "surat pos",
        sentenceWithBlank = "信 (________)",
        targetHanzi = "信",
        targetPinyin = "xìn",
        correctAnswer = "xin",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "信"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Saya ingin membalas sepucuk surat untuk guru.)
    Exercise(
        id = "u43_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya ingin menulis sepucuk surat balasan untuk guru.",
        targetHanzi = "我 想 给 老师 写 一 封 回信 。",
        targetPinyin = "Wǒ xiǎng gěi lǎoshī xiě yì fēng huíxìn .",
        wordChips = listOf("我:wǒ", "想:xiǎng", "给:gěi", "老师:lǎoshī", "写:xiě", "一:yì", "封:fēng", "回信:huíxìn", "。:."),
        correctAnswer = "我,想,给,老师,写,一,封,回信,。",
        audioToSpeak = "我想给老师写一封回信。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Berita & Surat)
    Exercise(
        id = "u43_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s2_p1_m10_1", "新闻", "xīnwén", "berita"),
            MatchPairItem("u43_s2_p1_m10_2", "信", "xìn", "surat"),
            MatchPairItem("u43_s2_p1_m3", "收看", "shōukàn", "menonton"),
            MatchPairItem("u43_s2_p1_m4", "回信", "huíxìn", "surat balasan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (邮件 -> email)
    Exercise(
        id = "u43_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮件",
        targetPinyin = "yóujiàn",
        targetTranslation = "email",
        correctAnswer = "email",
        audioToSpeak = "邮件",
        pictureOptions = listOf(
            PictureOption("u43_s2_p2_opt1", "email", "", R.drawable.ic_work_computer, true),
            PictureOption("u43_s2_p2_opt2", "surat", "", R.drawable.ic_edu_notebook, false),
            PictureOption("u43_s2_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kemarin saya menulis sepucuk surat untuk guru.)
    Exercise(
        id = "u43_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemarin saya menulis sepucuk surat untuk guru.",
        targetHanzi = "昨天 我 给 老师 写 了 一 封 信 。",
        targetPinyin = "Zuótiān wǒ gěi lǎoshī xiě le yì fēng xìn .",
        wordChips = listOf("昨天:zuótiān", "我:wǒ", "给:gěi", "老师:lǎoshī", "写:xiě", "了:le", "一:yì", "封:fēng", "信:xìn", "。:."),
        correctAnswer = "昨天,我,给,老师,写,了,一,封,信,。",
        audioToSpeak = "我昨天给以前的老师写了一封信。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Satuan Surat & Surel)
    Exercise(
        id = "u43_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s2_p2_m1", "封", "fēng", "pucuk (satuan)"),
            MatchPairItem("u43_s2_p2_m2", "邮件", "yóujiàn", "email / surel"),
            MatchPairItem("u43_s2_p2_m3", "附件", "fùjiàn", "lampiran berkas"),
            MatchPairItem("u43_s2_p2_m4", "发送", "fāsòng", "mengirim")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (pucuk surat -> fēng)
    Exercise(
        id = "u43_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pucuk (satuan surat)",
        sentenceWithBlank = "封 (________)",
        targetHanzi = "封",
        targetPinyin = "fēng",
        correctAnswer = "feng",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "封"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Data penting tolong kirimkan lewat email kepada saya.",
        targetHanzi = "重要 资料 请 发 电子 邮件 给我 。",
        targetPinyin = "Zhòngyào zīliào qǐng fā diànzǐ yóujiàn gěiwǒ .",
        wordChips = listOf("重要:zhòngyào", "资料:zīliào", "请:qǐng", "发:fā", "电子:diànzǐ", "邮件:yóujiàn", "给我:gěiwǒ", "。:."),
        correctAnswer = "重要,资料,请,发,电子,邮件,给我,。",
        illustrationRes = 0,
        audioToSpeak = "重要的数据资料请发电子邮件给我。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 刚 给 经理 发 了 一 封 邮件 。",
        targetPinyin = "Wǒ gāng gěi jīnglǐ fā le yì fēng yóujiàn .",
        targetTranslation = "Saya baru saja mengirim sepucuk email ke manajer.",
        correctAnswer = "Wǒ gāng gěi jīnglǐ fā le yì fēng yóujiàn .\\n我 刚 给 经理 发 了 一 封 邮件 。",
        options = listOf(
            "Wǒ gāng gěi jīnglǐ fā le yì fēng yóujiàn .\\n我 刚 给 经理 发 了 一 封 邮件 。",
            "Tā gāng gěi kèhù jì le yí fèn bàojià .\\n他 刚 给 客户 寄 了 一 份 报价 。",
            "Tā gāng gěi zhǔguǎn bào le yì zhāng zhàngmù .\\n她 刚 给 主管 报 了 一 张 账目 。"
        ),
        audioToSpeak = "我刚给经理发了一封邮件。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (封 -> sepucuk surat)
    Exercise(
        id = "u43_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "封",
        targetPinyin = "fēng",
        targetTranslation = "pucuk surat",
        correctAnswer = "pucuk surat",
        audioToSpeak = "封",
        pictureOptions = listOf(
            PictureOption("u43_s2_p2_opt7_1", "pucuk surat", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u43_s2_p2_opt7_2", "komputer", "", R.drawable.ic_work_computer, false),
            PictureOption("u43_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s2_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (email -> yóujiàn)
    Exercise(
        id = "u43_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "email / surel",
        sentenceWithBlank = "邮件 (________)",
        targetHanzi = "邮件",
        targetPinyin = "yóujiàn",
        correctAnswer = "youjian",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "邮件"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Tolong periksa email yang saya kirim.)
    Exercise(
        id = "u43_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong periksa email yang saya kirimkan.",
        targetHanzi = "请 查收 我 发 的 电子 邮件 。",
        targetPinyin = "Qǐng cháshōu wǒ fā de diànzǐ yóujiàn .",
        wordChips = listOf("请:qǐng", "查收:cháshōu", "我:wǒ", "发:fā", "的:de", "电子:diànzǐ", "邮件:yóujiàn", "。:."),
        correctAnswer = "请,查收,我,发,的,电子,邮件,。",
        audioToSpeak = "请查收我发的电子邮件。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pucuk Surat & Surel)
    Exercise(
        id = "u43_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s2_p2_m10_1", "封", "fēng", "pucuk surat"),
            MatchPairItem("u43_s2_p2_m10_2", "邮件", "yóujiàn", "email"),
            MatchPairItem("u43_s2_p2_m3", "资料", "zīliào", "berkas data"),
            MatchPairItem("u43_s2_p2_m4", "查收", "cháshōu", "periksa terima")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Kotak Surat, Daya Perangkat & Nomor Kontak (邮箱, 开机, 关机, 号码)
# =========================================================================
k3_p1_q4 = make_keys("youxiang")
k3_p1_q8 = make_keys("kaiji")
k3_p2_q4 = make_keys("guanji")
k3_p2_q8 = make_keys("haoma")

check_tokens("请 在 表格 上 写 个人 邮箱 。", "Qǐng zài biǎogé shang xiě gèrén yóuxiāng .")
check_tokens("按 住 电源 键 三 秒钟 即可 开机 。", "Àn zhù diànyuán jiàn sān miǎozhōng jíkě kāijī .")
check_tokens("我 的 电子 邮箱 空间 已经 满 了 。", "Wǒ de diànzǐ yóuxiāng kōngjiān yǐjīng mǎn le .")
check_tokens("他 的 手机 内存 空间 已经 满 了 。", "Tā de shǒujī nèicún kōngjiān yǐjīng mǎn le .")
check_tokens("这 个 移动 硬盘 容量 已经 满 了 。", "Zhè gè yídòng yìngpán róngliàng yǐjīng mǎn le .")
check_tokens("电脑 开机 之后 ， 马上 查看 邮件 。", "Diànnǎo kāijī zhīhòu , mǎshàng chákàn yóujiàn .")

check_tokens("起飞 前 乘客 把 手机 关机 了 。", "Qǐfēi qián chéngkè bǎ shǒujī guānjī le .")
check_tokens("请 把 你 的 电话 号码 留给我 。", "Qǐng bǎ nǐ de diànhuà hàomǎ liúgěiwǒ .")
check_tokens("进入 考场 之前 手机 必须 关机 。", "Jìnrù kǎochǎng zhīqián shǒujī bìxū guānjī .")
check_tokens("进入 影院 之前 手机 必须 静音 。", "Jìnrù yǐngyuàn zhīqián shǒujī bìxū jìngyīn .")
check_tokens("进入 仓库 之前 火种 必须 熄灭 。", "Jìnrù cāngkù zhīqián huǒzhǒng bìxū xīmiè .")
check_tokens("这家 公司 的 紧急 联系 号码 是 多少 ？", "Zhèjiā gōngsī de jǐnjí liánxì hàomǎ shì duōshao ?")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (邮箱 -> surel inbox)
    Exercise(
        id = "u43_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮箱",
        targetPinyin = "yóuxiāng",
        targetTranslation = "inbox surel",
        correctAnswer = "inbox surel",
        audioToSpeak = "邮箱",
        pictureOptions = listOf(
            PictureOption("u43_s3_p1_opt1", "inbox surel", "", R.drawable.ic_work_office_building, true),
            PictureOption("u43_s3_p1_opt2", "komputer", "", R.drawable.ic_work_computer, false),
            PictureOption("u43_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Tuliskan alamat surelmu di formulir.)
    Exercise(
        id = "u43_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong tuliskan alamat surel pribadi di formulir.",
        targetHanzi = "请 在 表格 上 写 个人 邮箱 。",
        targetPinyin = "Qǐng zài biǎogé shang xiě gèrén yóuxiāng .",
        wordChips = listOf("请:qǐng", "在:zài", "表格:biǎogé", "上:shang", "写:xiě", "个人:gèrén", "邮箱:yóuxiāng", "。:."),
        correctAnswer = "请,在,表格,上,写,个人,邮箱,。",
        audioToSpeak = "请在表格上写个人邮箱。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Inbox & Menyalakan Gawai)
    Exercise(
        id = "u43_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s3_p1_m1", "邮箱", "yóuxiāng", "inbox surel"),
            MatchPairItem("u43_s3_p1_m2", "开机", "kāijī", "menyalakan gawai"),
            MatchPairItem("u43_s3_p1_m3", "表格", "biǎogé", "formulir tabel"),
            MatchPairItem("u43_s3_p1_m4", "按钮", "ànniǔ", "tombol")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (inbox surel -> yóuxiāng)
    Exercise(
        id = "u43_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "inbox surel",
        sentenceWithBlank = "邮箱 (________)",
        targetHanzi = "邮箱",
        targetPinyin = "yóuxiāng",
        correctAnswer = "youxiang",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "邮箱"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tekan tombol tiga detik untuk menyalakan perangkat.",
        targetHanzi = "按 住 电源 键 三 秒钟 即可 开机 。",
        targetPinyin = "Àn zhù diànyuán jiàn sān miǎozhōng jíkě kāijī .",
        wordChips = listOf("按:àn", "住:zhù", "电源:diànyuán", "键:jiàn", "三:sān", "秒钟:miǎozhōng", "即可:jíkě", "开机:kāijī", "。:."),
        correctAnswer = "按,住,电源,键,三,秒钟,即可,开机,。",
        illustrationRes = 0,
        audioToSpeak = "按住右侧这个电源键三秒钟即可顺利开机。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 的 电子 邮箱 空间 已经 满 了 。",
        targetPinyin = "Wǒ de diànzǐ yóuxiāng kōngjiān yǐjīng mǎn le .",
        targetTranslation = "Kapasitas kotak surel saya sudah penuh.",
        correctAnswer = "Wǒ de diànzǐ yóuxiāng kōngjiān yǐjīng mǎn le .\\n我 的 电子 邮箱 空间 已经 满 了 。",
        options = listOf(
            "Wǒ de diànzǐ yóuxiāng kōngjiān yǐjīng mǎn le .\\n我 的 电子 邮箱 空间 已经 满 了 。",
            "Tā de shǒujī nèicún kōngjiān yǐjīng mǎn le .\\n他 的 手机 内存 空间 已经 满 了 。",
            "Zhè gè yídòng yìngpán róngliàng yǐjīng mǎn le .\\n这 个 移动 硬盘 容量 已经 满 了 。"
        ),
        audioToSpeak = "我的电子邮箱空间已经满了。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (开机 -> menyalakan gawai)
    Exercise(
        id = "u43_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开机",
        targetPinyin = "kāijī",
        targetTranslation = "menyalakan",
        correctAnswer = "menyalakan",
        audioToSpeak = "开机",
        pictureOptions = listOf(
            PictureOption("u43_s3_p1_opt7_1", "menyalakan", "", R.drawable.ic_work_computer, true),
            PictureOption("u43_s3_p1_opt7_2", "telepon", "", R.drawable.ic_comm_phone, false),
            PictureOption("u43_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u43_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (menyalakan -> kāijī)
    Exercise(
        id = "u43_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalakan perangkat",
        sentenceWithBlank = "开机 (________)",
        targetHanzi = "开机",
        targetPinyin = "kāijī",
        correctAnswer = "kaiji",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "开机"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Komputer nyala segera periksa email.)
    Exercise(
        id = "u43_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah komputer dinyalakan, segera mengecek email.",
        targetHanzi = "电脑 开机 之后 ， 马上 查看 邮件 。",
        targetPinyin = "Diànnǎo kāijī zhīhòu , mǎshàng chákàn yóujiàn .",
        wordChips = listOf("电脑:diànnǎo", "开机:kāijī", "之后:zhīhòu", "，:,", "马上:mǎshàng", "查看:chákàn", "邮件:yóujiàn", "。:."),
        correctAnswer = "电脑,开机,之后,，,马上,查看,邮件,。",
        audioToSpeak = "电脑开机之后，马上查看邮件。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Inbox & Menyalakan)
    Exercise(
        id = "u43_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s3_p1_m10_1", "邮箱", "yóuxiāng", "inbox surel"),
            MatchPairItem("u43_s3_p1_m10_2", "开机", "kāijī", "menyalakan"),
            MatchPairItem("u43_s3_p1_m3", "电源", "diànyuán", "daya listrik"),
            MatchPairItem("u43_s3_p1_m4", "查看", "chákàn", "mengecek")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (关机 -> mematikan perangkat)
    Exercise(
        id = "u43_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关机",
        targetPinyin = "guānjī",
        targetTranslation = "mematikan",
        correctAnswer = "mematikan",
        audioToSpeak = "关机",
        pictureOptions = listOf(
            PictureOption("u43_s3_p2_opt1", "mematikan", "", R.drawable.ic_comm_phone, true),
            PictureOption("u43_s3_p2_opt2", "komputer", "", R.drawable.ic_work_computer, false),
            PictureOption("u43_s3_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Sebelum lepas landas penumpang matikan ponsel.)
    Exercise(
        id = "u43_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum lepas landas penumpang mematikan ponsel.",
        targetHanzi = "起飞 前 乘客 把 手机 关机 了 。",
        targetPinyin = "Qǐfēi qián chéngkè bǎ shǒujī guānjī le .",
        wordChips = listOf("起飞:qǐfēi", "前:qián", "乘客:chéngkè", "把:bǎ", "手机:shǒujī", "关机:guānjī", "了:le", "。:."),
        correctAnswer = "起飞,前,乘客,把,手机,关机,了,。",
        audioToSpeak = "飞机起飞前乘务员提醒乘客将手机彻底关机。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Matikan & Nomor)
    Exercise(
        id = "u43_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s3_p2_m1", "关机", "guānjī", "mematikan gawai"),
            MatchPairItem("u43_s3_p2_m2", "号码", "hàomǎ", "nomor telepon"),
            MatchPairItem("u43_s3_p2_m3", "手机", "shǒujī", "ponsel"),
            MatchPairItem("u43_s3_p2_m4", "联系", "liánxì", "menghubungi")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (mematikan -> guānjī)
    Exercise(
        id = "u43_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mematikan gawai",
        sentenceWithBlank = "关机 (________)",
        targetHanzi = "关机",
        targetPinyin = "guānjī",
        correctAnswer = "guanji",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "关机"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong tinggalkan nomor teleponmu agar mudah dihubungi.",
        targetHanzi = "请 把 你 的 电话 号码 留给我 。",
        targetPinyin = "Qǐng bǎ nǐ de diànhuà hàomǎ liúgěiwǒ .",
        wordChips = listOf("请:qǐng", "把:bǎ", "你:nǐ", "的:de", "电话:diànhuà", "号码:hàomǎ", "留给我:liúgěiwǒ", "。:."),
        correctAnswer = "请,把,你,的,电话,号码,留给我,。",
        illustrationRes = 0,
        audioToSpeak = "请把你的手机号码留给我，方便我们随时联络。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "进入 考场 之前 手机 必须 关机 。",
        targetPinyin = "Jìnrù kǎochǎng zhīqián shǒujī bìxū guānjī .",
        targetTranslation = "Sebelum masuk ruang ujian ponsel harus dimatikan.",
        correctAnswer = "Jìnrù kǎochǎng zhīqián shǒujī bìxū guānjī .\\n进入 考场 之前 手机 必须 关机 。",
        options = listOf(
            "Jìnrù kǎochǎng zhīqián shǒujī bìxū guānjī .\\n进入 考场 之前 手机 必须 关机 。",
            "Jìnrù yǐngyuàn zhīqián shǒujī bìxū jìngyīn .\\n进入 影院 之前 手机 必须 静音 。",
            "Jìnrù cāngkù zhīqián huǒzhǒng bìxū xīmiè .\\n进入 仓库 之前 火种 必须 熄灭 。"
        ),
        audioToSpeak = "进入考场之前手机必须关机。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (号码 -> nomor telepon)
    Exercise(
        id = "u43_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "号码",
        targetPinyin = "hàomǎ",
        targetTranslation = "nomor telepon",
        correctAnswer = "nomor telepon",
        audioToSpeak = "号码",
        pictureOptions = listOf(
            PictureOption("u43_s3_p2_opt7_1", "nomor telepon", "", R.drawable.ic_comm_phone, true),
            PictureOption("u43_s3_p2_opt7_2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u43_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s3_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (nomor telepon -> hàomǎ)
    Exercise(
        id = "u43_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nomor telepon",
        sentenceWithBlank = "号码 (________)",
        targetHanzi = "号码",
        targetPinyin = "hàomǎ",
        correctAnswer = "haoma",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "号码"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Berapa nomor telepon darurat perusahaan ini?)
    Exercise(
        id = "u43_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berapakah nomor kontak darurat perusahaan ini?",
        targetHanzi = "这家 公司 的 紧急 联系 号码 是 多少 ？",
        targetPinyin = "Zhèjiā gōngsī de jǐnjí liánxì hàomǎ shì duōshao ?",
        wordChips = listOf("这家:Zhèjiā", "公司:gōngsī", "的:de", "紧急:jǐnjí", "联系:liánxì", "号码:hàomǎ", "是:shì", "多少:duōshao", "？:?"),
        correctAnswer = "这家,公司,的,紧急,联系,号码,是,多少,？",
        audioToSpeak = "这家公司的紧急联系号码是多少？"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Matikan & Nomor)
    Exercise(
        id = "u43_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s3_p2_m10_1", "关机", "guānjī", "mematikan gawai"),
            MatchPairItem("u43_s3_p2_m10_2", "号码", "hàomǎ", "nomor"),
            MatchPairItem("u43_s3_p2_m3", "考场", "kǎochǎng", "ruang ujian"),
            MatchPairItem("u43_s3_p2_m4", "紧急", "jǐnjí", "darurat")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Penerimaan Sinyal & Perhatian Tematik (收到, 受到, 受, 关注)
# =========================================================================
k4_p1_q4 = make_keys("shoudao")
k4_p1_q8 = make_keys("shoudao")
k4_p2_q4 = make_keys("shou")
k4_p2_q8 = make_keys("guanzhu")

check_tokens("我 顺利 收到 了 你 发 的 文件 。", "Wǒ shùnlì shōudào le nǐ fā de wénjiàn .")
check_tokens("年轻 教师 受到 全体 同学 的 欢迎 。", "Niánqīng jiàoshī shòudào quántǐ tóngxué de huānyíng .")
check_tokens("这个 想法 受到 了 领导 的 支持 。", "Zhège xiǎngfǎ shòudào le lǐngdǎo de zhīchí .")
check_tokens("这项 建议 得到 了 同事 的 赞赏 。", "Zhèxiàng jiànyì dédào le tóngshì de zànshǎng .")
check_tokens("那个 成果 赢得 了 行业 的 认可 。", "Nàge chéngguǒ yíngdé le hángyè de rènkě .")
check_tokens("你 收到 妈妈 寄来 的 包裹 了 吗 ？", "Nǐ shōudào māma jìlái de bāoguǒ le ma ?")

check_tokens("他 在 工作 中 不 怕 受累 。", "Tā zài gōngzuò zhōng bù pà shòulèi .")
check_tokens("大家 密切 关注 这 起 事件 的 发展 。", "Dàjiā mìqiè guānzhù zhè qǐ shìjiàn de fāzhǎn .")
check_tokens("这项 新 技术 受到 广泛 的 关注 。", "Zhèxiàng xīn jìshù shòudào guǎngfàn de guānzhù .")
check_tokens("那项 新 方案 引起 广泛 的 探讨 。", "Nàxiàng xīn fāng'àn yǐnqǐ guǎngfàn de tàntǎo .")
check_tokens("这个 新 话题 吸引 广泛 的 议论 。", "Zhège xīn huàtí xīyǐn guǎngfàn de yìlùn .")
check_tokens("请 大家 关注 我们 学校 的 官方 账号 。", "Qǐng dàjiā guānzhù wǒmen xuéxiào de guānfāng zhànghào .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (收到 -> menerima surat / paket)
    Exercise(
        id = "u43_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收到",
        targetPinyin = "shōudào",
        targetTranslation = "menerima",
        correctAnswer = "menerima",
        audioToSpeak = "收到",
        pictureOptions = listOf(
            PictureOption("u43_s4_p1_opt1", "menerima", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u43_s4_p1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s4_p1_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u43_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Saya sudah menerima dokumen yang kamu kirim.)
    Exercise(
        id = "u43_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya dengan lancar menerima dokumen yang kamu kirim.",
        targetHanzi = "我 顺利 收到 了 你 发 的 文件 。",
        targetPinyin = "Wǒ shùnlì shōudào le nǐ fā de wénjiàn .",
        wordChips = listOf("我:wǒ", "顺利:shùnlì", "收到:shōudào", "了:le", "你:nǐ", "发:fā", "的:de", "文件:wénjiàn", "。:."),
        correctAnswer = "我,顺利,收到,了,你,发,的,文件,。",
        audioToSpeak = "我已经顺利收到了你发过来的合同确认函。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menerima & Mendapat Perlakuan)
    Exercise(
        id = "u43_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s4_p1_m1", "收到", "shōudào", "menerima paket"),
            MatchPairItem("u43_s4_p1_m2", "受到", "shòudào", "memperoleh sambutan"),
            MatchPairItem("u43_s4_p1_m3", "热烈", "rèliè", "hangat meriah"),
            MatchPairItem("u43_s4_p1_m4", "欢迎", "huānyíng", "sambutan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (menerima -> shōudào)
    Exercise(
        id = "u43_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerima",
        sentenceWithBlank = "收到 (________)",
        targetHanzi = "收到",
        targetPinyin = "shōudào",
        correctAnswer = "shoudao",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "收到"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru muda mendapatkan sambutan hangat dari semua murid.",
        targetHanzi = "年轻 教师 受到 全体 同学 的 欢迎 。",
        targetPinyin = "Niánqīng jiàoshī shòudào quántǐ tóngxué de huānyíng .",
        wordChips = listOf("年轻:niánqīng", "教师:jiàoshī", "受到:shòudào", "全体:quántǐ", "同学:tóngxué", "的:de", "欢迎:huānyíng", "。:."),
        correctAnswer = "年轻,教师,受到,全体,同学,的,欢迎,。",
        illustrationRes = 0,
        audioToSpeak = "年轻教师受到了全体学生的热烈欢迎。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 想法 受到 了 领导 的 支持 。",
        targetPinyin = "Zhège xiǎngfǎ shòudào le lǐngdǎo de zhīchí .",
        targetTranslation = "Gagasan ini mendapatkan dukungan dari pimpinan.",
        correctAnswer = "Zhège xiǎngfǎ shòudào le lǐngdǎo de zhīchí .\\n这个 想法 受到 了 领导 的 支持 。",
        options = listOf(
            "Zhège xiǎngfǎ shòudào le lǐngdǎo de zhīchí .\\n这个 想法 受到 了 领导 的 支持 。",
            "Zhèxiàng jiànyì dédào le tóngshì de zànshǎng .\\n这项 建议 得到 了 同事 的 赞赏 。",
            "Nàge chéngguǒ yíngdé le hángyè de rènkě .\\n那个 成果 赢得 了 行业 的 认可 。"
        ),
        audioToSpeak = "这个想法受到了领导的支持。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (受到 -> memperoleh sambutan)
    Exercise(
        id = "u43_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "受到",
        targetPinyin = "shòudào",
        targetTranslation = "memperoleh sambutan",
        correctAnswer = "memperoleh sambutan",
        audioToSpeak = "受到",
        pictureOptions = listOf(
            PictureOption("u43_s4_p1_opt7_1", "memperoleh sambutan", "", R.drawable.ic_etq_welcome, true),
            PictureOption("u43_s4_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u43_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s4_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (memperoleh perlakuan -> shòudào)
    Exercise(
        id = "u43_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperoleh perlakuan",
        sentenceWithBlank = "受到 (________)",
        targetHanzi = "受到",
        targetPinyin = "shòudào",
        correctAnswer = "shoudao",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "受到"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Apakah kamu sudah menerima paket dari ibu?)
    Exercise(
        id = "u43_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah kamu sudah menerima paket yang dikirim ibu?",
        targetHanzi = "你 收到 妈妈 寄来 的 包裹 了 吗 ？",
        targetPinyin = "Nǐ shōudào māma jìlái de bāoguǒ le ma ?",
        wordChips = listOf("你:nǐ", "收到:shōudào", "妈妈:māma", "寄来:jìlái", "的:de", "包裹:bāoguǒ", "了:le", "吗:ma", "？:?"),
        correctAnswer = "你,收到,妈妈,寄来,的,包裹,了,吗,？",
        audioToSpeak = "你收到妈妈寄来的包裹了吗？"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menerima)
    Exercise(
        id = "u43_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s4_p1_m10_1", "收到", "shōudào", "menerima surat"),
            MatchPairItem("u43_s4_p1_m10_2", "受到", "shòudào", "memperoleh"),
            MatchPairItem("u43_s4_p1_m3", "支持", "zhīchí", "dukungan"),
            MatchPairItem("u43_s4_p1_m4", "包裹", "bāoguǒ", "paket")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (关注 -> menaruh perhatian)
    Exercise(
        id = "u43_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关注",
        targetPinyin = "guānzhù",
        targetTranslation = "memperhatikan",
        correctAnswer = "memperhatikan",
        audioToSpeak = "关注",
        pictureOptions = listOf(
            PictureOption("u43_s4_p2_opt1", "memperhatikan", "", R.drawable.ic_comm_understand, true),
            PictureOption("u43_s4_p2_opt2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u43_s4_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dia dalam kerja tidak takut menanggung lelah.)
    Exercise(
        id = "u43_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia dalam pekerjaan tidak takut menanggung lelah.",
        targetHanzi = "他 在 工作 中 不 怕 受累 。",
        targetPinyin = "Tā zài gōngzuò zhōng bù pà shòulèi .",
        wordChips = listOf("他:tā", "在:zài", "工作:gōngzuò", "中:zhōng", "不:bù", "怕:pà", "受累:shòulèi", "。:."),
        correctAnswer = "他,在,工作,中,不,怕,受累,。",
        audioToSpeak = "他在工作中不怕吃苦受累。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menanggung & Menaruh Perhatian)
    Exercise(
        id = "u43_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s4_p2_m1", "受", "shòu", "menderita / tahan"),
            MatchPairItem("u43_s4_p2_m2", "关注", "guānzhù", "memperhatikan"),
            MatchPairItem("u43_s4_p2_m3", "社会", "shèhuì", "masyarakat"),
            MatchPairItem("u43_s4_p2_m4", "发展", "fāzhǎn", "perkembangan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (menanggung -> shòu)
    Exercise(
        id = "u43_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menderita / menanggung",
        sentenceWithBlank = "受 (________)",
        targetHanzi = "受",
        targetPinyin = "shòu",
        correctAnswer = "shou",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "受"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang menaruh perhatian pada perkembangan peristiwa ini.",
        targetHanzi = "大家 密切 关注 这 起 事件 的 发展 。",
        targetPinyin = "Dàjiā mìqiè guānzhù zhè qǐ shìjiàn de fāzhǎn .",
        wordChips = listOf("大家:dàjiā", "密切:mìqiè", "关注:guānzhù", "这:zhè", "起:qǐ", "事件:shìjiàn", "的:de", "发展:fāzhǎn", "。:."),
        correctAnswer = "大家,密切,关注,这,起,事件,的,发展,。",
        illustrationRes = 0,
        audioToSpeak = "社会各界都在密切关注着这起事件的发展。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这项 新 技术 受到 广泛 的 关注 。",
        targetPinyin = "Zhèxiàng xīn jìshù shòudào guǎngfàn de guānzhù .",
        targetTranslation = "Teknologi baru ini mendapatkan perhatian yang luas.",
        correctAnswer = "Zhèxiàng xīn jìshù shòudào guǎngfàn de guānzhù .\\n这项 新 技术 受到 广泛 的 关注 。",
        options = listOf(
            "Zhèxiàng xīn jìshù shòudào guǎngfàn de guānzhù .\\n这项 新 技术 受到 广泛 的 关注 。",
            "Nàxiàng xīn fāng'àn yǐnqǐ guǎngfàn de tàntǎo .\\n那项 新 方案 引起 广泛 的 探讨 。",
            "Zhège xīn huàtí xīyǐn guǎngfàn de yìlùn .\\n这个 新 话题 吸引 广泛 的 议论 。"
        ),
        audioToSpeak = "这项新技术受到广泛的关注。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (受 -> menanggung beban)
    Exercise(
        id = "u43_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "受",
        targetPinyin = "shòu",
        targetTranslation = "menanggung beban",
        correctAnswer = "menanggung beban",
        audioToSpeak = "受",
        pictureOptions = listOf(
            PictureOption("u43_s4_p2_opt7_1", "menanggung beban", "", R.drawable.ic_work_busy, true),
            PictureOption("u43_s4_p2_opt7_2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s4_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u43_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (memperhatikan -> guānzhù)
    Exercise(
        id = "u43_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperhatikan",
        sentenceWithBlank = "关注 (________)",
        targetHanzi = "关注",
        targetPinyin = "guānzhù",
        correctAnswer = "guanzhu",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "关注"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Silakan ikuti akun resmi sekolah kami.)
    Exercise(
        id = "u43_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong semua orang mengikuti akun resmi sekolah kami.",
        targetHanzi = "请 大家 关注 我们 学校 的 官方 账号 。",
        targetPinyin = "Qǐng dàjiā guānzhù wǒmen xuéxiào de guānfāng zhànghào .",
        wordChips = listOf("请:qǐng", "大家:dàjiā", "关注:guānzhù", "我们:wǒmen", "学校:xuéxiào", "的:de", "官方:guānfāng", "账号:zhànghào", "。:."),
        correctAnswer = "请,大家,关注,我们,学校,的,官方,账号,。",
        audioToSpeak = "请大家关注我们学校的官方账号。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menanggung & Perhatian)
    Exercise(
        id = "u43_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s4_p2_m10_1", "受", "shòu", "menanggung"),
            MatchPairItem("u43_s4_p2_m10_2", "关注", "guānzhù", "memperhatikan"),
            MatchPairItem("u43_s4_p2_m3", "事件", "shìjiàn", "peristiwa"),
            MatchPairItem("u43_s4_p2_m4", "技术", "jìshù", "teknologi")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Topik Bahasan, Game Interaktif & Evaluasi Bab 43 (关于, 有关, 游戏, 文化)
# =========================================================================
k5_p1_q4 = make_keys("guanyu")
k5_p1_q8 = make_keys("youguan")
k5_p2_q4 = make_keys("youxi")
k5_p2_q8 = make_keys("wenhua")

check_tokens("这是 一 本 关于 古代 建筑 的 书 。", "Zhèshì yì běn guānyú gǔdài jiànzhù de shū .")
check_tokens("事故 原因 与 恶劣 天气 有 直接 关系 。", "Shìgù yuányīn yǔ èliè tiānqì yǒu zhíjiē guānxì .")
check_tokens("这 份 报告 与 环保 问题 有关 。", "Zhè fèn bàogào yǔ huánbǎo wèntí yǒuguān .")
check_tokens("那 篇 论文 与 经济 发展 有关 。", "Nà piān lùnwén yǔ jīngjì fāzhǎn yǒuguān .")
check_tokens("这 部 专著 与 语言 演变 有关 。", "Zhè bù zhuānzhù yǔ yǔyán yǎnbiàn yǒuguān .")
check_tokens("这 本 书 讲 了 关于 汉语 的 知识 。", "Zhè běn shū jiǎng le guānyú Hànyǔ de zhīshi .")

check_tokens("适当 玩 游戏 能够 有效 放松 压力 。", "Shìdàng wán yóuxì nénggòu yǒuxiào fàngsōng yālì .")
check_tokens("博大精深 的 中华 文化 吸引 很多 学子 。", "Bódàjīngshēn de Zhōnghuá wénhuà xīyǐn hěnduō xuézǐ .")
check_tokens("小 朋友 们 特别 喜欢 玩 手机 游戏 。", "Xiǎo péngyou men tèbié xǐhuan wán shǒujī yóuxì .")
check_tokens("大 学生 们 特别 喜欢 打 电脑 游戏 。", "Dà xuésheng men tèbié xǐhuan dǎ diànnǎo yóuxì .")
check_tokens("老 年人 们 特别 喜欢 下 棋盘 游戏 。", "Lǎo niánrén men tèbié xǐhuan xià qípán yóuxì .")
check_tokens("语言 是 了解 一 国 文化 的 钥匙 。", "Yǔyán shì liǎojiě yì guó wénhuà de yàoshi .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (关于 -> tentang / mengenai)
    Exercise(
        id = "u43_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关于",
        targetPinyin = "guānyú",
        targetTranslation = "tentang",
        correctAnswer = "tentang",
        audioToSpeak = "关于",
        pictureOptions = listOf(
            PictureOption("u43_s5_p1_opt1", "tentang", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u43_s5_p1_opt2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u43_s5_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Ini buku tentang arsitektur kuno.)
    Exercise(
        id = "u43_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah sebuah buku tentang arsitektur kuno.",
        targetHanzi = "这是 一 本 关于 古代 建筑 的 书 。",
        targetPinyin = "Zhèshì yì běn guānyú gǔdài jiànzhù de shū .",
        wordChips = listOf("这是:zhèshì", "一:yì", "本:běn", "关于:guānyú", "古代:gǔdài", "建筑:jiànzhù", "的:de", "书:shū", "。:."),
        correctAnswer = "这是,一,本,关于,古代,建筑,的,书,。",
        audioToSpeak = "这是一本关于古代建筑的书。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tentang & Berkaitan)
    Exercise(
        id = "u43_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s5_p1_m1", "关于", "guānyú", "tentang / mengenai"),
            MatchPairItem("u43_s5_p1_m2", "有关", "yǒuguān", "berkaitan / relevan"),
            MatchPairItem("u43_s5_p1_m3", "建筑", "jiànzhù", "arsitektur"),
            MatchPairItem("u43_s5_p1_m4", "原因", "yuányīn", "sebab / alasan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tentang -> guānyú)
    Exercise(
        id = "u43_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tentang / mengenai",
        sentenceWithBlank = "关于 (________)",
        targetHanzi = "关于",
        targetPinyin = "guānyú",
        correctAnswer = "guanyu",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "关于"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penyebab kecelakaan berkaitan langsung dengan cuaca buruk.",
        targetHanzi = "事故 原因 与 恶劣 天气 有 直接 关系 。",
        targetPinyin = "Shìgù yuányīn yǔ èliè tiānqì yǒu zhíjiē guānxì .",
        wordChips = listOf("事故:shìgù", "原因:yuányīn", "与:yǔ", "恶劣:èliè", "天气:tiānqì", "有:yǒu", "直接:zhíjiē", "关系:guānxì", "。:."),
        correctAnswer = "事故,原因,与,恶劣,天气,有,直接,关系,。",
        illustrationRes = 0,
        audioToSpeak = "这起事故的原因与恶劣天气有着直接关系。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 份 报告 与 环保 问题 有关 。",
        targetPinyin = "Zhè fèn bàogào yǔ huánbǎo wèntí yǒuguān .",
        targetTranslation = "Laporan ini berkaitan dengan masalah perlindungan lingkungan.",
        correctAnswer = "Zhè fèn bàogào yǔ huánbǎo wèntí yǒuguān .\\n这 份 报告 与 环保 问题 有关 。",
        options = listOf(
            "Zhè fèn bàogào yǔ huánbǎo wèntí yǒuguān .\\n这 份 报告 与 环保 问题 有关 。",
            "Nà piān lùnwén yǔ jīngjì fāzhǎn yǒuguān .\\n那 篇 论文 与 经济 发展 有关 。",
            "Zhè bù zhuānzhù yǔ yǔyán yǎnbiàn yǒuguān .\\n这 部 专著 与 语言 演变 有关 。"
        ),
        audioToSpeak = "这份报告与环保问题有关。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (有关 -> berkaitan)
    Exercise(
        id = "u43_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有关",
        targetPinyin = "yǒuguān",
        targetTranslation = "berkaitan",
        correctAnswer = "berkaitan",
        audioToSpeak = "有关",
        pictureOptions = listOf(
            PictureOption("u43_s5_p1_opt7_1", "berkaitan", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u43_s5_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u43_s5_p1_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u43_s5_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (berkaitan -> yǒuguān)
    Exercise(
        id = "u43_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkaitan / relevan",
        sentenceWithBlank = "有关 (________)",
        targetHanzi = "有关",
        targetPinyin = "yǒuguān",
        correctAnswer = "youguan",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "有关"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Buku ini menjelaskan pengetahuan tentang bahasa Mandarin.)
    Exercise(
        id = "u43_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku ini membahas pengetahuan tentang bahasa Mandarin.",
        targetHanzi = "这 本 书 讲 了 关于 汉语 的 知识 。",
        targetPinyin = "Zhè běn shū jiǎng le guānyú Hànyǔ de zhīshi .",
        wordChips = listOf("这:zhè", "本:běn", "书:shū", "讲:jiǎng", "了:le", "关于:guānyú", "汉语:Hànyǔ", "的:de", "知识:zhīshi", "。:."),
        correctAnswer = "这,本,书,讲,了,关于,汉语,的,知识,。",
        audioToSpeak = "这本书讲了关于汉语的知识。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tentang & Relevan)
    Exercise(
        id = "u43_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s5_p1_m10_1", "关于", "guānyú", "tentang"),
            MatchPairItem("u43_s5_p1_m10_2", "有关", "yǒuguān", "berkaitan"),
            MatchPairItem("u43_s5_p1_m3", "知识", "zhīshi", "pengetahuan"),
            MatchPairItem("u43_s5_p1_m4", "报告", "bàogào", "laporan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (游戏 -> game / permainan)
    Exercise(
        id = "u43_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游戏",
        targetPinyin = "yóuxì",
        targetTranslation = "game",
        correctAnswer = "game",
        audioToSpeak = "游戏",
        pictureOptions = listOf(
            PictureOption("u43_s5_p2_opt1", "game", "", R.drawable.ic_hobby_fun, true),
            PictureOption("u43_s5_p2_opt2", "komputer", "", R.drawable.ic_work_computer, false),
            PictureOption("u43_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Main game secukupnya bisa merilekskan stres.)
    Exercise(
        id = "u43_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Main game secukupnya bisa melepaskan stres pikiran.",
        targetHanzi = "适当 玩 游戏 能够 有效 放松 压力 。",
        targetPinyin = "Shìdàng wán yóuxì nénggòu yǒuxiào fàngsōng yālì .",
        wordChips = listOf("适当:shìdàng", "玩:wán", "游戏:yóuxì", "能够:nénggòu", "有效:yǒuxiào", "放松:fàngsōng", "压力:yālì", "。:."),
        correctAnswer = "适当,玩,游戏,能够,有效,放松,压力,。",
        audioToSpeak = "适当玩益智游戏能够有效放松身心压力。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Game & Budaya)
    Exercise(
        id = "u43_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s5_p2_m1", "游戏", "yóuxì", "permainan / game"),
            MatchPairItem("u43_s5_p2_m2", "文化", "wénhuà", "kebudayaan"),
            MatchPairItem("u43_s5_p2_m3", "放松", "fàngsōng", "merilekskan"),
            MatchPairItem("u43_s5_p2_m4", "传统", "chuántǒng", "tradisional")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (game -> yóuxì)
    Exercise(
        id = "u43_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permainan / game",
        sentenceWithBlank = "游戏 (________)",
        targetHanzi = "游戏",
        targetPinyin = "yóuxì",
        correctAnswer = "youxi",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "游戏"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kebudayaan Tiongkok yang luhur menarik banyak pelajar.",
        targetHanzi = "博大精深 的 中华 文化 吸引 很多 学子 。",
        targetPinyin = "Bódàjīngshēn de Zhōnghuá wénhuà xīyǐn hěnduō xuézǐ .",
        wordChips = listOf("博大精深:bódàjīngshēn", "的:de", "中华:Zhōnghuá", "文化:wénhuà", "吸引:xīyǐn", "很多:hěnduō", "学子:xuézǐ", "。:."),
        correctAnswer = "博大精深,的,中华,文化,吸引,很多,学子,。",
        illustrationRes = 0,
        audioToSpeak = "博大精深的中华文化吸引了众多海外学子。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小 朋友 们 特别 喜欢 玩 手机 游戏 。",
        targetPinyin = "Xiǎo péngyou men tèbié xǐhuan wán shǒujī yóuxì .",
        targetTranslation = "Anak-anak sangat suka bermain game ponsel.",
        correctAnswer = "Xiǎo péngyou men tèbié xǐhuan wán shǒujī yóuxì .\\n小 朋友 们 特别 喜欢 玩 手机 游戏 。",
        options = listOf(
            "Xiǎo péngyou men tèbié xǐhuan wán shǒujī yóuxì .\\n小 朋友 们 特别 喜欢 玩 手机 游戏 。",
            "Dà xuésheng men tèbié xǐhuan dǎ diànnǎo yóuxì .\\n大 学生 们 特别 喜欢 打 电脑 游戏 。",
            "Lǎo niánrén men tèbié xǐhuan xià qípán yóuxì .\\n老 年人 们 特别 喜欢 下 棋盘 游戏 。"
        ),
        audioToSpeak = "小朋友们特别喜欢玩手机游戏。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (文化 -> kebudayaan)
    Exercise(
        id = "u43_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文化",
        targetPinyin = "wénhuà",
        targetTranslation = "kebudayaan",
        correctAnswer = "kebudayaan",
        audioToSpeak = "文化",
        pictureOptions = listOf(
            PictureOption("u43_s5_p2_opt7_1", "kebudayaan", "", R.drawable.art_fam_home, true),
            PictureOption("u43_s5_p2_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s5_p2_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u43_s5_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kebudayaan -> wénhuà)
    Exercise(
        id = "u43_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebudayaan",
        sentenceWithBlank = "文化 (________)",
        targetHanzi = "文化",
        targetPinyin = "wénhuà",
        correctAnswer = "wenhua",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "文化"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Bahasa adalah kunci mengenal budaya suatu bangsa.)
    Exercise(
        id = "u43_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bahasa adalah kunci untuk mengenal budaya suatu bangsa.",
        targetHanzi = "语言 是 了解 一 国 文化 的 钥匙 。",
        targetPinyin = "Yǔyán shì liǎojiě yì guó wénhuà de yàoshi .",
        wordChips = listOf("语言:yǔyán", "是:shì", "了解:liǎojiě", "一:yì", "国:guó", "文化:wénhuà", "的:de", "钥匙:yàoshi", "。:."),
        correctAnswer = "语言,是,了解,一,国,文化,的,钥匙,。",
        audioToSpeak = "语言是了解一国文化的钥匙。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Internet & Digital Bab 43)
    Exercise(
        id = "u43_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s5_p2_m10_1", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s5_p2_m10_2", "报纸", "bàozhǐ", "koran"),
            MatchPairItem("u43_s5_p2_m3", "游戏", "yóuxì", "game"),
            MatchPairItem("u43_s5_p2_m4", "文化", "wénhuà", "kebudayaan")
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
    file_path = os.path.join(base_dir, f"Bab43Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab43Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab43Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 43 Stage 1 to 5 data files generated successfully!")
