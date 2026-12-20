#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 67 Kotlin Data Files (Stage 1 to Stage 5)
BAB 67: Tugas Kantor, Rapat & Kolaborasi Tim (办公事务、会议汇报与协作)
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
# STAGE 1: Fondasi Kosakata Inti Bab 67 (安排, 表, 表格, 打印)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u67_s1_p1_q1", "安排", "ānpái", "mengatur / menyusun", "u67_s1_p1_opt1",
            [
                ("mengatur / menyusun", "art_calendar_clock", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u67_s1_p1_q2", "Susun kalimat berikut",
            "Manajer sudah mengatur agenda rapat minggu ini dengan rapi.",
            "经理 已经 安排 好 了 本周 的 会议 日程",
            "Jīnglǐ yǐjīng ānpái hǎo le běnzhōu de huìyì rìchéng",
            "经理已经安排好了本周的会议日程。"
        ),
        make_match_pairs(
            "u67_s1_p1_q3", "u67_s1_p1_m3",
            [
                ("安排", "ānpái", "mengatur / menyusun"),
                ("表", "biǎo", "arloji / formulir"),
                ("会议", "huìyì", "rapat"),
                ("日程", "rìchéng", "agenda harian"),
            ]
        ),
        make_pinyin_keyboard("u67_s1_p1_q4", "安排", "ānpái", "mengatur / menyusun", "anpai"),
        make_sentence_builder(
            "u67_s1_p1_q5", "Apa yang Anda dengar?",
            "Jam tangan di pergelangannya ini sangat akurat dan elegan.",
            "他 手腕 上 戴 的 这块 表 非常 准确",
            "Tā shǒuwàn shang dài de zhèkuài biǎo fēicháng zhǔnquè",
            "他手腕上戴的这块表非常准确。",
            is_listening=True
        ),
        make_sentence_choice(
            "u67_s1_p1_q6",
            "Silakan atur waktu istirahat dan jadwal belajar dengan baik.",
            "请 大家 合理 安排 学习 和 休息 的 时间 。",
            "Qǐng dàjiā hélǐ ānpái xuéxí hé xiūxi de shíjiān .",
            "请 大家 提前 准备 午餐 和 水果 的 费用 。",
            "Qǐng dàjiā tíqián zhǔnbèi wǔcān hé shuǐguǒ de fèiyòng .",
            "请 大家 仔细 检查 书包 和 桌面 的 物品 。",
            "Qǐng dàjiā zǐxì jiǎnchá shūbāo hé zhuōmiàn de wùpǐn .",
            "请大家合理安排学习和休息的时间。"
        ),
        make_picture_choice(
            "u67_s1_p1_q7", "表", "biǎo", "arloji / jam tangan", "u67_s1_p1_opt7",
            [
                ("arloji / jam tangan", "art_acc_wristwatch", True),
                ("bandara", "art_tour_airport", False),
                ("roti", "art_food_bread", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u67_s1_p1_q8", "表", "biǎo", "arloji / formulir", "biao"),
        make_sentence_builder(
            "u67_s1_p1_q9", "Susun kalimat berikut",
            "Tolong isi daftar pendaftaran kegiatan kantor di meja resepsionis.",
            "请 在 前台 填写 这张 活动 报名 表",
            "Qǐng zài qiántái tiánxiě zhèzhāng huódòng bàomíng biǎo",
            "请在前台填写这张活动报名表。"
        ),
        make_match_pairs(
            "u67_s1_p1_q10", "u67_s1_p1_m10",
            [
                ("安排", "ānpái", "mengatur"),
                ("表", "biǎo", "arloji / formulir"),
                ("合理", "hélǐ", "proporsional / wajar"),
                ("前台", "qiántái", "meja resepsionis"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u67_s1_p2_q1", "表格", "biǎogé", "formulir / tabel", "u67_s1_p2_opt1",
            [
                ("formulir / tabel", "art_edu_exam_test", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u67_s1_p2_q2", "Susun kalimat berikut",
            "Harap kirimkan formulir data karyawan ini sebelum sore nanti.",
            "请 在 下午 之前 提交 这份 员工 表格",
            "Qǐng zài xiàwǔ zhīqián tíjiāo zhèfèn yuángōng biǎogé",
            "请在下午之前提交这份员工表格。"
        ),
        make_match_pairs(
            "u67_s1_p2_q3", "u67_s1_p2_m3",
            [
                ("表格", "biǎogé", "formulir / tabel"),
                ("打印", "dǎyìn", "mencetak"),
                ("提交", "tíjiāo", "menyerahkan"),
                ("材料", "cáiliào", "materi / berkas"),
            ]
        ),
        make_pinyin_keyboard("u67_s1_p2_q4", "表格", "biǎogé", "formulir / tabel", "biaoge"),
        make_sentence_builder(
            "u67_s1_p2_q5", "Apa yang Anda dengar?",
            "Tolong bantu saya mencetak sepuluh salinan bahan rapat ini.",
            "麻烦 你 帮 我 打印 十份 会议 材料",
            "Máfan nǐ bāng wǒ dǎyìn shífèn huìyì cáiliào",
            "麻烦你帮我打印十份会议材料。",
            is_listening=True
        ),
        make_sentence_choice(
            "u67_s1_p2_q6",
            "Dokumen kontrak yang perlu ditandatangani sudah selesai dicetak.",
            "需要 签字 的 合同 文件 已经 打印 好 了 。",
            "Xūyào qiānzì de hétong wénjiàn yǐjīng dǎyìn hǎo le .",
            "准备 出差 的 行李 箱子 已经 收拾 好 了 。",
            "Zhǔnbèi chūchāi de xíngli xiāngzi yǐjīng shōushi hǎo le .",
            "今天 聚餐 的 美味 菜品 已经 准备 好 了 。",
            "Jīntiān jùcān de měiwèi càipǐn yǐjīng zhǔnbèi hǎo le .",
            "需要签字的合同文件已经打印好了。"
        ),
        make_picture_choice(
            "u67_s1_p2_q7", "打印", "dǎyìn", "mencetak", "u67_s1_p2_opt7",
            [
                ("mencetak", "art_work_office", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamera", "art_digi_camera", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u67_s1_p2_q8", "打印", "dǎyìn", "mencetak", "dayin"),
        make_sentence_builder(
            "u67_s1_p2_q9", "Susun kalimat berikut",
            "Data penjualan bulan ini tersusun sangat jelas di tabel.",
            "本月 的 销售 数据 在 表格 里 十分 清楚",
            "Běnyuè de xiāoshòu shùjù zài biǎogé li shífēn qīngchu",
            "本月的销售数据在表格里十分清楚。"
        ),
        make_match_pairs(
            "u67_s1_p2_q10", "u67_s1_p2_m10",
            [
                ("安排", "ānpái", "mengatur"),
                ("表", "biǎo", "arloji / formulir"),
                ("表格", "biǎogé", "formulir / tabel"),
                ("打印", "dǎyìn", "mencetak"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 67 (打印机, 复印, 共同, 计划)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u67_s2_p1_q1", "打印机", "dǎyìnjī", "mesin pencetak / printer", "u67_s2_p1_opt1",
            [
                ("mesin pencetak / printer", "art_work_office", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u67_s2_p1_q2", "Susun kalimat berikut",
            "Kertas di mesin pencetak kantor habis, harap isi ulang.",
            "办公室 的 打印机 没 纸 了 请 装上 新 纸",
            "Bàngōngshì de dǎyìnjī méi zhǐ le qǐng zhuāngshàng xīn zhǐ",
            "办公室的打印机没纸了，请装上新纸。"
        ),
        make_match_pairs(
            "u67_s2_p1_q3", "u67_s2_p1_m3",
            [
                ("打印机", "dǎyìnjī", "mesin pencetak / printer"),
                ("复印", "fùyìn", "memfotokopi"),
                ("身份证", "shēnfènzhèng", "kartu identitas"),
                ("纸", "zhǐ", "kertas"),
            ]
        ),
        make_pinyin_keyboard("u67_s2_p1_q4", "打印机", "dǎyìnjī", "mesin pencetak / printer", "dayinji"),
        make_sentence_builder(
            "u67_s2_p1_q5", "Apa yang Anda dengar?",
            "Tolong bantu saya memfotokopi dua lembar kartu identitas ini.",
            "请 帮 我 把 这张 身份证 复印 两份",
            "Qǐng bāng wǒ bǎ zhèzhāng shēnfènzhèng fùyìn liǎngfèn",
            "请帮我把这张身份证复印两份。",
            is_listening=True
        ),
        make_sentence_choice(
            "u67_s2_p1_q6",
            "Mesin pencetak baru ini mencetak sangat cepat dan jernih.",
            "这台 新 打印机 的 速度 很快 ， 字迹 清晰 。",
            "Zhètái xīn dǎyìnjī de sùdù hěnkuài , zìjì qīngxī .",
            "这趟 新 列车 的 速度 很快 ， 座位 舒适 。",
            "Zhètàng xīn lièchē de sùdù hěnkuài , zuòwèi shūshì .",
            "这家 新 饭馆 的 上菜 很快 ， 味道 鲜美 。",
            "Zhèjiā xīn fànguǎn de shàngcài hěnkuài , wèidào xiānměi .",
            "这台新打印机的速度很快，字迹清晰。"
        ),
        make_picture_choice(
            "u67_s2_p1_q7", "复印", "fùyìn", "memfotokopi", "u67_s2_p1_opt7",
            [
                ("memfotokopi", "art_edu_notebook", True),
                ("pusat belanja", "art_shop_mall", False),
                ("tas", "art_cloth_bag", False),
                ("dingin", "art_weather_cold", False),
            ]
        ),
        make_pinyin_keyboard("u67_s2_p1_q8", "复印", "fùyìn", "memfotokopi", "fuyin"),
        make_sentence_builder(
            "u67_s2_p1_q9", "Susun kalimat berikut",
            "Dia pergi ke toko fotokopi menggandakan buku panduan rapat.",
            "她 去 文印店 复印 了 几本 会议 手册",
            "Tā qù wényìndiàn fùyìn le jǐběn huìyì shǒucè",
            "她去文印店复印了几本会议手册。"
        ),
        make_match_pairs(
            "u67_s2_p1_q10", "u67_s2_p1_m10",
            [
                ("打印机", "dǎyìnjī", "printer"),
                ("复印", "fùyìn", "memfotokopi"),
                ("手册", "shǒucè", "buku panduan"),
                ("清晰", "qīngxī", "jernih / jelas"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u67_s2_p2_q1", "共同", "gòngtóng", "bersama / umum", "u67_s2_p2_opt1",
            [
                ("bersama / umum", "art_two_friends", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u67_s2_p2_q2", "Susun kalimat berikut",
            "Keberhasilan proyek ini adalah hasil kerja keras bersama seluruh tim.",
            "项目 成功 是 整个 团队 共同 努力 的 结果",
            "Xiàngmù chénggōng shì zhěnggè tuánduì gòngtóng nǔlì de jiéguǒ",
            "项目成功是整个团队共同努力的结果。"
        ),
        make_match_pairs(
            "u67_s2_p2_q3", "u67_s2_p2_m3",
            [
                ("共同", "gòngtóng", "bersama / umum"),
                ("计划", "jìhuà", "rencana / merencanakan"),
                ("团队", "tuánduì", "tim kerja"),
                ("完成", "wánchéng", "menyelesaikan"),
            ]
        ),
        make_pinyin_keyboard("u67_s2_p2_q4", "共同", "gòngtóng", "bersama / umum", "gongtong"),
        make_sentence_builder(
            "u67_s2_p2_q5", "Apa yang Anda dengar?",
            "Kami berencana menyelesaikan rancangan proyek ini sebelum hari Jumat.",
            "我们 计划 在 周五 之前 完成 项目 方案",
            "Wǒmen jìhuà zài zhōuwǔ zhīqián wánchéng xiàngmù fāng'àn",
            "我们计划在周五之前完成项目方案。",
            is_listening=True
        ),
        make_sentence_choice(
            "u67_s2_p2_q6",
            "Sesuai rencana semula, rapat evaluasi dimulai pukul sembilan pagi.",
            "按照 原定 计划 ， 汇报 会议 上午 九点 开始 。",
            "Ànzhào yuándìng jìhuà , huìbào huìyì shàngwǔ jiǔdiǎn kāishǐ .",
            "按照 天气 预报 ， 明天 下午 外面 可能 下雪 。",
            "Ànzhào tiānqì yùbào , míngtiān xiàwǔ wàimiàn kěnéng xiàxuě .",
            "按照 学校 规定 ， 借阅 图书 必须 携带 证件 。",
            "Ànzhào xuéxiào guīdìng , jièyuè túshū bìxū xiédài zhèngjiàn .",
            "按照原定计划，汇报会议上午九点开始。"
        ),
        make_picture_choice(
            "u67_s2_p2_q7", "计划", "jìhuà", "rencana", "u67_s2_p2_opt7",
            [
                ("rencana", "art_cal_week_cycle", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("berlari", "art_sport_running", False),
            ]
        ),
        make_pinyin_keyboard("u67_s2_p2_q8", "计划", "jìhuà", "rencana / merencanakan", "jihua"),
        make_sentence_builder(
            "u67_s2_p2_q9", "Susun kalimat berikut",
            "Melindungi lingkungan hijau adalah tanggung jawab bersama kita semua.",
            "保护 绿色 环境 是 我们 大家 共同 的 责任",
            "Bǎohù lǜsè huánjìng shì wǒmen dàjiā gòngtóng de zérèn",
            "保护绿色环境是我们大家共同的责任。"
        ),
        make_match_pairs(
            "u67_s2_p2_q10", "u67_s2_p2_m10",
            [
                ("打印机", "dǎyìnjī", "printer"),
                ("复印", "fùyìn", "memfotokopi"),
                ("共同", "gòngtóng", "bersama"),
                ("计划", "jìhuà", "rencana"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 67 (加班, 加强, 交, 排队)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u67_s3_p1_q1", "加班", "jiābān", "bekerja lembur", "u67_s3_p1_opt1",
            [
                ("bekerja lembur", "art_time_clock", True),
                ("mandi", "art_clean_bath", False),
                ("gelas", "art_food_cup", False),
                ("mantel", "art_cloth_coat", False),
            ]
        ),
        make_sentence_builder(
            "u67_s3_p1_q2", "Susun kalimat berikut",
            "Akhir bulan tugas menumpuk, malam ini saya harus bekerja lembur.",
            "月底 任务 很 多 今晚 我 得 在 公司 加班",
            "Yuèdǐ rènwu hěn duō jīnwǎn wǒ děi zài gōngsī jiābān",
            "月底任务很多，今晚我得在公司加班。"
        ),
        make_match_pairs(
            "u67_s3_p1_q3", "u67_s3_p1_m3",
            [
                ("加班", "jiābān", "bekerja lembur"),
                ("加强", "jiāqiáng", "memperkuat"),
                ("合作", "hézuò", "kerja sama"),
                ("沟通", "gōutōng", "komunikasi"),
            ]
        ),
        make_pinyin_keyboard("u67_s3_p1_q4", "加班", "jiābān", "bekerja lembur", "jiaban"),
        make_sentence_builder(
            "u67_s3_p1_q5", "Apa yang Anda dengar?",
            "Antardivisi perlu memperkuat komunikasi agar kerja sama makin lancar.",
            "各 部门 需要 加强 沟通 让 合作 更 顺利",
            "Gè bùmén xūyào jiāqiáng gōutōng ràng hézuò gèng shùnlì",
            "各部门需要加强沟通，让合作更顺利。",
            is_listening=True
        ),
        make_sentence_choice(
            "u67_s3_p1_q6",
            "Untuk meningkatkan kebugaran kita harus memperkuat latihan olahraga.",
            "为了 增强 体质 ， 我们 应该 加强 体育 锻炼 。",
            "Wèile zēngqiáng tǐzhì , wǒmen yīnggāi jiāqiáng tǐyù duànliàn .",
            "为了 节省 开支 ， 我们 打算 自己 在家 做饭 。",
            "Wèile jiéshěng kāizhī , wǒmen dǎsuàn zìjǐ zàijiā zuòfàn .",
            "为了 准时 到达 ， 我们 决定 提前 半小时 出发 。",
            "Wèile zhǔnshí dàodá , wǒmen juédìng tíqián bànxiǎoshí chūfā .",
            "为了增强体质，我们应该加强体育锻炼。"
        ),
        make_picture_choice(
            "u67_s3_p1_q7", "加强", "jiāqiáng", "memperkuat", "u67_s3_p1_opt7",
            [
                ("memperkuat", "art_sport_fitness", True),
                ("kemeja", "art_cloth_shirt", False),
                ("pagi", "art_sun_morning", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_pinyin_keyboard("u67_s3_p1_q8", "加强", "jiāqiáng", "memperkuat", "jiaqiang"),
        make_sentence_builder(
            "u67_s3_p1_q9", "Susun kalimat berikut",
            "Meskipun sibuk lembur tetap harus menjaga kesehatan tubuh.",
            "即使 经常 加班 也 要 注意 保护 身体 健康",
            "Jíshǐ jīngcháng jiābān yě yào zhùyì bǎohù shēntǐ jiànkāng",
            "即使经常加班也要注意保护身体健康。"
        ),
        make_match_pairs(
            "u67_s3_p1_q10", "u67_s3_p1_m10",
            [
                ("加班", "jiābān", "bekerja lembur"),
                ("加强", "jiāqiáng", "memperkuat"),
                ("部门", "bùmén", "divisi / departemen"),
                ("健康", "jiànkāng", "kesehatan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u67_s3_p2_q1", "交", "jiāo", "menyerahkan / berteman", "u67_s3_p2_opt1",
            [
                ("menyerahkan / berteman", "art_rel_care", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u67_s3_p2_q2", "Susun kalimat berikut",
            "Harap serahkan laporan kerja pekan ini kepada manajer.",
            "请 把 这周 的 工作 报告 交 给 经理",
            "Qǐng bǎ zhèzhōu de gōngzuò bàogào jiāo gěi jīnglǐ",
            "请把这周的工作报告交给经理。"
        ),
        make_match_pairs(
            "u67_s3_p2_q3", "u67_s3_p2_m3",
            [
                ("交", "jiāo", "menyerahkan / berteman"),
                ("排队", "páiduì", "mengantre / berbaris"),
                ("报告", "bàogào", "laporan"),
                ("食堂", "shítáng", "kantin"),
            ]
        ),
        make_pinyin_keyboard("u67_s3_p2_q4", "交", "jiāo", "menyerahkan / berteman", "jiao"),
        make_sentence_builder(
            "u67_s3_p2_q5", "Apa yang Anda dengar?",
            "Saat makan siang semua orang tertib mengantre di kantin kantor.",
            "中午 大家 在 公司 食堂 整齐 地 排队 打饭",
            "Zhōngwǔ dàjiā zài gōngsī shítáng zhěngqí de páiduì dǎfàn",
            "中午大家在公司食堂整齐地排队打饭。",
            is_listening=True
        ),
        make_sentence_choice(
            "u67_s3_p2_q6",
            "Di kantor baru ini dia berteman dengan banyak rekan ramah.",
            "在 新 公司 里 她 交 到 了 许多 好 朋友 。",
            "Zài xīn gōngsī li tā jiāo dào le xǔduō hǎo péngyou .",
            "在 大 超市 里 她 买 到 了 许多 新 蔬菜 。",
            "Zài dà chāoshì li tā mǎi dào le xǔduō xīn shūcài .",
            "在 旧 书店 里 她 找 到 了 许多 古 书籍 。",
            "Zài jiù shūdiàn li tā zhǎo dào le xǔduō gǔ shūjí .",
            "在新公司里她交到了许多好朋友。"
        ),
        make_picture_choice(
            "u67_s3_p2_q7", "排队", "páiduì", "mengantre / berbaris", "u67_s3_p2_opt7",
            [
                ("mengantre / berbaris", "art_trans_train_station", True),
                ("telinga", "art_body_ear", False),
                ("hotel", "art_tour_hotel", False),
                ("istirahat sakit", "art_med_bed_rest", False),
            ]
        ),
        make_pinyin_keyboard("u67_s3_p2_q8", "排队", "páiduì", "mengantre / berbaris", "paidui"),
        make_sentence_builder(
            "u67_s3_p2_q9", "Susun kalimat berikut",
            "Naik bus dan membeli tiket hendaknya sadar diri mengantre tertib.",
            "坐车 和 买票 时 都 应该 自觉 排队",
            "Zuòchē hé mǎipiào shí dōu yīnggāi zìjué páiduì",
            "坐车和买票时都应该自觉排队。"
        ),
        make_match_pairs(
            "u67_s3_p2_q10", "u67_s3_p2_m10",
            [
                ("加班", "jiābān", "bekerja lembur"),
                ("加强", "jiāqiáng", "memperkuat"),
                ("交", "jiāo", "menyerahkan"),
                ("排队", "páiduì", "mengantre"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 67 (任务, 时间表, 通知, 外出)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u67_s4_p1_q1", "任务", "rènwu", "tugas / misi", "u67_s4_p1_opt1",
            [
                ("tugas / misi", "art_eval_trophy", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u67_s4_p1_q2", "Susun kalimat berikut",
            "Kami semua berhasil menyelesaikan tugas kerja tepat pada waktunya.",
            "我们 按时 完成 了 领导 交给 的 工作 任务",
            "Wǒmen ànshí wánchéng le lǐngdǎo jiāogěi de gōngzuò rènwu",
            "我们按时完成了领导交给的工作任务。"
        ),
        make_match_pairs(
            "u67_s4_p1_q3", "u67_s4_p1_m3",
            [
                ("任务", "rènwu", "tugas / misi"),
                ("时间表", "shíjiānbiǎo", "jadwal"),
                ("按时", "ànshí", "tepat waktu"),
                ("严格", "yángé", "ketat / disiplin"),
            ]
        ),
        make_pinyin_keyboard("u67_s4_p1_q4", "任务", "rènwu", "tugas / misi", "renwu"),
        make_sentence_builder(
            "u67_s4_p1_q5", "Apa yang Anda dengar?",
            "Setiap pagi dia meninjau jadwal harian untuk mengatur pekerjaan.",
            "每天 早上 她 先 看 时间表 来 安排 工作",
            "Měitiān zǎoshang tā xiān kàn shíjiānbiǎo lái ānpái gōngzuò",
            "每天早上她先看时间表来安排工作。",
            is_listening=True
        ),
        make_sentence_choice(
            "u67_s4_p1_q6",
            "Harap jalankan proyek secara disiplin sesuai jadwal yang ditetapkan.",
            "请 严格 按照 时间表 推进 这项 重要 项目 。",
            "Qǐng yángé ànzhào shíjiānbiǎo tuījìn zhèxiàng zhòngyào xiàngmù .",
            "请 仔细 观察 地图册 寻找 那座 古老 寺庙 。",
            "Qǐng zǐxì guānchá dìtúcè xúnzhǎo nàzuò gǔlǎo sìmiào .",
            "请 提前 打开 电脑屏 检查 这段 教学 视频 。",
            "Qǐng tíqián dǎkāi diànnǎopíng jiǎnchá zhèduàn jiàoxué shìpín .",
            "请严格按照时间表推进这项重要项目。"
        ),
        make_picture_choice(
            "u67_s4_p1_q7", "时间表", "shíjiānbiǎo", "jadwal", "u67_s4_p1_opt7",
            [
                ("jadwal", "art_calendar_clock", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_pinyin_keyboard("u67_s4_p1_q8", "时间表", "shíjiānbiǎo", "jadwal", "shijianbiao"),
        make_sentence_builder(
            "u67_s4_p1_q9", "Susun kalimat berikut",
            "Tugas penelitian kali ini berat namun sangat bermakna.",
            "这次 研究 任务 虽然 繁重 但是 很有 意义",
            "Zhècì yánjiū rènwu suīrán fánzhòng dànshì hěnyǒu yìyì",
            "这次研究任务虽然繁重，但是很有意义。"
        ),
        make_match_pairs(
            "u67_s4_p1_q10", "u67_s4_p1_m10",
            [
                ("任务", "rènwu", "tugas / misi"),
                ("时间表", "shíjiānbiǎo", "jadwal"),
                ("意义", "yìyì", "makna / arti"),
                ("领导", "lǐngdǎo", "pimpinan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u67_s4_p2_q1", "通知", "tōngzhī", "memberitahu / pengumuman", "u67_s4_p2_opt1",
            [
                ("memberitahu / pengumuman", "art_edu_book_chinese", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u67_s4_p2_q2", "Susun kalimat berikut",
            "Sekretaris sudah memberitahu semua rekan tentang waktu rapat besok.",
            "秘书 已经 通知 所有 同事 明天 的 开会 时间",
            "Mìshū yǐjīng tōngzhī suǒyǒu tóngshì míngtiān de kāihuì shíjiān",
            "秘书已经通知所有同事明天的开会时间。"
        ),
        make_match_pairs(
            "u67_s4_p2_q3", "u67_s4_p2_m3",
            [
                ("通知", "tōngzhī", "memberitahu / pengumuman"),
                ("外出", "wàichū", "pergi keluar / dinas luar"),
                ("同事", "tóngshì", "rekan kerja"),
                ("出差", "chūchāi", "dinas luar kota"),
            ]
        ),
        make_pinyin_keyboard("u67_s4_p2_q4", "通知", "tōngzhī", "memberitahu / pengumuman", "tongzhi"),
        make_sentence_builder(
            "u67_s4_p2_q5", "Apa yang Anda dengar?",
            "Saat pergi dinas ke luar kantor harap matikan lampu ruangan.",
            "外出 办公 时 请 记得 随手 关好 灯光",
            "Wàichū bàngōng shí qǐng jìde suíshǒu guānhǎo dēngguāng",
            "外出办公时请记得随手关好灯光。",
            is_listening=True
        ),
        make_sentence_choice(
            "u67_s4_p2_q6",
            "Manajer sedang pergi keluar menemui klien, baru kembali sore.",
            "经理 外出 拜访 客户 了 ， 下午 才 回 公司 。",
            "Jīnglǐ wàichū bàifǎng kèhù le , xiàwǔ cái huí gōngsī .",
            "老师 正在 教室 讲课 呢 ， 课后 才 回 办公室 。",
            "Lǎoshī zhèngzài jiàoshì jiǎngkè ne , kèhòu cái huí bàngōngshì .",
            "弟弟 刚去 操场 踢球 了 ， 傍晚 才 回 自己家 。",
            "Dìdi gāngqù cāochǎng tīqiú le , bàngwǎn cái huí zìjǐjiā .",
            "经理外出拜访客户了，下午才回公司。"
        ),
        make_picture_choice(
            "u67_s4_p2_q7", "外出", "wàichū", "pergi keluar", "u67_s4_p2_opt7",
            [
                ("pergi keluar", "art_tour_travel", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kebugaran", "art_sport_fitness", False),
            ]
        ),
        make_pinyin_keyboard("u67_s4_p2_q8", "外出", "wàichū", "pergi keluar", "waichu"),
        make_sentence_builder(
            "u67_s4_p2_q9", "Susun kalimat berikut",
            "Jika ada perubahan jadwal tolong segera beritahu saya ya.",
            "如果 会议 时间 有 变化 请 及时 通知 我",
            "Rúguǒ huìyì shíjiān yǒu biànhuà qǐng jíshí tōngzhī wǒ",
            "如果会议时间有变化，请及时通知我。"
        ),
        make_match_pairs(
            "u67_s4_p2_q10", "u67_s4_p2_m10",
            [
                ("任务", "rènwu", "tugas / misi"),
                ("时间表", "shíjiānbiǎo", "jadwal"),
                ("通知", "tōngzhī", "pengumuman"),
                ("外出", "wàichū", "pergi keluar"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 67 (文件, 项, 约会, 支持)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u67_s5_p1_q1", "文件", "wénjiàn", "dokumen / berkas", "u67_s5_p1_opt1",
            [
                ("dokumen / berkas", "art_edu_notebook", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u67_s5_p1_q2", "Susun kalimat berikut",
            "Dokumen penting perusahaan ini harus disimpan dengan sangat aman.",
            "这份 重要 的 公司 文件 必须 妥善 保存",
            "Zhèfèn zhòngyào de gōngsī wénjiàn bìxū tuǒshàn bǎocún",
            "这份重要的公司文件必须妥善保存。"
        ),
        make_match_pairs(
            "u67_s5_p1_q3", "u67_s5_p1_m3",
            [
                ("文件", "wénjiàn", "dokumen / berkas"),
                ("项", "xiàng", "satuan proyek / item"),
                ("保存", "bǎocún", "menyimpan"),
                ("技术", "jìshù", "teknologi"),
            ]
        ),
        make_pinyin_keyboard("u67_s5_p1_q4", "文件", "wénjiàn", "dokumen / berkas", "wenjian"),
        make_sentence_builder(
            "u67_s5_p1_q5", "Apa yang Anda dengar?",
            "Tim kami berhasil mengembangkan sebuah teknologi baru yang bermanfaat.",
            "我们 团队 成功 研发 了 一项 新 技术",
            "Wǒmen tuánduì chénggōng yánfā le yíxiàng xīn jìshù",
            "我们团队成功研发了一项新技术。",
            is_listening=True
        ),
        make_sentence_choice(
            "u67_s5_p1_q6",
            "Rapat hari ini membahas tiga agenda pekerjaan yang penting.",
            "今天 的 会议 主要 讨论 三项 重要 工作 。",
            "Jīntiān de huìyì zhǔyào tǎolùn sānxiàng zhòngyào gōngzuò .",
            "今天 的 餐厅 主要 推荐 三道 特色 菜品 。",
            "Jīntiān de cāntīng zhǔyào tuījiàn sāndào tèsè càipǐn .",
            "今天 的 展览 主要 展出 三幅 著名 油画 。",
            "Jīntiān de zhǎnlǎn zhǔyào zhǎnchū sānfú zhùmíng yóuhuà .",
            "今天的会议主要讨论三项重要工作。"
        ),
        make_picture_choice(
            "u67_s5_p1_q7", "项", "xiàng", "satuan proyek / item", "u67_s5_p1_opt7",
            [
                ("satuan proyek / item", "art_edu_exam_test", True),
                ("guru", "art_person_guru", False),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u67_s5_p1_q8", "项", "xiàng", "satuan proyek / item", "xiang"),
        make_sentence_builder(
            "u67_s5_p1_q9", "Susun kalimat berikut",
            "Saya sudah mengirim berkas presentasi rapat ke kotak suratmu.",
            "我 已经 把 会议 文件 发 到 你 邮箱 了",
            "Wǒ yǐjīng bǎ huìyì wénjiàn fā dào nǐ yóuxiāng le",
            "我已经把会议文件发到你邮箱了。"
        ),
        make_match_pairs(
            "u67_s5_p1_q10", "u67_s5_p1_m10",
            [
                ("文件", "wénjiàn", "dokumen / berkas"),
                ("项", "xiàng", "satuan proyek / item"),
                ("讨论", "tǎolùn", "mendiskusikan"),
                ("邮箱", "yóuxiāng", "kotak surat email"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u67_s5_p2_q1", "约会", "yuēhuì", "janji temu / berkencan", "u67_s5_p2_opt1",
            [
                ("janji temu / berkencan", "art_rel_couple", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u67_s5_p2_q2", "Susun kalimat berikut",
            "Malam ini setelah pulang kerja saya ada janji temu penting.",
            "今天 晚上 下班 后 我 有 一个 重要 约会",
            "Jīntiān wǎnshang xiàbān hòu wǒ yǒu yíge zhòngyào yuēhuì",
            "今天晚上下班后我有一个重要约会。"
        ),
        make_match_pairs(
            "u67_s5_p2_q3", "u67_s5_p2_m3",
            [
                ("约会", "yuēhuì", "janji temu / kencan"),
                ("支持", "zhīchí", "mendukung"),
                ("下班", "xiàbān", "pulang kerja"),
                ("感谢", "gǎnxiè", "berterima kasih"),
            ]
        ),
        make_pinyin_keyboard("u67_s5_p2_q4", "约会", "yuēhuì", "janji temu / berkencan", "yuehui"),
        make_sentence_builder(
            "u67_s5_p2_q5", "Apa yang Anda dengar?",
            "Terima kasih atas dukungan dan bantuan semua rekan selama ini.",
            "非常 感谢 各位 同事 一直 以来 的 大力 支持",
            "Fēicháng gǎnxiè gèwèi tóngshì yìzhí yǐlái de dàlì zhīchí",
            "非常感谢各位同事一直以来的大力支持。",
            is_listening=True
        ),
        make_sentence_choice(
            "u67_s5_p2_q6",
            "Seluruh tim mendukung penuh usulan inovasi yang dia ajukan.",
            "团队 成员 都 十分 支持 她 提出 的 新 方案 。",
            "Tuánduì chéngyuán dōu shífēn zhīchí tā tíchū de xīn fāng'àn .",
            "学校 师生 都 十分 喜欢 新 建好 的 体育馆 。",
            "Xuéxiào shīshēng dōu shífēn xǐhuan xīn jiànhǎo de tǐyùguǎn .",
            "附近 居民 都 十分 满意 新 开通 的 地铁线 。",
            "Fùjìn jūmín dōu shífēn mǎnyì xīn kāitōng de dìtiěxiàn .",
            "团队成员都十分支持她提出的新方案。"
        ),
        make_picture_choice(
            "u67_s5_p2_q7", "支持", "zhīchí", "mendukung", "u67_s5_p2_opt7",
            [
                ("mendukung", "art_trophy_celebration", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("hari ini", "art_cal_today", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_pinyin_keyboard("u67_s5_p2_q8", "支持", "zhīchí", "mendukung", "zhichi"),
        make_sentence_builder(
            "u67_s5_p2_q9", "Susun kalimat berikut",
            "Kami saling mendukung dan bahu-membahu menyelesaikan proyek ini.",
            "我们 互相 支持 共同 完成 了 这项 任务",
            "Wǒmen hùxiāng zhīchí gòngtóng wánchéng le zhèxiàng rènwu",
            "我们互相支持，共同完成了这项任务。"
        ),
        make_match_pairs(
            "u67_s5_p2_q10", "u67_s5_p2_m10",
            [
                ("文件", "wénjiàn", "dokumen / berkas"),
                ("项", "xiàng", "satuan proyek"),
                ("约会", "yuēhuì", "janji temu"),
                ("支持", "zhīchí", "mendukung"),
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
// BAB 67: Tugas Kantor, Rapat & Kolaborasi Tim - STAGE {stage_num}
// =========================================================================

val bab67Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab67Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab67Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
