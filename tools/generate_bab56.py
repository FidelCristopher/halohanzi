#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for HaloHanzi Bab 56 Kotlin Data Files (Stage 1 to Stage 5)
BAB 56 (HSK 4): Cinta, Kasih Sayang & Relasi Dekat (情感挚爱与亲密关系)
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
# STAGE 1: Fondasi Kosakata Inti Bab 56 (爱情, 爱心, 抱, 父女)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u56_s1_p1_q1", "爱情", "àiqíng", "cinta", "u56_s1_p1_opt1",
            [
                ("cinta", "art_rel_couple", True),
                ("hujan", "art_weather_rain", False),
                ("mobil", "art_trans_car", False),
                ("sekolah", "art_edu_school", False),
            ]
        ),
        make_sentence_builder(
            "u56_s1_p1_q2", "Susun kalimat berikut",
            "Kisah cinta mereka sangat mengharukan.",
            "他们的 爱情 故事 非常 感人",
            "Tāmende àiqíng gùshi fēicháng gǎnrén",
            "他们的爱情故事非常感人。"
        ),
        make_match_pairs(
            "u56_s1_p1_q3", "u56_s1_p1_m3",
            [
                ("爱情", "àiqíng", "cinta"),
                ("爱心", "àixīn", "kasih sayang"),
                ("温暖", "wēnnuǎn", "hangat"),
                ("感人", "gǎnrén", "mengharukan"),
            ]
        ),
        make_pinyin_keyboard("u56_s1_p1_q4", "爱情", "àiqíng", "cinta", "aiqing"),
        make_sentence_builder(
            "u56_s1_p1_q5", "Apa yang Anda dengar?",
            "Dia adalah seorang dokter yang penuh kasih sayang.",
            "她 是 一位 充满 爱心 的 医生",
            "Tā shì yíwèi chōngmǎn àixīn de yīshēng",
            "她是一位充满爱心的医生。",
            is_listening=True
        ),
        make_sentence_choice(
            "u56_s1_p1_q6",
            "Cinta sejati membutuhkan saling percaya dan pengertian.",
            "真正 的 爱情 需要 互相 信任 和 理解",
            "Zhēnzhèng de àiqíng xūyào hùxiāng xìnrèn hé lǐjiě",
            "明天 的 会议 需要 提前 准备 和 讨论",
            "Míngtiān de huìyì xūyào tíqián zhǔnbèi hé tǎolùn",
            "秋天 的 公园 充满 鲜花 绿树 和 歌声",
            "Qiūtiān de gōngyuán chōngmǎn xiānhuā lǜshù hé gēshēng",
            "真正的爱情需要互相信任和理解。"
        ),
        make_picture_choice(
            "u56_s1_p1_q7", "爱心", "àixīn", "kasih sayang", "u56_s1_p1_opt7",
            [
                ("kasih sayang", "art_rel_care", True),
                ("kereta", "art_trans_train", False),
                ("jam", "art_time_clock", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_pinyin_keyboard("u56_s1_p1_q8", "爱心", "àixīn", "kasih sayang / perhatian", "aixin"),
        make_sentence_builder(
            "u56_s1_p1_q9", "Susun kalimat berikut",
            "Semua orang menyumbangkan kasih sayang untuk anak-anak di desa.",
            "大家 为 乡村 孩子 奉献 爱心",
            "Dàjiā wèi xiāngcūn háizi fèngxiàn àixīn",
            "大家为乡村孩子奉献爱心。"
        ),
        make_match_pairs(
            "u56_s1_p1_q10", "u56_s1_p1_m10",
            [
                ("爱情", "àiqíng", "cinta"),
                ("爱心", "àixīn", "kasih sayang"),
                ("信任", "xìnrèn", "kepercayaan"),
                ("理解", "lǐjiě", "pengertian"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u56_s1_p2_q1", "抱", "bào", "memeluk", "u56_s1_p2_opt1",
            [
                ("memeluk", "art_rel_care", True),
                ("kantor", "art_work_office", False),
                ("payung", "art_cloth_umbrella", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_sentence_builder(
            "u56_s1_p2_q2", "Susun kalimat berikut",
            "Ibu dengan lembut memeluk anak kecilnya.",
            "妈妈 轻轻 抱 起 了 小 孩子",
            "Māma qīngqīng bào qǐ le xiǎo háizi",
            "妈妈轻轻抱起了小孩子。"
        ),
        make_match_pairs(
            "u56_s1_p2_q3", "u56_s1_p2_m3",
            [
                ("抱", "bào", "memeluk / menggendong"),
                ("父女", "fùnǚ", "ayah dan anak perempuan"),
                ("感情", "gǎnqíng", "perasaan kasih"),
                ("散步", "sànbù", "berjalan santai"),
            ]
        ),
        make_pinyin_keyboard("u56_s1_p2_q4", "抱", "bào", "memeluk / merangkul", "bao"),
        make_sentence_builder(
            "u56_s1_p2_q5", "Apa yang Anda dengar?",
            "Hubungan ayah dan anak perempuan itu sangat harmonis.",
            "这对 父女 的 感情 非常 深厚",
            "Zhèduì fùnǚ de gǎnqíng fēicháng shēnhòu",
            "这对父女的感情非常深厚。",
            is_listening=True
        ),
        make_sentence_choice(
            "u56_s1_p2_q6",
            "Ayah dan putrinya sering berjalan santai di taman pada akhir pekan.",
            "父女 俩 周末 常常 在 公园 散步",
            "Fùnǚ liǎ zhōumò chángcháng zài gōngyuán sànbù",
            "同学 们 每天 早上 在 操场 跑步",
            "Tóngxué men měitiān zǎoshang zài cāochǎng pǎobù",
            "老师 们 下午 一起 在 办公室 开会",
            "Lǎoshī men xiàwǔ yìqǐ zài bàngōngshì kāihuì",
            "父女俩周末常常在公园散步。"
        ),
        make_picture_choice(
            "u56_s1_p2_q7", "父女", "fùnǚ", "ayah dan putri", "u56_s1_p2_opt7",
            [
                ("ayah dan putri", "art_child_girl", True),
                ("hotel", "art_tour_hotel", False),
                ("sepak bola", "art_sport_soccer", False),
                ("roti", "art_food_bread", False),
            ]
        ),
        make_pinyin_keyboard("u56_s1_p2_q8", "父女", "fùnǚ", "ayah dan anak perempuan", "funv"),
        make_sentence_builder(
            "u56_s1_p2_q9", "Susun kalimat berikut",
            "Dia memeluk anjing kecil dengan sangat gembira.",
            "她 开心 地 抱 着 小 狗",
            "Tā kāixīn de bào zhe xiǎo gǒu",
            "她开心地抱着小狗。"
        ),
        make_match_pairs(
            "u56_s1_p2_q10", "u56_s1_p2_m10",
            [
                ("爱情", "àiqíng", "cinta"),
                ("爱心", "àixīn", "kasih sayang"),
                ("抱", "bào", "memeluk"),
                ("父女", "fùnǚ", "ayah dan putri"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 56 (父亲, 父子, 感谢, 姑娘)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u56_s2_p1_q1", "父亲", "fùqīn", "ayah", "u56_s2_p1_opt1",
            [
                ("ayah", "art_work_gentleman", True),
                ("nenek", "art_fam_grandmother", False),
                ("dokter", "art_person_dokter", False),
                ("rumah", "art_fam_home", False),
            ]
        ),
        make_sentence_builder(
            "u56_s2_p1_q2", "Susun kalimat berikut",
            "Ayahku adalah seorang guru sejarah yang sabar.",
            "我 的 父亲 是 一位 耐心 的 老师",
            "Wǒ de fùqīn shì yíwèi nàixīn de lǎoshī",
            "我的父亲是一位耐心的老师。"
        ),
        make_match_pairs(
            "u56_s2_p1_q3", "u56_s2_p1_m3",
            [
                ("父亲", "fùqīn", "ayah"),
                ("父子", "fùzǐ", "ayah dan putra"),
                ("耐心", "nàixīn", "sabar"),
                ("相似", "xiāngsì", "mirip"),
            ]
        ),
        make_pinyin_keyboard("u56_s2_p1_q4", "父亲", "fùqīn", "ayah", "fuqin"),
        make_sentence_builder(
            "u56_s2_p1_q5", "Apa yang Anda dengar?",
            "Ayah dan anak laki-laki itu memiliki hobi yang sangat mirip.",
            "这对 父子 的 爱好 非常 相似",
            "Zhèduì fùzǐ de àihào fēicháng xiāngsì",
            "这对父子的爱好非常相似。",
            is_listening=True
        ),
        make_sentence_choice(
            "u56_s2_p1_q6",
            "Ayah bekerja keras setiap hari demi kebahagiaan keluarga.",
            "为了 家庭 幸福 父亲 每天 努力 工作",
            "Wèile jiātíng xìngfú fùqīn měitiān nǔlì gōngzuò",
            "因为 天气 寒冷 大家 决定 留在 家里",
            "Yīnwèi tiānqì hánlěng dàjiā juédìng liúzài jiālǐ",
            "除了 学习 汉语 她 还 喜欢 练习 钢琴",
            "Chúle xuéxí Hànyǔ tā hái xǐhuan liànxí gāngqín",
            "为了家庭幸福，父亲每天努力工作。"
        ),
        make_picture_choice(
            "u56_s2_p1_q7", "父子", "fùzǐ", "ayah dan putra", "u56_s2_p1_opt7",
            [
                ("ayah dan putra", "art_child_boy", True),
                ("paman", "art_rel_uncle", False),
                ("buku", "art_edu_book_chinese", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u56_s2_p1_q8", "父子", "fùzǐ", "ayah dan anak laki-laki", "fuzi"),
        make_sentence_builder(
            "u56_s2_p1_q9", "Susun kalimat berikut",
            "Ayah dan putranya bermain sepak bola bersama di lapangan.",
            "父子 俩 一起 在 球场 踢 足球",
            "Fùzǐ liǎ yìqǐ zài qiúchǎng tī zúqiú",
            "父子俩一起在球场踢足球。"
        ),
        make_match_pairs(
            "u56_s2_p1_q10", "u56_s2_p1_m10",
            [
                ("父亲", "fùqīn", "ayah"),
                ("父子", "fùzǐ", "ayah dan putra"),
                ("家庭", "jiātíng", "keluarga"),
                ("努力", "nǔlì", "giat berusaha"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u56_s2_p2_q1", "感谢", "gǎnxiè", "berterima kasih", "u56_s2_p2_opt1",
            [
                ("berterima kasih", "art_two_friends", True),
                ("tidur", "art_action_sleep", False),
                ("dingin", "art_weather_cold", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_sentence_builder(
            "u56_s2_p2_q2", "Susun kalimat berikut",
            "Terima kasih banyak atas bantuan tulus Anda.",
            "非常 感谢 您 的 真诚 帮助",
            "Fēicháng gǎnxiè nín de zhēnchéng bāngzhù",
            "非常感谢您的真诚帮助。"
        ),
        make_match_pairs(
            "u56_s2_p2_q3", "u56_s2_p2_m3",
            [
                ("感谢", "gǎnxiè", "berterima kasih"),
                ("姑娘", "gūniang", "gadis"),
                ("真诚", "zhēnchéng", "tulus ikhlas"),
                ("善良", "shànliáng", "baik hati"),
            ]
        ),
        make_pinyin_keyboard("u56_s2_p2_q4", "感谢", "gǎnxiè", "berterima kasih", "ganxie"),
        make_sentence_builder(
            "u56_s2_p2_q5", "Apa yang Anda dengar?",
            "Gadis ini tidak hanya cerdas tetapi juga sangat baik hati.",
            "这位 姑娘 不但 聪明 而且 很 善良",
            "Zhèwèi gūniang búdàn cōngmíng érqiě hěn shànliáng",
            "这位姑娘不但聪明，而且很善良。",
            is_listening=True
        ),
        make_sentence_choice(
            "u56_s2_p2_q6",
            "Kami semua sangat berterima kasih atas bimbingan sabar sang guru.",
            "我们 都 十分 感谢 老师 的 耐心 指导",
            "Wǒmen dōu shífēn gǎnxiè lǎoshī de nàixīn zhǐdǎo",
            "他们 昨天 下午 参观 了 历史 博物 馆",
            "Tāmen zuótiān xiàwǔ cānguān le lìshǐ bówù guǎn",
            "今年 冬天 北方 下 了 一场 很大 的 雪",
            "Jīnnián dōngtiān běifāng xià le yìchǎng hěndà de xuě",
            "我们都十分感谢老师的耐心指导。"
        ),
        make_picture_choice(
            "u56_s2_p2_q7", "姑娘", "gūniang", "gadis", "u56_s2_p2_opt7",
            [
                ("gadis", "art_child_girl", True),
                ("kakek", "art_fam_grandfather", False),
                ("kamar", "art_fam_room", False),
                ("tiket", "art_tour_flight_ticket", False),
            ]
        ),
        make_pinyin_keyboard("u56_s2_p2_q8", "姑娘", "gūniang", "gadis", "guniang"),
        make_sentence_builder(
            "u56_s2_p2_q9", "Susun kalimat berikut",
            "Gadis itu sedang melukis bunga di taman.",
            "那位 姑娘 正在 花园 里 画 花",
            "Nàwèi gūniang zhèngzài huāyuán lǐ huà huā",
            "那位姑娘正在花园里画花。"
        ),
        make_match_pairs(
            "u56_s2_p2_q10", "u56_s2_p2_m10",
            [
                ("父亲", "fùqīn", "ayah"),
                ("父子", "fùzǐ", "ayah dan putra"),
                ("感谢", "gǎnxiè", "berterima kasih"),
                ("姑娘", "gūniang", "gadis"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 56 (家长, 母女, 母亲, 母子)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u56_s3_p1_q1", "家长", "jiāzhǎng", "orang tua", "u56_s3_p1_opt1",
            [
                ("orang tua", "art_fam_home", True),
                ("murid", "art_person_murid", False),
                ("berlari", "art_sport_running", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u56_s3_p1_q2", "Susun kalimat berikut",
            "Sekolah mengundang para orang tua menghadiri rapat hari Jumat.",
            "学校 邀请 家长 星期五 参加 家长会",
            "Xuéxiào yāoqǐng jiāzhǎng xīngqīwǔ cānjiā jiāzhǎnghuì",
            "学校邀请家长星期五参加家长会。"
        ),
        make_match_pairs(
            "u56_s3_p1_q3", "u56_s3_p1_m3",
            [
                ("家长", "jiāzhǎng", "orang tua / wali"),
                ("母女", "mǔnǚ", "ibu dan putri"),
                ("邀请", "yāoqǐng", "mengundang"),
                ("逛街", "guàngjiē", "jalan-jalan belanja"),
            ]
        ),
        make_pinyin_keyboard("u56_s3_p1_q4", "家长", "jiāzhǎng", "orang tua / kepala keluarga", "jiazhang"),
        make_sentence_builder(
            "u56_s3_p1_q5", "Apa yang Anda dengar?",
            "Ibu dan anak perempuannya sering memasak bersama di dapur.",
            "母女 俩 常常 一起 在 厨房 做饭",
            "Mǔnǚ liǎ chángcháng yìqǐ zài chúfáng zuòfàn",
            "母女俩常常一起在厨房做饭。",
            is_listening=True
        ),
        make_sentence_choice(
            "u56_s3_p1_q6",
            "Setiap orang tua berharap anak-anak mereka tumbuh sehat dan bahagia.",
            "每位 家长 都 希望 孩子 健康 成长",
            "Měiwèi jiāzhǎng dōu xīwàng háizi jiànkāng chéngzhǎng",
            "每本 词典 都 收录 常用 汉语 词汇",
            "Měiběn cídiǎn dōu shōulù chángyòng Hànyǔ cíhuì",
            "每天 早晨 他 坚持 骑车 前往 公司",
            "Měitiān zǎochen tā jiānchí qíchē qiánwǎng gōngsī",
            "每位家长都希望孩子健康成长。"
        ),
        make_picture_choice(
            "u56_s3_p1_q7", "母女", "mǔnǚ", "ibu dan putri", "u56_s3_p1_opt7",
            [
                ("ibu dan putri", "art_rel_aunt", True),
                ("guru", "art_person_guru", False),
                ("mi", "art_food_noodles", False),
                ("uang", "art_yuan_currency", False),
            ]
        ),
        make_pinyin_keyboard("u56_s3_p1_q8", "母女", "mǔnǚ", "ibu dan anak perempuan", "munv"),
        make_sentence_builder(
            "u56_s3_p1_q9", "Susun kalimat berikut",
            "Ibu dan putrinya membeli dua helai rok baru.",
            "母女 俩 买 了 两条 新 裙子",
            "Mǔnǚ liǎ mǎi le liǎngtiáo xīn qúnzi",
            "母女俩买了两条新裙子。"
        ),
        make_match_pairs(
            "u56_s3_p1_q10", "u56_s3_p1_m10",
            [
                ("家长", "jiāzhǎng", "orang tua"),
                ("母女", "mǔnǚ", "ibu dan putri"),
                ("成长", "chéngzhǎng", "tumbuh berkembang"),
                ("厨房", "chúfáng", "dapur"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u56_s3_p2_q1", "母亲", "mǔqīn", "ibu", "u56_s3_p2_opt1",
            [
                ("ibu", "art_rel_aunt", True),
                ("kakek", "art_fam_grandfather", False),
                ("musik", "art_digi_music_sing", False),
                ("tas", "art_cloth_bag", False),
            ]
        ),
        make_sentence_builder(
            "u56_s3_p2_q2", "Susun kalimat berikut",
            "Hari Ibu saya membelikan seikat bunga segar untuk ibu.",
            "母亲节 我 给 母亲 买 了 鲜花",
            "Mǔqīnjié wǒ gěi mǔqīn mǎi le xiānhuā",
            "母亲节我给母亲买了鲜花。"
        ),
        make_match_pairs(
            "u56_s3_p2_q3", "u56_s3_p2_m3",
            [
                ("母亲", "mǔqīn", "ibu"),
                ("母子", "mǔzǐ", "ibu dan putra"),
                ("鲜花", "xiānhuā", "bunga segar"),
                ("照顾", "zhàogù", "merawat menjaga"),
            ]
        ),
        make_pinyin_keyboard("u56_s3_p2_q4", "母亲", "mǔqīn", "ibu", "muqin"),
        make_sentence_builder(
            "u56_s3_p2_q5", "Apa yang Anda dengar?",
            "Ibu dan anak laki-lakinya saling merawat dan mendukung.",
            "母子 俩 互相 照顾 互相 支持",
            "Mǔzǐ liǎ hùxiāng zhàogù hùxiāng zhīchí",
            "母子俩互相照顾，互相支持。",
            is_listening=True
        ),
        make_sentence_choice(
            "u56_s3_p2_q6",
            "Kasih sayang seorang ibu adalah hadiah terindah dalam hidup.",
            "母亲 的 爱 是 生命 中 最美 的 礼物",
            "Mǔqīn de ài shì shēngmìng zhōng zuìměi de lǐwù",
            "秋天 的 风 是 山谷 里 最凉 的 气候",
            "Qiūtiān de fēng shì shāngǔ lǐ zuìliáng de qìhòu",
            "城市 的 夜 是 广场 上 最亮 的 灯光",
            "Chéngshì de yè shì guǎngchǎng shang zuìliàng de dēngguāng",
            "母亲的爱是生命中最美的礼物。"
        ),
        make_picture_choice(
            "u56_s3_p2_q7", "母子", "mǔzǐ", "ibu dan putra", "u56_s3_p2_opt7",
            [
                ("ibu dan putra", "art_child_boy", True),
                ("kelas", "art_edu_classroom", False),
                ("sepatu", "art_cloth_shoes", False),
                ("air", "art_food_water", False),
            ]
        ),
        make_pinyin_keyboard("u56_s3_p2_q8", "母子", "mǔzǐ", "ibu dan anak laki-laki", "muzi"),
        make_sentence_builder(
            "u56_s3_p2_q9", "Susun kalimat berikut",
            "Ibu dan putranya menonton film bersama malam ini.",
            "今晚 母子 俩 一起 去 看 电影",
            "Jīnwǎn mǔzǐ liǎ yìqǐ qù kàn diànyǐng",
            "今晚母子俩一起去看电影。"
        ),
        make_match_pairs(
            "u56_s3_p2_q10", "u56_s3_p2_m10",
            [
                ("家长", "jiāzhǎng", "orang tua"),
                ("母女", "mǔnǚ", "ibu dan putri"),
                ("母亲", "mǔqīn", "ibu"),
                ("母子", "mǔzǐ", "ibu dan putra"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 56 (陪, 亲戚, 孙女, 孙子)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u56_s4_p1_q1", "陪", "péi", "menemani", "u56_s4_p1_opt1",
            [
                ("menemani", "art_two_friends", True),
                ("ujian", "art_edu_exam_test", False),
                ("mantel", "art_cloth_coat", False),
                ("cangkir", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u56_s4_p1_q2", "Susun kalimat berikut",
            "Akhir pekan saya sering menemani nenek mengobrol di rumah.",
            "周末 我 常 在 家 陪 奶奶 聊天",
            "Zhōumò wǒ cháng zài jiā péi nǎinai liáotiān",
            "周末我常在家陪奶奶聊天。"
        ),
        make_match_pairs(
            "u56_s4_p1_q3", "u56_s4_p1_m3",
            [
                ("陪", "péi", "menemani"),
                ("亲戚", "qīnqi", "kerabat / saudara"),
                ("拜访", "bàifǎng", "berkunjung"),
                ("春节", "Chūnjié", "Tahun Baru Imlek"),
            ]
        ),
        make_pinyin_keyboard("u56_s4_p1_q4", "陪", "péi", "menemani", "pei"),
        make_sentence_builder(
            "u56_s4_p1_q5", "Apa yang Anda dengar?",
            "Saat Imlek kami sekeluarga mengunjungi banyak kerabat.",
            "春节 时 我们 全家 去 看望 亲戚",
            "Chūnjié shí wǒmen quánjiā qù kànwàng qīnqi",
            "春节时我们全家去看望亲戚。",
            is_listening=True
        ),
        make_sentence_choice(
            "u56_s4_p1_q6",
            "Terima kasih sudah menemani saya pergi ke rumah sakit hari ini.",
            "谢谢 你 今天 陪 我 去 医院 检查",
            "Xièxie nǐ jīntiān péi wǒ qù yīyuàn jiǎnchá",
            "请问 您 附近 哪儿 有 地铁 入口 站",
            "Qǐngwèn nín fùjìn nǎr yǒu dìtiě rùkǒu zhàn",
            "希望 你 下次 再来 我们 城市 旅游",
            "Xīwàng nǐ xiàcì zàilái wǒmen chéngshì lǚyóu",
            "谢谢你今天陪我去医院检查。"
        ),
        make_picture_choice(
            "u56_s4_p1_q7", "亲戚", "qīnqi", "kerabat", "u56_s4_p1_opt7",
            [
                ("kerabat", "art_rel_uncle", True),
                ("buku catatan", "art_edu_notebook", False),
                ("hujan", "art_weather_rain", False),
                ("mobil", "art_trans_car", False),
            ]
        ),
        make_pinyin_keyboard("u56_s4_p1_q8", "亲戚", "qīnqi", "kerabat / saudara", "qinqi"),
        make_sentence_builder(
            "u56_s4_p1_q9", "Susun kalimat berikut",
            "Kerabat kami tinggal di kota yang tidak jauh dari sini.",
            "我们 的 亲戚 住 在 附近 的 城市",
            "Wǒmen de qīnqi zhù zài fùjìn de chéngshì",
            "我们的亲戚住在附近的城市。"
        ),
        make_match_pairs(
            "u56_s4_p1_q10", "u56_s4_p1_m10",
            [
                ("陪", "péi", "menemani"),
                ("亲戚", "qīnqi", "kerabat"),
                ("看望", "kànwàng", "menjenguk"),
                ("附近", "fùjìn", "sekitar dekat"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u56_s4_p2_q1", "孙女", "sūnnǚ", "cucu perempuan", "u56_s4_p2_opt1",
            [
                ("cucu perempuan", "art_child_girl", True),
                ("kakek", "art_fam_grandfather", False),
                ("kemeja", "art_cloth_shirt", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_sentence_builder(
            "u56_s4_p2_q2", "Susun kalimat berikut",
            "Nenek sangat menyayangi cucu perempuannya yang pintar.",
            "奶奶 非常 疼爱 聪明 的 小 孙女",
            "Nǎinai fēicháng téngài cōngmíng de xiǎo sūnnǚ",
            "奶奶非常疼爱聪明的小孙女。"
        ),
        make_match_pairs(
            "u56_s4_p2_q3", "u56_s4_p2_m3",
            [
                ("孙女", "sūnnǚ", "cucu perempuan"),
                ("孙子", "sūnzi", "cucu laki-laki"),
                ("疼爱", "téngài", "sangat menyayangi"),
                ("故事", "gùshi", "cerita dongeng"),
            ]
        ),
        make_pinyin_keyboard("u56_s4_p2_q4", "孙女", "sūnnǚ", "cucu perempuan", "sunnv"),
        make_sentence_builder(
            "u56_s4_p2_q5", "Apa yang Anda dengar?",
            "Kakek setiap malam bercerita kepada cucu laki-lakinya.",
            "爷爷 每天 晚上 给 孙子 讲 故事",
            "Yéye měitiān wǎnshang gěi sūnzi jiǎng gùshi",
            "爷爷每天晚上给孙子讲故事。",
            is_listening=True
        ),
        make_sentence_choice(
            "u56_s4_p2_q6",
            "Cucu perempuan dan cucu laki-laki bermain gembira di halaman.",
            "孙女 和 孙子 在 院子 里 开心 玩耍",
            "Sūnnǚ hé sūnzi zài yuànzi lǐ kāixīn wánshuǎ",
            "医生 和 护士 在 病房 里 认真 检查",
            "Yīshēng hé hùshi zài bìngfáng lǐ rènzhēn jiǎnchá",
            "同学 和 老师 在 教室 里 仔细 讨论",
            "Tóngxué hé lǎoshī zài jiàoshì lǐ zǐxì tǎolùn",
            "孙女和孙子在院子里开心玩耍。"
        ),
        make_picture_choice(
            "u56_s4_p2_q7", "孙子", "sūnzi", "cucu laki-laki", "u56_s4_p2_opt7",
            [
                ("cucu laki-laki", "art_child_boy", True),
                ("nenek", "art_fam_grandmother", False),
                ("melukis", "art_hobby_painting", False),
                ("pensil", "art_edu_pen_pencil", False),
            ]
        ),
        make_pinyin_keyboard("u56_s4_p2_q8", "孙子", "sūnzi", "cucu laki-laki", "sunzi"),
        make_sentence_builder(
            "u56_s4_p2_q9", "Susun kalimat berikut",
            "Cucu laki-lakinya tahun ini mulai masuk sekolah dasar.",
            "他的 小 孙子 今年 开始 上 小学",
            "Tāde xiǎo sūnzi jīnnián kāishǐ shàng xiǎoxué",
            "他的小孙子今年开始上小学。"
        ),
        make_match_pairs(
            "u56_s4_p2_q10", "u56_s4_p2_m10",
            [
                ("陪", "péi", "menemani"),
                ("亲戚", "qīnqi", "kerabat"),
                ("孙女", "sūnnǚ", "cucu perempuan"),
                ("孙子", "sūnzi", "cucu laki-laki"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 56 (幸福, 友情, 友谊, 原谅)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u56_s5_p1_q1", "幸福", "xìngfú", "bahagia", "u56_s5_p1_opt1",
            [
                ("bahagia", "art_rel_wedding", True),
                ("dingin", "art_weather_cold", False),
                ("makan", "art_action_eat", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u56_s5_p1_q2", "Susun kalimat berikut",
            "Semoga kalian sekeluarga hidup sehat dan bahagia selamanya.",
            "祝愿 你们 全家 永远 健康 幸福",
            "Zhùyuàn nǐmen quánjiā yǒngyuǎn jiànkāng xìngfú",
            "祝愿你们全家永远健康幸福。"
        ),
        make_match_pairs(
            "u56_s5_p1_q3", "u56_s5_p1_m3",
            [
                ("幸福", "xìngfú", "bahagia / kebahagiaan"),
                ("友情", "yǒuqíng", "persahabatan"),
                ("珍贵", "zhēnguì", "sangat berharga"),
                ("祝愿", "zhùyuàn", "mendoakan"),
            ]
        ),
        make_pinyin_keyboard("u56_s5_p1_q4", "幸福", "xìngfú", "kebahagiaan / bahagia", "xingfu"),
        make_sentence_builder(
            "u56_s5_p1_q5", "Apa yang Anda dengar?",
            "Persahabatan sejati adalah harta yang paling berharga dalam hidup.",
            "真诚 的 友情 是 人生 珍贵 的 财富",
            "Zhēnchéng de yǒuqíng shì rénshēng zhēnguì de cáifù",
            "真诚的友情是人生珍贵的财富。",
            is_listening=True
        ),
        make_sentence_choice(
            "u56_s5_p1_q6",
            "Hidup bersama keluarga membuat hatiku terasa sangat bahagia.",
            "和 家人 在 一起 我 感到 非常 幸福",
            "Hé jiārén zài yìqǐ wǒ gǎndào fēicháng xìngfú",
            "在 书店 看 杂志 他 觉得 十分 有趣",
            "Zài shūdiàn kàn zázhì tā juéde shífēn yǒuqù",
            "去 机场 接 朋友 我们 提前 半个 小时",
            "Qù jīchǎng jiē péngyou wǒmen tíqián bàngè xiǎoshí",
            "和家人在一起，我感到非常幸福。"
        ),
        make_picture_choice(
            "u56_s5_p1_q7", "友情", "yǒuqíng", "persahabatan", "u56_s5_p1_opt7",
            [
                ("persahabatan", "art_two_friends", True),
                ("tetangga", "art_rel_neighbor", False),
                ("piala", "art_trophy_celebration", False),
                ("rok", "art_cloth_skirt", False),
            ]
        ),
        make_pinyin_keyboard("u56_s5_p1_q8", "友情", "yǒuqíng", "persahabatan", "youqing"),
        make_sentence_builder(
            "u56_s5_p1_q9", "Susun kalimat berikut",
            "Meskipun jauh terpisah, persahabatan kami tidak pernah berubah.",
            "虽然 相隔 很远 但 友情 从未 改变",
            "Suīrán xiānggé hěnyuǎn dàn yǒuqíng cóngwèi gǎibiàn",
            "虽然相隔很远，但友情从未改变。"
        ),
        make_match_pairs(
            "u56_s5_p1_q10", "u56_s5_p1_m10",
            [
                ("幸福", "xìngfú", "bahagia"),
                ("友情", "yǒuqíng", "persahabatan"),
                ("财富", "cáifù", "harta kekayaan"),
                ("改变", "gǎibiàn", "berubah"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u56_s5_p2_q1", "友谊", "yǒuyì", "persahabatan erat", "u56_s5_p2_opt1",
            [
                ("persahabatan erat", "art_two_friends", True),
                ("kantor", "art_work_office", False),
                ("hujan", "art_weather_rain", False),
                ("mandi", "art_clean_bath", False),
            ]
        ),
        make_sentence_builder(
            "u56_s5_p2_q2", "Susun kalimat berikut",
            "Pertandingan olahraga ini mempererat persahabatan kedua sekolah.",
            "这次 比赛 增进 了 两校 的 友谊",
            "Zhècì bǐsài zēngjìn le liǎngxiào de yǒuyì",
            "这次比赛增进了两校的友谊。"
        ),
        make_match_pairs(
            "u56_s5_p2_q3", "u56_s5_p2_m3",
            [
                ("友谊", "yǒuyì", "persahabatan"),
                ("原谅", "yuánliàng", "memaafkan"),
                ("增进", "zēngjìn", "mempererat"),
                ("错误", "cuòwù", "kesalahan"),
            ]
        ),
        make_pinyin_keyboard("u56_s5_p2_q4", "友谊", "yǒuyì", "persahabatan", "youyi"),
        make_sentence_builder(
            "u56_s5_p2_q5", "Apa yang Anda dengar?",
            "Tolong maafkan kesalahan kecil yang saya perbuat kemarin.",
            "请 原谅 我 昨天 犯下 的 小 错误",
            "Qǐng yuánliàng wǒ zuótiān fànxià de xiǎo cuòwù",
            "请原谅我昨天犯下的小错误。",
            is_listening=True
        ),
        make_sentence_choice(
            "u56_s5_p2_q6",
            "Belajar saling memaafkan membuat persahabatan bertahan lebih lama.",
            "学会 互相 原谅 能 让 友谊 更 长久",
            "Xuéhuì hùxiāng yuánliàng néng ràng yǒuyì gèng chángjiǔ",
            "坚持 每天 锻炼 能 让 身体 更 强壮",
            "Jiānchí měitiān duànliàn néng ràng shēntǐ gèng qiángzhuàng",
            "认真 复习 功课 能 让 成绩 更 优秀",
            "Rènzhēn fùxí gōngkè néng ràng chéngjì gèng yōuxiù",
            "学会互相原谅能让友谊更长久。"
        ),
        make_picture_choice(
            "u56_s5_p2_q7", "原谅", "yuánliàng", "memaafkan", "u56_s5_p2_opt7",
            [
                ("memaafkan", "art_rel_care", True),
                ("jam", "art_time_clock", False),
                ("hotel", "art_tour_hotel", False),
                ("bunga", "art_nature_flower", False),
            ]
        ),
        make_pinyin_keyboard("u56_s5_p2_q8", "原谅", "yuánliàng", "memaafkan / mengampuni", "yuanliang"),
        make_sentence_builder(
            "u56_s5_p2_q9", "Susun kalimat berikut",
            "Dia dengan lapang dada memaafkan teman lamanya.",
            "他 大方 地 原谅 了 自己的 老 朋友",
            "Tā dàfang de yuánliàng le zìjǐde lǎo péngyou",
            "他大方地原谅了自己的老朋友。"
        ),
        make_match_pairs(
            "u56_s5_p2_q10", "u56_s5_p2_m10",
            [
                ("爱情", "àiqíng", "cinta"),
                ("幸福", "xìngfú", "bahagia"),
                ("友谊", "yǒuyì", "persahabatan"),
                ("原谅", "yuánliàng", "memaafkan"),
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
    file_path = os.path.join(base_dir, f"Bab56Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab56Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab56Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"

    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 56 Stage 1 to 5 data files generated successfully!")
