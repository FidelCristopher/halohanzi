#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 106 Kotlin Data Files (Stage 1 to Stage 5)
NEW HSK 5 BAB 106: Seruan, Interjeksi & Nuansa Percakapan (语气感叹与日常应对)
Follows docs/EXERCISE_CONTRACT.md strictly (Rules 1-19):
- Rule 8: Zero duplicate iconRes within a single PICTURE_CHOICE exercise
- Rule 10: Listening exercises ("Apa yang Anda dengar?") MUST have illustrationRes = 0
- Rule 13 & 14: Zero emoji (""), zero generic placeholders, 100% art_*.webp
- Rule 15: Zero competitor/reference names
- Rule 16: Strict 1-to-1 token symmetry between targetHanzi and targetPinyin, clean wordChips
"""

import os

EXTRA_DISTRACTORS = [
    "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l", "m",
    "n", "q", "r", "s", "t", "w", "x", "y", "z", "c", "k", "p"
]


def make_keys(ans):
    ans_clean = ans.lower().strip()
    needed = [c for c in ans_clean if c.isalpha()]
    keys = list(dict.fromkeys(needed))
    for d in EXTRA_DISTRACTORS:
        if d not in keys:
            keys.append(d)
        if len(keys) >= 12:
            break
    return "listOf(" + ", ".join(f'"{k}"' for k in keys) + ")"


def check_tokens(h, p):
    h_tokens = [t for t in h.split() if t.strip()]
    p_tokens = [t for t in p.split() if t.strip()]
    assert len(h_tokens) == len(p_tokens), (
        f"Token mismatch: '{h}' ({len(h_tokens)}) vs '{p}' ({len(p_tokens)})"
    )
    for tok in h_tokens:
        assert tok not in {"。", "，", "？", "！", ".", ",", "?", "!"}, (
            f"Rule 16 violation: standalone punctuation token '{tok}' in '{h}'"
        )


def make_picture_choice(ex_id, hanzi, pinyin, translation, opt_prefix, options):
    drawables = [d for _, d, _ in options]
    assert len(drawables) == len(set(drawables)), f"Rule 8 duplicate drawable in {ex_id}: {drawables}"
    for d in drawables:
        assert d.startswith("art_"), f"Rule 14 violation in {ex_id}: {d} must start with art_"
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
    for h, p, t in pairs:
        assert len(t) <= 28, f"MatchPair translation too long ({len(t)} chars): '{t}' in {ex_id}"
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


stages = {
    # =========================================================================
    # STAGE 1: 哎, 哎呀, 唉, 采取
    # =========================================================================
    1: {
        "p1": [
            make_picture_choice(
                "u106_s1_p1_q1", "哎", "āi", "hei / oh", "u106_s1_p1_o1",
                [
                    ("hei / oh", "art_two_friends", True),
                    ("hujan", "art_weather_rain", False),
                    ("sepatu", "art_cloth_shoes", False),
                    ("kereta", "art_trans_train", False),
                ]
            ),
            make_sentence_builder(
                "u106_s1_p1_q2", "Susun kalimat berikut",
                "Hei, apakah kamu membawa buku Mandarin?",
                "哎 你 带 汉语 书 了 吗",
                "Āi nǐ dài Hànyǔ shū le ma",
                "哎，你带汉语书了吗？"
            ),
            make_match_pairs(
                "u106_s1_p1_q3", "u106_s1_p1_m1",
                [
                    ("哎", "āi", "hei / oh"),
                    ("哎呀", "āiyā", "ya ampun / ah"),
                    ("书包", "shūbāo", "tas sekolah"),
                    ("忘记", "wàngjì", "lupa"),
                ]
            ),
            make_pinyin_keyboard("u106_s1_p1_q4", "哎", "āi", "hei / oh", "ai"),
            make_sentence_builder(
                "u106_s1_p1_q5", "Apa yang Anda dengar?",
                "Ya ampun, saya lupa membawa payung hari ini.",
                "哎呀 我 今天 忘 带 雨伞 了",
                "Āiyā wǒ jīntiān wàng dài yǔsǎn le",
                "哎呀，我今天忘带雨伞了！",
                is_listening=True
            ),
            make_sentence_choice(
                "u106_s1_p1_q6", "Hei, tunggu sebentar, saya datang bersama kamu.",
                "哎 等 一下 我 跟 你 一起 去",
                "Āi děng yíxià wǒ gēn nǐ yìqǐ qù",
                "哎 等 一下 我 自己 先 回家 了",
                "Āi děng yíxià wǒ zìjǐ xiān huíjiā le",
                "哎 明天 上午 我们 再 去 公园",
                "Āi míngtiān shàngwǔ wǒmen zài qù gōngyuán",
                "哎，等一下，我跟你一起去。"
            ),
            make_picture_choice(
                "u106_s1_p1_q7", "哎呀", "āiyā", "ya ampun / kaget", "u106_s1_p1_o7",
                [
                    ("ya ampun / kaget", "art_body_face", True),
                    ("teh hijau", "art_food_tea", False),
                    ("bandara", "art_tour_airport", False),
                    ("kantor", "art_work_office", False),
                ]
            ),
            make_pinyin_keyboard("u106_s1_p1_q8", "哎呀", "āiyā", "ya ampun / ah", "aiya"),
            make_sentence_builder(
                "u106_s1_p1_q9", "Susun kalimat berikut",
                "Ya ampun, kereta cepat hampir berangkat!",
                "哎呀 高铁 马上 就 要 开车 了",
                "Āiyā gāotiě mǎshàng jiù yào kāichē le",
                "哎呀，高铁马上就要开车了！"
            ),
            make_match_pairs(
                "u106_s1_p1_q10", "u106_s1_p1_m2",
                [
                    ("哎", "āi", "seruan memanggil"),
                    ("哎呀", "āiyā", "seruan terkejut"),
                    ("雨伞", "yǔsǎn", "payung"),
                    ("高铁", "gāotiě", "kereta cepat"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u106_s1_p2_q1", "唉", "ài", "aduh / sayangnya", "u106_s1_p2_o1",
                [
                    ("aduh / sayangnya", "art_med_headache", True),
                    ("kue ulang tahun", "art_food_cake", False),
                    ("kolam renang", "art_sport_swim", False),
                    ("hotel", "art_tour_hotel", False),
                ]
            ),
            make_sentence_builder(
                "u106_s1_p2_q2", "Susun kalimat berikut",
                "Sayangnya, pertandingan hari ini ditunda karena hujan.",
                "唉 今天 的 比赛 因为 下雨 推迟 了",
                "Ài jīntiān de bǐsài yīnwèi xiàyǔ tuīchí le",
                "唉，今天的比赛因为下雨推迟了。"
            ),
            make_match_pairs(
                "u106_s1_p2_q3", "u106_s1_p2_m1",
                [
                    ("唉", "ài", "aduh / sayangnya"),
                    ("采取", "cǎiqǔ", "mengambil langkah"),
                    ("措施", "cuòshī", "tindakan / langkah"),
                    ("推迟", "tuīchí", "menunda"),
                ]
            ),
            make_pinyin_keyboard("u106_s1_p2_q4", "唉", "ài", "aduh / sayangnya", "ai"),
            make_sentence_builder(
                "u106_s1_p2_q5", "Apa yang Anda dengar?",
                "Perusahaan harus segera mengambil langkah yang efektif.",
                "公司 必须 尽快 采取 有效 的 措施",
                "Gōngsī bìxū jǐnkuài cǎiqǔ yǒuxiào de cuòshī",
                "公司必须尽快采取有效的措施。",
                is_listening=True
            ),
            make_sentence_choice(
                "u106_s1_p2_q6", "Menghadapi masalah baru, kita sebaiknya mengambil sikap tenang.",
                "面对 新 问题 我们 应该 采取 冷静 态度",
                "Miànduì xīn wèntí wǒmen yīnggāi cǎiqǔ lěngjìng tàidù",
                "面对 新 问题 我们 已经 放弃 所有 计划",
                "Miànduì xīn wèntí wǒmen yǐjīng fàngqì suǒyǒu jìhuà",
                "面对 老 朋友 我们 一起 吃了 晚饭",
                "Miànduì lǎo péngyou wǒmen yìqǐ chīle wǎnfàn",
                "面对新问题，我们应该采取冷静的态度。"
            ),
            make_picture_choice(
                "u106_s1_p2_q7", "采取", "cǎiqǔ", "menerapkan langkah", "u106_s1_p2_o7",
                [
                    ("menerapkan langkah", "art_work_clipboard", True),
                    ("tidur nyenyak", "art_action_sleep", False),
                    ("bunga mekar", "art_nature_flower", False),
                    ("roti hangat", "art_food_bread", False),
                ]
            ),
            make_pinyin_keyboard("u106_s1_p2_q8", "采取", "cǎiqǔ", "mengambil langkah", "caiqu"),
            make_sentence_builder(
                "u106_s1_p2_q9", "Susun kalimat berikut",
                "Sekolah menerapkan metode baru untuk membantu siswa.",
                "学校 采取 新 方法 帮助 学生 学习",
                "Xuéxiào cǎiqǔ xīn fāngfǎ bāngzhù xuésheng xuéxí",
                "学校采取新方法帮助学生学习。"
            ),
            make_match_pairs(
                "u106_s1_p2_q10", "u106_s1_p2_m2",
                [
                    ("哎", "āi", "hei / oh"),
                    ("哎呀", "āiyā", "ya ampun"),
                    ("唉", "ài", "keluhan / aduh"),
                    ("采取", "cǎiqǔ", "mengadopsi langkah"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 2: 登, 哈, 缓慢, 纪念日
    # =========================================================================
    2: {
        "p1": [
            make_picture_choice(
                "u106_s2_p1_q1", "登", "dēng", "mendaki / naik", "u106_s2_p1_o1",
                [
                    ("mendaki / naik", "art_pos_up", True),
                    ("minum air", "art_action_drink", False),
                    ("apotek", "art_med_pharmacy", False),
                    ("kursi", "art_fam_chair", False),
                ]
            ),
            make_sentence_builder(
                "u106_s2_p1_q2", "Susun kalimat berikut",
                "Akhir pekan kami berencana mendaki puncak gunung itu.",
                "周末 我们 打算 登 上 那 座 山顶",
                "Zhōumò wǒmen dǎsuàn dēng shàng nà zuò shāndǐng",
                "周末我们打算登上那座山顶。"
            ),
            make_match_pairs(
                "u106_s2_p1_q3", "u106_s2_p1_m1",
                [
                    ("登", "dēng", "mendaki / menaiki"),
                    ("哈", "hā", "ha (tawa)"),
                    ("山顶", "shāndǐng", "puncak gunung"),
                    ("开心", "kāixīn", "bahagia"),
                ]
            ),
            make_pinyin_keyboard("u106_s2_p1_q4", "登", "dēng", "mendaki / naik", "deng"),
            make_sentence_builder(
                "u106_s2_p1_q5", "Apa yang Anda dengar?",
                "Ha, cerita lucu ini membuat semua orang tertawa.",
                "哈 这个 笑话 让 大家 都 笑 了",
                "Hā zhège xiàohua ràng dàjiā dōu xiào le",
                "哈，这个笑话让大家都笑了！",
                is_listening=True
            ),
            make_sentence_choice(
                "u106_s2_p1_q6", "Penumpang harap segera naik ke pesawat sesuai tiket.",
                "请 乘客 拿好 机票 准备 登 机",
                "Qǐng chéngkè náhǎo jīpiào zhǔnbèi dēng jī",
                "请 乘客 先 去 商店 买 新 衣服",
                "Qǐng chéngkè xiān qù shāngdiàn mǎi xīn yīfu",
                "请 学生 下课 以后 认真 写 作业",
                "Qǐng xuésheng xiàkè yǐhòu rènzhēn xiě zuòyè",
                "请乘客拿好机票准备登机。"
            ),
            make_picture_choice(
                "u106_s2_p1_q7", "哈", "hā", "ha / tawa riang", "u106_s2_p1_o7",
                [
                    ("ha / tawa riang", "art_trophy_celebration", True),
                    ("hujan salju", "art_weather_snow", False),
                    ("taksi", "art_trans_taxi", False),
                    ("meja", "art_fam_table", False),
                ]
            ),
            make_pinyin_keyboard("u106_s2_p1_q8", "哈", "hā", "ha (tawa)", "ha"),
            make_sentence_builder(
                "u106_s2_p1_q9", "Susun kalimat berikut",
                "Ha, ternyata hadiah ini disiapkan khusus untukku!",
                "哈 原来 这 份 礼物 是 送 给 我 的",
                "Hā yuánlái zhè fèn lǐwù shì sòng gěi wǒ de",
                "哈，原来这份礼物是送给我的！"
            ),
            make_match_pairs(
                "u106_s2_p1_q10", "u106_s2_p1_m2",
                [
                    ("登机", "dēngjī", "naik pesawat"),
                    ("哈", "hā", "suara tawa"),
                    ("笑话", "xiàohua", "lelucon"),
                    ("礼物", "lǐwù", "hadiah"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u106_s2_p2_q1", "缓慢", "huǎnmàn", "lambat / perlahan", "u106_s2_p2_o1",
                [
                    ("lambat / perlahan", "art_gram_speedometer", True),
                    ("sepak bola", "art_sport_soccer", False),
                    ("paspor", "art_tour_passport", False),
                    ("nasi hangat", "art_food_rice", False),
                ]
            ),
            make_sentence_builder(
                "u106_s2_p2_q2", "Susun kalimat berikut",
                "Saat hujan lebat, mobil di jalan bergerak lambat.",
                "下 大雨 时 路上 的 汽车 行驶 缓慢",
                "Xià dàyǔ shí lùshang de qìchē xíngshǐ huǎnmàn",
                "下大雨时，路上的汽车行驶缓慢。"
            ),
            make_match_pairs(
                "u106_s2_p2_q3", "u106_s2_p2_m1",
                [
                    ("缓慢", "huǎnmàn", "lambat / perlahan"),
                    ("纪念日", "jìniànrì", "hari peringatan"),
                    ("行驶", "xíngshǐ", "melaju / berjalan"),
                    ("结婚", "jiéhūn", "menikah"),
                ]
            ),
            make_pinyin_keyboard("u106_s2_p2_q4", "缓慢", "huǎnmàn", "lambat / perlahan", "huanman"),
            make_sentence_builder(
                "u106_s2_p2_q5", "Apa yang Anda dengar?",
                "Besok adalah hari peringatan pernikahan ayah dan ibu.",
                "明天 是 爸爸 妈妈 的 结婚 纪念日",
                "Míngtiān shì bàba māma de jiéhūn jìniànrì",
                "明天是爸爸妈妈的结婚纪念日。",
                is_listening=True
            ),
            make_sentence_choice(
                "u106_s2_p2_q6", "Meskipun kemajuannya lambat, kami tetap tidak menyerah.",
                "虽然 进展 比较 缓慢 但 我们 坚持 努力",
                "Suīrán jìnzhǎn bǐjiào huǎnmàn dàn wǒmen jiānchí nǔlì",
                "虽然 天气 非常 温暖 但 我们 不 想 出门",
                "Suīrán tiānqì fēicháng wēnnuǎn dàn wǒmen bù xiǎng chūmén",
                "因为 速度 特别 快 所以 大家 提前 到了",
                "Yīnwèi sùdù tèbié kuài suǒyǐ dàjiā tíqián dàole",
                "虽然进展比较缓慢，但我们坚持努力。"
            ),
            make_picture_choice(
                "u106_s2_p2_q7", "纪念日", "jìniànrì", "hari peringatan", "u106_s2_p2_o7",
                [
                    ("hari peringatan", "art_rel_wedding", True),
                    ("stasiun kereta", "art_trans_train_station", False),
                    ("jaket", "art_cloth_coat", False),
                    ("burung", "art_nature_bird", False),
                ]
            ),
            make_pinyin_keyboard("u106_s2_p2_q8", "纪念日", "jìniànrì", "hari peringatan", "jinianri"),
            make_sentence_builder(
                "u106_s2_p2_q9", "Susun kalimat berikut",
                "Mereka menyiapkan makan malam spesial untuk hari peringatan.",
                "他们 为 纪念日 准备 了 特别 的 晚餐",
                "Tāmen wèi jìniànrì zhǔnbèi le tèbié de wǎncān",
                "他们为纪念日准备了特别的晚餐。"
            ),
            make_match_pairs(
                "u106_s2_p2_q10", "u106_s2_p2_m2",
                [
                    ("登", "dēng", "mendaki / naik"),
                    ("哈", "hā", "ha (tawa)"),
                    ("缓慢", "huǎnmàn", "lambat"),
                    ("纪念日", "jìniànrì", "hari peringatan"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 3: 今日, 近日, 酒吧, 难以
    # =========================================================================
    3: {
        "p1": [
            make_picture_choice(
                "u106_s3_p1_q1", "今日", "jīnrì", "hari ini (formal)", "u106_s3_p1_o1",
                [
                    ("hari ini (formal)", "art_cal_today", True),
                    ("kamera", "art_digi_camera", False),
                    ("kemeja", "art_cloth_shirt", False),
                    ("dokter", "art_person_dokter", False),
                ]
            ),
            make_sentence_builder(
                "u106_s3_p1_q2", "Susun kalimat berikut",
                "Berita hari ini melaporkan cuaca cerah di seluruh kota.",
                "今日 新闻 报道 全 市 天气 晴朗",
                "Jīnrì xīnwén bàodào quán shì tiānqì qínglǎng",
                "今日新闻报道全市天气晴朗。"
            ),
            make_match_pairs(
                "u106_s3_p1_q3", "u106_s3_p1_m1",
                [
                    ("今日", "jīnrì", "hari ini (formal)"),
                    ("近日", "jìnrì", "baru-baru ini"),
                    ("新闻", "xīnwén", "berita"),
                    ("晴朗", "qínglǎng", "cerah"),
                ]
            ),
            make_pinyin_keyboard("u106_s3_p1_q4", "今日", "jīnrì", "hari ini (formal)", "jinri"),
            make_sentence_builder(
                "u106_s3_p1_q5", "Apa yang Anda dengar?",
                "Baru-baru ini suhu udara pagi dan malam berubah besar.",
                "近日 早晚 的 气温 变化 非常 大",
                "Jìnrì zǎowǎn de qìwēn biànhuà fēicháng dà",
                "近日早晚的气温变化非常大。",
                is_listening=True
            ),
            make_sentence_choice(
                "u106_s3_p1_q6", "Baru-baru ini jumlah pengunjung perpustakaan meningkat pesat.",
                "近日 来 图书馆 看书 的 读者 明显 增加",
                "Jìnrì lái túshūguǎn kànshū de dúzhě míngxiǎn zēngjiā",
                "去年 去 公园 跑步 的 市民 全部 休息",
                "Qùnián qù gōngyuán pǎobù de shìmín quánbù xiūxi",
                "明天 早上 教室 里面 没有 安排 课程",
                "Míngtiān zǎoshang jiàoshì lǐmiàn méiyǒu ānpái kèchéng",
                "近日来图书馆看书的读者明显增加。"
            ),
            make_picture_choice(
                "u106_s3_p1_q7", "近日", "jìnrì", "baru-baru ini", "u106_s3_p1_o7",
                [
                    ("baru-baru ini", "art_cal_week_cycle", True),
                    ("mi kuah", "art_food_noodles", False),
                    ("rok", "art_cloth_skirt", False),
                    ("lari pagi", "art_sport_running", False),
                ]
            ),
            make_pinyin_keyboard("u106_s3_p1_q8", "近日", "jìnrì", "baru-baru ini", "jinri"),
            make_sentence_builder(
                "u106_s3_p1_q9", "Susun kalimat berikut",
                "Acara pameran seni resmi dibuka mulai hari ini.",
                "艺术 展览 从 今日 起 正式 开放",
                "Yìshù zhǎnlǎn cóng jīnrì qǐ zhèngshì kāifàng",
                "艺术展览从今日起正式开放。"
            ),
            make_match_pairs(
                "u106_s3_p1_q10", "u106_s3_p1_m2",
                [
                    ("今日", "jīnrì", "hari ini"),
                    ("近日", "jìnrì", "belakangan ini"),
                    ("气温", "qìwēn", "suhu udara"),
                    ("展览", "zhǎnlǎn", "pameran"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u106_s3_p2_q1", "酒吧", "jiǔbā", "bar / kedai minuman", "u106_s3_p2_o1",
                [
                    ("bar / kedai minuman", "art_food_restaurant", True),
                    ("buku catatan", "art_edu_notebook", False),
                    ("jam tangan", "art_acc_wristwatch", False),
                    ("mandi", "art_clean_bath", False),
                ]
            ),
            make_sentence_builder(
                "u106_s3_p2_q2", "Susun kalimat berikut",
                "Malam hari kedai musik itu selalu ramai dikunjungi.",
                "晚上 这 家 音乐 酒吧 总是 很 热闹",
                "Wǎnshang zhè jiā yīnyuè jiǔbā zǒngshì hěn rènao",
                "晚上这家音乐酒吧总是很热闹。"
            ),
            make_match_pairs(
                "u106_s3_p2_q3", "u106_s3_p2_m1",
                [
                    ("酒吧", "jiǔbā", "bar / kedai minuman"),
                    ("难以", "nányǐ", "sulit untuk"),
                    ("热闹", "rènao", "ramai meriah"),
                    ("相信", "xiāngxìn", "percaya"),
                ]
            ),
            make_pinyin_keyboard("u106_s3_p2_q4", "酒吧", "jiǔbā", "bar / kedai minuman", "jiuba"),
            make_sentence_builder(
                "u106_s3_p2_q5", "Apa yang Anda dengar?",
                "Pemandangan indah ini sungguh sulit untuk dilupakan.",
                "这里 美丽 的 风景 实在 难以 忘记",
                "Zhèlǐ měilì de fēngjǐng shízài nányǐ wàngjì",
                "这里美丽的风景实在难以忘记。",
                is_listening=True
            ),
            make_sentence_choice(
                "u106_s3_p2_q6", "Kecepatan perkembangan kota ini sungguh sulit dipercaya.",
                "这 座 城市 的 发展 速度 令人 难以 相信",
                "Zhè zuò chéngshì de fāzhǎn sùdù lìngrén nányǐ xiāngxìn",
                "这 座 城市 的 公园 门票 非常 便宜 实惠",
                "Zhè zuò chéngshì de gōngyuán ménpiào fēicháng piányi shíhuì",
                "这 家 商店 的 水果 每天 都 很 新鲜",
                "Zhè jiā shāngdiàn de shuǐguǒ měitiān dōu hěn xīnxiān",
                "这座城市的发展速度令人难以相信。"
            ),
            make_picture_choice(
                "u106_s3_p2_q7", "难以", "nányǐ", "sulit untuk", "u106_s3_p2_o7",
                [
                    ("sulit untuk", "art_log_question", True),
                    ("uang yuan", "art_yuan_currency", False),
                    ("celana", "art_cloth_pants", False),
                    ("kamar tidur", "art_fam_room", False),
                ]
            ),
            make_pinyin_keyboard("u106_s3_p2_q8", "难以", "nányǐ", "sulit untuk", "nanyi"),
            make_sentence_builder(
                "u106_s3_p2_q9", "Susun kalimat berikut",
                "Soal rumit itu sulit diselesaikan dalam waktu singkat.",
                "这个 复杂 问题 短 时间 内 难以 解决",
                "Zhège fùzá wèntí duǎn shíjiān nèi nányǐ jiějué",
                "这个复杂问题短时间内难以解决。"
            ),
            make_match_pairs(
                "u106_s3_p2_q10", "u106_s3_p2_m2",
                [
                    ("今日", "jīnrì", "hari ini"),
                    ("近日", "jìnrì", "baru-baru ini"),
                    ("酒吧", "jiǔbā", "bar / kedai"),
                    ("难以", "nányǐ", "sulit untuk"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 4: 哦, 绕, 日历, 时常
    # =========================================================================
    4: {
        "p1": [
            make_picture_choice(
                "u106_s4_p1_q1", "哦", "ò", "oh (paham)", "u106_s4_p1_o1",
                [
                    ("oh (paham)", "art_person_murid", True),
                    ("payung", "art_cloth_umbrella", False),
                    ("mobil", "art_trans_car", False),
                    ("air putih", "art_food_water", False),
                ]
            ),
            make_sentence_builder(
                "u106_s4_p1_q2", "Susun kalimat berikut",
                "Oh, ternyata kalian semua berasal dari kota yang sama.",
                "哦 原来 你们 都 来自 同 一 座 城市",
                "Ò yuánlái nǐmen dōu láizì tóng yí zuò chéngshì",
                "哦，原来你们都来自同一座城市！"
            ),
            make_match_pairs(
                "u106_s4_p1_q3", "u106_s4_p1_m1",
                [
                    ("哦", "ò", "oh (mengerti)"),
                    ("绕", "rào", "memutar / mengelilingi"),
                    ("原来", "yuánlái", "ternyata"),
                    ("公园", "gōngyuán", "taman"),
                ]
            ),
            make_pinyin_keyboard("u106_s4_p1_q4", "哦", "ò", "oh (paham)", "o"),
            make_sentence_builder(
                "u106_s4_p1_q5", "Apa yang Anda dengar?",
                "Setiap pagi kakek berjalan santai mengelilingi danau.",
                "爷爷 每天 早上 绕 着 湖边 散步",
                "Yéye měitiān zǎoshang rào zhe húbiān sànbù",
                "爷爷每天早上绕着湖边散步。",
                is_listening=True
            ),
            make_sentence_choice(
                "u106_s4_p1_q6", "Jalan di depan sedang diperbaiki, kita harus memutar lewat jalan lain.",
                "前面 修路 我们 只好 绕 路 过去",
                "Qiánmiàn xiūlù wǒmen zhǐhǎo rào lù guòqù",
                "前面 商店 我们 顺便 进去 买 水果",
                "Qiánmiàn shāngdiàn wǒmen shùnbiàn jìnqù mǎi shuǐguǒ",
                "前面 车站 大家 排队 等候 公交车",
                "Qiánmiàn chēzhàn dàjiā páiduì děnghòu gōngjiāochē",
                "前面修路，我们只好绕路过去。"
            ),
            make_picture_choice(
                "u106_s4_p1_q7", "绕", "rào", "memutar / keliling", "u106_s4_p1_o7",
                [
                    ("memutar / keliling", "art_trans_go", True),
                    ("cangkir", "art_food_cup", False),
                    ("pensil", "art_edu_pen_pencil", False),
                    ("kakek", "art_fam_grandfather", False),
                ]
            ),
            make_pinyin_keyboard("u106_s4_p1_q8", "绕", "rào", "memutar / keliling", "rao"),
            make_sentence_builder(
                "u106_s4_p1_q9", "Susun kalimat berikut",
                "Oh, saya mengerti maksud penjelasan guru barusan.",
                "哦 我 明白 老师 刚才 讲 的 意思 了",
                "Ò wǒ míngbai lǎoshī gāngcái jiǎng de yìsi le",
                "哦，我明白老师刚才讲的意思了。"
            ),
            make_match_pairs(
                "u106_s4_p1_q10", "u106_s4_p1_m2",
                [
                    ("哦", "ò", "seruan paham"),
                    ("绕路", "ràolù", "ambil jalan memutar"),
                    ("湖边", "húbiān", "tepi danau"),
                    ("明白", "míngbai", "mengerti"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u106_s4_p2_q1", "日历", "rìlì", "kalender", "u106_s4_p2_o1",
                [
                    ("kalender", "art_calendar_clock", True),
                    ("cuaca panas", "art_weather_hot", False),
                    ("tas jinjing", "art_cloth_bag", False),
                    ("olahraga gym", "art_sport_fitness", False),
                ]
            ),
            make_sentence_builder(
                "u106_s4_p2_q2", "Susun kalimat berikut",
                "Saya menandai tanggal ujian penting di atas kalender.",
                "我 在 日历 上 标出 了 重要 考试 日期",
                "Wǒ zài rìlì shang biāochū le zhòngyào kǎoshì rìqī",
                "我在日历上标出了重要考试日期。"
            ),
            make_match_pairs(
                "u106_s4_p2_q3", "u106_s4_p2_m1",
                [
                    ("日历", "rìlì", "kalender"),
                    ("时常", "shícháng", "sering kali"),
                    ("日期", "rìqī", "tanggal"),
                    ("联系", "liánxì", "menghubungi"),
                ]
            ),
            make_pinyin_keyboard("u106_s4_p2_q4", "日历", "rìlì", "kalender", "rili"),
            make_sentence_builder(
                "u106_s4_p2_q5", "Apa yang Anda dengar?",
                "Meskipun tinggal jauh, mereka tetap sering saling menghubungi.",
                "虽然 住 得 很 远 他们 仍 时常 联系",
                "Suīrán zhù de hěn yuǎn tāmen réng shícháng liánxì",
                "虽然住得很远，他们仍时常联系。",
                is_listening=True
            ),
            make_sentence_choice(
                "u106_s4_p2_q6", "Ibu sering mengingatkan saya agar menjaga kesehatan tubuh.",
                "妈妈 时常 提醒 我 要 注意 身体 健康",
                "Māma shícháng tíxǐng wǒ yào zhùyì shēntǐ jiànkāng",
                "妈妈 昨天 下午 去 超市 买了 很多 蔬菜",
                "Māma zuótiān xiàwǔ qù chāoshì mǎile hěnduō shūcài",
                "妈妈 正在 厨房 准备 丰盛 的 晚饭",
                "Māma zhèngzài chúfáng zhǔnbèi fēngshèng de wǎnfàn",
                "妈妈时常提醒我要注意身体健康。"
            ),
            make_picture_choice(
                "u106_s4_p2_q7", "时常", "shícháng", "sering kali", "u106_s4_p2_o7",
                [
                    ("sering kali", "art_time_clock", True),
                    ("melukis", "art_hobby_painting", False),
                    ("sekolah", "art_edu_school", False),
                    ("rumah", "art_fam_home", False),
                ]
            ),
            make_pinyin_keyboard("u106_s4_p2_q8", "时常", "shícháng", "sering kali", "shichang"),
            make_sentence_builder(
                "u106_s4_p2_q9", "Susun kalimat berikut",
                "Di dinding ruang tamu tergantung sebuah kalender baru.",
                "客厅 的 墙 上 挂 着 一 本 新 日历",
                "Kètīng de qiáng shang guà zhe yì běn xīn rìlì",
                "客厅的墙上挂着一本新日历。"
            ),
            make_match_pairs(
                "u106_s4_p2_q10", "u106_s4_p2_m2",
                [
                    ("哦", "ò", "oh (paham)"),
                    ("绕", "rào", "mengelilingi"),
                    ("日历", "rìlì", "kalender"),
                    ("时常", "shícháng", "sering kali"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 5: 谈话, 喂, 呀, 语气
    # =========================================================================
    5: {
        "p1": [
            make_picture_choice(
                "u106_s5_p1_q1", "谈话", "tánhuà", "berbincang / obrolan", "u106_s5_p1_o1",
                [
                    ("berbincang / obrolan", "art_rel_neighbor", True),
                    ("cuaca dingin", "art_weather_cold", False),
                    ("ujian", "art_edu_exam_test", False),
                    ("tiket pesawat", "art_tour_flight_ticket", False),
                ]
            ),
            make_sentence_builder(
                "u106_s5_p1_q2", "Susun kalimat berikut",
                "Percakapan sore ini membuat kami saling memahami lebih dalam.",
                "今天 下午 的 谈话 让 我们 更 了解 彼此",
                "Jīntiān xiàwǔ de tánhuà ràng wǒmen gèng liǎojiě bǐcǐ",
                "今天下午的谈话让我们更了解彼此。"
            ),
            make_match_pairs(
                "u106_s5_p1_q3", "u106_s5_p1_m1",
                [
                    ("谈话", "tánhuà", "berbincang"),
                    ("喂", "wèi", "halo (telepon)"),
                    ("彼此", "bǐcǐ", "satu sama lain"),
                    ("电话", "diànhuà", "telepon"),
                ]
            ),
            make_pinyin_keyboard("u106_s5_p1_q4", "谈话", "tánhuà", "berbincang", "tanhua"),
            make_sentence_builder(
                "u106_s5_p1_q5", "Apa yang Anda dengar?",
                "Halo, apakah ini kantor guru Wang?",
                "喂 请问 这里 是 王 老师 办公室 吗",
                "Wèi qǐngwèn zhèlǐ shì Wáng lǎoshī bàngōngshì ma",
                "喂，请问这里是王老师办公室吗？",
                is_listening=True
            ),
            make_sentence_choice(
                "u106_s5_p1_q6", "Halo, suara sinyal kurang jelas, tolong ulangi sekali lagi.",
                "喂 信号 不太 清楚 请 再 说 一 遍",
                "Wèi xìnhào bútài qīngchu qǐng zài shuō yí biàn",
                "喂 我 已经 到达 火车站 出口 了",
                "Wèi wǒ yǐjīng dàodá huǒchēzhàn chūkǒu le",
                "喂 今天 晚上 我们 一起 去 吃饭 吧",
                "Wèi jīntiān wǎnshang wǒmen yìqǐ qù chīfàn ba",
                "喂，信号不太清楚，请再说一遍。"
            ),
            make_picture_choice(
                "u106_s5_p1_q7", "喂", "wèi", "halo (telepon)", "u106_s5_p1_o7",
                [
                    ("halo (telepon)", "art_body_ear", True),
                    ("makan bersama", "art_action_eat", False),
                    ("pusat belanja", "art_shop_mall", False),
                    ("buku Mandarin", "art_edu_book_chinese", False),
                ]
            ),
            make_pinyin_keyboard("u106_s5_p1_q8", "喂", "wèi", "halo (telepon)", "wei"),
            make_sentence_builder(
                "u106_s5_p1_q9", "Susun kalimat berikut",
                "Guru dan murid berbincang ramah di ruang kelas.",
                "老师 和 学生 在 教室 里 亲切 谈话",
                "Lǎoshī hé xuésheng zài jiàoshì lǐ qīnqiè tánhuà",
                "老师和学生在教室里亲切谈话。"
            ),
            make_match_pairs(
                "u106_s5_p1_q10", "u106_s5_p1_m2",
                [
                    ("谈话", "tánhuà", "percakapan"),
                    ("喂", "wèi", "sapaan telepon"),
                    ("信号", "xìnhào", "sinyal"),
                    ("亲切", "qīnqiè", "ramah hangat"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u106_s5_p2_q1", "呀", "yā", "wah / ah", "u106_s5_p2_o1",
                [
                    ("wah / ah", "art_weather_sunny", True),
                    ("istirahat", "art_med_bed_rest", False),
                    ("internet", "art_digi_internet", False),
                    ("ruang kelas", "art_edu_classroom", False),
                ]
            ),
            make_sentence_builder(
                "u106_s5_p2_q2", "Susun kalimat berikut",
                "Wah, pemandangan matahari terbit pagi ini indah sekali!",
                "呀 今天 早上 的 日出 风景 真 美",
                "Yā jīntiān zǎoshang de rìchū fēngjǐng zhēn měi",
                "呀，今天早上的日出风景真美！"
            ),
            make_match_pairs(
                "u106_s5_p2_q3", "u106_s5_p2_m1",
                [
                    ("呀", "yā", "wah / ah"),
                    ("语气", "yǔqì", "nada bicara"),
                    ("温和", "wēnhé", "lembut ramah"),
                    ("日出", "rìchū", "matahari terbit"),
                ]
            ),
            make_pinyin_keyboard("u106_s5_p2_q4", "呀", "yā", "wah / ah", "ya"),
            make_sentence_builder(
                "u106_s5_p2_q5", "Apa yang Anda dengar?",
                "Nada bicaranya sangat lembut dan sopan.",
                "她 说话 的 语气 非常 温和 礼貌",
                "Tā shuōhuà de yǔqì fēicháng wēnhé lǐmào",
                "她说话的语气非常温和礼貌。",
                is_listening=True
            ),
            make_sentence_choice(
                "u106_s5_p2_q6", "Saat berdiskusi, kita harus memperhatikan nada bicara.",
                "讨论 问题 时 我们 要 注意 说话 语气",
                "Tǎolùn wèntí shí wǒmen yào zhùyì shuōhuà yǔqì",
                "讨论 问题 时 我们 必须 马上 离开 教室",
                "Tǎolùn wèntí shí wǒmen bìxū mǎshàng líkāi jiàoshì",
                "旅行 结束 后 我们 准备 回家 休息",
                "Lǚxíng jiéshù hòu wǒmen zhǔnbèi huíjiā xiūxi",
                "讨论问题时，我们要注意说话的语气。"
            ),
            make_picture_choice(
                "u106_s5_p2_q7", "语气", "yǔqì", "nada bicara", "u106_s5_p2_o7",
                [
                    ("nada bicara", "art_body_mouth", True),
                    ("perjalanan", "art_tour_travel", False),
                    ("guru", "art_person_guru", False),
                    ("kado", "art_etq_gift", False),
                ]
            ),
            make_pinyin_keyboard("u106_s5_p2_q8", "语气", "yǔqì", "nada bicara", "yuqi"),
            make_sentence_builder(
                "u106_s5_p2_q9", "Susun kalimat berikut",
                "Wah, kamu akhirnya menyelesaikan seluruh tugas dengan baik!",
                "呀 你 终于 顺利 完成 了 全部 任务",
                "Yā nǐ zhōngyú shùnlì wánchéng le quánbù rènwu",
                "呀，你终于顺利完成了全部任务！"
            ),
            make_match_pairs(
                "u106_s5_p2_q10", "u106_s5_p2_m2",
                [
                    ("谈话", "tánhuà", "berbincang"),
                    ("喂", "wèi", "halo (telepon)"),
                    ("呀", "yā", "wah / ah"),
                    ("语气", "yǔqì", "nada bicara"),
                ]
            ),
        ],
    },
}


def main():
    base_dir = os.path.dirname(os.path.abspath(__file__))
    repo_dir = os.path.join(
        os.path.dirname(base_dir),
        "app/src/main/java/com/example/chineselearning/data/repository"
    )

    for stage_num, parts in stages.items():
        p1_list = ",\n\n".join(parts["p1"])
        p2_list = ",\n\n".join(parts["p2"])
        content = f"""package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 106 (NEW HSK 5) - STAGE {stage_num}: Seruan, Interjeksi & Nuansa Percakapan
// =========================================================================

val bab106Stage{stage_num}Part1Exercises = listOf(
{p1_list}
)

val bab106Stage{stage_num}Part2Exercises = listOf(
{p2_list}
)
"""
        out_path = os.path.join(repo_dir, f"Bab106Stage{stage_num}Data.kt")
        with open(out_path, "w", encoding="utf-8") as f:
            f.write(content)
        print(f"Generated {out_path}")


if __name__ == "__main__":
    main()
