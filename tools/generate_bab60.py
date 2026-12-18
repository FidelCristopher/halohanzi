#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for HaloHanzi Bab 60 Kotlin Data Files (Stage 1 to Stage 5)
BAB 60 (HSK 4): Komunikasi, Diskusi & Ekspresi Pendapat (沟通对话、观点表达与交流)
Strictly complies with docs/EXERCISE_CONTRACT.md (Rules 1-16):
- Rule 8: Zero duplicate iconRes within any PICTURE_CHOICE exercise
- Rule 10: Listening exercises ("Apa yang Anda dengar?") set illustrationRes = 0
- Rule 13 & 14: Zero emoji (""), zero generic placeholders, 100% 2D cartoon art_* assets
- Rule 15: 100% original HaloHanzi naming and comments
- Rule 16: Clean wordChips (no stray punctuation chips) and exact 1:1 Hanzi-Pinyin symmetry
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
    for tok in h_tokens:
        assert tok not in {"，", "。", "？", "！", ",", ".", "?", "!"}, f"Stray punctuation chip '{tok}' in {ex_id}"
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
    assert len(drawables) == len(set(drawables)), f"Rule 8 duplicate drawable in {ex_id}: {drawables}"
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
# STAGE 1: Fondasi Kosakata Inti Bab 60 (表示, 表扬, 答应, 答)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u60_s1_p1_q1", "表示", "biǎoshì", "menyatakan", "u60_s1_p1_opt1",
            [
                ("menyatakan", "art_two_friends", True),
                ("hujan", "art_weather_rain", False),
                ("kereta", "art_trans_train", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u60_s1_p1_q2", "Susun kalimat berikut",
            "Dia menyatakan rasa terima kasih yang tulus kepada semua orang.",
            "她 向 大家 表示 真诚 的 感谢",
            "Tā xiàng dàjiā biǎoshì zhēnchéng de gǎnxiè",
            "她向大家表示真诚的感谢。"
        ),
        make_match_pairs(
            "u60_s1_p1_q3", "u60_s1_p1_m3",
            [
                ("表示", "biǎoshì", "menyatakan / ungkapkan"),
                ("表扬", "biǎoyáng", "memuji"),
                ("进步", "jìnbù", "kemajuan"),
                ("真诚", "zhēnchéng", "tulus ikhlas"),
            ]
        ),
        make_pinyin_keyboard("u60_s1_p1_q4", "表示", "biǎoshì", "mengungkapkan / menyatakan", "biaoshi"),
        make_sentence_builder(
            "u60_s1_p1_q5", "Apa yang Anda dengar?",
            "Guru memuji kemajuan pesat yang diraihnya semester ini.",
            "老师 表扬 了 他 这 学期 的 进步",
            "Lǎoshī biǎoyáng le tā zhè xuéqī de jìnbù",
            "老师表扬了他这学期的进步。",
            is_listening=True
        ),
        make_sentence_choice(
            "u60_s1_p1_q6",
            "Semua anggota tim menyatakan dukungan penuh terhadap rencana baru ini.",
            "全体 成员 都 表示 支持 这个 新 计划",
            "Quántǐ chéngyuán dōu biǎoshì zhīchí zhège xīn jìhuà",
            "全班 同学 都 打算 参观 那座 古 公园",
            "Quánbān tóngxué dōu dǎsuàn cānguān nàzuò gǔ gōngyuán",
            "今天 早上 天气 十分 暖和 适合 出 门",
            "Jīntiān zǎoshang tiānqì shífēn nuǎnhuo shìhé chū mén",
            "全体成员都表示支持这个新计划。"
        ),
        make_picture_choice(
            "u60_s1_p1_q7", "表扬", "biǎoyáng", "memuji", "u60_s1_p1_opt7",
            [
                ("memuji", "art_trophy_celebration", True),
                ("mobil", "art_trans_car", False),
                ("hotel", "art_tour_hotel", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_pinyin_keyboard("u60_s1_p1_q8", "表扬", "biǎoyáng", "memuji", "biaoyang"),
        make_sentence_builder(
            "u60_s1_p1_q9", "Susun kalimat berikut",
            "Mendapat pujian dari pelatih membuatnya semakin percaya diri.",
            "受到 教练 的 表扬 他 更加 自信 了",
            "Shòudào jiàoliàn de biǎoyáng tā gèngjiā zìxìn le",
            "受到教练的表扬，他更加自信了。"
        ),
        make_match_pairs(
            "u60_s1_p1_q10", "u60_s1_p1_m10",
            [
                ("表示", "biǎoshì", "menyatakan"),
                ("表扬", "biǎoyáng", "memuji"),
                ("支持", "zhīchí", "mendukung"),
                ("自信", "zìxìn", "percaya diri"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u60_s1_p2_q1", "答应", "dāying", "menyetujui", "u60_s1_p2_opt1",
            [
                ("menyetujui", "art_rel_care", True),
                ("jam", "art_time_clock", False),
                ("dingin", "art_weather_cold", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_sentence_builder(
            "u60_s1_p2_q2", "Susun kalimat berikut",
            "Hal yang sudah dijanjikan kepada orang lain wajib ditepati.",
            "答应 别人 的 事情 必须 做到",
            "Dāying biérén de shìqing bìxū zuòdào",
            "答应别人的事情必须做到。"
        ),
        make_match_pairs(
            "u60_s1_p2_q3", "u60_s1_p2_m3",
            [
                ("答应", "dāying", "menyetujui / berjanji"),
                ("答", "dá", "menjawab"),
                ("请求", "qǐngqiú", "permintaan"),
                ("准确", "zhǔnquè", "tepat akurat"),
            ]
        ),
        make_pinyin_keyboard("u60_s1_p2_q4", "答应", "dāying", "menyetujui / berjanji", "daying"),
        make_sentence_builder(
            "u60_s1_p2_q5", "Apa yang Anda dengar?",
            "Dia menjawab pertanyaan guru dengan cepat dan tepat.",
            "她 很快 答 对 了 老师 的 问题",
            "Tā hěnkuài dá duì le lǎoshī de wèntí",
            "她很快答对了老师的问题。",
            is_listening=True
        ),
        make_sentence_choice(
            "u60_s1_p2_q6",
            "Dia dengan senang hati menyetujui permintaan bantuan kami.",
            "他 愉快 地 答应 了 我们 的 请求",
            "Tā yúkuài de dāying le wǒmen de qǐngqiú",
            "她 仔细 地 整理 了 桌面 的 文件",
            "Tā zǐxì de zhěnglǐ le zhuōmiàn de wénjiàn",
            "我 提前 十分钟 到达 了 火车 车站",
            "Wǒ tíqián shífēnzhōng dàodá le huǒchē chēzhàn",
            "他愉快地答应了我们的请求。"
        ),
        make_picture_choice(
            "u60_s1_p2_q7", "答", "dá", "menjawab", "u60_s1_p2_opt7",
            [
                ("menjawab", "art_edu_classroom", True),
                ("bunga", "art_nature_flower", False),
                ("sepatu", "art_cloth_shoes", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_pinyin_keyboard("u60_s1_p2_q8", "答", "dá", "menjawab / membalas", "da"),
        make_sentence_builder(
            "u60_s1_p2_q9", "Susun kalimat berikut",
            "Setiap soal di ujian kali ini dia jawab dengan benar.",
            "这次 考试 每道 题 他 都 答 对 了",
            "Zhècì kǎoshì měidào tí tā dōu dá duì le",
            "这次考试每道题他都答对了。"
        ),
        make_match_pairs(
            "u60_s1_p2_q10", "u60_s1_p2_m10",
            [
                ("表示", "biǎoshì", "menyatakan"),
                ("表扬", "biǎoyáng", "memuji"),
                ("答应", "dāying", "menyetujui"),
                ("答", "dá", "menjawab"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 60 (答案, 回复, 建议, 接受)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u60_s2_p1_q1", "答案", "dá’àn", "jawaban", "u60_s2_p1_opt1",
            [
                ("jawaban", "art_edu_exam_test", True),
                ("tidur", "art_action_sleep", False),
                ("roti", "art_food_bread", False),
                ("payung", "art_cloth_umbrella", False),
            ]
        ),
        make_sentence_builder(
            "u60_s2_p1_q2", "Susun kalimat berikut",
            "Silakan periksa kembali apakah jawaban soal ini sudah tepat.",
            "请 检查 这道 题 的 答案 是否 正确",
            "Qǐng jiǎnchá zhèdào tí de dá’àn shìfǒu zhèngquè",
            "请检查这道题的答案是否正确。"
        ),
        make_match_pairs(
            "u60_s2_p1_q3", "u60_s2_p1_m3",
            [
                ("答案", "dá’àn", "jawaban / solusi"),
                ("回复", "huífù", "membalas pesan"),
                ("邮件", "yóujiàn", "surel / email"),
                ("及时", "jíshí", "tepat waktu"),
            ]
        ),
        make_pinyin_keyboard("u60_s2_p1_q4", "答案", "dá’àn", "jawaban / solusi", "daan"),
        make_sentence_builder(
            "u60_s2_p1_q5", "Apa yang Anda dengar?",
            "Setelah menerima surel itu, saya langsung membalasnya tepat waktu.",
            "收到 邮件 后 我 及时 回复 了 对方",
            "Shōudào yóujiàn hòu wǒ jíshí huífù le duìfāng",
            "收到邮件后，我及时回复了对方。",
            is_listening=True
        ),
        make_sentence_choice(
            "u60_s2_p1_q6",
            "Setelah berdiskusi panjang, akhirnya kami menemukan jawaban terbaik.",
            "经过 认真 讨论 我们 找到 了 最佳 答案",
            "Jīngguò rènzhēn tǎolùn wǒmen zhǎodào le zuìjiā dá’àn",
            "乘坐 高速 列车 大家 到达 了 美丽 海边",
            "Chéngzuò gāosù lièchē dàjiā dàodá le měilì hǎibiān",
            "周末 下午 孩子 们 去 公园 放 风筝",
            "Zhōumò xiàwǔ háizi men qù gōngyuán fàng fēngzheng",
            "经过认真讨论，我们找到了最佳答案。"
        ),
        make_picture_choice(
            "u60_s2_p1_q7", "回复", "huífù", "membalas", "u60_s2_p1_opt7",
            [
                ("membalas", "art_work_office", True),
                ("kursi", "art_fam_chair", False),
                ("kakek", "art_fam_grandfather", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_pinyin_keyboard("u60_s2_p1_q8", "回复", "huífù", "membalas", "huifu"),
        make_sentence_builder(
            "u60_s2_p1_q9", "Susun kalimat berikut",
            "Tolong balas pesan singkat saya begitu kamu melihatnya.",
            "看到 短信 后 请 尽快 回复 我",
            "Kàndào duǎnxìn hòu qǐng jǐnkuài huífù wǒ",
            "看到短信后请尽快回复我。"
        ),
        make_match_pairs(
            "u60_s2_p1_q10", "u60_s2_p1_m10",
            [
                ("答案", "dá’àn", "jawaban"),
                ("回复", "huífù", "membalas"),
                ("短信", "duǎnxìn", "pesan singkat"),
                ("正确", "zhèngquè", "benar tepat"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u60_s2_p2_q1", "建议", "jiànyì", "menyarankan", "u60_s2_p2_opt1",
            [
                ("menyarankan", "art_person_guru", True),
                ("dokter", "art_person_dokter", False),
                ("mi", "art_food_noodles", False),
                ("tas", "art_cloth_bag", False),
            ]
        ),
        make_sentence_builder(
            "u60_s2_p2_q2", "Susun kalimat berikut",
            "Saya menyarankan kita berangkat lebih awal agar tidak macet.",
            "我 建议 大家 提前 出发 避免 堵车",
            "Wǒ jiànyì dàjiā tíqián chūfā bìmiǎn dǔchē",
            "我建议大家提前出发，避免堵车。"
        ),
        make_match_pairs(
            "u60_s2_p2_q3", "u60_s2_p2_m3",
            [
                ("建议", "jiànyì", "saran / menyarankan"),
                ("接受", "jiēshòu", "menerima"),
                ("宝贵", "bǎoguì", "sangat berharga"),
                ("邀请", "yāoqǐng", "undangan"),
            ]
        ),
        make_pinyin_keyboard("u60_s2_p2_q4", "建议", "jiànyì", "saran / menyarankan", "jianyi"),
        make_sentence_builder(
            "u60_s2_p2_q5", "Apa yang Anda dengar?",
            "Dengan rendah hati dia menerima saran berharga dari rekan-rekannya.",
            "他 虚心 接受 了 同事 的 宝贵 建议",
            "Tā xūxīn jiēshòu le tóngshì de bǎoguì jiànyì",
            "他虚心接受了同事的宝贵建议。",
            is_listening=True
        ),
        make_sentence_choice(
            "u60_s2_p2_q6",
            "Saran yang kamu ajukan dalam rapat tadi sangat bermanfaat.",
            "你 在 会上 提出 的 建议 非常 实用",
            "Nǐ zài huìshàng tíchū de jiànyì fēicháng shíyòng",
            "她 在 书店 买来 的 画册 非常 精美",
            "Tā zài shūdiàn mǎilái de huàcè fēicháng jīngměi",
            "他 在 赛场 表现 的 技术 非常 熟练",
            "Tā zài sàichǎng biǎoxiàn de jìshù fēicháng shúliàn",
            "你在会上提出的建议非常实用。"
        ),
        make_picture_choice(
            "u60_s2_p2_q7", "接受", "jiēshòu", "menerima", "u60_s2_p2_opt7",
            [
                ("menerima", "art_two_friends", True),
                ("cerah", "art_weather_sunny", False),
                ("tiket", "art_tour_flight_ticket", False),
                ("sepak bola", "art_sport_soccer", False),
            ]
        ),
        make_pinyin_keyboard("u60_s2_p2_q8", "接受", "jiēshòu", "menerima", "jieshou"),
        make_sentence_builder(
            "u60_s2_p2_q9", "Susun kalimat berikut",
            "Dia dengan gembira menerima undangan wawancara dari perusahaan itu.",
            "她 欣然 接受 了 公司 的 面试 邀请",
            "Tā xīnrán jiēshòu le gōngsī de miànshì yāoqǐng",
            "她欣然接受了公司的面试邀请。"
        ),
        make_match_pairs(
            "u60_s2_p2_q10", "u60_s2_p2_m10",
            [
                ("答案", "dá’àn", "jawaban"),
                ("回复", "huífù", "membalas"),
                ("建议", "jiànyì", "menyarankan"),
                ("接受", "jiēshòu", "menerima"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 60 (解释, 拒绝, 批评, 说明)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u60_s3_p1_q1", "解释", "jiěshì", "menjelaskan", "u60_s3_p1_opt1",
            [
                ("menjelaskan", "art_edu_classroom", True),
                ("mandi", "art_clean_bath", False),
                ("rok", "art_cloth_skirt", False),
                ("air", "art_food_water", False),
            ]
        ),
        make_sentence_builder(
            "u60_s3_p1_q2", "Susun kalimat berikut",
            "Tolong dengarkan saya menjelaskan alasan keterlambatan hari ini.",
            "请 听 我 解释 今天 迟到 的 原因",
            "Qǐng tīng wǒ jiěshì jīntiān chídào de yuányīn",
            "请听我解释今天迟到的原因。"
        ),
        make_match_pairs(
            "u60_s3_p1_q3", "u60_s3_p1_m3",
            [
                ("解释", "jiěshì", "menjelaskan"),
                ("拒绝", "jùjué", "menolak"),
                ("礼貌", "lǐmào", "sopan santun"),
                ("清楚", "qīngchu", "jelas terang"),
            ]
        ),
        make_pinyin_keyboard("u60_s3_p1_q4", "解释", "jiěshì", "menjelaskan / menafsirkan", "jieshi"),
        make_sentence_builder(
            "u60_s3_p1_q5", "Apa yang Anda dengar?",
            "Dia dengan sopan menolak permintaan yang tidak masuk akal itu.",
            "她 礼貌 地 拒绝 了 那个 不合理 请求",
            "Tā lǐmào de jùjué le nàge bùhélǐ qǐngqiú",
            "她礼貌地拒绝了那个不合理请求。",
            is_listening=True
        ),
        make_sentence_choice(
            "u60_s3_p1_q6",
            "Guru menjelaskan makna ungkapan ini dengan sangat jelas.",
            "老师 把 这个 词语 解释 得 非常 清楚",
            "Lǎoshī bǎ zhège cíyǔ jiěshì de fēicháng qīngchu",
            "妈妈 把 客厅 房间 打扫 得 非常 干净",
            "Māma bǎ kètīng fángjiān dǎsǎo de fēicháng gānjìng",
            "厨师 把 今晚 饭菜 做 得 非常 美味",
            "Chúshī bǎ jīnwǎn fàncài zuò de fēicháng měiwèi",
            "老师把这个词语解释得非常清楚。"
        ),
        make_picture_choice(
            "u60_s3_p1_q7", "拒绝", "jùjué", "menolak", "u60_s3_p1_opt7",
            [
                ("menolak", "art_pos_out", True),
                ("kamar", "art_fam_room", False),
                ("cangkir", "art_food_cup", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_pinyin_keyboard("u60_s3_p1_q8", "拒绝", "jùjué", "menolak", "jujue"),
        make_sentence_builder(
            "u60_s3_p1_q9", "Susun kalimat berikut",
            "Karena jadwal padat dia terpaksa menolak undangan tersebut.",
            "由于 时间 紧张 他 只好 拒绝 邀请",
            "Yóuyú shíjiān jǐnzhāng tā zhǐhǎo jùjué yāoqǐng",
            "由于时间紧张，他只好拒绝邀请。"
        ),
        make_match_pairs(
            "u60_s3_p1_q10", "u60_s3_p1_m10",
            [
                ("解释", "jiěshì", "menjelaskan"),
                ("拒绝", "jùjué", "menolak"),
                ("原因", "yuányīn", "penyebab alasan"),
                ("词语", "cíyǔ", "kosakata frasa"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u60_s3_p2_q1", "批评", "pīpíng", "mengkritik", "u60_s3_p2_opt1",
            [
                ("mengkritik", "art_work_gentleman", True),
                ("musik", "art_digi_music_sing", False),
                ("mantel", "art_cloth_coat", False),
                ("panas", "art_weather_hot", False),
            ]
        ),
        make_sentence_builder(
            "u60_s3_p2_q2", "Susun kalimat berikut",
            "Kritik yang membangun membantu kita memperbaiki kekurangan diri.",
            "善意 的 批评 能 帮助 我们 改正 缺点",
            "Shànyì de pīpíng néng bāngzhù wǒmen gǎizhèng quēdiǎn",
            "善意的批评能帮助我们改正缺点。"
        ),
        make_match_pairs(
            "u60_s3_p2_q3", "u60_s3_p2_m3",
            [
                ("批评", "pīpíng", "mengkritik / kritik"),
                ("说明", "shuōmíng", "menjelaskan / bukti"),
                ("缺点", "quēdiǎn", "kekurangan"),
                ("情况", "qíngkuàng", "situasi kondisi"),
            ]
        ),
        make_pinyin_keyboard("u60_s3_p2_q4", "批评", "pīpíng", "mengkritik", "piping"),
        make_sentence_builder(
            "u60_s3_p2_q5", "Apa yang Anda dengar?",
            "Fakta ini membuktikan bahwa metode latihan kita sangat efektif.",
            "这个 事实 说明 我们 的 方法 很 有效",
            "Zhège shìshí shuōmíng wǒmen de fāngfǎ hěn yǒuxiào",
            "这个事实说明我们的方法很有效。",
            is_listening=True
        ),
        make_sentence_choice(
            "u60_s3_p2_q6",
            "Harap baca buku petunjuk secara teliti sebelum menggunakan alat ini.",
            "使用 设备 前 请 仔细 阅读 说明 书",
            "Shǐyòng shèbèi qián qǐng zǐxì yuèdú shuōmíng shū",
            "进入 考场 前 请 按时 出示 准考 证",
            "Jìnrù kǎochǎng qián qǐng ànshí chūshì zhǔnkǎo zhèng",
            "离开 房间 前 请 记得 关闭 空调 灯",
            "Líkāi fángjiān qián qǐng jìde guānbì kōngtiáo dēng",
            "使用设备前请仔细阅读说明书。"
        ),
        make_picture_choice(
            "u60_s3_p2_q7", "说明", "shuōmíng", "penjelasan", "u60_s3_p2_opt7",
            [
                ("penjelasan", "art_edu_book_chinese", True),
                ("sekolah", "art_edu_school", False),
                ("kereta", "art_trans_train", False),
                ("kemeja", "art_cloth_shirt", False),
            ]
        ),
        make_pinyin_keyboard("u60_s3_p2_q8", "说明", "shuōmíng", "menjelaskan / petunjuk", "shuoming"),
        make_sentence_builder(
            "u60_s3_p2_q9", "Susun kalimat berikut",
            "Tolong jelaskan kondisi sebenarnya kepada ketua tim.",
            "请 向 组长 说明 真实 的 情况",
            "Qǐng xiàng zǔzhǎng shuōmíng zhēnshí de qíngkuàng",
            "请向组长说明真实的情况。"
        ),
        make_match_pairs(
            "u60_s3_p2_q10", "u60_s3_p2_m10",
            [
                ("解释", "jiěshì", "menjelaskan"),
                ("拒绝", "jùjué", "menolak"),
                ("批评", "pīpíng", "mengkritik"),
                ("说明", "shuōmíng", "penjelasan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 60 (谈, 讨论, 提, 提到)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u60_s4_p1_q1", "谈", "tán", "berbincang", "u60_s4_p1_opt1",
            [
                ("berbincang", "art_rel_neighbor", True),
                ("nenek", "art_fam_grandmother", False),
                ("hujan", "art_weather_rain", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u60_s4_p1_q2", "Susun kalimat berikut",
            "Sore ini kami duduk minum teh sambil berbincang tentang rencana masa depan.",
            "下午 我们 喝茶 谈 了 未来 的 计划",
            "Xiàwǔ wǒmen hēchá tán le wèilái de jìhuà",
            "下午我们喝茶谈了未来的计划。"
        ),
        make_match_pairs(
            "u60_s4_p1_q3", "u60_s4_p1_m3",
            [
                ("谈", "tán", "berbicara / berbincang"),
                ("讨论", "tǎolùn", "berdiskusi"),
                ("话题", "huàtí", "topik bahasan"),
                ("方案", "fāng’àn", "rancangan solusi"),
            ]
        ),
        make_pinyin_keyboard("u60_s4_p1_q4", "谈", "tán", "berbicara / berdiskusi", "tan"),
        make_sentence_builder(
            "u60_s4_p1_q5", "Apa yang Anda dengar?",
            "Di ruang rapat semua orang sedang berdiskusi hangat tentang rencana baru.",
            "大家 正在 会议室 热烈 讨论 新 方案",
            "Dàjiā zhèngzài huìyìshì rèliè tǎolùn xīn fāng’àn",
            "大家正在会议室热烈讨论新方案。",
            is_listening=True
        ),
        make_sentence_choice(
            "u60_s4_p1_q6",
            "Topik ini sangat menarik sehingga layak kita diskusikan bersama.",
            "这个 话题 很 有趣 值得 我们 一起 讨论",
            "Zhège huàtí hěn yǒuqù zhídé wǒmen yìqǐ tǎolùn",
            "这座 山峰 很 壮观 适合 大家 周末 攀登",
            "Zhèzuò shānfēng hěn zhuàngguān shìhé dàjiā zhōumò pāndēng",
            "这家 饭馆 很 实惠 方便 大家 中午 用餐",
            "Zhèjiā fànguǎn hěn shíhuì fāngbiàn dàjiā zhōngwǔ yòngcān",
            "这个话题很有趣，值得我们一起讨论。"
        ),
        make_picture_choice(
            "u60_s4_p1_q7", "讨论", "tǎolùn", "berdiskusi", "u60_s4_p1_opt7",
            [
                ("berdiskusi", "art_edu_classroom", True),
                ("mobil", "art_trans_car", False),
                ("sehat", "art_med_healthy", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_pinyin_keyboard("u60_s4_p1_q8", "讨论", "tǎolùn", "berdiskusi", "taolun"),
        make_sentence_builder(
            "u60_s4_p1_q9", "Susun kalimat berikut",
            "Saya ingin berbincang sebentar denganmu tentang tugas minggu depan.",
            "我 想 和 你 谈 一下 下周 的 工作",
            "Wǒ xiǎng hé nǐ tán yíxià xiàzhōu de gōngzuò",
            "我想和你谈一下下周的工作。"
        ),
        make_match_pairs(
            "u60_s4_p1_q10", "u60_s4_p1_m10",
            [
                ("谈", "tán", "berbincang"),
                ("讨论", "tǎolùn", "berdiskusi"),
                ("热烈", "rèliè", "hangat meriah"),
                ("未来", "wèilái", "masa depan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u60_s4_p2_q1", "提", "tí", "menjinjing", "u60_s4_p2_opt1",
            [
                ("menjinjing", "art_cloth_bag", True),
                ("melukis", "art_hobby_painting", False),
                ("kue", "art_food_cake", False),
                ("dingin", "art_weather_cold", False),
            ]
        ),
        make_sentence_builder(
            "u60_s4_p2_q2", "Susun kalimat berikut",
            "Dalam kelas hari ini siswa boleh mengajukan berbagai pertanyaan.",
            "今天 课堂 上 大家 可以 提 问题",
            "Jīntiān kètáng shang dàjiā kěyǐ tí wèntí",
            "今天课堂上大家可以提问题。"
        ),
        make_match_pairs(
            "u60_s4_p2_q3", "u60_s4_p2_m3",
            [
                ("提", "tí", "mengajukan / menjinjing"),
                ("提到", "tídào", "menyebutkan"),
                ("演讲", "yǎnjiǎng", "pidato"),
                ("行李", "xíngli", "barang bagasi"),
            ]
        ),
        make_pinyin_keyboard("u60_s4_p2_q4", "提", "tí", "mengangkat / menyebutkan", "ti"),
        make_sentence_builder(
            "u60_s4_p2_q5", "Apa yang Anda dengar?",
            "Dalam pidatonya dia menyebutkan pengalaman belajarnya di Tiongkok.",
            "他 在 演讲 中 提到 了 留学 经历",
            "Tā zài yǎnjiǎng zhōng tídào le liúxué jīnglì",
            "他在演讲中提到了留学经历。",
            is_listening=True
        ),
        make_sentence_choice(
            "u60_s4_p2_q6",
            "Artikel itu menyebutkan beberapa cara efektif menjaga kesehatan.",
            "文章 里 提到 了 几个 保持 健康 的 方法",
            "Wénzhāng lǐ tídào le jǐgè bǎochí jiànkāng de fāngfǎ",
            "公园 里 种植 了 许多 颜色 鲜艳 的 鲜花",
            "Gōngyuán lǐ zhòngzhí le xǔduō yánsè xiānyàn de xiānhuā",
            "图书馆 里 收藏 了 大量 珍贵 历史 的 资料",
            "Túshūguǎn lǐ shōucáng le dàliàng zhēnguì lìshǐ de zīliào",
            "文章里提到了几个保持健康的方法。"
        ),
        make_picture_choice(
            "u60_s4_p2_q7", "提到", "tídào", "menyebutkan", "u60_s4_p2_opt7",
            [
                ("menyebutkan", "art_edu_notebook", True),
                ("hotel", "art_tour_hotel", False),
                ("jam", "art_time_clock", False),
                ("payung", "art_cloth_umbrella", False),
            ]
        ),
        make_pinyin_keyboard("u60_s4_p2_q8", "提到", "tídào", "menyebutkan / merujuk", "tidao"),
        make_sentence_builder(
            "u60_s4_p2_q9", "Susun kalimat berikut",
            "Mari saya bantu menjinjing tas belanjaan yang berat ini.",
            "让 我 帮 您 提 这个 重 袋子 吧",
            "Ràng wǒ bāng nín tí zhège zhòng dàizi ba",
            "让我帮您提这个重袋子吧。"
        ),
        make_match_pairs(
            "u60_s4_p2_q10", "u60_s4_p2_m10",
            [
                ("谈", "tán", "berbincang"),
                ("讨论", "tǎolùn", "berdiskusi"),
                ("提", "tí", "mengajukan / menjinjing"),
                ("提到", "tídào", "menyebutkan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 60 (相反, 笑话, 意见, 重点)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u60_s5_p1_q1", "相反", "xiāngfǎn", "sebaliknya", "u60_s5_p1_opt1",
            [
                ("sebaliknya", "art_pos_up", True),
                ("teh", "art_food_tea", False),
                ("kereta", "art_trans_train", False),
                ("rok", "art_cloth_skirt", False),
            ]
        ),
        make_sentence_builder(
            "u60_s5_p1_q2", "Susun kalimat berikut",
            "Pandangan kedua orang itu terhadap masalah ini sepenuhnya berlawanan.",
            "他们 俩 对 这件事 的 看法 完全 相反",
            "Tāmen liǎ duì zhèjiànshì de kànfǎ wánquán xiāngfǎn",
            "他们俩对这件事的看法完全相反。"
        ),
        make_match_pairs(
            "u60_s5_p1_q3", "u60_s5_p1_m3",
            [
                ("相反", "xiāngfǎn", "berlawanan / sebaliknya"),
                ("笑话", "xiàohua", "lelucon / candaan"),
                ("幽默", "yōumò", "humoris"),
                ("看法", "kànfǎ", "pandangan"),
            ]
        ),
        make_pinyin_keyboard("u60_s5_p1_q4", "相反", "xiāngfǎn", "berlawanan / sebaliknya", "xiangfan"),
        make_sentence_builder(
            "u60_s5_p1_q5", "Apa yang Anda dengar?",
            "Dia sangat humoris dan sering menceritakan lelucon yang membuat semua tertawa.",
            "他 很 幽默 常 讲 笑话 逗 大家 开心",
            "Tā hěn yōumò cháng jiǎng xiàohua dòu dàjiā kāixīn",
            "他很幽默，常讲笑话逗大家开心。",
            is_listening=True
        ),
        make_sentence_choice(
            "u60_s5_p1_q6",
            "Kegagalan tidak membuatnya menyerah, sebaliknya membuatnya makin giat.",
            "失败 没 让 他 放弃 相反 更 努力 了",
            "Shībài méi ràng tā fàngqì xiāngfǎn gèng nǔlì le",
            "下雨 没 让 大家 回家 大家 躲进 屋 里",
            "Xiàyǔ méi ràng dàjiā huíjiā dàjiā duǒjìn wū lǐ",
            "比赛 刚 结束 观众 们 热烈 鼓掌 欢呼",
            "Bǐsài gāng jiéshù guānzhòng men rèliè gǔzhǎng huānhū",
            "失败没让他放弃，相反更努力了。"
        ),
        make_picture_choice(
            "u60_s5_p1_q7", "笑话", "xiàohua", "lelucon", "u60_s5_p1_opt7",
            [
                ("lelucon", "art_two_friends", True),
                ("kantor", "art_work_office", False),
                ("sepatu", "art_cloth_shoes", False),
                ("roti", "art_food_bread", False),
            ]
        ),
        make_pinyin_keyboard("u60_s5_p1_q8", "笑话", "xiàohua", "lelucon / candaan", "xiaohua"),
        make_sentence_builder(
            "u60_s5_p1_q9", "Susun kalimat berikut",
            "Saat berbicara bahasa asing jangan takut ditertawakan orang lain.",
            "说 外语 时 不要 怕 别人 笑话",
            "Shuō wàiyǔ shí búyào pà biérén xiàohua",
            "说外语时不要怕别人笑话。"
        ),
        make_match_pairs(
            "u60_s5_p1_q10", "u60_s5_p1_m10",
            [
                ("相反", "xiāngfǎn", "sebaliknya"),
                ("笑话", "xiàohua", "lelucon"),
                ("放弃", "fàngqì", "menyerah"),
                ("开心", "kāixīn", "gembira"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u60_s5_p2_q1", "意见", "yìjiàn", "pendapat", "u60_s5_p2_opt1",
            [
                ("pendapat", "art_work_gentleman", True),
                ("kakek", "art_fam_grandfather", False),
                ("tiket", "art_tour_flight_ticket", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_sentence_builder(
            "u60_s5_p2_q2", "Susun kalimat berikut",
            "Kami sangat terbuka menerima berbagai pendapat dan masukan Anda.",
            "我们 欢迎 大家 提出 宝贵 意见",
            "Wǒmen huānyíng dàjiā tíchū bǎoguì yìjiàn",
            "我们欢迎大家提出宝贵意见。"
        ),
        make_match_pairs(
            "u60_s5_p2_q3", "u60_s5_p2_m3",
            [
                ("意见", "yìjiàn", "pendapat / masukan"),
                ("重点", "zhòngdiǎn", "poin kunci / fokus"),
                ("复习", "fùxí", "mengulas kembali"),
                ("掌握", "zhǎngwò", "menguasai"),
            ]
        ),
        make_pinyin_keyboard("u60_s5_p2_q4", "意见", "yìjiàn", "pendapat / masukan", "yijian"),
        make_sentence_builder(
            "u60_s5_p2_q5", "Apa yang Anda dengar?",
            "Saat mengulas pelajaran menjelang ujian, kuasai dulu poin-poin kuncinya.",
            "考前 复习 要 先 掌握 重点 内容",
            "Kǎoqián fùxí yào xiān zhǎngwò zhòngdiǎn nèiróng",
            "考前复习要先掌握重点内容。",
            is_listening=True
        ),
        make_sentence_choice(
            "u60_s5_p2_q6",
            "Rapat hari ini berfokus membahas poin kunci peningkatan mutu layanan.",
            "今天 会议 重点 讨论 提高 服务 质量",
            "Jīntiān huìyì zhòngdiǎn tǎolùn tígāo fúwù zhìliàng",
            "明天 活动 计划 组织 参观 科技 展馆",
            "Míngtiān huódòng jìhuà zǔzhī cānguān kējì zhǎnguǎn",
            "昨天 下午 大家 一起 清理 社区 花园",
            "Zuótiān xiàwǔ dàjiā yìqǐ qīnglǐ shèqū huāyuán",
            "今天会议重点讨论提高服务质量。"
        ),
        make_picture_choice(
            "u60_s5_p2_q7", "重点", "zhòngdiǎn", "poin kunci", "u60_s5_p2_opt7",
            [
                ("poin kunci", "art_edu_study", True),
                ("hujan", "art_weather_rain", False),
                ("kursi", "art_fam_chair", False),
                ("air", "art_food_water", False),
            ]
        ),
        make_pinyin_keyboard("u60_s5_p2_q8", "重点", "zhòngdiǎn", "poin kunci / penekanan", "zhongdian"),
        make_sentence_builder(
            "u60_s5_p2_q9", "Susun kalimat berikut",
            "Dalam hal ini pendapat saya dan pendapatmu sepenuhnya sejalan.",
            "关于 这件事 我 和 你的 意见 一致",
            "Guānyú zhèjiànshì wǒ hé nǐde yìjiàn yízhì",
            "关于这件事，我和你的意见一致。"
        ),
        make_match_pairs(
            "u60_s5_p2_q10", "u60_s5_p2_m10",
            [
                ("建议", "jiànyì", "menyarankan"),
                ("讨论", "tǎolùn", "berdiskusi"),
                ("意见", "yìjiàn", "pendapat"),
                ("重点", "zhòngdiǎn", "poin kunci"),
            ]
        ),
    ]
}

base_dir = "/mnt/c/Users/Pongo/AndroidStudioProjects/halohanzi-part1/app/src/main/java/com/example/chineselearning/data/repository"

header = """package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption
"""

for s_num in range(1, 6):
    file_path = os.path.join(base_dir, f"Bab60Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab60Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab60Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"

    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 60 Stage 1 to 5 data files generated successfully!")
