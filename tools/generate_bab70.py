#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 70 Kotlin Data Files (Stage 1 to Stage 5)
BAB 70: Profesi, Industri & Layanan Publik (行业分工、职业群体与服务)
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
# STAGE 1: Fondasi Kosakata Inti Bab 70 (厨师, 大巴, 感人, 歌手)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u70_s1_p1_q1", "厨师", "chúshī", "koki / juru masak", "u70_s1_p1_opt1",
            [
                ("koki / juru masak", "art_action_eat", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u70_s1_p1_q2", "Susun kalimat berikut",
            "Koki di restoran ini memasak hidangan yang sangat lezat.",
            "这家 餐厅 的 厨师 做 的 菜 非常 美味",
            "Zhèjiā cāntīng de chúshī zuò de cài fēicháng měiwèi",
            "这家餐厅的厨师做的菜非常美味。"
        ),
        make_match_pairs(
            "u70_s1_p1_q3", "u70_s1_p1_m3",
            [
                ("厨师", "chúshī", "koki / juru masak"),
                ("大巴", "dàbā", "bus besar"),
                ("美味", "měiwèi", "lezat"),
                ("景区", "jǐngqū", "kawasan wisata"),
            ]
        ),
        make_pinyin_keyboard("u70_s1_p1_q4", "厨师", "chúshī", "koki / juru masak", "chushi"),
        make_sentence_builder(
            "u70_s1_p1_q5", "Apa yang Anda dengar?",
            "Kami semua naik bus besar perusahaan menuju lokasi pelatihan.",
            "我们 一起 坐 公司 大巴 去 培训 基地",
            "Wǒmen yìqǐ zuò gōngsī dàbā qù péixùn jīdì",
            "我们一起坐公司大巴去培训基地。",
            is_listening=True
        ),
        make_sentence_choice(
            "u70_s1_p1_q6",
            "Bus besar wisata ini berangkat tepat pukul delapan pagi.",
            "这辆 旅游 大巴 早上 八点 准时 发车 。",
            "Zhèliàng lǚyóu dàbā zǎoshang bādiǎn zhǔnshí fāchē .",
            "这家 社区 医院 周末 全天 照常 开门 。",
            "Zhèjiā shèqū yīyuàn zhōumò quántiān zhàocháng kāimén .",
            "这本 中文 词典 内容 丰富 非常 实用 。",
            "Zhèběn Zhōngwén cídiǎn nèiróng fēngfù fēicháng shíyòng .",
            "这辆旅游大巴早上八点准时发车。"
        ),
        make_picture_choice(
            "u70_s1_p1_q7", "大巴", "dàbā", "bus besar", "u70_s1_p1_opt7",
            [
                ("bus besar", "art_trans_car", True),
                ("bandara", "art_tour_airport", False),
                ("roti", "art_food_bread", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u70_s1_p1_q8", "大巴", "dàbā", "bus besar", "daba"),
        make_sentence_builder(
            "u70_s1_p1_q9", "Susun kalimat berikut",
            "Koki senior itu sudah bekerja di hotel berbintang dua puluh tahun.",
            "那位 老 厨师 在 酒店 工作 了 二十年",
            "Nàwèi lǎo chúshī zài jiǔdiàn gōngzuò le èrshínián",
            "那位老厨师在酒店工作了二十年。"
        ),
        make_match_pairs(
            "u70_s1_p1_q10", "u70_s1_p1_m10",
            [
                ("厨师", "chúshī", "koki / juru masak"),
                ("大巴", "dàbā", "bus besar"),
                ("准时", "zhǔnshí", "tepat waktu"),
                ("酒店", "jiǔdiàn", "hotel"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u70_s1_p2_q1", "感人", "gǎnrén", "menyentuh hati", "u70_s1_p2_opt1",
            [
                ("menyentuh hati", "art_rel_care", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u70_s1_p2_q2", "Susun kalimat berikut",
            "Kisah pengabdian guru desa itu sungguh sangat menyentuh hati.",
            "那位 乡村 老师 的 故事 十分 感人",
            "Nàwèi xiāngcūn lǎoshī de gùshi shífēn gǎnrén",
            "那位乡村老师的故事十分感人。"
        ),
        make_match_pairs(
            "u70_s1_p2_q3", "u70_s1_p2_m3",
            [
                ("感人", "gǎnrén", "menyentuh hati"),
                ("歌手", "gēshǒu", "penyanyi"),
                ("歌声", "gēshēng", "suara nyanyian"),
                ("观众", "guānzhòng", "penonton"),
            ]
        ),
        make_pinyin_keyboard("u70_s1_p2_q4", "感人", "gǎnrén", "menyentuh hati", "ganren"),
        make_sentence_builder(
            "u70_s1_p2_q5", "Apa yang Anda dengar?",
            "Penyanyi muda ini membawakan lagu baru di atas panggung dengan merdu.",
            "这位 年轻 歌手 在 舞台 上 演唱 新歌",
            "Zhèwèi niánqīng gēshǒu zài wǔtái shang yǎnchàng xīngē",
            "这位年轻歌手在舞台上演唱新歌。",
            is_listening=True
        ),
        make_sentence_choice(
            "u70_s1_p2_q6",
            "Suara penyanyi terkenal itu merdu sekali dan menyentuh penonton.",
            "这位 著名 歌手 的 歌声 动听 又 感人 。",
            "Zhèwèi zhùmíng gēshǒu de gēshēng dòngtīng yòu gǎnrén .",
            "这座 现代 机场 的 环境 宽敞 又 明亮 。",
            "Zhèzuò xiàndài jīchǎng de huánjìng kuānchǎng yòu míngliàng .",
            "这台 全新 电脑 的 性能 稳定 又 快捷 。",
            "Zhètái quánxīn diànnǎo de xìngnéng wěndìng yòu kuàijié .",
            "这位著名歌手的歌声动听又感人。"
        ),
        make_picture_choice(
            "u70_s1_p2_q7", "歌手", "gēshǒu", "penyanyi", "u70_s1_p2_opt7",
            [
                ("penyanyi", "art_digi_music_sing", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamera", "art_digi_camera", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u70_s1_p2_q8", "歌手", "gēshǒu", "penyanyi", "geshou"),
        make_sentence_builder(
            "u70_s1_p2_q9", "Susun kalimat berikut",
            "Film dokumenter tentang para relawan ini sungguh menyentuh.",
            "这部 关于 志愿者 的 纪录片 非常 感人",
            "Zhèbù guānyú zhìyuànzhě de jìlùpiàn fēicháng gǎnrén",
            "这部关于志愿者的纪录片非常感人。"
        ),
        make_match_pairs(
            "u70_s1_p2_q10", "u70_s1_p2_m10",
            [
                ("厨师", "chúshī", "koki"),
                ("大巴", "dàbā", "bus besar"),
                ("感人", "gǎnrén", "menyentuh hati"),
                ("歌手", "gēshǒu", "penyanyi"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 70 (工人, 顾客, 会员, 记者)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u70_s2_p1_q1", "工人", "gōngrén", "pekerja / buruh", "u70_s2_p1_opt1",
            [
                ("pekerja / buruh", "art_work_gentleman", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u70_s2_p1_q2", "Susun kalimat berikut",
            "Para pekerja konstruksi bekerja keras membangun jembatan baru.",
            "建筑 工人 们 正在 辛勤 建设 这座 新桥",
            "Jiànzhù gōngrén men zhèngzài xīnqín jiànshè zhèzuò xīnqiáo",
            "建筑工人们正在辛勤建设这座新桥。"
        ),
        make_match_pairs(
            "u70_s2_p1_q3", "u70_s2_p1_m3",
            [
                ("工人", "gōngrén", "pekerja / buruh"),
                ("顾客", "gùkè", "pelanggan"),
                ("服务", "fúwù", "pelayanan"),
                ("热情", "rèqíng", "ramah / antusias"),
            ]
        ),
        make_pinyin_keyboard("u70_s2_p1_q4", "工人", "gōngrén", "pekerja / buruh", "gongren"),
        make_sentence_builder(
            "u70_s2_p1_q5", "Apa yang Anda dengar?",
            "Toko ini selalu menyambut setiap pelanggan dengan pelayanan ramah.",
            "这家 商店 总是 热情 地 为 每位 顾客 服务",
            "Zhèjiā shāngdiàn zǒngshì rèqíng de wèi měiwèi gùkè fúwù",
            "这家商店总是热情地为每位顾客服务。",
            is_listening=True
        ),
        make_sentence_choice(
            "u70_s2_p1_q6",
            "Kami terus meningkatkan mutu produk demi memenuhi kebutuhan pelanggan.",
            "我们 不断 提高 质量 以 满足 顾客 需求 。",
            "Wǒmen búduàn tígāo zhìliàng yǐ mǎnzú gùkè xūqiú .",
            "我们 决定 周末 一起 去 郊外 爬山 拍照 。",
            "Wǒmen juédìng zhōumò yìqǐ qù jiāowài páshān pāizhào .",
            "我们 每天 早晨 坚持 在 操场 跑步 锻炼 。",
            "Wǒmen měitiān zǎochen jiānchí zài cāochǎng pǎobù duànliàn .",
            "我们不断提高质量以满足顾客需求。"
        ),
        make_picture_choice(
            "u70_s2_p1_q7", "顾客", "gùkè", "pelanggan", "u70_s2_p1_opt7",
            [
                ("pelanggan", "art_shop_mall", True),
                ("tas", "art_cloth_bag", False),
                ("dingin", "art_weather_cold", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_pinyin_keyboard("u70_s2_p1_q8", "顾客", "gùkè", "pelanggan", "guke"),
        make_sentence_builder(
            "u70_s2_p1_q9", "Susun kalimat berikut",
            "Setiap pekerja di pabrik ini mengikuti pelatihan keselamatan rutin.",
            "工厂 每位 工人 都 参加 定期 安全 培训",
            "Gōngchǎng měiwèi gōngrén dōu cānjiā dìngqī ānquán péixùn",
            "工厂每位工人都参加定期安全培训。"
        ),
        make_match_pairs(
            "u70_s2_p1_q10", "u70_s2_p1_m10",
            [
                ("工人", "gōngrén", "pekerja / buruh"),
                ("顾客", "gùkè", "pelanggan"),
                ("需求", "xūqiú", "kebutuhan"),
                ("满足", "mǎnzú", "memenuhi"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u70_s2_p2_q1", "会员", "huìyuán", "anggota / member", "u70_s2_p2_opt1",
            [
                ("anggota / member", "art_person_single", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u70_s2_p2_q2", "Susun kalimat berikut",
            "Menjadi anggota toko buku ini mendapat potongan harga khusus.",
            "成为 这家 书店 的 会员 可以 享受 优惠",
            "Chéngwéi zhèjiā shūdiàn de huìyuán kěyǐ xiǎngshòu yōuhuì",
            "成为这家书店的会员可以享受优惠。"
        ),
        make_match_pairs(
            "u70_s2_p2_q3", "u70_s2_p2_m3",
            [
                ("会员", "huìyuán", "anggota / member"),
                ("记者", "jìzhě", "wartawan / reporter"),
                ("采访", "cǎifǎng", "mewawancarai (pers)"),
                ("优惠", "yōuhuì", "diskon / potongan"),
            ]
        ),
        make_pinyin_keyboard("u70_s2_p2_q4", "会员", "huìyuán", "anggota / member", "huiyuan"),
        make_sentence_builder(
            "u70_s2_p2_q5", "Apa yang Anda dengar?",
            "Seorang wartawan televisi sedang mewawancarai pemenang lomba sains.",
            "一位 电视台 记者 正在 采访 获奖 选手",
            "Yíwèi diànshìtái jìzhě zhèngzài cǎifǎng huòjiǎng xuǎnshǒu",
            "一位电视台记者正在采访获奖选手。",
            is_listening=True
        ),
        make_sentence_choice(
            "u70_s2_p2_q6",
            "Wartawan mencatat poin penting konferensi pers dengan sangat cepat.",
            "记者 在 发布 会上 飞快 地 记录 要点 。",
            "Jìzhě zài fābù huìshàng fēikuài de jìlù yàodiǎn .",
            "厨师 在 厨房 里面 熟练 地 切着 蔬菜 。",
            "Chúshī zài chúfáng lǐmiàn shúliàn de qiēzhe shūcài .",
            "司机 在 车站 门口 耐心 地 等待 旅客 。",
            "Sījī zài chēzhàn ménkǒu nàixīn de děngdài lǚkè .",
            "记者在发布会上飞快地记录要点。"
        ),
        make_picture_choice(
            "u70_s2_p2_q7", "记者", "jìzhě", "wartawan / reporter", "u70_s2_p2_opt7",
            [
                ("wartawan / reporter", "art_digi_camera", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ]
        ),
        make_pinyin_keyboard("u70_s2_p2_q8", "记者", "jìzhě", "wartawan / reporter", "jizhe"),
        make_sentence_builder(
            "u70_s2_p2_q9", "Susun kalimat berikut",
            "Apakah kamu sudah mendaftar menjadi anggota pusat kebugaran ini?",
            "你 已经 办理 这家 健身房 的 会员卡 了 吗",
            "Nǐ yǐjīng bànlǐ zhèjiā jiànshēnfáng de huìyuánkǎ le ma",
            "你已经办理这家健身房的会员卡了吗？"
        ),
        make_match_pairs(
            "u70_s2_p2_q10", "u70_s2_p2_m10",
            [
                ("工人", "gōngrén", "pekerja"),
                ("顾客", "gùkè", "pelanggan"),
                ("会员", "huìyuán", "anggota / member"),
                ("记者", "jìzhě", "wartawan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 70 (教练, 教师, 警察, 课程)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u70_s3_p1_q1", "教练", "jiàoliàn", "pelatih", "u70_s3_p1_opt1",
            [
                ("pelatih", "art_sport_fitness", True),
                ("mandi", "art_clean_bath", False),
                ("mantel", "art_cloth_coat", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_sentence_builder(
            "u70_s3_p1_q2", "Susun kalimat berikut",
            "Pelatih sepak bola membimbing para atlet berlatih setiap sore.",
            "足球 教练 每天 下午 指导 队员 认真 训练",
            "Zúqiú jiàoliàn měitiān xiàwǔ zhǐdǎo duìyuán rènzhēn xùnliàn",
            "足球教练每天下午指导队员认真训练。"
        ),
        make_match_pairs(
            "u70_s3_p1_q3", "u70_s3_p1_m3",
            [
                ("教练", "jiàoliàn", "pelatih"),
                ("教师", "jiàoshī", "guru / pendidik"),
                ("训练", "xùnliàn", "latihan"),
                ("尊敬", "zūnjìng", "menghormati"),
            ]
        ),
        make_pinyin_keyboard("u70_s3_p1_q4", "教练", "jiàoliàn", "pelatih", "jiaolian"),
        make_sentence_builder(
            "u70_s3_p1_q5", "Apa yang Anda dengar?",
            "Setiap tanggal sepuluh September di Tiongkok diperingati Hari Guru.",
            "每年 九月 十日 是 中国 隆重 的 教师节",
            "Měinián jiǔyuè shírì shì Zhōngguó lóngzhòng de Jiàoshījié",
            "每年九月十日是中国隆重的教师节。",
            is_listening=True
        ),
        make_sentence_choice(
            "u70_s3_p1_q6",
            "Guru yang berpengalaman selalu sabar menjawab pertanyaan murid.",
            "经验 丰富 的 教师 总是 耐心 解答 问题 。",
            "Jīngyàn fēngfù de jiàoshī zǒngshì nàixīn jiědá wèntí .",
            "技术 高超 的 厨师 总是 精心 挑选 食材 。",
            "Jìshù gāochāo de chúshī zǒngshì jīngxīn tiāoxuǎn shícái .",
            "热情 周到 的 导游 总是 细致 介绍 景点 。",
            "Rèqíng zhōudào de dǎoyóu zǒngshì xìzhì jièshào jǐngdiǎn .",
            "经验丰富的教师总是耐心解答问题。"
        ),
        make_picture_choice(
            "u70_s3_p1_q7", "教师", "jiàoshī", "guru / pendidik", "u70_s3_p1_opt7",
            [
                ("guru / pendidik", "art_person_guru", True),
                ("kemeja", "art_cloth_shirt", False),
                ("pagi", "art_sun_morning", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_pinyin_keyboard("u70_s3_p1_q8", "教师", "jiàoshī", "guru / pendidik", "jiaoshi"),
        make_sentence_builder(
            "u70_s3_p1_q9", "Susun kalimat berikut",
            "Pelatih renang mengajar anak-anak berenang dengan sabar dan aman.",
            "游泳 教练 耐心 地 教 孩子们 学习 游泳",
            "Yóuyǒng jiàoliàn nàixīn de jiāo háizimen xuéxí yóuyǒng",
            "游泳教练耐心地教孩子们学习游泳。"
        ),
        make_match_pairs(
            "u70_s3_p1_q10", "u70_s3_p1_m10",
            [
                ("教练", "jiàoliàn", "pelatih"),
                ("教师", "jiàoshī", "guru / pendidik"),
                ("耐心", "nàixīn", "sabar"),
                ("指导", "zhǐdǎo", "membimbing"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u70_s3_p2_q1", "警察", "jǐngchá", "polisi", "u70_s3_p2_opt1",
            [
                ("polisi", "art_person_dokter", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u70_s3_p2_q2", "Susun kalimat berikut",
            "Polisi lalu lintas mengatur kendaraan di persimpangan dengan sigap.",
            "交通 警察 在 路口 指挥 车辆 有序 通行",
            "Jiāotōng jǐngchá zài lùkǒu zhǐhuī chēliàng yǒuxù tōngxíng",
            "交通警察在路口指挥车辆有序通行。"
        ),
        make_match_pairs(
            "u70_s3_p2_q3", "u70_s3_p2_m3",
            [
                ("警察", "jǐngchá", "polisi"),
                ("课程", "kèchéng", "kurikulum / mata kuliah"),
                ("安全", "ānquán", "keamanan"),
                ("选择", "xuǎnzé", "memilih"),
            ]
        ),
        make_pinyin_keyboard("u70_s3_p2_q4", "警察", "jǐngchá", "polisi", "jingcha"),
        make_sentence_builder(
            "u70_s3_p2_q5", "Apa yang Anda dengar?",
            "Semester ini universitas membuka banyak mata kuliah budaya yang menarik.",
            "这学期 大学 开设 了 许多 有趣 的 文化 课程",
            "Zhèxuéqī dàxué kāishè le xǔduō yǒuqù de wénhuà kèchéng",
            "这学期大学开设了许多有趣的文化课程。",
            is_listening=True
        ),
        make_sentence_choice(
            "u70_s3_p2_q6",
            "Polisi membantu anak tersesat itu menemukan kembali orang tuanya.",
            "警察 叔叔 帮 迷路 的 小朋友 找到 了 父母 。",
            "Jǐngchá shūshu bāng mílù de xiǎopéngyou zhǎodào le fùmǔ .",
            "外卖 小哥 顶 细雨 把 热乎 的 午餐 送到 了 门口 。",
            "Wàimài xiǎogē dǐng xìyǔ bǎ rèhu de wǔcān sòngdào le ménkǒu .",
            "医生 阿姨 给 感冒 的 患者 开好 了 对症 良药 。",
            "Yīshēng āyí gěi gǎnmào de huànzhě kāihǎo le duìzhèng liángyào .",
            "警察叔叔帮迷路的小朋友找到了父母。"
        ),
        make_picture_choice(
            "u70_s3_p2_q7", "课程", "kèchéng", "kurikulum / mata kuliah", "u70_s3_p2_opt7",
            [
                ("kurikulum / mata kuliah", "art_edu_classroom", True),
                ("telinga", "art_body_ear", False),
                ("hotel", "art_tour_hotel", False),
                ("istirahat sakit", "art_med_bed_rest", False),
            ]
        ),
        make_pinyin_keyboard("u70_s3_p2_q8", "课程", "kèchéng", "kurikulum / mata kuliah", "kecheng"),
        make_sentence_builder(
            "u70_s3_p2_q9", "Susun kalimat berikut",
            "Jadwal mata kuliah bahasa Mandarin daring ini sangat fleksibel.",
            "这套 在线 汉语 课程 的 时间 非常 灵活",
            "Zhètào zàixiàn Hànyǔ kèchéng de shíjiān fēicháng línghuó",
            "这套在线汉语课程的时间非常灵活。"
        ),
        make_match_pairs(
            "u70_s3_p2_q10", "u70_s3_p2_m10",
            [
                ("教练", "jiàoliàn", "pelatih"),
                ("教师", "jiàoshī", "guru / pendidik"),
                ("警察", "jǐngchá", "polisi"),
                ("课程", "kèchéng", "kurikulum / mata kuliah"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 70 (律师, 人生, 人员, 食堂)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u70_s4_p1_q1", "律师", "lǜshī", "pengacara", "u70_s4_p1_opt1",
            [
                ("pengacara", "art_gram_compare_scale", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u70_s4_p1_q2", "Susun kalimat berikut",
            "Sebelum menandatangani kontrak bisnis sebaiknya berkonsultasi dengan pengacara.",
            "签 商业 合同 前 最好 先 咨询 专业 律师",
            "Qiān shāngyè hétong qián zuìhǎo xiān zīxún zhuānyè lǜshī",
            "签商业合同前最好先咨询专业律师。"
        ),
        make_match_pairs(
            "u70_s4_p1_q3", "u70_s4_p1_m3",
            [
                ("律师", "lǜshī", "pengacara"),
                ("人生", "rénshēng", "kehidupan manusia"),
                ("合同", "hétong", "kontrak"),
                ("经历", "jīnglì", "pengalaman hidup"),
            ]
        ),
        make_pinyin_keyboard("u70_s4_p1_q4", "律师", "lǜshī", "pengacara", "lvshi"),
        make_sentence_builder(
            "u70_s4_p1_q5", "Apa yang Anda dengar?",
            "Setiap tantangan adalah pelajaran berharga dalam perjalanan kehidupan.",
            "每次 挑战 都 是 人生 旅途 中 宝贵 的 财富",
            "Měicì tiǎozhàn dōu shì rénshēng lǚtú zhōng bǎoguì de cáifù",
            "每次挑战都是人生旅途中宝贵的财富。",
            is_listening=True
        ),
        make_sentence_choice(
            "u70_s4_p1_q6",
            "Pengacara tersebut bekerja profesional menjaga hak hukum kliennya.",
            "这位 律师 专业 地 维护 着 客户 的 权益 。",
            "Zhèwèi lǜshī zhuānyè de wéihù zhe kèhù de quányì .",
            "这位 画家 专心 地 描绘 着 江南 的 秋景 。",
            "Zhèwèi huàjiā zhuānxīn de miáohuì zhe Jiāngnán de qiūjǐng .",
            "这位 园丁 细心 地 照顾 着 花园 的 玫瑰 。",
            "Zhèwèi yuándīng xìxīn de zhàogù zhe huāyuán de méiguī .",
            "这位律师专业地维护着客户的权益。"
        ),
        make_picture_choice(
            "u70_s4_p1_q7", "人生", "rénshēng", "kehidupan manusia", "u70_s4_p1_opt7",
            [
                ("kehidupan manusia", "art_tour_travel", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_pinyin_keyboard("u70_s4_p1_q8", "人生", "rénshēng", "kehidupan manusia", "rensheng"),
        make_sentence_builder(
            "u70_s4_p1_q9", "Susun kalimat berikut",
            "Membaca buku bermutu memperluas wawasan dan memperkaya kehidupan.",
            "阅读 好书 能 开阔 眼界 丰富 我们 的 人生",
            "Yuèdú hǎoshū néng kāikuò yǎnjiè fēngfù wǒmen de rénshēng",
            "阅读好书能开阔眼界，丰富我们的人生。"
        ),
        make_match_pairs(
            "u70_s4_p1_q10", "u70_s4_p1_m10",
            [
                ("律师", "lǜshī", "pengacara"),
                ("人生", "rénshēng", "kehidupan manusia"),
                ("咨询", "zīxún", "berkonsultasi"),
                ("财富", "cáifù", "kekayaan / aset"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u70_s4_p2_q1", "人员", "rényuán", "personel / staf", "u70_s4_p2_opt1",
            [
                ("personel / staf", "art_two_friends", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u70_s4_p2_q2", "Susun kalimat berikut",
            "Staf layanan bandara dengan ramah membantu penumpang mengurus bagasi.",
            "机场 工作 人员 热情 帮助 旅客 办理 托运",
            "Jīchǎng gōngzuò rényuán rèqíng bāngzhù lǚkè bànlǐ tuōyùn",
            "机场工作人员热情帮助旅客办理托运。"
        ),
        make_match_pairs(
            "u70_s4_p2_q3", "u70_s4_p2_m3",
            [
                ("人员", "rényuán", "personel / staf"),
                ("食堂", "shítáng", "kantin / ruang makan"),
                ("旅客", "lǚkè", "penumpang / wisatawan"),
                ("卫生", "wèishēng", "kebersihan"),
            ]
        ),
        make_pinyin_keyboard("u70_s4_p2_q4", "人员", "rényuán", "personel / staf", "renyuan"),
        make_sentence_builder(
            "u70_s4_p2_q5", "Apa yang Anda dengar?",
            "Makanan di kantin kampus kami bersih, terjangkau, dan beragam.",
            "学校 食堂 的 饭菜 既 卫生 又 便宜 丰富",
            "Xuéxiào shítáng de fàncài jì wèishēng yòu piányi fēngfù",
            "学校食堂的饭菜既卫生又便宜丰富。",
            is_listening=True
        ),
        make_sentence_choice(
            "u70_s4_p2_q6",
            "Siang ini mari kita makan bersama di kantin perusahaan.",
            "今天 中午 我们 一起 去 公司 食堂 吃饭 吧 。",
            "Jīntiān zhōngwǔ wǒmen yìqǐ qù gōngsī shítáng chīfàn ba .",
            "明天 上午 我们 一起 去 城市 公园 散步 吧 。",
            "Míngtiān shàngwǔ wǒmen yìqǐ qù chéngshì gōngyuán sànbù ba .",
            "周末 下午 我们 一起 去 体育 中心 打球 吧 。",
            "Zhōumò xiàwǔ wǒmen yìqǐ qù tǐyù zhōngxīn dǎqiú ba .",
            "今天中午我们一起去公司食堂吃饭吧。"
        ),
        make_picture_choice(
            "u70_s4_p2_q7", "食堂", "shítáng", "kantin / ruang makan", "u70_s4_p2_opt7",
            [
                ("kantin / ruang makan", "art_food_rice", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_pinyin_keyboard("u70_s4_p2_q8", "食堂", "shítáng", "kantin / ruang makan", "shitang"),
        make_sentence_builder(
            "u70_s4_p2_q9", "Susun kalimat berikut",
            "Seluruh personel penyelenggara acara sudah tiba di lokasi lebih awal.",
            "所有 活动 工作 人员 都 已经 提前 到场",
            "Suǒyǒu huódòng gōngzuò rényuán dōu yǐjīng tíqián dàochǎng",
            "所有活动工作人员都已经提前到场。"
        ),
        make_match_pairs(
            "u70_s4_p2_q10", "u70_s4_p2_m10",
            [
                ("律师", "lǜshī", "pengacara"),
                ("人生", "rénshēng", "kehidupan manusia"),
                ("人员", "rényuán", "personel / staf"),
                ("食堂", "shítáng", "kantin"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 70 (使馆, 演员, 用来, 值得)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u70_s5_p1_q1", "使馆", "shǐguǎn", "kedutaan besar", "u70_s5_p1_opt1",
            [
                ("kedutaan besar", "art_edu_school", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u70_s5_p1_q2", "Susun kalimat berikut",
            "Besok pagi dia pergi ke kedutaan mengurus visa studi.",
            "明天 上午 他 要 去 使馆 办理 留学 签证",
            "Míngtiān shàngwǔ tā yào qù shǐguǎn bànlǐ liúxué qiānzhèng",
            "明天上午他要去使馆办理留学签证。"
        ),
        make_match_pairs(
            "u70_s5_p1_q3", "u70_s5_p1_m3",
            [
                ("使馆", "shǐguǎn", "kedutaan besar"),
                ("演员", "yǎnyuán", "aktor / pemeran"),
                ("签证", "qiānzhèng", "visa"),
                ("表演", "biǎoyǎn", "pertunjukan / akting"),
            ]
        ),
        make_pinyin_keyboard("u70_s5_p1_q4", "使馆", "shǐguǎn", "kedutaan besar", "shiguan"),
        make_sentence_builder(
            "u70_s5_p1_q5", "Apa yang Anda dengar?",
            "Aktor utama dalam drama panggung ini berakting sangat memukau.",
            "这部 话剧 的 主角 演员 表演 十分 精彩",
            "Zhèbù huàjù de zhǔjué yǎnyuán biǎoyǎn shífēn jīngcǎi",
            "这部话剧的主角演员表演十分精彩。",
            is_listening=True
        ),
        make_sentence_choice(
            "u70_s5_p1_q6",
            "Kedutaan sering mengadakan festival pertukaran budaya antarnegara.",
            "使馆 经常 举办 各国 文化 交流 活动 。",
            "Shǐguǎn jīngcháng jǔbàn gèguó wénhuà jiāoliú huódòng .",
            "书店 经常 推荐 经典 文学 阅读 书单 。",
            "Shūdiàn jīngcháng tuījiàn jīngdiǎn wénxué yuèdú shūdān .",
            "公园 经常 吸引 附近 居民 晨练 散步 。",
            "Gōngyuán jīngcháng xīyǐn fùjìn jūmín chénliàn sànbù .",
            "使馆经常举办各国文化交流活动。"
        ),
        make_picture_choice(
            "u70_s5_p1_q7", "演员", "yǎnyuán", "aktor / pemeran", "u70_s5_p1_opt7",
            [
                ("aktor / pemeran", "art_hobby_painting", True),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_pinyin_keyboard("u70_s5_p1_q8", "演员", "yǎnyuán", "aktor / pemeran", "yanyuan"),
        make_sentence_builder(
            "u70_s5_p1_q9", "Susun kalimat berikut",
            "Setelah pertunjukan berakhir semua penonton bertepuk tangan bagi para pemeran.",
            "演出 结束 后 观众 为 演员 热烈 鼓掌",
            "Yǎnchū jiéshù hòu guānzhòng wèi yǎnyuán rèliè gǔzhǎng",
            "演出结束后观众为演员热烈鼓掌。"
        ),
        make_match_pairs(
            "u70_s5_p1_q10", "u70_s5_p1_m10",
            [
                ("使馆", "shǐguǎn", "kedutaan besar"),
                ("演员", "yǎnyuán", "aktor / pemeran"),
                ("演出", "yǎnchū", "pertunjukan"),
                ("鼓掌", "gǔzhǎng", "bertepuk tangan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u70_s5_p2_q1", "用来", "yònglái", "digunakan untuk", "u70_s5_p2_opt1",
            [
                ("digunakan untuk", "art_edu_pen_pencil", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u70_s5_p2_q2", "Susun kalimat berikut",
            "Buku catatan ini digunakan untuk mencatat kosakata baru setiap hari.",
            "这个 笔记本 用来 记录 每天 学 的 生词",
            "Zhège bǐjìběn yònglái jìlù měitiān xué de shēngcí",
            "这个笔记本用来记录每天学的生词。"
        ),
        make_match_pairs(
            "u70_s5_p2_q3", "u70_s5_p2_m3",
            [
                ("用来", "yònglái", "digunakan untuk"),
                ("值得", "zhídé", "layak / pantas"),
                ("信任", "xìnrèn", "kepercayaan"),
                ("榜样", "bǎngyàng", "teladan"),
            ]
        ),
        make_pinyin_keyboard("u70_s5_p2_q4", "用来", "yònglái", "digunakan untuk", "yonglai"),
        make_sentence_builder(
            "u70_s5_p2_q5", "Apa yang Anda dengar?",
            "Semangat dedikasi para pekerja ini sungguh layak kita teladani.",
            "这些 敬业 员工 的 精神 非常 值得 我们 学习",
            "Zhèxiē jìngyè yuángōng de jīngshén fēicháng zhídé wǒmen xuéxí",
            "这些敬业员工的精神非常值得我们学习。",
            is_listening=True
        ),
        make_sentence_choice(
            "u70_s5_p2_q6",
            "Museum sejarah kota ini sangat layak untuk dikunjungi sekali.",
            "这座 城市 的 历史 博物馆 非常 值得 一看 。",
            "Zhèzuò chéngshì de lìshǐ bówùguǎn fēicháng zhídé yíkàn .",
            "这家 巷口 的 传统 面馆 每天 生意 红火 。",
            "Zhèjiā xiàngkǒu de chuántǒng miànguǎn měitiān shēngyi hónghuo .",
            "这趟 早上 的 高速 列车 座位 十分 宽敞 。",
            "Zhètàng zǎoshang de gāosù lièchē zuòwèi shífēn kuānchǎng .",
            "这座城市的历史博物馆非常值得一看。"
        ),
        make_picture_choice(
            "u70_s5_p2_q7", "值得", "zhídé", "layak / pantas", "u70_s5_p2_opt7",
            [
                ("layak / pantas", "art_trophy_celebration", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("hari ini", "art_cal_today", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_pinyin_keyboard("u70_s5_p2_q8", "值得", "zhídé", "layak / pantas", "zhide"),
        make_sentence_builder(
            "u70_s5_p2_q9", "Susun kalimat berikut",
            "Ruang serbaguna ini digunakan untuk menyelenggarakan seminar dan pameran.",
            "这间 大厅 用来 举办 学术 讲座 和 展览",
            "Zhèjiān dàtīng yònglái jǔbàn xuéshù jiǎngzuò hé zhǎnlǎn",
            "这间大厅用来举办学术讲座和展览。"
        ),
        make_match_pairs(
            "u70_s5_p2_q10", "u70_s5_p2_m10",
            [
                ("使馆", "shǐguǎn", "kedutaan besar"),
                ("演员", "yǎnyuán", "aktor / pemeran"),
                ("用来", "yònglái", "digunakan untuk"),
                ("值得", "zhídé", "layak / pantas"),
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
// BAB 70: Profesi, Industri & Layanan Publik - STAGE {stage_num}
// =========================================================================

val bab70Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab70Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab70Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
