#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 47 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Alunan Melodi, Malam Gala & Pentas Seni (音乐, 晚会, 节目, 表演)
# =========================================================================
k1_p1_q4 = make_keys("yinyue")
k1_p1_q8 = make_keys("wanhui")
k1_p2_q4 = make_keys("jiemu")
k1_p2_q8 = make_keys("biaoyan")

check_tokens("听 古典 音乐 能 让 人 心情 平静 。", "Tīng gǔdiǎn yīnyuè néng ràng rén xīnqíng píngjìng .")
check_tokens("学校 明晚 举办 新年 联欢 晚会 。", "Xuéxiào míngwǎn jǔbàn xīnnián liánhuān wǎnhuì .")
check_tokens("节日 晚会 的 气氛 非常 欢乐 热烈 。", "Jiérì wǎnhuì de qìfēn fēicháng huānlè rèliè .")
check_tokens("周末 聚会 的 场面 非常 温馨 动人 。", "Zhōumò jùhuì de chǎngmiàn fēicháng wēnxīn dòngrén .")
check_tokens("新年 音乐会 的 旋律 非常 悠扬 动听 。", "Xīnnián yīnyuèhuì de xuánlǜ fēicháng yōuyáng dòngtīng .")
check_tokens("他 喜爱 各种 风格 的 民间 音乐 。", "Tā xǐ’ài gèzhǒng fēnggé de mínjiān yīnyuè .")

check_tokens("今晚 的 杂技 节目 非常 精彩 有趣 。", "Jīnwǎn de zájì jiémù fēicháng jīngcǎi yǒuqù .")
check_tokens("舞蹈 演员 在 舞台 上 精彩 表演 。", "Wǔdǎo yǎnyuán zài wǔtái shang jīngcǎi biǎoyǎn .")
check_tokens("这 个 电视 节目 深受 观众 喜爱 。", "Zhè gè diànshì jiémù shēnshòu guānzhòng xǐ’ài .")
check_tokens("那 部 电影 故事 深受 读者 欢迎 。", "Nà bù diànyǐng gùshi shēnshòu dúzhě huānyíng .")
check_tokens("这 首 流行 歌曲 深受 青年 赞赏 。", "Zhè shǒu liúxíng gēqǔ shēnshòu qīngnián zànshǎng .")
check_tokens("大家 为 他们 的 精彩 表演 鼓掌 。", "Dàjiā wèi tāmen de jīngcǎi biǎoyǎn gǔzhǎng .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (音乐 -> musik / melodi)
    Exercise(
        id = "u47_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik",
        correctAnswer = "musik",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s1_p1_opt1", "musik", "", R.drawable.ic_digi_music_sing, true),
            PictureOption("u47_s1_p1_opt2", "melukis", "", R.drawable.ic_hobby_painting, false),
            PictureOption("u47_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Mendengarkan musik membuat tenang.)
    Exercise(
        id = "u47_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengarkan musik klasik bisa membuat hati tenang.",
        targetHanzi = "听 古典 音乐 能 让 人 心情 平静 。",
        targetPinyin = "Tīng gǔdiǎn yīnyuè néng ràng rén xīnqíng píngjìng .",
        wordChips = listOf("听:Tīng", "古典:gǔdiǎn", "音乐:yīnyuè", "能:néng", "让:ràng", "人:rén", "心情:xīnqíng", "平静:píngjìng", "。:."),
        correctAnswer = "听,古典,音乐,能,让,人,心情,平静,。",
        audioToSpeak = "闭上双眼静静聆听悠扬的古典音乐能让人心情平静。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Musik & Malam Pentas)
    Exercise(
        id = "u47_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s1_p1_m1", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s1_p1_m2", "晚会", "wǎnhuì", "pesta gala malam"),
            MatchPairItem("u47_s1_p1_m3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u47_s1_p1_m4", "平静", "píngjìng", "tenang damai")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (musik -> yīnyuè)
    Exercise(
        id = "u47_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musik",
        sentenceWithBlank = "音乐 (________)",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        correctAnswer = "yinyue",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "音乐"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah besok malam mengadakan pentas seni tahun baru.",
        targetHanzi = "学校 明晚 举办 新年 联欢 晚会 。",
        targetPinyin = "Xuéxiào míngwǎn jǔbàn xīnnián liánhuān wǎnhuì .",
        wordChips = listOf("学校:Xuéxiào", "明晚:míngwǎn", "举办:jǔbàn", "新年:xīnnián", "联欢:liánhuān", "晚会:wǎnhuì", "。:."),
        correctAnswer = "学校,明晚,举办,新年,联欢,晚会,。",
        illustrationRes = 0,
        audioToSpeak = "除夕夜全家围坐在一起收看春节联欢晚会。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "节日 晚会 的 气氛 非常 欢乐 热烈 。",
        targetPinyin = "Jiérì wǎnhuì de qìfēn fēicháng huānlè rèliè .",
        targetTranslation = "Suasana malam festival sangat meriah gembira.",
        correctAnswer = "Jiérì wǎnhuì de qìfēn fēicháng huānlè rèliè .\\n节日 晚会 的 气氛 非常 欢乐 热烈 。",
        options = listOf(
            "Jiérì wǎnhuì de qìfēn fēicháng huānlè rèliè .\\n节日 晚会 的 气氛 非常 欢乐 热烈 。",
            "Zhōumò jùhuì de chǎngmiàn fēicháng wēnxīn dòngrén .\\n周末 聚会 的 场面 非常 温馨 动人 。",
            "Xīnnián yīnyuèhuì de xuánlǜ fēicháng yōuyáng dòngtīng .\\n新年 音乐会 的 旋律 非常 悠扬 动听 。"
        ),
        audioToSpeak = "节日晚会的气氛非常欢乐热烈。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (晚会 -> pesta gala malam)
    Exercise(
        id = "u47_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala",
        correctAnswer = "pesta gala",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s1_p1_opt7_1", "pesta gala", "", R.drawable.ic_digi_music_sing, true),
            PictureOption("u47_s1_p1_opt7_2", "cerita", "", R.drawable.ic_story_book_open, false),
            PictureOption("u47_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u47_s1_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (pesta gala malam -> wǎnhuì)
    Exercise(
        id = "u47_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pesta gala malam",
        sentenceWithBlank = "晚会 (________)",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        correctAnswer = "wanhui",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "晚会"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia menyukai berbagai gaya musik daerah.)
    Exercise(
        id = "u47_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menyukai aneka ragam gaya musik rakyat.",
        targetHanzi = "他 喜爱 各种 风格 的 民间 音乐 。",
        targetPinyin = "Tā xǐ’ài gèzhǒng fēnggé de mínjiān yīnyuè .",
        wordChips = listOf("他:Tā", "喜爱:xǐ’ài", "各种:gèzhǒng", "风格:fēnggé", "的:de", "民间:mínjiān", "音乐:yīnyuè", "。:."),
        correctAnswer = "他,喜爱,各种,风格,的,民间,音乐,。",
        audioToSpeak = "他喜爱各种风格的民间音乐。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Musik & Gala)
    Exercise(
        id = "u47_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s1_p1_m10_1", "音乐", "yīnyuè", "musik"),
            MatchPairItem("u47_s1_p1_m10_2", "晚会", "wǎnhuì", "pesta gala"),
            MatchPairItem("u47_s1_p1_m3", "风格", "fēnggé", "gaya ragam"),
            MatchPairItem("u47_s1_p1_m4", "气氛", "qìfēn", "suasana")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (节目 -> acara pertunjukan)
    Exercise(
        id = "u47_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节目",
        targetPinyin = "jiémù",
        targetTranslation = "acara",
        correctAnswer = "acara",
        audioToSpeak = "节目",
        pictureOptions = listOf(
            PictureOption("u47_s1_p2_opt1", "acara", "", R.drawable.ic_digi_music_sing, true),
            PictureOption("u47_s1_p2_opt2", "lukisan", "", R.drawable.ic_hobby_painting, false),
            PictureOption("u47_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Acara atraksi malam ini sangat seru.)
    Exercise(
        id = "u47_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Acara atraksi sirkus malam ini sangat menarik.",
        targetHanzi = "今晚 的 杂技 节目 非常 精彩 有趣 。",
        targetPinyin = "Jīnwǎn de zájì jiémù fēicháng jīngcǎi yǒuqù .",
        wordChips = listOf("今晚:Jīnwǎn", "的:de", "杂技:zájì", "节目:jiémù", "非常:fēicháng", "精彩:jīngcǎi", "有趣:yǒuqù", "。:."),
        correctAnswer = "今晚,的,杂技,节目,非常,精彩,有趣,。",
        audioToSpeak = "今晚这场音乐会编排的戏曲节目精彩纷呈。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Acara & Penampilan Pentas)
    Exercise(
        id = "u47_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s1_p2_m1", "节目", "jiémù", "acara pentas"),
            MatchPairItem("u47_s1_p2_m2", "表演", "biǎoyǎn", "atraksi pentas"),
            MatchPairItem("u47_s1_p2_m3", "精彩", "jīngcǎi", "sangat seru"),
            MatchPairItem("u47_s1_p2_m4", "舞台", "wǔtái", "panggung seni")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (acara -> jiémù)
    Exercise(
        id = "u47_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "acara pertunjukan",
        sentenceWithBlank = "节目 (________)",
        targetHanzi = "节目",
        targetPinyin = "jiémù",
        correctAnswer = "jiemu",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "节目"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penari di atas panggung menampilkan atraksi hebat.",
        targetHanzi = "舞蹈 演员 在 舞台 上 精彩 表演 。",
        targetPinyin = "Wǔdǎo yǎnyuán zài wǔtái shang jīngcǎi biǎoyǎn .",
        wordChips = listOf("舞蹈:Wǔdǎo", "演员:yǎnyuán", "在:zài", "舞台:wǔtái", "上:shang", "精彩:jīngcǎi", "表演:biǎoyǎn", "。:."),
        correctAnswer = "舞蹈,演员,在,舞台,上,精彩,表演,。",
        illustrationRes = 0,
        audioToSpeak = "舞蹈演员们在舞台中央为观众奉献了精湛绝伦的表演。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 电视 节目 深受 观众 喜爱 。",
        targetPinyin = "Zhè gè diànshì jiémù shēnshòu guānzhòng xǐ’ài .",
        targetTranslation = "Acara televisi ini sangat disukai penonton.",
        correctAnswer = "Zhè gè diànshì jiémù shēnshòu guānzhòng xǐ’ài .\\n这 个 电视 节目 深受 观众 喜爱 。",
        options = listOf(
            "Zhè gè diànshì jiémù shēnshòu guānzhòng xǐ’ài .\\n这 个 电视 节目 深受 观众 喜爱 。",
            "Nà bù diànyǐng gùshi shēnshòu dúzhě huānyíng .\\n那 部 电影 故事 深受 读者 欢迎 。",
            "Zhè shǒu liúxíng gēqǔ shēnshòu qīngnián zànshǎng .\\n这 首 流行 歌曲 深受 青年 赞赏 。"
        ),
        audioToSpeak = "这个电视节目深受观众喜爱。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (表演 -> atraksi pentas)
    Exercise(
        id = "u47_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表演",
        targetPinyin = "biǎoyǎn",
        targetTranslation = "atraksi pentas",
        correctAnswer = "atraksi pentas",
        audioToSpeak = "表演",
        pictureOptions = listOf(
            PictureOption("u47_s1_p2_opt7_1", "atraksi pentas", "", R.drawable.ic_digi_music_sing, true),
            PictureOption("u47_s1_p2_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u47_s1_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u47_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (atraksi pentas -> biǎoyǎn)
    Exercise(
        id = "u47_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menampilkan / atraksi pentas",
        sentenceWithBlank = "表演 (________)",
        targetHanzi = "表演",
        targetPinyin = "biǎoyǎn",
        correctAnswer = "biaoyan",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "表演"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Semua orang bertepuk tangan untuk mereka.)
    Exercise(
        id = "u47_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang bertepuk tangan untuk atraksi mereka.",
        targetHanzi = "大家 为 他们 的 精彩 表演 鼓掌 。",
        targetPinyin = "Dàjiā wèi tāmen de jīngcǎi biǎoyǎn gǔzhǎng .",
        wordChips = listOf("大家:Dàjiā", "为:wèi", "他们:tāmen", "的:de", "精彩:jīngcǎi", "表演:biǎoyǎn", "鼓掌:gǔzhǎng", "。:."),
        correctAnswer = "大家,为,他们,的,精彩,表演,鼓掌,。",
        audioToSpeak = "大家为他们的精彩表演鼓掌。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Acara & Pentas)
    Exercise(
        id = "u47_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s1_p2_m10_1", "节目", "jiémù", "acara pertunjukan"),
            MatchPairItem("u47_s1_p2_m10_2", "表演", "biǎoyǎn", "atraksi pentas"),
            MatchPairItem("u47_s1_p2_m3", "演员", "yǎnyuán", "aktor penari"),
            MatchPairItem("u47_s1_p2_m4", "鼓掌", "gǔzhǎng", "bertepuk tangan")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Maestro Pelukis, Kisah Klasik & Pustaka (画家, 故事, 图书馆, 兴趣)
# =========================================================================
k2_p1_q4 = make_keys("huajia")
k2_p1_q8 = make_keys("gushi")
k2_p2_q4 = make_keys("tushuguan")
k2_p2_q8 = make_keys("xingqu")

check_tokens("这位 著名 画家 擅长 描绘 秀丽 山水 。", "Zhèwèi zhùmíng huàjiā shàncháng miáohuì xiùlì shānshuǐ .")
check_tokens("奶奶 给 孩子们 讲述 有趣 的 故事 。", "Nǎinai gěi háizimen jiǎngshù yǒuqù de gùshi .")
check_tokens("这 个 历史 故事 非常 感人 深刻 。", "Zhè gè lìshǐ gùshi fēicháng gǎnrén shēnkè .")
check_tokens("那 部 古典 小说 叙述 优美 动听 。", "Nà bù gǔdiǎn xiǎoshuō xùshù yōuměi dòngtīng .")
check_tokens("这 篇 寓言 文章 寓意 深远 启发 。", "Zhè piān yùyán wénzhāng yùyì shēnyuǎn qǐfā .")
check_tokens("青年 画家 的 作品 在 画廊 展出 。", "Qīngnián huàjiā de zuòpǐn zài huàláng zhǎnchū .")

check_tokens("下午 他 常 去 市 图书馆 借阅 图书 。", "Xiàwǔ tā cháng qù shì túshūguǎn jièyuè túshū .")
check_tokens("从小 培养 广泛 学习 兴趣 很 有益 。", "Cóngxiǎo péiyǎng guǎnfàn xuéxí xìngqù hěn yǒuyì .")
check_tokens("大学 图书馆 的 藏书 资源 非常 丰富 。", "Dàxué túshūguǎn de cángshū zīyuán fēicháng fēngfù .")
check_tokens("社区 阅览室 的 报刊 种类 非常 齐全 。", "Shèqū yuèlǎnshì de bàokān zhǒnglèi fēicháng qíquán .")
check_tokens("学校 资料室 的 档案 记录 极为 完备 。", "Xuéxiào zīliàoshì de dàng’àn jìlù jíwéi wánbèi .")
check_tokens("他 对 传统 中国 书画 很有 兴趣 。", "Tā duì chuántǒng Zhōngguó shūhuà hěnyǒu xìngqù .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (画家 -> pelukis)
    Exercise(
        id = "u47_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画家",
        targetPinyin = "huàjiā",
        targetTranslation = "pelukis",
        correctAnswer = "pelukis",
        audioToSpeak = "画家",
        pictureOptions = listOf(
            PictureOption("u47_s2_p1_opt1", "pelukis", "", R.drawable.ic_hobby_painting, true),
            PictureOption("u47_s2_p1_opt2", "musik", "", R.drawable.ic_digi_music_sing, false),
            PictureOption("u47_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pelukis ternama pandai melukis alam.)
    Exercise(
        id = "u47_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelukis ternama ini mahir melukis pemandangan indah.",
        targetHanzi = "这位 著名 画家 擅长 描绘 秀丽 山水 。",
        targetPinyin = "Zhèwèi zhùmíng huàjiā shàncháng miáohuì xiùlì shānshuǐ .",
        wordChips = listOf("这位:Zhèwèi", "著名:zhùmíng", "画家:huàjiā", "擅长:shàncháng", "描绘:miáohuì", "秀丽:xiùlì", "山水:shānshuǐ", "。:."),
        correctAnswer = "这位,著名,画家,擅长,描绘,秀丽,山水,。",
        audioToSpeak = "齐白石是中国近现代享有崇高声誉的国画大画家。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Pelukis & Cerita)
    Exercise(
        id = "u47_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s2_p1_m1", "画家", "huàjiā", "pelukis / perupa"),
            MatchPairItem("u47_s2_p1_m2", "故事", "gùshi", "cerita / kisah"),
            MatchPairItem("u47_s2_p1_m3", "描绘", "miáohuì", "melukiskan"),
            MatchPairItem("u47_s2_p1_m4", "山水", "shānshuǐ", "pemandangan alam")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (pelukis -> huàjiā)
    Exercise(
        id = "u47_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelukis",
        sentenceWithBlank = "画家 (________)",
        targetHanzi = "画家",
        targetPinyin = "huàjiā",
        correctAnswer = "huajia",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "画家"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nenek menceritakan dongeng menarik untuk anak-anak.",
        targetHanzi = "奶奶 给 孩子们 讲述 有趣 的 故事 。",
        targetPinyin = "Nǎinai gěi háizimen jiǎngshù yǒuqù de gùshi .",
        wordChips = listOf("奶奶:Nǎinai", "给:gěi", "孩子们:háizimen", "讲述:jiǎngshù", "有趣:yǒuqù", "的:de", "故事:gùshi", "。:."),
        correctAnswer = "奶奶,给,孩子们,讲述,有趣,的,故事,。",
        illustrationRes = 0,
        audioToSpeak = "奶奶在温馨的油灯下给孩子们讲引人入胜的民间故事。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 历史 故事 非常 感人 深刻 。",
        targetPinyin = "Zhè gè lìshǐ gùshi fēicháng gǎnrén shēnkè .",
        targetTranslation = "Kisah sejarah ini sangat menyentuh dan mendalam.",
        correctAnswer = "Zhè gè lìshǐ gùshi fēicháng gǎnrén shēnkè .\\n这 个 历史 故事 非常 感人 深刻 。",
        options = listOf(
            "Zhè gè lìshǐ gùshi fēicháng gǎnrén shēnkè .\\n这 个 历史 故事 非常 感人 深刻 。",
            "Nà bù gǔdiǎn xiǎoshuō xùshù yōuměi dòngtīng .\\n那 部 古典 小说 叙述 优美 动听 。",
            "Zhè piān yùyán wénzhāng yùyì shēnyuǎn qǐfā .\\n这 篇 寓言 文章 寓意 深远 启发 。"
        ),
        audioToSpeak = "这个历史故事非常感人深刻。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (故事 -> cerita / dongeng)
    Exercise(
        id = "u47_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "故事",
        targetPinyin = "gùshi",
        targetTranslation = "cerita",
        correctAnswer = "cerita",
        audioToSpeak = "故事",
        pictureOptions = listOf(
            PictureOption("u47_s2_p1_opt7_1", "cerita", "", R.drawable.ic_story_book_open, true),
            PictureOption("u47_s2_p1_opt7_2", "lukisan", "", R.drawable.ic_hobby_painting, false),
            PictureOption("u47_s2_p1_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u47_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (cerita -> gùshi)
    Exercise(
        id = "u47_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerita / dongeng",
        sentenceWithBlank = "故事 (________)",
        targetHanzi = "故事",
        targetPinyin = "gùshi",
        correctAnswer = "gushi",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "故事"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Karya pelukis muda dipamerkan di galeri.)
    Exercise(
        id = "u47_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karya pelukis muda dipamerkan di galeri seni.",
        targetHanzi = "青年 画家 的 作品 在 画廊 展出 。",
        targetPinyin = "Qīngnián huàjiā de zuòpǐn zài huàláng zhǎnchū .",
        wordChips = listOf("青年:Qīngnián", "画家:huàjiā", "的:de", "作品:zuòpǐn", "在:zài", "画廊:huàláng", "展出:zhǎnchū", "。:."),
        correctAnswer = "青年,画家,的,作品,在,画廊,展出,。",
        audioToSpeak = "青年画家的作品在画廊展出。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pelukis & Cerita)
    Exercise(
        id = "u47_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s2_p1_m10_1", "画家", "huàjiā", "pelukis"),
            MatchPairItem("u47_s2_p1_m10_2", "故事", "gùshi", "cerita dongeng"),
            MatchPairItem("u47_s2_p1_m3", "展出", "zhǎnchū", "memamerkan"),
            MatchPairItem("u47_s2_p1_m4", "感人", "gǎnrén", "menyentuh hati")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (图书馆 -> perpustakaan)
    Exercise(
        id = "u47_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图书馆",
        targetPinyin = "túshūguǎn",
        targetTranslation = "perpustakaan",
        correctAnswer = "perpustakaan",
        audioToSpeak = "图书馆",
        pictureOptions = listOf(
            PictureOption("u47_s2_p2_opt1", "perpustakaan", "", R.drawable.ic_story_book_open, true),
            PictureOption("u47_s2_p2_opt2", "musik", "", R.drawable.ic_digi_music_sing, false),
            PictureOption("u47_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Sore hari dia membaca di perpustakaan.)
    Exercise(
        id = "u47_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sore hari dia sering ke perpus kota meminjam buku.",
        targetHanzi = "下午 他 常 去 市 图书馆 借阅 图书 。",
        targetPinyin = "Xiàwǔ tā cháng qù shì túshūguǎn jièyuè túshū .",
        wordChips = listOf("下午:Xiàwǔ", "他:tā", "常:cháng", "去:qù", "市:shì", "图书馆:túshūguǎn", "借阅:jièyuè", "图书:túshū", "。:."),
        correctAnswer = "下午,他,常,去,市,图书馆,借阅,图书,。",
        audioToSpeak = "市图书馆藏书丰富，为市民提供了良好的文化阅览空间。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Perpus & Minat Hobi)
    Exercise(
        id = "u47_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s2_p2_m1", "图书馆", "túshūguǎn", "perpustakaan"),
            MatchPairItem("u47_s2_p2_m2", "兴趣", "xìngqù", "minat hobi"),
            MatchPairItem("u47_s2_p2_m3", "借阅", "jièyuè", "meminjam baca"),
            MatchPairItem("u47_s2_p2_m4", "培养", "péiyǎng", "membina / asah")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (perpustakaan -> túshūguǎn)
    Exercise(
        id = "u47_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perpustakaan",
        sentenceWithBlank = "图书馆 (________)",
        targetHanzi = "图书馆",
        targetPinyin = "túshūguǎn",
        correctAnswer = "tushuguan",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "图书馆"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sejak kecil membina minat belajar sangat bermanfaat.",
        targetHanzi = "从小 培养 广泛 学习 兴趣 很 有益 。",
        targetPinyin = "Cóngxiǎo péiyǎng guǎnfàn xuéxí xìngqù hěn yǒuyì .",
        wordChips = listOf("从小:Cóngxiǎo", "培养:péiyǎng", "广泛:guǎnfàn", "学习:xuéxí", "兴趣:xìngqù", "很:hěn", "有益:yǒuyì", "。:."),
        correctAnswer = "从小,培养,广泛,学习,兴趣,很,有益,。",
        illustrationRes = 0,
        audioToSpeak = "培养广泛健康的业余兴趣爱好有益于陶冶人的情操。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 图书馆 的 藏书 资源 非常 丰富 。",
        targetPinyin = "Dàxué túshūguǎn de cángshū zīyuán fēicháng fēngfù .",
        targetTranslation = "Koleksi buku perpustakaan kampus sangat kaya.",
        correctAnswer = "Dàxué túshūguǎn de cángshū zīyuán fēicháng fēngfù .\\n大学 图书馆 的 藏书 资源 非常 丰富 。",
        options = listOf(
            "Dàxué túshūguǎn de cángshū zīyuán fēicháng fēngfù .\\n大学 图书馆 的 藏书 资源 非常 丰富 。",
            "Shèqū yuèlǎnshì de bàokān zhǒnglèi fēicháng qíquán .\\n社区 阅览室 的 报刊 种类 非常 齐全 。",
            "Xuéxiào zīliàoshì de dàng’àn jìlù jíwéi wánbèi .\\n学校 资料室 的 档案 记录 极为 完备 。"
        ),
        audioToSpeak = "大学图书馆的藏书资源非常丰富。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (兴趣 -> minat hobi)
    Exercise(
        id = "u47_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兴趣",
        targetPinyin = "xìngqù",
        targetTranslation = "minat",
        correctAnswer = "minat",
        audioToSpeak = "兴趣",
        pictureOptions = listOf(
            PictureOption("u47_s2_p2_opt7_1", "minat", "", R.drawable.ic_hobby_painting, true),
            PictureOption("u47_s2_p2_opt7_2", "tiket", "", R.drawable.ic_tour_flight_ticket, false),
            PictureOption("u47_s2_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u47_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (minat -> xìngqù)
    Exercise(
        id = "u47_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minat hobi",
        sentenceWithBlank = "兴趣 (________)",
        targetHanzi = "兴趣",
        targetPinyin = "xìngqù",
        correctAnswer = "xingqu",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "兴趣"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia sangat berminat pada seni kaligrafi.)
    Exercise(
        id = "u47_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat berminat pada seni kaligrafi Tiongkok.",
        targetHanzi = "他 对 传统 中国 书画 很有 兴趣 。",
        targetPinyin = "Tā duì chuántǒng Zhōngguó shūhuà hěnyǒu xìngqù .",
        wordChips = listOf("他:Tā", "对:duì", "传统:chuántǒng", "中国:Zhōngguó", "书画:shūhuà", "很有:hěnyǒu", "兴趣:xìngqù", "。:."),
        correctAnswer = "他,对,传统,中国,书画,很有,兴趣,。",
        audioToSpeak = "他对传统中国书画很有兴趣。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Perpus & Minat)
    Exercise(
        id = "u47_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s2_p2_m10_1", "图书馆", "túshūguǎn", "perpustakaan"),
            MatchPairItem("u47_s2_p2_m10_2", "兴趣", "xìngqù", "minat hobi"),
            MatchPairItem("u47_s2_p2_m3", "丰富", "fēngfù", "melimpah kaya"),
            MatchPairItem("u47_s2_p2_m4", "传统", "chuántǒng", "tradisional")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Apresiasi Minat, Kesukaan & Obrolan Santai (感兴趣, 喜爱, 聊, 聊天儿)
# =========================================================================
k3_p1_q4 = make_keys("ganxingqu")
k3_p1_q8 = make_keys("xiai")
k3_p2_q4 = make_keys("liao")
k3_p2_q8 = make_keys("liaotianr")

check_tokens("留学生 对 中国 京剧 艺术 深 感兴趣 。", "Liúxuéshēng duì Zhōngguó jīngjù yìshù shēn gǎnxìngqù .")
check_tokens("优美 的 旋律 深受 年轻人 喜爱 。", "Yōuměi de xuánlǜ shēnshòu niánqīngrén xǐ’ài .")
check_tokens("你 对 练习 中国 书法 感兴趣 吗 ？", "Nǐ duì liànxí Zhōngguó shūfǎ gǎnxìngqù ma ?")
check_tokens("他 对 研究 古代 历史 感兴趣 吗 ？", "Tā duì yánjiū gǔdài lìshǐ gǎnxìngqù ma ?")
check_tokens("你 对 欣赏 现代 雕塑 喜欢 吗 ？", "Nǐ duì xīnshǎng xiàndài diāosù xǐhuan ma ?")
check_tokens("可爱 的 小猫 深受 全家 喜爱 。", "Kě’ài de xiǎomāo shēnshòu quánjiā xǐ’ài .")

check_tokens("老 朋友 聚 在 一起 聊 往事 。", "Lǎo péngyou jù zài yìqǐ liáo wǎngshì .")
check_tokens("晚饭 后 邻居 在 院子 里 聊天儿 。", "Wǎnfàn hòu línjū zài yuànzi lǐ liáotiānr .")
check_tokens("闲暇 时 我们 喜欢 坐着 聊天儿 。", "Xiánxiá shí wǒmen xǐhuan zuòzhe liáotiānr .")
check_tokens("周末 时 他们 常常 漫步 散散步 。", "Zhōumò shí tāmen chángcháng mànbù sànsànbù .")
check_tokens("课余 时 大家 聚齐 弹琴 唱唱歌 。", "Kèyú shí dàjiā jùqí tánqín chàngchànggē .")
check_tokens("下午 我们 一边 喝茶 一边 聊 理想 。", "Xiàwǔ wǒmen yìbiān hēchá yìbiān liáo lǐxiǎng .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (喜爱 -> menggemari / menyukai)
    Exercise(
        id = "u47_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜爱",
        targetPinyin = "xǐ’ài",
        targetTranslation = "menggemari",
        correctAnswer = "menggemari",
        audioToSpeak = "喜爱",
        pictureOptions = listOf(
            PictureOption("u47_s3_p1_opt1", "menggemari", "", R.drawable.ic_hobby_painting, true),
            PictureOption("u47_s3_p1_opt2", "musik", "", R.drawable.ic_digi_music_sing, false),
            PictureOption("u47_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Mahasiswa asing tertarik opera Beijing.)
    Exercise(
        id = "u47_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mahasiswa asing tertarik mendalam pada seni opera Beijing.",
        targetHanzi = "留学生 对 中国 京剧 艺术 深 感兴趣 。",
        targetPinyin = "Liúxuéshēng duì Zhōngguó jīngjù yìshù shēn gǎnxìngqù .",
        wordChips = listOf("留学生:Liúxuéshēng", "对:duì", "中国:Zhōngguó", "京剧:jīngjù", "艺术:yìshù", "深:shēn", "感兴趣:gǎnxìngqù", "。:."),
        correctAnswer = "留学生,对,中国,京剧,艺术,深,感兴趣,。",
        audioToSpeak = "很多外国年轻留学生对中国京剧传统脸谱深感兴趣。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tertarik & Gemar)
    Exercise(
        id = "u47_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s3_p1_m1", "感兴趣", "gǎnxìngqù", "tertarik / berminat"),
            MatchPairItem("u47_s3_p1_m2", "喜爱", "xǐ’ài", "menggemari"),
            MatchPairItem("u47_s3_p1_m3", "京剧", "jīngjù", "opera Beijing"),
            MatchPairItem("u47_s3_p1_m4", "艺术", "yìshù", "seni estetika")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tertarik -> gǎnxìngqù)
    Exercise(
        id = "u47_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tertarik pada",
        sentenceWithBlank = "感兴趣 (________)",
        targetHanzi = "感兴趣",
        targetPinyin = "gǎnxìngqù",
        correctAnswer = "ganxingqu",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "感兴趣"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melodi yang indah sangat digemari kaum muda.",
        targetHanzi = "优美 的 旋律 深受 年轻人 喜爱 。",
        targetPinyin = "Yōuměi de xuánlǜ shēnshòu niánqīngrén xǐ’ài .",
        wordChips = listOf("优美:Yōuměi", "的:de", "旋律:xuánlǜ", "深受:shēnshòu", "年轻人:niánqīngrén", "喜爱:xǐ’ài", "。:."),
        correctAnswer = "优美,的,旋律,深受,年轻人,喜爱,。",
        illustrationRes = 0,
        audioToSpeak = "这本插图精美的科普百科画册深受中小学生喜爱。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 对 练习 中国 书法 感兴趣 吗 ？",
        targetPinyin = "Nǐ duì liànxí Zhōngguó shūfǎ gǎnxìngqù ma ?",
        targetTranslation = "Apakah kamu tertarik berlatih kaligrafi Tiongkok?",
        correctAnswer = "Nǐ duì liànxí Zhōngguó shūfǎ gǎnxìngqù ma ?\\n你 对 练习 中国 书法 感兴趣 吗 ？",
        options = listOf(
            "Nǐ duì liànxí Zhōngguó shūfǎ gǎnxìngqù ma ?\\n你 对 练习 中国 书法 感兴趣 吗 ？",
            "Tā duì yánjiū gǔdài lìshǐ gǎnxìngqù ma ?\\n他 对 研究 古代 历史 感兴趣 吗 ？",
            "Nǐ duì xīnshǎng xiàndài diāosù xǐhuan ma ?\\n你 对 欣赏 现代 雕塑 喜欢 吗 ？"
        ),
        audioToSpeak = "你对练习中国书法感兴趣吗？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (感兴趣 -> tertarik)
    Exercise(
        id = "u47_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感兴趣",
        targetPinyin = "gǎnxìngqù",
        targetTranslation = "tertarik",
        correctAnswer = "tertarik",
        audioToSpeak = "感兴趣",
        pictureOptions = listOf(
            PictureOption("u47_s3_p1_opt7_1", "tertarik", "", R.drawable.ic_digi_music_sing, true),
            PictureOption("u47_s3_p1_opt7_2", "buku", "", R.drawable.ic_story_book_open, false),
            PictureOption("u47_s3_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u47_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (menggemari -> xǐ’ài)
    Exercise(
        id = "u47_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggemari / menyukai",
        sentenceWithBlank = "喜爱 (________)",
        targetHanzi = "喜爱",
        targetPinyin = "xǐ’ài",
        correctAnswer = "xiai",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "喜爱"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kucing lucu sangat disukai seluruh keluarga.)
    Exercise(
        id = "u47_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak kucing yang lucu disukai oleh seluruh keluarga.",
        targetHanzi = "可爱 的 小猫 深受 全家 喜爱 。",
        targetPinyin = "Kě’ài de xiǎomāo shēnshòu quánjiā xǐ’ài .",
        wordChips = listOf("可爱:Kě’ài", "的:de", "小猫:xiǎomāo", "深受:shēnshòu", "全家:quánjiā", "喜爱:xǐ’ài", "。:."),
        correctAnswer = "可爱,的,小猫,深受,全家,喜爱,。",
        audioToSpeak = "可爱的小猫深受全家喜爱。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Minat & Gemar)
    Exercise(
        id = "u47_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s3_p1_m10_1", "感兴趣", "gǎnxìngqù", "tertarik pada"),
            MatchPairItem("u47_s3_p1_m10_2", "喜爱", "xǐ’ài", "menggemari"),
            MatchPairItem("u47_s3_p1_m3", "旋律", "xuánlǜ", "alunan melodi"),
            MatchPairItem("u47_s3_p1_m4", "书法", "shūfǎ", "seni kaligrafi")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (聊天儿 -> ngobrol santai)
    Exercise(
        id = "u47_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聊天儿",
        targetPinyin = "liáotiānr",
        targetTranslation = "ngobrol",
        correctAnswer = "ngobrol",
        audioToSpeak = "聊天儿",
        pictureOptions = listOf(
            PictureOption("u47_s3_p2_opt1", "ngobrol", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u47_s3_p2_opt2", "musik", "", R.drawable.ic_digi_music_sing, false),
            PictureOption("u47_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kawan lama ngobrol masa lalu.)
    Exercise(
        id = "u47_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kawan-kawan lama berkumpul mengobrolkan masa lalu.",
        targetHanzi = "老 朋友 聚 在 一起 聊 往事 。",
        targetPinyin = "Lǎo péngyou jù zài yìqǐ liáo wǎngshì .",
        wordChips = listOf("老:Lǎo", "朋友:péngyou", "聚:jù", "在:zài", "一起:yìqǐ", "聊:liáo", "往事:wǎngshì", "。:."),
        correctAnswer = "老,朋友,聚,在,一起,聊,往事,。",
        audioToSpeak = "老朋友聚在一起总有聊不完的温暖童年往事。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mengobrol & Santai)
    Exercise(
        id = "u47_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s3_p2_m1", "聊", "liáo", "mengobrol / bincang"),
            MatchPairItem("u47_s3_p2_m2", "聊天儿", "liáotiānr", "ngobrol santai"),
            MatchPairItem("u47_s3_p2_m3_1", "庭院", "tíngyuàn", "halaman pekarangan"),
            MatchPairItem("u47_s3_p2_m4", "往事", "wǎngshì", "masa lalu kenangan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (mengobrol -> liáo)
    Exercise(
        id = "u47_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengobrol",
        sentenceWithBlank = "聊 (________)",
        targetHanzi = "聊",
        targetPinyin = "liáo",
        correctAnswer = "liao",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "聊"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seusai santap malam para tetangga ngobrol di pekarangan.",
        targetHanzi = "晚饭 后 邻居 在 院子 里 聊天儿 。",
        targetPinyin = "Wǎnfàn hòu línjū zài yuànzi lǐ liáotiānr .",
        wordChips = listOf("晚饭:Wǎnfàn", "后:hòu", "邻居:línjū", "在:zài", "院子:yuànzi", "里:lǐ", "聊天儿:liáotiānr", "。:."),
        correctAnswer = "晚饭,后,邻居,在,院子,里,聊天儿,。",
        illustrationRes = 0,
        audioToSpeak = "吃完晚饭后邻里街坊搬着小凳子在庭院里聊天儿。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "闲暇 时 我们 喜欢 坐着 聊天儿 。",
        targetPinyin = "Xiánxiá shí wǒmen xǐhuan zuòzhe liáotiānr .",
        targetTranslation = "Waktu luang kami suka duduk santai ngobrol.",
        correctAnswer = "Xiánxiá shí wǒmen xǐhuan zuòzhe liáotiānr .\\n闲暇 时 我们 喜欢 坐着 聊天儿 。",
        options = listOf(
            "Xiánxiá shí wǒmen xǐhuan zuòzhe liáotiānr .\\n闲暇 时 我们 喜欢 坐着 聊天儿 。",
            "Zhōumò shí tāmen chángcháng mànbù sànsànbù .\\n周末 时 他们 常常 漫步 散散步 。",
            "Kèyú shí dàjiā jùqí tánqín chàngchànggē .\\n课余 时 大家 聚齐 弹琴 唱唱歌 。"
        ),
        audioToSpeak = "闲暇时我们喜欢坐着聊天儿。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (聊 -> berbincang)
    Exercise(
        id = "u47_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聊",
        targetPinyin = "liáo",
        targetTranslation = "bincang",
        correctAnswer = "bincang",
        audioToSpeak = "聊",
        pictureOptions = listOf(
            PictureOption("u47_s3_p2_opt7_1", "bincang", "", R.drawable.art_rel_couple, true),
            PictureOption("u47_s3_p2_opt7_2", "buku", "", R.drawable.ic_story_book_open, false),
            PictureOption("u47_s3_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u47_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (ngobrol santai -> liáotiānr)
    Exercise(
        id = "u47_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ngobrol santai",
        sentenceWithBlank = "聊天儿 (________)",
        targetHanzi = "聊天儿",
        targetPinyin = "liáotiānr",
        correctAnswer = "liaotianr",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "聊天儿"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Sore minum teh sambil mengobrol cita-cita.)
    Exercise(
        id = "u47_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sore hari kami minum teh sambil mengobrol impian.",
        targetHanzi = "下午 我们 一边 喝茶 一边 聊 理想 。",
        targetPinyin = "Xiàwǔ wǒmen yìbiān hēchá yìbiān liáo lǐxiǎng .",
        wordChips = listOf("下午:Xiàwǔ", "我们:wǒmen", "一边:yìbiān", "喝茶:hēchá", "一边:yìbiān", "聊:liáo", "理想:lǐxiǎng", "。:."),
        correctAnswer = "下午,我们,一边,喝茶,一边,聊,理想,。",
        audioToSpeak = "下午我们一边喝茶一边聊理想。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Obrolan Santai)
    Exercise(
        id = "u47_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s3_p2_m10_1", "聊", "liáo", "mengobrol"),
            MatchPairItem("u47_s3_p2_m10_2", "聊天儿", "liáotiānr", "ngobrol santai"),
            MatchPairItem("u47_s3_p2_m3", "邻居", "línjū", "tetangga"),
            MatchPairItem("u47_s3_p2_m4", "理想", "lǐxiǎng", "cita-cita")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Momen Perayaan, Tokoh Figur & Lembaran Tiket (节, 名人, 张, 聪明)
# =========================================================================
k4_p1_q4 = make_keys("jie")
k4_p1_q8 = make_keys("mingren")
k4_p2_q4 = make_keys("zhang")
k4_p2_q8 = make_keys("congming")

check_tokens("上午 第三 节 是 音乐 艺术 课 。", "Shàngwǔ dìsān jié shì yīnyuè yìshù kè .")
check_tokens("博物馆 展出 许多 历史 名人 事迹 。", "Bówùguǎn zhǎnchū xǔduō lìshǐ míngrén shìjì .")
check_tokens("今天 我们 上 了 四 节 课 。", "Jīntiān wǒmen shàng le sì jié kè .")
check_tokens("昨天 老师 讲 了 两 门 课 。", "Zuótiān lǎoshī jiǎng le liǎng mén kè .")
check_tokens("明天 大家 听 了 三 堂 课 。", "Míngtiān dàjiā tīng le sān táng kè .")
check_tokens("这 本 传记 记录 世界 名人 故事 。", "Zhè běn zhuànjì jìlù shìjiè míngrén gùshi .")

check_tokens("请 收好 这 一 张 音乐会 门票 。", "Qǐng shōuhǎo zhè yì zhāng yīnyuèhuì ménpiào .")
check_tokens("聪明 的 孩子 学 琴 非常 迅速 。", "Cōngmíng de háizi xué qín fēicháng xùnsù .")
check_tokens("桌上 放 着 一 张 白色 画纸 。", "Zhuōshang fàng zhe yì zhāng báisè huàzhǐ .")
check_tokens("墙上 挂 着 两 幅 彩色 油画 。", "Qiángshang guà zhe liǎng fú cǎisè yóuhuà .")
check_tokens("架上 摆 着 三 块 椭圆 调色 。", "Jiàshang bǎi zhe sān kuài tuǒyuán tiáosè .")
check_tokens("聪明 的 学生 认真 回答 老师 问题 。", "Cōngmíng de xuésheng rènzhēn huídá lǎoshī wèntí .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (名人 -> tokoh terkenal)
    Exercise(
        id = "u47_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名人",
        targetPinyin = "míngrén",
        targetTranslation = "tokoh terkenal",
        correctAnswer = "tokoh terkenal",
        audioToSpeak = "名人",
        pictureOptions = listOf(
            PictureOption("u47_s4_p1_opt1", "tokoh terkenal", "", R.drawable.art_person_guru, true),
            PictureOption("u47_s4_p1_opt2", "tiket", "", R.drawable.ic_tour_flight_ticket, false),
            PictureOption("u47_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Jam ke-3 pagi ini adalah seni musik.)
    Exercise(
        id = "u47_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jam ke-3 pagi hari adalah pelajaran seni musik.",
        targetHanzi = "上午 第三 节 是 音乐 艺术 课 。",
        targetPinyin = "Shàngwǔ dìsān jié shì yīnyuè yìshù kè .",
        wordChips = listOf("上午:Shàngwǔ", "第三:dìsān", "节:jié", "是:shì", "音乐:yīnyuè", "艺术:yìshù", "课:kè", "。:."),
        correctAnswer = "上午,第三,节,是,音乐,艺术,课,。",
        audioToSpeak = "上午第三节是大家最喜爱的中国传统历史文化课。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sesi Jam & Tokoh Masyhur)
    Exercise(
        id = "u47_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s4_p1_m1", "节", "jié", "sesi / jam pelajaran"),
            MatchPairItem("u47_s4_p1_m2", "名人", "míngrén", "tokoh masyhur"),
            MatchPairItem("u47_s4_p1_m3", "艺术", "yìshù", "seni estetika"),
            MatchPairItem("u47_s4_p1_m4", "事迹", "shìjì", "kisah teladan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (jam pelajaran -> jié)
    Exercise(
        id = "u47_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jam pelajaran",
        sentenceWithBlank = "节 (________)",
        targetHanzi = "节",
        targetPinyin = "jié",
        correctAnswer = "jie",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "节"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Museum memamerkan banyak kisah teladan tokoh sejarah.",
        targetHanzi = "博物馆 展出 许多 历史 名人 事迹 。",
        targetPinyin = "Bówùguǎn zhǎnchū xǔduō lìshǐ míngrén shìjì .",
        wordChips = listOf("博物馆:Bówùguǎn", "展出:zhǎnchū", "许多:xǔduō", "历史:lìshǐ", "名人:míngrén", "事迹:shìjì", "。:."),
        correctAnswer = "博物馆,展出,许多,历史,名人,事迹,。",
        illustrationRes = 0,
        audioToSpeak = "展览馆展示了数十位对世界科学做出巨大贡献的历史名人。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 我们 上 了 四 节 课 。",
        targetPinyin = "Jīntiān wǒmen shàng le sì jié kè .",
        targetTranslation = "Hari ini kami ada empat jam pelajaran.",
        correctAnswer = "Jīntiān wǒmen shàng le sì jié kè .\\n今天 我们 上 了 四 节 课 。",
        options = listOf(
            "Jīntiān wǒmen shàng le sì jié kè .\\n今天 我们 上 了 四 节 课 。",
            "Zuótiān lǎoshī jiǎng le liǎng mén kè .\\n昨天 老师 讲 了 两 门 课 。",
            "Míngtiān dàjiā tīng le sān táng kè .\\n明天 大家 听 了 三 堂 课 。"
        ),
        audioToSpeak = "今天我们上了四节课。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (节 -> sesi jam pelajaran)
    Exercise(
        id = "u47_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节",
        targetPinyin = "jié",
        targetTranslation = "jam pelajaran",
        correctAnswer = "jam pelajaran",
        audioToSpeak = "节",
        pictureOptions = listOf(
            PictureOption("u47_s4_p1_opt7_1", "jam pelajaran", "", R.drawable.ic_edu_study, true),
            PictureOption("u47_s4_p1_opt7_2", "lukisan", "", R.drawable.ic_hobby_painting, false),
            PictureOption("u47_s4_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u47_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (tokoh ternama -> míngrén)
    Exercise(
        id = "u47_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "figur ternama / tokoh",
        sentenceWithBlank = "名人 (________)",
        targetHanzi = "名人",
        targetPinyin = "míngrén",
        correctAnswer = "mingren",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "名人"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Biografi ini mencatat kisah tokoh dunia.)
    Exercise(
        id = "u47_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku biografi ini mencatat kisah tokoh dunia.",
        targetHanzi = "这 本 传记 记录 世界 名人 故事 。",
        targetPinyin = "Zhè běn zhuànjì jìlù shìjiè míngrén gùshi .",
        wordChips = listOf("这:Zhè", "本:běn", "传记:zhuànjì", "记录:jìlù", "世界:shìjiè", "名人:míngrén", "故事:gùshi", "。:."),
        correctAnswer = "这,本,传记,记录,世界,名人,故事,。",
        audioToSpeak = "这本传记记录世界名人故事。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sesi & Tokoh)
    Exercise(
        id = "u47_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s4_p1_m10_1", "节", "jié", "jam pelajaran"),
            MatchPairItem("u47_s4_p1_m10_2", "名人", "míngrén", "tokoh ternama"),
            MatchPairItem("u47_s4_p1_m3", "传记", "zhuànjì", "biografi buku"),
            MatchPairItem("u47_s4_p1_m4", "记录", "jìlù", "mencatat")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (张 -> lembar keping tiket)
    Exercise(
        id = "u47_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "张",
        targetPinyin = "zhāng",
        targetTranslation = "selembar",
        correctAnswer = "selembar",
        audioToSpeak = "张",
        pictureOptions = listOf(
            PictureOption("u47_s4_p2_opt1", "selembar", "", R.drawable.ic_tour_flight_ticket, true),
            PictureOption("u47_s4_p2_opt2", "buku", "", R.drawable.ic_story_book_open, false),
            PictureOption("u47_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Simpan baik-baik tiket konser musik ini.)
    Exercise(
        id = "u47_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong simpan baik-baik selembar tiket konser ini.",
        targetHanzi = "请 收好 这 一 张 音乐会 门票 。",
        targetPinyin = "Qǐng shōuhǎo zhè yì zhāng yīnyuèhuì ménpiào .",
        wordChips = listOf("请:Qǐng", "收好:shōuhǎo", "这:zhè", "一:yì", "张:zhāng", "音乐会:yīnyuèhuì", "门票:ménpiào", "。:."),
        correctAnswer = "请,收好,这,一,张,音乐会,门票,。",
        audioToSpeak = "请把这一张珍贵的新年音乐会入场券妥善收好。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lembar & Pintar)
    Exercise(
        id = "u47_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s4_p2_m1", "张", "zhāng", "lembar / keping"),
            MatchPairItem("u47_s4_p2_m2", "聪明", "cōngmíng", "cerdas / pintar"),
            MatchPairItem("u47_s4_p2_m3", "门票", "ménpiào", "tiket masuk"),
            MatchPairItem("u47_s4_p2_m4", "迅速", "xùnsù", "sangat cepat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (selembar -> zhāng)
    Exercise(
        id = "u47_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selembar",
        sentenceWithBlank = "张 (________)",
        targetHanzi = "张",
        targetPinyin = "zhāng",
        correctAnswer = "zhang",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "张"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak yang cerdas belajar alat musik dengan amat cepat.",
        targetHanzi = "聪明 的 孩子 学 琴 非常 迅速 。",
        targetPinyin = "Cōngmíng de háizi xué qín fēicháng xùnsù .",
        wordChips = listOf("聪明:Cōngmíng", "的:de", "孩子:háizi", "学:xué", "琴:qín", "非常:fēicháng", "迅速:xùnsù", "。:."),
        correctAnswer = "聪明,的,孩子,学,琴,非常,迅速,。",
        illustrationRes = 0,
        audioToSpeak = "这个聪明伶俐的小男孩只听了一遍就能弹出完整旋律。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌上 放 着 一 张 白色 画纸 。",
        targetPinyin = "Zhuōshang fàng zhe yì zhāng báisè huàzhǐ .",
        targetTranslation = "Di atas meja ada selembar kertas gambar putih.",
        correctAnswer = "Zhuōshang fàng zhe yì zhāng báisè huàzhǐ .\\n桌上 放 着 一 张 白色 画纸 。",
        options = listOf(
            "Zhuōshang fàng zhe yì zhāng báisè huàzhǐ .\\n桌上 放 着 一 张 白色 画纸 。",
            "Qiángshang guà zhe liǎng fú cǎisè yóuhuà .\\n墙上 挂 着 两 幅 彩色 油画 。",
            "Jiàshang bǎi zhe sān kuài tuǒyuán tiáosè .\\n架上 摆 着 三 块 椭圆 调色 。"
        ),
        audioToSpeak = "桌上放着一张白色画纸。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (聪明 -> cerdas / pandai)
    Exercise(
        id = "u47_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聪明",
        targetPinyin = "cōngmíng",
        targetTranslation = "cerdas",
        correctAnswer = "cerdas",
        audioToSpeak = "聪明",
        pictureOptions = listOf(
            PictureOption("u47_s4_p2_opt7_1", "cerdas", "", R.drawable.art_person_murid, true),
            PictureOption("u47_s4_p2_opt7_2", "tiket", "", R.drawable.ic_tour_flight_ticket, false),
            PictureOption("u47_s4_p2_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u47_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (cerdas -> cōngmíng)
    Exercise(
        id = "u47_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerdas / pintar",
        sentenceWithBlank = "聪明 (________)",
        targetHanzi = "聪明",
        targetPinyin = "cōngmíng",
        correctAnswer = "congming",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "聪明"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Murid yang cerdas tekun menjawab guru.)
    Exercise(
        id = "u47_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Siswa yang cerdas tekun menjawab pertanyaan guru.",
        targetHanzi = "聪明 的 学生 认真 回答 老师 问题 。",
        targetPinyin = "Cōngmíng de xuésheng rènzhēn huídá lǎoshī wèntí .",
        wordChips = listOf("聪明:Cōngmíng", "的:de", "学生:xuésheng", "认真:rènzhēn", "回答:huídá", "老师:lǎoshī", "问题:wèntí", "。:."),
        correctAnswer = "聪明,的,学生,认真,回答,老师,问题,。",
        audioToSpeak = "聪明的学生认真回答老师问题。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lembar & Cerdas)
    Exercise(
        id = "u47_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s4_p2_m10_1", "张", "zhāng", "selembar"),
            MatchPairItem("u47_s4_p2_m10_2", "聪明", "cōngmíng", "cerdas pandai"),
            MatchPairItem("u47_s4_p2_m3", "画纸", "huàzhǐ", "kertas gambar"),
            MatchPairItem("u47_s4_p2_m4", "回答", "huídá", "menjawab")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Ketekunan, Semangat, Nostalgia & Evaluasi Bab 47 (认真, 热情, 好久, 常见)
# =========================================================================
k5_p1_q4 = make_keys("renzhen")
k5_p1_q8 = make_keys("reqing")
k5_p2_q4 = make_keys("haojiu")
k5_p2_q8 = make_keys("changjian")

check_tokens("他 认真 对待 每 一 次 艺术 练习 。", "Tā rènzhēn duìdài měi yí cì yìshù liànxí .")
check_tokens("主人 热情 招待 每 位 到访 客人 。", "Zhǔrén rèqíng zhāodài měi wèi dàofǎng kèrén .")
check_tokens("他 认真 学习 的 态度 值得 学习 。", "Tā rènzhēn xuéxí de tàidu zhíde xuéxí .")
check_tokens("她 刻苦 钻研 的 精神 值得 赞扬 。", "Tā kèkǔ zuānyán de jīngshén zhíde zànyáng .")
check_tokens("团队 团结 协作 的 作风 值得 发扬 。", "Tuánduì tuánjié xiézuò de zuòfēng zhíde fāyáng .")
check_tokens("工作人员 热情 引导 观众 入座 就座 。", "Gōngzuòrényuán rèqíng yǐndǎo guānzhòng rùzuò jiùzuò .")

check_tokens("我们 已经 好久 没有 一起 看 演出 。", "Wǒmen yǐjīng hǎojiǔ méiyǒu yìqǐ kàn yǎnchū .")
check_tokens("红 窗花 是 常见 的 传统 装饰 。", "Hóng chuānghuā shì chángjiàn de chuántǒng zhuāngshì .")
check_tokens("老 朋友 ， 好久 不见 ， 你 好 吗 ？", "Lǎo péngyou , hǎojiǔ bújiàn , nǐ hǎo ma ?")
check_tokens("老 同学 ， 近来 可好 ， 一切 顺 吗 ？", "Lǎo tóngxué , jìnlái kěhǎo , yíqiè shùn ma ?")
check_tokens("老 邻居 ， 近况 如何 ， 身心 健 吗 ？", "Lǎo línjū , jìnkuàng rúhé , shēnxīn jiàn ma ?")
check_tokens("这 支 民歌 是 北方 常见 曲目 。", "Zhè zhī míngē shì běifāng chángjiàn qǔmù .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (认真 -> tekun sungguh-sungguh)
    Exercise(
        id = "u47_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认真",
        targetPinyin = "rènzhēn",
        targetTranslation = "tekun",
        correctAnswer = "tekun",
        audioToSpeak = "认真",
        pictureOptions = listOf(
            PictureOption("u47_s5_p1_opt1", "tekun", "", R.drawable.ic_edu_study, true),
            PictureOption("u47_s5_p1_opt2", "tiket", "", R.drawable.ic_tour_flight_ticket, false),
            PictureOption("u47_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dia menyikapi tiap latihan dengan sungguh-sungguh.)
    Exercise(
        id = "u47_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tekun bersungguh-sungguh dalam setiap latihan seni.",
        targetHanzi = "他 认真 对待 每 一 次 艺术 练习 。",
        targetPinyin = "Tā rènzhēn duìdài měi yí cì yìshù liànxí .",
        wordChips = listOf("他:Tā", "认真:rènzhēn", "对待:duìdài", "每:měi", "一:yí", "次:cì", "艺术:yìshù", "练习:liànxí", "。:."),
        correctAnswer = "他,认真,对待,每,一,次,艺术,练习,。",
        audioToSpeak = "对待艺术创作必须保持一丝不苟、精益求精的认真态度。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tekun & Ramah Hangat)
    Exercise(
        id = "u47_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s5_p1_m1", "认真", "rènzhēn", "sungguh-sungguh"),
            MatchPairItem("u47_s5_p1_m2", "热情", "rèqíng", "ramah hangat"),
            MatchPairItem("u47_s5_p1_m3", "对待", "duìdài", "memperlakukan"),
            MatchPairItem("u47_s5_p1_m4", "招待", "zhāodài", "menyambut tamu")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tekun -> rènzhēn)
    Exercise(
        id = "u47_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sungguh-sungguh / tekun",
        sentenceWithBlank = "认真 (________)",
        targetHanzi = "认真",
        targetPinyin = "rènzhēn",
        correctAnswer = "renzhen",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "认真"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tuan rumah ramah hangat menyambut setiap tamu berkunjung.",
        targetHanzi = "主人 热情 招待 每 位 到访 客人 。",
        targetPinyin = "Zhǔrén rèqíng zhāodài měi wèi dàofǎng kèrén .",
        wordChips = listOf("主人:Zhǔrén", "热情:rèqíng", "招待:zhāodài", "每:měi", "位:wèi", "到访:dàofǎng", "客人:kèrén", "。:."),
        correctAnswer = "主人,热情,招待,每,位,到访,客人,。",
        illustrationRes = 0,
        audioToSpeak = "剧场工作人员以饱满的热情微笑着接待每一位观众。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 认真 学习 的 态度 值得 学习 。",
        targetPinyin = "Tā rènzhēn xuéxí de tàidu zhíde xuéxí .",
        targetTranslation = "Sikap belajarnya yang sungguh-sungguh patut dicontoh.",
        correctAnswer = "Tā rènzhēn xuéxí de tàidu zhíde xuéxí .\\n他 认真 学习 的 态度 值得 学习 。",
        options = listOf(
            "Tā rènzhēn xuéxí de tàidu zhíde xuéxí .\\n他 认真 学习 的 态度 值得 学习 。",
            "Tā kèkǔ zuānyán de jīngshén zhíde zànyáng .\\n她 刻苦 钻研 的 精神 值得 赞扬 。",
            "Tuánduì tuánjié xiézuò de zuòfēng zhíde fāyáng .\\n团队 团结 协作 的 作风 值得 发扬 。"
        ),
        audioToSpeak = "他认真学习的态度值得学习。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (热情 -> ramah hangat)
    Exercise(
        id = "u47_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热情",
        targetPinyin = "rèqíng",
        targetTranslation = "ramah hangat",
        correctAnswer = "ramah hangat",
        audioToSpeak = "热情",
        pictureOptions = listOf(
            PictureOption("u47_s5_p1_opt7_1", "ramah hangat", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u47_s5_p1_opt7_2", "musik", "", R.drawable.ic_digi_music_sing, false),
            PictureOption("u47_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u47_s5_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (ramah hangat -> rèqíng)
    Exercise(
        id = "u47_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ramah / bersemangat",
        sentenceWithBlank = "热情 (________)",
        targetHanzi = "热情",
        targetPinyin = "rèqíng",
        correctAnswer = "reqing",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "热情"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Petugas ramah memandu penonton duduk.)
    Exercise(
        id = "u47_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Petugas dengan ramah mengarahkan penonton ke tempat duduk.",
        targetHanzi = "工作人员 热情 引导 观众 入座 就座 。",
        targetPinyin = "Gōngzuòrényuán rèqíng yǐndǎo guānzhòng rùzuò jiùzuò .",
        wordChips = listOf("工作人员:Gōngzuòrényuán", "热情:rèqíng", "引导:yǐndǎo", "观众:guānzhòng", "入座:rùzuò", "就座:jiùzuò", "。:."),
        correctAnswer = "工作人员,热情,引导,观众,入座,就座,。",
        audioToSpeak = "工作人员热情引导观众入座就座。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tekun & Ramah)
    Exercise(
        id = "u47_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s5_p1_m10_1", "认真", "rènzhēn", "tekun cermat"),
            MatchPairItem("u47_s5_p1_m10_2", "热情", "rèqíng", "ramah hangat"),
            MatchPairItem("u47_s5_p1_m3", "态度", "tàidu", "sikap pendirian"),
            MatchPairItem("u47_s5_p1_m4", "引导", "yǐndǎo", "memandu arah")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (好久 -> sudah sekian lama)
    Exercise(
        id = "u47_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好久",
        targetPinyin = "hǎojiǔ",
        targetTranslation = "sudah lama",
        correctAnswer = "sudah lama",
        audioToSpeak = "好久",
        pictureOptions = listOf(
            PictureOption("u47_s5_p2_opt1", "sudah lama", "", R.drawable.art_rel_couple, true),
            PictureOption("u47_s5_p2_opt2", "tiket", "", R.drawable.ic_tour_flight_ticket, false),
            PictureOption("u47_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Sudah sekian lama tidak menonton pentas.)
    Exercise(
        id = "u47_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami sudah lama tidak bersama menonton pertunjukan seni.",
        targetHanzi = "我们 已经 好久 没有 一起 看 演出 。",
        targetPinyin = "Wǒmen yǐjīng hǎojiǔ méiyǒu yìqǐ kàn yǎnchū .",
        wordChips = listOf("我们:Wǒmen", "已经:yǐjīng", "好久:hǎojiǔ", "没有:méiyǒu", "一起:yìqǐ", "看:kàn", "演出:yǎnchū", "。:."),
        correctAnswer = "我们,已经,好久,没有,一起,看,演出,。",
        audioToSpeak = "大学毕业告别之后，我们大家已经好久没有欢聚重逢了。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sudah Lama & Lumrah Dijumpai)
    Exercise(
        id = "u47_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s5_p2_m1", "好久", "hǎojiǔ", "sudah sekian lama"),
            MatchPairItem("u47_s5_p2_m2", "常见", "chángjiàn", "sering dijumpai"),
            MatchPairItem("u47_s5_p2_m3_1", "演出", "yǎnchū", "pertunjukan seni"),
            MatchPairItem("u47_s5_p2_m4", "装饰", "zhuāngshì", "hiasan dekorasi")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (sudah lama -> hǎojiǔ)
    Exercise(
        id = "u47_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudah lama",
        sentenceWithBlank = "好久 (________)",
        targetHanzi = "好久",
        targetPinyin = "hǎojiǔ",
        correctAnswer = "haojiu",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "好久"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guntingan kertas merah hiasan lumrah tradisi.",
        targetHanzi = "红 窗花 是 常见 的 传统 装饰 。",
        targetPinyin = "Hóng chuānghuā shì chángjiàn de chuántǒng zhuāngshì .",
        wordChips = listOf("红:Hóng", "窗花:chuānghuā", "是:shì", "常见:chángjiàn", "的:de", "传统:chuántǒng", "装饰:zhuāngshì", "。:."),
        correctAnswer = "红,窗花,是,常见,的,传统,装饰,。",
        illustrationRes = 0,
        audioToSpeak = "这种富有民间特色的剪纸窗花是北方农家常见的装饰。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老 朋友 ， 好久 不见 ， 你 好 吗 ？",
        targetPinyin = "Lǎo péngyou , hǎojiǔ bújiàn , nǐ hǎo ma ?",
        targetTranslation = "Kawan lama, lama tak jumpa, apa kabarmu?",
        correctAnswer = "Lǎo péngyou , hǎojiǔ bújiàn , nǐ hǎo ma ?\\n老 朋友 ， 好久 不见 ， 你 好 吗 ？",
        options = listOf(
            "Lǎo péngyou , hǎojiǔ bújiàn , nǐ hǎo ma ?\\n老 朋友 ， 好久 不见 ， 你 好 吗 ？",
            "Lǎo tóngxué , jìnlái kěhǎo , yíqiè shùn ma ?\\n老 同学 ， 近来 可好 ， 一切 顺 吗 ？",
            "Lǎo línjū , jìnkuàng rúhé , shēnxīn jiàn ma ?\\n老 邻居 ， 近况 如何 ， 身心 健 吗 ？"
        ),
        audioToSpeak = "老朋友，好久不见，你好吗？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (常见 -> sering dijumpai / lumrah)
    Exercise(
        id = "u47_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常见",
        targetPinyin = "chángjiàn",
        targetTranslation = "sering dijumpai",
        correctAnswer = "sering dijumpai",
        audioToSpeak = "常见",
        pictureOptions = listOf(
            PictureOption("u47_s5_p2_opt7_1", "sering dijumpai", "", R.drawable.ic_hobby_painting, true),
            PictureOption("u47_s5_p2_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u47_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u47_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (sering dijumpai -> chángjiàn)
    Exercise(
        id = "u47_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sering dijumpai / lumrah",
        sentenceWithBlank = "常见 (________)",
        targetHanzi = "常见",
        targetPinyin = "chángjiàn",
        correctAnswer = "changjian",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "常见"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Lagu rakyat ini karya yang lumrah didengar di utara.)
    Exercise(
        id = "u47_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lagu rakyat ini adalah tembang lumrah di wilayah utara.",
        targetHanzi = "这 支 民歌 是 北方 常见 曲目 。",
        targetPinyin = "Zhè zhī míngē shì běifāng chángjiàn qǔmù .",
        wordChips = listOf("这:Zhè", "支:zhī", "民歌:míngē", "是:shì", "北方:běifāng", "常见:chángjiàn", "曲目:qǔmù", "。:."),
        correctAnswer = "这,支,民歌,是,北方,常见,曲目,。",
        audioToSpeak = "这支民歌是北方常见曲目。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Seni & Budaya Bab 47)
    Exercise(
        id = "u47_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s5_p2_m10_1", "音乐", "yīnyuè", "seni musik"),
            MatchPairItem("u47_s5_p2_m10_2", "画家", "huàjiā", "pelukis seni"),
            MatchPairItem("u47_s5_p2_m3", "好久", "hǎojiǔ", "sudah lama"),
            MatchPairItem("u47_s5_p2_m4", "常见", "chángjiàn", "sering dijumpai")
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
    file_path = os.path.join(base_dir, f"Bab47Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab47Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab47Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 47 Stage 1 to 5 data files generated successfully!")
