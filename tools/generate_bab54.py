#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 54 Kotlin Data Files (Stage 1 to Stage 5)
BAB 54: Modalitas, Derajat Kepastian & Ekspresi Sikap (能愿助词、情态副词与确证语气)
Follows docs/EXERCISE_CONTRACT.md strictly:
- Rule 10: Listening exercises ("Apa yang Anda dengar?") must have illustrationRes = 0
- Rule 13: Zero emoji (""), zero generic placeholders (ic_target, ic_crown, ic_book, ic_cap, ic_coin)
- Rule 14: Use 2D cartoon expressive illustrations (art_*) and semantic icons
- Exact 1-to-1 token symmetry between targetHanzi and targetPinyin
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
# STAGE 1: Keharusan Mutlak, Kewajiban Moral & Mesti (必须, 应该, 该, 得)
# =========================================================================
stages[1] = {
    "p1": [
        # 1. Picture Choice: 必须
        make_picture_choice(
            "u54_s1_p1_q1", "必须", "bìxū", "harus wajib", "u54_s1_p1_opt1",
            [
                ("harus wajib", "ic_mod_must", True),
                ("dokter", "art_person_dokter", False),
                ("rumah", "art_fam_home", False),
                ("hujan", "ic_weather_rain", False),
            ]
        ),
        # 2. Sentence Builder: 必须
        make_sentence_builder(
            "u54_s1_p1_q2", "Susun kalimat berikut",
            "Masuk laboratorium kimia harus memakai kacamata pelindung.",
            "进入 化学 实验室 必须 佩戴 防护 眼镜 。",
            "Jìnrù huàxué shíyànshì bìxū pèidài fánghù yǎnjìng .",
            "进入化学实验重地必须严格佩戴专业的防护目镜和实验服。"
        ),
        # 3. Match Pairs: 必须 & 应该
        make_match_pairs(
            "u54_s1_p1_q3", "u54_s1_p1_m3",
            [
                ("必须", "bìxū", "harus wajib"),
                ("应该", "yīnggāi", "seharusnya"),
                ("环境", "huánjìng", "lingkungan"),
                ("卫生", "wèishēng", "kebersihan"),
            ]
        ),
        # 4. Pinyin Keyboard: 必须
        make_pinyin_keyboard("u54_s1_p1_q4", "必须", "bìxū", "harus / wajib mutlak", "bixu"),
        # 5. Listening Sentence Builder (Rule 10: illustrationRes = 0): 应该
        make_sentence_builder(
            "u54_s1_p1_q5", "Apa yang Anda dengar?",
            "Kita semua seharusnya aktif menjaga kebersihan lingkungan umum.",
            "我们 大家 都 应该 维护 公共 卫生 。",
            "Wǒmen dàjiā dōu yīnggāi wéihù gōnggòng wèishēng .",
            "作为集体中的一员，我们大家都应该主动维护公共环境卫生。",
            is_listening=True
        ),
        # 6. Sentence Choice: 应该
        make_sentence_choice(
            "u54_s1_p1_q6",
            "Sebagai pelajar, kamu seharusnya mematuhi peraturan sekolah.",
            "作为 学生 ， 你 应该 遵守 学校 规定 。",
            "Zuòwéi xuésheng , nǐ yīnggāi zūnshǒu xuéxiào guīdìng .",
            "作为 邻居 ， 他 常常 参观 公园 景色 。",
            "Zuòwéi línjū , tā chángcháng cānguān gōngyuán jǐngsè .",
            "作为 客人 ， 她 准备 购买 新鲜 水果 。",
            "Zuòwéi kèrén , tā zhǔnbèi gòumǎi xīnxiān shuǐguǒ .",
            "作为学生，你应该遵守学校规定。"
        ),
        # 7. Picture Choice: 应该
        make_picture_choice(
            "u54_s1_p1_q7", "应该", "yīnggāi", "seharusnya", "u54_s1_p1_opt7",
            [
                ("seharusnya", "ic_mod_correct", True),
                ("dilarang", "ic_mod_forbidden", False),
                ("anak laki-laki", "art_child_boy", False),
                ("jam", "ic_clock_analog", False),
            ]
        ),
        # 8. Pinyin Keyboard: 应该
        make_pinyin_keyboard("u54_s1_p1_q8", "应该", "yīnggāi", "seharusnya / sepatutnya", "yinggai"),
        # 9. Sentence Builder: 必须
        make_sentence_builder(
            "u54_s1_p1_q9", "Susun kalimat berikut",
            "Semua peserta ujian harus menyerahkan kertas tepat waktu.",
            "所有 考生 必须 按时 交卷 。",
            "Suǒyǒu kǎoshēng bìxū ànshí jiāojuàn .",
            "所有考生必须按时交卷。"
        ),
        # 10. Match Pairs Review
        make_match_pairs(
            "u54_s1_p1_q10", "u54_s1_p1_m10",
            [
                ("必须", "bìxū", "wajib mutlak"),
                ("应该", "yīnggāi", "sepatutnya"),
                ("遵守", "zūnshǒu", "mematuhi"),
                ("按时", "ànshí", "tepat waktu"),
            ]
        ),
    ],
    "p2": [
        # 1. Picture Choice: 该
        make_picture_choice(
            "u54_s1_p2_q1", "该", "gāi", "sudah waktunya", "u54_s1_p2_opt1",
            [
                ("sudah waktunya", "ic_calendar_clock", True),
                ("guru", "art_person_guru", False),
                ("kakek", "art_fam_grandfather", False),
                ("salju", "ic_weather_snow", False),
            ]
        ),
        # 2. Sentence Builder: 该
        make_sentence_builder(
            "u54_s1_p2_q2", "Susun kalimat berikut",
            "Sudah pukul dua belas, kita waktunya pulang makan siang.",
            "已经 十二点 了 ， 大家 该 回家 吃 午饭 了 。",
            "Yǐjīng shíèrdiǎn le , dàjiā gāi huíjiā chī wǔfàn le .",
            "墙上的时钟已经敲响了整整十二下，大家该收拾书包回家吃午饭了。"
        ),
        # 3. Match Pairs: 该 & 得
        make_match_pairs(
            "u54_s1_p2_q3", "u54_s1_p2_m3",
            [
                ("该", "gāi", "sepatutnya / giliran"),
                ("得", "děi", "harus / mesti"),
                ("会议", "huìyì", "rapat pertemuan"),
                ("休息", "xiūxi", "beristirahat"),
            ]
        ),
        # 4. Pinyin Keyboard: 该
        make_pinyin_keyboard("u54_s1_p2_q4", "该", "gāi", "sepatutnya / giliran tiba", "gai"),
        # 5. Listening Sentence Builder (Rule 10): 得
        make_sentence_builder(
            "u54_s1_p2_q5", "Apa yang Anda dengar?",
            "Besok pagi ada rapat, malam ini saya mesti istirahat awal.",
            "明天 早上 有 会议 ， 我 今晚 得 早点 休息 。",
            "Míngtiān zǎoshang yǒu huìyì , wǒ jīnwǎn děi zǎodiǎn xiūxi .",
            "明天清晨有跨洋国际会议，我今晚无论如何都得抓紧早点休息。",
            is_listening=True
        ),
        # 6. Sentence Choice: 得
        make_sentence_choice(
            "u54_s1_p2_q6",
            "Kereta segera berangkat, kita mesti berjalan lebih cepat.",
            "火车 快 开 了 ， 我们 得 走 快 一点 。",
            "Huǒchē kuài kāi le , wǒmen děi zǒu kuài yìdiǎn .",
            "天气 很 暖和 ， 大家 想 去 郊外 散步 。",
            "Tiānqì hěn nuǎnhuo , dàjiā xiǎng qù jiāowài sànbù .",
            "电影 刚 结束 ， 观众 正 慢慢 离开 影院 。",
            "Diànyǐng gāng jiéshù , guānzhòng zhèng mànmàn líkāi yǐngyuàn .",
            "火车快开了，我们得走快一点。"
        ),
        # 7. Picture Choice: 得
        make_picture_choice(
            "u54_s1_p2_q7", "得", "děi", "mesti", "u54_s1_p2_opt7",
            [
                ("mesti", "ic_work_clipboard_task", True),
                ("murid", "art_person_murid", False),
                ("kereta", "ic_trans_train", False),
                ("nenek", "art_fam_grandmother", False),
            ]
        ),
        # 8. Pinyin Keyboard: 得
        make_pinyin_keyboard("u54_s1_p2_q8", "得", "děi", "harus / mesti (ragam lisan)", "dei"),
        # 9. Sentence Builder: 该
        make_sentence_builder(
            "u54_s1_p2_q9", "Susun kalimat berikut",
            "Sekarang tiba giliran kamu naik panggung berpidato.",
            "现在 该 你 上台 演讲 了 。",
            "Xiànzài gāi nǐ shàngtái yǎnjiǎng le .",
            "现在该你上台演讲了。"
        ),
        # 10. Match Pairs Review Stage 1
        make_match_pairs(
            "u54_s1_p2_q10", "u54_s1_p2_m10",
            [
                ("必须", "bìxū", "harus wajib"),
                ("应该", "yīnggāi", "seharusnya"),
                ("该", "gāi", "tiba giliran"),
                ("得", "děi", "mesti"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Kepastian Tegas, Estimasi Derajat & Kepastian Mutlak (当然, 大概, 几乎, 一定)
# =========================================================================
stages[2] = {
    "p1": [
        # 1. Picture Choice: 当然
        make_picture_choice(
            "u54_s2_p1_q1", "当然", "dāngrán", "tentu saja", "u54_s2_p1_opt1",
            [
                ("tentu saja", "ic_mod_allow", True),
                ("dingin", "ic_weather_cold", False),
                ("anak perempuan", "art_child_girl", False),
                ("rumah", "art_fam_home", False),
            ]
        ),
        # 2. Sentence Builder: 当然
        make_sentence_builder(
            "u54_s2_p1_q2", "Susun kalimat berikut",
            "Berbakti kepada orang tua tentu saja hal yang sangat wajar.",
            "孝敬 父母 当然 是 应该 的 。",
            "Xiàojìng fùmǔ dāngrán shì yīnggāi de .",
            "父母付出了辛勤的汗水抚育我们长大，孝敬长辈当然是天经地义的。"
        ),
        # 3. Match Pairs: 当然 & 大概
        make_match_pairs(
            "u54_s2_p1_q3", "u54_s2_p1_m3",
            [
                ("当然", "dāngrán", "tentu saja"),
                ("大概", "dàgài", "kira-kira"),
                ("高铁", "gāotiě", "kereta cepat"),
                ("小时", "xiǎoshí", "jam durasi"),
            ]
        ),
        # 4. Pinyin Keyboard: 当然
        make_pinyin_keyboard("u54_s2_p1_q4", "当然", "dāngrán", "tentu saja / sudah barang tentu", "dangran"),
        # 5. Listening Sentence Builder (Rule 10): 大概
        make_sentence_builder(
            "u54_s2_p1_q5", "Apa yang Anda dengar?",
            "Naik kereta cepat ke ibu kota provinsi kira-kira perlu satu jam.",
            "坐 高铁 去 省城 ， 大概 需要 一个 小时 。",
            "Zuò gāotiě qù shěngchéng , dàgài xūyào yígè xiǎoshí .",
            "从这所大学乘坐高速铁路线路前往省城，大概需要花费一个小时。",
            is_listening=True
        ),
        # 6. Sentence Choice: 大概
        make_sentence_choice(
            "u54_s2_p1_q6",
            "Ruang rapat ini kira-kira dapat menampung lima puluh orang.",
            "这个 会议室 大概 能 坐 五十 个人 。",
            "Zhège huìyìshì dàgài néng zuò wǔshí gèrén .",
            "这间 图书馆 每天 早上 八点 准时 开门 。",
            "Zhèjiān túshūguǎn měitiān zǎoshang bādiǎn zhǔnshí kāimén .",
            "那位 经理 刚刚 结束 电话 立刻 出发 。",
            "Nàwèi jīnglǐ gānggāng jiéshù diànhuà lìkè chūfā .",
            "这个会议室大概能坐五十个人。"
        ),
        # 7. Picture Choice: 大概
        make_picture_choice(
            "u54_s2_p1_q7", "大概", "dàgài", "kira-kira", "u54_s2_p1_opt7",
            [
                ("kira-kira", "ic_gram_compare_scale", True),
                ("piala", "ic_trophy_celebration", False),
                ("tetangga", "art_rel_neighbor", False),
                ("hujan", "ic_weather_raining", False),
            ]
        ),
        # 8. Pinyin Keyboard: 大概
        make_pinyin_keyboard("u54_s2_p1_q8", "大概", "dàgài", "kira-kira / kemungkinan besar", "dagai"),
        # 9. Sentence Builder: 当然
        make_sentence_builder(
            "u54_s2_p1_q9", "Susun kalimat berikut",
            "Tentu saja saya bersedia membantu kamu menyelesaikan tugas ini.",
            "我 当然 愿意 帮助 你 完成 任务 。",
            "Wǒ dāngrán yuànyì bāngzhù nǐ wánchéng rènwu .",
            "我当然愿意帮助你完成任务。"
        ),
        # 10. Match Pairs Review
        make_match_pairs(
            "u54_s2_p1_q10", "u54_s2_p1_m10",
            [
                ("当然", "dāngrán", "sudah tentu"),
                ("大概", "dàgài", "perkiraan"),
                ("愿意", "yuànyì", "bersedia"),
                ("任务", "rènwu", "tugas misi"),
            ]
        ),
    ],
    "p2": [
        # 1. Picture Choice: 几乎
        make_picture_choice(
            "u54_s2_p2_q1", "几乎", "jīhū", "hampir saja", "u54_s2_p2_opt1",
            [
                ("hampir saja", "ic_gram_degree_speedometer", True),
                ("wajah", "art_body_face", False),
                ("guru", "art_person_guru", False),
                ("pasangan", "art_rel_couple", False),
            ]
        ),
        # 2. Sentence Builder: 几乎
        make_sentence_builder(
            "u54_s2_p2_q2", "Susun kalimat berikut",
            "Setelah berjalan kaki seharian, mereka lelah hingga hampir tak sanggup melangkah.",
            "走 了 一整天 ， 大家 累 得 几乎 走不动 了 。",
            "Zǒu le yìzhěngtiān , dàjiā lèi de jīhū zǒubudòng le .",
            "经过一整天马不停蹄的徒步拉练，全连战士累得几乎走不动路了。"
        ),
        # 3. Match Pairs: 几乎 & 一定
        make_match_pairs(
            "u54_s2_p2_q3", "u54_s2_p2_m3",
            [
                ("几乎", "jīhū", "hampir / nyaris"),
                ("一定", "yídìng", "pasti / tentu"),
                ("目标", "mùbiāo", "tujuan target"),
                ("实现", "shíxiàn", "terwujud"),
            ]
        ),
        # 4. Pinyin Keyboard: 几乎
        make_pinyin_keyboard("u54_s2_p2_q4", "几乎", "jīhū", "hampir / nyaris saja", "jihu"),
        # 5. Listening Sentence Builder (Rule 10): 一定
        make_sentence_builder(
            "u54_s2_p2_q5", "Apa yang Anda dengar?",
            "Asalkan kita bersatu maju bersama, harapan kita pasti terwujud.",
            "只要 大家 团结 前进 ， 愿望 就 一定 能 实现 。",
            "Zhǐyào dàjiā tuánjié qiánjìn , yuànwàng jiù yídìng néng shíxiàn .",
            "只要大家紧密团结奔着共同目标前进，我们的愿望就一定能实现。",
            is_listening=True
        ),
        # 6. Sentence Choice: 一定
        make_sentence_choice(
            "u54_s2_p2_q6",
            "Kamu pasti bisa lulus ujian bahasa Mandarin kali ini.",
            "你 一定 能 通过 这次 汉语 考试 。",
            "Nǐ yídìng néng tōngguò zhècì Hànyǔ kǎoshì .",
            "我 昨天 在 书店 买 了 两本 词典 。",
            "Wǒ zuótiān zài shūdiàn mǎi le liǎngběn cídiǎn .",
            "她 每天 下午 练习 钢琴 一个 小时 。",
            "Tā měitiān xiàwǔ liànxí gāngqín yígè xiǎoshí .",
            "你一定能通过这次汉语考试。"
        ),
        # 7. Picture Choice: 一定
        make_picture_choice(
            "u54_s2_p2_q7", "一定", "yídìng", "pasti", "u54_s2_p2_opt7",
            [
                ("pasti", "ic_eval_mastery_trophy", True),
                ("peduli", "art_rel_care", False),
                ("dokter", "art_person_dokter", False),
                ("anak", "art_child_boy", False),
            ]
        ),
        # 8. Pinyin Keyboard: 一定
        make_pinyin_keyboard("u54_s2_p2_q8", "一定", "yídìng", "pasti / tentu / tertentu", "yiding"),
        # 9. Sentence Builder: 几乎
        make_sentence_builder(
            "u54_s2_p2_q9", "Susun kalimat berikut",
            "Hampir semua murid di kelas kami suka mendengarkan cerita.",
            "我们 班 几乎 所有 同学 都 喜欢 听 故事 。",
            "Wǒmen bān jīhū suǒyǒu tóngxué dōu xǐhuan tīng gùshi .",
            "我们班几乎所有同学都喜欢听故事。"
        ),
        # 10. Match Pairs Review Stage 2
        make_match_pairs(
            "u54_s2_p2_q10", "u54_s2_p2_m10",
            [
                ("当然", "dāngrán", "tentu saja"),
                ("大概", "dàgài", "kira-kira"),
                ("几乎", "jīhū", "hampir saja"),
                ("一定", "yídìng", "pasti tentu"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Opsi Terbaik, Urutan Terakhir & Kebutuhan Esensial (最好, 最后, 需要, 不用)
# =========================================================================
stages[3] = {
    "p1": [
        # 1. Picture Choice: 最好
        make_picture_choice(
            "u54_s3_p1_q1", "最好", "zuìhǎo", "sebaiknya", "u54_s3_p1_opt1",
            [
                ("sebaiknya", "ic_gram_superlative_podium", True),
                ("hujan", "ic_weather_rain", False),
                ("rumah", "art_fam_home", False),
                ("murid", "art_person_murid", False),
            ]
        ),
        # 2. Sentence Builder: 最好
        make_sentence_builder(
            "u54_s3_p1_q2", "Susun kalimat berikut",
            "Sore mungkin turun hujan, sebelum keluar sebaiknya bawa payung.",
            "下午 可能 下雨 ， 出门 前 最好 带 把 伞 。",
            "Xiàwǔ kěnéng xiàyǔ , chūmén qián zuìhǎo dài bǎ sǎn .",
            "天气预报提示午后可能有雷暴雨，出门前最好随身备上一把折叠伞。"
        ),
        # 3. Match Pairs: 最好 & 最后
        make_match_pairs(
            "u54_s3_p1_q3", "u54_s3_p1_m3",
            [
                ("最好", "zuìhǎo", "sebaiknya"),
                ("最后", "zuìhòu", "terakhir"),
                ("比赛", "bǐsài", "perlombaan"),
                ("名单", "míngdān", "daftar nama"),
            ]
        ),
        # 4. Pinyin Keyboard: 最好
        make_pinyin_keyboard("u54_s3_p1_q4", "最好", "zuìhǎo", "sebaiknya / opsi terbaik", "zuihao"),
        # 5. Listening Sentence Builder (Rule 10): 最后
        make_sentence_builder(
            "u54_s3_p1_q5", "Apa yang Anda dengar?",
            "Pada sesi terakhir lomba pidato, juri membacakan daftar pemenang.",
            "在 比赛 的 最后 环节 ， 评委 宣读 了 获奖 名单 。",
            "Zài bǐsài de zuìhòu huánjié , píngwěi xuāndú le huòjiǎng míngdān .",
            "在演讲比赛的最后环节，评委会主席上台宣读了特等奖获得者名单。",
            is_listening=True
        ),
        # 6. Sentence Choice: 最后
        make_sentence_choice(
            "u54_s3_p1_q6",
            "Setelah berdiskusi panjang, akhirnya kami menemukan cara yang bagus.",
            "讨论 了 很久 ， 我们 最后 找到 了 好 办法 。",
            "Tǎolùn le hěnjiǔ , wǒmen zuìhòu zhǎodào le hǎo bànfǎ .",
            "准备 了 半天 ， 他们 提前 到达 了 火车站 。",
            "Zhǔnbèi le bàntiān , tāmen tíqián dàodá le huǒchēzhàn .",
            "休息 了 片刻 ， 大家 继续 参观 了 博物馆 。",
            "Xiūxi le piànkè , dàjiā jìxù cānguān le bówùguǎn .",
            "讨论了很久，我们最后找到了好办法。"
        ),
        # 7. Picture Choice: 最后
        make_picture_choice(
            "u54_s3_p1_q7", "最后", "zuìhòu", "terakhir", "u54_s3_p1_opt7",
            [
                ("terakhir", "ic_gram_timeline_future", True),
                ("guru", "art_person_guru", False),
                ("cerah", "ic_weather_sunny_clear", False),
                ("anak perempuan", "art_child_girl", False),
            ]
        ),
        # 8. Pinyin Keyboard: 最后
        make_pinyin_keyboard("u54_s3_p1_q8", "最后", "zuìhòu", "terakhir / paling akhir", "zuihou"),
        # 9. Sentence Builder: 最好
        make_sentence_builder(
            "u54_s3_p1_q9", "Susun kalimat berikut",
            "Ketika kamu sedang flu, sebaiknya minum lebih banyak air hangat.",
            "感冒 的 时候 ， 最好 多 喝 热水 。",
            "Gǎnmào de shíhou , zuìhǎo duō hē rèshuǐ .",
            "感冒的时候，最好多喝热水。"
        ),
        # 10. Match Pairs Review
        make_match_pairs(
            "u54_s3_p1_q10", "u54_s3_p1_m10",
            [
                ("最好", "zuìhǎo", "opsi terbaik"),
                ("最后", "zuìhòu", "paling akhir"),
                ("感冒", "gǎnmào", "masuk angin"),
                ("办法", "bànfǎ", "cara solusi"),
            ]
        ),
    ],
    "p2": [
        # 1. Picture Choice: 需要
        make_picture_choice(
            "u54_s3_p2_q1", "需要", "xūyào", "membutuhkan", "u54_s3_p2_opt1",
            [
                ("membutuhkan", "art_rel_care", True),
                ("kakek", "art_fam_grandfather", False),
                ("salju", "ic_weather_snow", False),
                ("jam", "ic_clock_analog", False),
            ]
        ),
        # 2. Sentence Builder: 需要
        make_sentence_builder(
            "u54_s3_p2_q2", "Susun kalimat berikut",
            "Sekolah dasar di desa ini sangat membutuhkan guru bahasa Inggris.",
            "这所 乡村 小学 急切 需要 英语 老师 。",
            "Zhèsuǒ xiāngcūn xiǎoxué jíqiè xūyào Yīngyǔ lǎoshī .",
            "这所乡村希望小学目前急切需要补充一批富有爱心的英语支教老师。"
        ),
        # 3. Match Pairs: 需要 & 不用
        make_match_pairs(
            "u54_s3_p2_q3", "u54_s3_p2_m3",
            [
                ("需要", "xūyào", "membutuhkan"),
                ("不用", "búyòng", "tidak perlu"),
                ("阳光", "yángguāng", "sinar matahari"),
                ("大衣", "dàyī", "mantel tebal"),
            ]
        ),
        # 4. Pinyin Keyboard: 需要
        make_pinyin_keyboard("u54_s3_p2_q4", "需要", "xūyào", "membutuhkan / keperluan", "xuyao"),
        # 5. Listening Sentence Builder (Rule 10): 不用
        make_sentence_builder(
            "u54_s3_p2_q5", "Apa yang Anda dengar?",
            "Hari ini sinar matahari hangat, keluar berjalan tidak usah pakai mantel tebal.",
            "今天 阳光 很 温暖 ， 出门 不用 穿 厚 大衣 。",
            "Jīntiān yángguāng hěn wēnnuǎn , chūmén búyòng chuān hòu dàyī .",
            "今天早晨外面阳光非常温暖明朗，出门散步不用裹厚重的大衣了。",
            is_listening=True
        ),
        # 6. Sentence Choice: 不用
        make_sentence_choice(
            "u54_s3_p2_q6",
            "Kamu tidak usah khawatir, masalah ini sudah teratasi dengan baik.",
            "你 不用 担心 ， 这件 事 已经 解决 了 。",
            "Nǐ búyòng dānxīn , zhèjiàn shì yǐjīng jiějué le .",
            "她 非常 开心 ， 那个 包裹 终于 收到 了 。",
            "Tā fēicháng kāixīn , nàge bāoguǒ zhōngyú shōudào le .",
            "他 正在 准备 ， 明天 演讲 马上 开始 了 。",
            "Tā zhèngzài zhǔnbèi , míngtiān yǎnjiǎng mǎshàng kāishǐ le .",
            "你不用担心，这件事已经解决了。"
        ),
        # 7. Picture Choice: 不用
        make_picture_choice(
            "u54_s3_p2_q7", "不用", "búyòng", "tidak perlu", "u54_s3_p2_opt7",
            [
                ("tidak perlu", "ic_mod_dont", True),
                ("wajib", "ic_mod_must", False),
                ("dokter", "art_person_dokter", False),
                ("rumah", "art_fam_home", False),
            ]
        ),
        # 8. Pinyin Keyboard: 不用
        make_pinyin_keyboard("u54_s3_p2_q8", "不用", "búyòng", "tidak perlu / tidak usah", "buyong"),
        # 9. Sentence Builder: 需要
        make_sentence_builder(
            "u54_s3_p2_q9", "Susun kalimat berikut",
            "Belajar bahasa asing membutuhkan kesabaran dan latihan harian.",
            "学习 外语 需要 耐心 和 每天 练习 。",
            "Xuéxí wàiyǔ xūyào nàixīn hé měitiān liànxí .",
            "学习外语需要耐心和每天练习。"
        ),
        # 10. Match Pairs Review Stage 3
        make_match_pairs(
            "u54_s3_p2_q10", "u54_s3_p2_m10",
            [
                ("最好", "zuìhǎo", "sebaiknya"),
                ("最后", "zuìhòu", "terakhir"),
                ("需要", "xūyào", "membutuhkan"),
                ("不用", "búyòng", "tidak usah"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Resolusi Solutif, Eksplorasi Cara & Kaidah Tujuan (怎么办, 怎样, 为, 为了)
# =========================================================================
stages[4] = {
    "p1": [
        # 1. Picture Choice: 怎么办
        make_picture_choice(
            "u54_s4_p1_q1", "怎么办", "zěnmebàn", "bagaimana caranya", "u54_s4_p1_opt1",
            [
                ("bagaimana caranya", "ic_etq_question", True),
                ("kantor", "ic_work_office_building", False),
                ("anak laki-laki", "art_child_boy", False),
                ("nenek", "art_fam_grandmother", False),
            ]
        ),
        # 2. Sentence Builder: 怎么办
        make_sentence_builder(
            "u54_s4_p1_q2", "Susun kalimat berikut",
            "Kartu ujian tiba-tiba tidak ketemu, sekarang harus berbuat apa?",
            "准考证 突然 找不到了 ， 现在 该 怎么办 ？",
            "Zhǔnkǎozhèng tūrán zhǎobudàole , xiànzài gāi zěnmebàn ?",
            "考试准考证突然找不到了，大家快帮小李想想现在该怎么办才好。"
        ),
        # 3. Match Pairs: 怎么办 & 怎样
        make_match_pairs(
            "u54_s4_p1_q3", "u54_s4_p1_m3",
            [
                ("怎么办", "zěnmebàn", "harus berbuat apa"),
                ("怎样", "zěnyàng", "bagaimana"),
                ("项目", "xiàngmù", "proyek"),
                ("高效", "gāoxiào", "efisien tinggi"),
            ]
        ),
        # 4. Pinyin Keyboard: 怎么办
        make_pinyin_keyboard("u54_s4_p1_q4", "怎么办", "zěnme bàn", "bagaimana caranya / harus berbuat apa", "zenmeban"),
        # 5. Listening Sentence Builder (Rule 10): 怎样
        make_sentence_builder(
            "u54_s4_p1_q5", "Apa yang Anda dengar?",
            "Silakan laporkan bagaimana agar proyek bisa maju lebih efisien.",
            "请 汇报 一下 怎样 才能 高效 推进 项目 。",
            "Qǐng huìbào yíxià zěnyàng cáinéng gāoxiào tuījìn xiàngmù .",
            "请各位组长结合实际工作，汇报一下怎样才能更高效地推进项目。",
            is_listening=True
        ),
        # 6. Sentence Choice: 怎样
        make_sentence_choice(
            "u54_s4_p1_q6",
            "Bagaimana cara meningkatkan kemampuan menyimak bahasa Mandarin?",
            "怎样 才能 提高 汉语 听力 水平 ？",
            "Zěnyàng cáinéng tígāo Hànyǔ tīnglì shuǐpíng ?",
            "哪位 老师 负责 教授 书法 课程 ？",
            "Nǎwèi lǎoshī fùzé jiāoshòu shūfǎ kèchéng ?",
            "什么时候 我们 出发 参观 历史 馆 ？",
            "Shénmeshíhou wǒmen chūfā cānguān lìshǐ guǎn ?",
            "怎样才能提高汉语听力水平？"
        ),
        # 7. Picture Choice: 怎样
        make_picture_choice(
            "u54_s4_p1_q7", "怎样", "zěnyàng", "bagaimana", "u54_s4_p1_opt7",
            [
                ("bagaimana", "ic_log_question_why", True),
                ("pasangan", "art_rel_couple", False),
                ("hujan", "ic_weather_rain", False),
                ("piala", "ic_trophy_celebration", False),
            ]
        ),
        # 8. Pinyin Keyboard: 怎样
        make_pinyin_keyboard("u54_s4_p1_q8", "怎样", "zěnyàng", "bagaimana / seperti apa", "zenyang"),
        # 9. Sentence Builder: 怎么办
        make_sentence_builder(
            "u54_s4_p1_q9", "Susun kalimat berikut",
            "Jika besok pagi turun hujan deras, kita harus bagaimana?",
            "如果 明天 下 大雨 ， 我们 怎么办 ？",
            "Rúguǒ míngtiān xià dàyǔ , wǒmen zěnmebàn ?",
            "如果明天下大雨，我们怎么办？"
        ),
        # 10. Match Pairs Review
        make_match_pairs(
            "u54_s4_p1_q10", "u54_s4_p1_m10",
            [
                ("怎么办", "zěnmebàn", "bagaimana caranya"),
                ("怎样", "zěnyàng", "seperti apa"),
                ("提高", "tígāo", "meningkatkan"),
                ("听力", "tīnglì", "kemampuan simak"),
            ]
        ),
    ],
    "p2": [
        # 1. Picture Choice: 为
        make_picture_choice(
            "u54_s4_p2_q1", "为", "wèi", "demi untuk", "u54_s4_p2_opt1",
            [
                ("demi untuk", "ic_log_cause_effect", True),
                ("tetangga", "art_rel_neighbor", False),
                ("dingin", "ic_weather_cold", False),
                ("jam", "ic_calendar_clock", False),
            ]
        ),
        # 2. Sentence Builder: 为
        make_sentence_builder(
            "u54_s4_p2_q2", "Susun kalimat berikut",
            "Generasi muda patut menyumbangkan kebijaksanaan demi perdamaian dunia.",
            "年轻人 应该 为 世界 和平 贡献 智慧 。",
            "Niánqīngrén yīnggāi wèi shìjiè hépíng gòngxiàn zhìhuì .",
            "年轻一代应当立志为国家繁荣富强和世界和平贡献青春智慧。"
        ),
        # 3. Match Pairs: 为 & 为了
        make_match_pairs(
            "u54_s4_p2_q3", "u54_s4_p2_m3",
            [
                ("为", "wèi", "demi / untuk"),
                ("为了", "wèile", "guna mencapai tujuan"),
                ("科研", "kēyán", "riset ilmiah"),
                ("和平", "hépíng", "perdamaian"),
            ]
        ),
        # 4. Pinyin Keyboard: 为
        make_pinyin_keyboard("u54_s4_p2_q4", "为", "wèi", "demi / untuk / karena", "wei"),
        # 5. Listening Sentence Builder (Rule 10): 为了
        make_sentence_builder(
            "u54_s4_p2_q5", "Apa yang Anda dengar?",
            "Demi menuntaskan kendala riset tepat waktu, tim terus bekerja di laboratorium.",
            "为了 按时 完成 科研 任务 ， 团队 在 实验室 奋战 。",
            "Wèile ànshí wánchéng kēyán rènwu , tuánduì zài shíyànshì fènzhàn .",
            "为了按时攻下科研难关，项目攻坚组连续在实验室奋战了几个通宵。",
            is_listening=True
        ),
        # 6. Sentence Choice: 为了
        make_sentence_choice(
            "u54_s4_p2_q6",
            "Demi menjaga kesehatan tubuh, dia berolahraga setiap pagi.",
            "为了 保持 身体 健康 ， 他 每天 早上 锻炼 。",
            "Wèile bǎochí shēntǐ jiànkāng , tā měitiān zǎoshang duànliàn .",
            "因为 今天 道路 拥堵 ， 公共 汽车 晚点 到达 。",
            "Yīnwèi jīntiān dàolù yōngdǔ , gōnggòng qìchē wǎndiǎn dàodá .",
            "除了 周末 上课 以外 ， 她 还 参加 绘画 社团 。",
            "Chúle zhōumò shàngkè yǐwài , tā hái cānjiā huìhuà shètuán .",
            "为了保持身体健康，他每天早上锻炼。"
        ),
        # 7. Picture Choice: 为了
        make_picture_choice(
            "u54_s4_p2_q7", "为了", "wèile", "guna tujuan", "u54_s4_p2_opt7",
            [
                ("guna tujuan", "ic_edu_study", True),
                ("wajah", "art_body_face", False),
                ("kakek", "art_fam_grandfather", False),
                ("hujan", "ic_weather_raining", False),
            ]
        ),
        # 8. Pinyin Keyboard: 为了
        make_pinyin_keyboard("u54_s4_p2_q8", "为了", "wèile", "demi / guna mencapai tujuan", "weile"),
        # 9. Sentence Builder: 为
        make_sentence_builder(
            "u54_s4_p2_q9", "Susun kalimat berikut",
            "Kami semua merasa sangat bangga atas keberhasilanmu.",
            "我们 都 为 你 的 成功 感到 骄傲 。",
            "Wǒmen dōu wèi nǐ de chénggōng gǎndào jiāoào .",
            "我们都为你的成功感到骄傲。"
        ),
        # 10. Match Pairs Review Stage 4
        make_match_pairs(
            "u54_s4_p2_q10", "u54_s4_p2_m10",
            [
                ("怎么办", "zěnmebàn", "bagaimana caranya"),
                ("怎样", "zěnyàng", "bagaimana"),
                ("为", "wèi", "demi untuk"),
                ("为了", "wèile", "guna tujuan"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Kaidah Rujukan, Analogi Teladan, Batas Atas & Evaluasi Bab 54 (根据, 比如, 遍, 以上)
# =========================================================================
stages[5] = {
    "p1": [
        # 1. Picture Choice: 根据
        make_picture_choice(
            "u54_s5_p1_q1", "根据", "gēnjù", "berdasarkan", "u54_s5_p1_opt1",
            [
                ("berdasarkan", "ic_story_search", True),
                ("murid", "art_person_murid", False),
                ("anak perempuan", "art_child_girl", False),
                ("cerah", "ic_weather_sunny_clear", False),
            ]
        ),
        # 2. Sentence Builder: 根据
        make_sentence_builder(
            "u54_s5_p1_q2", "Susun kalimat berikut",
            "Silakan jawab pertanyaan berikut berdasarkan konteks bacaan teks.",
            "请 根据 课文 内容 回答 以下 问题 。",
            "Qǐng gēnjù kèwén nèiróng huídá yǐxià wèntí .",
            "请各位同学校准字音，根据课文上下文严密语境回答以下思考题。"
        ),
        # 3. Match Pairs: 根据 & 比如
        make_match_pairs(
            "u54_s5_p1_q3", "u54_s5_p1_m3",
            [
                ("根据", "gēnjù", "berdasarkan pada"),
                ("比如", "bǐrú", "misalnya / contohnya"),
                ("美食", "měishí", "kuliner lezat"),
                ("烤鸭", "kǎoyā", "bebek panggang"),
            ]
        ),
        # 4. Pinyin Keyboard: 根据
        make_pinyin_keyboard("u54_s5_p1_q4", "根据", "gēnjù", "berdasarkan pada / landasan", "genju"),
        # 5. Listening Sentence Builder (Rule 10): 比如
        make_sentence_builder(
            "u54_s5_p1_q5", "Apa yang Anda dengar?",
            "Banyak kuliner tradisional sangat disukai, misalnya bebek panggang Beijing.",
            "很多 传统 美食 很 受欢迎 ， 比如 北京 烤鸭 。",
            "Hěnduō chuántǒng měishí hěn shòuhuānyíng , bǐrú Běijīng kǎoyā .",
            "很多传统东方美食深受外国朋友青睐，比如北京烤鸭和天津包子。",
            is_listening=True
        ),
        # 6. Sentence Choice: 比如
        make_sentence_choice(
            "u54_s5_p1_q6",
            "Dia punya banyak hobi, misalnya membaca buku dan mendaki gunung.",
            "他 有 很多 爱好 ， 比如 看书 和 爬山 。",
            "Tā yǒu hěnduō àihào , bǐrú kànshū hé páshān .",
            "我 每天 骑车 上班 ， 大概 需要 二十 分钟 。",
            "Wǒ měitiān qíchē shàngbān , dàgài xūyào èrshí fēnzhōng .",
            "大家 应该 珍惜 时间 ， 认真 复习 功课 。",
            "Dàjiā yīnggāi zhēnxī shíjiān , rènzhēn fùxí gōngkè .",
            "他有很多爱好，比如看书和爬山。"
        ),
        # 7. Picture Choice: 比如
        make_picture_choice(
            "u54_s5_p1_q7", "比如", "bǐrú", "misalnya", "u54_s5_p1_opt7",
            [
                ("misalnya", "ic_food_chinese_cuisine", True),
                ("guru", "art_person_guru", False),
                ("dokter", "art_person_dokter", False),
                ("rumah", "art_fam_home", False),
            ]
        ),
        # 8. Pinyin Keyboard: 比如
        make_pinyin_keyboard("u54_s5_p1_q8", "比如", "bǐrú", "misalnya / contohnya", "biru"),
        # 9. Sentence Builder: 根据
        make_sentence_builder(
            "u54_s5_p1_q9", "Susun kalimat berikut",
            "Berdasarkan prakiraan cuaca, suhu besok akan menurun drastis.",
            "根据 天气 预报 ， 明天 气温 会 下降 。",
            "Gēnjù tiānqì yùbào , míngtiān qìwēn huì xiàjiàng .",
            "根据天气预报，明天气温会下降。"
        ),
        # 10. Match Pairs Review
        make_match_pairs(
            "u54_s5_p1_q10", "u54_s5_p1_m10",
            [
                ("根据", "gēnjù", "berdasarkan"),
                ("比如", "bǐrú", "contohnya"),
                ("预报", "yùbào", "prakiraan"),
                ("内容", "nèiróng", "isi konten"),
            ]
        ),
    ],
    "p2": [
        # 1. Picture Choice: 遍
        make_picture_choice(
            "u54_s5_p2_q1", "遍", "biàn", "kali tuntas", "u54_s5_p2_opt1",
            [
                ("kali tuntas", "ic_edu_read_aloud", True),
                ("kereta", "ic_trans_train", False),
                ("nenek", "art_fam_grandmother", False),
                ("dingin", "ic_weather_cold", False),
            ]
        ),
        # 2. Sentence Builder: 遍
        make_sentence_builder(
            "u54_s5_p2_q2", "Susun kalimat berikut",
            "Esai klasik ini sudah saya baca nyaring berulang sepuluh kali.",
            "这篇 经典 散文 ， 我 认真 朗读 了 十遍 。",
            "Zhèpiān jīngdiǎn sǎnwén , wǒ rènzhēn lǎngdú le shíbiàn .",
            "这篇思想深刻的经典散文名作，我反反复复认真朗读了不下十遍。"
        ),
        # 3. Match Pairs: 遍 & 以上
        make_match_pairs(
            "u54_s5_p2_q3", "u54_s5_p2_m3",
            [
                ("遍", "biàn", "kali (awal-akhir)"),
                ("以上", "yǐshàng", "ke atas / lebih dari"),
                ("成绩", "chéngjì", "nilai prestasi"),
                ("朗读", "lǎngdú", "membaca nyaring"),
            ]
        ),
        # 4. Pinyin Keyboard: 遍
        make_pinyin_keyboard("u54_s5_p2_q4", "遍", "biàn", "kali (seluruh proses tuntas)", "bian"),
        # 5. Listening Sentence Builder (Rule 10): 以上
        make_sentence_builder(
            "u54_s5_p2_q5", "Apa yang Anda dengar?",
            "Siswa dengan nilai akhir sembilan puluh lima ke atas mendapat penghargaan.",
            "成绩 在 九十五分 以上 的 学员 可 获得 嘉奖 。",
            "Chéngjì zài jiǔshíwǔfēn yǐshàng de xuéyuán kě huòdé jiājiǎng .",
            "凡是期末综合成绩在九十五分以上的优秀学员，均可获得荣誉嘉奖。",
            is_listening=True
        ),
        # 6. Sentence Choice: 以上
        make_sentence_choice(
            "u54_s5_p2_q6",
            "Film ini sangat cocok ditonton anak usia delapan tahun ke atas.",
            "这部 电影 适合 八岁 以上 的 孩子 观看 。",
            "Zhèbù diànyǐng shìhé bāsuì yǐshàng de háizi guānkàn .",
            "这本 小说 讲述 古代 丝绸 之路 的 历史 。",
            "Zhèběn xiǎoshuō jiǎngshù gǔdài sīchóu zhīlù de lìshǐ .",
            "那座 桥梁 连接 城市 东西 两岸 的 交通 。",
            "Nàzuò qiáoliáng liánjiē chéngshì dōngxī liǎngàn de jiāotōng .",
            "这部电影适合八岁以上的孩子观看。"
        ),
        # 7. Picture Choice: 以上
        make_picture_choice(
            "u54_s5_p2_q7", "以上", "yǐshàng", "ke atas", "u54_s5_p2_opt7",
            [
                ("ke atas", "ic_trophy_celebration", True),
                ("peduli", "art_rel_care", False),
                ("anak laki-laki", "art_child_boy", False),
                ("hujan", "ic_weather_rain", False),
            ]
        ),
        # 8. Pinyin Keyboard: 以上
        make_pinyin_keyboard("u54_s5_p2_q8", "以上", "yǐshàng", "ke atas / lebih dari ambang", "yishang"),
        # 9. Sentence Builder: 遍
        make_sentence_builder(
            "u54_s5_p2_q9", "Susun kalimat berikut",
            "Tolong jelaskan aturan penting ini sekali lagi kepada semua orang.",
            "请 把 这条 重要 规定 再 讲 一遍 。",
            "Qǐng bǎ zhètiáo zhòngyào guīdìng zài jiǎng yíbiàn .",
            "请把这条重要规定再讲一遍。"
        ),
        # 10. Match Pairs Review Bab 54
        make_match_pairs(
            "u54_s5_p2_q10", "u54_s5_p2_m10",
            [
                ("必须", "bìxū", "wajib mutlak"),
                ("一定", "yídìng", "pasti tentu"),
                ("遍", "biàn", "kali tuntas"),
                ("以上", "yǐshàng", "ke atas"),
            ]
        ),
    ]
}

# Output to files
base_dir = "/mnt/c/Users/Pongo/AndroidStudioProjects/halohanzi-part1/app/src/main/java/com/example/chineselearning/data/repository"

header = """package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption
"""

for s_num in range(1, 6):
    file_path = os.path.join(base_dir, f"Bab54Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab54Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab54Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"

    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 54 Stage 1 to 5 data files generated successfully!")
