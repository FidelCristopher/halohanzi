#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 75 Kotlin Data Files (Stage 1 to Stage 5)
BAB 75: Investasi, Pendapatan & Pembangunan Ekonomi (经济贸易、收入增长与发展)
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
# STAGE 1: Fondasi Kosakata Inti Bab 75 (掉, 丰富, 赶上, 国际)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u75_s1_p1_q1", "掉", "diào", "jatuh / turun", "u75_s1_p1_opt1",
            [
                ("jatuh / turun", "art_pos_down", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u75_s1_p1_q2", "Susun kalimat berikut",
            "Koin yang jatuh ke lantai segera dipungut kembali oleh adik.",
            "掉 在 地上 的 硬币 被 弟弟 捡 起来 了",
            "Diào zài dìshang de yìngbì bèi dìdi jiǎn qǐlái le",
            "掉在地上的硬币被弟弟捡起来了。"
        ),
        make_match_pairs(
            "u75_s1_p1_q3", "u75_s1_p1_m3",
            [
                ("掉", "diào", "jatuh / turun"),
                ("丰富", "fēngfù", "kaya / berlimpah"),
                ("资源", "zīyuán", "sumber daya"),
                ("硬币", "yìngbì", "koin / uang logam"),
            ]
        ),
        make_pinyin_keyboard("u75_s1_p1_q4", "掉", "diào", "jatuh / turun", "diao"),
        make_sentence_builder(
            "u75_s1_p1_q5", "Apa yang Anda dengar?",
            "Kawasan ini memiliki sumber daya alam yang sangat kaya dan melimpah.",
            "这个 地区 拥有 非常 丰富 的 自然 资源",
            "Zhège dìqū yōngyǒu fēicháng fēngfù de zìrán zīyuán",
            "这个地区拥有非常丰富的自然资源。",
            is_listening=True
        ),
        make_sentence_choice(
            "u75_s1_p1_q6",
            "Pengalaman investasinya yang kaya membantu tim menghindari banyak risiko.",
            "他 丰富 的 投资 经验 帮 团队 避开 了 风险 。",
            "Tā fēngfù de tóuzī jīngyàn bāng tuánduì bìkāi le fēngxiǎn .",
            "她 漂亮 的 红色 连衣裙 穿 起来 非常 合适 。",
            "Tā piàoliang de hóngsè liányīqún chuān qǐlái fēicháng héshì .",
            "这辆 蓝色 的 电动 汽车 开 起来 非常 安静 。",
            "Zhèliàng lánsè de diàndòng qìchē kāi qǐlái fēicháng ānjìng .",
            "他丰富的投资经验帮团队避开了风险。"
        ),
        make_picture_choice(
            "u75_s1_p1_q7", "丰富", "fēngfù", "kaya / berlimpah", "u75_s1_p1_opt7",
            [
                ("kaya / berlimpah", "art_yuan_currency", True),
                ("bandara", "art_tour_airport", False),
                ("roti", "art_food_bread", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u75_s1_p1_q8", "丰富", "fēngfù", "kaya / berlimpah", "fengfu"),
        make_sentence_builder(
            "u75_s1_p1_q9", "Susun kalimat berikut",
            "Hati-hati jangan sampai kartu bank jatuh dari saku jaketmu.",
            "请 收好 银行卡 别 从 口袋 里 掉 出来",
            "Qǐng shōuhǎo yínhángkǎ bié cóng kǒudài li diào chūlái",
            "请收好银行卡，别从口袋里掉出来。"
        ),
        make_match_pairs(
            "u75_s1_p1_q10", "u75_s1_p1_m10",
            [
                ("掉", "diào", "jatuh / turun"),
                ("丰富", "fēngfù", "kaya / berlimpah"),
                ("投资", "tóuzī", "investasi"),
                ("风险", "fēngxiǎn", "risiko"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u75_s1_p2_q1", "赶上", "gǎnshàng", "mengejar / bertepatan", "u75_s1_p2_opt1",
            [
                ("mengejar / bertepatan", "art_sport_running", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u75_s1_p2_q2", "Susun kalimat berikut",
            "Kita harus terus belajar agar mampu mengikuti perkembangan era modern.",
            "我们 要 不断 学习 才能 赶上 时代 发展",
            "Wǒmen yào búduàn xuéxí cáinéng gǎnshàng shídài fāzhǎn",
            "我们要不断学习，才能赶上时代发展。"
        ),
        make_match_pairs(
            "u75_s1_p2_q3", "u75_s1_p2_m3",
            [
                ("赶上", "gǎnshàng", "mengejar / bertepatan"),
                ("国际", "guójì", "internasional"),
                ("时代", "shídài", "zaman / era"),
                ("贸易", "màoyì", "perdagangan"),
            ]
        ),
        make_pinyin_keyboard("u75_s1_p2_q4", "赶上", "gǎnshàng", "mengejar / bertepatan", "ganshang"),
        make_sentence_builder(
            "u75_s1_p2_q5", "Apa yang Anda dengar?",
            "Perusahaan kami aktif memperluas kerja sama perdagangan ekonomi internasional.",
            "我们 公司 积极 拓展 国际 经济 贸易 合作",
            "Wǒmen gōngsī jījí tuòzhǎn guójì jīngjì màoyì hézuò",
            "我们公司积极拓展国际经济贸易合作。",
            is_listening=True
        ),
        make_sentence_choice(
            "u75_s1_p2_q6",
            "Penerbangan internasional menuju Shanghai akan lepas landas tepat waktu.",
            "飞往 上海 的 国际 航班 将 准时 起飞 。",
            "Fēiwǎng Shànghǎi de guójì hángbān jiāng zhǔnshí qǐfēi .",
            "附近 公园 的 樱花 树林 已经 全部 盛开 。",
            "Fùjìn gōngyuán de yīnghuā shùlín yǐjīng quánbù shèngkāi .",
            "今天 食堂 的 特色 汤面 味道 十分 鲜美 。",
            "Jīntiān shítáng de tèsè tāngmiàn wèidào shífēn xiānměi .",
            "飞往上海的国际航班将准时起飞。"
        ),
        make_picture_choice(
            "u75_s1_p2_q7", "国际", "guójì", "internasional", "u75_s1_p2_opt7",
            [
                ("internasional", "art_tour_flight_ticket", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamera", "art_digi_camera", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u75_s1_p2_q8", "国际", "guójì", "internasional", "guoji"),
        make_sentence_builder(
            "u75_s1_p2_q9", "Susun kalimat berikut",
            "Untung kita berangkat lebih awal sehingga sempat mengejar kereta terakhir.",
            "幸好 出发 早 我们 顺利 赶上 了 末班车",
            "Xìnghǎo chūfā zǎo wǒmen shùnlì gǎnshàng le mòbānchē",
            "幸好出发早，我们顺利赶上了末班车。"
        ),
        make_match_pairs(
            "u75_s1_p2_q10", "u75_s1_p2_m10",
            [
                ("掉", "diào", "jatuh / turun"),
                ("丰富", "fēngfù", "kaya / berlimpah"),
                ("赶上", "gǎnshàng", "mengejar"),
                ("国际", "guójì", "internasional"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 75 (加入, 减, 减轻, 减少)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u75_s2_p1_q1", "加入", "jiārù", "bergabung / menambahkan", "u75_s2_p1_opt1",
            [
                ("bergabung / menambahkan", "art_two_friends", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u75_s2_p1_q2", "Susun kalimat berikut",
            "Semakin banyak negara bergabung dalam proyek kerja sama ekonomi hijau.",
            "越来越 多 国家 加入 了 绿色 经济 合作 项目",
            "Yuèláiyuè duō guójiā jiārù le lǜsè jīngjì hézuò xiàngmù",
            "越来越多国家加入了绿色经济合作项目。"
        ),
        make_match_pairs(
            "u75_s2_p1_q3", "u75_s2_p1_m3",
            [
                ("加入", "jiārù", "bergabung / menambahkan"),
                ("减", "jiǎn", "mengurangi / kurang"),
                ("绿色", "lǜsè", "hijau / ramah lingkungan"),
                ("折扣", "zhékòu", "potongan harga"),
            ]
        ),
        make_pinyin_keyboard("u75_s2_p1_q4", "加入", "jiārù", "bergabung / menambahkan", "jiaru"),
        make_sentence_builder(
            "u75_s2_p1_q5", "Apa yang Anda dengar?",
            "Promo hari ini belanja dua ratus yuan langsung dikurangi tiga puluh.",
            "今天 促销 消费 满 两百元 直接 减 三十元",
            "Jīntiān cùxiāo xiāofèi mǎn liǎngbǎiyuán zhíjiē jiǎn sānshíyuán",
            "今天促销消费满两百元直接减三十元。",
            is_listening=True
        ),
        make_sentence_choice(
            "u75_s2_p1_q6",
            "Selamat datang bergabung bersama tim inovasi perusahaan kami!",
            "热烈 欢迎 您 加入 我们 的 创新 团队 ！",
            "Rèliè huānyíng nín jiārù wǒmen de chuàngxīn tuánduì !",
            "衷心 祝愿 您 旅途 愉快 一路 平安 顺风 ！",
            "Zhōngxīn zhùyuàn nín lǚtú yúkuài yílù píng'ān shùnfēng !",
            "请 大家 在 图书馆 内 保持 绝对 安静 ！",
            "Qǐng dàjiā zài túshūguǎn nèi bǎochí juéduì ānjìng !",
            "热烈欢迎您加入我们的创新团队！"
        ),
        make_picture_choice(
            "u75_s2_p1_q7", "减", "jiǎn", "mengurangi / kurang", "u75_s2_p1_opt7",
            [
                ("mengurangi / kurang", "art_gram_compare_scale", True),
                ("tas", "art_cloth_bag", False),
                ("dingin", "art_weather_cold", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_pinyin_keyboard("u75_s2_p1_q8", "减", "jiǎn", "mengurangi / kurang", "jian"),
        make_sentence_builder(
            "u75_s2_p1_q9", "Susun kalimat berikut",
            "Seratus dikurangi tiga puluh lima sama dengan enam puluh lima.",
            "一百 减 三十五 等于 六十五",
            "Yìbǎi jiǎn sānshíwǔ děngyú liùshíwǔ",
            "一百减三十五等于六十五。"
        ),
        make_match_pairs(
            "u75_s2_p1_q10", "u75_s2_p1_m10",
            [
                ("加入", "jiārù", "bergabung"),
                ("减", "jiǎn", "mengurangi / kurang"),
                ("等于", "děngyú", "sama dengan"),
                ("消费", "xiāofèi", "konsumsi / belanja"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u75_s2_p2_q1", "减轻", "jiǎnqīng", "meringankan beban", "u75_s2_p2_opt1",
            [
                ("meringankan beban", "art_med_healthy", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u75_s2_p2_q2", "Susun kalimat berikut",
            "Kebijakan pajak baru ini secara nyata meringankan beban usaha kecil.",
            "这项 新 政策 有效 减轻 了 企业 的 负担",
            "Zhèxiàng xīn zhèngcè yǒuxiào jiǎnqīng le qǐyè de fùdān",
            "这项新政策有效减轻了企业的负担。"
        ),
        make_match_pairs(
            "u75_s2_p2_q3", "u75_s2_p2_m3",
            [
                ("减轻", "jiǎnqīng", "meringankan beban"),
                ("减少", "jiǎnshǎo", "mengurangi / berkurang"),
                ("负担", "fùdān", "beban"),
                ("浪费", "làngfèi", "pemborosan"),
            ]
        ),
        make_pinyin_keyboard("u75_s2_p2_q4", "减轻", "jiǎnqīng", "meringankan beban / tekanan", "jianqing"),
        make_sentence_builder(
            "u75_s2_p2_q5", "Apa yang Anda dengar?",
            "Optimalisasi proses produksi membantu mengurangi pemborosan bahan baku.",
            "优化 生产 流程 有助于 减少 材料 浪费",
            "Yōuhuà shēngchǎn liúchéng yǒuzhùyú jiǎnshǎo cáiliào làngfèi",
            "优化生产流程有助于减少材料浪费。",
            is_listening=True
        ),
        make_sentence_choice(
            "u75_s2_p2_q6",
            "Penggunaan transportasi umum membantu mengurangi polusi udara kota.",
            "多 乘 公共 交通 能 有效 减少 空气 污染 。",
            "Duō chéng gōnggòng jiāotōng néng yǒuxiào jiǎnshǎo kōngqì wūrǎn .",
            "每天 早起 跑步 锻炼 能 逐步 提高 身体 素质 。",
            "Měitiān zǎoqǐ pǎobù duànliàn néng zhúbù tígāo shēntǐ sùzhì .",
            "认真 做好 课堂 笔记 能 帮助 巩固 重点 知识 。",
            "Rènzhēn zuòhǎo kètáng bǐjì néng bāngzhù gǒnggù zhòngdiǎn zhīshi .",
            "多乘公共交通能有效减少空气污染。"
        ),
        make_picture_choice(
            "u75_s2_p2_q7", "减少", "jiǎnshǎo", "mengurangi / berkurang", "u75_s2_p2_opt7",
            [
                ("mengurangi / berkurang", "art_pos_down", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ]
        ),
        make_pinyin_keyboard("u75_s2_p2_q8", "减少", "jiǎnshǎo", "mengurangi / berkurang", "jianshao"),
        make_sentence_builder(
            "u75_s2_p2_q9", "Susun kalimat berikut",
            "Berbagi tugas tim dengan adil dapat meringankan tekanan kerja.",
            "合理 分工 可以 减轻 每位 成员 的 工作 压力",
            "Hélǐ fēngōng kěyǐ jiǎnqīng měiwèi chéngyuán de gōngzuò yālì",
            "合理分工可以减轻每位成员的工作压力。"
        ),
        make_match_pairs(
            "u75_s2_p2_q10", "u75_s2_p2_m10",
            [
                ("加入", "jiārù", "bergabung"),
                ("减", "jiǎn", "mengurangi"),
                ("减轻", "jiǎnqīng", "meringankan"),
                ("减少", "jiǎnshǎo", "berkurang"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 75 (降, 降低, 经济, 零下)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u75_s3_p1_q1", "降", "jiàng", "turun / menurunkan", "u75_s3_p1_opt1",
            [
                ("turun / menurunkan", "art_weather_cold", True),
                ("mandi", "art_clean_bath", False),
                ("mantel", "art_cloth_coat", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_sentence_builder(
            "u75_s3_p1_q2", "Susun kalimat berikut",
            "Sejak teknologi matang, harga ponsel pintar turun cukup signifikan.",
            "随着 技术 成熟 手机 价格 降 了 不少",
            "Suízhe jìshù chéngshú shǒujī jiàgé jiàng le bùshǎo",
            "随着技术成熟，手机价格降了不少。"
        ),
        make_match_pairs(
            "u75_s3_p1_q3", "u75_s3_p1_m3",
            [
                ("降", "jiàng", "turun / menurunkan"),
                ("降低", "jiàngdī", "menurunkan biaya / tingkat"),
                ("成本", "chéngběn", "biaya produksi"),
                ("技术", "jìshù", "teknologi"),
            ]
        ),
        make_pinyin_keyboard("u75_s3_p1_q4", "降", "jiàng", "turun / menurunkan", "jiang"),
        make_sentence_builder(
            "u75_s3_p1_q5", "Apa yang Anda dengar?",
            "Penerapan peralatan pintar berhasil menurunkan biaya produksi pabrik.",
            "采用 智能 设备 成功 降低 了 工厂 生产 成本",
            "Cǎiyòng zhìnéng shèbèi chénggōng jiàngdī le gōngchǎng shēngchǎn chéngběn",
            "采用智能设备成功降低了工厂生产成本。",
            is_listening=True
        ),
        make_sentence_choice(
            "u75_s3_p1_q6",
            "Inovasi logistik membantu menurunkan biaya pengiriman lintas wilayah.",
            "现代 物流 大大 降低 了 跨区域 运输 成本 。",
            "Xiàndài wùliú dàdà jiàngdī le kuàqūyù yùnshū chéngběn .",
            "社区 广场 每天 都有 许多 居民 锻炼 身体 。",
            "Shèqū guǎngchǎng měitiān dōuyǒu xǔduō jūmín duànliàn shēntǐ .",
            "学校 书店 门口 贴着 最新 图书 推荐 海报 。",
            "Xuéxiào shūdiàn ménkǒu tiēzhe zuìxīn túshū tuījiàn hǎibào .",
            "现代物流大大降低了跨区域运输成本。"
        ),
        make_picture_choice(
            "u75_s3_p1_q7", "降低", "jiàngdī", "menurunkan biaya", "u75_s3_p1_opt7",
            [
                ("menurunkan biaya", "art_pos_down", True),
                ("kemeja", "art_cloth_shirt", False),
                ("pagi", "art_sun_morning", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_pinyin_keyboard("u75_s3_p1_q8", "降低", "jiàngdī", "menurunkan biaya / tingkat", "jiangdi"),
        make_sentence_builder(
            "u75_s3_p1_q9", "Susun kalimat berikut",
            "Malam ini suhu turun drastis, ingat memakai jaket hangat.",
            "今晚 气温 降 得 很快 出门 记得 多 穿 衣服",
            "Jīnwǎn qìwēn jiàng de hěnkuài chūmén jìde duō chuān yīfu",
            "今晚气温降得很快，出门记得多穿衣服。"
        ),
        make_match_pairs(
            "u75_s3_p1_q10", "u75_s3_p1_m10",
            [
                ("降", "jiàng", "turun"),
                ("降低", "jiàngdī", "menurunkan"),
                ("物流", "wùliú", "logistik"),
                ("设备", "shèbèi", "peralatan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u75_s3_p2_q1", "经济", "jīngjì", "ekonomi", "u75_s3_p2_opt1",
            [
                ("ekonomi", "art_work_office", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u75_s3_p2_q2", "Susun kalimat berikut",
            "Ekonomi digital mendorong pertumbuhan pesat berbagai sektor industri baru.",
            "数字 经济 推动 了 许多 新兴 产业 快速 发展",
            "Shùzì jīngjì tuīdòng le xǔduō xīnxīng chǎnyè kuàisù fāzhǎn",
            "数字经济推动了许多新兴产业快速发展。"
        ),
        make_match_pairs(
            "u75_s3_p2_q3", "u75_s3_p2_m3",
            [
                ("经济", "jīngjì", "ekonomi / ekonomis"),
                ("零下", "língxià", "di bawah nol"),
                ("产业", "chǎnyè", "industri"),
                ("实惠", "shíhuì", "ekonomis / terjangkau"),
            ]
        ),
        make_pinyin_keyboard("u75_s3_p2_q4", "经济", "jīngjì", "ekonomi / ekonomis", "jingji"),
        make_sentence_builder(
            "u75_s3_p2_q5", "Apa yang Anda dengar?",
            "Musim dingin di wilayah utara suhu sering turun hingga minus sepuluh.",
            "北方 冬天 气温 常常 低 到 零下 十度",
            "Běifāng dōngtiān qìwēn chángcháng dī dào língxià shídù",
            "北方冬天气温常常低到零下十度。",
            is_listening=True
        ),
        make_sentence_choice(
            "u75_s3_p2_q6",
            "Naik kereta api menuju kota tetangga sangat ekonomis dan nyaman.",
            "坐 火车 去 邻市 既 经济 又 舒适 方便 。",
            "Zuò huǒchē qù línshì jì jīngjì yòu shūshì fāngbiàn .",
            "去 海边 晒 太阳 既 放松 又 温暖 惬意 。",
            "Qù hǎibiān shài tàiyáng jì fàngsōng yòu wēnnuǎn qièyì .",
            "在 书房 写 书法 既 安静 又 锻炼 耐心 。",
            "Zài shūfáng xiě shūfǎ jì ānjìng yòu duànliàn nàixīn .",
            "坐火车去邻市既经济又舒适方便。"
        ),
        make_picture_choice(
            "u75_s3_p2_q7", "零下", "língxià", "di bawah nol", "u75_s3_p2_opt7",
            [
                ("di bawah nol", "art_weather_snow", True),
                ("telinga", "art_body_ear", False),
                ("hotel", "art_tour_hotel", False),
                ("tidur", "art_action_sleep", False),
            ]
        ),
        make_pinyin_keyboard("u75_s3_p2_q8", "零下", "língxià", "di bawah nol", "lingxia"),
        make_sentence_builder(
            "u75_s3_p2_q9", "Susun kalimat berikut",
            "Makanan beku ini perlu disimpan pada suhu minus delapan belas derajat.",
            "这种 冷冻 食品 需要 在 零下 十八度 保存",
            "Zhèzhǒng lěngdòng shípǐn xūyào zài língxià shíbādù bǎocún",
            "这种冷冻食品需要在零下十八度保存。"
        ),
        make_match_pairs(
            "u75_s3_p2_q10", "u75_s3_p2_m10",
            [
                ("降", "jiàng", "turun"),
                ("降低", "jiàngdī", "menurunkan"),
                ("经济", "jīngjì", "ekonomi"),
                ("零下", "língxià", "di bawah nol"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 75 (内, 全球, 少见, 收入)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u75_s4_p1_q1", "内", "nèi", "di dalam / dalam kurun", "u75_s4_p1_opt1",
            [
                ("di dalam / dalam kurun", "art_pos_in", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u75_s4_p1_q2", "Susun kalimat berikut",
            "Dalam kurun tiga hari kerja pihak bank akan memproses pengajuan Anda.",
            "三个 工作日 内 银行 将 办理 好 您 的 申请",
            "Sānge gōngzuòrì nèi yínháng jiāng bànlǐ hǎo nín de shēnqǐng",
            "三个工作日内，银行将办理好您的申请。"
        ),
        make_match_pairs(
            "u75_s4_p1_q3", "u75_s4_p1_m3",
            [
                ("内", "nèi", "di dalam / dalam kurun"),
                ("全球", "quánqiú", "seluruh dunia / global"),
                ("范围", "fànwéi", "cakupan / jangkauan"),
                ("合作", "hézuò", "kerja sama"),
            ]
        ),
        make_pinyin_keyboard("u75_s4_p1_q4", "内", "nèi", "di dalam / dalam kurun", "nei"),
        make_sentence_builder(
            "u75_s4_p1_q5", "Apa yang Anda dengar?",
            "Merek teknologi inovatif ini memiliki jutaan pengguna di seluruh dunia.",
            "这个 创新 品牌 在 全球 拥有 数百万 用户",
            "Zhège chuàngxīn pǐnpái zài quánqiú yōngyǒu shùbǎiwàn yònghù",
            "这个创新品牌在全球拥有数百万用户。",
            is_listening=True
        ),
        make_sentence_choice(
            "u75_s4_p1_q6",
            "Ekonomi hijau kini menjadi tren penting di seluruh dunia.",
            "绿色 可持续 发展 已 成为 全球 重要 趋势 。",
            "Lǜsè kěchíxù fāzhǎn yǐ chéngwéi quánqiú zhòngyào qūshì .",
            "周末 公园 广场 总是 聚集 许多 快乐 孩子 。",
            "Zhōumò gōngyuán guǎngchǎng zǒngshì jùjí xǔduō kuàilè háizi .",
            "这家 传统 茶馆 每天 接待 来自 各地 游客 。",
            "Zhèjiā chuántǒng cháguǎn měitiān jiēdài láizì gèdì yóukè .",
            "绿色可持续发展已成为全球重要趋势。"
        ),
        make_picture_choice(
            "u75_s4_p1_q7", "全球", "quánqiú", "seluruh dunia / global", "u75_s4_p1_opt7",
            [
                ("seluruh dunia / global", "art_tour_travel", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_pinyin_keyboard("u75_s4_p1_q8", "全球", "quánqiú", "seluruh dunia / global", "quanqiu"),
        make_sentence_builder(
            "u75_s4_p1_q9", "Susun kalimat berikut",
            "Dalam lima tahun terakhir kota ini mengalami kemajuan ekonomi pesat.",
            "过去 五年 内 这座 城市 经济 发展 迅速",
            "Guòqù wǔnián nèi zhèzuò chéngshì jīngjì fāzhǎn xùnsù",
            "过去五年内这座城市经济发展迅速。"
        ),
        make_match_pairs(
            "u75_s4_p1_q10", "u75_s4_p1_m10",
            [
                ("内", "nèi", "di dalam / dalam kurun"),
                ("全球", "quánqiú", "global / seluruh dunia"),
                ("趋势", "qūshì", "tren / kecenderungan"),
                ("用户", "yònghù", "pengguna"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u75_s4_p2_q1", "少见", "shǎojiàn", "langka / jarang ditemui", "u75_s4_p2_opt1",
            [
                ("langka / jarang ditemui", "art_log_question", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u75_s4_p2_q2", "Susun kalimat berikut",
            "Laju pertumbuhan ekonomi secepat ini tergolong jarang ditemui di dunia.",
            "如此 快速 的 经济 增长 速度 十分 少见",
            "Rúcǐ kuàisù de jīngjì zēngzhǎng sùdù shífēn shǎojiàn",
            "如此快速的经济增长速度十分少见。"
        ),
        make_match_pairs(
            "u75_s4_p2_q3", "u75_s4_p2_m3",
            [
                ("少见", "shǎojiàn", "langka / jarang ditemui"),
                ("收入", "shōurù", "pendapatan / pemasukan"),
                ("居民", "jūmín", "penduduk / warga"),
                ("提高", "tígāo", "meningkat"),
            ]
        ),
        make_pinyin_keyboard("u75_s4_p2_q4", "少见", "shǎojiàn", "langka / jarang ditemui", "shaojian"),
        make_sentence_builder(
            "u75_s4_p2_q5", "Apa yang Anda dengar?",
            "Beberapa tahun terakhir pendapatan rata-rata warga meningkat cukup pesat.",
            "近 几年 居民 的 平均 收入 提高 了 不少",
            "Jìn jǐnián jūmín de píngjūn shōurù tígāo le bùshǎo",
            "近几年居民的平均收入提高了不少。",
            is_listening=True
        ),
        make_sentence_choice(
            "u75_s4_p2_q6",
            "Pendapatan utama perusahaan ini berasal dari layanan teknologi perangkat lunak.",
            "这家 公司 的 主要 收入 来自 软件 服务 。",
            "Zhèjiā gōngsī de zhǔyào shōurù láizì ruǎnjiàn fúwù .",
            "那所 学校 的 建筑 风格 融合 传统 艺术 。",
            "Nàsuǒ xuéxiào de jiànzhù fēnggé rónghé chuántǒng yìshù .",
            "这位 作家 的 最新 小说 讲述 青春 故事 。",
            "Zhèwèi zuòjiā de zuìxīn xiǎoshuō jiǎngshù qīngchūn gùshi .",
            "这家公司的主要收入来自软件服务。"
        ),
        make_picture_choice(
            "u75_s4_p2_q7", "收入", "shōurù", "pendapatan / pemasukan", "u75_s4_p2_opt7",
            [
                ("pendapatan / pemasukan", "art_yuan_currency", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_pinyin_keyboard("u75_s4_p2_q8", "收入", "shōurù", "pendapatan / pemasukan", "shouru"),
        make_sentence_builder(
            "u75_s4_p2_q9", "Susun kalimat berikut",
            "Bakat unggul seperti dia sangat jarang ditemui di bidang ini.",
            "像 他 这样 全面 的 专业 人才 十分 少见",
            "Xiàng tā zhèyàng quánmiàn de zhuānyè réncái shífēn shǎojiàn",
            "像他这样全面的专业人才十分少见。"
        ),
        make_match_pairs(
            "u75_s4_p2_q10", "u75_s4_p2_m10",
            [
                ("内", "nèi", "di dalam"),
                ("全球", "quánqiú", "global"),
                ("少见", "shǎojiàn", "langka / jarang"),
                ("收入", "shōurù", "pendapatan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 75 (下降, 增加, 增长, 至少)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u75_s5_p1_q1", "下降", "xiàjiàng", "menurun / turun", "u75_s5_p1_opt1",
            [
                ("menurun / turun", "art_pos_down", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u75_s5_p1_q2", "Susun kalimat berikut",
            "Tahun ini biaya produksi perusahaan menurun sebesar sepuluh persen.",
            "今年 公司 的 运营 成本 下降 了 百分之十",
            "Jīnnián gōngsī de yùnyíng chéngběn xiàjiàng le bǎifēnzhīshí",
            "今年公司的运营成本下降了百分之十。"
        ),
        make_match_pairs(
            "u75_s5_p1_q3", "u75_s5_p1_m3",
            [
                ("下降", "xiàjiàng", "menurun / turun"),
                ("增加", "zēngjiā", "menambah / meningkat"),
                ("就业", "jiùyè", "lapangan kerja"),
                ("比例", "bǐlì", "proporsi / rasio"),
            ]
        ),
        make_pinyin_keyboard("u75_s5_p1_q4", "下降", "xiàjiàng", "menurun / turun", "xiajiang"),
        make_sentence_builder(
            "u75_s5_p1_q5", "Apa yang Anda dengar?",
            "Pembangunan kawasan industri baru menambah banyak lapangan kerja bagi warga.",
            "新 园区 建设 为 当地 增加 了 大量 就业 机会",
            "Xīn yuánqū jiànshè wèi dāngdì zēngjiā le dàliàng jiùyè jīhuì",
            "新园区建设为当地增加了大量就业机会。",
            is_listening=True
        ),
        make_sentence_choice(
            "u75_s5_p1_q6",
            "Dengan bertambahnya pesanan, pabrik perlu menambah tenaga kerja.",
            "随着 订单 不断 增加 ， 工厂 决定 招聘 新 员工 。",
            "Suízhe dìngdān búduàn zēngjiā , gōngchǎng juédìng zhāopìn xīn yuángōng .",
            "随着 春天 悄悄 到来 ， 公园 里面 开满 鲜艳 花朵 。",
            "Suízhe chūntiān qiāoqiāo dàolái , gōngyuán lǐmiàn kāimǎn xiānyàn huāduǒ .",
            "随着 音乐 缓缓 响起 ， 舞台 灯光 变得 十分 绚丽 。",
            "Suízhe yīnyuè huǎnhuǎn xiǎngqǐ , wǔtái dēngguāng biànde shífēn xuànlì .",
            "随着订单不断增加，工厂决定招聘新员工。"
        ),
        make_picture_choice(
            "u75_s5_p1_q7", "增加", "zēngjiā", "menambah / meningkat", "u75_s5_p1_opt7",
            [
                ("menambah / meningkat", "art_pos_up", True),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_pinyin_keyboard("u75_s5_p1_q8", "增加", "zēngjiā", "menambah / meningkat", "zengjia"),
        make_sentence_builder(
            "u75_s5_p1_q9", "Susun kalimat berikut",
            "Karena perubahan musim, harga beberapa produk pertanian sedikit menurun.",
            "由于 季节 变化 部分 农产品 价格 有所 下降",
            "Yóuyú jìjié biànhuà bùfen nóngchǎnpǐn jiàgé yǒusuǒ xiàjiàng",
            "由于季节变化，部分农产品价格有所下降。"
        ),
        make_match_pairs(
            "u75_s5_p1_q10", "u75_s5_p1_m10",
            [
                ("下降", "xiàjiàng", "menurun"),
                ("增加", "zēngjiā", "menambah"),
                ("订单", "dìngdān", "pesanan"),
                ("当地", "dāngdì", "setempat / lokal"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u75_s5_p2_q1", "增长", "zēngzhǎng", "bertumbuh / meningkat", "u75_s5_p2_opt1",
            [
                ("bertumbuh / meningkat", "art_gram_speedometer", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u75_s5_p2_q2", "Susun kalimat berikut",
            "Volume ekspor tahun ini bertumbuh sebesar dua puluh persen dibanding tahun lalu.",
            "今年 出口额 比 去年 增长 了 百分之二十",
            "Jīnnián chūkǒu'é bǐ qùnián zēngzhǎng le bǎifēnzhī'èrshí",
            "今年出口额比去年增长了百分之二十。"
        ),
        make_match_pairs(
            "u75_s5_p2_q3", "u75_s5_p2_m3",
            [
                ("增长", "zēngzhǎng", "bertumbuh / meningkat"),
                ("至少", "zhìshǎo", "setidaknya"),
                ("稳定", "wěndìng", "stabil"),
                ("储蓄", "chǔxù", "tabungan"),
            ]
        ),
        make_pinyin_keyboard("u75_s5_p2_q4", "增长", "zēngzhǎng", "bertumbuh / meningkat", "zengzhang"),
        make_sentence_builder(
            "u75_s5_p2_q5", "Apa yang Anda dengar?",
            "Setiap bulan sebaiknya kita menabung setidaknya dua puluh persen pendapatan.",
            "每个月 我们 至少 应该 存下 百分之二十 收入",
            "Měigèyuè wǒmen zhìshǎo yīnggāi cúnxià bǎifēnzhī'èrshí shōurù",
            "每个月我们至少应该存下百分之二十收入。",
            is_listening=True
        ),
        make_sentence_choice(
            "u75_s5_p2_q6",
            "Untuk menyelesaikan proyek besar ini dibutuhkan waktu setidaknya setengah tahun.",
            "完成 这项 大型 工程 至少 需要 半年 时间 。",
            "Wánchéng zhèxiàng dàxíng gōngchéng zhìshǎo xūyào bànnián shíjiān .",
            "准备 这桌 丰盛 晚餐 大概 需要 两小时 时间 。",
            "Zhǔnbèi zhèzhuō fēngshèng wǎncān dàgài xūyào liǎngxiǎoshí shíjiān .",
            "步行 前往 附近 地铁站 只要 十分钟 时间 。",
            "Bùxíng qiánwǎng fùjìn dìtiězhàn zhǐyào shífēnzhōng shíjiān .",
            "完成这项大型工程至少需要半年时间。"
        ),
        make_picture_choice(
            "u75_s5_p2_q7", "至少", "zhìshǎo", "setidaknya", "u75_s5_p2_opt7",
            [
                ("setidaknya", "art_gram_compare_scale", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("hari ini", "art_cal_today", False),
                ("mobil", "art_trans_car", False),
            ]
        ),
        make_pinyin_keyboard("u75_s5_p2_q8", "至少", "zhìshǎo", "setidaknya / paling sedikit", "zhishao"),
        make_sentence_builder(
            "u75_s5_p2_q9", "Susun kalimat berikut",
            "Ekonomi negara kita mempertahankan tren pertumbuhan yang sehat dan stabil.",
            "经济 保持 着 健康 稳定 的 增长 势头",
            "Jīngjì bǎochí zhe jiànkāng wěndìng de zēngzhǎng shìtóu",
            "经济保持着健康稳定的增长势头。"
        ),
        make_match_pairs(
            "u75_s5_p2_q10", "u75_s5_p2_m10",
            [
                ("下降", "xiàjiàng", "menurun"),
                ("增加", "zēngjiā", "menambah"),
                ("增长", "zēngzhǎng", "bertumbuh"),
                ("至少", "zhìshǎo", "setidaknya"),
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
// BAB 75: Investasi, Pendapatan & Pembangunan Ekonomi - STAGE {stage_num}
// =========================================================================

val bab75Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab75Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab75Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
