#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 68 Kotlin Data Files (Stage 1 to Stage 5)
BAB 68: Manajemen, Tanggung Jawab & Kepemimpinan (管理统筹、职责担当与领导)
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
# STAGE 1: Fondasi Kosakata Inti Bab 68 (部分, 部门, 查看, 查找)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u68_s1_p1_q1", "部分", "bùfen", "bagian / porsi", "u68_s1_p1_opt1",
            [
                ("bagian / porsi", "art_food_cake", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u68_s1_p1_q2", "Susun kalimat berikut",
            "Laporan proyek ini dibagi menjadi tiga bagian utama.",
            "这份 项目 报告 包括 三个 主要 部分",
            "Zhèfèn xiàngmù bàogào bāokuò sānge zhǔyào bùfen",
            "这份项目报告包括三个主要部分。"
        ),
        make_match_pairs(
            "u68_s1_p1_q3", "u68_s1_p1_m3",
            [
                ("部分", "bùfen", "bagian / porsi"),
                ("部门", "bùmén", "departemen / divisi"),
                ("报告", "bàogào", "laporan"),
                ("合作", "hézuò", "kerja sama"),
            ]
        ),
        make_pinyin_keyboard("u68_s1_p1_q4", "部分", "bùfen", "bagian / porsi", "bufen"),
        make_sentence_builder(
            "u68_s1_p1_q5", "Apa yang Anda dengar?",
            "Departemen teknologi dan departemen pemasaran bekerja sama erat.",
            "技术 部门 和 市场 部门 保持 密切 合作",
            "Jìshù bùmén hé shìchǎng bùmén bǎochí mìqiè hézuò",
            "技术部门和市场部门保持密切合作。",
            is_listening=True
        ),
        make_sentence_choice(
            "u68_s1_p1_q6",
            "Sebagian besar karyawan setuju dengan usulan perubahan jadwal ini.",
            "大 部分 员工 都 赞成 这项 调整 方案 。",
            "Dà bùfen yuángōng dōu zànchéng zhèxiàng tiáozhěng fāng'àn .",
            "大 操场 上面 都 停满 各种 白色 车辆 。",
            "Dà cāochǎng shàngmian dōu tíngmǎn gèzhǒng báisè chēliàng .",
            "大 书房 里面 都 摆满 各种 历史 图书 。",
            "Dà shūfáng lǐmiàn dōu bǎimǎn gèzhǒng lìshǐ túshū .",
            "大部分员工都赞成这项调整方案。"
        ),
        make_picture_choice(
            "u68_s1_p1_q7", "部门", "bùmén", "departemen / divisi", "u68_s1_p1_opt7",
            [
                ("departemen / divisi", "art_work_office", True),
                ("bandara", "art_tour_airport", False),
                ("roti", "art_food_bread", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u68_s1_p1_q8", "部门", "bùmén", "departemen / divisi", "bumen"),
        make_sentence_builder(
            "u68_s1_p1_q9", "Susun kalimat berikut",
            "Setiap departemen mengirimkan perwakilan menghadiri rapat bulanan.",
            "每个 部门 都 派 代表 参加 月度 会议",
            "Měige bùmén dōu pài dàibiǎo cānjiā yuèdù huìyì",
            "每个部门都派代表参加月度会议。"
        ),
        make_match_pairs(
            "u68_s1_p1_q10", "u68_s1_p1_m10",
            [
                ("部分", "bùfen", "bagian / porsi"),
                ("部门", "bùmén", "departemen / divisi"),
                ("代表", "dàibiǎo", "perwakilan"),
                ("方案", "fāng'àn", "rancangan / skema"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u68_s1_p2_q1", "查看", "chákàn", "memeriksa / melihat", "u68_s1_p2_opt1",
            [
                ("memeriksa / melihat", "art_edu_exam_test", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_sentence_builder(
            "u68_s1_p2_q2", "Susun kalimat berikut",
            "Silakan buka kotak surat untuk memeriksa pengumuman terbaru perusahaan.",
            "请 打开 邮箱 查看 公司 的 最新 通知",
            "Qǐng dǎkāi yóuxiāng chákàn gōngsī de zuìxīn tōngzhī",
            "请打开邮箱查看公司的最新通知。"
        ),
        make_match_pairs(
            "u68_s1_p2_q3", "u68_s1_p2_m3",
            [
                ("查看", "chákàn", "memeriksa / melihat"),
                ("查找", "cházhǎo", "mencari data"),
                ("资料", "zīliào", "data / bahan"),
                ("最新", "zuìxīn", "terbaru"),
            ]
        ),
        make_pinyin_keyboard("u68_s1_p2_q4", "查看", "chákàn", "memeriksa / melihat", "chakan"),
        make_sentence_builder(
            "u68_s1_p2_q5", "Apa yang Anda dengar?",
            "Dia sedang mencari dokumen arsip tahun lalu di komputer.",
            "她 正在 电脑 里 查找 去年 的 档案 资料",
            "Tā zhèngzài diànnǎo li cházhǎo qùnián de dàng'àn zīliào",
            "她正在电脑里查找去年的档案资料。",
            is_listening=True
        ),
        make_sentence_choice(
            "u68_s1_p2_q6",
            "Kami menemukan penyebab gangguan sistem setelah melakukan pencarian teliti.",
            "经过 仔细 查找 ， 我们 找到 了 故障 原因 。",
            "Jīngguò zǐxì cházhǎo , wǒmen zhǎodào le gùzhàng yuányīn .",
            "经过 认真 准备 ， 我们 赢得 了 足球 比赛 。",
            "Jīngguò rènzhēn zhǔnbèi , wǒmen yíngdé le zúqiú bǐsài .",
            "经过 热烈 讨论 ， 我们 确定 了 旅游 路线 。",
            "Jīngguò rèliè tǎolùn , wǒmen quèdìng le lǚyóu lùxiàn .",
            "经过仔细查找，我们找到了故障原因。"
        ),
        make_picture_choice(
            "u68_s1_p2_q7", "查找", "cházhǎo", "mencari data", "u68_s1_p2_opt7",
            [
                ("mencari data", "art_edu_study", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamera", "art_digi_camera", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_pinyin_keyboard("u68_s1_p2_q8", "查找", "cházhǎo", "mencari data / informasi", "chazhao"),
        make_sentence_builder(
            "u68_s1_p2_q9", "Susun kalimat berikut",
            "Manajer datang ke lokasi proyek untuk memeriksa kemajuan kerja.",
            "经理 亲自 去 现场 查看 工程 进度",
            "Jīnglǐ qīnzì qù xiànchǎng chákàn gōngchéng jìndù",
            "经理亲自去现场查看工程进度。"
        ),
        make_match_pairs(
            "u68_s1_p2_q10", "u68_s1_p2_m10",
            [
                ("部分", "bùfen", "bagian / porsi"),
                ("部门", "bùmén", "departemen"),
                ("查看", "chákàn", "memeriksa"),
                ("查找", "cházhǎo", "mencari data"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 68 (从此, 单位, 定, 队长)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u68_s2_p1_q1", "从此", "cóngcǐ", "sejak saat itu", "u68_s2_p1_opt1",
            [
                ("sejak saat itu", "art_calendar_clock", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("roti", "art_food_bread", False),
            ]
        ),
        make_sentence_builder(
            "u68_s2_p1_q2", "Susun kalimat berikut",
            "Sejak saat itu dia selalu mengecek jadwal sebelum berangkat.",
            "从此 以后 他 出门 前 总是 先 看 时间表",
            "Cóngcǐ yǐhòu tā chūmén qián zǒngshì xiān kàn shíjiānbiǎo",
            "从此以后他出门前总是先看时间表。"
        ),
        make_match_pairs(
            "u68_s2_p1_q3", "u68_s2_p1_m3",
            [
                ("从此", "cóngcǐ", "sejak saat itu"),
                ("单位", "dānwèi", "instansi / satuan"),
                ("工作", "gōngzuò", "pekerjaan"),
                ("规律", "guīlǜ", "teratur"),
            ]
        ),
        make_pinyin_keyboard("u68_s2_p1_q4", "从此", "cóngcǐ", "sejak saat itu", "congci"),
        make_sentence_builder(
            "u68_s2_p1_q5", "Apa yang Anda dengar?",
            "Instansi tempat kakak bekerja menyelenggarakan pelatihan setiap tahun.",
            "哥哥 工作 的 单位 每年 都 组织 培训",
            "Gēge gōngzuò de dānwèi měinián dōu zǔzhī péixùn",
            "哥哥工作的单位每年都组织培训。",
            is_listening=True
        ),
        make_sentence_choice(
            "u68_s2_p1_q6",
            "Silakan tulis nama instansi kerja pada kolom formulir ini.",
            "请 在 表格 上 填写 您 的 工作 单位 。",
            "Qǐng zài biǎogé shang tiánxiě nín de gōngzuò dānwèi .",
            "请 在 操场 上 集合 参加 今天 运动会 。",
            "Qǐng zài cāochǎng shang jíhé cānjiā jīntiān yùndònghuì .",
            "请 在 餐厅 里 品尝 这里 特色 烤鸭 。",
            "Qǐng zài cāntīng li pǐncháng zhèlǐ tèsè kǎoyā .",
            "请在表格上填写您的工作单位。"
        ),
        make_picture_choice(
            "u68_s2_p1_q7", "单位", "dānwèi", "instansi / satuan", "u68_s2_p1_opt7",
            [
                ("instansi / satuan", "art_edu_school", True),
                ("pusat belanja", "art_shop_mall", False),
                ("tas", "art_cloth_bag", False),
                ("dingin", "art_weather_cold", False),
            ]
        ),
        make_pinyin_keyboard("u68_s2_p1_q8", "单位", "dānwèi", "instansi / satuan", "danwei"),
        make_sentence_builder(
            "u68_s2_p1_q9", "Susun kalimat berikut",
            "Sejak saat itu kedua perusahaan menjalin kemitraan jangka panjang.",
            "从此 两家 公司 建立 了 长期 合作 关系",
            "Cóngcǐ liǎngjiā gōngsī jiànlì le chángqī hézuò guānxi",
            "从此两家公司建立了长期合作关系。"
        ),
        make_match_pairs(
            "u68_s2_p1_q10", "u68_s2_p1_m10",
            [
                ("从此", "cóngcǐ", "sejak saat itu"),
                ("单位", "dānwèi", "instansi / satuan"),
                ("建立", "jiànlì", "membangun / menjalin"),
                ("长期", "chángqī", "jangka panjang"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u68_s2_p2_q1", "定", "dìng", "menetapkan / memesan", "u68_s2_p2_opt1",
            [
                ("menetapkan / memesan", "art_cal_today", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u68_s2_p2_q2", "Susun kalimat berikut",
            "Waktu rapat sudah kita tetapkan pada pukul sepuluh besok.",
            "开会 的 时间 我们 已经 定 在 明天 十点",
            "Kāihuì de shíjiān wǒmen yǐjīng dìng zài míngtiān shídiǎn",
            "开会的时间我们已经定在明天十点。"
        ),
        make_match_pairs(
            "u68_s2_p2_q3", "u68_s2_p2_m3",
            [
                ("定", "dìng", "menetapkan / memesan"),
                ("队长", "duìzhǎng", "ketua tim / kapten"),
                ("机票", "jīpiào", "tiket pesawat"),
                ("带领", "dàilǐng", "memimpin"),
            ]
        ),
        make_pinyin_keyboard("u68_s2_p2_q4", "定", "dìng", "menetapkan / memesan", "ding"),
        make_sentence_builder(
            "u68_s2_p2_q5", "Apa yang Anda dengar?",
            "Ketua tim memimpin semua anggota menyelesaikan tugas dengan gemilang.",
            "队长 带领 全队 成员 圆满 完成 了 任务",
            "Duìzhǎng dàilǐng quánduì chéngyuán yuánmǎn wánchéng le rènwu",
            "队长带领全队成员圆满完成了任务。",
            is_listening=True
        ),
        make_sentence_choice(
            "u68_s2_p2_q6",
            "Ketua tim kami bukan hanya cakap melainkan juga sangat peduli.",
            "我们 的 队长 不仅 能力 强 ， 而且 很 关心 大家 。",
            "Wǒmen de duìzhǎng bùjǐn nénglì qiáng , érqiě hěn guānxīn dàjiā .",
            "我们 的 客厅 不仅 面积 大 ， 而且 很 明亮 整洁 。",
            "Wǒmen de kètīng bùjǐn miànjī dà , érqiě hěn míngliàng zhěngjié .",
            "我们 的 食堂 不仅 菜品 多 ， 而且 很 便宜 实惠 。",
            "Wǒmen de shítáng bùjǐn càipǐn duō , érqiě hěn piányi shíhuì .",
            "我们的队长不仅能力强，而且很关心大家。"
        ),
        make_picture_choice(
            "u68_s2_p2_q7", "队长", "duìzhǎng", "ketua tim / kapten", "u68_s2_p2_opt7",
            [
                ("ketua tim / kapten", "art_work_gentleman", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ]
        ),
        make_pinyin_keyboard("u68_s2_p2_q8", "队长", "duìzhǎng", "ketua tim / kapten", "duizhang"),
        make_sentence_builder(
            "u68_s2_p2_q9", "Susun kalimat berikut",
            "Sekretaris sudah memesan kamar hotel untuk tamu dinas.",
            "秘书 已经 为 出差 客人 定 好 了 酒店",
            "Mìshū yǐjīng wèi chūchāi kèrén dìng hǎo le jiǔdiàn",
            "秘书已经为出差客人定好了酒店。"
        ),
        make_match_pairs(
            "u68_s2_p2_q10", "u68_s2_p2_m10",
            [
                ("从此", "cóngcǐ", "sejak saat itu"),
                ("单位", "dānwèi", "instansi / satuan"),
                ("定", "dìng", "menetapkan / memesan"),
                ("队长", "duìzhǎng", "ketua tim / kapten"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 68 (分为, 负责, 负责人, 管理)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u68_s3_p1_q1", "分为", "fēnwéi", "dibagi menjadi", "u68_s3_p1_opt1",
            [
                ("dibagi menjadi", "art_gram_compare_scale", True),
                ("mandi", "art_clean_bath", False),
                ("gelas", "art_food_cup", False),
                ("mantel", "art_cloth_coat", False),
            ]
        ),
        make_sentence_builder(
            "u68_s3_p1_q2", "Susun kalimat berikut",
            "Program pelatihan ini dibagi menjadi tahap dasar dan lanjutan.",
            "这次 培训 课程 分为 基础 和 提高 两个 阶段",
            "Zhècì péixùn kèchéng fēnwéi jīchǔ hé tígāo liǎngge jiēduàn",
            "这次培训课程分为基础和提高两个阶段。"
        ),
        make_match_pairs(
            "u68_s3_p1_q3", "u68_s3_p1_m3",
            [
                ("分为", "fēnwéi", "dibagi menjadi"),
                ("负责", "fùzé", "bertanggung jawab"),
                ("阶段", "jiēduàn", "tahap"),
                ("认真", "rènzhēn", "sungguh-sungguh"),
            ]
        ),
        make_pinyin_keyboard("u68_s3_p1_q4", "分为", "fēnwéi", "dibagi menjadi", "fenwei"),
        make_sentence_builder(
            "u68_s3_p1_q5", "Apa yang Anda dengar?",
            "Proyek penting ini dipimpin dan ditanggungjawabi langsung oleh Manajer Wang.",
            "这项 重要 工作 由 王 经理 亲自 负责",
            "Zhèxiàng zhòngyào gōngzuò yóu Wáng jīnglǐ qīnzì fùzé",
            "这项重要工作由王经理亲自负责。",
            is_listening=True
        ),
        make_sentence_choice(
            "u68_s3_p1_q6",
            "Dia adalah karyawan yang sangat bertanggung jawab terhadap pekerjaannya.",
            "她 是 一位 对 工作 非常 认真 负责 的 员工 。",
            "Tā shì yíwèi duì gōngzuò fēicháng rènzhēn fùzé de yuángōng .",
            "这 是 一座 离 地铁 非常 近便 安静 的 公园 。",
            "Zhè shì yízuò lí dìtiě fēicháng jìnbiàn ānjìng de gōngyuán .",
            "那 是 一本 写 故事 非常 生动 有趣 的 小说 。",
            "Nà shì yìběn xiě gùshi fēicháng shēngdòng yǒuqù de xiǎoshuō .",
            "她是一位对工作非常认真负责的员工。"
        ),
        make_picture_choice(
            "u68_s3_p1_q7", "负责", "fùzé", "bertanggung jawab", "u68_s3_p1_opt7",
            [
                ("bertanggung jawab", "art_eval_trophy", True),
                ("kemeja", "art_cloth_shirt", False),
                ("pagi", "art_sun_morning", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_pinyin_keyboard("u68_s3_p1_q8", "负责", "fùzé", "bertanggung jawab", "fuze"),
        make_sentence_builder(
            "u68_s3_p1_q9", "Susun kalimat berikut",
            "Seluruh peserta seminar dibagi menjadi empat kelompok diskusi.",
            "所有 参会 人员 分为 四个 小组 进行 讨论",
            "Suǒyǒu cānhuì rényuán fēnwéi sìge xiǎozǔ jìnxíng tǎolùn",
            "所有参会人员分为四个小组进行讨论。"
        ),
        make_match_pairs(
            "u68_s3_p1_q10", "u68_s3_p1_m10",
            [
                ("分为", "fēnwéi", "dibagi menjadi"),
                ("负责", "fùzé", "bertanggung jawab"),
                ("小组", "xiǎozǔ", "kelompok kecil"),
                ("亲自", "qīnzì", "secara langsung"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u68_s3_p2_q1", "负责人", "fùzérén", "penanggung jawab", "u68_s3_p2_opt1",
            [
                ("penanggung jawab", "art_person_guru", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u68_s3_p2_q2", "Susun kalimat berikut",
            "Jika ada kendala silakan langsung hubungi penanggung jawab proyek.",
            "如果 有 问题 请 直接 联系 项目 负责人",
            "Rúguǒ yǒu wèntí qǐng zhíjiē liánxì xiàngmù fùzérén",
            "如果有问题，请直接联系项目负责人。"
        ),
        make_match_pairs(
            "u68_s3_p2_q3", "u68_s3_p2_m3",
            [
                ("负责人", "fùzérén", "penanggung jawab"),
                ("管理", "guǎnlǐ", "mengelola / manajemen"),
                ("企业", "qǐyè", "perusahaan / korporasi"),
                ("联系", "liánxì", "menghubungi"),
            ]
        ),
        make_pinyin_keyboard("u68_s3_p2_q4", "负责人", "fùzérén", "penanggung jawab", "fuzeren"),
        make_sentence_builder(
            "u68_s3_p2_q5", "Apa yang Anda dengar?",
            "Dia memiliki pengalaman manajemen perusahaan yang sangat kaya.",
            "他 拥有 十 多年 丰富 的 企业 管理 经验",
            "Tā yōngyǒu shí duōnián fēngfù de qǐyè guǎnlǐ jīngyàn",
            "他拥有十多年丰富的企业管理经验。",
            is_listening=True
        ),
        make_sentence_choice(
            "u68_s3_p2_q6",
            "Manajemen waktu yang efektif membantu kita bekerja lebih produktif.",
            "科学 的 时间 管理 能 提高 我们 的 效率 。",
            "Kēxué de shíjiān guǎnlǐ néng tígāo wǒmen de xiàolǜ .",
            "新鲜 的 蔬菜 水果 能 补充 人体 的 营养 。",
            "Xīnxiān de shūcài shuǐguǒ néng bǔchōng réntǐ de yíngyǎng .",
            "舒适 的 运动 鞋子 能 保护 跑步 的 双脚 。",
            "Shūshì de yùndòng xiézi néng bǎohù pǎobù de shuāngjiǎo .",
            "科学的时间管理能提高我们的效率。"
        ),
        make_picture_choice(
            "u68_s3_p2_q7", "管理", "guǎnlǐ", "mengelola / manajemen", "u68_s3_p2_opt7",
            [
                ("mengelola / manajemen", "art_work_office", True),
                ("telinga", "art_body_ear", False),
                ("hotel", "art_tour_hotel", False),
                ("istirahat sakit", "art_med_bed_rest", False),
            ]
        ),
        make_pinyin_keyboard("u68_s3_p2_q8", "管理", "guǎnlǐ", "mengelola / manajemen", "guanli"),
        make_sentence_builder(
            "u68_s3_p2_q9", "Susun kalimat berikut",
            "Penanggung jawab kegiatan sedang menjelaskan alur acara kepada tim.",
            "活动 负责人 正在 向 大家 介绍 流程",
            "Huódòng fùzérén zhèngzài xiàng dàjiā jièshào liúchéng",
            "活动负责人正在向大家介绍流程。"
        ),
        make_match_pairs(
            "u68_s3_p2_q10", "u68_s3_p2_m10",
            [
                ("分为", "fēnwéi", "dibagi menjadi"),
                ("负责", "fùzé", "bertanggung jawab"),
                ("负责人", "fùzérén", "penanggung jawab"),
                ("管理", "guǎnlǐ", "mengelola"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 68 (规定, 任何, 收听, 说明书)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u68_s4_p1_q1", "规定", "guīdìng", "peraturan / menetapkan", "u68_s4_p1_opt1",
            [
                ("peraturan / menetapkan", "art_edu_notebook", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u68_s4_p1_q2", "Susun kalimat berikut",
            "Setiap karyawan wajib mematuhi peraturan keselamatan perusahaan.",
            "每位 员工 都 必须 严格 遵守 公司 规定",
            "Měiwèi yuángōng dōu bìxū yángé zūnshǒu gōngsī guīdìng",
            "每位员工都必须严格遵守公司规定。"
        ),
        make_match_pairs(
            "u68_s4_p1_q3", "u68_s4_p1_m3",
            [
                ("规定", "guīdìng", "peraturan / menetapkan"),
                ("任何", "rènhé", "apapun / sebarang"),
                ("遵守", "zūnshǒu", "mematuhi"),
                ("困难", "kùnnan", "kesulitan"),
            ]
        ),
        make_pinyin_keyboard("u68_s4_p1_q4", "规定", "guīdìng", "peraturan / menetapkan", "guiding"),
        make_sentence_builder(
            "u68_s4_p1_q5", "Apa yang Anda dengar?",
            "Menghadapi kesulitan apapun kita tidak boleh mudah menyerah.",
            "无论 遇到 任何 困难 我们 都 不能 放弃",
            "Wúlùn yùdào rènhé kùnnan wǒmen dōu bùnéng fàngqì",
            "无论遇到任何困难，我们都不能放弃。",
            is_listening=True
        ),
        make_sentence_choice(
            "u68_s4_p1_q6",
            "Jika memiliki saran apapun silakan sampaikan saat rapat.",
            "如果 大家 有 任何 建议 ， 欢迎 在 会上 提出 。",
            "Rúguǒ dàjiā yǒu rènhé jiànyì , huānyíng zài huìshàng tíchū .",
            "如果 明天 天气 非常 晴朗 ， 我们 去 公园 拍照 。",
            "Rúguǒ míngtiān tiānqì fēicháng qínglǎng , wǒmen qù gōngyuán pāizhào .",
            "如果 今晚 作业 提前 做完 ， 弟弟 想 看场 电影 。",
            "Rúguǒ jīnwǎn zuòyè tíqián zuòwán , dìdi xiǎng kànchǎng diànyǐng .",
            "如果大家有任何建议，欢迎在会上提出。"
        ),
        make_picture_choice(
            "u68_s4_p1_q7", "任何", "rènhé", "apapun / sebarang", "u68_s4_p1_opt7",
            [
                ("apapun / sebarang", "art_log_question", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("jam", "art_time_clock", False),
            ]
        ),
        make_pinyin_keyboard("u68_s4_p1_q8", "任何", "rènhé", "apapun / sebarang", "renhe"),
        make_sentence_builder(
            "u68_s4_p1_q9", "Susun kalimat berikut",
            "Sesuai ketentuan perusahaan, berkas harus diserahkan sebelum Jumat.",
            "按照 公司 规定 材料 必须 在 周五 前 交",
            "Ànzhào gōngsī guīdìng cáiliào bìxū zài zhōuwǔ qián jiāo",
            "按照公司规定，材料必须在周五前交。"
        ),
        make_match_pairs(
            "u68_s4_p1_q10", "u68_s4_p1_m10",
            [
                ("规定", "guīdìng", "peraturan / ketentuan"),
                ("任何", "rènhé", "apapun"),
                ("建议", "jiànyì", "saran"),
                ("放弃", "fàngqì", "menyerah"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u68_s4_p2_q1", "收听", "shōutīng", "mendengarkan siaran", "u68_s4_p2_opt1",
            [
                ("mendengarkan siaran", "art_body_ear", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u68_s4_p2_q2", "Susun kalimat berikut",
            "Setiap pagi dalam perjalanan ke kantor dia mendengarkan siaran berita.",
            "每天 上班 路上 他 都 收听 财经 新闻 广播",
            "Měitiān shàngbān lùshang tā dōu shōutīng cáijīng xīnwén guǎngbō",
            "每天上班路上他都收听财经新闻广播。"
        ),
        make_match_pairs(
            "u68_s4_p2_q3", "u68_s4_p2_m3",
            [
                ("收听", "shōutīng", "mendengarkan siaran"),
                ("说明书", "shuōmíngshū", "buku petunjuk / manual"),
                ("广播", "guǎngbō", "siaran radio"),
                ("步骤", "bùzhòu", "langkah-langkah"),
            ]
        ),
        make_pinyin_keyboard("u68_s4_p2_q4", "收听", "shōutīng", "mendengarkan siaran", "shouting"),
        make_sentence_builder(
            "u68_s4_p2_q5", "Apa yang Anda dengar?",
            "Harap baca buku petunjuk secara teliti sebelum mengoperasikan mesin ini.",
            "操作 这台 机器 前 请 仔细 阅读 说明书",
            "Cāozuò zhètái jīqì qián qǐng zǐxì yuèdú shuōmíngshū",
            "操作这台机器前请仔细阅读说明书。",
            is_listening=True
        ),
        make_sentence_choice(
            "u68_s4_p2_q6",
            "Buku petunjuk menjelaskan langkah pemasangan perangkat dengan rinci.",
            "说明书 里 详细 写着 设备 的 安装 步骤 。",
            "Shuōmíngshū li xiángxì xiězhe shèbèi de ānzhuāng bùzhòu .",
            "笔记本 里 整齐 记着 课堂 的 语法 重点 。",
            "Bǐjìběn li zhěngqí jìzhe kètáng de yǔfǎ zhòngdiǎn .",
            "行李箱 里 装满 出差 需要 的 换洗 衣服 。",
            "Xínglixiāng li zhuāngmǎn chūchāi xūyào de huànxǐ yīfu .",
            "说明书里详细写着设备的安装步骤。"
        ),
        make_picture_choice(
            "u68_s4_p2_q7", "说明书", "shuōmíngshū", "buku petunjuk / manual", "u68_s4_p2_opt7",
            [
                ("buku petunjuk / manual", "art_edu_book_chinese", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kebugaran", "art_sport_fitness", False),
            ]
        ),
        make_pinyin_keyboard("u68_s4_p2_q8", "说明书", "shuōmíngshū", "buku petunjuk / manual", "shuomingshu"),
        make_sentence_builder(
            "u68_s4_p2_q9", "Susun kalimat berikut",
            "Terima kasih pemirsa telah mendengarkan program berita malam ini.",
            "感谢 各位 听众 收听 今晚 的 新闻 节目",
            "Gǎnxiè gèwèi tīngzhòng shōutīng jīnwǎn de xīnwén jiémù",
            "感谢各位听众收听今晚的新闻节目。"
        ),
        make_match_pairs(
            "u68_s4_p2_q10", "u68_s4_p2_m10",
            [
                ("规定", "guīdìng", "peraturan"),
                ("任何", "rènhé", "apapun"),
                ("收听", "shōutīng", "mendengarkan siaran"),
                ("说明书", "shuōmíngshū", "buku petunjuk"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 68 (责任, 直接, 指, 组)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u68_s5_p1_q1", "责任", "zérèn", "tanggung jawab", "u68_s5_p1_opt1",
            [
                ("tanggung jawab", "art_trophy_celebration", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u68_s5_p1_q2", "Susun kalimat berikut",
            "Sebagai pemimpin dia berani memikul tanggung jawab yang besar.",
            "作为 领导 他 敢于 承担 重要 的 责任",
            "Zuòwéi lǐngdǎo tā gǎnyú chéngdān zhòngyào de zérèn",
            "作为领导，他敢于承担重要的责任。"
        ),
        make_match_pairs(
            "u68_s5_p1_q3", "u68_s5_p1_m3",
            [
                ("责任", "zérèn", "tanggung jawab"),
                ("直接", "zhíjiē", "langsung / lugas"),
                ("承担", "chéngdān", "memikul / menanggung"),
                ("沟通", "gōutōng", "berkomunikasi"),
            ]
        ),
        make_pinyin_keyboard("u68_s5_p1_q4", "责任", "zérèn", "tanggung jawab", "zeren"),
        make_sentence_builder(
            "u68_s5_p1_q5", "Apa yang Anda dengar?",
            "Ada persoalan sebaiknya kita langsung berkomunikasi tatap muka saja.",
            "有 问题 我们 最好 直接 面对面 沟通",
            "Yǒu wèntí wǒmen zuìhǎo zhíjiē miànduìmiàn gōutōng",
            "有问题我们最好直接面对面沟通。",
            is_listening=True
        ),
        make_sentence_choice(
            "u68_s5_p1_q6",
            "Setelah turun pesawat kami langsung menuju gedung kantor pusat.",
            "下 飞机 后 我们 直接 去 了 公司 总部 。",
            "Xià fēijī hòu wǒmen zhíjiē qù le gōngsī zǒngbù .",
            "下 课铃 后 我们 一起 去 了 学校 操场 。",
            "Xià kèlíng hòu wǒmen yìqǐ qù le xuéxiào cāochǎng .",
            "吃 晚饭 后 我们 慢慢 去 了 湖边 散步 。",
            "Chī wǎnfàn hòu wǒmen mànmàn qù le húbiān sànbù .",
            "下飞机后我们直接去了公司总部。"
        ),
        make_picture_choice(
            "u68_s5_p1_q7", "直接", "zhíjiē", "langsung / lugas", "u68_s5_p1_opt7",
            [
                ("langsung / lugas", "art_pos_front", True),
                ("guru", "art_person_guru", False),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u68_s5_p1_q8", "直接", "zhíjiē", "langsung / lugas", "zhijie"),
        make_sentence_builder(
            "u68_s5_p1_q9", "Susun kalimat berikut",
            "Menjaga kualitas layanan adalah tanggung jawab setiap anggota tim.",
            "保证 服务 质量 是 每位 成员 的 责任",
            "Bǎozhèng fúwù zhìliàng shì měiwèi chéngyuán de zérèn",
            "保证服务质量是每位成员的责任。"
        ),
        make_match_pairs(
            "u68_s5_p1_q10", "u68_s5_p1_m10",
            [
                ("责任", "zérèn", "tanggung jawab"),
                ("直接", "zhíjiē", "langsung / lugas"),
                ("总部", "zǒngbù", "kantor pusat"),
                ("保证", "bǎozhèng", "menjamin"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u68_s5_p2_q1", "指", "zhǐ", "menunjuk / merujuk", "u68_s5_p2_opt1",
            [
                ("menunjuk / merujuk", "art_pos_up", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u68_s5_p2_q2", "Susun kalimat berikut",
            "Pimpinan menunjuk grafik di layar sambil menjelaskan target tahunan.",
            "领导 指着 屏幕 上 的 图表 讲解 目标",
            "Lǐngdǎo zhǐzhe píngmù shang de túbiǎo jiǎngjiě mùbiāo",
            "领导指着屏幕上的图表讲解目标。"
        ),
        make_match_pairs(
            "u68_s5_p2_q3", "u68_s5_p2_m3",
            [
                ("指", "zhǐ", "menunjuk / merujuk"),
                ("组", "zǔ", "kelompok / tim"),
                ("图表", "túbiǎo", "grafik / bagan"),
                ("出色", "chūsè", "unggul / cemerlang"),
            ]
        ),
        make_pinyin_keyboard("u68_s5_p2_q4", "指", "zhǐ", "menunjuk / merujuk", "zhi"),
        make_sentence_builder(
            "u68_s5_p2_q5", "Apa yang Anda dengar?",
            "Kelompok riset kami tampil sangat cemerlang dalam evaluasi kuartal ini.",
            "我们 研究 组 在 本季度 考核 中 表现 出色",
            "Wǒmen yánjiū zǔ zài běnjìdù kǎohé zhōng biǎoxiàn chūsè",
            "我们研究组在本季度考核中表现出色。",
            is_listening=True
        ),
        make_sentence_choice(
            "u68_s5_p2_q6",
            "Tolong bagi seluruh peserta menjadi lima kelompok diskusi kerja.",
            "请 把 大家 分成 五 组 来 讨论 这个 方案 。",
            "Qǐng bǎ dàjiā fēnchéng wǔ zǔ lái tǎolùn zhège fāng'àn .",
            "请 把 苹果 洗净 切成 五 块 来 分给 孩子 。",
            "Qǐng bǎ píngguǒ xǐjìng qiēchéng wǔ kuài lái fēngěi háizi .",
            "请 把 图书 整理 摆在 书架 上 方便 大家 。",
            "Qǐng bǎ túshū zhěnglǐ bǎizài shūjià shang fāngbiàn dàjiā .",
            "请把大家分成五组来讨论这个方案。"
        ),
        make_picture_choice(
            "u68_s5_p2_q7", "组", "zǔ", "kelompok / tim", "u68_s5_p2_opt7",
            [
                ("kelompok / tim", "art_two_friends", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("hari ini", "art_cal_today", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_pinyin_keyboard("u68_s5_p2_q8", "组", "zǔ", "kelompok / tim", "zu"),
        make_sentence_builder(
            "u68_s5_p2_q9", "Susun kalimat berikut",
            "Apakah kata ini merujuk pada peraturan baru perusahaan?",
            "请问 这个 词语 是 指 公司 的 新 规定 吗",
            "Qǐngwèn zhège cíyǔ shì zhǐ gōngsī de xīn guīdìng ma",
            "请问这个词语是指公司的新规定吗？"
        ),
        make_match_pairs(
            "u68_s5_p2_q10", "u68_s5_p2_m10",
            [
                ("责任", "zérèn", "tanggung jawab"),
                ("直接", "zhíjiē", "langsung / lugas"),
                ("指", "zhǐ", "menunjuk / merujuk"),
                ("组", "zǔ", "kelompok / tim"),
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
// BAB 68: Manajemen, Tanggung Jawab & Kepemimpinan - STAGE {stage_num}
// =========================================================================

val bab68Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab68Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab68Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
