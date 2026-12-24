#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 114 Kotlin Data Files (Stage 1 to Stage 5)
NEW HSK 5 BAB 114: Empati, Kepedulian & Dukungan Moral (体贴关怀与精神鼓舞)
Follows docs/EXERCISE_CONTRACT.md strictly (Rules 1-19).
"""

import os

EXTRA_DISTRACTORS = [
    "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l", "m",
    "n", "q", "r", "s", "t", "w", "x", "y", "z", "c", "k", "p"
]


def make_keys(ans):
    ans_clean = ans.lower().strip()
    needed = [c for c in ans_clean if c.isalpha()]
    keys = list(dict.fromkeys(needed))
    for d in EXTRA_DISTRACTORS:
        if d not in keys:
            keys.append(d)
        if len(keys) >= 12:
            break
    return "listOf(" + ", ".join(f'"{k}"' for k in keys) + ")"


def check_tokens(h, p):
    h_tokens = [t for t in h.split() if t.strip()]
    p_tokens = [t for t in p.split() if t.strip()]
    assert len(h_tokens) == len(p_tokens), (
        f"Token mismatch: '{h}' ({len(h_tokens)}) vs '{p}' ({len(p_tokens)})"
    )
    for tok in h_tokens:
        assert tok not in {"。", "，", "？", "！", ".", ",", "?", "!"}, (
            f"Rule 16 violation: standalone punctuation token '{tok}' in '{h}'"
        )


def make_picture_choice(ex_id, hanzi, pinyin, translation, opt_prefix, options):
    drawables = [d for _, d, _ in options]
    assert len(drawables) == len(set(drawables)), f"Rule 8 duplicate drawable in {ex_id}: {drawables}"
    for d in drawables:
        assert d.startswith("art_"), f"Rule 14 violation in {ex_id}: {d} must start with art_"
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
    for h, p, t in pairs:
        assert len(t) <= 28, f"MatchPair translation too long ({len(t)} chars): '{t}' in {ex_id}"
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


stages = {
    # =========================================================================
    # STAGE 1: 爱护, 安, 安慰, 宝贝
    # =========================================================================
    1: {
        "p1": [
            make_picture_choice(
                "u114_s1_p1_q1", "爱护", "àihù", "merawat dengan baik", "u114_s1_p1_o1",
                [
                    ("merawat dengan baik", "art_nature_flower", True),
                    ("kereta cepat", "art_trans_train", False),
                    ("hujan deras", "art_weather_rain", False),
                    ("sepatu", "art_cloth_shoes", False),
                ]
            ),
            make_sentence_builder(
                "u114_s1_p1_q2", "Susun kalimat berikut",
                "Setiap orang hendaknya menjaga dan merawat lingkungan alam kita.",
                "每个 人 都 应该 爱护 自然 环境",
                "Měige rén dōu yīnggāi àihù zìrán huánjìng",
                "每个人都应该爱护自然环境。"
            ),
            make_match_pairs(
                "u114_s1_p1_q3", "u114_s1_p1_m1",
                [
                    ("爱护", "àihù", "merawat / menyayangi"),
                    ("安", "ān", "damai / tenang"),
                    ("环境", "huánjìng", "lingkungan"),
                    ("平安", "píng'ān", "selamat sentosa"),
                ]
            ),
            make_pinyin_keyboard("u114_s1_p1_q4", "爱护", "àihù", "merawat / menyayangi", "aihu"),
            make_sentence_builder(
                "u114_s1_p1_q5", "Apa yang Anda dengar?",
                "Mendengar kamu tiba dengan selamat, hatiku akhirnya terasa tenang.",
                "听说 你 平安 到达 我 心里 终于 安 了",
                "Tīngshuō nǐ píng'ān dàodá wǒ xīnlǐ zhōngyú ān le",
                "听说你平安到达，我心里终于安了。",
                is_listening=True
            ),
            make_sentence_choice(
                "u114_s1_p1_q6", "Siswa wajib merawat buku perpustakaan agar bisa dibaca banyak orang.",
                "同学们 要 爱护 图书馆 借来 的 书籍",
                "Tóngxuémen yào àihù túshūguǎn jièlái de shūjí",
                "小 朋友 昨天 下午 去 公园 放 风筝",
                "Xiǎo péngyou zuótiān xiàwǔ qù gōngyuán fàng fēngzheng",
                "今天 早上 妈妈 做 了 一 锅 热 面条",
                "Jīntiān zǎoshang māma zuò le yì guō rè miàntiáo",
                "同学们要爱护图书馆借来的书籍。"
            ),
            make_picture_choice(
                "u114_s1_p1_q7", "安", "ān", "tenang / damai", "u114_s1_p1_o7",
                [
                    ("tenang / damai", "art_weather_sunny", True),
                    ("paspor", "art_tour_passport", False),
                    ("teh hangat", "art_food_tea", False),
                    ("kantor", "art_work_office", False),
                ]
            ),
            make_pinyin_keyboard("u114_s1_p1_q8", "安", "ān", "damai / tenang", "an"),
            make_sentence_builder(
                "u114_s1_p1_q9", "Susun kalimat berikut",
                "Tukang baru saja memasang lampu baru di langit-langit ruang tamu.",
                "师傅 刚 在 客厅 顶上 安 了 新 灯",
                "Shīfu gāng zài kètīng dǐngshang ān le xīn dēng",
                "师傅刚在客厅顶上安了新灯。"
            ),
            make_match_pairs(
                "u114_s1_p1_q10", "u114_s1_p1_m2",
                [
                    ("爱护", "àihù", "menjaga baik-baik"),
                    ("安", "ān", "tenang / pasang"),
                    ("安心", "ānxīn", "lega / tenang hati"),
                    ("书籍", "shūjí", "buku-buku"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u114_s1_p2_q1", "安慰", "ānwèi", "menghibur sahabat", "u114_s1_p2_o1",
                [
                    ("menghibur sahabat", "art_rel_care", True),
                    ("kue manis", "art_food_cake", False),
                    ("berenang", "art_sport_swim", False),
                    ("hotel", "art_tour_hotel", False),
                ]
            ),
            make_sentence_builder(
                "u114_s1_p2_q2", "Susun kalimat berikut",
                "Saat aku sedih, kata-kata lembut sahabat selalu menghiburku.",
                "我 难过 时 朋友 温暖 的 话 总是 安慰 我",
                "Wǒ nánguò shí péngyou wēnnuǎn de huà zǒngshì ānwèi wǒ",
                "我难过时，朋友温暖的话总是安慰我。"
            ),
            make_match_pairs(
                "u114_s1_p2_q3", "u114_s1_p2_m1",
                [
                    ("安慰", "ānwèi", "menghibur"),
                    ("宝贝", "bǎobèi", "buah hati / pusaka"),
                    ("温暖", "wēnnuǎn", "hangat"),
                    ("珍贵", "zhēnguì", "sangat berharga"),
                ]
            ),
            make_pinyin_keyboard("u114_s1_p2_q4", "安慰", "ānwèi", "menghibur", "anwei"),
            make_sentence_builder(
                "u114_s1_p2_q5", "Apa yang Anda dengar?",
                "Anak kecil yang lucu ini adalah buah hati seluruh keluarga.",
                "这个 可爱 的 小 孩子 是 全家 的 宝贝",
                "Zhège kě'ài de xiǎo háizi shì quánjiā de bǎobèi",
                "这个可爱的小孩子是全家的宝贝。",
                is_listening=True
            ),
            make_sentence_choice(
                "u114_s1_p2_q6", "Lukisan kuno di museum ini adalah harta pusaka yang tak ternilai.",
                "博物馆 里 这 幅 古画 是 珍贵 的 宝贝",
                "Bówùguǎn lǐ zhè fú gǔhuà shì zhēnguì de bǎobèi",
                "明天 下午 大家 一起 去 超市 买 水果",
                "Míngtiān xiàwǔ dàjiā yìqǐ qù chāoshì mǎi shuǐguǒ",
                "昨天 晚上 天气 寒冷 外面 下 了 雪",
                "Zuótiān wǎnshang tiānqì hánlěng wàimiàn xià le xuě",
                "博物馆里这幅古画是珍贵的宝贝。"
            ),
            make_picture_choice(
                "u114_s1_p2_q7", "宝贝", "bǎobèi", "buah hati / tersayang", "u114_s1_p2_o7",
                [
                    ("buah hati / tersayang", "art_child_boy", True),
                    ("tidur malam", "art_action_sleep", False),
                    ("roti pagi", "art_food_bread", False),
                    ("apotek", "art_med_pharmacy", False),
                ]
            ),
            make_pinyin_keyboard("u114_s1_p2_q8", "宝贝", "bǎobèi", "harta / buah hati", "baobei"),
            make_sentence_builder(
                "u114_s1_p2_q9", "Susun kalimat berikut",
                "Pelatih menghibur para pemain agar tetap semangat menatap laga berikutnya.",
                "教练 安慰 队员 们 继续 准备 下 一 场 比赛",
                "Jiàoliàn ānwèi duìyuán men jìxù zhǔnbèi xià yì chǎng bǐsài",
                "教练安慰队员们继续准备下一场比赛。"
            ),
            make_match_pairs(
                "u114_s1_p2_q10", "u114_s1_p2_m2",
                [
                    ("爱护", "àihù", "merawat baik"),
                    ("安", "ān", "tenang damai"),
                    ("安慰", "ānwèi", "menghibur"),
                    ("宝贝", "bǎobèi", "buah hati / harta"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 2: 鼓, 关闭, 奖励, 梨
    # =========================================================================
    2: {
        "p1": [
            make_picture_choice(
                "u114_s2_p1_q1", "鼓", "gǔ", "genderang / musik", "u114_s2_p1_o1",
                [
                    ("genderang / musik", "art_digi_music_sing", True),
                    ("minum air", "art_action_drink", False),
                    ("kursi kayu", "art_fam_chair", False),
                    ("sepak bola", "art_sport_soccer", False),
                ]
            ),
            make_sentence_builder(
                "u114_s2_p1_q2", "Susun kalimat berikut",
                "Suara genderang perayaan bergema meriah di tengah alun-alun kota.",
                "广场 上 响起 了 热闹 欢快 的 鼓 声",
                "Guǎngchǎng shang xiǎngqǐ le rènao huānkuài de gǔ shēng",
                "广场上响起了热闹欢快的鼓声。"
            ),
            make_match_pairs(
                "u114_s2_p1_q3", "u114_s2_p1_m1",
                [
                    ("鼓", "gǔ", "genderang / dorong"),
                    ("关闭", "guānbì", "menutup"),
                    ("电脑", "diànnǎo", "komputer"),
                    ("勇气", "yǒngqì", "keberanian"),
                ]
            ),
            make_pinyin_keyboard("u114_s2_p1_q4", "鼓", "gǔ", "genderang / dorong", "gu"),
            make_sentence_builder(
                "u114_s2_p1_q5", "Apa yang Anda dengar?",
                "Sebelum meninggalkan kantor, ingat untuk mematikan dan menutup komputer.",
                "离开 办公室 前 记得 关闭 所有 电脑",
                "Líkāi bàngōngshì qián jìde guānbì suǒyǒu diànnǎo",
                "离开办公室前，记得关闭所有电脑。",
                is_listening=True
            ),
            make_sentence_choice(
                "u114_s2_p1_q6", "Karena perbaikan jalur, pintu selatan taman ditutup sementara hari ini.",
                "因为 维修 公园 南门 今日 暂时 关闭",
                "Yīnwèi wéixiū gōngyuán nánmén jīnrì zànshí guānbì",
                "每 到 周末 她 都 去 游泳馆 练习 游泳",
                "Měi dào zhōumò tā dōu qù yóuyǒngguǎn liànxí yóuyǒng",
                "今天 早上 天气 凉爽 适合 户外 跑步",
                "Jīntiān zǎoshang tiānqì liángshuǎng shìhé hùwài pǎobù",
                "因为维修，公园南门今日暂时关闭。"
            ),
            make_picture_choice(
                "u114_s2_p1_q7", "关闭", "guānbì", "menutup / matikan", "u114_s2_p1_o7",
                [
                    ("menutup / matikan", "art_digi_internet", True),
                    ("hujan salju", "art_weather_snow", False),
                    ("taksi", "art_trans_taxi", False),
                    ("meja makan", "art_fam_table", False),
                ]
            ),
            make_pinyin_keyboard("u114_s2_p1_q8", "关闭", "guānbì", "menutup", "guanbi"),
            make_sentence_builder(
                "u114_s2_p1_q9", "Susun kalimat berikut",
                "Ia mengumpulkan keberanian lalu melangkah maju memperkenalkan dirinya.",
                "他 鼓 足 勇气 上前 介绍 了 自己",
                "Tā gǔ zú yǒngqì shàngqián jièshào le zìjǐ",
                "他鼓足勇气上前介绍了自己。"
            ),
            make_match_pairs(
                "u114_s2_p1_q10", "u114_s2_p1_m2",
                [
                    ("鼓声", "gǔshēng", "suara genderang"),
                    ("关闭", "guānbì", "tutup / nonaktifkan"),
                    ("暂时", "zànshí", "sementara"),
                    ("南门", "nánmén", "pintu selatan"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u114_s2_p2_q1", "奖励", "jiǎnglì", "penghargaan / hadiah", "u114_s2_p2_o1",
                [
                    ("penghargaan / hadiah", "art_eval_trophy", True),
                    ("stasiun kereta", "art_trans_train_station", False),
                    ("nasi putih", "art_food_rice", False),
                    ("jaket", "art_cloth_coat", False),
                ]
            ),
            make_sentence_builder(
                "u114_s2_p2_q2", "Susun kalimat berikut",
                "Sekolah memberikan penghargaan kepada siswa yang rajin dan berprestasi.",
                "学校 给 成绩 优秀 的 学生 颁发 奖励",
                "Xuéxiào gěi chéngjì yōuxiù de xuésheng bānfā jiǎnglì",
                "学校给成绩优秀的学生颁发奖励。"
            ),
            make_match_pairs(
                "u114_s2_p2_q3", "u114_s2_p2_m1",
                [
                    ("奖励", "jiǎnglì", "penghargaan / hadiah"),
                    ("梨", "lí", "buah pir"),
                    ("香甜", "xiāngtián", "harum manis"),
                    ("颁发", "bānfā", "menganugerahkan"),
                ]
            ),
            make_pinyin_keyboard("u114_s2_p2_q4", "奖励", "jiǎnglì", "penghargaan", "jiangli"),
            make_sentence_builder(
                "u114_s2_p2_q5", "Apa yang Anda dengar?",
                "Buah pir musim gugur ini sangat segar, renyah, dan manis.",
                "秋天 刚 摘 下来 的 梨 又 脆 又 甜",
                "Qiūtiān gāng zhāi xiàlái de lí yòu cuì yòu tián",
                "秋天刚摘下来的梨又脆又甜。",
                is_listening=True
            ),
            make_sentence_choice(
                "u114_s2_p2_q6", "Untuk mengapresiasi kerja keras tim, perusahaan memberikan bonus penghargaan.",
                "公司 决定 奖励 本 季度 表现 突出 团队",
                "Gōngsī juédìng jiǎnglì běn jìdù biǎoxiàn tūchū tuánduì",
                "春天 的 花园 里 开 满 了 红色 玫瑰",
                "Chūntiān de huāyuán lǐ kāi mǎn le hóngsè méigui",
                "明天 下午 我们 打算 去 超市 买 牛奶",
                "Míngtiān xiàwǔ wǒmen dǎsuàn qù chāoshì mǎi niúnǎi",
                "公司决定奖励本季度表现突出的团队。"
            ),
            make_picture_choice(
                "u114_s2_p2_q7", "梨", "lí", "buah pir / santapan", "u114_s2_p2_o7",
                [
                    ("buah pir / santapan", "art_action_eat", True),
                    ("burung berkicau", "art_nature_bird", False),
                    ("berenang", "art_sport_swim", False),
                    ("kamar tidur", "art_fam_room", False),
                ]
            ),
            make_pinyin_keyboard("u114_s2_p2_q8", "梨", "lí", "buah pir", "li"),
            make_sentence_builder(
                "u114_s2_p2_q9", "Susun kalimat berikut",
                "Ibu merebus sup pir hangat untuk meredakan batuk adik.",
                "妈妈 煮 了 热 梨 汤 给 弟弟 润喉",
                "Māma zhǔ le rè lí tāng gěi dìdi rùnhóu",
                "妈妈煮了热梨汤给弟弟润喉。"
            ),
            make_match_pairs(
                "u114_s2_p2_q10", "u114_s2_p2_m2",
                [
                    ("鼓", "gǔ", "genderang"),
                    ("关闭", "guānbì", "menutup"),
                    ("奖励", "jiǎnglì", "penghargaan"),
                    ("梨", "lí", "buah pir"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 3: 赔, 凭, 凭借, 贴
    # =========================================================================
    3: {
        "p1": [
            make_picture_choice(
                "u114_s3_p1_q1", "赔", "péi", "mengganti rugi", "u114_s3_p1_o1",
                [
                    ("mengganti rugi", "art_yuan_currency", True),
                    ("kemeja", "art_cloth_shirt", False),
                    ("jam tangan", "art_acc_wristwatch", False),
                    ("restoran", "art_food_restaurant", False),
                ]
            ),
            make_sentence_builder(
                "u114_s3_p1_q2", "Susun kalimat berikut",
                "Jika tidak sengaja memecahkan barang orang, kita harus bertanggung jawab menggantinya.",
                "不 小心 弄坏 别人 东西 应该 主动 赔",
                "Bù xiǎoxīn nònghuài biérén dōngxi yīnggāi zhǔdòng péi",
                "不小心弄坏别人东西，应该主动赔。"
            ),
            make_match_pairs(
                "u114_s3_p1_q3", "u114_s3_p1_m1",
                [
                    ("赔", "péi", "mengganti rugi"),
                    ("凭", "píng", "berdasarkan / tunjukkan"),
                    ("学生证", "xuéshengzhèng", "kartu pelajar"),
                    ("主动", "zhǔdòng", "berinisiatif"),
                ]
            ),
            make_pinyin_keyboard("u114_s3_p1_q4", "赔", "péi", "mengganti rugi", "pei"),
            make_sentence_builder(
                "u114_s3_p1_q5", "Apa yang Anda dengar?",
                "Siswa dapat membeli tiket setengah harga dengan menunjukkan kartu pelajar.",
                "学生 凭 学生证 可以 购买 半价 门票",
                "Xuésheng píng xuéshengzhèng kěyǐ gòumǎi bànjià ménpiào",
                "学生凭学生证可以购买半价门票。",
                is_listening=True
            ),
            make_sentence_choice(
                "u114_s3_p1_q6", "Kita harus berbicara berdasarkan fakta, tidak boleh menebak sembarangan.",
                "说话 做事 要 凭 事实 不能 随便 猜测",
                "Shuōhuà zuòshì yào píng shìshí bùnéng suíbiàn cāicè",
                "昨天 下午 我们 一起 去 电影院 看 电影",
                "Zuótiān xiàwǔ wǒmen yìqǐ qù diànyǐngyuàn kàn diànyǐng",
                "今天 晚上 天气 晴朗 适合 在 户外 散步",
                "Jīntiān wǎnshang tiānqì qínglǎng shìhé zài hùwài sànbù",
                "说话做事要凭事实，不能随便猜测。"
            ),
            make_picture_choice(
                "u114_s3_p1_q7", "凭", "píng", "tunjukkan tiket / kartu", "u114_s3_p1_o7",
                [
                    ("tunjukkan tiket / kartu", "art_tour_flight_ticket", True),
                    ("rok panjang", "art_cloth_skirt", False),
                    ("bandara", "art_tour_airport", False),
                    ("mi kuah", "art_food_noodles", False),
                ]
            ),
            make_pinyin_keyboard("u114_s3_p1_q8", "凭", "píng", "berdasarkan / kartu", "ping"),
            make_sentence_builder(
                "u114_s3_p1_q9", "Susun kalimat berikut",
                "Penjual segera meminta maaf dan mengganti paket yang rusak di jalan.",
                "商家 诚恳 道歉 并 及时 赔 了 新 货",
                "Shāngjiā chéngkěn dàoqiàn bìng jíshí péi le xīn huò",
                "商家诚恳道歉，并及时赔了新货。"
            ),
            make_match_pairs(
                "u114_s3_p1_q10", "u114_s3_p1_m2",
                [
                    ("赔", "péi", "ganti rugi"),
                    ("凭", "píng", "berdasarkan"),
                    ("半价", "bànjià", "setengah harga"),
                    ("事实", "shìshí", "fakta nyata"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u114_s3_p2_q1", "凭借", "píngjiè", "mengandalkan usaha", "u114_s3_p2_o1",
                [
                    ("mengandalkan usaha", "art_sport_running", True),
                    ("mandi", "art_clean_bath", False),
                    ("mobil", "art_trans_car", False),
                    ("apotek", "art_med_pharmacy", False),
                ]
            ),
            make_sentence_builder(
                "u114_s3_p2_q2", "Susun kalimat berikut",
                "Dengan mengandalkan ketekunan, ia akhirnya meraih medali emas.",
                "他 凭借 多年 的 坚持 终于 赢得 金牌",
                "Tā píngjiè duōnián de jiānchí zhōngyú yíngdé jīnpái",
                "他凭借多年的坚持，终于赢得金牌。"
            ),
            make_match_pairs(
                "u114_s3_p2_q3", "u114_s3_p2_m1",
                [
                    ("凭借", "píngjiè", "mengandalkan"),
                    ("贴", "tiē", "menempelkan"),
                    ("春联", "chūnlián", "kuplet Imlek"),
                    ("金牌", "jīnpái", "medali emas"),
                ]
            ),
            make_pinyin_keyboard("u114_s3_p2_q4", "凭借", "píngjiè", "mengandalkan", "pingjie"),
            make_sentence_builder(
                "u114_s3_p2_q5", "Apa yang Anda dengar?",
                "Menjelang Tahun Baru Imlek, semua keluarga menempelkan kuplet merah di pintu.",
                "春节 前 家家户户 都 在 门上 贴 红 春联",
                "Chūnjié qián jiājiāhùhù dōu zài ménshang tiē hóng chūnlián",
                "春节前，家家户户都在门上贴红春联。",
                is_listening=True
            ),
            make_sentence_choice(
                "u114_s3_p2_q6", "Tolong tempelkan pemberitahuan rapat ini di papan pengumuman kelas.",
                "请 把 这 张 会议 通知 贴 在 公告栏 上",
                "Qǐng bǎ zhè zhāng huìyì tōngzhī tiē zài gōnggàolán shang",
                "昨天 晚上 我们 在 书店 买了 三 本 书",
                "Zuótiān wǎnshang wǒmen zài shūdiàn mǎile sān běn shū",
                "明天 上午 火车 准时 到达 北京 南站",
                "Míngtiān shàngwǔ huǒchē zhǔnshí dàodá Běijīng Nánzhàn",
                "请把这张会议通知贴在公告栏上。"
            ),
            make_picture_choice(
                "u114_s3_p2_q7", "贴", "tiē", "menempelkan kertas", "u114_s3_p2_o7",
                [
                    ("menempelkan kertas", "art_work_clipboard", True),
                    ("uang yuan", "art_yuan_currency", False),
                    ("celana", "art_cloth_pants", False),
                    ("jam tangan", "art_acc_wristwatch", False),
                ]
            ),
            make_pinyin_keyboard("u114_s3_p2_q8", "贴", "tiē", "menempelkan", "tie"),
            make_sentence_builder(
                "u114_s3_p2_q9", "Susun kalimat berikut",
                "Berbekal pengalaman kaya, tim ini menyelesaikan proyek dengan gemilang.",
                "团队 凭借 丰富 经验 顺利 完成 任务",
                "Tuánduì píngjiè fēngfù jīngyàn shùnlì wánchéng rènwu",
                "团队凭借丰富经验顺利完成了任务。"
            ),
            make_match_pairs(
                "u114_s3_p2_q10", "u114_s3_p2_m2",
                [
                    ("赔", "péi", "mengganti rugi"),
                    ("凭", "píng", "berdasarkan"),
                    ("凭借", "píngjiè", "mengandalkan"),
                    ("贴", "tiē", "menempelkan"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 4: 同情, 相关, 信任, 信用
    # =========================================================================
    4: {
        "p1": [
            make_picture_choice(
                "u114_s4_p1_q1", "同情", "tóngqíng", "bersimpati / peduli", "u114_s4_p1_o1",
                [
                    ("bersimpati / peduli", "art_two_friends", True),
                    ("payung", "art_cloth_umbrella", False),
                    ("cangkir", "art_food_cup", False),
                    ("dokter", "art_person_dokter", False),
                ]
            ),
            make_sentence_builder(
                "u114_s4_p1_q2", "Susun kalimat berikut",
                "Mendengar musibah yang dialaminya, semua orang merasa sangat bersimpati.",
                "听闻 他 的 遭遇 大家 都 非常 同情",
                "Tīngwén tā de zāoyù dàjiā dōu fēicháng tóngqíng",
                "听闻他的遭遇，大家都非常同情。"
            ),
            make_match_pairs(
                "u114_s4_p1_q3", "u114_s4_p1_m1",
                [
                    ("同情", "tóngqíng", "bersimpati"),
                    ("相关", "xiāngguān", "berkaitan / relevan"),
                    ("资料", "zīliào", "dokumen / data"),
                    ("部门", "bùmén", "departemen"),
                ]
            ),
            make_pinyin_keyboard("u114_s4_p1_q4", "同情", "tóngqíng", "bersimpati", "tongqing"),
            make_sentence_builder(
                "u114_s4_p1_q5", "Apa yang Anda dengar?",
                "Silakan siapkan seluruh dokumen terkait sebelum wawancara besok.",
                "明天 面试 前 请 准备 好 所有 相关 资料",
                "Míngtiān miànshì qián qǐng zhǔnbèi hǎo suǒyǒu xiāngguān zīliào",
                "明天面试前，请准备好所有相关资料。",
                is_listening=True
            ),
            make_sentence_choice(
                "u114_s4_p1_q6", "Masalah ini berkaitan erat dengan pelestarian lingkungan hidup.",
                "这个 课题 与 环境 保护 密切 相关",
                "Zhège kètí yǔ huánjìng bǎohù mìqiè xiāngguān",
                "因为 天气 非常 晴朗 大家 决定 去 爬山",
                "Yīnwèi tiānqì fēicháng qínglǎng dàjiā juédìng qù páshān",
                "每天 早上 爷爷 都 在 公园 里 练 太极",
                "Měitiān zǎoshang yéye dōu zài gōngyuán lǐ liàn tàijí",
                "这个课题与环境保护密切相关。"
            ),
            make_picture_choice(
                "u114_s4_p1_q7", "相关", "xiāngguān", "berkaitan / dokumen", "u114_s4_p1_o7",
                [
                    ("berkaitan / dokumen", "art_edu_notebook", True),
                    ("melukis", "art_hobby_painting", False),
                    ("pensil", "art_edu_pen_pencil", False),
                    ("taksi", "art_trans_taxi", False),
                ]
            ),
            make_pinyin_keyboard("u114_s4_p1_q8", "相关", "xiāngguān", "berkaitan / relevan", "xiangguan"),
            make_sentence_builder(
                "u114_s4_p1_q9", "Susun kalimat berikut",
                "Rasa simpati mendorong kami untuk segera mengulurkan tangan membantu.",
                "深切 的 同情 让 我们 立刻 伸出 援手",
                "Shēnqiè de tóngqíng ràng wǒmen lìkè shēnchū yuánshǒu",
                "深切的同情让我们立刻伸出援手。"
            ),
            make_match_pairs(
                "u114_s4_p1_q10", "u114_s4_p1_m2",
                [
                    ("同情", "tóngqíng", "rasa iba / simpati"),
                    ("相关", "xiāngguān", "terkait erat"),
                    ("援手", "yuánshǒu", "uluran bantuan"),
                    ("课题", "kètí", "topik riset"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u114_s4_p2_q1", "信任", "xìnrèn", "kepercayaan", "u114_s4_p2_o1",
                [
                    ("kepercayaan", "art_rel_couple", True),
                    ("tas jinjing", "art_cloth_bag", False),
                    ("kalender", "art_calendar_clock", False),
                    ("hujan deras", "art_weather_rain", False),
                ]
            ),
            make_sentence_builder(
                "u114_s4_p2_q2", "Susun kalimat berikut",
                "Terima kasih atas kepercayaanmu, saya pasti menuntaskan tugas ini.",
                "感谢 你 的 信任 我 一定 认真 完成 任务",
                "Gǎnxiè nǐ de xìnrèn wǒ yídìng rènzhēn wánchéng rènwu",
                "感谢你的信任，我一定认真完成任务。"
            ),
            make_match_pairs(
                "u114_s4_p2_q3", "u114_s4_p2_m1",
                [
                    ("信任", "xìnrèn", "mempercayai"),
                    ("信用", "xìnyòng", "kredibilitas / kredit"),
                    ("诚信", "chéngxìn", "kejujuran"),
                    ("伙伴", "huǒbàn", "rekan kerja"),
                ]
            ),
            make_pinyin_keyboard("u114_s4_p2_q4", "信任", "xìnrèn", "mempercayai", "xinren"),
            make_sentence_builder(
                "u114_s4_p2_q5", "Apa yang Anda dengar?",
                "Dalam berbisnis, menjaga kredibilitas adalah aset paling berharga.",
                "做生意 讲 信用 是 最 宝贵 的 财富",
                "Zuòshēngyi jiǎng xìnyòng shì zuì bǎoguì de cáifù",
                "做生意讲信用是最宝贵的财富。",
                is_listening=True
            ),
            make_sentence_choice(
                "u114_s4_p2_q6", "Menepati janji membantu kita membangun kredibilitas yang baik.",
                "按时 履行 承诺 能 建立 良好 的 信用",
                "Ànshí lǚxíng chéngnuò néng jiànlì liánghǎo de xìnyòng",
                "今天 下午 同学们 在 操场 打 篮球",
                "Jīntiān xiàwǔ tóngxuémen zài cāochǎng dǎ lánqiú",
                "这个 周末 全家 人 打算 去 海边 度假",
                "Zhège zhōumò quánjiā rén dǎsuàn qù hǎibiān dùjià",
                "按时履行承诺能建立良好的信用。"
            ),
            make_picture_choice(
                "u114_s4_p2_q7", "信用", "xìnyòng", "kredibilitas / janji", "u114_s4_p2_o7",
                [
                    ("kredibilitas / janji", "art_etq_bow", True),
                    ("ujian sekolah", "art_edu_exam_test", False),
                    ("sekolah", "art_edu_school", False),
                    ("dokter", "art_person_dokter", False),
                ]
            ),
            make_pinyin_keyboard("u114_s4_p2_q8", "信用", "xìnyòng", "kredibilitas / kredit", "xinyong"),
            make_sentence_builder(
                "u114_s4_p2_q9", "Susun kalimat berikut",
                "Saling percaya adalah landasan utama bagi persahabatan jangka panjang.",
                "互相 信任 是 长久 友谊 的 重要 基础",
                "Hùxiāng xìnrèn shì chángjiǔ yǒuyì de zhòngyào jīchǔ",
                "互相信任是长久友谊的重要基础。"
            ),
            make_match_pairs(
                "u114_s4_p2_q10", "u114_s4_p2_m2",
                [
                    ("同情", "tóngqíng", "bersimpati"),
                    ("相关", "xiāngguān", "berkaitan"),
                    ("信任", "xìnrèn", "mempercayai"),
                    ("信用", "xìnyòng", "kredibilitas"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 5: 依据, 依靠, 珍惜, 主持
    # =========================================================================
    5: {
        "p1": [
            make_picture_choice(
                "u114_s5_p1_q1", "依据", "yījù", "dasar / landasan", "u114_s5_p1_o1",
                [
                    ("dasar / landasan", "art_gram_compare_scale", True),
                    ("olahraga gym", "art_sport_fitness", False),
                    ("cuaca hujan", "art_weather_rain", False),
                    ("buku Mandarin", "art_edu_book_chinese", False),
                ]
            ),
            make_sentence_builder(
                "u114_s5_p1_q2", "Susun kalimat berikut",
                "Keputusan ini dibuat berdasarkan hasil survei yang akurat.",
                "这项 决定 是 依据 准确 调查 结果 做出 的",
                "Zhèxiàng juédìng shì yījù zhǔnquè diàochá jiéguǒ zuòchū de",
                "这项决定是依据准确调查结果做出的。"
            ),
            make_match_pairs(
                "u114_s5_p1_q3", "u114_s5_p1_m1",
                [
                    ("依据", "yījù", "dasar / berdasarkan"),
                    ("依靠", "yīkào", "bergantung / andalkan"),
                    ("调查", "diàochá", "survei / riset"),
                    ("独立", "dúlì", "mandiri"),
                ]
            ),
            make_pinyin_keyboard("u114_s5_p1_q4", "依据", "yījù", "dasar / berdasarkan", "yiju"),
            make_sentence_builder(
                "u114_s5_p1_q5", "Apa yang Anda dengar?",
                "Pemuda harus belajar mandiri dan mengandalkan usaha sendiri.",
                "年轻人 要 学会 独立 依靠 自己 努力",
                "Niánqīngrén yào xuéhuì dúlì yīkào zìjǐ nǔlì",
                "年轻人要学会独立，依靠自己努力。",
                is_listening=True
            ),
            make_sentence_choice(
                "u114_s5_p1_q6", "Setiap pendapat ilmiah harus memiliki dasar bukti yang kuat.",
                "任何 科学 观点 都 需要 有 充分 的 依据",
                "Rènhé kēxué guāndiǎn dōu xūyào yǒu chōngfèn de yījù",
                "昨天 晚上 我们 在 餐厅 吃了 牛肉面",
                "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn",
                "明天 早上 请 提前 十分钟 到达 车站",
                "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn",
                "任何科学观点都需要有充分的依据。"
            ),
            make_picture_choice(
                "u114_s5_p1_q7", "依靠", "yīkào", "sandaran / keluarga", "u114_s5_p1_o7",
                [
                    ("sandaran / keluarga", "art_fam_father", True),
                    ("makan siang", "art_action_eat", False),
                    ("jam dinding", "art_time_clock", False),
                    ("kereta api", "art_trans_train", False),
                ]
            ),
            make_pinyin_keyboard("u114_s5_p1_q8", "依靠", "yīkào", "bergantung / andalkan", "yikao"),
            make_sentence_builder(
                "u114_s5_p1_q9", "Susun kalimat berikut",
                "Keluarga yang hangat adalah tempat bersandar paling kuat saat lelah.",
                "温暖 的 家庭 是 疲惫 时 最 坚强 的 依靠",
                "Wēnnuǎn de jiātíng shì píbèi shí zuì jiānqiáng de yīkào",
                "温暖的家庭是疲惫时最坚强的依靠。"
            ),
            make_match_pairs(
                "u114_s5_p1_q10", "u114_s5_p1_m2",
                [
                    ("依据", "yījù", "landasan / bukti"),
                    ("依靠", "yīkào", "sandaran"),
                    ("充分", "chōngfèn", "memadai / cukup"),
                    ("坚强", "jiānqiáng", "kuat / tangguh"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u114_s5_p2_q1", "珍惜", "zhēnxī", "menghargai waktu", "u114_s5_p2_o1",
                [
                    ("menghargai waktu", "art_acc_wristwatch", True),
                    ("kereta cepat", "art_trans_train", False),
                    ("cuaca cerah", "art_weather_sunny", False),
                    ("kue", "art_food_cake", False),
                ]
            ),
            make_sentence_builder(
                "u114_s5_p2_q2", "Susun kalimat berikut",
                "Kita harus menghargai setiap menit waktu belajar dan persahabatan.",
                "我们 应该 珍惜 宝贵 的 时间 与 友谊",
                "Wǒmen yīnggāi zhēnxī bǎoguì de shíjiān yǔ yǒuyì",
                "我们应该珍惜宝贵的时间与友谊。"
            ),
            make_match_pairs(
                "u114_s5_p2_q3", "u114_s5_p2_m1",
                [
                    ("珍惜", "zhēnxī", "menghargai / menjaga"),
                    ("主持", "zhǔchí", "memandu / memimpin"),
                    ("晚会", "wǎnhuì", "acara malam"),
                    ("机会", "jīhuì", "kesempatan"),
                ]
            ),
            make_pinyin_keyboard("u114_s5_p2_q4", "珍惜", "zhēnxī", "menghargai", "zhenxi"),
            make_sentence_builder(
                "u114_s5_p2_q5", "Apa yang Anda dengar?",
                "Malam ini ia dipercaya memandu acara perayaan tahunan kampus.",
                "今晚 由 她 负责 主持 学校 的 周年 晚会",
                "Jīnwǎn yóu tā fùzé zhǔchí xuéxiào de zhōunián wǎnhuì",
                "今晚由她负责主持学校的周年晚会。",
                is_listening=True
            ),
            make_sentence_choice(
                "u114_s5_p2_q6", "Rapat penting sore ini akan dipimpin langsung oleh kepala sekolah.",
                "今天 下午 的 重要 会议 由 校长 亲自主持",
                "Jīntiān xiàwǔ de zhòngyào huìyì yóu xiàozhǎng qīnzìzhǔchí",
                "公园 里面 的 小鸟 在 树枝 上 唱歌",
                "Gōngyuán lǐmiàn de xiǎoniǎo zài shùzhī shang chànggē",
                "明天 早上 我们 一起 去 图书馆 复习",
                "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí",
                "今天下午的重要会议由校长亲自主持。"
            ),
            make_picture_choice(
                "u114_s5_p2_q7", "主持", "zhǔchí", "memandu acara", "u114_s5_p2_o7",
                [
                    ("memandu acara", "art_work_gentleman", True),
                    ("perjalanan wisata", "art_tour_travel", False),
                    ("istirahat", "art_med_bed_rest", False),
                    ("belanja mal", "art_shop_mall", False),
                ]
            ),
            make_pinyin_keyboard("u114_s5_p2_q8", "主持", "zhǔchí", "memandu / memimpin", "zhuchi"),
            make_sentence_builder(
                "u114_s5_p2_q9", "Susun kalimat berikut",
                "Hargailah kesempatan belajar berharga yang sedang kamu miliki sekarang.",
                "请 好好 珍惜 眼前 难得 的 学习 机会",
                "Qǐng hǎohǎo zhēnxī yǎnqián nándé de xuéxí jīhuì",
                "请好好珍惜眼前难得的学习机会。"
            ),
            make_match_pairs(
                "u114_s5_p2_q10", "u114_s5_p2_m2",
                [
                    ("依据", "yījù", "berdasarkan"),
                    ("依靠", "yīkào", "sandaran"),
                    ("珍惜", "zhēnxī", "menghargai"),
                    ("主持", "zhǔchí", "memandu acara"),
                ]
            ),
        ],
    },
}


def main():
    base_dir = os.path.dirname(os.path.abspath(__file__))
    repo_dir = os.path.join(
        os.path.dirname(base_dir),
        "app/src/main/java/com/example/chineselearning/data/repository"
    )

    for stage_num, parts in stages.items():
        p1_list = ",\n\n".join(parts["p1"])
        p2_list = ",\n\n".join(parts["p2"])
        content = f"""package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 114 (NEW HSK 5) - STAGE {stage_num}: Empati, Kepedulian & Dukungan Moral
// =========================================================================

val bab114Stage{stage_num}Part1Exercises = listOf(
{p1_list}
)

val bab114Stage{stage_num}Part2Exercises = listOf(
{p2_list}
)
"""
        out_path = os.path.join(repo_dir, f"Bab114Stage{stage_num}Data.kt")
        with open(out_path, "w", encoding="utf-8") as f:
            f.write(content)
        print(f"Generated {out_path}")


if __name__ == "__main__":
    main()
