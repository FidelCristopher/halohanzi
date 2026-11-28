#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 51 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Spektrum Sukacita, Kesedihan & Kemarahan (开心, 难过, 生气, 着急)
# =========================================================================
k1_p1_q4 = make_keys("kaixin")
k1_p1_q8 = make_keys("nanguo")
k1_p2_q4 = make_keys("shengqi")
k1_p2_q8 = make_keys("zhaoji")

check_tokens("考上 理想 大学 ， 全家 感到 无比 开心 。", "Kǎoshàng lǐxiǎng dàxué , quánjiā gǎndào wúbǐ kāixīn .")
check_tokens("听见 小狗 生病 ， 她 心里 非常 难过 。", "Tīngjiàn xiǎogǒu shēngbìng , tā xīnlǐ fēicháng nánguò .")
check_tokens("今天 朋友 聚会 ， 大家 玩 得 挺 开心 。", "Jīntiān péngyou jùhuì , dàjiā wán de tǐng kāixīn .")
check_tokens("昨晚 故友 相聚 ， 彼此 聊 得 甚 尽兴 。", "Zuówǎn gùyǒu xiāngjù , bǐcǐ liáo de shèn jìnxìng .")
check_tokens("刚才 亲朋 联欢 ， 全员 笑 得 极 畅快 。", "Gāngcái qīnpéng liánhuān , quányuán xiào de jí chàngkuài .")
check_tokens("不要 再 难过 了 ， 我们 共同 面对 。", "Búyào zài nánguò le , wǒmen gòngtóng miànduì .")

check_tokens("有事 平心 沟通 ， 不要 轻易 发火 生气 。", "Yǒushì píngxīn gōutōng , búyào qīngyì fāhuǒ shēngqì .")
check_tokens("车 快 开 了 ， 他 站着 十分 着急 。", "Chē kuài kāi le , tā zhànzhe shífēn zháojí .")
check_tokens("请 别 生气 了 ， 我 刚才 不 是 故意 的 。", "Qǐng bié shēngqì le , wǒ gāngcái bú shì gùyì de .")
check_tokens("请 莫 动怒 罢 ， 他 方才 并 非 有心 为 。", "Qǐng mò dòngnù ba , tā fāngcái bìng fēi yǒuxīn wéi .")
check_tokens("切 勿 烦恼 呵 ， 咱 刚才 绝 无 怠慢 意 。", "Qiè wù fánnǎo hē , zán gāngcái jué wú dàimàn yì .")
check_tokens("你 慢 慢 说 ， 千万 不要 太 着急 。", "Nǐ màn màn shuō , qiānwàn búyào tài zháojí .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (开心 -> gembira / bahagia)
    Exercise(
        id = "u51_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira",
        correctAnswer = "gembira",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s1_p1_opt1", "gembira", "", R.drawable.ic_comm_happy, true),
            PictureOption("u51_s1_p1_opt2", "sedih", "", R.drawable.art_body_face, false),
            PictureOption("u51_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Lolos ke universitas impian sekeluarga gembira.)
    Exercise(
        id = "u51_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masuk universitas impian, seluruh keluarga merasa amat bahagia.",
        targetHanzi = "考上 理想 大学 ， 全家 感到 无比 开心 。",
        targetPinyin = "Kǎoshàng lǐxiǎng dàxué , quánjiā gǎndào wúbǐ kāixīn .",
        wordChips = listOf("考上:Kǎoshàng", "理想:lǐxiǎng", "大学:dàxué", "，:,", "全家:quánjiā", "感到:gǎndào", "无比:wúbǐ", "开心:kāixīn", "。:."),
        correctAnswer = "考上,理想,大学,，,全家,感到,无比,开心,。",
        audioToSpeak = "考取了理想的大学，全家人都为他感到无比开心。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Gembira & Bersedih)
    Exercise(
        id = "u51_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s1_p1_m1", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s1_p1_m2", "难过", "nánguò", "sedih berduka"),
            MatchPairItem("u51_s1_p1_m3", "理想", "lǐxiǎng", "impian cita-cita"),
            MatchPairItem("u51_s1_p1_m4", "消息", "xiāoxi", "kabar warta")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (gembira -> kāixīn)
    Exercise(
        id = "u51_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gembira / bahagia",
        sentenceWithBlank = "开心 (________)",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        correctAnswer = "kaixin",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "开心"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar anjing sakit, hatinya amat sedih.",
        targetHanzi = "听见 小狗 生病 ， 她 心里 非常 难过 。",
        targetPinyin = "Tīngjiàn xiǎogǒu shēngbìng , tā xīnlǐ fēicháng nánguò .",
        wordChips = listOf("听见:Tīngjiàn", "小狗:xiǎogǒu", "生病:shēngbìng", "，:,", "她:tā", "心里:xīnlǐ", "非常:fēicháng", "难过:nánguò", "。:."),
        correctAnswer = "听见,小狗,生病,，,她,心里,非常,难过,。",
        illustrationRes = 0,
        audioToSpeak = "听到爱犬不幸生病的消息，小女孩儿心里非常难过。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 朋友 聚会 ， 大家 玩 得 挺 开心 。",
        targetPinyin = "Jīntiān péngyou jùhuì , dàjiā wán de tǐng kāixīn .",
        targetTranslation = "Hari ini kawan kumpul, semua main cukup gembira.",
        correctAnswer = "Jīntiān péngyou jùhuì , dàjiā wán de tǐng kāixīn .\\n今天 朋友 聚会 ， 大家 玩 得 挺 开心 。",
        options = listOf(
            "Jīntiān péngyou jùhuì , dàjiā wán de tǐng kāixīn .\\n今天 朋友 聚会 ， 大家 玩 得 挺 开心 。",
            "Zuówǎn gùyǒu xiāngjù , bǐcǐ liáo de shèn jìnxìng .\\n昨晚 故友 相聚 ， 彼此 聊 得 甚 尽兴 。",
            "Gāngcái qīnpéng liánhuān , quányuán xiào de jí chàngkuài .\\n刚才 亲朋 联欢 ， 全员 笑 得 极 畅快 。"
        ),
        audioToSpeak = "今天朋友聚会，大家玩得挺开心。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (难过 -> sedih berduka)
    Exercise(
        id = "u51_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih",
        correctAnswer = "sedih",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s1_p1_opt7_1", "sedih", "", R.drawable.art_body_face, true),
            PictureOption("u51_s1_p1_opt7_2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u51_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u51_s1_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (sedih -> nánguò)
    Exercise(
        id = "u51_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedih / berduka lara",
        sentenceWithBlank = "难过 (________)",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        correctAnswer = "nanguo",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "难过"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Jangan bersedih lagi kita hadapi bersama.)
    Exercise(
        id = "u51_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan bersedih lagi, mari kita hadapi bersama-sama.",
        targetHanzi = "不要 再 难过 了 ， 我们 共同 面对 。",
        targetPinyin = "Búyào zài nánguò le , wǒmen gòngtóng miànduì .",
        wordChips = listOf("不要:Búyào", "再:zài", "难过:nánguò", "了:le", "，:,", "我们:wǒmen", "共同:gòngtóng", "面对:miànduì", "。:."),
        correctAnswer = "不要,再,难过,了,，,我们,共同,面对,。",
        audioToSpeak = "不要再难过了，我们共同面对。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Gembira & Sedih)
    Exercise(
        id = "u51_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s1_p1_m10_1", "开心", "kāixīn", "bahagia riang"),
            MatchPairItem("u51_s1_p1_m10_2", "难过", "nánguò", "sedih berduka"),
            MatchPairItem("u51_s1_p1_m3", "聚会", "jùhuì", "berkumpul"),
            MatchPairItem("u51_s1_p1_m4", "面对", "miànduì", "menghadapi")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (生气 -> marah / gusar)
    Exercise(
        id = "u51_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生气",
        targetPinyin = "shēngqì",
        targetTranslation = "marah",
        correctAnswer = "marah",
        audioToSpeak = "生气",
        pictureOptions = listOf(
            PictureOption("u51_s1_p2_opt1", "marah", "", R.drawable.art_body_face, true),
            PictureOption("u51_s1_p2_opt2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u51_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Bicara tenang jangan gampang marah.)
    Exercise(
        id = "u51_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ada masalah bicarakan tenang, jangan mudah marah emosi.",
        targetHanzi = "有事 平心 沟通 ， 不要 轻易 发火 生气 。",
        targetPinyin = "Yǒushì píngxīn gōutōng , búyào qīngyì fāhuǒ shēngqì .",
        wordChips = listOf("有事:Yǒushì", "平心:píngxīn", "沟通:gōutōng", "，:,", "不要:búyào", "轻易:qīngyì", "发火:fāhuǒ", "生气:shēngqì", "。:."),
        correctAnswer = "有事,平心,沟通,，,不要,轻易,发火,生气,。",
        audioToSpeak = "遇事要学会平心静气地沟通，不要动不动就发脾气生气。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Marah & Cemas Panik)
    Exercise(
        id = "u51_s1_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s1_p2_m1", "生气", "shēngqì", "marah / gusar"),
            MatchPairItem("u51_s1_p2_m2", "着急", "zháojí", "cemas tergesa"),
            MatchPairItem("u51_s1_p2_m3_1", "沟通", "gōutōng", "berkomunikasi"),
            MatchPairItem("u51_s1_p2_m4", "发火", "fāhuǒ", "meledak marah")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (marah -> shēngqì)
    Exercise(
        id = "u51_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "marah / gusar",
        sentenceWithBlank = "生气 (________)",
        targetHanzi = "生气",
        targetPinyin = "shēngqì",
        correctAnswer = "shengqi",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "生气"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kereta segera berangkat, dia berdiri amat cemas.",
        targetHanzi = "车 快 开 了 ， 他 站着 十分 着急 。",
        targetPinyin = "Chē kuài kāi le , tā zhànzhe shífēn zháojí .",
        wordChips = listOf("车:Chē", "快:kuài", "开:kāi", "了:le", "，:,", "他:tā", "站着:zhànzhe", "十分:shífēn", "着急:zháojí", "。:."),
        correctAnswer = "车,快,开,了,，,他,站着,十分,着急,。",
        illustrationRes = 0,
        audioToSpeak = "眼看火车就要开走了，他站在候车室急得团团转着急。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 别 生气 了 ， 我 刚才 不 是 故意 的 。",
        targetPinyin = "Qǐng bié shēngqì le , wǒ gāngcái bú shì gùyì de .",
        targetTranslation = "Jangan marah lagi, tadi saya tidak sengaja.",
        correctAnswer = "Qǐng bié shēngqì le , wǒ gāngcái bú shì gùyì de .\\n请 别 生气 了 ， 我 刚才 不 是 故意 的 。",
        options = listOf(
            "Qǐng bié shēngqì le , wǒ gāngcái bú shì gùyì de .\\n请 别 生气 了 ， 我 刚才 不 是 故意 的 。",
            "Qǐng mò dòngnù ba , tā fāngcái bìng fēi yǒuxīn wéi .\\n请 莫 动怒 罢 ， 他 方才 并 非 有心 为 。",
            "Qiè wù fánnǎo hē , zán gāngcái jué wú dàimàn yì .\\n切 勿 烦恼 呵 ， 咱 刚才 绝 无 怠慢 意 。"
        ),
        audioToSpeak = "请别生气了，我刚才不是故意的。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (着急 -> cemas tergesa)
    Exercise(
        id = "u51_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着急",
        targetPinyin = "zháojí",
        targetTranslation = "cemas",
        correctAnswer = "cemas",
        audioToSpeak = "着急",
        pictureOptions = listOf(
            PictureOption("u51_s1_p2_opt7_1", "cemas", "", R.drawable.ic_story_timer, true),
            PictureOption("u51_s1_p2_opt7_2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u51_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u51_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (cemas -> zháojí)
    Exercise(
        id = "u51_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cemas tergesa-gesa",
        sentenceWithBlank = "着急 (________)",
        targetHanzi = "着急",
        targetPinyin = "zháojí",
        correctAnswer = "zhaoji",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "着急"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Bicara perlahan jangan terlalu cemas.)
    Exercise(
        id = "u51_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bicaralah perlahan, sama sekali jangan terlalu cemas.",
        targetHanzi = "你 慢 慢 说 ， 千万 不要 太 着急 。",
        targetPinyin = "Nǐ màn màn shuō , qiānwàn búyào tài zháojí .",
        wordChips = listOf("你:Nǐ", "慢:màn", "慢:màn", "说:shuō", "，:,", "千万:qiānwàn", "不要:búyào", "太:tài", "着急:zháojí", "。:."),
        correctAnswer = "你,慢,慢,说,，,千万,不要,太,着急,。",
        audioToSpeak = "你慢慢说，千万不要太着急。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Marah & Cemas)
    Exercise(
        id = "u51_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s1_p2_m10_1", "生气", "shēngqì", "marah"),
            MatchPairItem("u51_s1_p2_m10_2", "着急", "zháojí", "cemas tergesa"),
            MatchPairItem("u51_s1_p2_m3", "故意", "gùyì", "sengaja"),
            MatchPairItem("u51_s1_p2_m4", "千万", "qiānwàn", "sama sekali jangan")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Rasa Gentar, Ketakutan, Urgensi & Tangisan (害怕, 怕, 急, 哭)
# =========================================================================
k2_p1_q4 = make_keys("haipa")
k2_p1_q8 = make_keys("pa")
k2_p2_q4 = make_keys("ji")
k2_p2_q8 = make_keys("ku")

check_tokens("第一次 登台 演讲 ， 他 心里 难免 害怕 。", "Dìyīcì dēngtái yǎnjiǎng , tā xīnlǐ nánmiǎn hàipà .")
check_tokens("小 弟弟 从小 就 非常 怕 黑夜 。", "Xiǎo dìdi cóngxiǎo jiù fēicháng pà hēiyè .")
check_tokens("不要 害怕 ， 我们 大家 永远 支持 你 。", "Búyào hàipà , wǒmen dàjiā yǒngyuǎn zhīchí nǐ .")
check_tokens("切莫 惶恐 ， 诸位 师友 始终 协助 您 。", "Qièmò huángkǒng , zhūwèi shīyǒu shǐzhōng xiézhù nín .")
check_tokens("休要 担忧 ， 全体 同仁 必定 支援 尔 。", "Xiūyào dānyōu , quántǐ tóngrén bìdìng zhīyuán ěr .")
check_tokens("他 最 怕 错失 这 次 学习 机会 。", "Tā zuì pà cuòshī zhè cì xuéxí jīhuì .")

check_tokens("这 是 加急 文件 ， 需要 赶快 签字 。", "Zhè shì jiājí wénjiàn , xūyào gǎnkuài qiānzì .")
check_tokens("小 宝宝 摔倒 后 委屈 地 哭 了 。", "Xiǎo bǎobao shuāidǎo hòu wěiqu de kū le .")
check_tokens("孩子 伤心 哭 了 ， 妈妈 温柔 安慰 。", "Háizi shāngxīn kū le , māma wēnróu ānwèi .")
check_tokens("孩童 委屈 泣 罢 ， 慈母 细语 宽慰 。", "Háitóng wěiqu qì ba , címǔ xìyǔ kuānwèi .")
check_tokens("幼子 疼痛 啼 止 ， 亲娘 轻抚 关怀 。", "Yòuzǐ téngtòng tí zhǐ , qīnniáng qīngfǔ guānhuái .")
check_tokens("这 件 事情 很 急 ， 必须 今天 办完 。", "Zhè jiàn shìqing hěn jí , bìxū jīntiān bànwán .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (害怕 -> takut / waswas)
    Exercise(
        id = "u51_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "害怕",
        targetPinyin = "hàipà",
        targetTranslation = "takut",
        correctAnswer = "takut",
        audioToSpeak = "害怕",
        pictureOptions = listOf(
            PictureOption("u51_s2_p1_opt1", "takut", "", R.drawable.art_body_face, true),
            PictureOption("u51_s2_p1_opt2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u51_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pidato pertama di panggung dia merasa takut.)
    Exercise(
        id = "u51_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertama kali pidato di panggung, hatinya tak pelak merasa takut.",
        targetHanzi = "第一次 登台 演讲 ， 他 心里 难免 害怕 。",
        targetPinyin = "Dìyīcì dēngtái yǎnjiǎng , tā xīnlǐ nánmiǎn hàipà .",
        wordChips = listOf("第一次:Dìyīcì", "登台:dēngtái", "演讲:yǎnjiǎng", "，:,", "他:tā", "心里:xīnlǐ", "难免:nánmiǎn", "害怕:hàipà", "。:."),
        correctAnswer = "第一次,登台,演讲,，,他,心里,难免,害怕,。",
        audioToSpeak = "第一次在数百人面前公开演讲，他心里难免有些害怕。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Takut & Khawatir)
    Exercise(
        id = "u51_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s2_p1_m1", "害怕", "hàipà", "takut waswas"),
            MatchPairItem("u51_s2_p1_m2", "怕", "pà", "takut pada"),
            MatchPairItem("u51_s2_p1_m3", "演讲", "yǎnjiǎng", "pidato"),
            MatchPairItem("u51_s2_p1_m4", "黑夜", "hēiyè", "kegelapan malam")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (takut -> hàipà)
    Exercise(
        id = "u51_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "takut / waswas",
        sentenceWithBlank = "害怕 (________)",
        targetHanzi = "害怕",
        targetPinyin = "hàipà",
        correctAnswer = "haipa",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "害怕"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik laki-laki sejak kecil sangat takut gelap malam.",
        targetHanzi = "小 弟弟 从小 就 非常 怕 黑夜 。",
        targetPinyin = "Xiǎo dìdi cóngxiǎo jiù fēicháng pà hēiyè .",
        wordChips = listOf("小:Xiǎo", "弟弟:dìdi", "从小:cóngxiǎo", "就:jiù", "非常:fēicháng", "怕:pà", "黑夜:hēiyè", "。:."),
        correctAnswer = "小,弟弟,从小,就,非常,怕,黑夜,。",
        illustrationRes = 0,
        audioToSpeak = "小弟弟从小就很怕黑，晚上睡觉必须在卧室点一盏小夜灯。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不要 害怕 ， 我们 大家 永远 支持 你 。",
        targetPinyin = "Búyào hàipà , wǒmen dàjiā yǒngyuǎn zhīchí nǐ .",
        targetTranslation = "Jangan takut, kita semua senantiasa mendukungmu.",
        correctAnswer = "Búyào hàipà , wǒmen dàjiā yǒngyuǎn zhīchí nǐ .\\n不要 害怕 ， 我们 大家 永远 支持 你 。",
        options = listOf(
            "Búyào hàipà , wǒmen dàjiā yǒngyuǎn zhīchí nǐ .\\n不要 害怕 ， 我们 大家 永远 支持 你 。",
            "Qièmò huángkǒng , zhūwèi shīyǒu shǐzhōng xiézhù nín .\\n切莫 惶恐 ， 诸位 师友 始终 协助 您 。",
            "Xiūyào dānyōu , quántǐ tóngrén bìdìng zhīyuán ěr .\\n休要 担忧 ， 全体 同仁 必定 支援 尔 。"
        ),
        audioToSpeak = "不要害怕，我们大家永远支持你。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (怕 -> takut khawatir)
    Exercise(
        id = "u51_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怕",
        targetPinyin = "pà",
        targetTranslation = "takut pada",
        correctAnswer = "takut pada",
        audioToSpeak = "怕",
        pictureOptions = listOf(
            PictureOption("u51_s2_p1_opt7_1", "takut pada", "", R.drawable.ic_moon_night, true),
            PictureOption("u51_s2_p1_opt7_2", "matahari", "", R.drawable.ic_sun_morning, false),
            PictureOption("u51_s2_p1_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u51_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (takut pada -> pà)
    Exercise(
        id = "u51_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "takut pada / khawatir",
        sentenceWithBlank = "怕 (________)",
        targetHanzi = "怕",
        targetPinyin = "pà",
        correctAnswer = "pa",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "怕"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia paling takut kehilangan peluang belajar.)
    Exercise(
        id = "u51_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia paling takut melewatkan kesempatan belajar kali ini.",
        targetHanzi = "他 最 怕 错失 这 次 学习 机会 。",
        targetPinyin = "Tā zuì pà cuòshī zhè cì xuéxí jīhuì .",
        wordChips = listOf("他:Tā", "最:zuì", "怕:pà", "错失:cuòshī", "这:zhè", "次:cì", "学习:xuéxí", "机会:jīhuì", "。:."),
        correctAnswer = "他,最,怕,错失,这,次,学习,机会,。",
        audioToSpeak = "他最怕错失这次学习机会。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Gentar & Takut)
    Exercise(
        id = "u51_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s2_p1_m10_1", "害怕", "hàipà", "waswas takut"),
            MatchPairItem("u51_s2_p1_m10_2", "怕", "pà", "takut pada"),
            MatchPairItem("u51_s2_p1_m3", "支持", "zhīchí", "mendukung"),
            MatchPairItem("u51_s2_p1_m4", "错失", "cuòshī", "melewatkan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (哭 -> menangis)
    Exercise(
        id = "u51_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哭",
        targetPinyin = "kū",
        targetTranslation = "menangis",
        correctAnswer = "menangis",
        audioToSpeak = "哭",
        pictureOptions = listOf(
            PictureOption("u51_s2_p2_opt1", "menangis", "", R.drawable.art_body_face, true),
            PictureOption("u51_s2_p2_opt2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u51_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Ini surat mendesak butuh lekas ditandatangani.)
    Exercise(
        id = "u51_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah berkas mendesak, perlu segera ditandatangani.",
        targetHanzi = "这 是 加急 文件 ， 需要 赶快 签字 。",
        targetPinyin = "Zhè shì jiājí wénjiàn , xūyào gǎnkuài qiānzì .",
        wordChips = listOf("这:Zhè", "是:shì", "加急:jiājí", "文件:wénjiàn", "，:,", "需要:xūyào", "赶快:gǎnkuài", "签字:qiānzì", "。:."),
        correctAnswer = "这,是,加急,文件,，,需要,赶快,签字,。",
        audioToSpeak = "这是一件十分要紧的加急公文，需要部门主管火速签字。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mendesak & Tangisan)
    Exercise(
        id = "u51_s2_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s2_p2_m1", "急", "jí", "mendesak / tergesa"),
            MatchPairItem("u51_s2_p2_m2", "哭", "kū", "menangis"),
            MatchPairItem("u51_s2_p2_m3_1", "文件", "wénjiàn", "dokumen berkas"),
            MatchPairItem("u51_s2_p2_m4", "安慰", "ānwèi", "menghibur")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (mendesak -> jí)
    Exercise(
        id = "u51_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendesak / tergesa-gesa",
        sentenceWithBlank = "急 (________)",
        targetHanzi = "急",
        targetPinyin = "jí",
        correctAnswer = "ji",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "急"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bayi terjatuh lalu menangis sedih.",
        targetHanzi = "小 宝宝 摔倒 后 委屈 地 哭 了 。",
        targetPinyin = "Xiǎo bǎobao shuāidǎo hòu wěiqu de kū le .",
        wordChips = listOf("小:Xiǎo", "宝宝:bǎobao", "摔倒:shuāidǎo", "后:hòu", "委屈:wěiqu", "地:de", "哭:kū", "了:le", "。:."),
        correctAnswer = "小,宝宝,摔倒,后,委屈,地,哭,了,。",
        illustrationRes = 0,
        audioToSpeak = "小宝宝摔倒在软垫上，委屈地放声大哭了起来。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子 伤心 哭 了 ， 妈妈 温柔 安慰 。",
        targetPinyin = "Háizi shāngxīn kū le , māma wēnróu ānwèi .",
        targetTranslation = "Anak menangis sedih, ibu lembut menenangkan.",
        correctAnswer = "Háizi shāngxīn kū le , māma wēnróu ānwèi .\\n孩子 伤心 哭 了 ， 妈妈 温柔 安慰 。",
        options = listOf(
            "Háizi shāngxīn kū le , māma wēnróu ānwèi .\\n孩子 伤心 哭 了 ， 妈妈 温柔 安慰 。",
            "Háitóng wěiqu qì ba , címǔ xìyǔ kuānwèi .\\n孩童 委屈 泣 罢 ， 慈母 细语 宽慰 。",
            "Yòuzǐ téngtòng tí zhǐ , qīnniáng qīngfǔ guānhuái .\\n幼子 疼痛 啼 止 ， 亲娘 轻抚 关怀 。"
        ),
        audioToSpeak = "孩子伤心哭了，妈妈温柔安慰。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (急 -> mendesak gawat)
    Exercise(
        id = "u51_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急",
        targetPinyin = "jí",
        targetTranslation = "mendesak",
        correctAnswer = "mendesak",
        audioToSpeak = "急",
        pictureOptions = listOf(
            PictureOption("u51_s2_p2_opt7_1", "mendesak", "", R.drawable.ic_story_timer, true),
            PictureOption("u51_s2_p2_opt7_2", "tenang", "", R.drawable.ic_cal_date, false),
            PictureOption("u51_s2_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u51_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (menangis -> kū)
    Exercise(
        id = "u51_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menangis",
        sentenceWithBlank = "哭 (________)",
        targetHanzi = "哭",
        targetPinyin = "kū",
        correctAnswer = "ku",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "哭"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Hal ini sangat mendesak harus selesai hari ini.)
    Exercise(
        id = "u51_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hal ini sangat mendesak, harus dituntaskan hari ini.",
        targetHanzi = "这 件 事情 很 急 ， 必须 今天 办完 。",
        targetPinyin = "Zhè jiàn shìqing hěn jí , bìxū jīntiān bànwán .",
        wordChips = listOf("这:Zhè", "件:jiàn", "事情:shìqing", "很:hěn", "急:jí", "，:,", "必须:bìxū", "今天:jīntiān", "办完:bànwán", "。:."),
        correctAnswer = "这,件,事情,很,急,，,必须,今天,办完,。",
        audioToSpeak = "这件事情很急，必须今天办完。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mendesak & Menangis)
    Exercise(
        id = "u51_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s2_p2_m10_1", "急", "jí", "mendesak"),
            MatchPairItem("u51_s2_p2_m10_2", "哭", "kū", "menangis"),
            MatchPairItem("u51_s2_p2_m3", "委屈", "wěiqu", "merasa pilu"),
            MatchPairItem("u51_s2_p2_m4", "温柔", "wēnróu", "lemah lembut")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Kepuasan Hati, Kepercayaan & Keheranan (满意, 相信, 奇怪, 认为)
# =========================================================================
k3_p1_q4 = make_keys("manyi")
k3_p1_q8 = make_keys("xiangxin")
k3_p2_q4 = make_keys("qiguai")
k3_p2_q8 = make_keys("renwei")

check_tokens("客人 对 餐厅 热情 服务 感到 很 满意 。", "Kèrén duì cāntīng rèqíng fúwù gǎndào hěn mǎnyì .")
check_tokens("坚持 努力 ， 我 相信 你 一定 成功 。", "Jiānchí nǔlì , wǒ xiāngxìn nǐ yídìng chénggōng .")
check_tokens("老师 对 他 的 作业 成绩 十分 满意 。", "Lǎoshī duì tā de zuòyè chéngjì shífēn mǎnyì .")
check_tokens("考官 对 她 的 现场 答辩 格外 赞许 。", "Kǎoguān duì tā de xiànchǎng dábiàn géwài zànxǔ .")
check_tokens("经理 对 组 的 研发 报告 极其 认可 。", "Jīnglǐ duì zǔ de yánfā bàogào jíqí rènkě .")
check_tokens("我们 坚信 并 相信 明天 会 更 好 。", "Wǒmen jiānxìn bìng xiāngxìn míngtiān huì gèng hǎo .")

check_tokens("门 外 突然 响起 了 奇怪 的 敲门声 。", "Mén wài tūrán xiǎngqǐ le qíguài de qiāoménshēng .")
check_tokens("专家 一致 认为 这个 方案 非常 有效 。", "Zhuānjiā yízhì rènwéi zhège fāng’àn fēicháng yǒuxiào .")
check_tokens("这 件 事情 听 起来 显得 有点 奇怪 。", "Zhè jiàn shìqing tīng qǐlai xiǎnde yǒudiǎn qíguài .")
check_tokens("那 段 传闻 讲 起来 感觉 略带 离奇 。", "Nà duàn chuánwén jiǎng qǐlai gǎnjué lüèdài líqí .")
check_tokens("那 个 疑案 查 起来 显得 相当 蹊跷 。", "Nà gè yí’àn chá qǐlai xiǎnde xiāngdāng qīqiāo .")
check_tokens("我 始终 认为 健康 是 最 宝贵 的 。", "Wǒ shǐzhōng rènwéi jiànkāng shì zuì bǎoguì de .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (满意 -> puas / senang hati)
    Exercise(
        id = "u51_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "满意",
        targetPinyin = "mǎnyì",
        targetTranslation = "puas",
        correctAnswer = "puas",
        audioToSpeak = "满意",
        pictureOptions = listOf(
            PictureOption("u51_s3_p1_opt1", "puas", "", R.drawable.ic_comm_happy, true),
            PictureOption("u51_s3_p1_opt2", "sedih", "", R.drawable.art_body_face, false),
            PictureOption("u51_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pelanggan amat puas dengan layanan resto.)
    Exercise(
        id = "u51_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelanggan merasa sangat puas dengan pelayanan ramah restoran.",
        targetHanzi = "客人 对 餐厅 热情 服务 感到 很 满意 。",
        targetPinyin = "Kèrén duì cāntīng rèqíng fúwù gǎndào hěn mǎnyì .",
        wordChips = listOf("客人:Kèrén", "对:duì", "餐厅:cāntīng", "热情:rèqíng", "服务:fúwù", "感到:gǎndào", "很:hěn", "满意:mǎnyì", "。:."),
        correctAnswer = "客人,对,餐厅,热情,服务,感到,很,满意,。",
        audioToSpeak = "顾客对这家餐厅周到体贴的服务态度感到十分满意。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Puas & Percaya)
    Exercise(
        id = "u51_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s3_p1_m1", "满意", "mǎnyì", "puas / senang hati"),
            MatchPairItem("u51_s3_p1_m2", "相信", "xiāngxìn", "percaya / meyakini"),
            MatchPairItem("u51_s3_p1_m3", "服务", "fúwù", "pelayanan"),
            MatchPairItem("u51_s3_p1_m4", "成功", "chénggōng", "berhasil sukses")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (puas -> mǎnyì)
    Exercise(
        id = "u51_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "puas / senang hati",
        sentenceWithBlank = "满意 (________)",
        targetHanzi = "满意",
        targetPinyin = "mǎnyì",
        correctAnswer = "manyi",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "满意"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Asalkan gigih, saya percaya kamu pasti berhasil.",
        targetHanzi = "坚持 努力 ， 我 相信 你 一定 成功 。",
        targetPinyin = "Jiānchí nǔlì , wǒ xiāngxìn nǐ yídìng chénggōng .",
        wordChips = listOf("坚持:Jiānchí", "努力:nǔlì", "，:,", "我:wǒ", "相信:xiāngxìn", "你:nǐ", "一定:yídìng", "成功:chénggōng", "。:."),
        correctAnswer = "坚持,努力,，,我,相信,你,一定,成功,。",
        illustrationRes = 0,
        audioToSpeak = "只要坚持不懈地付出汗水，我相信你一定能够实现目标。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 对 他 的 作业 成绩 十分 满意 。",
        targetPinyin = "Lǎoshī duì tā de zuòyè chéngjì shífēn mǎnyì .",
        targetTranslation = "Guru sangat puas dengan hasil tugasnya.",
        correctAnswer = "Lǎoshī duì tā de zuòyè chéngjì shífēn mǎnyì .\\n老师 对 他 的 作业 成绩 十分 满意 。",
        options = listOf(
            "Lǎoshī duì tā de zuòyè chéngjì shífēn mǎnyì .\\n老师 对 他 的 作业 成绩 十分 满意 。",
            "Kǎoguān duì tā de xiànchǎng dábiàn géwài zànxǔ .\\n考官 对 她 的 现场 答辩 格外 赞许 。",
            "Jīnglǐ duì zǔ de yánfā bàogào jíqí rènkě .\\n经理 对 组 的 研发 报告 极其 认可 。"
        ),
        audioToSpeak = "老师对他的作业成绩十分满意。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (相信 -> percaya / yakin)
    Exercise(
        id = "u51_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相信",
        targetPinyin = "xiāngxìn",
        targetTranslation = "percaya",
        correctAnswer = "percaya",
        audioToSpeak = "相信",
        pictureOptions = listOf(
            PictureOption("u51_s3_p1_opt7_1", "percaya", "", R.drawable.ic_trophy_celebration, true),
            PictureOption("u51_s3_p1_opt7_2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u51_s3_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u51_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (percaya -> xiāngxìn)
    Exercise(
        id = "u51_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "percaya / meyakini",
        sentenceWithBlank = "相信 (________)",
        targetHanzi = "相信",
        targetPinyin = "xiāngxìn",
        correctAnswer = "xiangxin",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "相信"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kami yakin dan percaya esok lebih baik.)
    Exercise(
        id = "u51_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami yakin dan percaya bahwa hari esok akan semakin baik.",
        targetHanzi = "我们 坚信 并 相信 明天 会 更 好 。",
        targetPinyin = "Wǒmen jiānxìn bìng xiāngxìn míngtiān huì gèng hǎo .",
        wordChips = listOf("我们:Wǒmen", "坚信:jiānxìn", "并:bìng", "相信:xiāngxìn", "明天:míngtiān", "会:huì", "更:gèng", "好:hǎo", "。:."),
        correctAnswer = "我们,坚信,并,相信,明天,会,更,好,。",
        audioToSpeak = "我们坚信并相信明天会更好。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Puas & Yakin)
    Exercise(
        id = "u51_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s3_p1_m10_1", "满意", "mǎnyì", "puas hati"),
            MatchPairItem("u51_s3_p1_m10_2", "相信", "xiāngxìn", "meyakini"),
            MatchPairItem("u51_s3_p1_m3", "作业", "zuòyè", "pekerjaan rumah"),
            MatchPairItem("u51_s3_p1_m4", "明天", "míngtiān", "hari esok")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (奇怪 -> aneh janggal)
    Exercise(
        id = "u51_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奇怪",
        targetPinyin = "qíguài",
        targetTranslation = "aneh",
        correctAnswer = "aneh",
        audioToSpeak = "奇怪",
        pictureOptions = listOf(
            PictureOption("u51_s3_p2_opt1", "aneh", "", R.drawable.art_body_face, true),
            PictureOption("u51_s3_p2_opt2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u51_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Di luar pintu terdengar ketukan aneh.)
    Exercise(
        id = "u51_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di luar pintu mendadak berbunyi suara ketukan aneh.",
        targetHanzi = "门 外 突然 响起 了 奇怪 的 敲门声 。",
        targetPinyin = "Mén wài tūrán xiǎngqǐ le qíguài de qiāoménshēng .",
        wordChips = listOf("门:Mén", "外:wài", "突然:tūrán", "响起:xiǎngqǐ", "了:le", "奇怪:qíguài", "的:de", "敲门声:qiāoménshēng", "。:."),
        correctAnswer = "门,外,突然,响起,了,奇怪,的,敲门声,。",
        audioToSpeak = "屋子里明明没有人，门外却响起了奇怪的敲门声。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Aneh & Berpendapat)
    Exercise(
        id = "u51_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s3_p2_m1", "奇怪", "qíguài", "aneh / janggal"),
            MatchPairItem("u51_s3_p2_m2", "认为", "rènwéi", "berpendapat"),
            MatchPairItem("u51_s3_p2_m3_1", "专家", "zhuānjiā", "pakar ahli"),
            MatchPairItem("u51_s3_p2_m4", "敲门声", "qiāoménshēng", "ketukan pintu")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (aneh -> qíguài)
    Exercise(
        id = "u51_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aneh / janggal",
        sentenceWithBlank = "奇怪 (________)",
        targetHanzi = "奇怪",
        targetPinyin = "qíguài",
        correctAnswer = "qiguai",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "奇怪"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pakar sepakat berpendapat usulan ini amat efektif.",
        targetHanzi = "专家 一致 认为 这个 方案 非常 有效 。",
        targetPinyin = "Zhuānjiā yízhì rènwéi zhège fāng’àn fēicháng yǒuxiào .",
        wordChips = listOf("专家:Zhuānjiā", "一致:yízhì", "认为:rènwéi", "这个:zhège", "方案:fāng’àn", "非常:fēicháng", "有效:yǒuxiào", "。:."),
        correctAnswer = "专家,一致,认为,这个,方案,非常,有效,。",
        illustrationRes = 0,
        audioToSpeak = "大多数专家学者一致认为这项环保举措非常有必要。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 事情 听 起来 显得 有点 奇怪 。",
        targetPinyin = "Zhè jiàn shìqing tīng qǐlai xiǎnde yǒudiǎn qíguài .",
        targetTranslation = "Urusan ini terdengar agak janggal.",
        correctAnswer = "Zhè jiàn shìqing tīng qǐlai xiǎnde yǒudiǎn qíguài .\\n这 件 事情 听 起来 显得 有点 奇怪 。",
        options = listOf(
            "Zhè jiàn shìqing tīng qǐlai xiǎnde yǒudiǎn qíguài .\\n这 件 事情 听 起来 显得 有点 奇怪 。",
            "Nà duàn chuánwén jiǎng qǐlai gǎnjué lüèdài líqí .\\n那 段 传闻 讲 起来 感觉 略带 离奇 。",
            "Nà gè yí’àn chá qǐlai xiǎnde xiāngdāng qīqiāo .\\n那 个 疑案 查 起来 显得 相当 蹊跷 。"
        ),
        audioToSpeak = "这件事情听起来显得有点奇怪。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (认为 -> berpendapat)
    Exercise(
        id = "u51_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认为",
        targetPinyin = "rènwéi",
        targetTranslation = "berpendapat",
        correctAnswer = "berpendapat",
        audioToSpeak = "认为",
        pictureOptions = listOf(
            PictureOption("u51_s3_p2_opt7_1", "berpendapat", "", R.drawable.ic_edu_study, true),
            PictureOption("u51_s3_p2_opt7_2", "buku", "", R.drawable.ic_story_book_open, false),
            PictureOption("u51_s3_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u51_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (berpendapat -> rènwéi)
    Exercise(
        id = "u51_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berpendapat / menganggap",
        sentenceWithBlank = "认为 (________)",
        targetHanzi = "认为",
        targetPinyin = "rènwéi",
        correctAnswer = "renwei",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "认为"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Saya selalu berpendapat kesehatan paling berharga.)
    Exercise(
        id = "u51_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya senantiasa berpendapat kesehatan adalah yang paling berharga.",
        targetHanzi = "我 始终 认为 健康 是 最 宝贵 的 。",
        targetPinyin = "Wǒ shǐzhōng rènwéi jiànkāng shì zuì bǎoguì de .",
        wordChips = listOf("我:Wǒ", "始终:shǐzhōng", "认为:rènwéi", "健康:jiànkāng", "是:shì", "最:zuì", "宝贵:bǎoguì", "的:de", "。:."),
        correctAnswer = "我,始终,认为,健康,是,最,宝贵,的,。",
        audioToSpeak = "我始终认为健康是最宝贵的。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Aneh & Berpendapat)
    Exercise(
        id = "u51_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s3_p2_m10_1", "奇怪", "qíguài", "aneh"),
            MatchPairItem("u51_s3_p2_m10_2", "认为", "rènwéi", "berpendapat"),
            MatchPairItem("u51_s3_p2_m3", "方案", "fāng’àn", "rencana usulan"),
            MatchPairItem("u51_s3_p2_m4", "宝贵", "bǎoguì", "sangat berharga")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Daya Ingat, Kelupaan & Perubahan Tiba-tiba (认得, 记, 忘记, 突然)
# =========================================================================
k4_p1_q4 = make_keys("rende")
k4_p1_q8 = make_keys("ji")
k4_p2_q4 = make_keys("wangji")
k4_p2_q8 = make_keys("turan")

check_tokens("分别 多 年 ， 我 还 一眼 认得 他 。", "Fēnbié duō nián , wǒ hái yìyǎn rènde tā .")
check_tokens("老师 叮嘱 大家 牢牢 记 住 语法 。", "Lǎoshī dīngzhǔ dàjiā láoláo jì zhù yǔfǎ .")
check_tokens("你 还 认得 石碑 上 的 古代 文字 吗 ？", "Nǐ hái rènde shíbēi shang de gǔdài wénzì ma ?")
check_tokens("他 还 辨清 典籍 里 的 繁复 篆刻 么 ？", "Tā hái biànqīng diǎnjí lǐ de fánfù zhuànkè me ?")
check_tokens("谁 还 识记 卷宗 中 的 模糊 印章 呢 ？", "Shuí hái shíji juànzōng zhōng de móhu yìnzhāng ne ?")
check_tokens("我会 用心 记 下 父母 的 珍贵 教导 。", "Wǒhuì yòngxīn jì xià fùmǔ de zhēnguì jiàodǎo .")

check_tokens("出门 之前 ， 千万 别 忘记 带 钥匙 。", "Chūmén zhīqián , qiānwàn bié wàngjì dài yàoshi .")
check_tokens("晴朗 天空 突然 下 起 倾盆 大雨 。", "Qínglǎng tiānkōng tūrán xià qǐ qīngpén dàyǔ .")
check_tokens("永远 不要 忘记 那些 帮助 过 你 的 人 。", "Yǒngyuǎn búyào wàngjì nàxiē bāngzhù guò nǐ de rén .")
check_tokens("平生 切莫 遗忘 那些 提携 过 尔 的 师 。", "Píngshēng qièmò yíwàng nàxiē tíxié guò ěr de shī .")
check_tokens("此生 决勿 忘怀 那些 关照 过 侬 的 朋 。", "Cǐshēng juéwù wànghuái nàxiē guānzhào guò nóng de péng .")
check_tokens("屋里 的 电灯 突然 熄灭 变 黑 了 。", "Wūli de diàndēng tūrán xīmiè biàn hēi le .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (认得 -> mengenali rupa)
    Exercise(
        id = "u51_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认得",
        targetPinyin = "rènde",
        targetTranslation = "mengenali",
        correctAnswer = "mengenali",
        audioToSpeak = "认得",
        pictureOptions = listOf(
            PictureOption("u51_s4_p1_opt1", "mengenali", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u51_s4_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u51_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Terpisah bertahun-tahun saya masih kenal dia.)
    Exercise(
        id = "u51_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terpisah bertahun-tahun, saya masih langsung mengenali dia.",
        targetHanzi = "分别 多 年 ， 我 还 一眼 认得 他 。",
        targetPinyin = "Fēnbié duō nián , wǒ hái yìyǎn rènde tā .",
        wordChips = listOf("分别:Fēnbié", "多:duō", "年:nián", "，:,", "我:wǒ", "还:hái", "一眼:yìyǎn", "认得:rènde", "他:tā", "。:."),
        correctAnswer = "分别,多,年,，,我,还,一眼,认得,他,。",
        audioToSpeak = "虽然分别了二十年，我还是一眼就认得当年的同桌好友。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mengenali & Mengingat)
    Exercise(
        id = "u51_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s4_p1_m1", "认得", "rènde", "mengenali rupa"),
            MatchPairItem("u51_s4_p1_m2", "记", "jì", "mengingat / mencatat"),
            MatchPairItem("u51_s4_p1_m3", "语法", "yǔfǎ", "tata bahasa"),
            MatchPairItem("u51_s4_p1_m4", "教导", "jiàodǎo", "nasihat bimbingan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (mengenali -> rènde)
    Exercise(
        id = "u51_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenali",
        sentenceWithBlank = "认得 (________)",
        targetHanzi = "认得",
        targetPinyin = "rènde",
        correctAnswer = "rende",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "认得"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru berpesan pada semua agar ingat rumus tata bahasa.",
        targetHanzi = "老师 叮嘱 大家 牢牢 记 住 语法 。",
        targetPinyin = "Lǎoshī dīngzhǔ dàjiā láoláo jì zhù yǔfǎ .",
        wordChips = listOf("老师:Lǎoshī", "叮嘱:dīngzhǔ", "大家:dàjiā", "牢牢:láoláo", "记:jì", "住:zhù", "语法:yǔfǎ", "。:."),
        correctAnswer = "老师,叮嘱,大家,牢牢,记,住,语法,。",
        illustrationRes = 0,
        audioToSpeak = "老师提醒大家要把这几个核心的语法点牢牢记在脑海中。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 还 认得 石碑 上 的 古代 文字 吗 ？",
        targetPinyin = "Nǐ hái rènde shíbēi shang de gǔdài wénzì ma ?",
        targetTranslation = "Apakah kamu masih kenal aksara kuno di batu nisan?",
        correctAnswer = "Nǐ hái rènde shíbēi shang de gǔdài wénzì ma ?\\n你 还 认得 石碑 上 的 古代 文字 吗 ？",
        options = listOf(
            "Nǐ hái rènde shíbēi shang de gǔdài wénzì ma ?\\n你 还 认得 石碑 上 的 古代 文字 吗 ？",
            "Tā hái biànqīng diǎnjí lǐ de fánfù zhuànkè me ?\\n他 还 辨清 典籍 里 的 繁复 篆刻 么 ？",
            "Shuí hái shíji juànzōng zhōng de móhu yìnzhāng ne ?\\n谁 还 识记 卷宗 中 的 模糊 印章 呢 ？"
        ),
        audioToSpeak = "你还认得石碑上的古代文字吗？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (记 -> mengingat / mencatat)
    Exercise(
        id = "u51_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记",
        targetPinyin = "jì",
        targetTranslation = "mencatat",
        correctAnswer = "mencatat",
        audioToSpeak = "记",
        pictureOptions = listOf(
            PictureOption("u51_s4_p1_opt7_1", "mencatat", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u51_s4_p1_opt7_2", "kalender", "", R.drawable.ic_cal_date, false),
            PictureOption("u51_s4_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u51_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mengingat -> jì)
    Exercise(
        id = "u51_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengingat / mencatat",
        sentenceWithBlank = "记 (________)",
        targetHanzi = "记",
        targetPinyin = "jì",
        correctAnswer = "ji",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "记"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Saya akan ingat baik nasihat orang tua.)
    Exercise(
        id = "u51_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya akan mencamkan dengan sungguh nasihat orang tua.",
        targetHanzi = "我会 用心 记 下 父母 的 珍贵 教导 。",
        targetPinyin = "Wǒhuì yòngxīn jì xià fùmǔ de zhēnguì jiàodǎo .",
        wordChips = listOf("我会:Wǒhuì", "用心:yòngxīn", "记:jì", "下:xià", "父母:fùmǔ", "的:de", "珍贵:zhēnguì", "教导:jiàodǎo", "。:."),
        correctAnswer = "我会,用心,记,下,父母,的,珍贵,教导,。",
        audioToSpeak = "我会用心记下父母的珍贵教导。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mengenali & Mengingat)
    Exercise(
        id = "u51_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s4_p1_m10_1", "认得", "rènde", "mengenali"),
            MatchPairItem("u51_s4_p1_m10_2", "记", "jì", "mengingat"),
            MatchPairItem("u51_s4_p1_m3", "文字", "wénzì", "aksara"),
            MatchPairItem("u51_s4_p1_m4", "父母", "fùmǔ", "orang tua")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (突然 -> tiba-tiba mendadak)
    Exercise(
        id = "u51_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "突然",
        targetPinyin = "tūrán",
        targetTranslation = "tiba-tiba",
        correctAnswer = "tiba-tiba",
        audioToSpeak = "突然",
        pictureOptions = listOf(
            PictureOption("u51_s4_p2_opt1", "tiba-tiba", "", R.drawable.ic_weather_overcast_cloud, true),
            PictureOption("u51_s4_p2_opt2", "matahari", "", R.drawable.ic_sun_morning, false),
            PictureOption("u51_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Sebelum pergi jangan sampai lupa bawa kunci.)
    Exercise(
        id = "u51_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum bepergian keluar, jangan lupa membawa kunci.",
        targetHanzi = "出门 之前 ， 千万 别 忘记 带 钥匙 。",
        targetPinyin = "Chūmén zhīqián , qiānwàn bié wàngjì dài yàoshi .",
        wordChips = listOf("出门:Chūmén", "之前:zhīqián", "，:,", "千万:qiānwàn", "别:bié", "忘记:wàngjì", "带:dài", "钥匙:yàoshi", "。:."),
        correctAnswer = "出门,之前,，,千万,别,忘记,带,钥匙,。",
        audioToSpeak = "出门前千叮咛万嘱咐，千万别把随身钥匙和钱包忘记了。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lupa & Tiba-tiba)
    Exercise(
        id = "u51_s4_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s4_p2_m1", "忘记", "wàngjì", "lupa / melupakan"),
            MatchPairItem("u51_s4_p2_m2", "突然", "tūrán", "tiba-tiba / mendadak"),
            MatchPairItem("u51_s4_p2_m3_1", "钥匙", "yàoshi", "kunci"),
            MatchPairItem("u51_s4_p2_m4", "大雨", "dàyǔ", "hujan lebat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (lupa -> wàngjì)
    Exercise(
        id = "u51_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lupa / melupakan",
        sentenceWithBlank = "忘记 (________)",
        targetHanzi = "忘记",
        targetPinyin = "wàngjì",
        correctAnswer = "wangji",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "忘记"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Langit cerah tiba-tiba turun hujan lebat deras.",
        targetHanzi = "晴朗 天空 突然 下 起 倾盆 大雨 。",
        targetPinyin = "Qínglǎng tiānkōng tūrán xià qǐ qīngpén dàyǔ .",
        wordChips = listOf("晴朗:Qínglǎng", "天空:tiānkōng", "突然:tūrán", "下:xià", "起:qǐ", "倾盆:qīngpén", "大雨:dàyǔ", "。:."),
        correctAnswer = "晴朗,天空,突然,下,起,倾盆,大雨,。",
        illustrationRes = 0,
        audioToSpeak = "晴朗的天空中突然乌云密布，毫无预兆地下起了倾盆大雨。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "永远 不要 忘记 那些 帮助 过 你 的 人 。",
        targetPinyin = "Yǒngyuǎn búyào wàngjì nàxiē bāngzhù guò nǐ de rén .",
        targetTranslation = "Jangan pernah lupa orang yang membantumu.",
        correctAnswer = "Yǒngyuǎn búyào wàngjì nàxiē bāngzhù guò nǐ de rén .\\n永远 不要 忘记 那些 帮助 过 你 的 人 。",
        options = listOf(
            "Yǒngyuǎn búyào wàngjì nàxiē bāngzhù guò nǐ de rén .\\n永远 不要 忘记 那些 帮助 过 你 的 人 。",
            "Píngshēng qièmò yíwàng nàxiē tíxié guò ěr de shī .\\n平生 切莫 遗忘 那些 提携 过 尔 的 师 。",
            "Cǐshēng juéwù wànghuái nàxiē guānzhào guò nóng de péng .\\n此生 决勿 忘怀 那些 关照 过 侬 的 朋 。"
        ),
        audioToSpeak = "永远不要忘记那些帮助过你的人。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (忘记 -> lupa melupakan)
    Exercise(
        id = "u51_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忘记",
        targetPinyin = "wàngjì",
        targetTranslation = "lupa",
        correctAnswer = "lupa",
        audioToSpeak = "忘记",
        pictureOptions = listOf(
            PictureOption("u51_s4_p2_opt7_1", "lupa", "", R.drawable.art_body_face, true),
            PictureOption("u51_s4_p2_opt7_2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u51_s4_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u51_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (tiba-tiba -> tūrán)
    Exercise(
        id = "u51_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiba-tiba / mendadak",
        sentenceWithBlank = "突然 (________)",
        targetHanzi = "突然",
        targetPinyin = "tūrán",
        correctAnswer = "turan",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "突然"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Lampu padam mendadak kamar jadi gelap.)
    Exercise(
        id = "u51_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lampu di kamar mendadak padam dan berubah gelap.",
        targetHanzi = "屋里 的 电灯 突然 熄灭 变 黑 了 。",
        targetPinyin = "Wūli de diàndēng tūrán xīmiè biàn hēi le .",
        wordChips = listOf("屋里:Wūli", "的:de", "电灯:diàndēng", "突然:tūrán", "熄灭:xīmiè", "变:biàn", "黑:hēi", "了:le", "。:."),
        correctAnswer = "屋里,的,电灯,突然,熄灭,变,黑,了,。",
        audioToSpeak = "屋里的电灯突然熄灭变黑了。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lupa & Tiba-tiba)
    Exercise(
        id = "u51_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s4_p2_m10_1", "忘记", "wàngjì", "melupakan"),
            MatchPairItem("u51_s4_p2_m10_2", "突然", "tūrán", "mendadak"),
            MatchPairItem("u51_s4_p2_m3", "倾盆", "qīngpén", "sangat lebat"),
            MatchPairItem("u51_s4_p2_m4", "电灯", "diàndēng", "lampu listrik")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Kerelaan Sikap, Kesulitan & Evaluasi Bab 51 (愿意, 难, 好多, 以外)
# =========================================================================
k5_p1_q4 = make_keys("yuanyi")
k5_p1_q8 = make_keys("nan")
k5_p2_q4 = make_keys("haoduo")
k5_p2_q8 = make_keys("yiwai")

check_tokens("遇到 别人 困难 ， 我们 都 愿意 帮助 。", "Yùdào biérén kùnnan , wǒmen dōu yuànyì bāngzhù .")
check_tokens("世上 没 克服 不 了 的 难关 。", "Shìshàng méi kèfú bù liǎo de nánguān .")
check_tokens("你 愿意 和 我们 一起 去 参加 考察 吗 ？", "Nǐ yuànyì hé wǒmen yìqǐ qù cānjiā kǎochá ma ?")
check_tokens("他 乐意 同 团队 一道 往 开展 调研 么 ？", "Tā lèyì tóng tuánduì yídào wǎng kāizhǎn diàoyán me ?")
check_tokens("您 欣然 与 师友 共同 赴 推进 研讨 呢 ？", "Nín xīnrán yǔ shīyǒu gòngtóng fù tuījìn yántǎo ne ?")
check_tokens("这 道 数学 题目 挺 难 却 很有趣 。", "Zhè dào shùxué tímù tǐng nán què hěnyǒuqù .")

check_tokens("书店 里 聚集 了 前来 买书 的 好多 读者 。", "Shūdiàn lǐ jùjí le qiánlái mǎishū de hǎoduō dúzhě .")
check_tokens("除了 周日 闭馆 以外 ， 展馆 每天 开放 。", "Chúle zhōurì bìguǎn yǐwài , zhǎnguǎn měitiān kāifàng .")
check_tokens("春天 公园 里 迎来 了 好多 踏青 游人 。", "Chūntiān gōngyuán lǐ yínglái le hǎoduō tàqīng yóurén .")
check_tokens("秋季 郊野 处 汇集 了 众多 赏景 游客 。", "Qiūjì jiāoyě chù huìjí le zhòngduō shǎngjǐng yóukè .")
check_tokens("盛夏 湖畔 边 吸引 了 海量 避暑 来宾 。", "Shèngxià húpàn biān xīyǐn le hǎiliàng bìshǔ láibīn .")
check_tokens("除了 学习 以外 ， 他 还 有 很多 爱好 。", "Chúle xuéxí yǐwài , tā hái yǒu hěnduō àihào .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (愿意 -> bersedia / rela)
    Exercise(
        id = "u51_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愿意",
        targetPinyin = "yuànyì",
        targetTranslation = "bersedia",
        correctAnswer = "bersedia",
        audioToSpeak = "愿意",
        pictureOptions = listOf(
            PictureOption("u51_s5_p1_opt1", "bersedia", "", R.drawable.art_rel_care, true),
            PictureOption("u51_s5_p1_opt2", "sedih", "", R.drawable.art_body_face, false),
            PictureOption("u51_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Orang lain susah kami bersedia bantu.)
    Exercise(
        id = "u51_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melihat orang lain susah, kami semua bersedia membantu.",
        targetHanzi = "遇到 别人 困难 ， 我们 都 愿意 帮助 。",
        targetPinyin = "Yùdào biérén kùnnan , wǒmen dōu yuànyì bāngzhù .",
        wordChips = listOf("遇到:Yùdào", "别人:biérén", "困难:kùnnan", "，:,", "我们:wǒmen", "都:dōu", "愿意:yuànyì", "帮助:bāngzhù", "。:."),
        correctAnswer = "遇到,别人,困难,，,我们,都,愿意,帮助,。",
        audioToSpeak = "遇到身处逆境需要帮助的人，大家都十分愿意伸出援手。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bersedia & Sulit)
    Exercise(
        id = "u51_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s5_p1_m1", "愿意", "yuànyì", "bersedia / rela"),
            MatchPairItem("u51_s5_p1_m2", "难", "nán", "sulit / sukar"),
            MatchPairItem("u51_s5_p1_m3", "克服", "kèfú", "menaklukkan"),
            MatchPairItem("u51_s5_p1_m4", "难关", "nánguān", "rintangan berat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (bersedia -> yuànyì)
    Exercise(
        id = "u51_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersedia / rela",
        sentenceWithBlank = "愿意 (________)",
        targetHanzi = "愿意",
        targetPinyin = "yuànyì",
        correctAnswer = "yuanyi",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "愿意"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dunia tak ada rintangan yang tak bisa ditaklukkan.",
        targetHanzi = "世上 没 克服 不 了 的 难关 。",
        targetPinyin = "Shìshàng méi kèfú bù liǎo de nánguān .",
        wordChips = listOf("世上:Shìshàng", "没:méi", "克服:kèfú", "不:bù", "了:liǎo", "的:de", "难关:nánguān", "。:."),
        correctAnswer = "世上,没,克服,不,了,的,难关,。",
        illustrationRes = 0,
        audioToSpeak = "世界上没有任何克服不了的难关，只怕有心人。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 愿意 和 我们 一起 去 参加 考察 吗 ？",
        targetPinyin = "Nǐ yuànyì hé wǒmen yìqǐ qù cānjiā kǎochá ma ?",
        targetTranslation = "Apakah kamu mau ikut kami survei lapangan?",
        correctAnswer = "Nǐ yuànyì hé wǒmen yìqǐ qù cānjiā kǎochá ma ?\\n你 愿意 和 我们 一起 去 参加 考察 吗 ？",
        options = listOf(
            "Nǐ yuànyì hé wǒmen yìqǐ qù cānjiā kǎochá ma ?\\n你 愿意 和 我们 一起 去 参加 考察 吗 ？",
            "Tā lèyì tóng tuánduì yídào wǎng kāizhǎn diàoyán me ?\\n他 乐意 同 团队 一道 往 开展 调研 么 ？",
            "Nín xīnrán yǔ shīyǒu gòngtóng fù tuījìn yántǎo ne ?\\n您 欣然 与 师友 共同 赴 推进 研讨 呢 ？"
        ),
        audioToSpeak = "你愿意和我们一起去参加考察吗？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (难 -> sulit sukar)
    Exercise(
        id = "u51_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难",
        targetPinyin = "nán",
        targetTranslation = "sulit",
        correctAnswer = "sulit",
        audioToSpeak = "难",
        pictureOptions = listOf(
            PictureOption("u51_s5_p1_opt7_1", "sulit", "", R.drawable.ic_edu_study, true),
            PictureOption("u51_s5_p1_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u51_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u51_s5_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (sulit -> nán)
    Exercise(
        id = "u51_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sulit / sukar",
        sentenceWithBlank = "难 (________)",
        targetHanzi = "难",
        targetPinyin = "nán",
        correctAnswer = "nan",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "难"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Soal matematika ini cukup sulit tapi seru.)
    Exercise(
        id = "u51_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Soal matematika ini lumayan sulit tapi amat menarik.",
        targetHanzi = "这 道 数学 题目 挺 难 却 很有趣 。",
        targetPinyin = "Zhè dào shùxué tímù tǐng nán què hěnyǒuqù .",
        wordChips = listOf("这:Zhè", "道:dào", "数学:shùxué", "题目:tímù", "挺:tǐng", "难:nán", "却:què", "很有趣:hěnyǒuqù", "。:."),
        correctAnswer = "这,道,数学,题目,挺,难,却,很有趣,。",
        audioToSpeak = "这道数学题目挺难却很有趣。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Rela & Sulit)
    Exercise(
        id = "u51_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s5_p1_m10_1", "愿意", "yuànyì", "rela mau"),
            MatchPairItem("u51_s5_p1_m10_2", "难", "nán", "sulit sukar"),
            MatchPairItem("u51_s5_p1_m3", "题目", "tímù", "soal materi"),
            MatchPairItem("u51_s5_p1_m4", "帮助", "bāngzhù", "membantu")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (好多 -> sangat banyak)
    Exercise(
        id = "u51_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好多",
        targetPinyin = "hǎoduō",
        targetTranslation = "banyak",
        correctAnswer = "banyak",
        audioToSpeak = "好多",
        pictureOptions = listOf(
            PictureOption("u51_s5_p2_opt1", "banyak", "", R.drawable.ic_story_book_open, true),
            PictureOption("u51_s5_p2_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u51_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Di toko buku kumpul sangat banyak pembeli.)
    Exercise(
        id = "u51_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam toko buku berkumpul banyak pembaca beli buku.",
        targetHanzi = "书店 里 聚集 了 前来 买书 的 好多 读者 。",
        targetPinyin = "Shūdiàn lǐ jùjí le qiánlái mǎishū de hǎoduō dúzhě .",
        wordChips = listOf("书店:Shūdiàn", "里:lǐ", "聚集:jùjí", "了:le", "前来:qiánlái", "买书:mǎishū", "的:de", "好多:hǎoduō", "读者:dúzhě", "。:."),
        correctAnswer = "书店,里,聚集,了,前来,买书,的,好多,读者,。",
        audioToSpeak = "图书节期间，新华书店里聚满了前来买书的好多读者。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Banyak & Selain)
    Exercise(
        id = "u51_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s5_p2_m1", "好多", "hǎoduō", "sangat banyak"),
            MatchPairItem("u51_s5_p2_m2", "以外", "yǐwài", "selain / di luar"),
            MatchPairItem("u51_s5_p2_m3_1", "闭馆", "bìguǎn", "tutup galeri"),
            MatchPairItem("u51_s5_p2_m4", "读者", "dúzhě", "pembaca buku")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (banyak -> hǎoduō)
    Exercise(
        id = "u51_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat banyak / berlimpah",
        sentenceWithBlank = "好多 (________)",
        targetHanzi = "好多",
        targetPinyin = "hǎoduō",
        correctAnswer = "haoduo",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "好多"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selain hari Minggu tutup, gedung pameran buka tiap hari.",
        targetHanzi = "除了 周日 闭馆 以外 ， 展馆 每天 开放 。",
        targetPinyin = "Chúle zhōurì bìguǎn yǐwài , zhǎnguǎn měitiān kāifàng .",
        wordChips = listOf("除了:Chúle", "周日:zhōurì", "闭馆:bìguǎn", "以外:yǐwài", "，:,", "展馆:zhǎnguǎn", "每天:měitiān", "开放:kāifàng", "。:."),
        correctAnswer = "除了,周日,闭馆,以外,，,展馆,每天,开放,。",
        illustrationRes = 0,
        audioToSpeak = "除了星期日闭馆休息以外，市博物馆每天正常对外开放。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 公园 里 迎来 了 好多 踏青 游人 。",
        targetPinyin = "Chūntiān gōngyuán lǐ yínglái le hǎoduō tàqīng yóurén .",
        targetTranslation = "Musim semi taman menyambut banyak pelancong.",
        correctAnswer = "Chūntiān gōngyuán lǐ yínglái le hǎoduō tàqīng yóurén .\\n春天 公园 里 迎来 了 好多 踏青 游人 。",
        options = listOf(
            "Chūntiān gōngyuán lǐ yínglái le hǎoduō tàqīng yóurén .\\n春天 公园 里 迎来 了 好多 踏青 游人 。",
            "Qiūjì jiāoyě chù huìjí le zhòngduō shǎngjǐng yóukè .\\n秋季 郊野 处 汇集 了 众多 赏景 游客 。",
            "Shèngxià húpàn biān xīyǐn le hǎiliàng bìshǔ láibīn .\\n盛夏 湖畔 边 吸引 了 海量 避暑 来宾 。"
        ),
        audioToSpeak = "春天公园里迎来了好多踏青游人。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (以外 -> selain / batas luar)
    Exercise(
        id = "u51_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以外",
        targetPinyin = "yǐwài",
        targetTranslation = "selain",
        correctAnswer = "selain",
        audioToSpeak = "以外",
        pictureOptions = listOf(
            PictureOption("u51_s5_p2_opt7_1", "selain", "", R.drawable.ic_work_office_building, true),
            PictureOption("u51_s5_p2_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u51_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u51_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (selain -> yǐwài)
    Exercise(
        id = "u51_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selain / di luar batas",
        sentenceWithBlank = "以外 (________)",
        targetHanzi = "以外",
        targetPinyin = "yǐwài",
        correctAnswer = "yiwai",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "以外"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Selain belajar dia juga punya banyak hobi.)
    Exercise(
        id = "u51_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selain belajar, dia masih punya amat banyak hobi.",
        targetHanzi = "除了 学习 以外 ， 他 还 有 很多 爱好 。",
        targetPinyin = "Chúle xuéxí yǐwài , tā hái yǒu hěnduō àihào .",
        wordChips = listOf("除了:Chúle", "学习:xuéxí", "以外:yǐwài", "，:,", "他:tā", "还:hái", "有:yǒu", "很多:hěnduō", "爱好:àihào", "。:."),
        correctAnswer = "除了,学习,以外,，,他,还,有,很多,爱好,。",
        audioToSpeak = "除了学习以外，他还有很多爱好。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Emosi Batin Bab 51)
    Exercise(
        id = "u51_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s5_p2_m10_1", "开心", "kāixīn", "bahagia"),
            MatchPairItem("u51_s5_p2_m10_2", "害怕", "hàipà", "waswas takut"),
            MatchPairItem("u51_s5_p2_m3", "好多", "hǎoduō", "banyak melimpah"),
            MatchPairItem("u51_s5_p2_m4", "以外", "yǐwài", "selain itu")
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
    file_path = os.path.join(base_dir, f"Bab51Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab51Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab51Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 51 Stage 1 to 5 data files generated successfully!")
