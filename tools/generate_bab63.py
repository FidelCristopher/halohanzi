#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 63 Kotlin Data Files (Stage 1 to Stage 5)
BAB 63: Membaca, Menulis & Literasi Bahasa (阅读写作、文字表达与语言)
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
# STAGE 1: Fondasi Kosakata Inti Bab 63 (词语, 翻译, 父母, 回信)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u63_s1_p1_q1", "词语", "cíyǔ", "kata dan frasa", "u63_s1_p1_opt1",
            [
                ("kata dan frasa", "art_edu_book_chinese", True),
                ("hujan", "art_weather_rain", False),
                ("kereta", "art_trans_train", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u63_s1_p1_q2", "Susun kalimat berikut",
            "Guru menjelaskan makna beberapa kata baru di kelas.",
            "老师 在 课堂 上 解释 几个 新 词语",
            "Lǎoshī zài kètáng shang jiěshì jǐge xīn cíyǔ",
            "老师在课堂上解释几个新词语。"
        ),
        make_match_pairs(
            "u63_s1_p1_q3", "u63_s1_p1_m3",
            [
                ("词语", "cíyǔ", "kata / frasa"),
                ("翻译", "fānyì", "menerjemahkan"),
                ("课堂", "kètáng", "ruang kelas"),
                ("解释", "jiěshì", "menjelaskan"),
            ]
        ),
        make_pinyin_keyboard("u63_s1_p1_q4", "词语", "cíyǔ", "kata / frasa", "ciyu"),
        make_sentence_builder(
            "u63_s1_p1_q5", "Apa yang Anda dengar?",
            "Dia menerjemahkan novel ini ke dalam bahasa Mandarin.",
            "她 把 这本 小说 翻译 成 了 中文",
            "Tā bǎ zhèběn xiǎoshuō fānyì chéng le Zhōngwén",
            "她把这本小说翻译成了中文。",
            is_listening=True
        ),
        make_sentence_choice(
            "u63_s1_p1_q6",
            "Bisakah kamu membantuku menerjemahkan kalimat ini?",
            "你 能 帮 我 翻译 这句 话 吗 ？",
            "Nǐ néng bāng wǒ fānyì zhèjù huà ma ?",
            "你 能 帮 我 购买 这件 衣服 吗 ？",
            "Nǐ néng bāng wǒ gòumǎi zhèjiàn yīfu ma ?",
            "你 能 帮 我 修理 这台 电脑 吗 ？",
            "Nǐ néng bāng wǒ xiūlǐ zhètái diànnǎo ma ?",
            "你能帮我翻译这句话吗？"
        ),
        make_picture_choice(
            "u63_s1_p1_q7", "翻译", "fānyì", "menerjemahkan", "u63_s1_p1_opt7",
            [
                ("menerjemahkan", "art_edu_study", True),
                ("sepatu", "art_cloth_shoes", False),
                ("kue", "art_food_cake", False),
                ("mobil", "art_trans_car", False),
            ]
        ),
        make_pinyin_keyboard("u63_s1_p1_q8", "翻译", "fānyì", "menerjemahkan / terjemahan", "fanyi"),
        make_sentence_builder(
            "u63_s1_p1_q9", "Susun kalimat berikut",
            "Kita harus memahami pemakaian akurat kata ini.",
            "我们 要 掌握 这个 词语 的 准确 用法",
            "Wǒmen yào zhǎngwò zhège cíyǔ de zhǔnquè yòngfǎ",
            "我们要掌握这个词语的准确用法。"
        ),
        make_match_pairs(
            "u63_s1_p1_q10", "u63_s1_p1_m10",
            [
                ("词语", "cíyǔ", "kata / frasa"),
                ("翻译", "fānyì", "terjemahan"),
                ("小说", "xiǎoshuō", "novel"),
                ("用法", "yòngfǎ", "cara pemakaian"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u63_s1_p2_q1", "父母", "fùmǔ", "orang tua", "u63_s1_p2_opt1",
            [
                ("orang tua", "art_rel_couple", True),
                ("dokter", "art_person_dokter", False),
                ("kantor", "art_work_office", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_sentence_builder(
            "u63_s1_p2_q2", "Susun kalimat berikut",
            "Setiap akhir pekan saya menelepon orang tua di kampung.",
            "每个 周末 我 都 给 老家 的 父母 打电话",
            "Měige zhōumò wǒ dōu gěi lǎojiā de fùmǔ dǎdiànhuà",
            "每个周末我都给老家的父母打电话。"
        ),
        make_match_pairs(
            "u63_s1_p2_q3", "u63_s1_p2_m3",
            [
                ("父母", "fùmǔ", "orang tua"),
                ("回信", "huíxìn", "membalas surat"),
                ("老家", "lǎojiā", "kampung halaman"),
                ("关心", "guānxīn", "peduli / perhatian"),
            ]
        ),
        make_pinyin_keyboard("u63_s1_p2_q4", "父母", "fùmǔ", "orang tua", "fumu"),
        make_sentence_builder(
            "u63_s1_p2_q5", "Apa yang Anda dengar?",
            "Setelah menerima surat sahabat dia segera menulis balasan.",
            "收到 好友 的 来信 后 他 马上 写 回信",
            "Shōudào hǎoyǒu de láixìn hòu tā mǎshàng xiě huíxìn",
            "收到好友的来信后他马上写回信。",
            is_listening=True
        ),
        make_sentence_choice(
            "u63_s1_p2_q6",
            "Saya sangat menantikan surat balasan dari orang tua.",
            "我 非常 期待 收到 父母 的 回信 。",
            "Wǒ fēicháng qīdài shōudào fùmǔ de huíxìn .",
            "我 非常 期待 参观 朋友 的 卧室 。",
            "Wǒ fēicháng qīdài cānguān péngyou de wòshì .",
            "我 非常 期待 品尝 餐厅 的 面条 。",
            "Wǒ fēicháng qīdài pǐncháng cāntīng de miàntiáo .",
            "我非常期待收到父母的回信。"
        ),
        make_picture_choice(
            "u63_s1_p2_q7", "回信", "huíxìn", "membalas surat", "u63_s1_p2_opt7",
            [
                ("membalas surat", "art_edu_pen_pencil", True),
                ("tidur", "art_action_sleep", False),
                ("hujan", "art_weather_rain", False),
                ("payung", "art_cloth_umbrella", False),
            ]
        ),
        make_pinyin_keyboard("u63_s1_p2_q8", "回信", "huíxìn", "membalas surat / balasan", "huixin"),
        make_sentence_builder(
            "u63_s1_p2_q9", "Susun kalimat berikut",
            "Orang tua selalu mendukung impian belajar saya.",
            "父母 一直 非常 支持 我 的 学习 梦想",
            "Fùmǔ yìzhí fēicháng zhīchí wǒ de xuéxí mèngxiǎng",
            "父母一直非常支持我的学习梦想。"
        ),
        make_match_pairs(
            "u63_s1_p2_q10", "u63_s1_p2_m10",
            [
                ("词语", "cíyǔ", "kata / frasa"),
                ("翻译", "fānyì", "menerjemahkan"),
                ("父母", "fùmǔ", "orang tua"),
                ("回信", "huíxìn", "surat balasan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 63 (口语, 两, 内容, 日记)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u63_s2_p1_q1", "口语", "kǒuyǔ", "bahasa lisan", "u63_s2_p1_opt1",
            [
                ("bahasa lisan", "art_body_mouth", True),
                ("kaki", "art_sport_running", False),
                ("hotel", "art_tour_hotel", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_sentence_builder(
            "u63_s2_p1_q2", "Susun kalimat berikut",
            "Sering mengobrol dengan teman dapat meningkatkan bahasa lisan.",
            "经常 跟 朋友 聊天 能 提高 汉语 口语",
            "Jīngcháng gēn péngyou liáotiān néng tígāo Hànyǔ kǒuyǔ",
            "经常跟朋友聊天能提高汉语口语。"
        ),
        make_match_pairs(
            "u63_s2_p1_q3", "u63_s2_p1_m3",
            [
                ("口语", "kǒuyǔ", "bahasa lisan"),
                ("两", "liǎng", "satuan 50 gram (tael)"),
                ("聊天", "liáotiān", "mengobrol"),
                ("提高", "tígāo", "meningkatkan"),
            ]
        ),
        make_pinyin_keyboard("u63_s2_p1_q4", "口语", "kǒuyǔ", "bahasa lisan", "kouyu"),
        make_sentence_builder(
            "u63_s2_p1_q5", "Apa yang Anda dengar?",
            "Saya memesan dua tael pangsit di kedai kecil.",
            "我 在 小饭馆 点 了 二 两 饺子",
            "Wǒ zài xiǎofànguǎn diǎn le èr liǎng jiǎozi",
            "我在小饭馆点了二两饺子。",
            is_listening=True
        ),
        make_sentence_choice(
            "u63_s2_p1_q6",
            "Ayah membeli tiga tael daun teh hijau wangi.",
            "爸爸 买 了 三 两 清香 的 绿茶 。",
            "Bàba mǎi le sān liǎng qīngxiāng de lǜchá .",
            "爸爸 写 了 三 篇 精彩 的 日记 。",
            "Bàba xiě le sān piān jīngcǎi de rìjì .",
            "爸爸 看 了 三 场 热烈 的 比赛 。",
            "Bàba kàn le sān chǎng rèliè de bǐsài .",
            "爸爸买了三两清香的绿茶。"
        ),
        make_picture_choice(
            "u63_s2_p1_q7", "两", "liǎng", "satuan 50 gram", "u63_s2_p1_opt7",
            [
                ("satuan 50 gram", "art_food_tea", True),
                ("sekolah", "art_edu_school", False),
                ("kakek", "art_fam_grandfather", False),
                ("rok", "art_cloth_skirt", False),
            ]
        ),
        make_pinyin_keyboard("u63_s2_p1_q8", "两", "liǎng", "satuan 50 gram (tael)", "liang"),
        make_sentence_builder(
            "u63_s2_p1_q9", "Susun kalimat berikut",
            "Pelafalan bahasa lisannya sangat baku dan jelas.",
            "她 的 汉语 口语 发音 非常 标准 清楚",
            "Tā de Hànyǔ kǒuyǔ fāyīn fēicháng biāozhǔn qīngchu",
            "她的汉语口语发音非常标准清楚。"
        ),
        make_match_pairs(
            "u63_s2_p1_q10", "u63_s2_p1_m10",
            [
                ("口语", "kǒuyǔ", "bahasa lisan"),
                ("两", "liǎng", "satuan 50 gram"),
                ("标准", "biāozhǔn", "baku / standar"),
                ("绿茶", "lǜchá", "teh hijau"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u63_s2_p2_q1", "内容", "nèiróng", "isi / substansi", "u63_s2_p2_opt1",
            [
                ("isi / substansi", "art_edu_book_chinese", True),
                ("makan", "art_action_eat", False),
                ("cerah", "art_weather_sunny", False),
                ("tas", "art_cloth_bag", False),
            ]
        ),
        make_sentence_builder(
            "u63_s2_p2_q2", "Susun kalimat berikut",
            "Isi buku cerita ini sungguh menarik dan bermanfaat.",
            "这本 故事书 的 内容 既 有趣 又 实用",
            "Zhèběn gùshishū de nèiróng jì yǒuqù yòu shíyòng",
            "这本故事书的内容既有趣又实用。"
        ),
        make_match_pairs(
            "u63_s2_p2_q3", "u63_s2_p2_m3",
            [
                ("内容", "nèiróng", "isi / substansi"),
                ("日记", "rìjì", "buku harian"),
                ("有趣", "yǒuqù", "menarik"),
                ("记录", "jìlù", "mencatat"),
            ]
        ),
        make_pinyin_keyboard("u63_s2_p2_q4", "内容", "nèiróng", "isi / substansi", "neirong"),
        make_sentence_builder(
            "u63_s2_p2_q5", "Apa yang Anda dengar?",
            "Setiap malam sebelum tidur saya menulis buku harian Mandarin.",
            "每天 晚上 睡前 我 坚持 用 中文 写 日记",
            "Měitiān wǎnshang shuìqián wǒ jiānchí yòng Zhōngwén xiě rìjì",
            "每天晚上睡前我坚持用中文写日记。",
            is_listening=True
        ),
        make_sentence_choice(
            "u63_s2_p2_q6",
            "Buku harian mencatat banyak kenangan indah masa sekolah.",
            "日记 里 记录 了 许多 美好 的 校园 回忆 。",
            "Rìjì li jìlù le xǔduō měihǎo de xiàoyuán huíyì .",
            "公园 里 盛开 了 许多 漂亮 的 春天 花朵 。",
            "Gōngyuán li shèngkāi le xǔduō piàoliang de chūntiān huāduǒ .",
            "厨房 里 准备 了 许多 新鲜 的 晚餐 食材 。",
            "Chúfáng li zhǔnbèi le xǔduō xīnxiān de wǎncān shícái .",
            "日记里记录了许多美好的校园回忆。"
        ),
        make_picture_choice(
            "u63_s2_p2_q7", "日记", "rìjì", "buku harian", "u63_s2_p2_opt7",
            [
                ("buku harian", "art_edu_notebook", True),
                ("nasi", "art_food_rice", False),
                ("sepak bola", "art_sport_soccer", False),
                ("dingin", "art_weather_cold", False),
            ]
        ),
        make_pinyin_keyboard("u63_s2_p2_q8", "日记", "rìjì", "buku harian", "riji"),
        make_sentence_builder(
            "u63_s2_p2_q9", "Susun kalimat berikut",
            "Harap baca baik-baik seluruh isi pengumuman ini.",
            "请 大家 仔细 阅读 这份 通知 的 内容",
            "Qǐng dàjiā zǐxì yuèdú zhèfèn tōngzhī de nèiróng",
            "请大家仔细阅读这份通知的内容。"
        ),
        make_match_pairs(
            "u63_s2_p2_q10", "u63_s2_p2_m10",
            [
                ("口语", "kǒuyǔ", "bahasa lisan"),
                ("两", "liǎng", "satuan 50 gram"),
                ("内容", "nèiróng", "isi / substansi"),
                ("日记", "rìjì", "buku harian"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 63 (日期, 日子, 填写, 网页)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u63_s3_p1_q1", "日期", "rìqī", "tanggal", "u63_s3_p1_opt1",
            [
                ("tanggal", "art_calendar_clock", True),
                ("kamar", "art_fam_room", False),
                ("roti", "art_food_bread", False),
                ("kemeja", "art_cloth_shirt", False),
            ]
        ),
        make_sentence_builder(
            "u63_s3_p1_q2", "Susun kalimat berikut",
            "Harap periksa tanggal produksi pada kemasan makanan.",
            "买 食品 时 请 看清 包装 上 的 生产 日期",
            "Mǎi shípǐn shí qǐng kànqīng bāozhuāng shang de shēngchǎn rìqī",
            "买食品时请看清包装上的生产日期。"
        ),
        make_match_pairs(
            "u63_s3_p1_q3", "u63_s3_p1_m3",
            [
                ("日期", "rìqī", "tanggal"),
                ("日子", "rìzi", "hari / kehidupan"),
                ("包装", "bāozhuāng", "kemasan"),
                ("难忘", "nánwàng", "tak terlupakan"),
            ]
        ),
        make_pinyin_keyboard("u63_s3_p1_q4", "日期", "rìqī", "tanggal", "riqi"),
        make_sentence_builder(
            "u63_s3_p1_q5", "Apa yang Anda dengar?",
            "Hari-hari belajar bersama teman sekelas sungguh tak terlupakan.",
            "跟 同学们 一起 学习 的 日子 十分 难忘",
            "Gēn tóngxuémen yìqǐ xuéxí de rìzi shífēn nánwàng",
            "跟同学们一起学习的日子十分难忘。",
            is_listening=True
        ),
        make_sentence_choice(
            "u63_s3_p1_q6",
            "Tanggal ujian sudah ditetapkan pada hari Sabtu depan.",
            "考试 的 日期 已经 定 在 下 周六 了 。",
            "Kǎoshì de rìqī yǐjīng dìng zài xià zhōuliù le .",
            "旅行 的 机票 已经 买 好 去 北京 了 。",
            "Lǚxíng de jīpiào yǐjīng mǎi hǎo qù Běijīng le .",
            "宿舍 的 房间 已经 打扫 得 干净 了 。",
            "Sùshè de fángjiān yǐjīng dǎsǎo de gānjìng le .",
            "考试的日期已经定在下周六了。"
        ),
        make_picture_choice(
            "u63_s3_p1_q7", "日子", "rìzi", "hari / kehidupan", "u63_s3_p1_opt7",
            [
                ("hari / kehidupan", "art_cal_week_cycle", True),
                ("melukis", "art_hobby_painting", False),
                ("mantel", "art_cloth_coat", False),
                ("air", "art_food_water", False),
            ]
        ),
        make_pinyin_keyboard("u63_s3_p1_q8", "日子", "rìzi", "hari / kehidupan", "rizi"),
        make_sentence_builder(
            "u63_s3_p1_q9", "Susun kalimat berikut",
            "Kehidupan keluarga mereka semakin hari semakin sejahtera.",
            "他们 一家 的 日子 过得 越来越 红火",
            "Tāmen yìjiā de rìzi guòde yuèláiyuè hónghuo",
            "他们一家的日子过得越来越红火。"
        ),
        make_match_pairs(
            "u63_s3_p1_q10", "u63_s3_p1_m10",
            [
                ("日期", "rìqī", "tanggal"),
                ("日子", "rìzi", "hari / kehidupan"),
                ("周六", "zhōuliù", "hari Sabtu"),
                ("一起", "yìqǐ", "bersama-sama"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u63_s3_p2_q1", "填写", "tiánxiě", "mengisi formulir", "u63_s3_p2_opt1",
            [
                ("mengisi formulir", "art_edu_exam_test", True),
                ("mandi", "art_clean_bath", False),
                ("panas", "art_weather_hot", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u63_s3_p2_q2", "Susun kalimat berikut",
            "Harap isi nama lengkap dan nomor telepon dengan jelas.",
            "请 认真 填写 姓名 和 联系 电话",
            "Qǐng rènzhēn tiánxiě xìngmíng hé liánxì diànhuà",
            "请认真填写姓名和联系电话。"
        ),
        make_match_pairs(
            "u63_s3_p2_q3", "u63_s3_p2_m3",
            [
                ("填写", "tiánxiě", "mengisi formulir"),
                ("网页", "wǎngyè", "halaman web"),
                ("姓名", "xìngmíng", "nama lengkap"),
                ("资料", "zīliào", "data / bahan"),
            ]
        ),
        make_pinyin_keyboard("u63_s3_p2_q4", "填写", "tiánxiě", "mengisi formulir", "tianxie"),
        make_sentence_builder(
            "u63_s3_p2_q5", "Apa yang Anda dengar?",
            "Dia membuka halaman web universitas untuk mencari informasi pendaftaran.",
            "她 打开 大学 网页 查找 报名 资料",
            "Tā dǎkāi dàxué wǎngyè cházhǎo bàomíng zīliào",
            "她打开大学网页查找报名资料。",
            is_listening=True
        ),
        make_sentence_choice(
            "u63_s3_p2_q6",
            "Desain halaman web belajar Mandarin ini sangat rapi.",
            "这个 汉语 学习 网页 的 设计 非常 清晰 。",
            "Zhège Hànyǔ xuéxí wǎngyè de shèjì fēicháng qīngxī .",
            "这家 传统 饭馆 的 菜品 非常 丰富 。",
            "Zhèjiā chuántǒng fànguǎn de càipǐn fēicháng fēngfù .",
            "那座 历史 公园 的 风景 非常 迷人 。",
            "Nàzuò lìshǐ gōngyuán de fēngjǐng fēicháng mírén .",
            "这个汉语学习网页的设计非常清晰。"
        ),
        make_picture_choice(
            "u63_s3_p2_q7", "网页", "wǎngyè", "halaman web", "u63_s3_p2_opt7",
            [
                ("halaman web", "art_work_office", True),
                ("nenek", "art_fam_grandmother", False),
                ("tiket pesawat", "art_tour_flight_ticket", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_pinyin_keyboard("u63_s3_p2_q8", "网页", "wǎngyè", "halaman web", "wangye"),
        make_sentence_builder(
            "u63_s3_p2_q9", "Susun kalimat berikut",
            "Setelah selesai mengisi formulir pendaftaran silakan serahkan ke guru.",
            "填写 完 报名表 后 请 交给 老师",
            "Tiánxiě wán bàomíngbiǎo hòu qǐng jiāogěi lǎoshī",
            "填写完报名表后请交给老师。"
        ),
        make_match_pairs(
            "u63_s3_p2_q10", "u63_s3_p2_m10",
            [
                ("日期", "rìqī", "tanggal"),
                ("日子", "rìzi", "hari / kehidupan"),
                ("填写", "tiánxiě", "mengisi formulir"),
                ("网页", "wǎngyè", "halaman web"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 63 (文章, 文字, 语法, 阅读)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u63_s4_p1_q1", "文章", "wénzhāng", "artikel / esai", "u63_s4_p1_opt1",
            [
                ("artikel / esai", "art_edu_notebook", True),
                ("telinga", "art_body_ear", False),
                ("tetangga", "art_rel_neighbor", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_sentence_builder(
            "u63_s4_p1_q2", "Susun kalimat berikut",
            "Struktur artikel ini jelas dan gagasan utamanya menonjol.",
            "这篇 文章 结构 清楚 观点 十分 明确",
            "Zhèpiān wénzhāng jiégòu qīngchu guāndiǎn shífēn míngquè",
            "这篇文章结构清楚，观点十分明确。"
        ),
        make_match_pairs(
            "u63_s4_p1_q3", "u63_s4_p1_m3",
            [
                ("文章", "wénzhāng", "artikel / esai"),
                ("文字", "wénzì", "aksara / tulisan"),
                ("结构", "jiégòu", "struktur"),
                ("历史", "lìshǐ", "sejarah"),
            ]
        ),
        make_pinyin_keyboard("u63_s4_p1_q4", "文章", "wénzhāng", "artikel / esai", "wenzhang"),
        make_sentence_builder(
            "u63_s4_p1_q5", "Apa yang Anda dengar?",
            "Aksara Tionghoa adalah salah satu tulisan tertua di dunia.",
            "汉字 是 世界上 最 古老 的 文字 之一",
            "Hànzì shì shìjièshang zuì gǔlǎo de wénzì zhīyī",
            "汉字是世界上最古老的文字之一。",
            is_listening=True
        ),
        make_sentence_choice(
            "u63_s4_p1_q6",
            "Tolong sunting kembali paragraf kedua dari artikel ini.",
            "请 把 这篇 文章 的 第二段 再 修改 一下 。",
            "Qǐng bǎ zhèpiān wénzhāng de dì-èrduàn zài xiūgǎi yíxià .",
            "请 把 这套 房间 的 窗户 再 擦拭 一下 。",
            "Qǐng bǎ zhètào fángjiān de chuānghu zài cāshì yíxià .",
            "请 把 这碗 汤面 的 味道 再 品尝 一下 。",
            "Qǐng bǎ zhèwǎn tāngmiàn de wèidào zài pǐncháng yíxià .",
            "请把这篇文章的第二段再修改一下。"
        ),
        make_picture_choice(
            "u63_s4_p1_q7", "文字", "wénzì", "aksara / tulisan", "u63_s4_p1_opt7",
            [
                ("aksara / tulisan", "art_edu_book_chinese", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
            ]
        ),
        make_pinyin_keyboard("u63_s4_p1_q8", "文字", "wénzì", "aksara / tulisan", "wenzi"),
        make_sentence_builder(
            "u63_s4_p1_q9", "Susun kalimat berikut",
            "Tulisan yang indah dapat menyentuh hati pembaca.",
            "优美 的 文字 往往 能 打动 读者 的 心",
            "Yōuměi de wénzì wǎngwǎng néng dǎdòng dúzhě de xīn",
            "优美的文字往往能打动读者的心。"
        ),
        make_match_pairs(
            "u63_s4_p1_q10", "u63_s4_p1_m10",
            [
                ("文章", "wénzhāng", "artikel / esai"),
                ("文字", "wénzì", "aksara / tulisan"),
                ("修改", "xiūgǎi", "menyunting"),
                ("优美", "yōuměi", "indah / elegan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u63_s4_p2_q1", "语法", "yǔfǎ", "tata bahasa", "u63_s4_p2_opt1",
            [
                ("tata bahasa", "art_edu_classroom", True),
                ("paman", "art_rel_uncle", False),
                ("mie", "art_food_noodles", False),
                ("rumah", "art_fam_home", False),
            ]
        ),
        make_sentence_builder(
            "u63_s4_p2_q2", "Susun kalimat berikut",
            "Belajar tata bahasa dengan baik membantu menulis kalimat tepat.",
            "学好 语法 有助于 我们 写出 准确 的 句子",
            "Xuéhǎo yǔfǎ yǒuzhùyú wǒmen xiěchū zhǔnquè de jùzi",
            "学好语法有助于我们写出准确的句子。"
        ),
        make_match_pairs(
            "u63_s4_p2_q3", "u63_s4_p2_m3",
            [
                ("语法", "yǔfǎ", "tata bahasa"),
                ("阅读", "yuèdú", "membaca"),
                ("句子", "jùzi", "kalimat"),
                ("习惯", "xíguàn", "kebiasaan"),
            ]
        ),
        make_pinyin_keyboard("u63_s4_p2_q4", "语法", "yǔfǎ", "tata bahasa", "yufa"),
        make_sentence_builder(
            "u63_s4_p2_q5", "Apa yang Anda dengar?",
            "Membiasakan membaca setiap hari dapat memperluas wawasan.",
            "养成 每天 阅读 的 好 习惯 能 开阔 眼界",
            "Yǎngchéng měitiān yuèdú de hǎo xíguàn néng kāikuò yǎnjiè",
            "养成每天阅读的好习惯能开阔眼界。",
            is_listening=True
        ),
        make_sentence_choice(
            "u63_s4_p2_q6",
            "Kecepatan membaca bahasa Mandarinnya meningkat sangat pesat.",
            "她 的 中文 阅读 速度 提高 得 非常 快 。",
            "Tā de Zhōngwén yuèdú sùdù tígāo de fēicháng kuài .",
            "她 的 早晨 跑步 距离 延长 得 非常 多 。",
            "Tā de zǎochen pǎobù jùlí yáncháng de fēicháng duō .",
            "她 的 厨房 做菜 技术 进步 得 非常 大 。",
            "Tā de chúfáng zuòcài jìshù jìnbù de fēicháng dà .",
            "她的中文阅读速度提高得非常快。"
        ),
        make_picture_choice(
            "u63_s4_p2_q7", "阅读", "yuèdú", "membaca", "u63_s4_p2_opt7",
            [
                ("membaca", "art_edu_study", True),
                ("bibi", "art_rel_aunt", False),
                ("jam", "art_time_clock", False),
                ("sehat", "art_med_healthy", False),
            ]
        ),
        make_pinyin_keyboard("u63_s4_p2_q8", "阅读", "yuèdú", "membaca", "yuedu"),
        make_sentence_builder(
            "u63_s4_p2_q9", "Susun kalimat berikut",
            "Poin tata bahasa ini sering muncul dalam ujian.",
            "这个 语法 重点 经常 在 考试 中 出现",
            "Zhège yǔfǎ zhòngdiǎn jīngcháng zài kǎoshì zhōng chūxiàn",
            "这个语法重点经常在考试中出现。"
        ),
        make_match_pairs(
            "u63_s4_p2_q10", "u63_s4_p2_m10",
            [
                ("文章", "wénzhāng", "artikel / esai"),
                ("文字", "wénzì", "aksara / tulisan"),
                ("语法", "yǔfǎ", "tata bahasa"),
                ("阅读", "yuèdú", "membaca"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 63 (者, 作家, 作文, 作者)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u63_s5_p1_q1", "者", "zhě", "pelaku / orang yang", "u63_s5_p1_opt1",
            [
                ("pelaku / orang yang", "art_person_murid", True),
                ("bunga", "art_nature_flower", False),
                ("mobil", "art_trans_car", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u63_s5_p1_q2", "Susun kalimat berikut",
            "Banyak pembaca menyukai gaya penulisan buku baru ini.",
            "许多 读者 都 非常 喜欢 这本 新书 的 风格",
            "Xǔduō dúzhě dōu fēicháng xǐhuan zhèběn xīnshū de fēnggé",
            "许多读者都非常喜欢这本新书的风格。"
        ),
        make_match_pairs(
            "u63_s5_p1_q3", "u63_s5_p1_m3",
            [
                ("者", "zhě", "akhiran pelaku / orang"),
                ("作家", "zuòjiā", "sastrawan / penulis"),
                ("读者", "dúzhě", "pembaca"),
                ("作品", "zuòpǐn", "karya tulis"),
            ]
        ),
        make_pinyin_keyboard("u63_s5_p1_q4", "者", "zhě", "akhiran pelaku / orang", "zhe"),
        make_sentence_builder(
            "u63_s5_p1_q5", "Apa yang Anda dengar?",
            "Sastrawan terkenal itu menerbitkan sebuah novel sejarah baru.",
            "那位 著名 作家 出版 了 一部 新 历史 小说",
            "Nàwèi zhùmíng zuòjiā chūbǎn le yíbù xīn lìshǐ xiǎoshuō",
            "那位著名作家出版了一部新历史小说。",
            is_listening=True
        ),
        make_sentence_choice(
            "u63_s5_p1_q6",
            "Sejak kecil cita-citanya adalah menjadi penulis ulung.",
            "他 从小 的 梦想 就是 成为 一名 优秀 作家 。",
            "Tā cóngxiǎo de mèngxiǎng jiùshì chéngwéi yìmíng yōuxiù zuòjiā .",
            "他 从小 的 习惯 就是 每天 早起 锻炼 身体 。",
            "Tā cóngxiǎo de xíguàn jiùshì měitiān zǎoqǐ duànliàn shēntǐ .",
            "他 从小 的 爱好 就是 周末 收集 历史 邮票 。",
            "Tā cóngxiǎo de àihào jiùshì zhōumò shōují lìshǐ yóupiào .",
            "他从小的梦想就是成为一名优秀作家。"
        ),
        make_picture_choice(
            "u63_s5_p1_q7", "作家", "zuòjiā", "sastrawan / penulis", "u63_s5_p1_opt7",
            [
                ("sastrawan / penulis", "art_work_gentleman", True),
                ("anak perempuan", "art_child_girl", False),
                ("kereta", "art_trans_train", False),
                ("piala", "art_trophy_celebration", False),
            ]
        ),
        make_pinyin_keyboard("u63_s5_p1_q8", "作家", "zuòjiā", "sastrawan / penulis", "zuojia"),
        make_sentence_builder(
            "u63_s5_p1_q9", "Susun kalimat berikut",
            "Setiap sukarelawan bekerja dengan penuh semangat dan tulus.",
            "每位 志愿者 都 满怀 热情 地 帮助 大家",
            "Měiwèi zhìyuànzhě dōu mǎnhuái rèqíng de bāngzhù dàjiā",
            "每位志愿者都满怀热情地帮助大家。"
        ),
        make_match_pairs(
            "u63_s5_p1_q10", "u63_s5_p1_m10",
            [
                ("者", "zhě", "pelaku / orang"),
                ("作家", "zuòjiā", "sastrawan / penulis"),
                ("出版", "chūbǎn", "menerbitkan"),
                ("志愿者", "zhìyuànzhě", "sukarelawan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u63_s5_p2_q1", "作文", "zuòwén", "karangan / menulis esai", "u63_s5_p2_opt1",
            [
                ("karangan / menulis esai", "art_edu_pen_pencil", True),
                ("anak laki-laki", "art_child_boy", False),
                ("hujan", "art_weather_rain", False),
                ("roti", "art_food_bread", False),
            ]
        ),
        make_sentence_builder(
            "u63_s5_p2_q2", "Susun kalimat berikut",
            "Karangan Mandarinnya mendapat pujian hangat dari guru.",
            "她 写 的 中文 作文 得到 了 老师 表扬",
            "Tā xiě de Zhōngwén zuòwén dédào le lǎoshī biǎoyáng",
            "她写的中文作文得到了老师表扬。"
        ),
        make_match_pairs(
            "u63_s5_p2_q3", "u63_s5_p2_m3",
            [
                ("作文", "zuòwén", "karangan / esai"),
                ("作者", "zuòzhě", "pengarang / penulis"),
                ("表扬", "biǎoyáng", "pujian / memuji"),
                ("签名", "qiānmíng", "tanda tangan"),
            ]
        ),
        make_pinyin_keyboard("u63_s5_p2_q4", "作文", "zuòwén", "karangan / menulis esai", "zuowen"),
        make_sentence_builder(
            "u63_s5_p2_q5", "Apa yang Anda dengar?",
            "Di sampul buku tertulis jelas nama pengarang buku ini.",
            "书 的 封面 上 清楚 地 写着 作者 姓名",
            "Shū de fēngmiàn shang qīngchu de xiězhe zuòzhě xìngmíng",
            "书的封面上清楚地写着作者姓名。",
            is_listening=True
        ),
        make_sentence_choice(
            "u63_s5_p2_q6",
            "Pengarang artikel ini menyampaikan pandangan yang sangat mendalam.",
            "这篇 文章 的 作者 表达 了 深刻 的 看法 。",
            "Zhèpiān wénzhāng de zuòzhě biǎodá le shēnkè de kànfǎ .",
            "那所 学校 的 校长 宣布 了 重要 的 决定 。",
            "Nàsuǒ xuéxiào de xiàozhǎng xuānbù le zhòngyào de juédìng .",
            "这位 餐厅 的 厨师 推出 了 新鲜 的 菜品 。",
            "Zhèwèi cāntīng de chúshī tuīchū le xīnxiān de càipǐn .",
            "这篇文章的作者表达了深刻的看法。"
        ),
        make_picture_choice(
            "u63_s5_p2_q7", "作者", "zuòzhě", "pengarang / penulis", "u63_s5_p2_opt7",
            [
                ("pengarang / penulis", "art_person_guru", True),
                ("wajah", "art_body_face", False),
                ("dua teman", "art_two_friends", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_pinyin_keyboard("u63_s5_p2_q8", "作者", "zuòzhě", "pengarang / penulis", "zuozhe"),
        make_sentence_builder(
            "u63_s5_p2_q9", "Susun kalimat berikut",
            "Ujian minggu ini mengharuskan menulis satu karangan pendek.",
            "本周 的 考试 要求 写 一篇 中文 作文",
            "Běnzhōu de kǎoshì yāoqiú xiě yìpiān Zhōngwén zuòwén",
            "本周的考试要求写一篇中文作文。"
        ),
        make_match_pairs(
            "u63_s5_p2_q10", "u63_s5_p2_m10",
            [
                ("者", "zhě", "pelaku / orang"),
                ("作家", "zuòjiā", "sastrawan / penulis"),
                ("作文", "zuòwén", "karangan / esai"),
                ("作者", "zuòzhě", "pengarang / penulis"),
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
// BAB 63: Membaca, Menulis & Literasi Bahasa - STAGE {stage_num}
// =========================================================================

val bab63Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab63Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab63Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
