#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 64 Kotlin Data Files (Stage 1 to Stage 5)
BAB 64: Keterampilan, Bakat & Pertumbuhan Diri (技能提升、才华培养与成长)
Follows docs/EXERCISE_CONTRACT.md strictly (Rules 1-16):
- Rule 8: Zero duplicate iconRes within one PICTURE_CHOICE exercise
- Rule 10: Listening exercises ("Apa yang Anda dengar?") must have illustrationRes = 0
- Rule 13 & 14: Zero emoji (""), zero generic placeholders, 100% 2D cartoon art_*.webp assets
- Rule 15: Zero competitor/reference naming
- Rule 16: Strict 1:1 Hanzi-Pinyin token symmetry & clean wordChips (no stray punctuation chips)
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


def check_tokens(h, p, is_builder=False):
    h_tokens = [t for t in h.split() if t.strip()]
    p_tokens = [t for t in p.split() if t.strip()]
    assert len(h_tokens) == len(p_tokens), f"Token mismatch: '{h}' ({len(h_tokens)}) vs '{p}' ({len(p_tokens)})"
    if is_builder:
        stray = {"，", "。", "？", "！", ",", ".", "?", "!"}
        for t in h_tokens:
            assert t not in stray, f"Rule 16 violation: stray punctuation chip '{t}' in '{h}'"


def make_sentence_builder(ex_id, title, translation, hanzi, pinyin, audio, is_listening=False):
    check_tokens(hanzi, pinyin, is_builder=True)
    h_tokens = [t for t in hanzi.split() if t.strip()]
    p_tokens = [t for t in pinyin.split() if t.strip()]
    chips = ", ".join(f'"{h}:{p}"' for h, p in zip(h_tokens, p_tokens))
    correct = ",".join(h_tokens)
    illus_line = "\n        illustrationRes = 0," if is_listening else ""
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "{title}",
        targetTranslation = "{translation}",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        wordChips = listOf({chips}),
        correctAnswer = "{correct}",{illus_line}
        audioToSpeak = "{audio}"
    )"""


def make_sentence_choice(ex_id, translation, hanzi, pinyin, dist1_h, dist1_p, dist2_h, dist2_p, audio):
    check_tokens(hanzi, pinyin)
    check_tokens(dist1_h, dist1_p)
    check_tokens(dist2_h, dist2_p)
    correct_opt = f"{pinyin}\\n{hanzi}"
    opt2 = f"{dist1_p}\\n{dist1_h}"
    opt3 = f"{dist2_p}\\n{dist2_h}"
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        targetTranslation = "{translation}",
        correctAnswer = "{correct_opt}",
        options = listOf(
            "{correct_opt}",
            "{opt2}",
            "{opt3}"
        ),
        audioToSpeak = "{audio}"
    )"""


def make_picture_choice(ex_id, hanzi, pinyin, translation, opt_prefix, options):
    drawables = [d for _, d, _ in options]
    assert len(drawables) == len(set(drawables)), f"Rule 8 violation in {ex_id}: {drawables}"
    opts_str = ",\n".join(
        f'            PictureOption("{opt_prefix}_{i+1}", "{label}", "", R.drawable.{drawable}, {"true" if is_corr else "false"})'
        for i, (label, drawable, is_corr) in enumerate(options)
    )
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        targetTranslation = "{translation}",
        correctAnswer = "{translation}",
        audioToSpeak = "{hanzi}",
        pictureOptions = listOf(
{opts_str}
        )
    )"""


def make_pinyin_keyboard(ex_id, hanzi, pinyin, translation, correct_ans):
    keys = make_keys(correct_ans)
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "{translation}",
        sentenceWithBlank = "{hanzi} (________)",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        correctAnswer = "{correct_ans}",
        keyboardKeys = {keys},
        audioToSpeak = "{hanzi}"
    )"""


def make_match_pairs(ex_id, pair_prefix, pairs):
    pairs_str = ",\n".join(
        f'            MatchPairItem("{pair_prefix}_{i+1}", "{h}", "{p}", "{t}")'
        for i, (h, p, t) in enumerate(pairs)
    )
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
{pairs_str}
        )
    )"""


stages = {}

# =========================================================================
# STAGE 1: Fondasi Kosakata Inti Bab 64 (成功, 成为, 发送, 功夫)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u64_s1_p1_q1", "成功", "chénggōng", "berhasil / sukses", "u64_s1_p1_opt1",
            [
                ("berhasil / sukses", "art_trophy_celebration", True),
                ("hujan", "art_weather_rain", False),
                ("kursi", "art_fam_chair", False),
                ("roti", "art_food_bread", False),
            ]
        ),
        make_sentence_builder(
            "u64_s1_p1_q2", "Susun kalimat berikut",
            "Hanya dengan terus berusaha baru bisa meraih kesuksesan.",
            "只有 不断 努力 才 能够 取得 成功",
            "Zhǐyǒu búduàn nǔlì cái nénggòu qǔdé chénggōng",
            "只有不断努力，才能够取得成功。"
        ),
        make_match_pairs(
            "u64_s1_p1_q3", "u64_s1_p1_m3",
            [
                ("成功", "chénggōng", "berhasil / sukses"),
                ("成为", "chéngwéi", "menjadi"),
                ("努力", "nǔlì", "berusaha keras"),
                ("医生", "yīshēng", "dokter"),
            ]
        ),
        make_pinyin_keyboard("u64_s1_p1_q4", "成功", "chénggōng", "berhasil / sukses", "chenggong"),
        make_sentence_builder(
            "u64_s1_p1_q5", "Apa yang Anda dengar?",
            "Setelah lulus dia menjadi seorang dokter yang unggul.",
            "毕业 以后 他 成为 了 一名 优秀 医生",
            "Bìyè yǐhòu tā chéngwéi le yìmíng yōuxiù yīshēng",
            "毕业以后他成为了一名优秀医生。",
            is_listening=True
        ),
        make_sentence_choice(
            "u64_s1_p1_q6",
            "Eksperimen tim peneliti akhirnya berhasil dengan lancar.",
            "研究 小组 的 实验 终于 顺利 成功 了 。",
            "Yánjiū xiǎozǔ de shíyàn zhōngyú shùnlì chénggōng le .",
            "研究 小组 的 成员 终于 回到 宿舍 了 。",
            "Yánjiū xiǎozǔ de chéngyuán zhōngyú huídào sùshè le .",
            "研究 小组 的 同学 终于 买到 车票 了 。",
            "Yánjiū xiǎozǔ de tóngxué zhōngyú mǎidào chēpiào le .",
            "研究小组的实验终于顺利成功了。"
        ),
        make_picture_choice(
            "u64_s1_p1_q7", "成为", "chéngwéi", "menjadi", "u64_s1_p1_opt7",
            [
                ("menjadi", "art_person_dokter", True),
                ("sepatu", "art_cloth_shoes", False),
                ("kereta", "art_trans_train", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u64_s1_p1_q8", "成为", "chéngwéi", "menjadi", "chengwei"),
        make_sentence_builder(
            "u64_s1_p1_q9", "Susun kalimat berikut",
            "Membaca sudah menjadi bagian tak terpisahkan dari hidupnya.",
            "阅读 已经 成为 他 生活 中 重要 部分",
            "Yuèdú yǐjīng chéngwéi tā shēnghuó zhōng zhòngyào bùfen",
            "阅读已经成为他生活中重要部分。"
        ),
        make_match_pairs(
            "u64_s1_p1_q10", "u64_s1_p1_m10",
            [
                ("成功", "chénggōng", "berhasil / sukses"),
                ("成为", "chéngwéi", "menjadi"),
                ("实验", "shíyàn", "eksperimen"),
                ("毕业", "bìyè", "lulus kuliah"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u64_s1_p2_q1", "发送", "fāsòng", "mengirim", "u64_s1_p2_opt1",
            [
                ("mengirim", "art_work_office", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u64_s1_p2_q2", "Susun kalimat berikut",
            "Saya sudah mengirim berkas laporan ke email guru.",
            "我 已经 把 报告 文件 发送 给 老师 了",
            "Wǒ yǐjīng bǎ bàogào wénjiàn fāsòng gěi lǎoshī le",
            "我已经把报告文件发送给老师了。"
        ),
        make_match_pairs(
            "u64_s1_p2_q3", "u64_s1_p2_m3",
            [
                ("发送", "fāsòng", "mengirim"),
                ("功夫", "gōngfu", "kungfu / keterampilan"),
                ("文件", "wénjiàn", "berkas / dokumen"),
                ("练习", "liànxí", "berlatih"),
            ]
        ),
        make_pinyin_keyboard("u64_s1_p2_q4", "发送", "fāsòng", "mengirim", "fasong"),
        make_sentence_builder(
            "u64_s1_p2_q5", "Apa yang Anda dengar?",
            "Dia sangat menggemari kungfu tradisional Tiongkok dan rajin berlatih.",
            "他 非常 喜爱 中国 功夫 并且 刻苦 练习",
            "Tā fēicháng xǐ'ài Zhōngguó gōngfu bìngqiě kèkǔ liànxí",
            "他非常喜爱中国功夫并且刻苦练习。",
            is_listening=True
        ),
        make_sentence_choice(
            "u64_s1_p2_q6",
            "Keterampilan memasak koki ini sungguh luar biasa.",
            "这位 厨师 的 做菜 功夫 真是 了不起 。",
            "Zhèwèi chúshī de zuòcài gōngfu zhēnshì liǎobùqǐ .",
            "这位 司机 的 开车 路线 真是 太远了 。",
            "Zhèwèi sījī de kāichē lùxiàn zhēnshì tàiyuǎnle .",
            "这位 旅客 的 行李 重量 真是 太重了 。",
            "Zhèwèi lǚkè de xíngli zhòngliàng zhēnshì tàizhòngle .",
            "这位厨师的做菜功夫真是了不起。"
        ),
        make_picture_choice(
            "u64_s1_p2_q7", "功夫", "gōngfu", "kungfu / keterampilan", "u64_s1_p2_opt7",
            [
                ("kungfu / keterampilan", "art_sport_running", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamar", "art_fam_room", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_pinyin_keyboard("u64_s1_p2_q8", "功夫", "gōngfu", "kungfu / keterampilan", "gongfu"),
        make_sentence_builder(
            "u64_s1_p2_q9", "Susun kalimat berikut",
            "Harap kirim pesan singkat setelah tiba di bandara.",
            "到达 机场 后 请 给 我 发送 短信",
            "Dàodá jīchǎng hòu qǐng gěi wǒ fāsòng duǎnxìn",
            "到达机场后请给我发送短信。"
        ),
        make_match_pairs(
            "u64_s1_p2_q10", "u64_s1_p2_m10",
            [
                ("成功", "chénggōng", "berhasil / sukses"),
                ("成为", "chéngwéi", "menjadi"),
                ("发送", "fāsòng", "mengirim"),
                ("功夫", "gōngfu", "kungfu / keterampilan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 64 (家乡, 理想, 梦, 梦想)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u64_s2_p1_q1", "家乡", "jiāxiāng", "kampung halaman", "u64_s2_p1_opt1",
            [
                ("kampung halaman", "art_fam_home", True),
                ("buku", "art_edu_book_chinese", False),
                ("mobil", "art_trans_car", False),
                ("dingin", "art_weather_cold", False),
            ]
        ),
        make_sentence_builder(
            "u64_s2_p1_q2", "Susun kalimat berikut",
            "Pemandangan musim semi di kampung halaman saya indah sekali.",
            "我 家乡 春天 的 风景 美丽 极了",
            "Wǒ jiāxiāng chūntiān de fēngjǐng měilì jíle",
            "我家乡春天的风景美丽极了。"
        ),
        make_match_pairs(
            "u64_s2_p1_q3", "u64_s2_p1_m3",
            [
                ("家乡", "jiāxiāng", "kampung halaman"),
                ("理想", "lǐxiǎng", "cita-cita / ideal"),
                ("风景", "fēngjǐng", "pemandangan"),
                ("变化", "biànhuà", "perubahan"),
            ]
        ),
        make_pinyin_keyboard("u64_s2_p1_q4", "家乡", "jiāxiāng", "kampung halaman", "jiaxiang"),
        make_sentence_builder(
            "u64_s2_p1_q5", "Apa yang Anda dengar?",
            "Setiap anak muda hendaknya memiliki cita-cita luhur sendiri.",
            "每个 年轻人 都 应该 有 自己 的 理想",
            "Měige niánqīngrén dōu yīnggāi yǒu zìjǐ de lǐxiǎng",
            "每个年轻人都应该有自己的理想。",
            is_listening=True
        ),
        make_sentence_choice(
            "u64_s2_p1_q6",
            "Dia menemukan pekerjaan yang sangat ideal setelah lulus.",
            "毕业 后 她 找到 了 一份 非常 理想 的 工作 。",
            "Bìyè hòu tā zhǎodào le yífèn fēicháng lǐxiǎng de gōngzuò .",
            "放假 后 她 购买 了 一件 非常 暖和 的 外套 。",
            "Fàngjià hòu tā gòumǎi le yíjiàn fēicháng nuǎnhuo de wàitào .",
            "下课 后 她 借到 了 一本 非常 有趣 的 小说 。",
            "Xiàkè hòu tā jièdào le yìběn fēicháng yǒuqù de xiǎoshuō .",
            "毕业后她找到了一份非常理想的工作。"
        ),
        make_picture_choice(
            "u64_s2_p1_q7", "理想", "lǐxiǎng", "cita-cita / ideal", "u64_s2_p1_opt7",
            [
                ("cita-cita / ideal", "art_edu_study", True),
                ("makan", "art_action_eat", False),
                ("tas", "art_cloth_bag", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_pinyin_keyboard("u64_s2_p1_q8", "理想", "lǐxiǎng", "cita-cita / ideal", "lixiang"),
        make_sentence_builder(
            "u64_s2_p1_q9", "Susun kalimat berikut",
            "Beberapa tahun terakhir kampung halaman berkembang sangat pesat.",
            "近 几年 我 家乡 的 变化 非常 大",
            "Jìn jǐnián wǒ jiāxiāng de biànhuà fēicháng dà",
            "近几年我家乡的变化非常大。"
        ),
        make_match_pairs(
            "u64_s2_p1_q10", "u64_s2_p1_m10",
            [
                ("家乡", "jiāxiāng", "kampung halaman"),
                ("理想", "lǐxiǎng", "cita-cita / ideal"),
                ("年轻", "niánqīng", "muda"),
                ("工作", "gōngzuò", "pekerjaan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u64_s2_p2_q1", "梦", "mèng", "mimpi", "u64_s2_p2_opt1",
            [
                ("mimpi", "art_action_sleep", True),
                ("sekolah", "art_edu_school", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kemeja", "art_cloth_shirt", False),
            ]
        ),
        make_sentence_builder(
            "u64_s2_p2_q2", "Susun kalimat berikut",
            "Semalam saya bermimpi sebuah mimpi yang sangat indah.",
            "昨晚 我 做 了 一个 非常 美好 的 梦",
            "Zuówǎn wǒ zuò le yíge fēicháng měihǎo de mèng",
            "昨晚我做了一个非常美好的梦。"
        ),
        make_match_pairs(
            "u64_s2_p2_q3", "u64_s2_p2_m3",
            [
                ("梦", "mèng", "mimpi"),
                ("梦想", "mèngxiǎng", "impian / bermimpi"),
                ("实现", "shíxiàn", "mewujudkan"),
                ("坚持", "jiānchí", "bertahan / konsisten"),
            ]
        ),
        make_pinyin_keyboard("u64_s2_p2_q4", "梦", "mèng", "mimpi", "meng"),
        make_sentence_builder(
            "u64_s2_p2_q5", "Apa yang Anda dengar?",
            "Asalkan kita terus berjuang pasti bisa mewujudkan impian.",
            "只要 我们 坚持 下去 就 一定 能 实现 梦想",
            "Zhǐyào wǒmen jiānchí xiàqù jiù yídìng néng shíxiàn mèngxiǎng",
            "只要我们坚持下去，就一定能实现梦想。",
            is_listening=True
        ),
        make_sentence_choice(
            "u64_s2_p2_q6",
            "Impian terbesarnya adalah berkeliling belajar ke seluruh dunia.",
            "她 最大 的 梦想 就是 去 世界各地 留学 交流 。",
            "Tā zuìdà de mèngxiǎng jiùshì qù shìjiègèdì liúxué jiāoliú .",
            "她 最大 的 爱好 就是 在 周末 烘焙 香甜 面包 。",
            "Tā zuìdà de àihào jiùshì zài zhōumò hōngbèi xiāngtián miànbāo .",
            "她 最大 的 快乐 就是 每天 傍晚 陪伴 家人 散步 。",
            "Tā zuìdà de kuàilè jiùshì měitiān bàngwǎn péibàn jiārén sànbù .",
            "她最大的梦想就是去世界各地留学交流。"
        ),
        make_picture_choice(
            "u64_s2_p2_q7", "梦想", "mèngxiǎng", "impian", "u64_s2_p2_opt7",
            [
                ("impian", "art_hobby_painting", True),
                ("air", "art_food_water", False),
                ("rok", "art_cloth_skirt", False),
                ("panas", "art_weather_hot", False),
            ]
        ),
        make_pinyin_keyboard("u64_s2_p2_q8", "梦想", "mèngxiǎng", "impian / bermimpi", "mengxiang"),
        make_sentence_builder(
            "u64_s2_p2_q9", "Susun kalimat berikut",
            "Jangan pernah menyerah pada impian indah di hatimu.",
            "千万 不要 放弃 心中 美好 的 梦想",
            "Qiānwàn búyào fàngqì xīnzhōng měihǎo de mèngxiǎng",
            "千万不要放弃心中美好的梦想。"
        ),
        make_match_pairs(
            "u64_s2_p2_q10", "u64_s2_p2_m10",
            [
                ("家乡", "jiāxiāng", "kampung halaman"),
                ("理想", "lǐxiǎng", "cita-cita / ideal"),
                ("梦", "mèng", "mimpi"),
                ("梦想", "mèngxiǎng", "impian"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 64 (目标, 能够, 能力, 巧)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u64_s3_p1_q1", "目标", "mùbiāo", "target / sasaran", "u64_s3_p1_opt1",
            [
                ("target / sasaran", "art_trophy_celebration", True),
                ("mandi", "art_clean_bath", False),
                ("gelas", "art_food_cup", False),
                ("mantel", "art_cloth_coat", False),
            ]
        ),
        make_sentence_builder(
            "u64_s3_p1_q2", "Susun kalimat berikut",
            "Menetapkan target belajar yang jelas membuat langkah lebih terarah.",
            "定好 明确 的 学习 目标 让 行动 更 有 方向",
            "Dìnghǎo míngquè de xuéxí mùbiāo ràng xíngdòng gèng yǒu fāngxiàng",
            "定好明确的学习目标让行动更有方向。"
        ),
        make_match_pairs(
            "u64_s3_p1_q3", "u64_s3_p1_m3",
            [
                ("目标", "mùbiāo", "target / sasaran"),
                ("能够", "nénggòu", "mampu / dapat"),
                ("明确", "míngquè", "jelas / tegas"),
                ("独立", "dúlì", "mandiri"),
            ]
        ),
        make_pinyin_keyboard("u64_s3_p1_q4", "目标", "mùbiāo", "target / sasaran", "mubiao"),
        make_sentence_builder(
            "u64_s3_p1_q5", "Apa yang Anda dengar?",
            "Saya percaya kamu mampu menyelesaikan tugas sulit ini.",
            "我 相信 你 能够 独立 完成 这项 困难 任务",
            "Wǒ xiāngxìn nǐ nénggòu dúlì wánchéng zhèxiàng kùnnan rènwu",
            "我相信你能够独立完成这项困难任务。",
            is_listening=True
        ),
        make_sentence_choice(
            "u64_s3_p1_q6",
            "Target kami tahun ini adalah lulus ujian HSK 4.",
            "我们 今年 的 目标 是 顺利 通过 四级 考试 。",
            "Wǒmen jīnnián de mùbiāo shì shùnlì tōngguò sìjí kǎoshì .",
            "我们 周末 的 计划 是 一起 参观 历史 公园 。",
            "Wǒmen zhōumò de jìhuà shì yìqǐ cānguān lìshǐ gōngyuán .",
            "我们 今晚 的 晚餐 是 美味 饺子 和 热茶 。",
            "Wǒmen jīnwǎn de wǎncān shì měiwèi jiǎozi hé rèchá .",
            "我们今年的目标是顺利通过四级考试。"
        ),
        make_picture_choice(
            "u64_s3_p1_q7", "能够", "nénggòu", "mampu / dapat", "u64_s3_p1_opt7",
            [
                ("mampu / dapat", "art_med_healthy", True),
                ("nenek", "art_fam_grandmother", False),
                ("cerah", "art_weather_sunny", False),
                ("tiket pesawat", "art_tour_flight_ticket", False),
            ]
        ),
        make_pinyin_keyboard("u64_s3_p1_q8", "能够", "nénggòu", "mampu / dapat", "nenggou"),
        make_sentence_builder(
            "u64_s3_p1_q9", "Susun kalimat berikut",
            "Semoga kamu mampu segera beradaptasi dengan lingkungan baru.",
            "希望 你 能够 尽快 适应 新 的 校园 环境",
            "Xīwàng nǐ nénggòu jǐnkuài shìyìng xīn de xiàoyuán huánjìng",
            "希望你能够尽快适应新的校园环境。"
        ),
        make_match_pairs(
            "u64_s3_p1_q10", "u64_s3_p1_m10",
            [
                ("目标", "mùbiāo", "target / sasaran"),
                ("能够", "nénggòu", "mampu / dapat"),
                ("适应", "shìyìng", "beradaptasi"),
                ("任务", "rènwu", "tugas"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u64_s3_p2_q1", "能力", "nénglì", "kemampuan / kapabilitas", "u64_s3_p2_opt1",
            [
                ("kemampuan / kapabilitas", "art_edu_exam_test", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u64_s3_p2_q2", "Susun kalimat berikut",
            "Dia memiliki kemampuan pemecahan masalah yang sangat kuat.",
            "她 具备 很强 的 解决 问题 的 能力",
            "Tā jùbèi hěnqiáng de jiějué wèntí de nénglì",
            "她具备很强的解决问题的能力。"
        ),
        make_match_pairs(
            "u64_s3_p2_q3", "u64_s3_p2_m3",
            [
                ("能力", "nénglì", "kemampuan"),
                ("巧", "qiǎo", "terampil / kebetulan"),
                ("解决", "jiějué", "memecahkan"),
                ("手巧", "shǒuqiǎo", "tangan terampil"),
            ]
        ),
        make_pinyin_keyboard("u64_s3_p2_q4", "能力", "nénglì", "kemampuan / kapabilitas", "nengli"),
        make_sentence_builder(
            "u64_s3_p2_q5", "Apa yang Anda dengar?",
            "Sungguh kebetulan kita berdua bertemu di stasiun kereta.",
            "真 巧 我们 俩 竟然 在 火车站 遇见 了",
            "Zhēn qiǎo wǒmen liǎ jìngrán zài huǒchēzhàn yùjiàn le",
            "真巧，我们俩竟然在火车站遇见了。",
            is_listening=True
        ),
        make_sentence_choice(
            "u64_s3_p2_q6",
            "Tangan nenek sangat terampil membuat kerajinan kertas tradisional.",
            "奶奶 的 手 真 巧 能 剪出 漂亮 的 窗花 。",
            "Nǎinai de shǒu zhēn qiǎo néng jiǎnchū piàoliang de chuānghuā .",
            "爷爷 的 书 真 多 都 摆在 客厅 的 书架 。",
            "Yéye de shū zhēn duō dōu bǎizài kètīng de shūjià .",
            "弟弟 的 球 真 新 就 放在 阳台 的 角落 。",
            "Dìdi de qiú zhēn xīn jiù fàngzài yángtái de jiǎoluò .",
            "奶奶的手真巧，能剪出漂亮的窗花。"
        ),
        make_picture_choice(
            "u64_s3_p2_q7", "巧", "qiǎo", "terampil / kebetulan", "u64_s3_p2_opt7",
            [
                ("terampil / kebetulan", "art_two_friends", True),
                ("telinga", "art_body_ear", False),
                ("uang", "art_yuan_currency", False),
                ("hujan", "art_weather_rain", False),
            ]
        ),
        make_pinyin_keyboard("u64_s3_p2_q8", "巧", "qiǎo", "terampil / kebetulan", "qiao"),
        make_sentence_builder(
            "u64_s3_p2_q9", "Susun kalimat berikut",
            "Berpartisipasi dalam kegiatan sosial dapat melatih kemampuan komunikasi.",
            "参加 社会 活动 能 锻炼 沟通 能力",
            "Cānjiā shèhuì huódòng néng duànliàn gōutōng nénglì",
            "参加社会活动能锻炼沟通能力。"
        ),
        make_match_pairs(
            "u64_s3_p2_q10", "u64_s3_p2_m10",
            [
                ("目标", "mùbiāo", "target / sasaran"),
                ("能够", "nénggòu", "mampu / dapat"),
                ("能力", "nénglì", "kemampuan"),
                ("巧", "qiǎo", "terampil / kebetulan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 64 (巧克力, 失败, 师傅, 硕士)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u64_s4_p1_q1", "巧克力", "qiǎokèlì", "cokelat", "u64_s4_p1_opt1",
            [
                ("cokelat", "art_food_cake", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("jam", "art_time_clock", False),
            ]
        ),
        make_sentence_builder(
            "u64_s4_p1_q2", "Susun kalimat berikut",
            "Sahabat menghadiahkan saya sekotak cokelat buatan tangan.",
            "好友 送 给 我 一盒 手工 巧克力",
            "Hǎoyǒu sòng gěi wǒ yìhé shǒugōng qiǎokèlì",
            "好友送给我一盒手工巧克力。"
        ),
        make_match_pairs(
            "u64_s4_p1_q3", "u64_s4_p1_m3",
            [
                ("巧克力", "qiǎokèlì", "cokelat"),
                ("失败", "shībài", "gagal / kegagalan"),
                ("经验", "jīngyàn", "pengalaman"),
                ("手工", "shǒugōng", "buatan tangan"),
            ]
        ),
        make_pinyin_keyboard("u64_s4_p1_q4", "巧克力", "qiǎokèlì", "cokelat", "qiaokeli"),
        make_sentence_builder(
            "u64_s4_p1_q5", "Apa yang Anda dengar?",
            "Jangan takut gagal karena kegagalan adalah ibu kesuksesan.",
            "不要 害怕 失败 因为 失败 是 成功 之母",
            "Búyào hàipà shībài yīnwèi shībài shì chénggōng zhīmǔ",
            "不要害怕失败，因为失败是成功之母。",
            is_listening=True
        ),
        make_sentence_choice(
            "u64_s4_p1_q6",
            "Dari kegagalan kali ini kami belajar banyak pengalaman berharga.",
            "从 这次 失败 中 我们 学到 了 宝贵 经验 。",
            "Cóng zhècì shībài zhōng wǒmen xuédào le bǎoguì jīngyàn .",
            "从 这座 公园 里 我们 看到 了 美丽 风景 。",
            "Cóng zhèzuò gōngyuán li wǒmen kàndào le měilì fēngjǐng .",
            "从 这家 书店 里 我们 买到 了 中文 词典 。",
            "Cóng zhèjiā shūdiàn li wǒmen mǎidào le Zhōngwén cídiǎn .",
            "从这次失败中我们学到了宝贵经验。"
        ),
        make_picture_choice(
            "u64_s4_p1_q7", "失败", "shībài", "gagal / kegagalan", "u64_s4_p1_opt7",
            [
                ("gagal / kegagalan", "art_weather_rain", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_pinyin_keyboard("u64_s4_p1_q8", "失败", "shībài", "gagal / kegagalan", "shibai"),
        make_sentence_builder(
            "u64_s4_p1_q9", "Susun kalimat berikut",
            "Kue cokelat hangat ini rasanya lezat sekali.",
            "这块 热 巧克力 蛋糕 味道 香甜 极了",
            "Zhèkuài rè qiǎokèlì dàngāo wèidào xiāngtián jíle",
            "这块热巧克力蛋糕味道香甜极了。"
        ),
        make_match_pairs(
            "u64_s4_p1_q10", "u64_s4_p1_m10",
            [
                ("巧克力", "qiǎokèlì", "cokelat"),
                ("失败", "shībài", "gagal / kegagalan"),
                ("蛋糕", "dàngāo", "kue"),
                ("害怕", "hàipà", "takut"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u64_s4_p2_q1", "师傅", "shīfu", "master / guru ahli", "u64_s4_p2_opt1",
            [
                ("master / guru ahli", "art_work_gentleman", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u64_s4_p2_q2", "Susun kalimat berikut",
            "Dia belajar keterampilan tradisional bersama seorang master senior.",
            "他 跟着 一位 老 师傅 学习 传统 手艺",
            "Tā gēnzhe yíwèi lǎo shīfu xuéxí chuántǒng shǒuyì",
            "他跟着一位老师傅学习传统手艺。"
        ),
        make_match_pairs(
            "u64_s4_p2_q3", "u64_s4_p2_m3",
            [
                ("师傅", "shīfu", "master / guru ahli"),
                ("硕士", "shuòshì", "gelar magister (S2)"),
                ("手艺", "shǒuyì", "keterampilan kerajinan"),
                ("学位", "xuéwèi", "gelar akademik"),
            ]
        ),
        make_pinyin_keyboard("u64_s4_p2_q4", "师傅", "shīfu", "master / pekerja terampil", "shifu"),
        make_sentence_builder(
            "u64_s4_p2_q5", "Apa yang Anda dengar?",
            "Kakak perempuan meraih gelar magister pendidikan bahasa tahun ini.",
            "姐姐 今年 顺利 获得 了 教育 硕士 学位",
            "Jiějie jīnnián shùnlì huòdé le jiàoyù shuòshì xuéwèi",
            "姐姐今年顺利获得了教育硕士学位。",
            is_listening=True
        ),
        make_sentence_choice(
            "u64_s4_p2_q6",
            "Permisi Pak Sopir, apakah bus ini melewati perpustakaan?",
            "师傅 您好 ， 请问 这辆 公交车 经过 图书馆 吗 ？",
            "Shīfu nínhǎo , qǐngwèn zhèliàng gōngjiāochē jīngguò túshūguǎn ma ?",
            "医生 您好 ， 请问 这盒 感冒药 每天 吃几次 吗 ？",
            "Yīshēng nínhǎo , qǐngwèn zhèhé gǎnmàoyào měitiān chījǐcì ma ?",
            "老师 您好 ， 请问 这篇 作文 周五 交上去 吗 ？",
            "Lǎoshī nínhǎo , qǐngwèn zhèpiān zuòwén zhōuwǔ jiāoshàngqù ma ?",
            "师傅您好，请问这辆公交车经过图书馆吗？"
        ),
        make_picture_choice(
            "u64_s4_p2_q7", "硕士", "shuòshì", "magister (S2)", "u64_s4_p2_opt7",
            [
                ("magister (S2)", "art_person_murid", True),
                ("wajah", "art_body_face", False),
                ("tetangga", "art_rel_neighbor", False),
                ("mobil", "art_trans_car", False),
            ]
        ),
        make_pinyin_keyboard("u64_s4_p2_q8", "硕士", "shuòshì", "gelar magister (S2)", "shuoshi"),
        make_sentence_builder(
            "u64_s4_p2_q9", "Susun kalimat berikut",
            "Dia sedang menempuh program studi magister di universitas ternama.",
            "她 正在 名牌 大学 攻读 硕士 课程",
            "Tā zhèngzài míngpái dàxué gōngdú shuòshì kèchéng",
            "她正在名牌大学攻读硕士课程。"
        ),
        make_match_pairs(
            "u64_s4_p2_q10", "u64_s4_p2_m10",
            [
                ("巧克力", "qiǎokèlì", "cokelat"),
                ("失败", "shībài", "gagal / kegagalan"),
                ("师傅", "shīfu", "master / guru ahli"),
                ("硕士", "shuòshì", "magister (S2)"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 64 (听力, 无法, 养成, 做梦)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u64_s5_p1_q1", "听力", "tīnglì", "kemampuan menyimak", "u64_s5_p1_opt1",
            [
                ("kemampuan menyimak", "art_body_ear", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u64_s5_p1_q2", "Susun kalimat berikut",
            "Mendengarkan rekaman Mandarin tiap hari meningkatkan kemampuan menyimak.",
            "每天 听 中文 录音 可以 快速 提高 听力",
            "Měitiān tīng Zhōngwén lùyīn kěyǐ kuàisù tígāo tīnglì",
            "每天听中文录音可以快速提高听力。"
        ),
        make_match_pairs(
            "u64_s5_p1_q3", "u64_s5_p1_m3",
            [
                ("听力", "tīnglì", "kemampuan menyimak"),
                ("无法", "wúfǎ", "tidak mampu / tak bisa"),
                ("录音", "lùyīn", "rekaman audio"),
                ("参加", "cānjiā", "mengikuti"),
            ]
        ),
        make_pinyin_keyboard("u64_s5_p1_q4", "听力", "tīnglì", "kemampuan menyimak", "tingli"),
        make_sentence_builder(
            "u64_s5_p1_q5", "Apa yang Anda dengar?",
            "Karena cuaca hujan deras pesawat tidak dapat lepas landas tepat waktu.",
            "因为 下 大雨 飞机 无法 按时 起飞",
            "Yīnwèi xià dàyǔ fēijī wúfǎ ànshí qǐfēi",
            "因为下大雨，飞机无法按时起飞。",
            is_listening=True
        ),
        make_sentence_choice(
            "u64_s5_p1_q6",
            "Nilai ujian menyimak bahasa Mandarinnya mencapai skor sempurna.",
            "她 的 汉语 听力 考试 成绩 达到 了 满分 。",
            "Tā de Hànyǔ tīnglì kǎoshì chéngjì dádào le mǎnfēn .",
            "她 的 校园 长跑 比赛 距离 达到 了 终点 。",
            "Tā de xiàoyuán chángpǎo bǐsài jùlí dádào le zhōngdiǎn .",
            "她 的 个人 绘画 作品 数量 达到 了 百幅 。",
            "Tā de gèrén huìhuà zuòpǐn shùliàng dádào le bǎifú .",
            "她的汉语听力考试成绩达到了满分。"
        ),
        make_picture_choice(
            "u64_s5_p1_q7", "无法", "wúfǎ", "tidak mampu", "u64_s5_p1_opt7",
            [
                ("tidak mampu", "art_weather_cold", True),
                ("guru", "art_person_guru", False),
                ("buku catatan", "art_edu_notebook", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u64_s5_p1_q8", "无法", "wúfǎ", "tidak mampu / tak dapat", "wufa"),
        make_sentence_builder(
            "u64_s5_p1_q9", "Susun kalimat berikut",
            "Masalah mendadak ini sementara tidak dapat segera diselesaikan.",
            "这个 突然 出现 的 问题 暂时 无法 解决",
            "Zhège tūrán chūxiàn de wèntí zànshí wúfǎ jiějué",
            "这个突然出现的问题暂时无法解决。"
        ),
        make_match_pairs(
            "u64_s5_p1_q10", "u64_s5_p1_m10",
            [
                ("听力", "tīnglì", "kemampuan menyimak"),
                ("无法", "wúfǎ", "tidak mampu"),
                ("起飞", "qǐfēi", "lepas landas"),
                ("满分", "mǎnfēn", "nilai sempurna"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u64_s5_p2_q1", "养成", "yǎngchéng", "membentuk kebiasaan", "u64_s5_p2_opt1",
            [
                ("membentuk kebiasaan", "art_cal_week_cycle", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u64_s5_p2_q2", "Susun kalimat berikut",
            "Sejak kecil harus membentuk kebiasaan baik tidur dan bangun pagi.",
            "从小 要 养成 早睡 早起 的 好 习惯",
            "Cóngxiǎo yào yǎngchéng zǎoshuì zǎoqǐ de hǎo xíguàn",
            "从小要养成早睡早起的好习惯。"
        ),
        make_match_pairs(
            "u64_s5_p2_q3", "u64_s5_p2_m3",
            [
                ("养成", "yǎngchéng", "membentuk kebiasaan"),
                ("做梦", "zuòmèng", "bermimpi"),
                ("习惯", "xíguàn", "kebiasaan"),
                ("早起", "zǎoqǐ", "bangun pagi"),
            ]
        ),
        make_pinyin_keyboard("u64_s5_p2_q4", "养成", "yǎngchéng", "membentuk kebiasaan", "yangcheng"),
        make_sentence_builder(
            "u64_s5_p2_q5", "Apa yang Anda dengar?",
            "Malam tadi saya bermimpi sedang berlibur di tepi pantai.",
            "昨天 晚上 我 做梦 自己 在 海边 度假",
            "Zuótiān wǎnshang wǒ zuòmèng zìjǐ zài hǎibiān dùjià",
            "昨天晚上我做梦自己在海边度假。",
            is_listening=True
        ),
        make_sentence_choice(
            "u64_s5_p2_q6",
            "Jangan hanya bermimpi tanpa berusaha mengambil tindakan nyata.",
            "不能 只顾着 做梦 而 不 付出 实际 行动 。",
            "Bùnéng zhǐgùzhe zuòmèng ér bù fùchū shíjì xíngdòng .",
            "不能 只顾着 玩耍 而 不 完成 家庭 作业 。",
            "Bùnéng zhǐgùzhe wánshuǎ ér bù wánchéng jiātíng zuòyè .",
            "不能 只顾着 聊天 而 不 注意 交通 安全 。",
            "Bùnéng zhǐgùzhe liáotiān ér bù zhùyì jiāotōng ānquán .",
            "不能只顾着做梦而不付出实际行动。"
        ),
        make_picture_choice(
            "u64_s5_p2_q7", "做梦", "zuòmèng", "bermimpi", "u64_s5_p2_opt7",
            [
                ("bermimpi", "art_action_sleep", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("pensil", "art_edu_pen_pencil", False),
                ("pasangan", "art_rel_couple", False),
            ]
        ),
        make_pinyin_keyboard("u64_s5_p2_q8", "做梦", "zuòmèng", "bermimpi", "zuomeng"),
        make_sentence_builder(
            "u64_s5_p2_q9", "Susun kalimat berikut",
            "Dia telah membentuk kebiasaan rutin mencatat kosakata setiap hari.",
            "他 已经 养成 了 每天 记 笔记 的 习惯",
            "Tā yǐjīng yǎngchéng le měitiān jì bǐjì de xíguàn",
            "他已经养成了每天记笔记的习惯。"
        ),
        make_match_pairs(
            "u64_s5_p2_q10", "u64_s5_p2_m10",
            [
                ("听力", "tīnglì", "kemampuan menyimak"),
                ("无法", "wúfǎ", "tidak mampu"),
                ("养成", "yǎngchéng", "membentuk kebiasaan"),
                ("做梦", "zuòmèng", "bermimpi"),
            ]
        ),
    ]
}


out_dir = "/mnt/c/Users/Pongo/AndroidStudioProjects/halohanzi-part1/app/src/main/java/com/example/chineselearning/data/repository"

for stage_num in range(1, 6):
    p1_str = ",\n\n".join(stages[stage_num]["p1"])
    p2_str = ",\n\n".join(stages[stage_num]["p2"])

    content = f"""package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 64: Keterampilan, Bakat & Pertumbuhan Diri - STAGE {stage_num}
// =========================================================================

val bab64Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab64Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab64Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
