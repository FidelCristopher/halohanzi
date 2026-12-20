#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 66 Kotlin Data Files (Stage 1 to Stage 5)
BAB 66: Rekrutmen, Wawancara & Awal Karier (求职招聘、面试入职与职业)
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
# STAGE 1: Fondasi Kosakata Inti Bab 66 (大大, 待, 低, 赶)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u66_s1_p1_q1", "大大", "dàdà", "secara signifikan", "u66_s1_p1_opt1",
            [
                ("secara signifikan", "art_gram_speedometer", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u66_s1_p1_q2", "Susun kalimat berikut",
            "Metode kerja baru ini secara signifikan meningkatkan efisiensi.",
            "这种 新 方法 大大 提高 了 工作 效率",
            "Zhèzhǒng xīn fāngfǎ dàdà tígāo le gōngzuò xiàolǜ",
            "这种新方法大大提高了工作效率。"
        ),
        make_match_pairs(
            "u66_s1_p1_q3", "u66_s1_p1_m3",
            [
                ("大大", "dàdà", "secara signifikan"),
                ("待", "dāi", "tinggal / berada"),
                ("效率", "xiàolǜ", "efisiensi"),
                ("公司", "gōngsī", "perusahaan"),
            ]
        ),
        make_pinyin_keyboard("u66_s1_p1_q4", "大大", "dàdà", "secara signifikan / sangat", "dada"),
        make_sentence_builder(
            "u66_s1_p1_q5", "Apa yang Anda dengar?",
            "Dia sudah tinggal bekerja di Beijing selama tiga tahun.",
            "他 在 北京 待 了 整整 三年 时间",
            "Tā zài Běijīng dāi le zhěngzhěng sānnián shíjiān",
            "他在北京待了整整三年时间。",
            is_listening=True
        ),
        make_sentence_choice(
            "u66_s1_p1_q6",
            "Akhir pekan ini saya ingin tinggal di rumah membaca buku.",
            "这个 周末 我 想 待 在 家里 安心 看书 。",
            "Zhège zhōumò wǒ xiǎng dāi zài jiālǐ ānxīn kànshū .",
            "这个 周末 我 想 去 公园 一起 踢球 。",
            "Zhège zhōumò wǒ xiǎng qù gōngyuán yìqǐ tīqiú .",
            "这个 周末 我 想 去 商场 买件 外套 。",
            "Zhège zhōumò wǒ xiǎng qù shāngchǎng mǎijiàn wàitào .",
            "这个周末我想待在家里安心看书。"
        ),
        make_picture_choice(
            "u66_s1_p1_q7", "待", "dāi", "tinggal / berada", "u66_s1_p1_opt7",
            [
                ("tinggal / berada", "art_fam_home", True),
                ("bandara", "art_tour_airport", False),
                ("roti", "art_food_bread", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u66_s1_p1_q8", "待", "dāi", "tinggal / berada", "dai"),
        make_sentence_builder(
            "u66_s1_p1_q9", "Susun kalimat berikut",
            "Pengalaman magang secara signifikan menambah rasa percaya dirinya.",
            "实习 经历 大大 增强 了 她 的 信心",
            "Shíxí jīnglì dàdà zēngqiáng le tā de xìnxīn",
            "实习经历大大增强了她的信心。"
        ),
        make_match_pairs(
            "u66_s1_p1_q10", "u66_s1_p1_m10",
            [
                ("大大", "dàdà", "secara signifikan"),
                ("待", "dāi", "tinggal / berada"),
                ("信心", "xìnxīn", "rasa percaya diri"),
                ("实习", "shíxí", "magang"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u66_s1_p2_q1", "低", "dī", "rendah", "u66_s1_p2_opt1",
            [
                ("rendah", "art_pos_down", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u66_s1_p2_q2", "Susun kalimat berikut",
            "Suhu udara musim dingin di sini sangat rendah.",
            "这里 冬天 的 气温 非常 低 要 多 穿衣",
            "Zhèlǐ dōngtiān de qìwēn fēicháng dī yào duō chuānyī",
            "这里冬天的气温非常低，要多穿衣。"
        ),
        make_match_pairs(
            "u66_s1_p2_q3", "u66_s1_p2_m3",
            [
                ("低", "dī", "rendah"),
                ("赶", "gǎn", "bergegas / mengejar"),
                ("气温", "qìwēn", "suhu udara"),
                ("飞机", "fēijī", "pesawat"),
            ]
        ),
        make_pinyin_keyboard("u66_s1_p2_q4", "低", "dī", "rendah", "di"),
        make_sentence_builder(
            "u66_s1_p2_q5", "Apa yang Anda dengar?",
            "Pagi-pagi sekali dia berangkat ke bandara mengejar pesawat pertama.",
            "他 一大早 就 去 机场 赶 早班 飞机",
            "Tā yídàzǎo jiù qù jīchǎng gǎn zǎobān fēijī",
            "他一大早就去机场赶早班飞机。",
            is_listening=True
        ),
        make_sentence_choice(
            "u66_s1_p2_q6",
            "Waktu hampir habis, mari kita bergegas menuju ruang wawancara.",
            "时间 快 到 了 ， 我们 赶紧 赶 去 面试室 吧 。",
            "Shíjiān kuài dào le , wǒmen gǎnjǐn gǎn qù miànshìshì ba .",
            "天气 太 热 了 ， 我们 先 去 喝杯 冰茶 吧 。",
            "Tiānqì tài rè le , wǒmen xiān qù hēbēi bīngchá ba .",
            "电影 刚 演完 ， 我们 慢慢 走回 宿舍 吧 。",
            "Diànyǐng gāng yǎnwán , wǒmen mànmàn zǒuhuí sùshè ba .",
            "时间快到了，我们赶紧赶去面试室吧。"
        ),
        make_picture_choice(
            "u66_s1_p2_q7", "赶", "gǎn", "bergegas / mengejar", "u66_s1_p2_opt7",
            [
                ("bergegas / mengejar", "art_sport_running", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamera", "art_digi_camera", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u66_s1_p2_q8", "赶", "gǎn", "bergegas / mengejar", "gan"),
        make_sentence_builder(
            "u66_s1_p2_q9", "Susun kalimat berikut",
            "Harga produk di pameran ini jauh lebih rendah daripada biasanya.",
            "展会上 这款 产品 的 价格 比 平时 低",
            "Zhǎnhuìshang zhèkuǎn chǎnpǐn de jiàgé bǐ píngshí dī",
            "展会上这款产品的价格比平时低。"
        ),
        make_match_pairs(
            "u66_s1_p2_q10", "u66_s1_p2_m10",
            [
                ("大大", "dàdà", "secara signifikan"),
                ("待", "dāi", "tinggal / berada"),
                ("低", "dī", "rendah"),
                ("赶", "gǎn", "bergegas / mengejar"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 66 (工资, 喊, 好处, 合格)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u66_s2_p1_q1", "工资", "gōngzī", "gaji / upah", "u66_s2_p1_opt1",
            [
                ("gaji / upah", "art_yuan_currency", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u66_s2_p1_q2", "Susun kalimat berikut",
            "Perusahaan membayarkan gaji tepat waktu setiap akhir bulan.",
            "这家 公司 每个 月底 都 按时 发 工资",
            "Zhèjiā gōngsī měige yuèdǐ dōu ànshí fā gōngzī",
            "这家公司每个月底都按时发工资。"
        ),
        make_match_pairs(
            "u66_s2_p1_q3", "u66_s2_p1_m3",
            [
                ("工资", "gōngzī", "gaji / upah"),
                ("喊", "hǎn", "berteriak / memanggil"),
                ("按时", "ànshí", "tepat waktu"),
                ("名字", "míngzi", "nama"),
            ]
        ),
        make_pinyin_keyboard("u66_s2_p1_q4", "工资", "gōngzī", "gaji / upah", "gongzi"),
        make_sentence_builder(
            "u66_s2_p1_q5", "Apa yang Anda dengar?",
            "Terdengar seseorang sedang memanggil namamu di luar pintu.",
            "我 听见 门外 有人 正在 大声 喊 你 名字",
            "Wǒ tīngjiàn ménwài yǒurén zhèngzài dàshēng hǎn nǐ míngzi",
            "我听见门外有人正在大声喊你名字。",
            is_listening=True
        ),
        make_sentence_choice(
            "u66_s2_p1_q6",
            "Setelah menerima gaji pertama dia membelikan hadiah untuk orang tua.",
            "拿到 第一笔 工资 后 她 给 父母 买 了 礼物 。",
            "Nádào dì-yībǐ gōngzī hòu tā gěi fùmǔ mǎi le lǐwù .",
            "完成 第一篇 作文 后 她 给 老师 交 了 作业 。",
            "Wánchéng dì-yīpiān zuòwén hòu tā gěi lǎoshī jiāo le zuòyè .",
            "到达 目的地 机场 后 她 给 朋友 发 了 短信 。",
            "Dàodá mùdìdì jīchǎng hòu tā gěi péngyou fā le duǎnxìn .",
            "拿到第一笔工资后她给父母买了礼物。"
        ),
        make_picture_choice(
            "u66_s2_p1_q7", "喊", "hǎn", "berteriak / memanggil", "u66_s2_p1_opt7",
            [
                ("berteriak / memanggil", "art_body_mouth", True),
                ("pusat belanja", "art_shop_mall", False),
                ("tas", "art_cloth_bag", False),
                ("dingin", "art_weather_cold", False),
            ]
        ),
        make_pinyin_keyboard("u66_s2_p1_q8", "喊", "hǎn", "berteriak / memanggil", "han"),
        make_sentence_builder(
            "u66_s2_p1_q9", "Susun kalimat berikut",
            "Di ruang perpustakaan harap jangan berteriak dengan suara keras.",
            "在 图书馆 里 请 不要 大声 喊叫",
            "Zài túshūguǎn li qǐng búyào dàshēng hǎnjiào",
            "在图书馆里请不要大声喊叫。"
        ),
        make_match_pairs(
            "u66_s2_p1_q10", "u66_s2_p1_m10",
            [
                ("工资", "gōngzī", "gaji / upah"),
                ("喊", "hǎn", "berteriak / memanggil"),
                ("月底", "yuèdǐ", "akhir bulan"),
                ("门外", "ménwài", "di luar pintu"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u66_s2_p2_q1", "好处", "hǎochù", "manfaat / keuntungan", "u66_s2_p2_opt1",
            [
                ("manfaat / keuntungan", "art_med_healthy", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u66_s2_p2_q2", "Susun kalimat berikut",
            "Rutin berolahraga setiap pagi membawa banyak manfaat bagi kesehatan.",
            "每天 坚持 锻炼 对 身体 有 很多 好处",
            "Měitiān jiānchí duànliàn duì shēntǐ yǒu hěnduō hǎochù",
            "每天坚持锻炼对身体有很多好处。"
        ),
        make_match_pairs(
            "u66_s2_p2_q3", "u66_s2_p2_m3",
            [
                ("好处", "hǎochù", "manfaat / keuntungan"),
                ("合格", "hégé", "memenuhi syarat"),
                ("锻炼", "duànliàn", "berolahraga"),
                ("质量", "zhìliàng", "kualitas"),
            ]
        ),
        make_pinyin_keyboard("u66_s2_p2_q4", "好处", "hǎochù", "manfaat / keuntungan", "haochu"),
        make_sentence_builder(
            "u66_s2_p2_q5", "Apa yang Anda dengar?",
            "Semua produk pabrik ini telah lulus pemeriksaan kualitas dengan layak.",
            "这批 产品 的 质量 检查 全部 合格",
            "Zhèpī chǎnpǐn de zhìliàng jiǎnchá quánbù hégé",
            "这批产品的质量检查全部合格。",
            is_listening=True
        ),
        make_sentence_choice(
            "u66_s2_p2_q6",
            "Setelah pelatihan ketat dia menjadi karyawan yang sangat kompeten.",
            "经过 认真 培训 ， 他 成为 了 一名 合格 员工 。",
            "Jīngguò rènzhēn péixùn , tā chéngwéi le yìmíng hégé yuángōng .",
            "经过 漫长 旅途 ， 他 到达 了 那座 美丽 海岛 。",
            "Jīngguò màncháng lǚtú , tā dàodá le nàzuò měilì hǎidǎo .",
            "经过 仔细 挑选 ， 他 买下 了 一件 暖和 大衣 。",
            "Jīngguò zǐxì tiāoxuǎn , tā mǎixià le yíjiàn nuǎnhuo dàyī .",
            "经过认真培训，他成为了一名合格员工。"
        ),
        make_picture_choice(
            "u66_s2_p2_q7", "合格", "hégé", "memenuhi syarat", "u66_s2_p2_opt7",
            [
                ("memenuhi syarat", "art_eval_trophy", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ]
        ),
        make_pinyin_keyboard("u66_s2_p2_q8", "合格", "hégé", "memenuhi syarat", "hege"),
        make_sentence_builder(
            "u66_s2_p2_q9", "Susun kalimat berikut",
            "Menguasai bahasa asing membawa banyak keuntungan bagi perkembangan karier.",
            "掌握 外语 对 职业 发展 有 很大 好处",
            "Zhǎngwò wàiyǔ duì zhíyè fāzhǎn yǒu hěndà hǎochù",
            "掌握外语对职业发展有很大好处。"
        ),
        make_match_pairs(
            "u66_s2_p2_q10", "u66_s2_p2_m10",
            [
                ("工资", "gōngzī", "gaji / upah"),
                ("喊", "hǎn", "berteriak"),
                ("好处", "hǎochù", "manfaat"),
                ("合格", "hégé", "memenuhi syarat"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 66 (寄, 面试, 实际, 使用)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u66_s3_p1_q1", "寄", "jì", "mengirim (pos/paket)", "u66_s3_p1_opt1",
            [
                ("mengirim (pos/paket)", "art_cloth_bag", True),
                ("mandi", "art_clean_bath", False),
                ("gelas", "art_food_cup", False),
                ("mantel", "art_cloth_coat", False),
            ]
        ),
        make_sentence_builder(
            "u66_s3_p1_q2", "Susun kalimat berikut",
            "Saya pergi ke kantor pos mengirim berkas lamaran ke perusahaan.",
            "我 去 邮局 给 公司 寄 了 一份 简历",
            "Wǒ qù yóujú gěi gōngsī jì le yífèn jiǎnlì",
            "我去邮局给公司寄了一份简历。"
        ),
        make_match_pairs(
            "u66_s3_p1_q3", "u66_s3_p1_m3",
            [
                ("寄", "jì", "mengirim pos / paket"),
                ("面试", "miànshì", "wawancara"),
                ("简历", "jiǎnlì", "daftar riwayat hidup"),
                ("通知", "tōngzhī", "pemberitahuan"),
            ]
        ),
        make_pinyin_keyboard("u66_s3_p1_q4", "寄", "jì", "mengirim (pos/paket)", "ji"),
        make_sentence_builder(
            "u66_s3_p1_q5", "Apa yang Anda dengar?",
            "Besok pagi saya akan mengikuti wawancara di perusahaan teknologi.",
            "明天 上午 我 要 去 科技 公司 参加 面试",
            "Míngtiān shàngwǔ wǒ yào qù kējì gōngsī cānjiā miànshì",
            "明天上午我要去科技公司参加面试。",
            is_listening=True
        ),
        make_sentence_choice(
            "u66_s3_p1_q6",
            "Wawancara hari ini berjalan lancar dan pewawancara sangat puas.",
            "今天 的 面试 非常 顺利 ， 面试官 很 满意 。",
            "Jīntiān de miànshì fēicháng shùnlì , miànshìguān hěn mǎnyì .",
            "今天 的 天气 非常 晴朗 ， 公园里 很 热闹 。",
            "Jīntiān de tiānqì fēicháng qínglǎng , gōngyuánli hěn rènao .",
            "今天 的 午餐 非常 丰盛 ， 同学们 很 开心 。",
            "Jīntiān de wǔcān fēicháng fēngshèng , tóngxuémen hěn kāixīn .",
            "今天的面试非常顺利，面试官很满意。"
        ),
        make_picture_choice(
            "u66_s3_p1_q7", "面试", "miànshì", "wawancara", "u66_s3_p1_opt7",
            [
                ("wawancara", "art_work_office", True),
                ("kemeja", "art_cloth_shirt", False),
                ("pagi", "art_sun_morning", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_pinyin_keyboard("u66_s3_p1_q8", "面试", "miànshì", "wawancara", "mianshi"),
        make_sentence_builder(
            "u66_s3_p1_q9", "Susun kalimat berikut",
            "Ibu mengirim sebuah paket oleh-oleh dari kampung halaman.",
            "妈妈 从 家乡 给 我 寄 来 一箱 特产",
            "Māma cóng jiāxiāng gěi wǒ jì lái yìxiāng tèchǎn",
            "妈妈从家乡给我寄来一箱特产。"
        ),
        make_match_pairs(
            "u66_s3_p1_q10", "u66_s3_p1_m10",
            [
                ("寄", "jì", "mengirim pos / paket"),
                ("面试", "miànshì", "wawancara"),
                ("顺利", "shùnlì", "lancar"),
                ("邮局", "yóujú", "kantor pos"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u66_s3_p2_q1", "实际", "shíjì", "nyata / praktis", "u66_s3_p2_opt1",
            [
                ("nyata / praktis", "art_gram_compare_scale", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u66_s3_p2_q2", "Susun kalimat berikut",
            "Rencana kerja harus disesuaikan dengan kondisi nyata perusahaan.",
            "工作 计划 必须 结合 公司 的 实际 情况",
            "Gōngzuò jìhuà bìxū jiéhé gōngsī de shíjì qíngkuàng",
            "工作计划必须结合公司的实际情况。"
        ),
        make_match_pairs(
            "u66_s3_p2_q3", "u66_s3_p2_m3",
            [
                ("实际", "shíjì", "nyata / praktis"),
                ("使用", "shǐyòng", "menggunakan"),
                ("情况", "qíngkuàng", "kondisi / situasi"),
                ("软件", "ruǎnjiàn", "perangkat lunak"),
            ]
        ),
        make_pinyin_keyboard("u66_s3_p2_q4", "实际", "shíjì", "nyata / praktis", "shiji"),
        make_sentence_builder(
            "u66_s3_p2_q5", "Apa yang Anda dengar?",
            "Dia sangat mahir menggunakan berbagai perangkat lunak perkantoran.",
            "她 非常 熟练 地 使用 各种 办公 软件",
            "Tā fēicháng shúliàn de shǐyòng gèzhǒng bàngōng ruǎnjiàn",
            "她非常熟练地使用各种办公软件。",
            is_listening=True
        ),
        make_sentence_choice(
            "u66_s3_p2_q6",
            "Sebelum menggunakan alat baru harap baca buku petunjuk dengan teliti.",
            "使用 新 设备 之前 请 仔细 阅读 说明书 。",
            "Shǐyòng xīn shèbèi zhīqián qǐng zǐxì yuèdú shuōmíngshū .",
            "离开 图书馆 之前 请 记得 归还 借阅证 。",
            "Líkāi túshūguǎn zhīqián qǐng jìde guīhuán jièyuèzhèng .",
            "进入 会议室 之前 请 主动 关闭 手机声 。",
            "Jìnrù huìyìshì zhīqián qǐng zhǔdòng guānbì shǒujīshēng .",
            "使用新设备之前请仔细阅读说明书。"
        ),
        make_picture_choice(
            "u66_s3_p2_q7", "使用", "shǐyòng", "menggunakan", "u66_s3_p2_opt7",
            [
                ("menggunakan", "art_edu_pen_pencil", True),
                ("telinga", "art_body_ear", False),
                ("hotel", "art_tour_hotel", False),
                ("tidur sakit", "art_med_bed_rest", False),
            ]
        ),
        make_pinyin_keyboard("u66_s3_p2_q8", "使用", "shǐyòng", "menggunakan", "shiyong"),
        make_sentence_builder(
            "u66_s3_p2_q9", "Susun kalimat berikut",
            "Kita perlu memecahkan masalah nyata di lapangan secara tepat.",
            "我们 要 学会 解决 工作 中 的 实际 问题",
            "Wǒmen yào xuéhuì jiějué gōngzuò zhōng de shíjì wèntí",
            "我们要学会解决工作中的实际问题。"
        ),
        make_match_pairs(
            "u66_s3_p2_q10", "u66_s3_p2_m10",
            [
                ("寄", "jì", "mengirim pos"),
                ("面试", "miànshì", "wawancara"),
                ("实际", "shíjì", "nyata / praktis"),
                ("使用", "shǐyòng", "menggunakan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 66 (条件, 应聘, 用于, 招聘)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u66_s4_p1_q1", "条件", "tiáojiàn", "syarat / kondisi", "u66_s4_p1_opt1",
            [
                ("syarat / kondisi", "art_edu_exam_test", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u66_s4_p1_q2", "Susun kalimat berikut",
            "Kualifikasi akademiknya sepenuhnya memenuhi persyaratan posisi ini.",
            "她 的 学历 和 经验 完全 符合 招聘 条件",
            "Tā de xuélì hé jīngyàn wánquán fúhé zhāopìn tiáojiàn",
            "她的学历和经验完全符合招聘条件。"
        ),
        make_match_pairs(
            "u66_s4_p1_q3", "u66_s4_p1_m3",
            [
                ("条件", "tiáojiàn", "syarat / kondisi"),
                ("应聘", "yìngpìn", "melamar pekerjaan"),
                ("符合", "fúhé", "memenuhi / sesuai"),
                ("职位", "zhíwèi", "jabatan / posisi"),
            ]
        ),
        make_pinyin_keyboard("u66_s4_p1_q4", "条件", "tiáojiàn", "syarat / kondisi", "tiaojian"),
        make_sentence_builder(
            "u66_s4_p1_q5", "Apa yang Anda dengar?",
            "Banyak lulusan universitas datang melamar posisi penerjemah ini.",
            "许多 大学 毕业生 来 应聘 这份 翻译 职位",
            "Xǔduō dàxué bìyèshēng lái yìngpìn zhèfèn fānyì zhíwèi",
            "许多大学毕业生来应聘这份翻译职位。",
            is_listening=True
        ),
        make_sentence_choice(
            "u66_s4_p1_q6",
            "Dia berhasil melamar pekerjaan impiannya di perusahaan internasional.",
            "她 顺利 应聘 到 了 那家 国际 公司 的 职位 。",
            "Tā shùnlì yìngpìn dào le nàjiā guójì gōngsī de zhíwèi .",
            "她 提前 预订 好 了 那家 海景 酒店 的 房间 。",
            "Tā tíqián yùdìng hǎo le nàjiā hǎijǐng jiǔdiàn de fángjiān .",
            "她 仔细 整理 完 了 自己 书房 书架 的 图书 。",
            "Tā zǐxì zhěnglǐ wán le zìjǐ shūfáng shūjià de túshū .",
            "她顺利应聘到了那家国际公司的职位。"
        ),
        make_picture_choice(
            "u66_s4_p1_q7", "应聘", "yìngpìn", "melamar pekerjaan", "u66_s4_p1_opt7",
            [
                ("melamar pekerjaan", "art_work_gentleman", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_pinyin_keyboard("u66_s4_p1_q8", "应聘", "yìngpìn", "melamar pekerjaan", "yingpin"),
        make_sentence_builder(
            "u66_s4_p1_q9", "Susun kalimat berikut",
            "Kondisi kerja dan fasilitas di kantor baru ini sangat baik.",
            "这间 新 办公室 的 工作 条件 非常 好",
            "Zhèjiān xīn bàngōngshì de gōngzuò tiáojiàn fēicháng hǎo",
            "这间新办公室的工作条件非常好。"
        ),
        make_match_pairs(
            "u66_s4_p1_q10", "u66_s4_p1_m10",
            [
                ("条件", "tiáojiàn", "syarat / kondisi"),
                ("应聘", "yìngpìn", "melamar pekerjaan"),
                ("学历", "xuélì", "latar pendidikan"),
                ("办公室", "bàngōngshì", "kantor"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u66_s4_p2_q1", "用于", "yòngyú", "digunakan untuk", "u66_s4_p2_opt1",
            [
                ("digunakan untuk", "art_edu_study", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u66_s4_p2_q2", "Susun kalimat berikut",
            "Dana beasiswa ini khusus digunakan untuk mendukung penelitian mahasiswa.",
            "这笔 资金 专门 用于 支持 大学生 研究",
            "Zhèbǐ zījīn zhuānmén yòngyú zhīchí dàxuéshēng yánjiū",
            "这笔资金专门用于支持大学生研究。"
        ),
        make_match_pairs(
            "u66_s4_p2_q3", "u66_s4_p2_m3",
            [
                ("用于", "yòngyú", "digunakan untuk"),
                ("招聘", "zhāopìn", "merekrut / lowongan"),
                ("资金", "zījīn", "dana"),
                ("人才", "réncái", "talenta / SDM unggul"),
            ]
        ),
        make_pinyin_keyboard("u66_s4_p2_q4", "用于", "yòngyú", "digunakan untuk", "yongyu"),
        make_sentence_builder(
            "u66_s4_p2_q5", "Apa yang Anda dengar?",
            "Universitas mengadakan bursa lowongan kerja musim semi bagi lulusan.",
            "大学 为 毕业生 举办 了 春季 招聘会",
            "Dàxué wèi bìyèshēng jǔbàn le chūnjì zhāopìnhuì",
            "大学为毕业生举办了春季招聘会。",
            is_listening=True
        ),
        make_sentence_choice(
            "u66_s4_p2_q6",
            "Perusahaan kami sedang merekrut beberapa insinyur perangkat lunak.",
            "我们 公司 正在 招聘 几位 软件 工程师 。",
            "Wǒmen gōngsī zhèngzài zhāopìn jǐwèi ruǎnjiàn gōngchéngshī .",
            "我们 学校 正在 举行 一场 足球 友谊赛 。",
            "Wǒmen xuéxiào zhèngzài jǔxíng yìchǎng zúqiú yǒuyìsài .",
            "我们 社区 正在 建设 一座 现代 图书馆 。",
            "Wǒmen shèqū zhèngzài jiànshè yízuò xiàndài túshūguǎn .",
            "我们公司正在招聘几位软件工程师。"
        ),
        make_picture_choice(
            "u66_s4_p2_q7", "招聘", "zhāopìn", "merekrut / lowongan", "u66_s4_p2_opt7",
            [
                ("merekrut / lowongan", "art_two_friends", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kebugaran", "art_sport_fitness", False),
            ]
        ),
        make_pinyin_keyboard("u66_s4_p2_q8", "招聘", "zhāopìn", "merekrut / lowongan", "zhaopin"),
        make_sentence_builder(
            "u66_s4_p2_q9", "Susun kalimat berikut",
            "Ruangan luas ini digunakan untuk mengadakan pelatihan pegawai baru.",
            "这间 大 教室 用于 举办 新 员工 培训",
            "Zhèjiān dà jiàoshì yòngyú jǔbàn xīn yuángōng péixùn",
            "这间大教室用于举办新员工培训。"
        ),
        make_match_pairs(
            "u66_s4_p2_q10", "u66_s4_p2_m10",
            [
                ("条件", "tiáojiàn", "syarat / kondisi"),
                ("应聘", "yìngpìn", "melamar kerja"),
                ("用于", "yòngyú", "digunakan untuk"),
                ("招聘", "zhāopìn", "merekrut"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 66 (着火, 支付, 职业, 祝贺)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u66_s5_p1_q1", "着火", "zháohuǒ", "terbakar / kebakaran", "u66_s5_p1_opt1",
            [
                ("terbakar / kebakaran", "art_weather_hot", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u66_s5_p1_q2", "Susun kalimat berikut",
            "Di pabrik harus memperhatikan keselamatan agar tidak terjadi kebakaran.",
            "工厂 里 要 注意 安全 防止 发生 着火",
            "Gōngchǎng li yào zhùyì ānquán fángzhǐ fāshēng zháohuǒ",
            "工厂里要注意安全，防止发生着火。"
        ),
        make_match_pairs(
            "u66_s5_p1_q3", "u66_s5_p1_m3",
            [
                ("着火", "zháohuǒ", "terbakar / kebakaran"),
                ("支付", "zhīfù", "membayar"),
                ("安全", "ānquán", "keselamatan"),
                ("手机", "shǒujī", "ponsel"),
            ]
        ),
        make_pinyin_keyboard("u66_s5_p1_q4", "着火", "zháohuǒ", "terbakar / kebakaran", "zhaohuo"),
        make_sentence_builder(
            "u66_s5_p1_q5", "Apa yang Anda dengar?",
            "Sekarang pelanggan dapat membayar dengan sangat praktis memakai ponsel.",
            "现在 顾客 可以 用 手机 方便 地 支付 费用",
            "Xiànzài gùkè kěyǐ yòng shǒujī fāngbiàn de zhīfù fèiyòng",
            "现在顾客可以用手机方便地支付费用。",
            is_listening=True
        ),
        make_sentence_choice(
            "u66_s5_p1_q6",
            "Apakah toko ini mendukung pembayaran melalui kartu bank?",
            "请问 这家 商店 支持 用 银行卡 支付 吗 ？",
            "Qǐngwèn zhèjiā shāngdiàn zhīchí yòng yínhángkǎ zhīfù ma ?",
            "请问 这趟 列车 经过 前面 火车站 停车 吗 ？",
            "Qǐngwèn zhètàng lièchē jīngguò qiánmiàn huǒchēzhàn tíngchē ma ?",
            "请问 这本 词典 适合 初级 学习者 阅读 吗 ？",
            "Qǐngwèn zhèběn cídiǎn shìhé chūjí xuéxízhě yuèdú ma ?",
            "请问这家商店支持用银行卡支付吗？"
        ),
        make_picture_choice(
            "u66_s5_p1_q7", "支付", "zhīfù", "membayar", "u66_s5_p1_opt7",
            [
                ("membayar", "art_yuan_currency", True),
                ("guru", "art_person_guru", False),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u66_s5_p1_q8", "支付", "zhīfù", "membayar", "zhifu"),
        make_sentence_builder(
            "u66_s5_p1_q9", "Susun kalimat berikut",
            "Jika gudang terbakar segera hubungi nomor pemadam kebakaran.",
            "如果 发现 仓库 着火 要 立刻 拨打 火警",
            "Rúguǒ fāxiàn cāngkù zháohuǒ yào lìkè bōdǎ huǒjǐng",
            "如果发现仓库着火，要立刻拨打火警。"
        ),
        make_match_pairs(
            "u66_s5_p1_q10", "u66_s5_p1_m10",
            [
                ("着火", "zháohuǒ", "terbakar / kebakaran"),
                ("支付", "zhīfù", "membayar"),
                ("费用", "fèiyòng", "biaya"),
                ("立刻", "lìkè", "segera"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u66_s5_p2_q1", "职业", "zhíyè", "profesi / pekerjaan", "u66_s5_p2_opt1",
            [
                ("profesi / pekerjaan", "art_person_dokter", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u66_s5_p2_q2", "Susun kalimat berikut",
            "Menjadi guru adalah profesi mulia yang sangat dihormati.",
            "教师 是 一项 非常 受人 尊敬 的 职业",
            "Jiàoshī shì yíxiàng fēicháng shòurén zūnjìng de zhíyè",
            "教师是一项非常受人尊敬的职业。"
        ),
        make_match_pairs(
            "u66_s5_p2_q3", "u66_s5_p2_m3",
            [
                ("职业", "zhíyè", "profesi / pekerjaan"),
                ("祝贺", "zhùhè", "mengucapkan selamat"),
                ("尊敬", "zūnjìng", "menghormati"),
                ("录取", "lùqǔ", "diterima / lolos seleksi"),
            ]
        ),
        make_pinyin_keyboard("u66_s5_p2_q4", "职业", "zhíyè", "profesi / pekerjaan", "zhiye"),
        make_sentence_builder(
            "u66_s5_p2_q5", "Apa yang Anda dengar?",
            "Selamat kepadamu telah diterima oleh perusahaan impian tersebut.",
            "热烈 祝贺 你 被 那家 理想 的 公司 录取",
            "Rèliè zhùhè nǐ bèi nàjiā lǐxiǎng de gōngsī lùqǔ",
            "热烈祝贺你被那家理想的公司录取。",
            is_listening=True
        ),
        make_sentence_choice(
            "u66_s5_p2_q6",
            "Teman-teman mengirim bunga untuk mengucapkan selamat atas jabatan barunya.",
            "朋友们 送来 鲜花 祝贺 他 找到 新 工作 。",
            "Péngyoumen sònglái xiānhuā zhùhè tā zhǎodào xīn gōngzuò .",
            "同学们 带来 词典 帮助 他 复习 新 词语 。",
            "Tóngxuémen dàilái cídiǎn bāngzhù tā fùxí xīn cíyǔ .",
            "家人们 做好 晚饭 等待 他 回到 老 房子 。",
            "Jiārénmen zuòhǎo wǎnfàn děngdài tā huídào lǎo fángzi .",
            "朋友们送来鲜花祝贺他找到新工作。"
        ),
        make_picture_choice(
            "u66_s5_p2_q7", "祝贺", "zhùhè", "mengucapkan selamat", "u66_s5_p2_opt7",
            [
                ("mengucapkan selamat", "art_trophy_celebration", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("hari ini", "art_cal_today", False),
                ("pasangan", "art_rel_couple", False),
            ]
        ),
        make_pinyin_keyboard("u66_s5_p2_q8", "祝贺", "zhùhè", "mengucapkan selamat", "zhuhe"),
        make_sentence_builder(
            "u66_s5_p2_q9", "Susun kalimat berikut",
            "Sebelum lulus sebaiknya merencanakan arah perkembangan karier sejak dini.",
            "毕业 前 应该 提前 做好 职业 发展 规划",
            "Bìyè qián yīnggāi tíqián zuòhǎo zhíyè fāzhǎn guīhuà",
            "毕业前应该提前做好职业发展规划。"
        ),
        make_match_pairs(
            "u66_s5_p2_q10", "u66_s5_p2_m10",
            [
                ("着火", "zháohuǒ", "terbakar"),
                ("支付", "zhīfù", "membayar"),
                ("职业", "zhíyè", "profesi / pekerjaan"),
                ("祝贺", "zhùhè", "mengucapkan selamat"),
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
// BAB 66: Rekrutmen, Wawancara & Awal Karier - STAGE {stage_num}
// =========================================================================

val bab66Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab66Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab66Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
