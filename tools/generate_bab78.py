#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 78 Kotlin Data Files (Stage 1 to Stage 5)
BAB 78: Media Massa, Berita & Iklan (新闻传媒、广播出版与广告)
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
    for _, _, t in pairs:
        assert len(t) <= 28, f"Match pair translation too long ({len(t)}): {t}"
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
# STAGE 1: Fondasi Kosakata Inti Bab 78 (本科, 播放, 不满, 出行)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u78_s1_p1_q1", "本科", "běnkē", "program sarjana S1", "u78_s1_p1_opt1",
            [
                ("program sarjana S1", "art_edu_school", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u78_s1_p1_q2", "Susun kalimat berikut",
            "Jurusan sarjana S1 yang dia ambil di universitas adalah jurnalistik.",
            "她 大学 本科 学 的 专业 是 新闻 传播",
            "Tā dàxué běnkē xué de zhuānyè shì xīnwén chuánbō",
            "她大学本科学的专业是新闻传播。"
        ),
        make_match_pairs(
            "u78_s1_p1_q3", "u78_s1_p1_m3",
            [
                ("本科", "běnkē", "program sarjana S1"),
                ("播放", "bōfàng", "menyiarkan / memutar"),
                ("新闻", "xīnwén", "berita"),
                ("节目", "jiémù", "acara / program"),
            ]
        ),
        make_pinyin_keyboard("u78_s1_p1_q4", "本科", "běnkē", "program sarjana S1", "benke"),
        make_sentence_builder(
            "u78_s1_p1_q5", "Apa yang Anda dengar?",
            "Stasiun televisi malam ini pukul delapan menyiarkan film dokumenter baru.",
            "电视台 今晚 八点 准时 播放 最新 纪录片",
            "Diànshìtái jīnwǎn bādiǎn zhǔnshí bōfàng zuìxīn jìlùpiàn",
            "电视台今晚八点准时播放最新纪录片。",
            is_listening=True
        ),
        make_sentence_choice(
            "u78_s1_p1_q6",
            "Layar besar di alun-alun sedang menayangkan iklan layanan masyarakat.",
            "广场 大屏幕 正在 播放 公益 宣传 广告 。",
            "Guǎngchǎng dàpíngmù zhèngzài bōfàng gōngyì xuānchuán guǎnggào .",
            "学校 图书馆 每天 接待 许多 借书 学生 。",
            "Xuéxiào túshūguǎn měitiān jiēdài xǔduō jièshū xuésheng .",
            "社区 菜市场 早上 摆满 各种 新鲜 蔬菜 。",
            "Shèqū càishìchǎng zǎoshang bǎimǎn gèzhǒng xīnxiān shūcài .",
            "广场大屏幕正在播放公益宣传广告。"
        ),
        make_picture_choice(
            "u78_s1_p1_q7", "播放", "bōfàng", "menyiarkan / memutar", "u78_s1_p1_opt7",
            [
                ("menyiarkan / memutar", "art_digi_camera", True),
                ("bandara", "art_tour_airport", False),
                ("roti", "art_food_bread", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u78_s1_p1_q8", "播放", "bōfàng", "menyiarkan / memutar", "bofang"),
        make_sentence_builder(
            "u78_s1_p1_q9", "Susun kalimat berikut",
            "Setelah lulus sarjana S1 dia langsung bekerja di kantor berita.",
            "本科 毕业 后 他 直接 进入 报社 工作",
            "Běnkē bìyè hòu tā zhíjiē jìnrù bàoshè gōngzuò",
            "本科毕业后他直接进入报社工作。"
        ),
        make_match_pairs(
            "u78_s1_p1_q10", "u78_s1_p1_m10",
            [
                ("本科", "běnkē", "sarjana S1"),
                ("播放", "bōfàng", "menyiarkan / memutar"),
                ("报社", "bàoshè", "kantor surat kabar"),
                ("屏幕", "píngmù", "layar"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u78_s1_p2_q1", "不满", "bùmǎn", "tidak puas", "u78_s1_p2_opt1",
            [
                ("tidak puas", "art_weather_rain", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u78_s1_p2_q2", "Susun kalimat berikut",
            "Sebagian penonton menyatakan tidak puas terhadap penundaan siaran acara.",
            "部分 观众 对 节目 推迟 播出 表示 不满",
            "Bùfen guānzhòng duì jiémù tuīchí bōchū biǎoshì bùmǎn",
            "部分观众对节目推迟播出表示不满。"
        ),
        make_match_pairs(
            "u78_s1_p2_q3", "u78_s1_p2_m3",
            [
                ("不满", "bùmǎn", "tidak puas"),
                ("出行", "chūxíng", "bepergian"),
                ("推迟", "tuīchí", "menunda"),
                ("环保", "huánbǎo", "ramah lingkungan"),
            ]
        ),
        make_pinyin_keyboard("u78_s1_p2_q4", "不满", "bùmǎn", "tidak puas", "buman"),
        make_sentence_builder(
            "u78_s1_p2_q5", "Apa yang Anda dengar?",
            "Laporan berita pagi mengingatkan warga memperhatikan cuaca saat bepergian.",
            "早间 新闻 提醒 市民 出行 时 注意 天气",
            "Zǎojiān xīnwén tíxǐng shìmín chūxíng shí zhùyì tiānqì",
            "早间新闻提醒市民出行时注意天气。",
            is_listening=True
        ),
        make_sentence_choice(
            "u78_s1_p2_q6",
            "Jaringan kereta bawah tanah baru membuat perjalanan warga makin mudah.",
            "新 地铁 开通 让 市民 日常 出行 更 方便 。",
            "Xīn dìtiě kāitōng ràng shìmín rìcháng chūxíng gèng fāngbiàn .",
            "新 公园 建成 让 老人 每天 散步 更 惬意 。",
            "Xīn gōngyuán jiànchéng ràng lǎorén měitiān sànbù gèng qièyì .",
            "新 餐厅 开业 让 附近 同事 午餐 更 丰富 。",
            "Xīn cāntīng kāiyè ràng fùjìn tóngshì wǔcān gèng fēngfù .",
            "新地铁开通让市民日常出行更方便。"
        ),
        make_picture_choice(
            "u78_s1_p2_q7", "出行", "chūxíng", "bepergian", "u78_s1_p2_opt7",
            [
                ("bepergian", "art_tour_travel", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamera", "art_digi_camera", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u78_s1_p2_q8", "出行", "chūxíng", "bepergian", "chuxing"),
        make_sentence_builder(
            "u78_s1_p2_q9", "Susun kalimat berikut",
            "Jika pelanggan tidak puas dengan layanan kita harus segera memperbaiki.",
            "如果 顾客 表示 不满 我们 必须 及时 改进",
            "Rúguǒ gùkè biǎoshì bùmǎn wǒmen bìxū jíshí gǎijìn",
            "如果顾客表示不满，我们必须及时改进。"
        ),
        make_match_pairs(
            "u78_s1_p2_q10", "u78_s1_p2_m10",
            [
                ("本科", "běnkē", "sarjana S1"),
                ("播放", "bōfàng", "menyiarkan"),
                ("不满", "bùmǎn", "tidak puas"),
                ("出行", "chūxíng", "bepergian"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 78 (道, 道歉, 读者, 发出)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u78_s2_p1_q1", "道", "dào", "jalan / satuan soal", "u78_s2_p1_opt1",
            [
                ("jalan / satuan soal", "art_edu_exam_test", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u78_s2_p1_q2", "Susun kalimat berikut",
            "Setelah hujan reda muncul seberkas pelangi indah di langit.",
            "雨停 以后 天空 中 出现 了 一 道 彩虹",
            "Yǔtíng yǐhòu tiānkōng zhōng chūxiàn le yí dào cǎihóng",
            "雨停以后，天空中出现了一道彩虹。"
        ),
        make_match_pairs(
            "u78_s2_p1_q3", "u78_s2_p1_m3",
            [
                ("道", "dào", "jalan / satuan berkas"),
                ("道歉", "dàoqiàn", "meminta maaf"),
                ("诚恳", "chéngkěn", "tulus"),
                ("失误", "shīwù", "kekeliruan"),
            ]
        ),
        make_pinyin_keyboard("u78_s2_p1_q4", "道", "dào", "jalan / satuan", "dao"),
        make_sentence_builder(
            "u78_s2_p1_q5", "Apa yang Anda dengar?",
            "Redaksi surat kabar menyampaikan permintaan maaf tulus atas kekeliruan cetak.",
            "报社 就 印刷 失误 向 读者 诚恳 道歉",
            "Bàoshè jiù yìnshuā shīwù xiàng dúzhě chéngkěn dàoqiàn",
            "报社就印刷失误向读者诚恳道歉。",
            is_listening=True
        ),
        make_sentence_choice(
            "u78_s2_p1_q6",
            "Jika berbuat salah kita hendaknya berani mengakui dan meminta maaf.",
            "做错 事情 应该 主动 承认 错误 并 道歉 。",
            "Zuòcuò shìqing yīnggāi zhǔdòng chéngrèn cuòwù bìng dàoqiàn .",
            "到达 车站 之后 应该 提前 检票 准备 上车 。",
            "Dàodá chēzhàn zhīhòu yīnggāi tíqián jiǎnpiào zhǔnbèi shàngchē .",
            "进入 公园 参观 应该 爱护 花草 保持 清洁 。",
            "Jìnrù gōngyuán cānguān yīnggāi àihù huācǎo bǎochí qīngjié .",
            "做错事情应该主动承认错误并道歉。"
        ),
        make_picture_choice(
            "u78_s2_p1_q7", "道歉", "dàoqiàn", "meminta maaf", "u78_s2_p1_opt7",
            [
                ("meminta maaf", "art_rel_care", True),
                ("tas", "art_cloth_bag", False),
                ("dingin", "art_weather_cold", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_pinyin_keyboard("u78_s2_p1_q8", "道歉", "dàoqiàn", "meminta maaf", "daoqian"),
        make_sentence_builder(
            "u78_s2_p1_q9", "Susun kalimat berikut",
            "Dalam acara kuliner itu koki menyiapkan tiga hidangan khas lezat.",
            "美食 节目 里 厨师 准备 了 三 道 特色菜",
            "Měishí jiémù li chúshī zhǔnbèi le sān dào tèsècài",
            "美食节目里厨师准备了三道特色菜。"
        ),
        make_match_pairs(
            "u78_s2_p1_q10", "u78_s2_p1_m10",
            [
                ("道", "dào", "jalan / satuan hidangan"),
                ("道歉", "dàoqiàn", "meminta maaf"),
                ("彩虹", "cǎihóng", "pelangi"),
                ("美食", "měishí", "kuliner lezat"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u78_s2_p2_q1", "读者", "dúzhě", "pembaca", "u78_s2_p2_opt1",
            [
                ("pembaca", "art_edu_study", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u78_s2_p2_q2", "Susun kalimat berikut",
            "Kolom opini di surat kabar ini sangat disukai banyak pembaca.",
            "这份 报纸 的 评论 专栏 很 受 读者 欢迎",
            "Zhèfèn bàozhǐ de pínglùn zhuānlán hěn shòu dúzhě huānyíng",
            "这份报纸的评论专栏很受读者欢迎。"
        ),
        make_match_pairs(
            "u78_s2_p2_q3", "u78_s2_p2_m3",
            [
                ("读者", "dúzhě", "pembaca"),
                ("发出", "fāchū", "mengirim / mengeluarkan"),
                ("邀请", "yāoqǐng", "undangan"),
                ("预警", "yùjǐng", "peringatan dini"),
            ]
        ),
        make_pinyin_keyboard("u78_s2_p2_q4", "读者", "dúzhě", "pembaca", "duzhe"),
        make_sentence_builder(
            "u78_s2_p2_q5", "Apa yang Anda dengar?",
            "Badan meteorologi mengeluarkan peringatan hujan lebat kepada seluruh warga.",
            "气象台 向 全市 居民 发出 了 暴雨 预警",
            "Qìxiàngtái xiàng quánshì jūmín fāchū le bàoyǔ yùjǐng",
            "气象台向全市居民发出了暴雨预警。",
            is_listening=True
        ),
        make_sentence_choice(
            "u78_s2_p2_q6",
            "Penyelenggara sudah mengirimkan undangan liputan kepada para wartawan.",
            "主办方 已经 向 各家 媒体 发出 采访 邀请 。",
            "Zhǔbànfāng yǐjīng xiàng gèjiā méitǐ fāchū cǎifǎng yāoqǐng .",
            "服务员 已经 给 每桌 客人 送上 菜单 热茶 。",
            "Fúwùyuán yǐjīng gěi měizhuō kèrén sòngshàng càidān rèchá .",
            "老师 已经 把 期末 考试 成绩 告诉 大家 。",
            "Lǎoshī yǐjīng bǎ qīmò kǎoshì chéngjì gàosu dàjiā .",
            "主办方已经向各家媒体发出采访邀请。"
        ),
        make_picture_choice(
            "u78_s2_p2_q7", "发出", "fāchū", "mengirim / mengeluarkan", "u78_s2_p2_opt7",
            [
                ("mengirim / mengeluarkan", "art_pos_out", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ]
        ),
        make_pinyin_keyboard("u78_s2_p2_q8", "发出", "fāchū", "mengirim / mengeluarkan", "fachu"),
        make_sentence_builder(
            "u78_s2_p2_q9", "Susun kalimat berikut",
            "Penulis buku mengadakan acara jumpa pembaca di toko buku pusat.",
            "作者 在 中心 书店 举办 了 读者 见面会",
            "Zuòzhě zài zhōngxīn shūdiàn jǔbàn le dúzhě jiànmiànhuì",
            "作者在中心书店举办了读者见面会。"
        ),
        make_match_pairs(
            "u78_s2_p2_q10", "u78_s2_p2_m10",
            [
                ("道", "dào", "jalan / satuan"),
                ("道歉", "dàoqiàn", "meminta maaf"),
                ("读者", "dúzhě", "pembaca"),
                ("发出", "fāchū", "mengeluarkan / kirim"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 78 (观众, 广播, 流行, 目的地)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u78_s3_p1_q1", "观众", "guānzhòng", "penonton / hadirin", "u78_s3_p1_opt1",
            [
                ("penonton / hadirin", "art_two_friends", True),
                ("mandi", "art_clean_bath", False),
                ("mantel", "art_cloth_coat", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_sentence_builder(
            "u78_s3_p1_q2", "Susun kalimat berikut",
            "Penampilan panggung malam ini memukau seluruh penonton di gedung teater.",
            "今晚 的 演出 精彩 极了 观众 纷纷 鼓掌",
            "Jīnwǎn de yǎnchū jīngcǎi jíle guānzhòng fēnfēn gǔzhǎng",
            "今晚的演出精彩极了，观众纷纷鼓掌。"
        ),
        make_match_pairs(
            "u78_s3_p1_q3", "u78_s3_p1_m3",
            [
                ("观众", "guānzhòng", "penonton / hadirin"),
                ("广播", "guǎngbō", "siaran radio"),
                ("剧场", "jùchǎng", "gedung teater"),
                ("电台", "diàntái", "stasiun radio"),
            ]
        ),
        make_pinyin_keyboard("u78_s3_p1_q4", "观众", "guānzhòng", "penonton / hadirin", "guanzhong"),
        make_sentence_builder(
            "u78_s3_p1_q5", "Apa yang Anda dengar?",
            "Setiap pagi saat mengemudi dia mendengarkan siaran berita lalu lintas.",
            "每天 早上 开车 时 他 都 收听 交通 广播",
            "Měitiān zǎoshang kāichē shí tā dōu shōutīng jiāotōng guǎngbō",
            "每天早上开车时他都收听交通广播。",
            is_listening=True
        ),
        make_sentence_choice(
            "u78_s3_p1_q6",
            "Pengumuman siaran stasiun mengingatkan penumpang segera naik kereta.",
            "车站 广播 正在 提醒 旅客 尽快 检票 上车 。",
            "Chēzhàn guǎngbō zhèngzài tíxǐng lǚkè jǐnkuài jiǎnpiào shàngchē .",
            "学校 食堂 正在 准备 午餐 供应 美味 饭菜 。",
            "Xuéxiào shítáng zhèngzài zhǔnbèi wǔcān gōngyìng měiwèi fàncài .",
            "公园 花匠 正在 修剪 草坪 浇灌 新栽 花木 。",
            "Gōngyuán huājiàng zhèngzài xiūjiǎn cǎopíng jiāoguàn xīnzāi huāmù .",
            "车站广播正在提醒旅客尽快检票上车。"
        ),
        make_picture_choice(
            "u78_s3_p1_q7", "广播", "guǎngbō", "siaran radio", "u78_s3_p1_opt7",
            [
                ("siaran radio", "art_body_ear", True),
                ("kemeja", "art_cloth_shirt", False),
                ("pagi", "art_sun_morning", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_pinyin_keyboard("u78_s3_p1_q8", "广播", "guǎngbō", "siaran radio", "guangbo"),
        make_sentence_builder(
            "u78_s3_p1_q9", "Susun kalimat berikut",
            "Acara debat televisi ini menarik perhatian jutaan penonton setia.",
            "这档 电视 节目 吸引 了 众多 忠实 观众",
            "Zhèdàng diànshì jiémù xīyǐn le zhòngduō zhōngshí guānzhòng",
            "这档电视节目吸引了众多忠实观众。"
        ),
        make_match_pairs(
            "u78_s3_p1_q10", "u78_s3_p1_m10",
            [
                ("观众", "guānzhòng", "penonton / hadirin"),
                ("广播", "guǎngbō", "siaran radio"),
                ("忠实", "zhōngshí", "setia"),
                ("检票", "jiǎnpiào", "periksa tiket"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u78_s3_p2_q1", "流行", "liúxíng", "populer / tren", "u78_s3_p2_opt1",
            [
                ("populer / tren", "art_digi_music_sing", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u78_s3_p2_q2", "Susun kalimat berikut",
            "Lagu pop terbaru ini sedang sangat populer di kalangan anak muda.",
            "这首 新歌 最近 在 年轻人 中 非常 流行",
            "Zhèshǒu xīngē zuìjìn zài niánqīngrén zhōng fēicháng liúxíng",
            "这首新歌最近在年轻人中非常流行。"
        ),
        make_match_pairs(
            "u78_s3_p2_q3", "u78_s3_p2_m3",
            [
                ("流行", "liúxíng", "populer / tren"),
                ("目的地", "mùdìdì", "destinasi / tujuan"),
                ("报道", "bàodào", "liputan / berita"),
                ("热门", "rèmén", "populer / favorit"),
            ]
        ),
        make_pinyin_keyboard("u78_s3_p2_q4", "流行", "liúxíng", "populer / tren", "liuxing"),
        make_sentence_builder(
            "u78_s3_p2_q5", "Apa yang Anda dengar?",
            "Menurut laporan majalah wisata, kota kuno ini menjadi destinasi favorit.",
            "据 旅游 杂志 报道 这座 古城 是 热门 目的地",
            "Jù lǚyóu zázhì bàodào zhèzuò gǔchéng shì rèmén mùdìdì",
            "据旅游杂志报道，这座古城是热门目的地。",
            is_listening=True
        ),
        make_sentence_choice(
            "u78_s3_p2_q6",
            "Setelah penerbangan tiga jam kami akhirnya tiba di kota tujuan.",
            "飞行 三个 小时 后 我们 顺利 到达 目的地 。",
            "Fēixíng sānge xiǎoshí hòu wǒmen shùnlì dàodá mùdìdì .",
            "学习 三个 星期 后 我们 基本 掌握 语法点 。",
            "Xuéxí sānge xīngqī hòu wǒmen jīběn zhǎngwò yǔfǎdiǎn .",
            "等待 十分 钟 后 我们 终于 等到 公交车 。",
            "Děngdài shífēn zhōng hòu wǒmen zhōngyú děngdào gōngjiāochē .",
            "飞行三个小时后我们顺利到达目的地。"
        ),
        make_picture_choice(
            "u78_s3_p2_q7", "目的地", "mùdìdì", "destinasi / tujuan", "u78_s3_p2_opt7",
            [
                ("destinasi / tujuan", "art_tour_airport", True),
                ("telinga", "art_body_ear", False),
                ("hotel", "art_tour_hotel", False),
                ("tidur", "art_action_sleep", False),
            ]
        ),
        make_pinyin_keyboard("u78_s3_p2_q8", "目的地", "mùdìdì", "destinasi / tujuan", "mudidi"),
        make_sentence_builder(
            "u78_s3_p2_q9", "Susun kalimat berikut",
            "Video pendek berita kini menjadi cara populer bagi warga mengikuti kabar.",
            "短视频 如今 已 成为 很 流行 的 传播 方式",
            "Duǎnshìpín rújīn yǐ chéngwéi hěn liúxíng de chuánbō fāngshì",
            "短视频如今已成为很流行的传播方式。"
        ),
        make_match_pairs(
            "u78_s3_p2_q10", "u78_s3_p2_m10",
            [
                ("观众", "guānzhòng", "penonton"),
                ("广播", "guǎngbō", "siaran radio"),
                ("流行", "liúxíng", "populer / tren"),
                ("目的地", "mùdìdì", "destinasi / tujuan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 78 (难道, 男士, 热闹, 听众)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u78_s4_p1_q1", "难道", "nándào", "mungkinkah / masakan", "u78_s4_p1_opt1",
            [
                ("mungkinkah / masakan", "art_log_question", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u78_s4_p1_q2", "Susun kalimat berikut",
            "Mungkinkah kamu belum melihat berita besar di koran pagi ini?",
            "难道 你 还 没 看到 今天 的 头条 新闻 吗",
            "Nándào nǐ hái méi kàndào jīntiān de tóutiáo xīnwén ma",
            "难道你还没看到今天的头条新闻吗？"
        ),
        make_match_pairs(
            "u78_s4_p1_q3", "u78_s4_p1_m3",
            [
                ("难道", "nándào", "mungkinkah / masakan"),
                ("男士", "nánshì", "pria / tuan"),
                ("头条", "tóutiáo", "berita utama"),
                ("女士", "nǚshì", "wanita / nyonya"),
            ]
        ),
        make_pinyin_keyboard("u78_s4_p1_q4", "难道", "nándào", "mungkinkah / masakan", "nandao"),
        make_sentence_builder(
            "u78_s4_p1_q5", "Apa yang Anda dengar?",
            "Selamat malam hadirin sekalian, selamat datang di acara siaran langsung.",
            "各位 女士 各位 男士 晚上好 欢迎 收看 直播",
            "Gèwèi nǚshì gèwèi nánshì wǎnshanghǎo huānyíng shōukàn zhíbō",
            "各位女士，各位男士，晚上好，欢迎收看直播。",
            is_listening=True
        ),
        make_sentence_choice(
            "u78_s4_p1_q6",
            "Tuan yang mengenakan jas biru itu adalah pembawa acara berita malam.",
            "那位 穿 蓝色 西装 的 男士 是 新闻 主播 。",
            "Nàwèi chuān lánsè xīzhuāng de nánshì shì xīnwén zhǔbō .",
            "那位 穿 白色 制服 的 医生 是 内科 专家 。",
            "Nàwèi chuān báisè zhìfú de yīshēng shì nèikē zhuānjiā .",
            "那位 拿 红色 画笔 的 同学 是 美术 委员 。",
            "Nàwèi ná hóngsè huàbǐ de tóngxué shì měishù wěiyuán .",
            "那位穿蓝色西装的男士是新闻主播。"
        ),
        make_picture_choice(
            "u78_s4_p1_q7", "男士", "nánshì", "pria / tuan", "u78_s4_p1_opt7",
            [
                ("pria / tuan", "art_work_gentleman", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_pinyin_keyboard("u78_s4_p1_q8", "男士", "nánshì", "pria / tuan", "nanshi"),
        make_sentence_builder(
            "u78_s4_p1_q9", "Susun kalimat berikut",
            "Masakan kamu lupa jadwal wawancara televisi sore ini?",
            "难道 你 忘记 今天 下午 的 采访 安排 了 吗",
            "Nándào nǐ wàngjì jīntiān xiàwǔ de cǎifǎng ānpái le ma",
            "难道你忘记今天下午的采访安排了吗？"
        ),
        make_match_pairs(
            "u78_s4_p1_q10", "u78_s4_p1_m10",
            [
                ("难道", "nándào", "mungkinkah"),
                ("男士", "nánshì", "pria / tuan"),
                ("直播", "zhíbō", "siaran langsung"),
                ("主播", "zhǔbō", "pembawa acara"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u78_s4_p2_q1", "热闹", "rènao", "ramai / meriah", "u78_s4_p2_opt1",
            [
                ("ramai / meriah", "art_trophy_celebration", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u78_s4_p2_q2", "Susun kalimat berikut",
            "Suasana festival budaya di jalan utama malam ini sangat meriah.",
            "今晚 文化节 的 商业街 显得 格外 热闹",
            "Jīnwǎn wénhuàjié de shāngyèjiē xiǎnde géwài rènao",
            "今晚文化节的商业街显得格外热闹。"
        ),
        make_match_pairs(
            "u78_s4_p2_q3", "u78_s4_p2_m3",
            [
                ("热闹", "rènao", "ramai / meriah"),
                ("听众", "tīngzhòng", "pendengar"),
                ("互动", "hùdòng", "interaksi"),
                ("音乐", "yīnyuè", "musik"),
            ]
        ),
        make_pinyin_keyboard("u78_s4_p2_q4", "热闹", "rènao", "ramai / meriah", "renao"),
        make_sentence_builder(
            "u78_s4_p2_q5", "Apa yang Anda dengar?",
            "Penyiar radio menyambut panggilan telepon interaksi dari para pendengar.",
            "电台 主持人 热情 接听 听众 的 互动 电话",
            "Diàntái zhǔchírén rèqíng jiētīng tīngzhòng de hùdòng diànhuà",
            "电台主持人热情接听听众的互动电话。",
            is_listening=True
        ),
        make_sentence_choice(
            "u78_s4_p2_q6",
            "Program musik malam ini sangat dicintai oleh banyak pendengar setia.",
            "这档 夜间 音乐 广播 深受 广大 听众 喜爱 。",
            "Zhèdàng yèjiān yīnyuè guǎngbō shēnshòu guǎngdà tīngzhòng xǐ'ài .",
            "这家 社区 书店 门口 摆着 两排 绿色 盆栽 。",
            "Zhèjiā shèqū shūdiàn ménkǒu bǎizhe liǎngpái lǜsè pénzāi .",
            "这辆 新型 公交 汽车 车厢 宽敞 十分 舒适 。",
            "Zhèliàng xīnxíng gōngjiāo qìchē chēxiāng kuānchǎng shífēn shūshì .",
            "这档夜间音乐广播深受广大听众喜爱。"
        ),
        make_picture_choice(
            "u78_s4_p2_q7", "听众", "tīngzhòng", "pendengar", "u78_s4_p2_opt7",
            [
                ("pendengar", "art_body_ear", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_pinyin_keyboard("u78_s4_p2_q8", "听众", "tīngzhòng", "pendengar", "tingzhong"),
        make_sentence_builder(
            "u78_s4_p2_q9", "Susun kalimat berikut",
            "Pameran buku tahunan di gedung pameran penuh pengunjung dan sangat ramai.",
            "国际 书展 现场 人来人往 气氛 十分 热闹",
            "Guójì shūzhǎn xiànchǎng rénláirénwǎng qìfēn shífēn rènao",
            "国际书展现场人来人往，气氛十分热闹。"
        ),
        make_match_pairs(
            "u78_s4_p2_q10", "u78_s4_p2_m10",
            [
                ("难道", "nándào", "mungkinkah"),
                ("男士", "nánshì", "pria / tuan"),
                ("热闹", "rènao", "ramai / meriah"),
                ("听众", "tīngzhòng", "pendengar"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 78 (闻, 杂志, 指出, 纸巾)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u78_s5_p1_q1", "闻", "wén", "mencium aroma", "u78_s5_p1_opt1",
            [
                ("mencium aroma", "art_body_nose", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u78_s5_p1_q2", "Susun kalimat berikut",
            "Begitu masuk pintu saya langsung mencium aroma harum kopi segar.",
            "一 进门 我 就 闻 到 了 香浓 的 咖啡味",
            "Yī jìnmén wǒ jiù wén dào le xiāngnóng de kāfēiwèi",
            "一进门我就闻到了香浓的咖啡味。"
        ),
        make_match_pairs(
            "u78_s5_p1_q3", "u78_s5_p1_m3",
            [
                ("闻", "wén", "mencium aroma"),
                ("杂志", "zázhì", "majalah"),
                ("订阅", "dìngyuè", "berlangganan"),
                ("花香", "huāxiāng", "aroma bunga"),
            ]
        ),
        make_pinyin_keyboard("u78_s5_p1_q4", "闻", "wén", "mencium aroma", "wen"),
        make_sentence_builder(
            "u78_s5_p1_q5", "Apa yang Anda dengar?",
            "Setiap bulan saya berlangganan majalah sains dan majalah ekonomi.",
            "我 每个月 都 订阅 科技 和 财经 杂志",
            "Wǒ měigèyuè dōu dìngyuè kējì hé cáijīng zázhì",
            "我每个月都订阅科技和财经杂志。",
            is_listening=True
        ),
        make_sentence_choice(
            "u78_s5_p1_q6",
            "Artikel fitur dalam majalah edisi terbaru ini diulas sangat mendalam.",
            "最新 一期 杂志 上 的 专题 报道 很有 深度 。",
            "Zuìxīn yìqī zázhì shang de zhuāntí bàodào hěnyǒu shēndù .",
            "今天 早上 操场 上 的 体育 训练 非常 热烈 。",
            "Jīntiān zǎoshang cāochǎng shang de tǐyù xùnliàn fēicháng rèliè .",
            "周末 公园 湖面 上 的 彩色 小船 轻轻 漂浮 。",
            "Zhōumò gōngyuán húmiàn shang de cǎisè xiǎochuán qīngqīng piāofú .",
            "最新一期杂志上的专题报道很有深度。"
        ),
        make_picture_choice(
            "u78_s5_p1_q7", "杂志", "zázhì", "majalah", "u78_s5_p1_opt7",
            [
                ("majalah", "art_edu_book_chinese", True),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_pinyin_keyboard("u78_s5_p1_q8", "杂志", "zázhì", "majalah", "zazhi"),
        make_sentence_builder(
            "u78_s5_p1_q9", "Susun kalimat berikut",
            "Berjalan di taman musim semi kita bisa mencium harum bunga segar.",
            "走 在 春天 公园 里 能 闻 到 阵阵 花香",
            "Zǒu zài chūntiān gōngyuán li néng wén dào zhènzhèn huāxiāng",
            "走在春天公园里能闻到阵阵花香。"
        ),
        make_match_pairs(
            "u78_s5_p1_q10", "u78_s5_p1_m10",
            [
                ("闻", "wén", "mencium aroma"),
                ("杂志", "zázhì", "majalah"),
                ("专题", "zhuāntí", "topik khusus / fitur"),
                ("深度", "shēndù", "kedalaman"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u78_s5_p2_q1", "指出", "zhǐchū", "menunjukkan / menyoroti", "u78_s5_p2_opt1",
            [
                ("menunjukkan / menyoroti", "art_person_guru", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u78_s5_p2_q2", "Susun kalimat berikut",
            "Dalam wawancara media pakar menyoroti pentingnya perlindungan data pribadi.",
            "专家 在 采访 中 指出 保护 数据 非常 重要",
            "Zhuānjiā zài cǎifǎng zhōng zhǐchū bǎohù shùjù fēicháng zhòngyào",
            "专家在采访中指出，保护数据非常重要。"
        ),
        make_match_pairs(
            "u78_s5_p2_q3", "u78_s5_p2_m3",
            [
                ("指出", "zhǐchū", "menunjukkan / soroti"),
                ("纸巾", "zhǐjīn", "tisu / serbet kertas"),
                ("专家", "zhuānjiā", "pakar / ahli"),
                ("关键", "guānjiàn", "kunci / inti"),
            ]
        ),
        make_pinyin_keyboard("u78_s5_p2_q4", "指出", "zhǐchū", "menunjukkan / menyoroti", "zhichu"),
        make_sentence_builder(
            "u78_s5_p2_q5", "Apa yang Anda dengar?",
            "Di atas meja makan sudah tersedia sekotak kertas tisu bersih.",
            "餐桌 上 已经 放好 了 一盒 干净 的 纸巾",
            "Cānzhuō shang yǐjīng fànghǎo le yìhé gānjìng de zhǐjīn",
            "餐桌上已经放好了一盒干净的纸巾。",
            is_listening=True
        ),
        make_sentence_choice(
            "u78_s5_p2_q6",
            "Permisi, tolong ambilkan saya selembar tisu kertas di meja.",
            "麻烦 你 递 给 我 一张 桌上 的 纸巾 吧 。",
            "Máfan nǐ dì gěi wǒ yìzhāng zhuōshang de zhǐjīn ba .",
            "麻烦 你 帮 我 打开 教室 的 前面 窗户 吧 。",
            "Máfan nǐ bāng wǒ dǎkāi jiàoshì de qiánmiàn chuānghu ba .",
            "麻烦 你 帮 我 查查 明天 的 列车 时刻 吧 。",
            "Máfan nǐ bāng wǒ chácha míngtiān de lièchē shíkè ba .",
            "麻烦你递给我一张桌上的纸巾吧。"
        ),
        make_picture_choice(
            "u78_s5_p2_q7", "纸巾", "zhǐjīn", "tisu / serbet kertas", "u78_s5_p2_opt7",
            [
                ("tisu / serbet kertas", "art_clean_bath", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("hari ini", "art_cal_today", False),
                ("mobil", "art_trans_car", False),
            ]
        ),
        make_pinyin_keyboard("u78_s5_p2_q8", "纸巾", "zhǐjīn", "tisu / serbet kertas", "zhijin"),
        make_sentence_builder(
            "u78_s5_p2_q9", "Susun kalimat berikut",
            "Laporan berita itu secara objektif menunjukkan letak permasalahan utama.",
            "这篇 报道 客观 地 指出 了 问题 的 关键",
            "Zhèpiān bàodào kèguān de zhǐchū le wèntí de guānjiàn",
            "这篇报道客观地指出了问题的关键。"
        ),
        make_match_pairs(
            "u78_s5_p2_q10", "u78_s5_p2_m10",
            [
                ("闻", "wén", "mencium aroma"),
                ("杂志", "zázhì", "majalah"),
                ("指出", "zhǐchū", "menunjukkan"),
                ("纸巾", "zhǐjīn", "tisu / serbet"),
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
// BAB 78: Media Massa, Berita & Iklan - STAGE {stage_num}
// =========================================================================

val bab78Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab78Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab78Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
