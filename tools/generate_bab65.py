#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 65 Kotlin Data Files (Stage 1 to Stage 5)
BAB 65: Pengetahuan, Pengalaman & Kebijaksanaan (知识积累、实践经验与智慧)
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
# STAGE 1: Fondasi Kosakata Inti Bab 65 (猜, 感受, 估计, 好笑)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u65_s1_p1_q1", "猜", "cāi", "menebak", "u65_s1_p1_opt1",
            [
                ("menebak", "art_log_question", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u65_s1_p1_q2", "Susun kalimat berikut",
            "Coba tebak hadiah apa yang kubelikan untukmu.",
            "你 猜 一猜 我 给 你 买 了 什么 礼物",
            "Nǐ cāi yicāi wǒ gěi nǐ mǎi le shénme lǐwù",
            "你猜一猜我给你买了什么礼物。"
        ),
        make_match_pairs(
            "u65_s1_p1_q3", "u65_s1_p1_m3",
            [
                ("猜", "cāi", "menebak"),
                ("感受", "gǎnshòu", "merasakan / perasaan"),
                ("礼物", "lǐwù", "hadiah"),
                ("温暖", "wēnnuǎn", "hangat"),
            ]
        ),
        make_pinyin_keyboard("u65_s1_p1_q4", "猜", "cāi", "menebak", "cai"),
        make_sentence_builder(
            "u65_s1_p1_q5", "Apa yang Anda dengar?",
            "Di kota ini saya merasakan kehangatan masyarakat setempat.",
            "在 这座 城市 我 感受 到 了 大家 的 温暖",
            "Zài zhèzuò chéngshì wǒ gǎnshòu dào le dàjiā de wēnnuǎn",
            "在这座城市我感受到了大家的温暖。",
            is_listening=True
        ),
        make_sentence_choice(
            "u65_s1_p1_q6",
            "Tolong ceritakan perasaanmu setelah membaca buku ini.",
            "请 谈谈 你 读完 这本 书 后 的 感受 。",
            "Qǐng tántan nǐ dúwán zhèběn shū hòu de gǎnshòu .",
            "请 看看 你 买回 这件 衣服 上 的 颜色 。",
            "Qǐng kànkan nǐ mǎihuí zhèjiàn yīfu shang de yánsè .",
            "请 尝尝 我 做好 这碗 汤面 里 的 味道 。",
            "Qǐng chángchang wǒ zuòhǎo zhèwǎn tāngmiàn li de wèidào .",
            "请谈谈你读完这本书后的感受。"
        ),
        make_picture_choice(
            "u65_s1_p1_q7", "感受", "gǎnshòu", "merasakan / perasaan", "u65_s1_p1_opt7",
            [
                ("merasakan / perasaan", "art_rel_care", True),
                ("kereta", "art_trans_train", False),
                ("roti", "art_food_bread", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u65_s1_p1_q8", "感受", "gǎnshòu", "merasakan / perasaan", "ganshou"),
        make_sentence_builder(
            "u65_s1_p1_q9", "Susun kalimat berikut",
            "Dia langsung menebak jawaban teka-teki ini dengan tepat.",
            "他 一下子 就 猜对 了 这个 谜语 的 答案",
            "Tā yíxiàzi jiù cāiduì le zhège míyǔ de dá'àn",
            "他一下子就猜对了这个谜语的答案。"
        ),
        make_match_pairs(
            "u65_s1_p1_q10", "u65_s1_p1_m10",
            [
                ("猜", "cāi", "menebak"),
                ("感受", "gǎnshòu", "perasaan / merasakan"),
                ("答案", "dá'àn", "jawaban"),
                ("城市", "chéngshì", "kota"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u65_s1_p2_q1", "估计", "gūjì", "memperkirakan", "u65_s1_p2_opt1",
            [
                ("memperkirakan", "art_gram_compare_scale", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u65_s1_p2_q2", "Susun kalimat berikut",
            "Saya perkirakan kereta akan tiba dalam sepuluh menit lagi.",
            "我 估计 火车 再 过 十分钟 就 到站 了",
            "Wǒ gūjì huǒchē zài guò shífēnzhōng jiù dàozhàn le",
            "我估计火车再过十分钟就到站了。"
        ),
        make_match_pairs(
            "u65_s1_p2_q3", "u65_s1_p2_m3",
            [
                ("估计", "gūjì", "memperkirakan"),
                ("好笑", "hǎoxiào", "lucu / menggelikan"),
                ("故事", "gùshi", "cerita"),
                ("到站", "dàozhàn", "tiba di stasiun"),
            ]
        ),
        make_pinyin_keyboard("u65_s1_p2_q4", "估计", "gūjì", "memperkirakan", "guji"),
        make_sentence_builder(
            "u65_s1_p2_q5", "Apa yang Anda dengar?",
            "Cerita lucu yang dia kisahkan membuat semua tertawa terbahak.",
            "他 讲 的 故事 太 好笑 逗得 大家 大笑",
            "Tā jiǎng de gùshi tài hǎoxiào dòude dàjiā dàxiào",
            "他讲的故事太好笑，逗得大家大笑。",
            is_listening=True
        ),
        make_sentence_choice(
            "u65_s1_p2_q6",
            "Melihat cuaca mendung, diperkirakan sore ini akan turun hujan.",
            "看 天气 这么 阴 ， 估计 下午 要 下雨 了 。",
            "Kàn tiānqì zhème yīn , gūjì xiàwǔ yào xiàyǔ le .",
            "看 公园 这么 静 ， 适合 早上 去 散步 了 。",
            "Kàn gōngyuán zhème jìng , shìhé zǎoshang qù sànbù le .",
            "看 教室 这么 亮 ， 方便 大家 来 自习 了 。",
            "Kàn jiàoshì zhème liàng , fāngbiàn dàjiā lái zìxí le .",
            "看天气这么阴，估计下午要下雨了。"
        ),
        make_picture_choice(
            "u65_s1_p2_q7", "好笑", "hǎoxiào", "lucu / menggelikan", "u65_s1_p2_opt7",
            [
                ("lucu / menggelikan", "art_body_face", True),
                ("payung", "art_cloth_umbrella", False),
                ("kantor", "art_work_office", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u65_s1_p2_q8", "好笑", "hǎoxiào", "lucu / menggelikan", "haoxiao"),
        make_sentence_builder(
            "u65_s1_p2_q9", "Susun kalimat berikut",
            "Adegan dalam film komedi ini sungguh sangat lucu.",
            "这部 喜剧 电影 里 的 画面 真 好笑",
            "Zhèbù xǐjù diànyǐng li de huàmiàn zhēn hǎoxiào",
            "这部喜剧电影里的画面真好笑。"
        ),
        make_match_pairs(
            "u65_s1_p2_q10", "u65_s1_p2_m10",
            [
                ("猜", "cāi", "menebak"),
                ("感受", "gǎnshòu", "merasakan"),
                ("估计", "gūjì", "memperkirakan"),
                ("好笑", "hǎoxiào", "lucu / menggelikan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 65 (怀疑, 回忆, 经验, 考虑)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u65_s2_p1_q1", "怀疑", "huáiyí", "meragukan / curiga", "u65_s2_p1_opt1",
            [
                ("meragukan / curiga", "art_log_question", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u65_s2_p1_q2", "Susun kalimat berikut",
            "Saya tidak pernah meragukan ketulusan dan kemampuannya.",
            "我 从来 没有 怀疑 过 他 的 诚实 和 能力",
            "Wǒ cónglái méiyǒu huáiyí guo tā de chéngshí hé nénglì",
            "我从来没有怀疑过他的诚实和能力。"
        ),
        make_match_pairs(
            "u65_s2_p1_q3", "u65_s2_p1_m3",
            [
                ("怀疑", "huáiyí", "meragukan / curiga"),
                ("回忆", "huíyì", "kenangan / mengenang"),
                ("诚实", "chéngshí", "jujur / tulus"),
                ("童年", "tóngnián", "masa kecil"),
            ]
        ),
        make_pinyin_keyboard("u65_s2_p1_q4", "怀疑", "huáiyí", "meragukan / curiga", "huaiyi"),
        make_sentence_builder(
            "u65_s2_p1_q5", "Apa yang Anda dengar?",
            "Foto lama ini membangkitkan banyak kenangan indah masa kecil.",
            "这张 老照片 勾起 了 许多 美好 的 童年 回忆",
            "Zhèzhāng lǎozhàopiàn gōuqǐ le xǔduō měihǎo de tóngnián huíyì",
            "这张老照片勾起了许多美好的童年回忆。",
            is_listening=True
        ),
        make_sentence_choice(
            "u65_s2_p1_q6",
            "Kenangan masa kuliah bersama sahabat selalu hangat di hati.",
            "大学 时 跟 好友 一起 的 回忆 十分 珍贵 。",
            "Dàxué shí gēn hǎoyǒu yìqǐ de huíyì shífēn zhēnguì .",
            "周末 时 去 超市 购买 的 水果 十分 新鲜 。",
            "Zhōumò shí qù chāoshì gòumǎi de shuǐguǒ shífēn xīnxiān .",
            "夏天 时 在 操场 跑步 的 同学 十分 热情 。",
            "Xiàtiān shí zài cāochǎng pǎobù de tóngxué shífēn rèqíng .",
            "大学时跟好友一起的回忆十分珍贵。"
        ),
        make_picture_choice(
            "u65_s2_p1_q7", "回忆", "huíyì", "kenangan", "u65_s2_p1_opt7",
            [
                ("kenangan", "art_edu_notebook", True),
                ("pusat belanja", "art_shop_mall", False),
                ("tas", "art_cloth_bag", False),
                ("dingin", "art_weather_cold", False),
            ]
        ),
        make_pinyin_keyboard("u65_s2_p1_q8", "回忆", "huíyì", "kenangan / mengenang", "huiyi"),
        make_sentence_builder(
            "u65_s2_p1_q9", "Susun kalimat berikut",
            "Jangan mudah meragukan teman tanpa bukti yang jelas.",
            "没有 证据 时 不要 随便 怀疑 朋友",
            "Méiyǒu zhèngjù shí búyào suíbiàn huáiyí péngyou",
            "没有证据时不要随便怀疑朋友。"
        ),
        make_match_pairs(
            "u65_s2_p1_q10", "u65_s2_p1_m10",
            [
                ("怀疑", "huáiyí", "meragukan"),
                ("回忆", "huíyì", "kenangan"),
                ("珍贵", "zhēnguì", "berharga"),
                ("证据", "zhèngjù", "bukti"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u65_s2_p2_q1", "经验", "jīngyàn", "pengalaman", "u65_s2_p2_opt1",
            [
                ("pengalaman", "art_work_gentleman", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u65_s2_p2_q2", "Susun kalimat berikut",
            "Dokter senior ini memiliki pengalaman klinis yang sangat kaya.",
            "这位 老 医生 拥有 非常 丰富 的 经验",
            "Zhèwèi lǎo yīshēng yōngyǒu fēicháng fēngfù de jīngyàn",
            "这位老医生拥有非常丰富的经验。"
        ),
        make_match_pairs(
            "u65_s2_p2_q3", "u65_s2_p2_m3",
            [
                ("经验", "jīngyàn", "pengalaman"),
                ("考虑", "kǎolǜ", "mempertimbangkan"),
                ("丰富", "fēngfù", "kaya / melimpah"),
                ("决定", "juédìng", "keputusan"),
            ]
        ),
        make_pinyin_keyboard("u65_s2_p2_q4", "经验", "jīngyàn", "pengalaman", "jingyan"),
        make_sentence_builder(
            "u65_s2_p2_q5", "Apa yang Anda dengar?",
            "Masalah penting ini perlu kita pertimbangkan dengan saksama.",
            "这件 重要 的 事情 需要 我们 仔细 考虑",
            "Zhèjiàn zhòngyào de shìqing xūyào wǒmen zǐxì kǎolǜ",
            "这件重要的事情需要我们仔细考虑。",
            is_listening=True
        ),
        make_sentence_choice(
            "u65_s2_p2_q6",
            "Sebelum mengambil keputusan hendaknya mempertimbangkan berbagai sisi.",
            "做 决定 之前 应该 多 方面 认真 考虑 。",
            "Zuò juédìng zhīqián yīnggāi duō fāngmiàn rènzhēn kǎolǜ .",
            "去 旅游 之前 应该 提前 预订 酒店 房间 。",
            "Qù lǚyóu zhīqián yīnggāi tíqián yùdìng jiǔdiàn fángjiān .",
            "吃 晚饭 之前 应该 先 去 厨房 洗净 双手 。",
            "Chī wǎnfàn zhīqián yīnggāi xiān qù chúfáng xǐjìng shuāngshǒu .",
            "做决定之前应该多方面认真考虑。"
        ),
        make_picture_choice(
            "u65_s2_p2_q7", "考虑", "kǎolǜ", "mempertimbangkan", "u65_s2_p2_opt7",
            [
                ("mempertimbangkan", "art_edu_study", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ]
        ),
        make_pinyin_keyboard("u65_s2_p2_q8", "考虑", "kǎolǜ", "mempertimbangkan", "kaolv"),
        make_sentence_builder(
            "u65_s2_p2_q9", "Susun kalimat berikut",
            "Kami sering saling berbagi pengalaman belajar bahasa Mandarin.",
            "我们 经常 互相 分享 学习 汉语 的 经验",
            "Wǒmen jīngcháng hùxiāng fēnxiǎng xuéxí Hànyǔ de jīngyàn",
            "我们经常互相分享学习汉语的经验。"
        ),
        make_match_pairs(
            "u65_s2_p2_q10", "u65_s2_p2_m10",
            [
                ("怀疑", "huáiyí", "meragukan"),
                ("回忆", "huíyì", "kenangan"),
                ("经验", "jīngyàn", "pengalaman"),
                ("考虑", "kǎolǜ", "mempertimbangkan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 65 (理解, 难忘, 判断, 深)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u65_s3_p1_q1", "理解", "lǐjiě", "memahami", "u65_s3_p1_opt1",
            [
                ("memahami", "art_edu_book_chinese", True),
                ("mandi", "art_clean_bath", False),
                ("gelas", "art_food_cup", False),
                ("mantel", "art_cloth_coat", False),
            ]
        ),
        make_sentence_builder(
            "u65_s3_p1_q2", "Susun kalimat berikut",
            "Saling memahami adalah dasar penting sebuah persahabatan sejati.",
            "互相 理解 是 保持 深厚 友谊 的 基础",
            "Hùxiāng lǐjiě shì bǎochí shēnhòu yǒuyì de jīchǔ",
            "互相理解是保持深厚友谊的基础。"
        ),
        make_match_pairs(
            "u65_s3_p1_q3", "u65_s3_p1_m3",
            [
                ("理解", "lǐjiě", "memahami"),
                ("难忘", "nánwàng", "tak terlupakan"),
                ("友谊", "yǒuyì", "persahabatan"),
                ("经历", "jīnglì", "pengalaman hidup"),
            ]
        ),
        make_pinyin_keyboard("u65_s3_p1_q4", "理解", "lǐjiě", "memahami", "lijie"),
        make_sentence_builder(
            "u65_s3_p1_q5", "Apa yang Anda dengar?",
            "Perjalanan wisata kali ini memberi kami kenangan tak terlupakan.",
            "这次 旅行 给 我们 留下 了 难忘 的 印象",
            "Zhècì lǚxíng gěi wǒmen liúxià le nánwàng de yìnxiàng",
            "这次旅行给我们留下了难忘的印象。",
            is_listening=True
        ),
        make_sentence_choice(
            "u65_s3_p1_q6",
            "Apakah kamu sepenuhnya memahami makna paragraf ini?",
            "你 完全 理解 这段 文章 的 意思 了 吗 ？",
            "Nǐ wánquán lǐjiě zhèduàn wénzhāng de yìsi le ma ?",
            "你 提前 预订 这家 酒店 的 房间 了 吗 ？",
            "Nǐ tíqián yùdìng zhèjiā jiǔdiàn de fángjiān le ma ?",
            "你 刚才 看到 那位 医生 的 通知 了 吗 ？",
            "Nǐ gāngcái kàndào nàwèi yīshēng de tōngzhī le ma ?",
            "你完全理解这段文章的意思了吗？"
        ),
        make_picture_choice(
            "u65_s3_p1_q7", "难忘", "nánwàng", "tak terlupakan", "u65_s3_p1_opt7",
            [
                ("tak terlupakan", "art_tour_travel", True),
                ("kemeja", "art_cloth_shirt", False),
                ("cerah", "art_weather_sunny", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_pinyin_keyboard("u65_s3_p1_q8", "难忘", "nánwàng", "tak terlupakan", "nanwang"),
        make_sentence_builder(
            "u65_s3_p1_q9", "Susun kalimat berikut",
            "Hari kelulusan itu adalah momen paling tak terlupakan.",
            "毕业 那天 是 我 一生 中 最 难忘 的 日子",
            "Bìyè nàtiān shì wǒ yìshēng zhōng zuì nánwàng de rìzi",
            "毕业那天是我一生中最难忘的日子。"
        ),
        make_match_pairs(
            "u65_s3_p1_q10", "u65_s3_p1_m10",
            [
                ("理解", "lǐjiě", "memahami"),
                ("难忘", "nánwàng", "tak terlupakan"),
                ("印象", "yìnxiàng", "kesan"),
                ("意思", "yìsi", "makna / arti"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u65_s3_p2_q1", "判断", "pànduàn", "menilai / menentukan", "u65_s3_p2_opt1",
            [
                ("menilai / menentukan", "art_gram_compare_scale", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u65_s3_p2_q2", "Susun kalimat berikut",
            "Fakta membuktikan bahwa penilaian awal dia benar sekali.",
            "事实 证明 他 当初 的 判断 完全 正确",
            "Shìshí zhèngmíng tā dāngchū de pànduàn wánquán zhèngquè",
            "事实证明他当初的判断完全正确。"
        ),
        make_match_pairs(
            "u65_s3_p2_q3", "u65_s3_p2_m3",
            [
                ("判断", "pànduàn", "menilai / menentukan"),
                ("深", "shēn", "dalam / mendalam"),
                ("事实", "shìshí", "fakta"),
                ("感情", "gǎnqíng", "perasaan / ikatan"),
            ]
        ),
        make_pinyin_keyboard("u65_s3_p2_q4", "判断", "pànduàn", "menilai / menentukan", "panduan"),
        make_sentence_builder(
            "u65_s3_p2_q5", "Apa yang Anda dengar?",
            "Karya sastra klasik ini meninggalkan kesan yang sangat mendalam.",
            "这部 经典 作品 给 读者 留下 很 深 的 印象",
            "Zhèbù jīngdiǎn zuòpǐn gěi dúzhě liúxià hěn shēn de yìnxiàng",
            "这部经典作品给读者留下很深的印象。",
            is_listening=True
        ),
        make_sentence_choice(
            "u65_s3_p2_q6",
            "Air danau ini sangat dalam, jangan berenang di sini.",
            "这个 湖 的 水 很 深 ， 千万 不要 在 这里 游泳 。",
            "Zhège hú de shuǐ hěn shēn , qiānwàn búyào zài zhèlǐ yóuyǒng .",
            "这座 山 的 路 很 长 ， 大家 一起 在 这里 休息 。",
            "Zhèzuò shān de lù hěn cháng , dàjiā yìqǐ zài zhèlǐ xiūxi .",
            "那家 店 的 菜 很 香 ， 咱们 周末 在 那里 聚餐 。",
            "Nàjiā diàn de cài hěn xiāng , zánmen zhōumò zài nàlǐ jùcān .",
            "这个湖的水很深，千万不要在这里游泳。"
        ),
        make_picture_choice(
            "u65_s3_p2_q7", "深", "shēn", "dalam / mendalam", "u65_s3_p2_opt7",
            [
                ("dalam / mendalam", "art_pos_down", True),
                ("telinga", "art_body_ear", False),
                ("uang", "art_yuan_currency", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_pinyin_keyboard("u65_s3_p2_q8", "深", "shēn", "dalam / mendalam", "shen"),
        make_sentence_builder(
            "u65_s3_p2_q9", "Susun kalimat berikut",
            "Kita harus menilai suatu persoalan berdasarkan fakta objektif.",
            "我们 要 根据 事实 来 做出 准确 判断",
            "Wǒmen yào gēnjù shìshí lái zuòchū zhǔnquè pànduàn",
            "我们要根据事实来做出准确判断。"
        ),
        make_match_pairs(
            "u65_s3_p2_q10", "u65_s3_p2_m10",
            [
                ("理解", "lǐjiě", "memahami"),
                ("难忘", "nánwàng", "tak terlupakan"),
                ("判断", "pànduàn", "menilai / menentukan"),
                ("深", "shēn", "dalam / mendalam"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 65 (提醒, 想法, 醒, 友好)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u65_s4_p1_q1", "提醒", "tíxǐng", "mengingatkan", "u65_s4_p1_opt1",
            [
                ("mengingatkan", "art_time_clock", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u65_s4_p1_q2", "Susun kalimat berikut",
            "Terima kasih sudah mengingatkan saya membawa kartu identitas.",
            "谢谢 你 及时 提醒 我 带上 身份证",
            "Xièxie nǐ jíshí tíxǐng wǒ dàishàng shēnfènzhèng",
            "谢谢你及时提醒我带上身份证。"
        ),
        make_match_pairs(
            "u65_s4_p1_q3", "u65_s4_p1_m3",
            [
                ("提醒", "tíxǐng", "mengingatkan"),
                ("想法", "xiǎngfǎ", "gagasan / pemikiran"),
                ("及时", "jíshí", "tepat waktu"),
                ("创意", "chuàngyì", "kreativitas"),
            ]
        ),
        make_pinyin_keyboard("u65_s4_p1_q4", "提醒", "tíxǐng", "mengingatkan", "tixing"),
        make_sentence_builder(
            "u65_s4_p1_q5", "Apa yang Anda dengar?",
            "Gagasan baru yang kamu ajukan sungguh kreatif dan praktis.",
            "你 提出 的 这个 新 想法 非常 有 创意",
            "Nǐ tíchū de zhège xīn xiǎngfǎ fēicháng yǒu chuàngyì",
            "你提出的这个新想法非常有创意。",
            is_listening=True
        ),
        make_sentence_choice(
            "u65_s4_p1_q6",
            "Apakah kalian memiliki pemikiran lain mengenai rencana ini?",
            "关于 这个 计划 ， 大家 还有 什么 别 的 想法 吗 ？",
            "Guānyú zhège jìhuà , dàjiā háiyǒu shénme bié de xiǎngfǎ ma ?",
            "关于 这家 餐厅 ， 大家 还想 点 什么 特色 菜品 吗 ？",
            "Guānyú zhèjiā cāntīng , dàjiā háixiǎng diǎn shénme tèsè càipǐn ma ?",
            "关于 这趟 航班 ， 大家 还有 什么 大件 行李 吗 ？",
            "Guānyú zhètàng hángbān , dàjiā háiyǒu shénme dàjiàn xíngli ma ?",
            "关于这个计划，大家还有什么别的想法吗？"
        ),
        make_picture_choice(
            "u65_s4_p1_q7", "想法", "xiǎngfǎ", "gagasan / pemikiran", "u65_s4_p1_opt7",
            [
                ("gagasan / pemikiran", "art_hobby_painting", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_pinyin_keyboard("u65_s4_p1_q8", "想法", "xiǎngfǎ", "gagasan / pemikiran", "xiangfa"),
        make_sentence_builder(
            "u65_s4_p1_q9", "Susun kalimat berikut",
            "Guru mengingatkan peserta ujian agar memeriksa lembar jawaban.",
            "老师 提醒 考生 交卷 前 认真 检查 试卷",
            "Lǎoshī tíxǐng kǎoshēng jiāojuàn qián rènzhēn jiǎnchá shìjuàn",
            "老师提醒考生交卷前认真检查试卷。"
        ),
        make_match_pairs(
            "u65_s4_p1_q10", "u65_s4_p1_m10",
            [
                ("提醒", "tíxǐng", "mengingatkan"),
                ("想法", "xiǎngfǎ", "gagasan / pemikiran"),
                ("计划", "jìhuà", "rencana"),
                ("检查", "jiǎnchá", "memeriksa"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u65_s4_p2_q1", "醒", "xǐng", "bangun / sadar", "u65_s4_p2_opt1",
            [
                ("bangun / sadar", "art_weather_sunny", True),
                ("anak perempuan", "art_child_girl", False),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u65_s4_p2_q2", "Susun kalimat berikut",
            "Pagi ini jam enam tepat saya sudah bangun dengan segar.",
            "今天 早上 六点 整 我 就 自然 醒 了",
            "Jīntiān zǎoshang liùdiǎn zhěng wǒ jiù zìrán xǐng le",
            "今天早上六点整我就自然醒了。"
        ),
        make_match_pairs(
            "u65_s4_p2_q3", "u65_s4_p2_m3",
            [
                ("醒", "xǐng", "bangun / sadar"),
                ("友好", "yǒuhǎo", "ramah / bersahabat"),
                ("邻居", "línjū", "tetangga"),
                ("态度", "tàidu", "sikap"),
            ]
        ),
        make_pinyin_keyboard("u65_s4_p2_q4", "醒", "xǐng", "bangun / sadar", "xing"),
        make_sentence_builder(
            "u65_s4_p2_q5", "Apa yang Anda dengar?",
            "Tetangga baru di sebelah sangat ramah dan suka membantu.",
            "隔壁 的 新 邻居 对 人 非常 友好 热情",
            "Gébì de xīn línjū duì rén fēicháng yǒuhǎo rèqíng",
            "隔壁的新邻居对人非常友好热情。",
            is_listening=True
        ),
        make_sentence_choice(
            "u65_s4_p2_q6",
            "Kedua sekolah menjalin hubungan pertukaran budaya yang ramah.",
            "两所 学校 之间 保持 着 友好 的 交流 关系 。",
            "Liǎngsuǒ xuéxiào zhījiān bǎochí zhe yǒuhǎo de jiāoliú guānxi .",
            "两条 街道 旁边 种植 着 整齐 的 绿色 树木 。",
            "Liǎngtiáo jiēdào pángbiān zhòngzhí zhe zhěngqí de lǜsè shùmù .",
            "两个 房间 里面 摆放 着 舒适 的 白色 沙发 。",
            "Liǎngge fángjiān lǐmiàn bǎifàng zhe shūshì de báisè shāfā .",
            "两所学校之间保持着友好的交流关系。"
        ),
        make_picture_choice(
            "u65_s4_p2_q7", "友好", "yǒuhǎo", "ramah / bersahabat", "u65_s4_p2_opt7",
            [
                ("ramah / bersahabat", "art_two_friends", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("mobil", "art_trans_car", False),
            ]
        ),
        make_pinyin_keyboard("u65_s4_p2_q8", "友好", "yǒuhǎo", "ramah / bersahabat", "youhao"),
        make_sentence_builder(
            "u65_s4_p2_q9", "Susun kalimat berikut",
            "Adik baru saja bangun dari tidur siangnya.",
            "小弟弟 刚才 从 午睡 中 慢慢 醒 过来",
            "Xiǎodìdi gāngcái cóng wǔshuì zhōng mànmàn xǐng guòlái",
            "小弟弟刚才从午睡中慢慢醒过来。"
        ),
        make_match_pairs(
            "u65_s4_p2_q10", "u65_s4_p2_m10",
            [
                ("提醒", "tíxǐng", "mengingatkan"),
                ("想法", "xiǎngfǎ", "gagasan / pemikiran"),
                ("醒", "xǐng", "bangun / sadar"),
                ("友好", "yǒuhǎo", "ramah / bersahabat"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 65 (原因, 知识, 只好, 主意)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u65_s5_p1_q1", "原因", "yuányīn", "sebab / alasan", "u65_s5_p1_opt1",
            [
                ("sebab / alasan", "art_log_question", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u65_s5_p1_q2", "Susun kalimat berikut",
            "Kita harus menemukan sebab utama terjadinya kesalahan ini.",
            "我们 必须 找出 发生 这个 错误 的 主要 原因",
            "Wǒmen bìxū zhǎochū fāshēng zhège cuòwù de zhǔyào yuányīn",
            "我们必须找出发生这个错误的主要原因。"
        ),
        make_match_pairs(
            "u65_s5_p1_q3", "u65_s5_p1_m3",
            [
                ("原因", "yuányīn", "sebab / alasan"),
                ("知识", "zhīshi", "pengetahuan"),
                ("错误", "cuòwù", "kesalahan"),
                ("积累", "jīlěi", "mengakumulasi"),
            ]
        ),
        make_pinyin_keyboard("u65_s5_p1_q4", "原因", "yuányīn", "sebab / alasan", "yuanyin"),
        make_sentence_builder(
            "u65_s5_p1_q5", "Apa yang Anda dengar?",
            "Banyak membaca buku bermanfaat dapat memperkaya pengetahuan kita.",
            "多 读 好书 可以 不断 丰富 我们 的 知识",
            "Duō dú hǎoshū kěyǐ búduàn fēngfù wǒmen de zhīshi",
            "多读好书可以不断丰富我们的知识。",
            is_listening=True
        ),
        make_sentence_choice(
            "u65_s5_p1_q6",
            "Pengetahuan bukan hanya dari buku, melainkan juga dari praktik.",
            "知识 不仅 来自 书本 ， 而且 来自 实践 经验 。",
            "Zhīshi bùjǐn láizì shūběn , érqiě láizì shíjiàn jīngyàn .",
            "朋友 不仅 来自 学校 ， 而且 来自 社区 活动 。",
            "Péngyou bùjǐn láizì xuéxiào , érqiě láizì shèqū huódòng .",
            "水果 不仅 颜色 漂亮 ， 而且 味道 非常 香甜 。",
            "Shuǐguǒ bùjǐn yánsè piàoliang , érqiě wèidào fēicháng xiāngtián .",
            "知识不仅来自书本，而且来自实践经验。"
        ),
        make_picture_choice(
            "u65_s5_p1_q7", "知识", "zhīshi", "pengetahuan", "u65_s5_p1_opt7",
            [
                ("pengetahuan", "art_edu_book_chinese", True),
                ("guru", "art_person_guru", False),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u65_s5_p1_q8", "知识", "zhīshi", "pengetahuan", "zhishi"),
        make_sentence_builder(
            "u65_s5_p1_q9", "Susun kalimat berikut",
            "Alasan dia sukses adalah kerja keras dan kegigihan.",
            "她 成功 的 原因 是 勤奋 学习 和 坚持",
            "Tā chénggōng de yuányīn shì qínfèn xuéxí hé jiānchí",
            "她成功的原因是勤奋学习和坚持。"
        ),
        make_match_pairs(
            "u65_s5_p1_q10", "u65_s5_p1_m10",
            [
                ("原因", "yuányīn", "sebab / alasan"),
                ("知识", "zhīshi", "pengetahuan"),
                ("实践", "shíjiàn", "praktik"),
                ("勤奋", "qínfèn", "rajin / tekun"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u65_s5_p2_q1", "只好", "zhǐhǎo", "terpaksa / mau tak mau", "u65_s5_p2_opt1",
            [
                ("terpaksa / mau tak mau", "art_weather_rain", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u65_s5_p2_q2", "Susun kalimat berikut",
            "Di luar turun hujan deras, kami terpaksa tinggal di rumah.",
            "外面 下 大雨 了 我们 只好 待 在 家里",
            "Wàimiàn xià dàyǔ le wǒmen zhǐhǎo dāi zài jiālǐ",
            "外面下大雨了，我们只好待在家里。"
        ),
        make_match_pairs(
            "u65_s5_p2_q3", "u65_s5_p2_m3",
            [
                ("只好", "zhǐhǎo", "terpaksa"),
                ("主意", "zhǔyi", "ide / rencana"),
                ("办法", "bànfǎ", "cara / solusi"),
                ("赞成", "zànchéng", "setuju / mendukung"),
            ]
        ),
        make_pinyin_keyboard("u65_s5_p2_q4", "只好", "zhǐhǎo", "terpaksa / mau tak mau", "zhihao"),
        make_sentence_builder(
            "u65_s5_p2_q5", "Apa yang Anda dengar?",
            "Ide bagus yang kamu usulkan disetujui oleh semua teman.",
            "你 想出 的 好 主意 得到 了 大家 赞成",
            "Nǐ xiǎngchū de hǎo zhǔyi dédào le dàjiā zànchéng",
            "你想出的好主意得到了大家赞成。",
            is_listening=True
        ),
        make_sentence_choice(
            "u65_s5_p2_q6",
            "Pergi belajar bersama di perpustakaan akhir pekan ini ide bagus!",
            "周末 一起 去 图书馆 复习 是 个 好 主意 ！",
            "Zhōumò yìqǐ qù túshūguǎn fùxí shì ge hǎo zhǔyi !",
            "周末 一起 去 饭馆 吃饭 是 件 小 事情 ！",
            "Zhōumò yìqǐ qù fànguǎn chīfàn shì jiàn xiǎo shìqing !",
            "周末 一起 去 商场 购物 是 种 老 习惯 ！",
            "Zhōumò yìqǐ qù shāngchǎng gòuwù shì zhǒng lǎo xíguàn !",
            "周末一起去图书馆复习是个好主意！"
        ),
        make_picture_choice(
            "u65_s5_p2_q7", "主意", "zhǔyi", "ide / rencana", "u65_s5_p2_opt7",
            [
                ("ide / rencana", "art_edu_exam_test", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("pensil", "art_edu_pen_pencil", False),
                ("pasangan", "art_rel_couple", False),
            ]
        ),
        make_pinyin_keyboard("u65_s5_p2_q8", "主意", "zhǔyi", "ide / rencana", "zhuyi"),
        make_sentence_builder(
            "u65_s5_p2_q9", "Susun kalimat berikut",
            "Tiket kereta sudah habis, saya terpaksa berangkat besok pagi.",
            "车票 已经 卖完 我 只好 明天 早上 出发",
            "Chēpiào yǐjīng màiwán wǒ zhǐhǎo míngtiān zǎoshang chūfā",
            "车票已经卖完，我只好明天早上出发。"
        ),
        make_match_pairs(
            "u65_s5_p2_q10", "u65_s5_p2_m10",
            [
                ("原因", "yuányīn", "sebab / alasan"),
                ("知识", "zhīshi", "pengetahuan"),
                ("只好", "zhǐhǎo", "terpaksa"),
                ("主意", "zhǔyi", "ide / rencana"),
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
// BAB 65: Pengetahuan, Pengalaman & Kebijaksanaan - STAGE {stage_num}
// =========================================================================

val bab65Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab65Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab65Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
