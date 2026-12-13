#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 55 Kotlin Data Files (Stage 1 to Stage 5)
BAB 55: Grand Sintesis HSK 3: Wacana Wawasan, Evaluasi Akhir & Refleksi Belajar (考评大成、篇章融通与终极实战)
Follows docs/EXERCISE_CONTRACT.md strictly:
- Rule 10: Listening exercises ("Apa yang Anda dengar?") must have illustrationRes = 0
- Rule 13: Zero emoji (""), zero generic placeholders (ic_target, ic_crown, ic_book, ic_cap, ic_coin)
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


def make_sentence_builder(ex_id, title, translation, hanzi, pinyin, audio, is_listening=False):
    check_tokens(hanzi, pinyin)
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
# STAGE 1: Prioritas Utama, Karakter Umum & Kontinuitas (主要, 一般, 一直, 一边)
# =========================================================================
stages[1] = {
    "p1": [
        # 1. Picture Choice: 主要
        make_picture_choice(
            "u55_s1_p1_q1", "主要", "zhǔyào", "utama pokok", "u55_s1_p1_opt1",
            [
                ("utama pokok", "ic_gram_superlative_podium", True),
                ("hujan", "ic_weather_rain", False),
                ("rumah", "art_fam_home", False),
                ("dokter", "art_person_dokter", False),
            ]
        ),
        # 2. Sentence Builder: 主要
        make_sentence_builder(
            "u55_s1_p1_q2", "Susun kalimat berikut",
            "Artikel ini terutama membahas nilai karier generasi muda.",
            "这篇 文章 主要 探讨 了 青年 职业 价值观 。",
            "Zhèpiān wénzhāng zhǔyào tàntǎo le qīngnián zhíyè jiàzhíguān .",
            "这篇文章主要深入探讨了当代青年如何树立正确的职业价值观。"
        ),
        # 3. Match Pairs: 主要 & 一般
        make_match_pairs(
            "u55_s1_p1_q3", "u55_s1_p1_m3",
            [
                ("主要", "zhǔyào", "utama / pokok"),
                ("一般", "yìbān", "umumnya / biasanya"),
                ("文章", "wénzhāng", "artikel / tulisan"),
                ("准时", "zhǔnshí", "tepat waktu"),
            ]
        ),
        # 4. Pinyin Keyboard: 主要
        make_pinyin_keyboard("u55_s1_p1_q4", "主要", "zhǔyào", "utama / pokok terpenting", "zhuyao"),
        # 5. Listening Sentence Builder (Rule 10: illustrationRes = 0): 一般
        make_sentence_builder(
            "u55_s1_p1_q5", "Apa yang Anda dengar?",
            "Sekolah kami biasanya mengadakan upacara bendera pukul tujuh tiga puluh pagi.",
            "我们 学校 一般 在 早上 七点半 举行 升旗 仪式 。",
            "Wǒmen xuéxiào yìbān zài zǎoshang qīdiǎnbàn jǔxíng shēngqí yíshì .",
            "我们学校平时一般在早晨七点半准时举行庄严肃穆的升国旗仪式。",
            is_listening=True
        ),
        # 6. Sentence Choice: 一般
        make_sentence_choice(
            "u55_s1_p1_q6",
            "Pada umumnya, saya membaca berita pagi sebelum berangkat kerja.",
            "一般 情况 下 ， 我 上班 前 看 早间 新闻 。",
            "Yìbān qíngkuàng xià , wǒ shàngbān qián kàn zǎojiān xīnwén .",
            "周末 假期 里 ， 他 喜欢 去 郊外 爬山 拍照 。",
            "Zhōumò jiàqī lǐ , tā xǐhuan qù jiāowài páshān pāizhào .",
            "去年 夏天 时 ， 我们 全家 乘 飞机 去 旅行 。",
            "Qùnián xiàtiān shí , wǒmen quánjiā chéng fēijī qù lǚxíng .",
            "一般情况下，我上班前看早间新闻。"
        ),
        # 7. Picture Choice: 一般
        make_picture_choice(
            "u55_s1_p1_q7", "一般", "yìbān", "biasanya", "u55_s1_p1_opt7",
            [
                ("biasanya", "ic_calendar_clock", True),
                ("piala", "ic_trophy_celebration", False),
                ("anak laki-laki", "art_child_boy", False),
                ("salju", "ic_weather_snow", False),
            ]
        ),
        # 8. Pinyin Keyboard: 一般
        make_pinyin_keyboard("u55_s1_p1_q8", "一般", "yìbān", "umum / biasanya / rata-rata", "yiban"),
        # 9. Sentence Builder: 主要
        make_sentence_builder(
            "u55_s1_p1_q9", "Susun kalimat berikut",
            "Tujuan utama rapat hari ini adalah merencanakan kegiatan semester baru.",
            "今天 会议 的 主要 目的 是 讨论 新 计划 。",
            "Jīntiān huìyì de zhǔyào mùdì shì tǎolùn xīn jìhuà .",
            "今天会议的主要目的是讨论新计划。"
        ),
        # 10. Match Pairs Review
        make_match_pairs(
            "u55_s1_p1_q10", "u55_s1_p1_m10",
            [
                ("主要", "zhǔyào", "pokok utama"),
                ("一般", "yìbān", "pada umumnya"),
                ("目的", "mùdì", "tujuan"),
                ("计划", "jìhuà", "rencana"),
            ]
        ),
    ],
    "p2": [
        # 1. Picture Choice: 一直
        make_picture_choice(
            "u55_s1_p2_q1", "一直", "yìzhí", "lurus terus", "u55_s1_p2_opt1",
            [
                ("lurus terus", "ic_dir_go_there", True),
                ("guru", "art_person_guru", False),
                ("kakek", "art_fam_grandfather", False),
                ("dingin", "ic_weather_cold", False),
            ]
        ),
        # 2. Sentence Builder: 一直
        make_sentence_builder(
            "u55_s1_p2_q2", "Susun kalimat berikut",
            "Dari gerbang sekolah jalan terus ke depan adalah gedung laboratorium.",
            "从 校门口 一直 往前 走 ， 就是 实验楼 。",
            "Cóng xiàoménkǒu yìzhí wǎngqián zǒu , jiùshì shíyànlóu .",
            "从校门口出来顺着林荫道一直往前走，就是现代化的科技实验楼。"
        ),
        # 3. Match Pairs: 一直 & 一边
        make_match_pairs(
            "u55_s1_p2_q3", "u55_s1_p2_m3",
            [
                ("一直", "yìzhí", "lurus terus / selalu"),
                ("一边", "yìbiān", "sambil (serentak)"),
                ("品茶", "pǐnchá", "menikmati teh"),
                ("广播", "guǎngbō", "siaran radio"),
            ]
        ),
        # 4. Pinyin Keyboard: 一直
        make_pinyin_keyboard("u55_s1_p2_q4", "一直", "yìzhí", "lurus terus / tanpa jeda", "yizhi"),
        # 5. Listening Sentence Builder (Rule 10): 一边
        make_sentence_builder(
            "u55_s1_p2_q5", "Apa yang Anda dengar?",
            "Kakek suka santai sambil minum teh, sambil mendengarkan siaran berita.",
            "爷爷 喜欢 一边 喝茶 ， 一边 听 广播 新闻 。",
            "Yéye xǐhuan yìbiān hēchá , yìbiān tīng guǎngbō xīnwén .",
            "爷爷喜欢悠闲地一边在庭院里品茶，一边专心致志地收听广播新闻。",
            is_listening=True
        ),
        # 6. Sentence Choice: 一边
        make_sentence_choice(
            "u55_s1_p2_q6",
            "Mereka sambil berjalan kaki di taman, sambil mengobrol akrab.",
            "他们 一边 在 公园 散步 ， 一边 亲切 聊天 。",
            "Tāmen yìbiān zài gōngyuán sànbù , yìbiān qīnqiè liáotiān .",
            "我们 昨天 去 博物馆 参观 了 历史 展览 。",
            "Wǒmen zuótiān qù bówùguǎn cānguān le lìshǐ zhǎnlǎn .",
            "她 明天 准备 乘 高铁 前往 上海 出差 。",
            "Tā míngtiān zhǔnbèi chéng gāotiě qiánwǎng Shànghǎi chūchāi .",
            "他们一边在公园散步，一边亲切聊天。"
        ),
        # 7. Picture Choice: 一边
        make_picture_choice(
            "u55_s1_p2_q7", "一边", "yìbiān", "sambil", "u55_s1_p2_opt7",
            [
                ("sambil", "ic_action_in_progress", True),
                ("murid", "art_person_murid", False),
                ("kereta", "ic_trans_train", False),
                ("nenek", "art_fam_grandmother", False),
            ]
        ),
        # 8. Pinyin Keyboard: 一边
        make_pinyin_keyboard("u55_s1_p2_q8", "一边", "yìbiān", "sambil (dua aksi serentak)", "yibian"),
        # 9. Sentence Builder: 一直
        make_sentence_builder(
            "u55_s1_p2_q9", "Susun kalimat berikut",
            "Sejak tahun lalu dia terus gigih belajar bahasa Mandarin setiap hari.",
            "从 去年 开始 ， 他 一直 坚持 学 汉语 。",
            "Cóng qùnián kāishǐ , tā yìzhí jiānchí xué Hànyǔ .",
            "从去年开始，他一直坚持学汉语。"
        ),
        # 10. Match Pairs Review Stage 1
        make_match_pairs(
            "u55_s1_p2_q10", "u55_s1_p2_m10",
            [
                ("主要", "zhǔyào", "utama pokok"),
                ("一般", "yìbān", "biasanya"),
                ("一直", "yìzhí", "terus-menerus"),
                ("一边", "yìbiān", "sambil"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Kesetaraan Wujud, Agregasi Totalitas & Kolaborasi (一样, 一共, 一块儿, 总)
# =========================================================================
stages[2] = {
    "p1": [
        # 1. Picture Choice: 一样
        make_picture_choice(
            "u55_s2_p1_q1", "一样", "yíyàng", "sama persis", "u55_s2_p1_opt1",
            [
                ("sama persis", "ic_gram_compare_scale", True),
                ("anak perempuan", "art_child_girl", False),
                ("hujan", "ic_weather_raining", False),
                ("rumah", "art_fam_home", False),
            ]
        ),
        # 2. Sentence Builder: 一样
        make_sentence_builder(
            "u55_s2_p1_q2", "Susun kalimat berikut",
            "Model kedua mantel ini terlihat hampir sama persis.",
            "这 两件 风衣 的 款式 看起来 几乎 一样 。",
            "Zhè liǎngjiàn fēngyī de kuǎnshì kànqǐlái jīhū yíyàng .",
            "这两件风衣的款式和裁剪针脚看起来几乎完全一样。"
        ),
        # 3. Match Pairs: 一样 & 一共
        make_match_pairs(
            "u55_s2_p1_q3", "u55_s2_p1_m3",
            [
                ("一样", "yíyàng", "sama persis"),
                ("一共", "yígòng", "total keseluruhan"),
                ("年级", "niánjí", "tingkat kelas"),
                ("款式", "kuǎnshì", "model gaya"),
            ]
        ),
        # 4. Pinyin Keyboard: 一样
        make_pinyin_keyboard("u55_s2_p1_q4", "一样", "yíyàng", "sama persis / serupa", "yiyang"),
        # 5. Listening Sentence Builder (Rule 10): 一共
        make_sentence_builder(
            "u55_s2_p1_q5", "Apa yang Anda dengar?",
            "Seluruh tingkat tiga kami total memiliki tiga ratus lima puluh siswa.",
            "我们 三年级 一共 有 三百五十 名 学生 。",
            "Wǒmen sānniánjí yígòng yǒu sānbǎiwǔshí míng xuésheng .",
            "我们三年级全年级一共有三百五十名勤勉求知的优秀学子。",
            is_listening=True
        ),
        # 6. Sentence Choice: 一共
        make_sentence_choice(
            "u55_s2_p1_q6",
            "Buku Mandarin baru ini total terdiri dari lima puluh lima bab.",
            "这本 汉语 教材 一共 有 五十五 课 。",
            "Zhèběn Hànyǔ jiàocái yígòng yǒu wǔshíwǔ kè .",
            "今天 早上 操场 上 有 很多 同学 跑步 。",
            "Jīntiān zǎoshang cāochǎng shang yǒu hěnduō tóngxué pǎobù .",
            "我们 打算 下周 一起 去 图书馆 复习 。",
            "Wǒmen dǎsuàn xiàzhōu yìqǐ qù túshūguǎn fùxí .",
            "这本汉语教材一共有五十五课。"
        ),
        # 7. Picture Choice: 一共
        make_picture_choice(
            "u55_s2_p1_q7", "一共", "yígòng", "total semua", "u55_s2_p1_opt7",
            [
                ("total semua", "ic_gram_all", True),
                ("tetangga", "art_rel_neighbor", False),
                ("jam", "ic_clock_analog", False),
                ("piala", "ic_trophy_celebration", False),
            ]
        ),
        # 8. Pinyin Keyboard: 一共
        make_pinyin_keyboard("u55_s2_p1_q8", "一共", "yígòng", "total secara keseluruhan", "yigong"),
        # 9. Sentence Builder: 一样
        make_sentence_builder(
            "u55_s2_p1_q9", "Susun kalimat berikut",
            "Pelafalan Mandarin dia sudah sefasih penutur asli.",
            "他 的 汉语 发音 和 本地人 一样 标准 。",
            "Tā de Hànyǔ fāyīn hé běndìrén yíyàng biāozhǔn .",
            "他的汉语发音和本地人一样标准。"
        ),
        # 10. Match Pairs Review
        make_match_pairs(
            "u55_s2_p1_q10", "u55_s2_p1_m10",
            [
                ("一样", "yíyàng", "serupa sama"),
                ("一共", "yígòng", "jumlah total"),
                ("标准", "biāozhǔn", "standar baku"),
                ("教材", "jiàocái", "buku ajar"),
            ]
        ),
    ],
    "p2": [
        # 1. Picture Choice: 一块儿
        make_picture_choice(
            "u55_s2_p2_q1", "一块儿", "yíkuàir", "bersama-sama", "u55_s2_p2_opt1",
            [
                ("bersama-sama", "ic_people_group", True),
                ("wajah", "art_body_face", False),
                ("dokter", "art_person_dokter", False),
                ("salju", "ic_weather_snow", False),
            ]
        ),
        # 2. Sentence Builder: 一块儿
        make_sentence_builder(
            "u55_s2_p2_q2", "Susun kalimat berikut",
            "Sepulang sekolah semua janjian bersama-sama ke GOR main bulu tangkis.",
            "放学 后 ， 大家 一块儿 去 体育馆 打 羽毛球 。",
            "Fàngxué hòu , dàjiā yíkuàir qù tǐyùguǎn dǎ yǔmáoqiú .",
            "放学之后，大家相约一块儿前往学校体育馆开展羽毛球友谊赛。"
        ),
        # 3. Match Pairs: 一块儿 & 总
        make_match_pairs(
            "u55_s2_p2_q3", "u55_s2_p2_m3",
            [
                ("一块儿", "yíkuàir", "bersama-sama"),
                ("总", "zǒng", "selalu / pasti jua"),
                ("彩虹", "cǎihóng", "pelangi"),
                ("收获", "shōuhuò", "hasil panen / buah"),
            ]
        ),
        # 4. Pinyin Keyboard: 一块儿
        make_pinyin_keyboard("u55_s2_p2_q4", "一块儿", "yíkuàir", "bersama-sama / satu tempat", "yikuair"),
        # 5. Listening Sentence Builder (Rule 10): 总
        make_sentence_builder(
            "u55_s2_p2_q5", "Apa yang Anda dengar?",
            "Setelah hujan badai selalu tampak pelangi, usaha keras selalu membuahkan hasil.",
            "只要 努力 付出 ， 就 总 会 有 丰厚 收获 。",
            "Zhǐyào nǔlì fùchū , jiù zǒng huì yǒu fēnghòu shōuhuò .",
            "风雨过后总能见到美丽的彩虹，只要努力付出就总会有丰厚收获。",
            is_listening=True
        ),
        # 6. Sentence Choice: 总
        make_sentence_choice(
            "u55_s2_p2_q6",
            "Asalkan tidak menyerah, kita selalu bisa menemukan jalan keluar.",
            "只要 不 放弃 ， 我们 总 能 找到 办法 。",
            "Zhǐyào bù fàngqì , wǒmen zǒng néng zhǎodào bànfǎ .",
            "今天 天气 晴朗 ， 大家 决定 步行 去 公园 。",
            "Jīntiān tiānqì qínglǎng , dàjiā juédìng bùxíng qù gōngyuán .",
            "昨天 晚上 音乐会 的 节目 演出 非常 精彩 。",
            "Zuótiān wǎnshang yīnyuèhuì de jiémù yǎnchū fēicháng jīngcǎi .",
            "只要不放弃，我们总能找到办法。"
        ),
        # 7. Picture Choice: 总
        make_picture_choice(
            "u55_s2_p2_q7", "总", "zǒng", "selalu jua", "u55_s2_p2_opt7",
            [
                ("selalu jua", "ic_eval_mastery_trophy", True),
                ("peduli", "art_rel_care", False),
                ("kakek", "art_fam_grandfather", False),
                ("hujan", "ic_weather_rain", False),
            ]
        ),
        # 8. Pinyin Keyboard: 总
        make_pinyin_keyboard("u55_s2_p2_q8", "总", "zǒng", "selalu / bagaimanapun jua", "zong"),
        # 9. Sentence Builder: 一块儿
        make_sentence_builder(
            "u55_s2_p2_q9", "Susun kalimat berikut",
            "Akhir pekan ini mari kita bersama-sama merayakan kelulusan ujian.",
            "这个 周末 我们 一块儿 庆祝 考试 顺利 通过 。",
            "Zhège zhōumò wǒmen yíkuàir qìngzhù kǎoshì shùnlì tōngguò .",
            "这个周末我们一块儿庆祝考试顺利通过。"
        ),
        # 10. Match Pairs Review Stage 2
        make_match_pairs(
            "u55_s2_p2_q10", "u55_s2_p2_m10",
            [
                ("一样", "yíyàng", "sama persis"),
                ("一共", "yígòng", "total semua"),
                ("一块儿", "yíkuàir", "bersama-sama"),
                ("总", "zǒng", "selalu jua"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Konsistensi Selalu, Ritme Keseharian & Frekuensi Rutin (总是, 平时, 常常, 常)
# =========================================================================
stages[3] = {
    "p1": [
        # 1. Picture Choice: 总是
        make_picture_choice(
            "u55_s3_p1_q1", "总是", "zǒngshì", "selalu", "u55_s3_p1_opt1",
            [
                ("selalu", "ic_cal_week_cycle", True),
                ("pasangan", "art_rel_couple", False),
                ("anak laki-laki", "art_child_boy", False),
                ("dingin", "ic_weather_cold", False),
            ]
        ),
        # 2. Sentence Builder: 总是
        make_sentence_builder(
            "u55_s3_p1_q2", "Susun kalimat berikut",
            "Dia selalu begitu ramah dan sopan kepada setiap guru dan teman.",
            "他 对 师长 和 同学 总是 彬彬有礼 。",
            "Tā duì shīzhǎng hé tóngxué zǒngshì bīnbīnyǒulǐ .",
            "他对待身边的每一位师长和同学总是那么和蔼可亲、彬彬有礼。"
        ),
        # 3. Match Pairs: 总是 & 平时
        make_match_pairs(
            "u55_s3_p1_q3", "u55_s3_p1_m3",
            [
                ("总是", "zǒngshì", "selalu tiada henti"),
                ("平时", "píngshí", "hari-hari biasa"),
                ("专注", "zhuānzhù", "fokus tekun"),
                ("期末", "qīmò", "akhir semester"),
            ]
        ),
        # 4. Pinyin Keyboard: 总是
        make_pinyin_keyboard("u55_s3_p1_q4", "总是", "zǒngshì", "selalu tiada henti", "zongshi"),
        # 5. Listening Sentence Builder (Rule 10): 平时
        make_sentence_builder(
            "u55_s3_p1_q5", "Apa yang Anda dengar?",
            "Agar berprestasi di ujian akhir, hari-hari biasa di kelas harus fokus.",
            "为了 期末 取得 好 成绩 ， 平时 上课 必须 专注 。",
            "Wèile qīmò qǔdé hǎo chéngjì , píngshí shàngkè bìxū zhuānzhù .",
            "为了在期末考试中保持优异表现，平时上课就必须做到全神贯注。",
            is_listening=True
        ),
        # 6. Sentence Choice: 平时
        make_sentence_choice(
            "u55_s3_p1_q6",
            "Pada hari-hari biasa dia suka berlatih kaligrafi di ruang belajar.",
            "他 平时 喜欢 在 书房 练习 书法 。",
            "Tā píngshí xǐhuan zài shūfáng liànxí shūfǎ .",
            "我 昨天 在 超市 买 了 新鲜 蔬菜 。",
            "Wǒ zuótiān zài chāoshì mǎi le xīnxiān shūcài .",
            "她 明年 计划 参加 全国 歌唱 比赛 。",
            "Tā míngnián jìhuà cānjiā quánguó gēchàng bǐsài .",
            "他平时喜欢在书房练习书法。"
        ),
        # 7. Picture Choice: 平时
        make_picture_choice(
            "u55_s3_p1_q7", "平时", "píngshí", "hari biasa", "u55_s3_p1_opt7",
            [
                ("hari biasa", "ic_cal_today", True),
                ("guru", "art_person_guru", False),
                ("cerah", "ic_weather_sunny_clear", False),
                ("rumah", "art_fam_home", False),
            ]
        ),
        # 8. Pinyin Keyboard: 平时
        make_pinyin_keyboard("u55_s3_p1_q8", "平时", "píngshí", "hari-hari biasa / waktu lazim", "pingshi"),
        # 9. Sentence Builder: 总是
        make_sentence_builder(
            "u55_s3_p1_q9", "Susun kalimat berikut",
            "Guru Wang selalu dengan sabar menjawab setiap pertanyaan kami.",
            "王 老师 总是 耐心 地 回答 我们 的 问题 。",
            "Wáng lǎoshī zǒngshì nàixīn de huídá wǒmen de wèntí .",
            "王老师总是耐心地回答我们的问题。"
        ),
        # 10. Match Pairs Review
        make_match_pairs(
            "u55_s3_p1_q10", "u55_s3_p1_m10",
            [
                ("总是", "zǒngshì", "selalu"),
                ("平时", "píngshí", "keseharian"),
                ("耐心", "nàixīn", "sabar tekun"),
                ("回答", "huídá", "menjawab"),
            ]
        ),
    ],
    "p2": [
        # 1. Picture Choice: 常常
        make_picture_choice(
            "u55_s3_p2_q1", "常常", "chángcháng", "sering kali", "u55_s3_p2_opt1",
            [
                ("sering kali", "ic_comm_speak", True),
                ("nenek", "art_fam_grandmother", False),
                ("hujan", "ic_weather_rain", False),
                ("kereta", "ic_trans_train", False),
            ]
        ),
        # 2. Sentence Builder: 常常
        make_sentence_builder(
            "u55_s3_p2_q2", "Susun kalimat berikut",
            "Di sudut Mandarin sering terdengar tawa ceria para pelajar asing.",
            "汉语角 里 常常 听到 留学生 的 欢声笑语 。",
            "Hànyǔjiǎo lǐ chángcháng tīngdào liúxuéshēng de huānshēngxiàoyǔ .",
            "课余休息时间，汉语角里常常能听到各国留学生畅快交流的欢声笑语。"
        ),
        # 3. Match Pairs: 常常 & 常
        make_match_pairs(
            "u55_s3_p2_q3", "u55_s3_p2_m3",
            [
                ("常常", "chángcháng", "kerap kali / sering"),
                ("常", "cháng", "sering / lazim"),
                ("锻炼", "duànliàn", "berolahraga"),
                ("精力", "jīnglì", "energi semangat"),
            ]
        ),
        # 4. Pinyin Keyboard: 常常
        make_pinyin_keyboard("u55_s3_p2_q4", "常常", "chángcháng", "kerap kali / sering sekali", "changchang"),
        # 5. Listening Sentence Builder (Rule 10): 常
        make_sentence_builder(
            "u55_s3_p2_q5", "Apa yang Anda dengar?",
            "Orang yang rajin berolahraga energinya senantiasa tetap bugar penuh.",
            "积极 锻炼 的 人 ， 精力 自然 常 保 充沛 。",
            "Jījí duànliàn de rén , jīnglì zìrán cháng bǎo chōngpèi .",
            "经常积极参加体育锻炼的人，身体抵抗力和精力自然常保充沛。",
            is_listening=True
        ),
        # 6. Sentence Choice: 常
        make_sentence_choice(
            "u55_s3_p2_q6",
            "Dia sering pergi ke perpustakaan membaca buku sejarah Tiongkok.",
            "他 常 去 图书馆 阅读 中国 历史 书籍 。",
            "Tā cháng qù túshūguǎn yuèdú Zhōngguó lìshǐ shūjí .",
            "我 刚刚 收到 朋友 寄来 的 明信片 。",
            "Wǒ gānggāng shōudào péngyou jìlái de míngxìnpiàn .",
            "大家 正在 操场 观看 精彩 篮球 决赛 。",
            "Dàjiā zhèngzài cāochǎng guānkàn jīngcǎi lánqiú juésài .",
            "他常去图书馆阅读中国历史书籍。"
        ),
        # 7. Picture Choice: 常
        make_picture_choice(
            "u55_s3_p2_q7", "常", "cháng", "sering", "u55_s3_p2_opt7",
            [
                ("sering", "ic_sport_fitness", True),
                ("murid", "art_person_murid", False),
                ("anak perempuan", "art_child_girl", False),
                ("salju", "ic_weather_snow", False),
            ]
        ),
        # 8. Pinyin Keyboard: 常
        make_pinyin_keyboard("u55_s3_p2_q8", "常", "cháng", "sering / lazim", "chang"),
        # 9. Sentence Builder: 常常
        make_sentence_builder(
            "u55_s3_p2_q9", "Susun kalimat berikut",
            "Kami sering saling berbagi catatan belajar agar maju bersama.",
            "我们 常常 互相 分享 学习 笔记 。",
            "Wǒmen chángcháng hùxiāng fēnxiǎng xuéxí bǐjì .",
            "我们常常互相分享学习笔记。"
        ),
        # 10. Match Pairs Review Stage 3
        make_match_pairs(
            "u55_s3_p2_q10", "u55_s3_p2_m10",
            [
                ("总是", "zǒngshì", "selalu"),
                ("平时", "píngshí", "hari biasa"),
                ("常常", "chángcháng", "sering kali"),
                ("常", "cháng", "sering lazim"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Ketepatan Temporal Baru, Pengulangan Lagi & Urutan Pertama (才, 又, 先, 留学)
# =========================================================================
stages[4] = {
    "p1": [
        # 1. Picture Choice: 才
        make_picture_choice(
            "u55_s4_p1_q1", "才", "cái", "barulah", "u55_s4_p1_opt1",
            [
                ("barulah", "ic_story_timer", True),
                ("dokter", "art_person_dokter", False),
                ("tetangga", "art_rel_neighbor", False),
                ("rumah", "art_fam_home", False),
            ]
        ),
        # 2. Sentence Builder: 才
        make_sentence_builder(
            "u55_s4_p1_q2", "Susun kalimat berikut",
            "Setelah tiga bulan berlatih tekun, kemampuan berbicara Mandarinnya baru melesat.",
            "经过 三个月 刻苦 训练 ， 他的 口语 才 有 飞跃 。",
            "Jīngguò sāngèyuè kèkǔ xùnliàn , tāde kǒuyǔ cái yǒu fēiyuè .",
            "经过连续三个月的刻苦攻关训练，他的汉语口语水平才有了质的飞跃。"
        ),
        # 3. Match Pairs: 才 & 又
        make_match_pairs(
            "u55_s4_p1_q3", "u55_s4_p1_m3",
            [
                ("才", "cái", "baru saja / barulah"),
                ("又", "yòu", "lagi (pengulangan)"),
                ("桃树", "táoshù", "pohon persik"),
                ("绽放", "zhànfàng", "mekar bermekaran"),
            ]
        ),
        # 4. Pinyin Keyboard: 才
        make_pinyin_keyboard("u55_s4_p1_q4", "才", "cái", "baru saja / barulah terlaksana", "cai"),
        # 5. Listening Sentence Builder (Rule 10): 又
        make_sentence_builder(
            "u55_s4_p1_q5", "Apa yang Anda dengar?",
            "Hujan musim semi turun, pohon persik tua di halaman mekar berbunga lagi.",
            "春雨 过后 ， 院子 里 的 老 桃树 又 开花 了 。",
            "Chūnyǔ guòhòu , yuànzi lǐ de lǎo táoshù yòu kāihuā le .",
            "春雨悄然润物，庭院里的那株百年老桃树上又绽放出朵朵娇艳的花骨朵。",
            is_listening=True
        ),
        # 6. Sentence Choice: 又
        make_sentence_choice(
            "u55_s4_p1_q6",
            "Cuaca hari ini kembali cerah lagi, sangat cocok untuk bertamasya.",
            "今天 天气 又 放晴 了 ， 非常 适合 郊游 。",
            "Jīntiān tiānqì yòu fàngqíng le , fēicháng shìhé jiāoyóu .",
            "昨天 下午 我们 参观 了 现代 科技 展馆 。",
            "Zuótiān xiàwǔ wǒmen cānguān le xiàndài kējì zhǎnguǎn .",
            "明天 上午 全体 老师 将 召开 教学 研讨会 。",
            "Míngtiān shàngwǔ quántǐ lǎoshī jiāng zhàokāi jiàoxué yántǎohuì .",
            "今天天气又放晴了，非常适合郊游。"
        ),
        # 7. Picture Choice: 又
        make_picture_choice(
            "u55_s4_p1_q7", "又", "yòu", "lagi", "u55_s4_p1_opt7",
            [
                ("lagi", "ic_nature_flower_bloom", True),
                ("kakek", "art_fam_grandfather", False),
                ("anak laki-laki", "art_child_boy", False),
                ("kantor", "ic_work_office_building", False),
            ]
        ),
        # 8. Pinyin Keyboard: 又
        make_pinyin_keyboard("u55_s4_p1_q8", "又", "yòu", "lagi (pengulangan peristiwa)", "you"),
        # 9. Sentence Builder: 才
        make_sentence_builder(
            "u55_s4_p1_q9", "Susun kalimat berikut",
            "Dia baru menyelesaikan tugas akhir larut malam tadi.",
            "他 昨晚 很晚 才 完成 全部 作业 。",
            "Tā zuówǎn hěnwǎn cái wánchéng quánbù zuòyè .",
            "他昨晚很晚才完成全部作业。"
        ),
        # 10. Match Pairs Review
        make_match_pairs(
            "u55_s4_p1_q10", "u55_s4_p1_m10",
            [
                ("才", "cái", "barulah"),
                ("又", "yòu", "kembali lagi"),
                ("口语", "kǒuyǔ", "bahasa lisan"),
                ("训练", "xùnliàn", "pelatihan"),
            ]
        ),
    ],
    "p2": [
        # 1. Picture Choice: 先
        make_picture_choice(
            "u55_s4_p2_q1", "先", "xiān", "terlebih dahulu", "u55_s4_p2_opt1",
            [
                ("terlebih dahulu", "ic_edu_exam_test", True),
                ("wajah", "art_body_face", False),
                ("hujan", "ic_weather_raining", False),
                ("pasangan", "art_rel_couple", False),
            ]
        ),
        # 2. Sentence Builder: 先
        make_sentence_builder(
            "u55_s4_p2_q2", "Susun kalimat berikut",
            "Saat mengerjakan soal menyimak, sebaiknya baca kata kunci terlebih dahulu.",
            "做 听力 题 时 ， 最好 先 浏览 关键词 。",
            "Zuò tīnglì tí shí , zuìhǎo xiān liúlǎn guānjiàncí .",
            "做听力测试题时，最好先快速浏览一遍题干中的核心关键词。"
        ),
        # 3. Match Pairs: 先 & 留学
        make_match_pairs(
            "u55_s4_p2_q3", "u55_s4_p2_m3",
            [
                ("先", "xiān", "terlebih dahulu"),
                ("留学", "liúxué", "studi luar negeri"),
                ("奖学金", "jiǎngxuéjīn", "beasiswa"),
                ("名校", "míngxiào", "kampus ternama"),
            ]
        ),
        # 4. Pinyin Keyboard: 先
        make_pinyin_keyboard("u55_s4_p2_q4", "先", "xiān", "terlebih dahulu / mula-mula", "xian"),
        # 5. Listening Sentence Builder (Rule 10): 留学
        make_sentence_builder(
            "u55_s4_p2_q5", "Apa yang Anda dengar?",
            "Dia meraih beasiswa penuh dan berangkat studi ke universitas ternama Tiongkok.",
            "他 获得 奖学金 ， 如愿 前往 中国 名校 留学 。",
            "Tā huòdé jiǎngxuéjīn , rúyuàn qiánwǎng Zhōngguó míngxiào liúxué .",
            "他凭借过硬的学业成绩获得了全额奖学金，如愿前往中国名校留学。",
            is_listening=True
        ),
        # 6. Sentence Choice: 留学
        make_sentence_choice(
            "u55_s4_p2_q6",
            "Pengalaman belajar di luar negeri memperluas wawasan internasionalnya.",
            "留学 经历 开阔 了 他的 国际 视野 。",
            "Liúxué jīnglì kāikuò le tāde guójì shìyě .",
            "学校 食堂 今天 准备 了 丰盛 午餐 。",
            "Xuéxiào shítáng jīntiān zhǔnbèi le fēngshèng wǔcān .",
            "弟弟 喜欢 在 周末 骑 自行车 游玩 。",
            "Dìdi xǐhuan zài zhōumò qí zìxíngchē yóuwán .",
            "留学经历开阔了他的国际视野。"
        ),
        # 7. Picture Choice: 留学
        make_picture_choice(
            "u55_s4_p2_q7", "留学", "liúxué", "studi luar negeri", "u55_s4_p2_opt7",
            [
                ("studi luar negeri", "ic_tour_passport_abroad", True),
                ("peduli", "art_rel_care", False),
                ("nenek", "art_fam_grandmother", False),
                ("dingin", "ic_weather_cold", False),
            ]
        ),
        # 8. Pinyin Keyboard: 留学
        make_pinyin_keyboard("u55_s4_p2_q8", "留学", "liúxué", "belajar di luar negeri", "liuxue"),
        # 9. Sentence Builder: 先
        make_sentence_builder(
            "u55_s4_p2_q9", "Susun kalimat berikut",
            "Mari kita selesaikan tugas utama dulu, kemudian membantu teman lain.",
            "我们 先 完成 主要 任务 ， 然后 帮助 别人 。",
            "Wǒmen xiān wánchéng zhǔyào rènwu , ránhòu bāngzhù biérén .",
            "我们先完成主要任务，然后帮助别人。"
        ),
        # 10. Match Pairs Review Stage 4
        make_match_pairs(
            "u55_s4_p2_q10", "u55_s4_p2_m10",
            [
                ("才", "cái", "barulah"),
                ("又", "yòu", "lagi"),
                ("先", "xiān", "lebih dulu"),
                ("留学", "liúxué", "studi luar negeri"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Duta Global Pelajar, Rentang Waktu, Keragaman & Evaluasi Akbar HSK 3 (留学生, 不久, 不同, 别的)
# =========================================================================
stages[5] = {
    "p1": [
        # 1. Picture Choice: 留学生
        make_picture_choice(
            "u55_s5_p1_q1", "留学生", "liúxuéshēng", "mahasiswa asing", "u55_s5_p1_opt1",
            [
                ("mahasiswa asing", "ic_edu_college_student", True),
                ("hujan", "ic_weather_rain", False),
                ("kakek", "art_fam_grandfather", False),
                ("rumah", "art_fam_home", False),
            ]
        ),
        # 2. Sentence Builder: 留学生
        make_sentence_builder(
            "u55_s5_p1_q2", "Susun kalimat berikut",
            "Para pelajar internasional berkumpul bersama merayakan Festival Pertengahan Musim Gugur.",
            "各国 留学生 欢聚一堂 ， 共同 欢度 中秋 佳节 。",
            "Gèguó liúxuéshēng huānjùyìtáng , gòngtóng huāndù Zhōngqiū jiājié .",
            "来自五湖四海的国际留学生欢聚一堂，共同欢度浓郁温馨的中秋佳节。"
        ),
        # 3. Match Pairs: 留学生 & 不久
        make_match_pairs(
            "u55_s5_p1_q3", "u55_s5_p1_m3",
            [
                ("留学生", "liúxuéshēng", "pelajar internasional"),
                ("不久", "bùjiǔ", "tidak lama kemudian"),
                ("校园", "xiàoyuán", "lingkungan kampus"),
                ("融入", "róngrù", "berbaur menyatu"),
            ]
        ),
        # 4. Pinyin Keyboard: 留学生
        make_pinyin_keyboard("u55_s5_p1_q4", "留学生", "liúxuéshēng", "mahasiswa asing / pelajar internasional", "liuxuesheng"),
        # 5. Listening Sentence Builder (Rule 10): 不久
        make_sentence_builder(
            "u55_s5_p1_q5", "Apa yang Anda dengar?",
            "Tidak lama setelah meninggalkan kampung halaman, dia cepat beradaptasi dengan kampus baru.",
            "离开 故土 不久 ， 他 迅速 融入 了 校园 生活 。",
            "Líkāi gùtǔ bùjiǔ , tā xùnsù róngrù le xiàoyuán shēnghuó .",
            "离开故土不久，他凭借坚韧不拔的毅力迅速融入了全新的校园生活。",
            is_listening=True
        ),
        # 6. Sentence Choice: 不久
        make_sentence_choice(
            "u55_s5_p1_q6",
            "Tidak lama lagi kita akan menuntaskan seluruh pelajaran HSK tingkat tiga.",
            "不久 之后 ， 我们 就 将 完成 全部 三级 课程 。",
            "Bùjiǔ zhīhòu , wǒmen jiù jiāng wánchéng quánbù sānjí kèchéng .",
            "上个 周末 ， 大家 一起 参观 了 古老 长城 。",
            "Shànggè zhōumò , dàjiā yìqǐ cānguān le gǔlǎo Chángchéng .",
            "今天 中午 ， 食堂 供应 了 热腾腾 的 饺子 。",
            "Jīntiān zhōngwǔ , shítáng gōngyìng le rèténgténg de jiǎozi .",
            "不久之后，我们就将完成全部三级课程。"
        ),
        # 7. Picture Choice: 不久
        make_picture_choice(
            "u55_s5_p1_q7", "不久", "bùjiǔ", "sebentar lagi", "u55_s5_p1_opt7",
            [
                ("sebentar lagi", "ic_hourglass_duration", True),
                ("guru", "art_person_guru", False),
                ("dokter", "art_person_dokter", False),
                ("cerah", "ic_weather_sunny_clear", False),
            ]
        ),
        # 8. Pinyin Keyboard: 不久
        make_pinyin_keyboard("u55_s5_p1_q8", "不久", "bùjiǔ", "tidak lama kemudian / waktu singkat", "bujiu"),
        # 9. Sentence Builder: 留学生
        make_sentence_builder(
            "u55_s5_p1_q9", "Susun kalimat berikut",
            "Banyak pelajar asing dari berbagai negara belajar budaya Tiongkok di sini.",
            "许多 外国 留学生 在 这里 学习 中国 文化 。",
            "Xǔduō wàiguó liúxuéshēng zài zhèlǐ xuéxí Zhōngguó wénhuà .",
            "许多外国留学生在这里学习中国文化。"
        ),
        # 10. Match Pairs Review
        make_match_pairs(
            "u55_s5_p1_q10", "u55_s5_p1_m10",
            [
                ("留学生", "liúxuéshēng", "mahasiswa asing"),
                ("不久", "bùjiǔ", "tak lama lagi"),
                ("文化", "wénhuà", "kebudayaan"),
                ("生活", "shēnghuó", "kehidupan"),
            ]
        ),
    ],
    "p2": [
        # 1. Picture Choice: 不同
        make_picture_choice(
            "u55_s5_p2_q1", "不同", "bùtóng", "berbeda ragam", "u55_s5_p2_opt1",
            [
                ("berbeda ragam", "ic_log_contrast_switch", True),
                ("anak perempuan", "art_child_girl", False),
                ("kereta", "ic_trans_train", False),
                ("jam", "ic_clock_analog", False),
            ]
        ),
        # 2. Sentence Builder: 不同
        make_sentence_builder(
            "u55_s5_p2_q2", "Susun kalimat berikut",
            "Menghormati perbedaan budaya antar peradaban yang berbeda adalah sikap mulia.",
            "尊重 不同 文明 的 文化 差异 是 必备 素养 。",
            "Zūnzhòng bùtóng wénmíng de wénhuà chāyì shì bìbèi sùyǎng .",
            "尊重并包容不同文明之间的文化差异是现代公民必备的崇高素养。"
        ),
        # 3. Match Pairs: 不同 & 别的
        make_match_pairs(
            "u55_s5_p2_q3", "u55_s5_p2_m3",
            [
                ("不同", "bùtóng", "berbeda / beragam"),
                ("别的", "biéde", "yang lain"),
                ("参考书", "cānkǎoshū", "buku referensi"),
                ("尊重", "zūnzhòng", "menghormati"),
            ]
        ),
        # 4. Pinyin Keyboard: 不同
        make_pinyin_keyboard("u55_s5_p2_q4", "不同", "bù tóng", "berbeda / ketidaksamaan", "butong"),
        # 5. Listening Sentence Builder (Rule 10): 别的
        make_sentence_builder(
            "u55_s5_p2_q5", "Apa yang Anda dengar?",
            "Selain menyelesaikan tugas kelas, siswa juga boleh membaca buku referensi lain.",
            "除了 完成 作业 之外 ， 还 可以 阅读 别的 参考书 。",
            "Chúle wánchéng zuòyè zhīwài , hái kěyǐ yuèdú biéde cānkǎoshū .",
            "除了按时高质量完成课堂作业之外，有余力的同学还可阅读别的参考书。",
            is_listening=True
        ),
        # 6. Sentence Choice: Grand Sintesis HSK 3 (别的 + 不同)
        make_sentence_choice(
            "u55_s5_p2_q6",
            "Apakah kamu masih punya saran lain untuk meningkatkan efisiensi belajar?",
            "关于 提高 学习 效率 ， 你 还有 别的 建议 吗 ？",
            "Guānyú tígāo xuéxí xiàolǜ , nǐ háiyǒu biéde jiànyì ma ?",
            "昨天 下午 公园 里 开满 了 美丽 的 鲜花 。",
            "Zuótiān xiàwǔ gōngyuán lǐ kāimǎn le měilì de xiānhuā .",
            "这趟 列车 预计 晚上 九点 准时 抵达 北京站 。",
            "Zhètàng lièchē yùjì wǎnshang jiǔdiǎn zhǔnshí dǐdá Běijīngzhàn .",
            "关于提高学习效率，你还有别的建议吗？"
        ),
        # 7. Picture Choice: 别的
        make_picture_choice(
            "u55_s5_p2_q7", "别的", "biéde", "yang lain", "u55_s5_p2_opt7",
            [
                ("yang lain", "ic_edu_book_volume", True),
                ("piala", "ic_trophy_celebration", False),
                ("anak laki-laki", "art_child_boy", False),
                ("salju", "ic_weather_snow", False),
            ]
        ),
        # 8. Pinyin Keyboard: 别的
        make_pinyin_keyboard("u55_s5_p2_q8", "别的", "biéde", "yang lain / hal lain", "biede"),
        # 9. Sentence Builder: Grand Sintesis HSK 3 Mastery
        make_sentence_builder(
            "u55_s5_p2_q9", "Susun kalimat berikut",
            "Selamat! Kamu sudah menuntaskan lima ratus kosakata HSK tiga dengan gemilang.",
            "祝贺 你 圆满 完成 了 全部 汉语 三级 学习 ！",
            "Zhùhè nǐ yuánmǎn wánchéng le quánbù Hànyǔ sānjí xuéxí !",
            "祝贺你圆满完成了全部汉语三级学习！"
        ),
        # 10. Match Pairs Grand Finale Review Bab 55 & HSK 3
        make_match_pairs(
            "u55_s5_p2_q10", "u55_s5_p2_m10",
            [
                ("主要", "zhǔyào", "utama pokok"),
                ("一直", "yìzhí", "terus-menerus"),
                ("不同", "bùtóng", "berbeda"),
                ("别的", "biéde", "yang lain"),
            ]
        ),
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
    file_path = os.path.join(base_dir, f"Bab55Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab55Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab55Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"

    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 55 Stage 1 to 5 data files generated successfully!")
