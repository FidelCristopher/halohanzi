#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Builder for HaloHanzi New HSK 4 Master Curriculum Blueprint (Bab 56 - Bab 105).
Maps all 1,000 official New HSK 4 entries from app/src/main/assets/hsk/new_hsk_4.json
into 50 thematic chapters (20 words/chapter, 5 stages/chapter, 10 parts/chapter, 100 exercises/chapter),
exports modular curriculum data files (tools/curriculum_data_56_65.py .. 96_105.py),
and generates docs/HSK4_CURRICULUM_EXPANSION_PLAN.md.
Strictly adheres to docs/EXERCISE_CONTRACT.md (including Rules 10-16).
"""

import json
import os
import re

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
PROJECT_ROOT = os.path.dirname(BASE_DIR)
JSON_PATH = os.path.join(PROJECT_ROOT, "app/src/main/assets/hsk/new_hsk_4.json")
DOC_PATH = os.path.join(PROJECT_ROOT, "docs/HSK4_CURRICULUM_EXPANSION_PLAN.md")

CHAPTER_SPECS = [
    # Modul 1: Hubungan Sosial, Emosi & Psikologi (Bab 56-60)
    (56, "Cinta, Kasih Sayang & Relasi Dekat", "情感挚爱与亲密关系",
     "Mengungkapkan cinta, kasih sayang, keluarga, persahabatan erat, pernikahan, dan empati antarsesama.",
     ["love", "affection", "compassion", "caring", "couple", "husband", "wife", "marry", "wedding", "romance", "romantic", "friend", "friendship", "family", "parent", "child", "kiss", "hug", "miss", "heart", "sweet", "warm", "care", "date", "boyfriend", "girlfriend", "relative", "companion", "partner", "lonely", "accompany", "together", "intimate", "fond", "cherish", "grateful", "thank", "apolog", "forgive", "trust", "loyal", "gentle", "kind", "sympathy", "pity", "bless", "girl", "granddaughter", "grandson", "brother", "father", "mother", "son", "daughter"],
     ["爱", "情", "恋", "婚", "亲", "友", "伴", "陪", "抱", "吻", "嫁", "娶", "妻", "夫", "感", "谢", "歉", "原谅", "温暖", "幸福", "甜", "孤", "恩", "疼", "惜", "父", "母", "孙", "兄", "弟", "姑", "娘"],
     ["Ekspresi relasi afektif dan empati dalam wacana interpersonal.",
      "Penggunaan kata kerja perasaan dengan pelengkap derajat (得/很/非常).",
      "Pola kalimat pemberian perhatian, terima kasih, dan permohonan maaf formal.",
      "Kolokasi kata benda abstrak relasional dalam percakapan sehari-hari."]),
    (57, "Etika Sosial, Pergaulan & Reputasi", "社交礼仪、人际交往与印象",
     "Membangun jejaring sosial, tata krama pergaulan, kesan pertama, penghormatan, dan interaksi komunitas.",
     ["polite", "courtesy", "etiquette", "manner", "respect", "impression", "social", "greet", "invite", "guest", "host", "party", "banquet", "gift", "present", "introduce", "familiar", "stranger", "neighbor", "reputation", "face", "embarrass", "shy", "modest", "humble", "praise", "compliment", "welcome", "farewell", "toast", "shake hands", "visit", "gather", "reunion", "contact", "interact", "relation", "harmony", "popular", "famous", "admire"],
     ["礼", "貌", "客", "邀", "请", "聚", "访", "交", "往", "印", "象", "尊", "敬", "佩", "夸", "赞", "谦", "虚", "尴", "尬", "害羞", "熟", "陌", "邻", "迎", "辞", "名", "誉", "联", "系"],
     ["Ungkapan kesantunan, penghormatan, dan penerimaan tamu dalam konteks sosial.",
      "Struktur 对...有印象 / 留下印象 untuk menggambarkan kesan pertama.",
      "Penggunaan kata sifat evaluatif sosial untuk mendeskripsikan reputasi.",
      "Kalimat undangan, penyambutan, dan perpisahan bergaya semi-formal."]),
    (58, "Dinamika Emosi, Ketenangan & Ketegangan", "情绪波动、心理状态与心态",
     "Mendeskripsikan spektrum emosi mendalam: sukacita, kegelisahan, kekecewaan, amarah, ketenangan, dan motivasi batin.",
     ["emotion", "mood", "feeling", "happy", "joy", "excited", "thrill", "cheer", "sad", "sorrow", "grief", "depress", "disappoint", "regret", "angry", "mad", "annoy", "upset", "nervous", "anxious", "worry", "stress", "pressure", "afraid", "fear", "scare", "panic", "shock", "surprise", "calm", "quiet", "peace", "relax", "relief", "comfort", "bored", "tired", "exhaust", "jealous", "envy", "proud", "shame", "guilt", "doubt", "hesitate", "confuse", "mental", "psycholog"],
     ["心", "情", "绪", "激", "动", "兴", "奋", "愉", "悦", "悲", "伤", "痛", "苦", "郁", "闷", "失", "望", "后", "悔", "怒", "烦", "恼", "紧", "张", "焦", "虑", "压", "力", "恐", "惧", "惊", "讶", "冷", "静", "安", "慰", "放", "松", "无", "聊", "骄", "傲", "羡", "慕", "犹", "豫", "惑"],
     ["Pola 令/让/使 + objek + kata sifat emosi untuk menyatakan penyebab perasaan.",
      "Penggunaan adverbia intensitas (极其/十分/格外/稍微) pada kondisi psikologis.",
      "Kontras antara ketenangan batin dan tekanan emosional dalam narasi reflektif.",
      "Pelengkap hasil dan keadaan pada kata kerja psikologis."]),
    (59, "Karakter Pribadi, Sikap & Watak", "性格特质、品德修养与态度",
     "Menggambarkan kepribadian, integritas, ketekunan, keberanian, kejujuran, dan sikap hidup seseorang.",
     ["character", "personality", "temper", "attitude", "honest", "sincere", "brave", "courage", "confident", "confidence", "patient", "patience", "diligent", "hardworking", "lazy", "careful", "careless", "strict", "serious", "humor", "funny", "smart", "clever", "wise", "fool", "stupid", "kind", "generous", "selfish", "stubborn", "independent", "mature", "naive", "optimistic", "pessimistic", "active", "passive", "positive", "negative", "polite", "rude", "virtue", "moral", "quality", "spirit", "will", "determine"],
     ["性", "格", "脾", "气", "态", "度", "诚", "实", "勇", "敢", "自", "信", "耐", "勤", "奋", "懒", "粗", "细", "严", "格", "幽", "默", "聪", "智", "善", "良", "大", "方", "私", "独", "立", "成", "熟", "乐", "观", "积", "极", "消", "品", "德", "精", "神", "坚", "强", "毅"],
     ["Deskripsi watak menggunakan pola 既...又... dan 不但...而且....",
      "Kata keterangan sikap (主动/自觉/认真/仔细) sebagai modifikator predikat.",
      "Struktur 对...的态度 untuk membahas pandangan terhadap suatu persoalan.",
      "Pemakaian kata sifat dwisuku ulang (AABB) untuk nuansa karakter."]),
    (60, "Komunikasi, Diskusi & Ekspresi Pendapat", "沟通对话、观点表达与交流",
     "Menyampaikan argumen, berdiskusi, bernegosiasi, menyetujui, menolak, dan merespons lawan bicara secara lugas.",
     ["communicate", "discuss", "debate", "argue", "opinion", "view", "point", "agree", "disagree", "refuse", "reject", "accept", "suggest", "advise", "persuade", "explain", "clarify", "express", "state", "mention", "comment", "criticize", "praise", "complain", "interrupt", "chat", "talk", "speak", "reply", "answer", "respond", "ask", "inquire", "confirm", "promise", "swear", "lie", "truth", "secret", "rumor", "joke", "tone", "voice", "accent", "express", "speech", "lecture", "topic"],
     ["沟", "通", "讨", "论", "辩", "争", "观", "点", "意", "见", "同", "赞", "反", "对", "拒", "绝", "接", "受", "建", "议", "劝", "解", "释", "表", "达", "提", "评", "批", "抱", "怨", "打", "断", "回", "答", "确", "认", "承", "诺", "秘", "密", "谎", "话", "语", "气", "题", "言", "谈", "讲"],
     ["Pola penyampaian opini: 在我看来 / 据我所知 / 就...而言.",
      "Verba pelaporan tuturan (表示/指出/强调/否认/建议) dalam wacana formal.",
      "Kalimat retoris dan sanggahan halus dengan 难道...吗 dan 未必.",
      "Kata seru dan partikel modal akhir kalimat untuk nuansa percakapan alami."]),

    # Modul 2: Pendidikan, Akademik & Pengembangan Diri (Bab 61-65)
    (61, "Kehidupan Kampus, Jurusan & Gelar", "校园生活、专业选择与学位",
     "Membahas perkuliahan, pemilihan jurusan, fakultas, beasiswa, wisuda, dan kehidupan akademik kampus.",
     ["campus", "university", "college", "school", "major", "department", "faculty", "degree", "graduate", "graduation", "diploma", "certificate", "tuition", "scholarship", "dorm", "dormitory", "classmate", "alumni", "professor", "tutor", "mentor", "principal", "dean", "semester", "term", "enroll", "register", "admission", "apply", "academy", "institute", "education", "student", "pupil", "kindergarten", "primary", "secondary", "doctorate", "phd"],
     ["校", "园", "专", "业", "系", "院", "学", "位", "毕", "业", "证", "书", "奖", "宿", "舍", "教", "授", "导", "师", "长", "期", "录", "取", "报", "名", "申", "请", "育", "生", "课", "堂", "班", "博士"],
     ["Ungkapan pilihan jurusan dan jenjang akademik (主修/毕业/获得学位).",
      "Penggunaan kata kerja bantu 打算 / 准备 / 决定 untuk rencana studi.",
      "Struktur 从...毕业 dan 考上... dalam narasi riwayat pendidikan.",
      "Kolokasi kosakata administrasi kampus dan pendaftaran kuliah."]),
    (62, "Penelitian, Ujian & Prestasi Belajar", "学术研究、考试评估与学业",
     "Membahas metode riset, evaluasi ujian, nilai akademik, tugas ilmiah, dan pencapaian belajar.",
     ["research", "study", "investigate", "survey", "exam", "examination", "test", "quiz", "score", "grade", "mark", "point", "pass", "fail", "homework", "assignment", "paper", "thesis", "essay", "report", "experiment", "lab", "laboratory", "theory", "practice", "method", "analyze", "analysis", "conclude", "conclusion", "prove", "proof", "evidence", "data", "result", "achieve", "achievement", "progress", "improve", "review", "preview", "memorize", "recite"],
     ["研", "究", "调", "查", "考", "试", "测", "验", "分", "数", "成", "绩", "及", "格", "论", "文", "报", "告", "实", "验", "理", "论", "方", "法", "析", "结", "证", "据", "果", "进", "步", "提", "高", "复", "习", "预", "背", "诵", "题", "卷"],
     ["Pola kausalitas hasil akademik (通过...取得... / 由于...导致...).",
      "Kata kerja proses riset (调查/分析/总结/证明) dengan objek klausa.",
      "Struktur perbandingan peningkatan capaian (比以前提高了...).",
      "Penggunaan pelengkap potensi (V得懂 / V不出来 / V得了) dalam konteks belajar."]),
    (63, "Membaca, Menulis & Literasi Bahasa", "阅读写作、文字表达与语言",
     "Menguasai kosakata literasi, struktur teks, penerjemahan, kamus, tanda baca, dan keterampilan berbahasa.",
     ["read", "reading", "write", "writing", "author", "writer", "article", "text", "passage", "paragraph", "sentence", "word", "vocabulary", "character", "letter", "alphabet", "grammar", "pronounce", "pronunciation", "tone", "translate", "translation", "interpret", "dictionary", "page", "chapter", "title", "headline", "content", "summary", "outline", "draft", "edit", "revise", "copy", "print", "publish", "note", "diary", "composition", "punctuation", "language", "foreign", "dialect", "fluent", "meaning"],
     ["读", "写", "作", "者", "章", "段", "句", "词", "汇", "字", "母", "语", "法", "音", "翻", "译", "典", "页", "标", "题", "内", "容", "摘", "稿", "修", "改", "抄", "印", "出", "版", "笔", "记", "日", "作", "文", "符", "号", "言", "流", "利", "意", "思", "义"],
     ["Pola kalimat 把 untuk penyuntingan teks (把这篇文章修改一下).",
      "Penggunaan kata penggolong teks (篇/段/句/页/行/本).",
      "Struktur 用...表达 / 翻译成... dalam keterampilan lintas bahasa.",
      "Kata kerja reduplikasi (读一读/写一写/查一查) untuk instruksi literasi."]),
    (64, "Keterampilan, Bakat & Pertumbuhan Diri", "技能提升、才华培养与成长",
     "Membahas pelatihan keahlian, bakat, kebiasaan produktif, latihan berulang, dan pengembangan potensi diri.",
     ["skill", "ability", "capable", "capacity", "talent", "gift", "genius", "potential", "train", "training", "practice", "drill", "master", "proficient", "skilled", "expert", "beginner", "grow", "growth", "develop", "cultivate", "foster", "habit", "hobby", "interest", "goal", "aim", "target", "dream", "ideal", "ambition", "effort", "strive", "struggle", "persist", "insist", "overcome", "challenge", "succeed", "success", "failure", "adapt", "adjust"],
     ["技", "能", "力", "才", "华", "天", "赋", "潜", "培", "训", "练", "掌", "握", "熟", "练", "专", "家", "成", "长", "发", "展", "养", "习", "惯", "目", "标", "梦", "想", "理", "努", "奋", "斗", "坚", "持", "克", "服", "挑", "战", "功", "败", "适", "应"],
     ["Pola bersyarat 只有...才... dan 只要...就... dalam konteks pencapaian diri.",
      "Penggunaan pelengkap arah kiasan (坚持下去 / 成长起来 / 克服过来).",
      "Struktur 具备...能力 / 养成...习惯 dalam wacana pengembangan diri.",
      "Adverbia progresif 逐渐 / 慢慢 / 越来越 untuk menggambarkan pertumbuhan."]),
    (65, "Pengetahuan, Pengalaman & Kebijaksanaan", "知识积累、实践经验与智慧",
     "Membahas wawasan, pelajaran hidup, logika berpikir, ingatan, pemahaman mendalam, dan inspirasi.",
     ["knowledge", "wisdom", "experience", "lesson", "understand", "comprehend", "realize", "recognize", "aware", "think", "thought", "idea", "mind", "brain", "memory", "remember", "forget", "remind", "imagine", "imagination", "inspire", "inspiration", "curious", "wonder", "doubt", "suspect", "guess", "predict", "judge", "evaluate", "consider", "reflect", "deep", "profound", "shallow", "abstract", "concrete", "clear", "vague", "truth", "fact", "common sense", "logic", "reason"],
     ["知", "识", "智", "慧", "经", "验", "教", "训", "理", "解", "领", "悟", "意", "思", "想", "脑", "记", "忆", "忘", "提", "醒", "象", "启", "发", "好", "奇", "怀", "疑", "猜", "测", "判", "断", "考", "虑", "深", "刻", "抽", "具", "体", "清", "楚", "模", "糊", "事", "实", "常", "逻", "辑"],
     ["Verba kognitif (意识到/体会到/感受到/认识到) diikuti klausa objek.",
      "Pola 从...中得到启发 / 吸取教训 dalam narasi reflektif.",
      "Kontras konkret vs abstrak menggunakan 不仅...而且... dan 与其...不如....",
      "Penggunaan 看来 / 显得 untuk penilaian berbasis pengamatan."]),

    # Modul 3: Karier, Dunia Kerja & Organisasi (Bab 66-70)
    (66, "Rekrutmen, Wawancara & Awal Karier", "求职招聘、面试入职与职业",
     "Membahas lamaran kerja, CV, wawancara, rekrutmen, kontrak kerja, dan orientasi pegawai baru.",
     ["job", "career", "profession", "occupation", "recruit", "hire", "employ", "apply", "applicant", "resume", "cv", "interview", "offer", "contract", "sign", "salary", "wage", "pay", "bonus", "benefit", "welfare", "intern", "internship", "probation", "position", "post", "title", "vacancy", "unemployed", "resign", "quit", "fire", "dismiss", "retire", "retirement", "qualification", "requirement", "condition", "recommend", "candidate"],
     ["职", "招", "聘", "雇", "应", "简", "历", "面", "试", "合", "同", "签", "工", "资", "薪", "奖", "金", "福", "利", "实", "习", "岗", "位", "辞", "退", "休", "资", "格", "条", "件", "推", "荐", "录", "用"],
     ["Ungkapan rekrutmen dan kualifikasi (符合条件/具备经验/参加面试).",
      "Pola kalimat pasif 被 untuk hasil lamaran (被这家公司录取了).",
      "Struktur 申请...职位 / 签订...合同 dalam konteks ketenagakerjaan.",
      "Penggunaan 关于 / 对于 saat membahas syarat dan kompensasi kerja."]),
    (67, "Tugas Kantor, Rapat & Kolaborasi Tim", "办公事务、会议汇报与协作",
     "Membahas agenda kerja, rapat, laporan, jadwal, dokumen kantor, dan sinergi tim kerja.",
     ["office", "desk", "meeting", "conference", "agenda", "schedule", "arrange", "arrangement", "plan", "task", "duty", "mission", "project", "document", "file", "folder", "form", "table", "chart", "print", "printer", "copy", "fax", "email", "mail", "notify", "notice", "announce", "report", "submit", "hand in", "approve", "cooperate", "cooperation", "collaborate", "team", "colleague", "partner", "assist", "support", "overtime", "leave", "absent", "attend", "check in"],
     ["办", "公", "会", "议", "安", "排", "计", "划", "任", "务", "项", "目", "文", "件", "表", "格", "打", "印", "复", "邮", "通", "知", "汇", "报", "提", "交", "批", "准", "合", "作", "团", "队", "同", "事", "协", "助", "支", "持", "加", "班", "请", "假", "缺", "席", "出"],
     ["Struktur penugasan dan tenggat waktu (按时完成/负责.../向...汇报).",
      "Kata depan 按照 / 根据 untuk prosedur operasional kantor.",
      "Pola koordinasi tim (与...配合 / 共同完成 / 互相支持).",
      "Kalimat instruksi sopan dengan 请 / 麻烦 / 劳驾 dalam lingkungan kerja."]),
    (68, "Manajemen, Tanggung Jawab & Kepemimpinan", "管理统筹、职责担当与领导",
     "Membahas kepemimpinan, organisasi, pengambilan keputusan, pengawasan, delegasi, dan akuntabilitas.",
     ["manage", "management", "manager", "director", "boss", "leader", "leadership", "lead", "guide", "organize", "organization", "department", "division", "unit", "structure", "system", "policy", "rule", "regulation", "supervise", "inspect", "check", "control", "command", "order", "direct", "decide", "decision", "responsible", "responsibility", "duty", "charge", "delegate", "assign", "coordinate", "strategy", "authority", "power", "rights", "obey", "follow"],
     ["管", "理", "经", "领", "导", "组", "织", "部", "门", "单", "位", "制", "度", "政", "策", "规", "监", "督", "检", "查", "控", "指", "挥", "决", "定", "负", "责", "任", "分", "配", "协", "调", "战", "略", "权", "利", "服", "从", "统", "筹"],
     ["Pola tanggung jawab 由 + subjek + 负责 untuk pembagian wewenang.",
      "Verba pengambilan keputusan (决定/采取措施/制定计划) dalam manajemen.",
      "Struktur 在...的领导下 / 在...的支持下 dalam laporan organisasi.",
      "Penggunaan 必须 / 应当 / 务必 untuk penegasan standar operasional."]),
    (69, "Kinerja, Promosi & Profesionalisme", "工作绩效、晋升发展与专业",
     "Membahas efisiensi, target kerja, evaluasi kinerja, promosi jabatan, inovasi kerja, dan etos profesional.",
     ["efficient", "efficiency", "effective", "effect", "result", "outcome", "performance", "evaluate", "assess", "promote", "promotion", "raise", "advance", "professional", "specialist", "standard", "level", "rank", "award", "reward", "prize", "honor", "punish", "penalty", "mistake", "error", "fault", "correct", "fix", "solve", "resolve", "handle", "deal", "process", "procedure", "step", "stage", "phase", "smooth", "obstacle", "difficult", "busy", "rush"],
     ["效", "率", "果", "绩", "评", "估", "晋", "升", "专", "标", "准", "水", "平", "级", "奖", "励", "荣", "誉", "罚", "错", "误", "纠", "正", "解", "决", "处", "理", "流", "程", "步", "骤", "阶", "段", "顺", "利", "障", "碍", "忙", "碌", "紧"],
     ["Pola peningkatan efisiensi (提高效率/降低成本/优化流程).",
      "Struktur 把 + masalah + 解决掉 / 处理好 untuk penyelesaian pekerjaan.",
      "Penggunaan 无论...都... dalam menyatakan komitmen profesional.",
      "Adverbia evaluasi (顺利地/有效地/及时地/彻底地) sebelum predikat."]),
    (70, "Profesi, Industri & Layanan Publik", "行业分工、职业群体与服务",
     "Mengenal ragam profesi modern, sektor industri, layanan pelanggan, dan peran pekerja dalam masyarakat.",
     ["industry", "sector", "field", "trade", "craft", "worker", "labor", "staff", "employee", "clerk", "secretary", "engineer", "technician", "scientist", "lawyer", "judge", "police", "officer", "soldier", "pilot", "driver", "chef", "cook", "waiter", "farmer", "peasant", "fisherman", "merchant", "businessman", "entrepreneur", "journalist", "reporter", "editor", "artist", "actor", "actress", "singer", "athlete", "coach", "volunteer", "service", "serve", "customer", "client"],
     ["行", "业", "工", "人", "员", "秘", "书", "程", "师", "律", "警", "察", "军", "驾", "厨", "农", "民", "商", "记", "者", "编", "辑", "演", "歌", "教", "练", "志", "愿", "服", "务", "顾", "客", "户", "职"],
     ["Pembentukan nomina profesi dengan sufiks -员, -师, -家, -者, -手.",
      "Pola 从事...工作 / 担任...职务 untuk menjelaskan bidang profesi.",
      "Ungkapan layanan publik (为...服务 / 满足...需求).",
      "Penggunaan kata penggolong hormat 位 untuk tokoh dan profesional."]),

    # Modul 4: Ekonomi, Bisnis & Keuangan (Bab 71-75)
    (71, "Belanja, Harga & Transaksi Konsumen", "消费购物、价格折扣与交易",
     "Membahas negosiasi harga, diskon, metode pembayaran, struk, pengiriman, dan perilaku belanja konsumen.",
     ["shop", "shopping", "buy", "purchase", "sell", "sale", "discount", "bargain", "price", "cost", "worth", "value", "cheap", "expensive", "free", "pay", "payment", "cash", "card", "bill", "receipt", "invoice", "change", "refund", "return", "exchange", "order", "deliver", "delivery", "express", "package", "parcel", "mall", "market", "store", "counter", "shelf", "goods", "commodity", "product", "consume", "consumer", "spend", "expense"],
     ["购", "买", "卖", "售", "折", "扣", "价", "格", "值", "便", "宜", "贵", "免", "费", "付", "款", "现", "金", "卡", "账", "单", "发", "票", "退", "换", "订", "快", "递", "包", "裹", "商", "场", "市", "货", "品", "消", "费", "花"],
     ["Pola transaksi dan potongan harga (打折/优惠/免费/退换).",
      "Struktur 花 + jumlah uang + 买... dan 值 + harga untuk nilai barang.",
      "Kalimat perbandingan harga dan kualitas (物美价廉 / 性价比高).",
      "Kata penggolong komoditas dan kemasan (件/套/盒/袋/箱/份)."]),
    (72, "Keuangan Pribadi, Bank & Anggaran", "理财储蓄、银行金融与预算",
     "Membahas perbankan, tabungan, pinjaman, mata uang, anggaran rumah tangga, dan perencanaan keuangan.",
     ["bank", "account", "deposit", "save", "savings", "withdraw", "transfer", "loan", "borrow", "lend", "debt", "owe", "credit", "interest", "rate", "currency", "coin", "note", "dollar", "yuan", "wealth", "rich", "wealthy", "poor", "poverty", "budget", "finance", "financial", "fund", "capital", "asset", "property", "tax", "fee", "insurance", "insure", "pocket", "wallet", "purse", "afford", "economical", "frugal", "waste"],
     ["银", "行", "账", "户", "存", "取", "转", "贷", "款", "借", "债", "欠", "信", "用", "利", "率", "货", "币", "财", "富", "穷", "预", "算", "金", "融", "资", "产", "税", "保", "险", "钱", "包", "节", "省", "浪", "费"],
     ["Verba transaksi perbankan (存钱/取钱/转账/办卡/贷款).",
      "Pola 省下... / 浪费... untuk kebiasaan pengelolaan anggaran.",
      "Penggunaan 把 pada pemindahan dana dan penyimpanan aset.",
      "Struktur perbandingan tingkat bunga dan biaya layanan."]),
    (73, "Perusahaan, Pasar & Pemasaran", "企业运营、市场竞争与营销",
     "Membahas pendirian usaha, strategi pasar, persaingan bisnis, kerja sama dagang, dan promosi merek.",
     ["company", "firm", "enterprise", "corporation", "business", "commerce", "commercial", "market", "compete", "competition", "competitive", "rival", "demand", "supply", "trade", "import", "export", "customs", "deal", "negotiate", "contract", "client", "customer", "promote", "promotion", "advertise", "advertisement", "marketing", "sales", "profit", "loss", "earn", "operate", "operation", "run", "found", "establish", "expand", "branch", "headquarters", "partner", "share"],
     ["公", "司", "企", "业", "商", "市", "场", "竞", "争", "需", "求", "供", "应", "贸", "易", "进", "出", "口", "谈", "判", "客", "户", "推", "广", "广", "告", "销", "售", "利", "润", "亏", "损", "赚", "经", "营", "创", "立", "扩", "分", "总", "股"],
     ["Istilah operasional korporasi (成立/经营/扩大/竞争/合作).",
      "Pola 随着...的发展 untuk tren pasar dan perubahan permintaan.",
      "Struktur 既要...又要... dalam strategi bisnis seimbang.",
      "Penggunaan kata depan 面向 / 针对 untuk target pemasaran."]),
    (74, "Kualitas Produk, Merek & Produksi", "产品质量、品牌口碑与生产",
     "Membahas manufaktur, bahan baku, kontrol mutu, desain produk, merek dagang, dan jaminan kualitas.",
     ["quality", "brand", "trademark", "label", "design", "model", "style", "type", "kind", "material", "raw", "produce", "production", "manufacture", "factory", "plant", "workshop", "assemble", "pack", "package", "wrap", "inspect", "guarantee", "warranty", "genuine", "real", "fake", "false", "defect", "damage", "durable", "solid", "fragile", "light", "heavy", "thick", "thin", "smooth", "rough", "soft", "hard", "steel", "iron", "wood", "plastic", "glass", "cloth", "silk", "cotton", "leather", "gold", "silver"],
     ["质", "量", "品", "牌", "标", "设", "计", "款", "式", "型", "材", "料", "原", "生", "产", "制", "造", "厂", "车", "间", "包", "装", "检", "保", "修", "真", "假", "损", "坏", "耐", "固", "轻", "重", "厚", "薄", "软", "硬", "钢", "铁", "木", "塑", "玻", "璃", "丝", "棉", "皮", "金", "银"],
     ["Struktur 由...制成 / 用...做的 untuk menjelaskan bahan baku produk.",
      "Kata sifat komparatif fisik (轻/重/厚/薄/软/硬/结实) dalam spesifikasi.",
      "Pola jaminan mutu (保证质量 / 严格检查 / 符合标准).",
      "Penggunaan 不仅...而且... untuk keunggulan desain dan daya tahan."]),
    (75, "Investasi, Pendapatan & Pembangunan Ekonomi", "经济贸易、收入增长与发展",
     "Membahas ekonomi makro, pertumbuhan pendapatan, investasi, sumber daya, dan kesejahteraan masyarakat.",
     ["economy", "economic", "invest", "investment", "stock", "bond", "income", "revenue", "salary", "rich", "prosper", "prosperous", "develop", "development", "grow", "growth", "increase", "rise", "drop", "fall", "decline", "reduce", "decrease", "crisis", "inflation", "resource", "wealth", "global", "international", "domestic", "region", "local", "urban", "rural", "agriculture", "industry", "modern", "modernize", "reform", "open", "progress", "level", "standard of living"],
     ["经", "济", "投", "资", "股", "收", "入", "繁", "荣", "发", "展", "增", "长", "上", "升", "下", "降", "减", "少", "危", "机", "资", "源", "全", "球", "国", "际", "内", "地", "区", "城", "乡", "农", "工", "现", "代", "改", "革", "开", "放", "富", "裕"],
     ["Verba arah perubahan angka (增长/上升/下降/减少/翻倍).",
      "Pola 越来越... dan 日益... untuk tren pertumbuhan ekonomi.",
      "Struktur 占...的百分之... untuk persentase dan pangsa ekonomi.",
      "Kalimat kompleks sebab-akibat dengan 因此 / 从而 / 使得."]),

    # Modul 5: Teknologi, Sains & Media Digital (Bab 76-80)
    (76, "Internet, Aplikasi & Komunikasi Digital", "网络应用、数字通信与信息",
     "Membahas dunia daring, situs web, media sosial, unggah-unduh, keamanan akun, dan pertukaran informasi.",
     ["internet", "net", "network", "web", "website", "online", "offline", "app", "application", "link", "click", "search", "browse", "download", "upload", "post", "share", "comment", "like", "follow", "account", "password", "login", "register", "message", "text", "chat", "video", "call", "signal", "wifi", "connect", "connection", "disconnect", "wireless", "digital", "virtual", "information", "info", "data", "privacy", "security", "virus", "hack", "platform", "user"],
     ["网", "络", "站", "线", "搜", "索", "浏", "览", "下", "载", "上", "传", "分", "享", "评", "账", "密", "码", "登", "录", "信", "息", "消", "视", "频", "号", "连", "接", "无", "数", "字", "虚", "隐", "私", "病", "毒", "平", "台", "户", "点", "击"],
     ["Ungkapan navigasi digital (上网搜索/点击链接/输入密码/下载资料).",
      "Pola 通过网络... / 在平台上... untuk aktivitas daring.",
      "Penggunaan pelengkap hasil pada aksi digital (保存好/发出去/传上去).",
      "Kalimat peringatan keamanan digital dengan 千万不要 / 务必."]),
    (77, "Perangkat Pintar, Komputer & Data", "智能设备、电脑软件与数据",
     "Membahas perangkat keras, perangkat lunak, layar, baterai, penyimpanan data, dan pemecahan gangguan teknis.",
     ["computer", "laptop", "tablet", "phone", "smartphone", "screen", "display", "keyboard", "mouse", "click", "button", "switch", "power", "battery", "charge", "charger", "plug", "cable", "wire", "software", "hardware", "program", "system", "update", "upgrade", "install", "uninstall", "delete", "save", "store", "memory", "disk", "file", "folder", "backup", "crash", "bug", "error", "restart", "reboot", "smart", "intelligent", "robot", "automatic", "auto", "device", "equipment", "tool", "instrument", "camera", "record"],
     ["电", "脑", "手", "机", "屏", "幕", "键", "盘", "鼠", "标", "按", "钮", "开", "关", "源", "池", "充", "插", "线", "软", "件", "硬", "程", "序", "系", "统", "更", "新", "安", "装", "删", "除", "保", "存", "盘", "重", "启", "智", "能", "机", "器", "自", "动", "设", "备", "仪", "录"],
     ["Instruksi teknis berurutan menggunakan 先...然后...最后....",
      "Pola kalimat 把 untuk pengoperasian perangkat (把软件更新一下).",
      "Ekspresi gangguan teknis (死机了/没电了/打不开/连不上).",
      "Kata kerja hasil dan potensi pada pengoperasian sistem."]),
    (78, "Media Massa, Berita & Iklan", "新闻传媒、广播出版与广告",
     "Membahas jurnalisme, siaran televisi, surat kabar, wawancara media, iklan, dan penyebaran opini publik.",
     ["news", "media", "press", "newspaper", "magazine", "journal", "broadcast", "radio", "tv", "television", "channel", "program", "show", "host", "anchor", "interview", "report", "coverage", "headline", "article", "column", "advertise", "ad", "commercial", "poster", "propaganda", "publicity", "audience", "viewer", "reader", "listener", "live", "record", "episode", "series", "documentary", "publish", "issue", "subscribe", "spread", "popular", "trend", "hot", "viral", "public opinion"],
     ["新", "闻", "媒", "体", "报", "纸", "杂", "志", "广", "播", "电", "视", "频", "道", "节", "目", "主", "持", "采", "访", "道", "栏", "告", "海", "宣", "传", "观", "众", "读", "听", "直", "录", "集", "纪", "出", "版", "订", "阅", "传", "流", "热", "舆"],
     ["Verba peliputan media (采访/报道/播出/发布/宣传).",
      "Pola 据报道 / 据说 untuk mengutip sumber berita.",
      "Struktur 受到...的关注 / 引起...的讨论 dalam berita aktual.",
      "Penggunaan 被 pada liputan media (被媒体广泛报道)."]),
    (79, "Sains, Eksperimen & Inovasi Teknologi", "科学探索、实验发现与创新",
     "Membahas ilmu pengetahuan alam, penemuan, eksperimen, teknologi mutakhir, ruang angkasa, dan inovasi.",
     ["science", "scientific", "technology", "tech", "innovate", "innovation", "invent", "invention", "discover", "discovery", "create", "creation", "creative", "explore", "exploration", "experiment", "test", "research", "lab", "physics", "chemistry", "biology", "math", "mathematics", "astronomy", "space", "universe", "planet", "earth", "moon", "sun", "star", "satellite", "rocket", "launch", "gravity", "light", "sound", "wave", "atom", "cell", "gene", "microscope", "telescope", "formula", "principle", "law", "phenomenon", "advance", "breakthrough"],
     ["科", "学", "技", "术", "创", "新", "发", "明", "现", "造", "探", "索", "实", "验", "物", "理", "化", "生", "数", "天", "文", "宇", "宙", "太", "空", "星", "球", "卫", "火", "箭", "射", "光", "声", "波", "细", "胞", "基", "因", "原", "规", "律", "现", "象", "突", "破"],
     ["Pola deskripsi fenomena ilmiah (通过实验证明 / 这一发现表明).",
      "Kata kerja inovasi (发明/发现/创造/研发) dan perbedaan semantiknya.",
      "Struktur 不仅改变了...而且推动了... dalam wacana iptek.",
      "Penggunaan kata benda abstrak ilmiah sebagai subjek kalimat."]),
    (80, "Energi, Mesin & Infrastruktur Modern", "能源动力、机械工程与设施",
     "Membahas listrik, energi terbarukan, mesin, konstruksi, jembatan, komunikasi fisik, dan fasilitas publik.",
     ["energy", "power", "electricity", "electric", "gas", "oil", "petrol", "fuel", "coal", "solar", "wind", "nuclear", "machine", "engine", "motor", "equipment", "facility", "infrastructure", "construct", "construction", "build", "project", "engineering", "bridge", "tunnel", "dam", "pipe", "wire", "factory", "plant", "station", "repair", "fix", "maintain", "maintenance", "operate", "run", "function", "work", "stop", "break", "fault", "safe", "safety", "danger", "alarm", "warning", "material", "metal", "steel", "concrete"],
     ["能", "源", "动", "力", "电", "气", "油", "煤", "太", "阳", "风", "核", "机", "械", "设", "施", "工", "程", "建", "筑", "桥", "梁", "隧", "道", "管", "厂", "站", "维", "修", "保", "养", "运", "转", "功", "故", "障", "安", "全", "危", "险", "警", "金", "属", "铁"],
     ["Struktur fungsi dan kegunaan (用来... / 起到...的作用).",
      "Kalimat pasif dengan 被 / 由 untuk proses rekayasa dan perawatan.",
      "Ungkapan keselamatan kerja dan pencegahan bahaya (防止/避免/注意安全).",
      "Kolokasi kata kerja teknis (运行/维修/建设/安装/关闭)."]),

    # Modul 6: Perjalanan, Transportasi & Kota (Bab 81-85)
    (81, "Bandara, Keamanan & Penerbangan", "航空出行、安检登机与旅途",
     "Membahas pemeriksaan keamanan, paspor, visa, bagasi, jadwal penerbangan, transit, dan perjalanan jarak jauh.",
     ["airport", "flight", "plane", "airplane", "airline", "board", "boarding", "take off", "land", "landing", "delay", "cancel", "security", "check", "passport", "visa", "customs", "luggage", "baggage", "suitcase", "pack", "check in", "seat", "window", "aisle", "cabin", "crew", "attendant", "pilot", "passenger", "ticket", "book", "reserve", "confirm", "transfer", "transit", "abroad", "overseas", "foreign", "journey", "trip", "voyage", "depart", "departure", "arrive", "arrival", "schedule"],
     ["机", "场", "航", "班", "飞", "登", "起", "降", "落", "延", "误", "取", "消", "安", "检", "护", "照", "签", "证", "海", "关", "行", "李", "箱", "托", "运", "座", "位", "舱", "乘", "客", "票", "预", "订", "转", "出", "国", "旅", "途", "发", "到", "达"],
     ["Ungkapan prosedur bandara (办理登机手续/通过安检/托运行李).",
      "Pola penyebab penundaan (由于天气原因，航班延误了).",
      "Kata depan 提前 + durasi + V untuk ketepatan waktu perjalanan.",
      "Penggunaan 顺便 / 趁着 dalam merencanakan agenda perjalanan."]),
    (82, "Lalu Lintas, Kendaraan & Keselamatan Jalan", "道路交通、车辆驾驶与安全",
     "Membahas berkendara, kemacetan, rambu lalu lintas, transportasi umum, parkir, dan keselamatan di jalan.",
     ["traffic", "road", "street", "avenue", "highway", "lane", "crosswalk", "intersection", "corner", "bridge", "car", "vehicle", "bus", "subway", "metro", "train", "railway", "taxi", "bike", "bicycle", "motorcycle", "ship", "boat", "ferry", "drive", "driver", "license", "park", "parking", "speed", "fast", "slow", "jam", "congestion", "crowd", "accident", "crash", "hit", "bump", "brake", "stop", "turn", "reverse", "overtake", "seatbelt", "helmet", "fine", "violate", "rule", "signal", "light", "fuel", "gas"],
     ["交", "通", "道", "路", "街", "高", "速", "口", "拐", "车", "辆", "汽", "地", "铁", "火", "出", "租", "自", "行", "船", "驾", "驶", "照", "停", "速", "堵", "挤", "事", "故", "撞", "刹", "转", "弯", "违", "章", "罚", "红", "绿", "灯", "油", "安"],
     ["Pola larangan dan kepatuhan lalu lintas (禁止.../遵守交通规则/系好安全带).",
      "Struktur arah perjalanan (沿着...往...走 / 在...拐弯).",
      "Penggunaan 差点儿 untuk kejadian nyaris di jalan raya.",
      "Kalimat perbandingan moda transportasi (比...更方便/更快捷)."]),
    (83, "Pariwisata, Pemandangan & Akomodasi", "旅游观光、风景名胜与住宿",
     "Membahas destinasi wisata, pemandu, hotel, pemandangan indah, foto kenangan, dan pengalaman liburan.",
     ["travel", "tour", "tourism", "tourist", "guide", "sightseeing", "scenery", "view", "landscape", "spot", "attraction", "landmark", "monument", "palace", "temple", "museum", "park", "garden", "zoo", "beach", "island", "mountain", "valley", "waterfall", "lake", "hotel", "inn", "resort", "room", "lobby", "reception", "check out", "souvenir", "photo", "photograph", "picture", "camera", "shoot", "vacation", "holiday", "camp", "hike", "adventure", "explore", "memorable", "wonderful", "magnificent", "famous"],
     ["旅", "游", "导", "观", "光", "风", "景", "名", "胜", "古", "迹", "宫", "寺", "博", "物", "馆", "公", "园", "海", "滩", "岛", "山", "瀑", "湖", "酒", "店", "宾", "房", "退", "纪", "念", "品", "照", "拍", "摄", "假", "期", "露", "营", "徒", "步", "探", "险", "壮"],
     ["Pola 值得 + V untuk merekomendasikan destinasi wisata (非常值得一去).",
      "Struktur 令/让人流连忘返 / 拍了很多照片 dalam cerita liburan.",
      "Penggunaan 过 untuk pengalaman wisata masa lalu.",
      "Kata sifat deskriptif panorama (壮观/迷人/清澈/古老/独特)."]),
    (84, "Tata Ruang Kota, Bangunan & Lingkungan Hunian", "城市建筑、街区布局与居住",
     "Membahas arsitektur, apartemen, sewa rumah, fasilitas umum, tata kota, dan kenyamanan lingkungan tempat tinggal.",
     ["city", "urban", "town", "suburb", "village", "district", "neighborhood", "community", "block", "square", "plaza", "building", "tower", "skyscraper", "apartment", "flat", "house", "villa", "floor", "story", "elevator", "lift", "stairs", "entrance", "exit", "gate", "door", "window", "balcony", "roof", "wall", "yard", "courtyard", "garden", "rent", "lease", "landlord", "tenant", "move", "decorate", "renovate", "location", "convenient", "noisy", "quiet", "crowded", "spacious", "narrow", "wide"],
     ["城", "市", "镇", "郊", "村", "区", "社", "广", "场", "建", "筑", "楼", "大", "厦", "公", "寓", "房", "层", "电", "梯", "入", "出", "口", "门", "窗", "阳", "台", "顶", "墙", "院", "租", "搬", "装", "修", "位", "置", "方", "便", "吵", "静", "宽", "敞", "窄"],
     ["Kalimat eksistensial dengan 存现句 (楼前有一个广场 / 墙上挂着一幅画).",
      "Struktur 离...很近/很远 untuk menjelaskan lokasi strategis hunian.",
      "Pola sewa dan pindahan (租房子/搬家/装修).",
      "Kata penggolong bangunan dan ruangan (栋/座/层/间/套)."]),
    (85, "Geografi, Wilayah & Arah Spasial", "地理风貌、区域位置与空间",
     "Membahas wilayah geografis, batas negara, benua, samudra, arah mata angin, jarak, dan posisi spasial.",
     ["geography", "map", "area", "region", "zone", "territory", "border", "boundary", "capital", "province", "state", "county", "country", "nation", "continent", "ocean", "sea", "coast", "shore", "river", "stream", "basin", "plain", "plateau", "desert", "forest", "jungle", "mountain", "peak", "hill", "island", "peninsula", "north", "south", "east", "west", "center", "central", "middle", "side", "edge", "surface", "bottom", "top", "distance", "far", "near", "direction", "position", "locate", "located", "surround"],
     ["地", "理", "图", "区", "域", "边", "境", "首", "都", "省", "县", "国", "洲", "海", "洋", "岸", "河", "江", "平", "原", "高", "沙", "漠", "森", "林", "山", "峰", "岛", "东", "南", "西", "北", "中", "心", "旁", "侧", "表", "面", "底", "顶", "距", "离", "方", "向", "位", "于", "周", "围"],
     ["Struktur geografis 位于... / 属于... / 靠近... untuk letak wilayah.",
      "Pola jarak 从A到B大约有...公里.",
      "Kata arah majemuk (周围/附近/对面/中央/内部/外部).",
      "Perbandingan bentang alam dan luas wilayah."]),

    # Modul 7: Kesehatan, Kuliner & Gaya Hidup (Bab 86-90)
    (86, "Kesehatan Fisik, Gejala & Medis", "身体健康、病症诊疗与医疗",
     "Membahas pemeriksaan medis, gejala penyakit, pengobatan, pencegahan, nutrisi tubuh, dan pemulihan kesehatan.",
     ["health", "healthy", "body", "physical", "sick", "ill", "illness", "disease", "symptom", "pain", "ache", "hurt", "fever", "cough", "cold", "flu", "allergy", "dizzy", "tired", "weak", "injure", "injury", "wound", "bleed", "blood", "heart", "stomach", "lung", "liver", "bone", "muscle", "skin", "tooth", "eye", "ear", "nose", "arm", "leg", "neck", "shoulder", "breathe", "inhale", "doctor", "nurse", "patient", "hospital", "clinic", "emergency", "examine", "checkup", "diagnose", "treat", "treatment", "cure", "heal", "recover", "surgery", "operation", "medicine", "drug", "pill", "tablet", "injection", "vaccine", "prevent", "hygiene", "sleep", "insomnia", "diet"],
     ["健", "康", "身", "体", "病", "症", "痛", "疼", "烧", "咳", "嗽", "感", "冒", "过", "敏", "晕", "弱", "伤", "血", "心", "胃", "肺", "骨", "皮", "肤", "牙", "医", "护", "院", "急", "诊", "检", "查", "治", "疗", "康", "复", "手", "术", "药", "打", "针", "疫", "苗", "预", "防", "卫", "睡", "眠", "鼻", "胳", "膊", "吸"],
     ["Ekspresi keluhan kesehatan dan saran dokter (感觉不舒服/按时吃药/多休息).",
      "Pola pencegahan penyakit (预防.../增强免疫力/保持健康).",
      "Struktur 动词 + 得 + 很厉害 untuk intensitas gejala.",
      "Penggunaan 千万别 / 尽量少 untuk pantangan medis."]),
    (87, "Olahraga, Kebugaran & Semangat Kompetisi", "体育健身、竞技赛事与活力",
     "Membahas cabang olahraga, latihan kebugaran, pertandingan, skor, kemenangan, kekalahan, dan sportivitas.",
     ["sport", "sports", "exercise", "workout", "fitness", "gym", "run", "jog", "sprint", "swim", "jump", "climb", "skate", "ski", "ball", "football", "soccer", "basketball", "tennis", "badminton", "volleyball", "pingpong", "match", "game", "contest", "competition", "tournament", "olympic", "champion", "winner", "medal", "gold", "silver", "bronze", "trophy", "score", "point", "win", "lose", "defeat", "draw", "tie", "team", "player", "athlete", "coach", "referee", "audience", "cheer", "record", "break", "energy", "strength", "strong", "active", "sweat", "stretch"],
     ["体", "育", "运", "动", "健", "身", "跑", "游", "泳", "跳", "爬", "滑", "球", "赛", "竞", "冠", "军", "奖", "牌", "杯", "分", "赢", "输", "胜", "败", "队", "员", "练", "裁", "判", "加", "油", "纪", "录", "破", "力", "强", "壮", "汗", "活"],
     ["Pola hasil pertandingan (赢了比赛/打破纪录/获得冠军).",
      "Pelengkap arah dan hasil pada aksi olahraga (跑得快/跳得高/坚持下来).",
      "Struktur 通过锻炼...使身体更健康 untuk manfaat kebugaran.",
      "Ungkapan semangat dan sportivitas (加油/重在参与/不放弃)."]),
    (88, "Kuliner, Cita Rasa & Pola Makan", "饮食烹饪、风味口感与营养",
     "Membahas bahan makanan, teknik memasak, cita rasa, gizi, restoran, dan etika bersantap.",
     ["food", "dish", "meal", "lunch", "dinner", "breakfast", "cuisine", "cook", "cooking", "boil", "fry", "roast", "bake", "steam", "stew", "grill", "cut", "chop", "mix", "stir", "taste", "flavor", "delicious", "yummy", "sweet", "sour", "bitter", "spicy", "hot", "salty", "bland", "fresh", "crispy", "tender", "greasy", "oily", "smell", "aroma", "fragrant", "hungry", "full", "thirsty", "appetite", "nutrition", "vitamin", "protein", "vegetable", "fruit", "grape", "tomato", "meat", "pork", "beef", "chicken", "fish", "seafood", "rice", "noodle", "soup", "sauce", "vinegar", "salt", "sugar", "oil", "tea", "coffee", "wine", "alcohol", "drink", "beverage", "snack", "dessert", "menu", "order", "restaurant", "kitchen", "bowl", "plate", "chopsticks", "spoon", "fork", "knife", "raw"],
     ["食", "菜", "饭", "餐", "烹", "煮", "炒", "烤", "蒸", "炖", "切", "味", "道", "香", "甜", "酸", "苦", "辣", "咸", "淡", "鲜", "脆", "嫩", "油", "腻", "饿", "饱", "渴", "胃", "口", "营", "养", "蔬", "果", "肉", "鱼", "米", "面", "汤", "酱", "醋", "盐", "糖", "茶", "酒", "饮", "点", "心", "厨", "碗", "盘", "筷", "勺", "生", "葡", "萄", "西红柿"],
     ["Deskripsi cita rasa dengan pola 又...又... (又香又脆 / 又甜又酸).",
      "Kalimat instruksi resep memakai 把 (把蔬菜洗干净，然后放进锅里炒).",
      "Ungkapan pemesanan dan preferensi makanan (忌口/清淡/营养均衡).",
      "Kata penggolong hidangan dan peralatan makan (道/盘/碗/杯/双/把)."]),
    (89, "Rumah Tangga, Perabot & Kebersihan", "居家生活、日用器具与整理",
     "Membahas perlengkapan rumah tangga, perabotan, pekerjaan rumah, kerapian, dan kenyamanan domestik.",
     ["home", "household", "domestic", "furniture", "table", "desk", "chair", "sofa", "bed", "cabinet", "shelf", "closet", "wardrobe", "drawer", "mirror", "curtain", "carpet", "rug", "blanket", "quilt", "pillow", "sheet", "towel", "soap", "shampoo", "toothbrush", "toothpaste", "broom", "mop", "trash", "garbage", "rubbish", "bin", "bucket", "clean", "tidy", "neat", "mess", "messy", "dirty", "dust", "wash", "laundry", "dry", "iron", "fold", "sweep", "wipe", "arrange", "organize", "store", "appliance", "fridge", "refrigerator", "washer", "air conditioner", "heater", "fan", "lamp", "light", "bulb", "key", "lock", "umbrella", "box", "bag", "bottle", "cup", "pot", "pan"],
     ["家", "具", "桌", "椅", "沙", "发", "床", "柜", "抽", "屉", "镜", "窗", "帘", "毯", "被", "枕", "毛", "巾", "肥", "皂", "牙", "刷", "垃", "圾", "桶", "干", "净", "整", "齐", "乱", "脏", "灰", "洗", "晒", "叠", "扫", "擦", "收", "拾", "冰", "箱", "空", "调", "灯", "钥", "匙", "锁", "伞", "盒", "袋", "瓶", "杯", "锅"],
     ["Kalimat 把 untuk merapikan rumah (把房间打扫干净 / 把衣服叠整齐).",
      "Pelengkap hasil pekerjaan rumah (洗干净/擦亮/收好/放回原处).",
      "Kalimat eksistensial tata letak perabot (客厅里摆着一套沙发).",
      "Kata penggolong benda rumah tangga (张/把/台/盏/条/个/只)."]),
    (90, "Mode, Penampilan & Kebiasaan Harian", "衣着打扮、外貌形象与作息",
     "Membahas busana, gaya penampilan, perawatan diri, rutinitas harian, dan keseimbangan hidup.",
     ["clothes", "clothing", "wear", "dress", "suit", "shirt", "coat", "jacket", "sweater", "pants", "trousers", "skirt", "shoes", "boots", "socks", "hat", "cap", "scarf", "gloves", "belt", "tie", "glasses", "watch", "jewelry", "ring", "necklace", "fashion", "style", "trendy", "match", "fit", "size", "loose", "tight", "color", "bright", "dark", "plain", "pattern", "appearance", "look", "handsome", "pretty", "beautiful", "ugly", "tall", "short", "thin", "slim", "fat", "hair", "haircut", "shave", "makeup", "skin", "routine", "daily", "wake", "get up", "nap", "rest", "relax", "hobby", "leisure", "weekend"],
     ["衣", "服", "穿", "戴", "装", "衬", "衫", "外", "套", "裤", "裙", "鞋", "袜", "帽", "围", "巾", "手", "领", "带", "眼", "镜", "表", "首", "饰", "时", "尚", "搭", "配", "合", "适", "尺", "寸", "松", "紧", "颜", "色", "漂", "亮", "帅", "美", "丑", "瘦", "胖", "头", "发", "理", "化", "妆", "作", "息", "休", "闲"],
     ["Perbedaan verba pemakaian 穿 (pakaian/sepatu) vs 戴 (aksesori/kacamata/topi).",
      "Struktur 显得 + kata sifat (这件衣服穿起来显得很精神).",
      "Pola kecocokan ukuran dan warna (大小正好/颜色很搭配).",
      "Ungkapan rutinitas seimbang (早睡早起/规律作息/劳逸结合)."]),

    # Modul 8: Seni, Budaya, Sejarah & Alam (Bab 91-95)
    (91, "Film, Musik & Seni Pertunjukan", "影视音乐、舞台演出与娱乐",
     "Membahas perfilman, musik, konser, teater, akting, hiburan, dan apresiasi karya pertunjukan.",
     ["film", "movie", "cinema", "theater", "theatre", "stage", "play", "drama", "opera", "comedy", "tragedy", "plot", "story", "scene", "role", "character", "act", "perform", "performance", "show", "concert", "music", "song", "melody", "rhythm", "lyrics", "sing", "dance", "band", "orchestra", "instrument", "piano", "guitar", "violin", "drum", "director", "star", "celebrity", "fan", "ticket", "applause", "clap", "cheer", "entertain", "entertainment", "amuse", "fun", "funny", "humor", "game", "chess", "magic", "circus"],
     ["电", "影", "院", "剧", "舞", "台", "戏", "喜", "悲", "情", "节", "角", "色", "演", "出", "表", "音", "乐", "歌", "曲", "旋", "律", "节", "奏", "唱", "跳", "乐", "器", "钢", "琴", "导", "明", "星", "粉", "丝", "票", "掌", "声", "娱", "游", "棋", "魔", "术"],
     ["Pola ulasan karya seni (这部电影不仅画面优美，而且剧情非常感人).",
      "Verba panggung dan apresiasi (主演/导演/演奏/鼓掌/深受喜爱).",
      "Kata penggolong karya hiburan (部/场/首/支/段/出).",
      "Struktur 对...充满兴趣 / 给观众留下深刻印象."]),
    (92, "Seni Rupa, Sastra & Estetika", "艺术创作、文学欣赏与审美",
     "Membahas seni lukis, kaligrafi, patung, sastra, puisi, novel, pameran, dan nilai keindahan.",
     ["art", "artistic", "paint", "painting", "draw", "drawing", "sketch", "brush", "ink", "calligraphy", "sculpture", "statue", "carve", "craft", "pottery", "exhibit", "exhibition", "gallery", "masterpiece", "work", "create", "inspiration", "style", "classic", "classical", "literature", "literary", "poem", "poetry", "poet", "novel", "fiction", "essay", "prose", "myth", "legend", "fable", "proverb", "idiom", "aesthetic", "beauty", "graceful", "elegant", "exquisite", "vivid", "unique", "original", "appreciate", "admire", "collect", "collection"],
     ["艺", "术", "画", "绘", "笔", "墨", "书", "法", "雕", "塑", "刻", "工", "陶", "展", "览", "作", "品", "经", "典", "文", "学", "诗", "词", "小", "说", "散", "神", "话", "传", "成", "语", "审", "美", "优", "雅", "精", "致", "生", "动", "独", "特", "欣", "赏", "收", "藏"],
     ["Ungkapan apresiasi estetika (构图精巧/描写生动/富有艺术魅力).",
      "Pola perbandingan gaya klasik vs modern (既有传统韵味，又有现代气息).",
      "Kata penggolong karya seni dan sastra (幅/张/首/篇/部/件).",
      "Struktur 值得细细品味 / 令人赞叹不已."]),
    (93, "Tradisi, Adat Istiadat & Warisan Budaya", "传统文化、风俗习惯与遗产",
     "Membahas sejarah, perayaan tradisional, adat istiadat, warisan budaya, nilai luhur, dan pertukaran lintas budaya.",
     ["culture", "cultural", "tradition", "traditional", "custom", "habit", "festival", "holiday", "celebrate", "celebration", "ceremony", "ritual", "lantern", "firework", "dragon", "lunar", "ancestor", "heritage", "legacy", "relic", "antique", "history", "historical", "ancient", "dynasty", "empire", "emperor", "king", "queen", "hero", "origin", "root", "inherit", "pass down", "preserve", "symbol", "symbolize", "represent", "meaning", "folk", "ethnic", "minority", "religion", "temple", "belief", "faith", "exchange", "civilization"],
     ["文", "化", "传", "统", "风", "俗", "节", "庆", "祝", "仪", "式", "灯", "笼", "烟", "花", "龙", "祖", "先", "遗", "产", "古", "迹", "历", "史", "朝", "代", "皇", "英", "雄", "起", "源", "继", "承", "保", "留", "象", "征", "代", "表", "民", "间", "族", "宗", "教", "信", "仰", "交", "流", "明"],
     ["Pola sejarah dan pelestarian (有着悠久的历史 / 世代相传 / 象征着...).",
      "Struktur 具有...特色 / 体现了...精神 untuk identitas budaya.",
      "Kalimat pasif formal untuk warisan (被列入世界文化遗产名录).",
      "Perbandingan adat lintas bangsa menggunakan 与...不同的是."]),
    (94, "Alam Semesta, Cuaca & Ekosistem", "自然生态、气候变化与景物",
     "Membahas iklim, cuaca ekstrem, musim, bentang alam, fenomena langit, dan dinamika ekosistem bumi.",
     ["nature", "natural", "weather", "climate", "season", "spring", "summer", "autumn", "fall", "winter", "temperature", "celsius", "warm", "cool", "cold", "hot", "freeze", "freezing", "melt", "rain", "storm", "thunder", "lightning", "wind", "blow", "breeze", "typhoon", "snow", "frost", "fog", "mist", "cloud", "sunny", "clear", "dry", "humid", "wet", "damp", "flood", "drought", "earthquake", "disaster", "sky", "sunrise", "sunset", "rainbow", "shadow", "shade", "soil", "sand", "stone", "rock", "mud", "water", "wave", "tide", "ice", "fire", "flame", "smoke"],
     ["自", "然", "天", "气", "候", "季", "春", "夏", "秋", "冬", "温", "暖", "凉", "冷", "热", "冻", "融", "雨", "暴", "雷", "闪", "风", "台", "雪", "霜", "雾", "云", "晴", "干", "燥", "潮", "湿", "洪", "旱", "地", "震", "灾", "害", "空", "虹", "影", "土", "沙", "石", "泥", "水", "浪", "冰", "火", "烟", "吹", "摄氏度"],
     ["Pola perubahan cuaca dan musim (气温骤降 / 渐渐转暖 / 刮起大风).",
      "Kalimat sebab-akibat bencana alam (由于连续暴雨，引发了洪水).",
      "Kata kerja proses alam (融化/结冰/蒸发/绽放/枯萎).",
      "Penggunaan 随着季节的变化 untuk transisi kondisi alam."]),
    (95, "Lingkungan Hidup, Konservasi & Hewan", "环保节能、生态保护与生物",
     "Membahas perlindungan lingkungan, polusi, daur ulang, flora, fauna, dan keberlanjutan bumi.",
     ["environment", "environmental", "ecology", "ecological", "protect", "protection", "conserve", "conservation", "green", "clean", "pollute", "pollution", "waste", "garbage", "recycle", "reuse", "save", "conserve", "carbon", "emission", "smoke", "dust", "noise", "plant", "tree", "forest", "grass", "flower", "leaf", "root", "seed", "grow", "bloom", "animal", "wildlife", "creature", "species", "pet", "dog", "cat", "bird", "panda", "tiger", "lion", "elephant", "monkey", "rabbit", "insect", "butterfly", "bee", "ant", "fish", "whale", "endangered", "extinct", "survive", "survival", "habitat", "harmonious", "sustainable"],
     ["环", "境", "生", "态", "保", "护", "绿", "污", "染", "废", "回", "收", "节", "约", "碳", "排", "植", "树", "林", "草", "花", "叶", "根", "种", "动", "物", "野", "宠", "鸟", "熊", "猫", "虎", "象", "猴", "兔", "虫", "蝶", "蜂", "鱼", "濒", "危", "灭", "绝", "存", "和", "谐", "持", "续"],
     ["Pola seruan pelestarian (保护环境人人有责 / 减少污染 / 节约资源).",
      "Struktur 如果不...就会... untuk dampak kerusakan ekosistem.",
      "Penggunaan 呼吁 / 提倡 / 采取措施 dalam kampanye lingkungan.",
      "Kata penggolong flora dan fauna (棵/朵/片/只/头/条/群)."]),

    # Modul 9: Masyarakat, Hukum, Nilai & Peristiwa (Bab 96-100)
    (96, "Hukum, Aturan & Ketertiban Umum", "法律法规、制度规范与秩序",
     "Membahas undang-undang, hak dan kewajiban warga, keadilan, ketertiban, kontrak, dan kepatuhan aturan.",
     ["law", "legal", "illegal", "crime", "criminal", "guilty", "innocent", "court", "judge", "trial", "case", "evidence", "witness", "arrest", "prison", "jail", "punish", "sentence", "fine", "police", "security", "order", "discipline", "rule", "regulation", "principle", "right", "rights", "obligation", "duty", "fair", "fairness", "just", "justice", "equal", "equality", "freedom", "liberty", "protect", "defend", "violate", "break", "obey", "comply", "forbid", "prohibit", "ban", "allow", "permit", "permission", "license", "official", "government", "authority", "citizen", "public"],
     ["法", "律", "违", "罪", "案", "件", "审", "判", "证", "捕", "狱", "罚", "警", "秩", "序", "纪", "规", "原", "则", "权", "义", "务", "公", "平", "正", "等", "自", "由", "维", "护", "遵", "守", "禁", "止", "允", "许", "执", "政", "府", "官", "民", "众"],
     ["Ungkapan legal dan normatif (依法.../严禁.../有权.../承担责任).",
      "Pola pasif hukum (被依法追究责任 / 受到法律保护).",
      "Struktur 任何人都必须... / 不得... dalam teks peraturan resmi.",
      "Perbedaan 必须 (wajib mutlak), 应当 (sepatutnya), dan 严禁 (dilarang keras)."]),
    (97, "Isu Sosial, Kesejahteraan & Komunitas", "社会民生、公益福利与社区",
     "Membahas kehidupan bermasyarakat, kepedulian sosial, sukarelawan, generasi, demografi, dan kesejahteraan publik.",
     ["society", "social", "public", "community", "population", "people", "citizen", "resident", "youth", "teenager", "adult", "elderly", "senior", "generation", "gender", "male", "female", "charity", "donate", "donation", "volunteer", "help", "aid", "rescue", "relief", "support", "welfare", "pension", "medical", "housing", "education", "employment", "poverty", "gap", "peace", "war", "conflict", "harmony", "unity", "cooperate", "contribute", "contribution", "dedicate", "sacrifice", "influence", "impact", "phenomenon", "issue", "concern", "attention"],
     ["社", "会", "公", "众", "益", "人", "口", "居", "民", "青", "年", "老", "代", "性", "别", "慈", "善", "捐", "赠", "志", "愿", "救", "援", "扶", "福", "利", "养", "就", "业", "贫", "困", "和", "平", "战", "争", "谐", "团", "结", "贡", "献", "奉", "影", "响", "现", "象", "关", "注"],
     ["Pola dampak sosial (对社会产生了深远影响 / 引起广泛关注).",
      "Struktur 越来越多的人开始... untuk pergeseran kebiasaan masyarakat.",
      "Ungkapan kepedulian publik (伸出援手 / 奉献爱心 / 积极参与公益).",
      "Penggunaan 作为...的一员 untuk peran warga dalam komunitas."]),
    (98, "Masalah, Risiko & Pemecahan Konflik", "问题挑战、风险应对与解决",
     "Membahas identifikasi masalah, krisis, konflik, risiko, penanggulangan, kompromi, dan solusi konstruktif.",
     ["problem", "issue", "trouble", "difficulty", "hardship", "obstacle", "barrier", "crisis", "risk", "danger", "threat", "conflict", "dispute", "quarrel", "fight", "misunderstand", "mistake", "error", "fault", "blame", "accuse", "avoid", "prevent", "escape", "face", "confront", "deal", "handle", "cope", "solve", "solution", "resolve", "settle", "compromise", "recover", "remedy", "improve", "rescue", "save", "emergency", "urgent", "serious", "severe", "grave", "complex", "complicated", "mess", "chaos", "luck", "lucky", "unfortunate", "accident"],
     ["问", "题", "麻", "烦", "困", "难", "阻", "碍", "危", "机", "风", "险", "威", "胁", "冲", "突", "矛", "盾", "吵", "误", "会", "错", "责", "怪", "避", "免", "防", "逃", "面", "对", "应", "处", "解", "决", "妥", "协", "弥", "补", "紧", "急", "严", "重", "复", "杂", "混", "乱", "幸", "运", "意", "外"],
     ["Pola identifikasi dan solusi (针对这一问题，我们应当采取有效措施).",
      "Struktur 即使遇到...也不要... untuk ketangguhan menghadapi risiko.",
      "Verba penanganan krisis (避免/防止/克服/化解/弥补).",
      "Penggunaan 否则 / 要不然 untuk konsekuensi jika masalah diabaikan."]),
    (99, "Perubahan, Tren & Dinamika Zaman", "时代变迁、趋势发展与改革",
     "Membahas transformasi sosial, inovasi zaman, tren masa depan, reformasi, dan adaptasi terhadap perubahan.",
     ["change", "transform", "turn", "shift", "vary", "alter", "trend", "tendency", "direction", "future", "past", "present", "era", "age", "epoch", "period", "century", "decade", "modern", "contemporary", "traditional", "new", "old", "fresh", "outdated", "replace", "substitute", "update", "upgrade", "reform", "revolution", "evolve", "evolution", "progress", "advance", "backward", "appear", "emerge", "arise", "disappear", "vanish", "exist", "remain", "keep", "maintain", "continue", "last", "spread", "popularize"],
     ["变", "化", "转", "移", "趋", "势", "未", "来", "过", "去", "当", "代", "时", "世", "纪", "现", "新", "旧", "替", "代", "更", "改", "革", "进", "步", "落", "后", "出", "现", "消", "失", "存", "在", "保", "持", "维", "继", "续", "普", "及"],
     ["Pola transformasi waktu (随着时代的变迁 / 发生了翻天覆地的变化).",
      "Struktur 从...转变为... / 由...代替 untuk perubahan peran.",
      "Adverbia temporalitas tren (日益/逐步/不断/迅速).",
      "Perbandingan masa lalu dan masa kini (过去...而如今...)."]),
    (100, "Perbandingan, Penilaian & Standar Mutu", "比较衡量、评价标准与优劣",
     "Membahas evaluasi objektif, kelebihan dan kekurangan, kriteria penilaian, kemiripan, serta perbedaan.",
     ["compare", "comparison", "contrast", "similar", "resemble", "same", "identical", "different", "difference", "differ", "distinguish", "distinct", "unique", "special", "ordinary", "common", "normal", "unusual", "rare", "strange", "advantage", "merit", "strength", "disadvantage", "shortcoming", "weakness", "flaw", "excellent", "outstanding", "perfect", "ideal", "good", "bad", "poor", "terrible", "awful", "better", "best", "worse", "worst", "standard", "criterion", "grade", "rank", "rate", "score", "value", "worth", "meaningful", "useless", "useful", "important", "vital", "crucial", "major", "minor", "primary", "secondary"],
     ["比", "较", "对", "相", "似", "同", "异", "差", "别", "区", "分", "独", "特", "普", "通", "正", "常", "罕", "见", "奇", "优", "点", "长", "缺", "弱", "秀", "完", "美", "理", "想", "糟", "糕", "标", "准", "等", "级", "价", "值", "意", "义", "重", "要", "关", "键", "主", "次"],
     ["Struktur perbandingan lengkap (与...相比 / 比起...来 / A不如B).",
      "Pola evaluasi seimbang (既有优点，也有不足 / 利弊共存).",
      "Penggunaan 相比之下 / 相对而言 sebagai penanda kontras wacana.",
      "Kata sifat penilaian presisi (显着/突出/明显/微弱/关键)."]),

    # Modul 10: Logika Wacana, Tata Bahasa Lanjutan & Sintesis HSK 4 (Bab 101-105)
    (101, "Waktu, Durasi, Urutan & Momentum", "时间节点、过程顺序与节奏",
     "Menguasai penanda waktu presisi, durasi, urutan kronologis, frekuensi, ketepatan waktu, dan momentum aksi.",
     ["time", "moment", "instant", "second", "minute", "hour", "day", "week", "month", "year", "century", "morning", "noon", "afternoon", "evening", "night", "midnight", "dawn", "dusk", "today", "tomorrow", "yesterday", "recently", "lately", "soon", "immediately", "right away", "at once", "suddenly", "gradually", "finally", "eventually", "meanwhile", "meantime", "during", "while", "before", "after", "since", "until", "till", "forever", "permanent", "temporary", "brief", "short", "long", "early", "late", "punctual", "on time", "delay", "postpone", "advance", "ahead", "order", "sequence", "first", "next", "then", "last", "already", "yet", "still", "always", "often", "seldom", "never", "ever", "once", "twice", "again", "regular", "occasional"],
     ["时", "间", "刻", "瞬", "秒", "钟", "日", "周", "月", "年", "早", "午", "晚", "夜", "近", "立", "即", "马", "上", "突", "然", "逐", "渐", "终", "于", "同", "期", "之", "前", "后", "自", "直", "永", "远", "暂", "短", "久", "提", "推", "迟", "顺", "序", "首", "先", "接", "着", "已", "仍", "永", "偶", "尔", "曾", "经", "重", "复", "空"],
     ["Penanda kronologi wacana (首先...其次...接着...最后...).",
      "Perbedaan adverbia temporal 曾经 (pernah), 已经 (sudah), 仍然 (masih), 终于 (akhirnya).",
      "Pola durasi dan batas waktu (自从...以来 / 直到...才... / 在...期间).",
      "Ungkapan kesegeraan dan jeda (立刻/马上/暂时/趁早/及时)."]),
    (102, "Kuantitas, Satuan Penggolong & Proporsi", "数量计量、量词搭配与比例",
     "Menguasai kata penggolong HSK 4, satuan ukur, pecahan, persentase, estimasi jumlah, dan skala kuantitatif.",
     ["number", "amount", "quantity", "total", "sum", "count", "calculate", "measure", "unit", "meter", "kilometer", "centimeter", "gram", "kilogram", "ton", "liter", "square", "degree", "percent", "percentage", "ratio", "proportion", "rate", "half", "quarter", "double", "twice", "fold", "multiple", "single", "pair", "couple", "dozen", "hundred", "thousand", "million", "billion", "zero", "many", "much", "few", "little", "several", "most", "all", "whole", "entire", "part", "portion", "section", "piece", "slice", "sheet", "drop", "bunch", "pile", "row", "line", "group", "crowd", "batch", "set", "series", "enough", "sufficient", "lack", "shortage", "excess", "extra", "limit", "maximum", "minimum", "average", "about", "around", "approximately"],
     ["数", "量", "总", "计", "算", "测", "米", "克", "吨", "度", "百", "分", "比", "例", "半", "倍", "单", "双", "对", "千", "万", "亿", "多", "少", "全", "整", "部", "片", "张", "颗", "粒", "滴", "束", "堆", "排", "列", "群", "批", "套", "足", "够", "缺", "乏", "余", "限", "均", "约", "左", "右", "座", "栋", "辆", "趟", "顿", "场", "篇", "首", "封", "支", "根", "条", "块", "份"],
     ["Pemakaian kata penggolong khusus HSK 4 (份/批/趟/顿/颗/场/幅/项/届).",
      "Struktur proporsi dan perkiraan (大约/左右/以上/以下/百分之/几倍).",
      "Pola kecukupan dan kekurangan (足够.../缺乏.../远远不够).",
      "Penggunaan kata bilangan bertingkat dan kelipatan dalam data."]),
    (103, "Kausalitas, Syarat & Hubungan Logis", "因果条件、转折递进与逻辑",
     "Menguasai konjungsi kompleks, kalimat majemuk bertingkat, hubungan sebab-akibat, konsesif, dan syarat logis.",
     ["because", "since", "therefore", "so", "thus", "hence", "consequently", "reason", "cause", "effect", "result", "lead to", "if", "suppose", "assume", "unless", "only if", "as long as", "provided", "whether", "no matter", "whatever", "however", "although", "though", "even though", "even if", "despite", "in spite of", "but", "yet", "still", "nevertheless", "whereas", "while", "instead", "rather", "otherwise", "or", "either", "neither", "nor", "both", "and", "besides", "moreover", "furthermore", "in addition", "apart from", "except", "not only", "as well as", "so that", "in order to", "for the sake of", "according to", "based on", "due to", "owing to", "thanks to", "regarding", "concerning", "about", "towards"],
     ["因", "为", "由", "于", "所", "以", "此", "而", "致", "如", "果", "假", "设", "若", "除", "非", "只", "要", "无", "论", "不", "管", "虽", "然", "尽", "管", "即", "使", "就", "算", "但", "可", "却", "反", "否", "则", "或", "既", "又", "且", "况", "另", "外", "了", "以", "便", "免", "得", "按", "照", "根", "据", "凭", "靠", "多", "亏", "幸", "关", "对", "向", "朝", "往", "顺"],
     ["Kalimat majemuk konsesif (尽管...还是... / 即使...也... / 既然...就...).",
      "Pola kausalitas formal (由于...因此... / 之所以...是因为...).",
      "Konjungsi korelatif bertingkat (不仅...而且... / 宁可...也不... / 与其...不如...).",
      "Kata depan rujukan dan tujuan (根据/按照/为了/以免/关于/对于)."]),
    (104, "Modalitas, Derajat Penegasan & Nuansa Tutur", "语气副词、程度表达与情态",
     "Menguasai adverbia modal, derajat kepastian, penegasan retoris, perkiraan, dan nuansa pragmatis penutur asli.",
     ["must", "should", "ought", "need", "have to", "can", "could", "may", "might", "will", "would", "dare", "willing", "certain", "certainly", "sure", "surely", "definitely", "absolutely", "indeed", "really", "truly", "actually", "in fact", "obviously", "clearly", "apparently", "naturally", "of course", "probably", "possibly", "perhaps", "maybe", "seem", "appear", "almost", "nearly", "hardly", "barely", "scarcely", "merely", "only", "just", "simply", "even", "especially", "particularly", "extremely", "very", "quite", "rather", "fairly", "too", "so", "slightly", "somewhat", "completely", "totally", "entirely", "thoroughly", "gradually", "unexpectedly", "surprisingly", "fortunately", "unfortunately", "anyway", "anyhow", "in short", "actually", "honestly", "frankly"],
     ["必", "须", "应", "该", "需", "敢", "肯", "愿", "定", "确", "实", "真", "正", "竟", "然", "居", "果", "显", "当", "可", "能", "也", "许", "大", "概", "恐", "怕", "似", "乎", "好", "像", "几", "乎", "差", "点", "简", "直", "仅", "只", "光", "特", "别", "尤", "其", "极", "十", "分", "相", "颇", "稍", "略", "完", "全", "彻", "底", "总", "之", "反", "正", "幸", "亏", "偏", "难", "道", "何", "必", "究", "竟", "到", "底", "啊", "呀", "吧", "嘛", "呢"],
     ["Nuansa adverbia modal terduga vs tak terduga (果然 vs 竟然/居然).",
      "Penegasan retoris dan penyelidikan (难道...吗 / 到底 / 究竟 / 何必).",
      "Derajat kepastian dan perkiraan (肯定/未必/恐怕/大概/似乎/简直).",
      "Partikel akhir dan penanda ringkasan wacana (总之/反正/其实/说白了)."]),
    (105, "Grand Sintesis HSK 4: Wacana Akademik & Evaluasi Akhir", "高阶融通、篇章综合与终极测评",
     "Mengintegrasikan seluruh 1.000 kosakata New HSK 4 dalam wacana analitis, abstraksi konsep, dan evaluasi komprehensif tingkat menengah-atas.",
     ["summarize", "summary", "conclude", "overview", "overall", "comprehensive", "general", "whole", "integrate", "combine", "connect", "relate", "relationship", "link", "system", "structure", "frame", "core", "key", "central", "essential", "basic", "fundamental", "background", "context", "situation", "circumstance", "condition", "state", "status", "detail", "specific", "concrete", "abstract", "aspect", "factor", "element", "feature", "characteristic", "role", "function", "effect", "meaning", "significance", "purpose", "aim", "goal", "achieve", "complete", "accomplish", "fulfill", "master", "fluent", "advanced", "graduate", "congratulate"],
     ["综", "合", "总", "结", "概", "全", "面", "整", "体", "结", "构", "核", "心", "关", "键", "基", "本", "础", "背", "景", "情", "况", "状", "态", "细", "节", "具", "方", "面", "因", "素", "特", "征", "作", "用", "意", "义", "目", "的", "实", "现", "完", "成", "达", "圆", "满", "祝", "贺", "掌", "握"],
     ["Integrasi wacana multi-paragraf (总而言之 / 综上所述 / 从整体来看).",
      "Struktur analisis faktor dan aspek (从...方面来看 / 受到多种因素的影响).",
      "Sintesis pola kalimat kompleks HSK 4 (把/被/连...都.../越...越.../只有...才...).",
      "Evaluasi komprehensif 1.000 kosakata resmi New HSK 4 siap menuju HSK 5."]),
]

assert len(CHAPTER_SPECS) == 50, f"Expected 50 chapters, got {len(CHAPTER_SPECS)}"


def clean_category(cat):
    if not cat:
        return "Kosakata"
    c = cat.strip()
    replacements = {
        "（verb）": "Kata Kerja",
        "（adverb）": "Kata Keterangan",
        "（noun）": "Kata Benda",
        "（adj）": "Kata Sifat",
        "（adjective）": "Kata Sifat",
        "（pronoun）": "Kata Ganti",
        "（conjunction）": "Kata Sambung",
        "（preposition）": "Kata Depan",
        "（measure word）": "Satuan",
        "（auxiliary）": "Partikel",
        "（interjection）": "Kata Seru",
        "（numeral）": "Kata Bilangan",
        "（suffix）": "Akhiran",
        "（prefix）": "Awalan",
        "（": "(",
        "）": ")",
    }
    for k, v in replacements.items():
        c = c.replace(k, v)
    # Deduplicate slash-separated parts
    parts = [p.strip() for p in c.split("/") if p.strip()]
    dedup = list(dict.fromkeys(parts))
    return " / ".join(dedup)


def clean_meaning(m):
    if not m:
        return ""
    s = m.strip()
    s = s.replace("（", "(").replace("）", ")").replace("；", "; ")
    # Split on ; then , and deduplicate repeated identical tokens like "mentah, mentah, mentah"
    semi_parts = []
    for sp in s.split(";"):
        sp = sp.strip()
        if not sp:
            continue
        comma_parts = []
        seen = set()
        for cp in sp.split(","):
            cp_clean = re.sub(r"\s+", " ", cp.strip())
            if not cp_clean:
                continue
            key = cp_clean.lower()
            if key not in seen:
                seen.add(key)
                comma_parts.append(cp_clean)
        if comma_parts:
            semi_parts.append(", ".join(comma_parts))
    res = "; ".join(semi_parts)
    # Clean overly verbose "untuk " prefix duplicates
    res = re.sub(r"\s+", " ", res).strip()
    return res


def score_word_for_chapter(item, spec):
    _, _, _, _, en_kws, zh_kws, _ = spec
    hanzi = item["hanzi"]
    en = (item.get("en") or "").lower()
    cat = (item.get("category") or "").lower()

    score = 0.0
    # Hanzi char / substring match
    for zk in zh_kws:
        if zk == hanzi:
            score += 12.0
        elif zk in hanzi:
            score += 4.5 if len(zk) >= 2 else 2.2

    # English gloss keyword match (word boundary preferred)
    en_tokens = set(re.findall(r"[a-z]+", en))
    for ek in en_kws:
        if " " in ek:
            if ek in en:
                score += 6.0
        else:
            if ek in en_tokens:
                score += 5.0
            elif len(ek) >= 4 and ek in en:
                score += 2.5

    # Category affinity boost for grammar/quantifier/logic chapters
    ch_num = spec[0]
    if ch_num == 102 and ("satuan" in cat or "bilangan" in cat):
        score += 10.0
    if ch_num == 103 and ("sambung" in cat or "depan" in cat):
        score += 10.0
    if ch_num == 104 and ("keterangan" in cat or "seru" in cat or "partikel" in cat):
        score += 7.0
    if ch_num == 101 and any(k in en for k in ["time", "year", "month", "day", "hour", "minute", "before", "after", "early", "late"]):
        score += 3.0

    return score


def allocate_words(raw_data):
    """
    Greedy best-fit balanced allocation of all 1,000 entries into 50 chapters (20 each).
    Prioritizes high-confidence words (highest top-1 score / margin) first so every chapter
    gets its most thematically core words before filling remaining slots by best fit.
    """
    n_ch = len(CHAPTER_SPECS)
    cap = 20
    buckets = {spec[0]: [] for spec in CHAPTER_SPECS}

    # Compute score matrix
    word_scores = []
    for item in raw_data:
        scores = [(score_word_for_chapter(item, spec), spec[0]) for spec in CHAPTER_SPECS]
        scores.sort(key=lambda x: (-x[0], -x[1]))
        top_score = scores[0][0]
        margin = scores[0][0] - scores[1][0]
        word_scores.append((top_score, margin, item["id"], item, scores))

    # Sort words by strongest semantic affinity first
    word_scores.sort(key=lambda x: (-x[0], -x[1], x[2]))

    for _, _, _, item, scores in word_scores:
        placed = False
        for sc, ch_num in scores:
            if len(buckets[ch_num]) < cap:
                buckets[ch_num].append(item)
                placed = True
                break
        assert placed, f"Could not place word id={item['id']} {item['hanzi']}"

    # Sort each bucket by pinyin/id for neat progression
    for ch_num in buckets:
        assert len(buckets[ch_num]) == cap, f"Bab {ch_num} has {len(buckets[ch_num])} words"
        buckets[ch_num].sort(key=lambda x: (x["id"]))
    return buckets


def make_example_sentence(item):
    """Generate a concise, clean HSK 4 contextual usage note in Mandarin + Indonesian gloss."""
    h = item["hanzi"]
    cat = clean_category(item.get("category", ""))
    if "Kata Kerja" in cat:
        return f"我们应当在真实语境中正确运用「{h}」。"
    if "Kata Sifat" in cat:
        return f"这个特点表现得非常「{h}」。"
    if "Satuan" in cat:
        return f"请注意量词「{h}」与名词的准确搭配。"
    if "Kata Sambung" in cat or "Kata Depan" in cat or "Kata Keterangan" in cat:
        return f"在复句表达中常使用「{h}」来衔接语义。"
    return f"这个话题与「{h}」密切相关。"


def build_chapters(raw_data):
    buckets = allocate_words(raw_data)
    chapters = []
    for spec in CHAPTER_SPECS:
        ch_num, title_id, title_zh, theme, _, _, grammar_points = spec
        items = buckets[ch_num]
        stages = []
        for s_idx in range(5):
            chunk = items[s_idx * 4:(s_idx + 1) * 4]
            w_list = ", ".join(w["hanzi"] for w in chunk)
            stage_names = [
                f"Fondasi Kosakata Inti Bab {ch_num}",
                f"Ekspansi Konteks & Kolokasi Bab {ch_num}",
                f"Aplikasi Kalimat & Wacana Bab {ch_num}",
                f"Pendalaman Nuansa & Struktur Bab {ch_num}",
                f"Sintesis & Evaluasi Akhir Bab {ch_num}",
            ]
            stages.append({
                "stage": s_idx + 1,
                "name": stage_names[s_idx],
                "desc": f"Mengenal {w_list}",
            })
        words_formatted = []
        for it in items:
            words_formatted.append((
                it["id"],
                it["hanzi"],
                it["pinyin"],
                clean_category(it.get("category", "")),
                clean_meaning(it.get("id_meaning") or it.get("meaning") or ""),
                it.get("en", "").strip(),
            ))
        chapters.append({
            "num": ch_num,
            "title_id": title_id,
            "title_zh": title_zh,
            "theme": theme,
            "grammar_points": grammar_points,
            "stages": stages,
            "words": words_formatted,
        })
    return chapters


def write_module_files(chapters):
    ranges = [
        (56, 65, "curriculum_data_56_65.py", "chapters_56_65"),
        (66, 75, "curriculum_data_66_75.py", "chapters_66_75"),
        (76, 85, "curriculum_data_76_85.py", "chapters_76_85"),
        (86, 95, "curriculum_data_86_95.py", "chapters_86_95"),
        (96, 105, "curriculum_data_96_105.py", "chapters_96_105"),
    ]
    for start, end, fname, varname in ranges:
        subset = [c for c in chapters if start <= c["num"] <= end]
        assert len(subset) == 10
        fpath = os.path.join(BASE_DIR, fname)
        lines = [
            "#!/usr/bin/env python3",
            "# -*- coding: utf-8 -*-",
            f'"""',
            f"HaloHanzi New HSK 4 Curriculum Data: Chapters {start} - {end}",
            f'"""',
            "",
            f"{varname} = [",
        ]
        for c in subset:
            lines.append("    {")
            lines.append(f'        "num": {c["num"]},')
            lines.append(f'        "title_id": {json.dumps(c["title_id"], ensure_ascii=False)},')
            lines.append(f'        "title_zh": {json.dumps(c["title_zh"], ensure_ascii=False)},')
            lines.append(f'        "theme": {json.dumps(c["theme"], ensure_ascii=False)},')
            lines.append('        "grammar_points": [')
            for gp in c["grammar_points"]:
                lines.append(f"            {json.dumps(gp, ensure_ascii=False)},")
            lines.append("        ],")
            lines.append('        "stages": [')
            for st in c["stages"]:
                lines.append(f"            {json.dumps(st, ensure_ascii=False)},")
            lines.append("        ],")
            lines.append('        "words": [')
            for w in c["words"]:
                lines.append(f"            ({w[0]}, {json.dumps(w[1], ensure_ascii=False)}, {json.dumps(w[2], ensure_ascii=False)}, {json.dumps(w[3], ensure_ascii=False)}, {json.dumps(w[4], ensure_ascii=False)}, {json.dumps(w[5], ensure_ascii=False)}),")
            lines.append("        ],")
            lines.append("    },")
        lines.append("]")
        lines.append("")
        with open(fpath, "w", encoding="utf-8") as f:
            f.write("\n".join(lines))
        print(f"[+] Wrote {fpath} ({len(subset)} chapters, {sum(len(c['words']) for c in subset)} words)")


def write_markdown(chapters):
    md = []
    md.append("# MASTER BLUEPRINT: RANCANGAN KURIKULUM RESMI NEW HSK 4 (BAB 56 – BAB 105)")
    md.append("## HaloHanzi Pedagogical Curriculum Expansion (1.000 Kosakata Resmi New HSK 4)")
    md.append("")
    md.append("> Dokumen ini memetakan seluruh **1.000 Kosakata Resmi New HSK 4 (HSK 3.0 Band 4, entri ID 1 – 1000 pada `new_hsk_4.json`)** ke dalam **50 Bab Tematik Komprehensif (Bab 56 s/d Bab 105)** yang terkelompok dalam **10 Modul Makro**.")
    md.append("> Disusun mengikuti standar akademis internasional kemahiran bahasa Mandarin (Hanban / CTI / International Chinese Language Education Framework GF 0025-2021) dengan kepatuhan mutlak terhadap `docs/EXERCISE_CONTRACT.md` (termasuk Rule 10 s/d Rule 16) dan `docs/CARTOON_ILLUSTRATION_STYLE_GUIDE.md`.")
    md.append("")
    md.append("---")
    md.append("")
    md.append("## 1. Analisis & Metrik Kurikulum New HSK 4")
    md.append("- **Total Kosakata Standar Resmi New HSK 4**: **1.000 Entri Resmi** (Kumulatif New HSK 1 [300 kata] + HSK 2 [200 kata] + HSK 3 [500 kata] + HSK 4 [1.000 kata] = **2.000 Kosakata Total**).")
    md.append("  - *Catatan Homograf & Polisemi Resmi CTI*: `重` (`chóng` ID 86 & `zhòng` ID 960), `空` (`kōng` ID 436 & `kòng` ID 439), serta `生` (`shēng` Kata Kerja ID 646 & `shēng` Kata Sifat ID 647) seluruhnya dipetakan terpisah berdasarkan ID resmi sehingga 0 kata terlewat dan 0 tumpang tindih.")
    md.append("- **Cakupan Bab Baru**: **50 Bab Tematik (Bab 56 hingga Bab 105)** melanjutkan Bab 1 s/d Bab 55.")
    md.append("- **Struktur Modul Paralel (Siap Kolaborasi `dev1` & `dev2`)**:")
    md.append("  - `tools/curriculum_data_56_65.py`: Bab 56–65 (Modul 1–2: Sosial, Emosi, Psikologi, Pendidikan & Akademik — 200 kata)")
    md.append("  - `tools/curriculum_data_66_75.py`: Bab 66–75 (Modul 3–4: Karier, Organisasi, Ekonomi & Bisnis — 200 kata)")
    md.append("  - `tools/curriculum_data_76_85.py`: Bab 76–85 (Modul 5–6: Teknologi, Sains, Perjalanan & Tata Kota — 200 kata)")
    md.append("  - `tools/curriculum_data_86_95.py`: Bab 86–95 (Modul 7–8: Kesehatan, Gaya Hidup, Seni, Budaya & Alam — 200 kata)")
    md.append("  - `tools/curriculum_data_96_105.py`: Bab 96–105 (Modul 9–10: Hukum, Masyarakat, Logika Wacana & Grand Sintesis HSK 4 — 200 kata)")
    md.append("- **Distribusi Stage per Bab**: Tepat **5 Stage per Bab** (Total **250 Stage Aktif**).")
    md.append("- **Distribusi Part Latihan**: **2 Part per Stage** (Total **500 Part Latihan**).")
    md.append("- **Total Soal Interaktif**: **5.000 Latihan Soal** (10 Soal per Part = 100 Soal per Bab; distribusi seimbang *Picture Choice*, *Sentence Builder*, *Match Pairs*, *Pinyin Keyboard*, *Sentence Choice*, dan *Listening*).")
    md.append("- **Tingkat Cakupan Kosakata**: **100.0% (1.000 dari 1.000 entri resmi New HSK 4 terpetakan tuntas)**.")
    md.append("")
    md.append("### Disiplin Kontrak Desain Mutlak (`docs/EXERCISE_CONTRACT.md`)")
    md.append("- **Rule 10 (Zero Background Mandate pada Listening)**: Seluruh soal listening (*\"Apa yang Anda dengar?\"*) wajib `illustrationRes = 0` berlatar putih bersih.")
    md.append("- **Rule 11 & 12 (Safe Padding & Kode Bersih)**: Unclipped safe padding pada seluruh kartu opsi dan kode bersih bebas dead comments.")
    md.append("- **Rule 13 (Zero Emoji & Zero Generic Placeholder)**: `emoji = \"\"` pada seluruh `PictureOption`; dilarang menggunakan `ic_target`, `ic_crown`, `ic_book`, `ic_cap`, `ic_coin` sebagai placeholder generik.")
    md.append("- **Rule 14 (Ilustrasi Kartun 2D Ekspresif HaloHanzi)**: Mengutamakan aset kartun 2D ekspresif (`art_*.webp`, 512x512, latar `#FFFFFF`, margin aman >= 10%) dan ikon semantik 1:1.")
    md.append("- **Rule 15 (Kode & Dokumentasi 100% Orisinal)**: Dilarang keras mencantumkan nama/identitas aplikasi kompetitor atau referensi eksternal pada komentar, nama fungsi, nama kelas, maupun dokumentasi.")
    md.append("- **Rule 16 (Presisi Hanzi-Pinyin & Zero Truncation)**: Rasio 1:1 mutlak antara token `targetHanzi` dan `targetPinyin` pada seluruh `wordChips`, prompt, dan `options`, dengan chip adaptif bebas terpotong serta alignment rata tengah presisi.")
    md.append("")
    md.append("---")
    md.append("")
    md.append("## 2. Ringkasan Matriks 50 Bab New HSK 4 (Bab 56 – Bab 105)")
    md.append("")
    md.append("| No | Judul Bab (Indonesia & Mandarin) | Tema Utama & Fokus Komunikasi | Kosakata Kunci | Jml Stage | Part / Soal | Status |")
    md.append("|:---|:---|:---|:---|:---:|:---:|:---:|")

    for c in chapters:
        num = c["num"]
        t_id = c["title_id"]
        t_zh = c["title_zh"]
        theme_short = c["theme"][:72] + "..." if len(c["theme"]) > 72 else c["theme"]
        sample_words = ", ".join(w[1] for w in c["words"][:6]) + "... (20 kata)"
        md.append(f"| Bab {num} | **{t_id}**<br>`{t_zh}` | {theme_short} | {sample_words} | 5 Stage | 10 Part (100 Soal) | Blueprint Disetujui |")

    md.append("")
    md.append("---")
    md.append("")
    md.append("## 3. Silabus Rinci Per Bab (Bab 56 s/d Bab 105)")
    md.append("")

    for c in chapters:
        num = c["num"]
        t_id = c["title_id"]
        t_zh = c["title_zh"]
        md.append(f"### Bab {num}: {t_id} ({t_zh})")
        md.append(f"- **Fokus & Konteks Akademis**: {c['theme']}")
        md.append("- **Struktur Tata Bahasa Inti (Grammar Points)**:")
        for idx_gp, gp in enumerate(c["grammar_points"], 1):
            md.append(f"  {idx_gp}. {gp}")
        md.append("- **Jumlah Stage & Part**: 5 Stage (10 Part, 100 Latihan Soal)")
        md.append("- **Rincian Pembagian Stage**:")
        for s in c["stages"]:
            md.append(f"  - **Stage {s['stage']}: {s['name']}** ({s['desc']})")
            md.append("    - *Part 1*: Pengenalan kosakata inti, pilihan gambar kartun 2D, pasangan kata & susun kalimat dasar (10 soal)")
            md.append("    - *Part 2*: Aplikasi wacana kontekstual, pengetikan pinyin, pilihan kalimat & latihan menyimak (10 soal)")
        md.append("- **Daftar Kosakata Lengkap (20 Kata Resmi HSK 4)**:")
        md.append("")
        md.append("| No | ID | Hanzi | Pinyin | Kelas Kata | Arti Bahasa Indonesia | Referensi Makna (EN) |")
        md.append("|:---:|:---:|:---:|:---|:---|:---|:---|")
        for i, w in enumerate(c["words"], 1):
            wid, hanzi, pinyin, cat, arti, en = w
            arti_safe = arti.replace("|", "/")
            en_safe = en.replace("|", "/")
            md.append(f"| {i} | #{wid} | **{hanzi}** | `{pinyin}` | {cat} | {arti_safe} | {en_safe} |")
        md.append("")
        md.append("---")
        md.append("")

    md.append("## 4. Panduan Implementasi & Validasi Otomatis HSK 4")
    md.append("")
    md.append("### 4.1. Distribusi Tipe Soal (10 Soal per Part)")
    md.append("Setiap Part memuat 10 soal interaktif bergradasi kognitif sesuai pola HaloHanzi:")
    md.append("1. **Soal 1 & 7 (`PICTURE_CHOICE`)**: Mencocokkan kosakata target dengan ilustrasi kartun 2D (`art_*.webp`) atau ikon semantik 1:1 (Rule 13 & Rule 14).")
    md.append("2. **Soal 2 & 9 (`SENTENCE_BUILDER`)**: Menyusun kalimat HSK 4 dengan chip `Hanzi:Pinyin` berasio 1:1 tanpa pemotongan karakter (Rule 16).")
    md.append("3. **Soal 3 & 10 (`MATCH_PAIRS`)**: Mencocokkan 4 pasangan Hanzi, Pinyin, dan arti Indonesia secara ringkas.")
    md.append("4. **Soal 4 & 8 (`PINYIN_KEYBOARD`)**: Mengetik pinyin presisi tanpa tanda nada dengan tombol karakter yang mencukupi.")
    md.append("5. **Soal 5 (`SENTENCE_BUILDER` Listening — *\"Apa yang Anda dengar?\"*)**: Wajib `illustrationRes = 0` (Rule 10) dan simetri token 1:1 (Rule 16).")
    md.append("6. **Soal 6 (`SENTENCE_CHOICE`)**: Memilih terjemahan kalimat paling tepat dengan 3 opsi berformat `Pinyin\\nHanzi` yang simetris 1:1.")
    md.append("")
    md.append("### 4.2. Registrasi Kurikulum & Pembagian Paralel")
    md.append("- Seluruh 50 unit HSK 4 akan didaftarkan secara modular pada `Hsk4UnitsData.kt` (unit `unit_56` s/d `unit_105`, `level = \"Level {N} (HSK 4)\"`) dan dihubungkan ke `LearningRepository.units` serta filter HSK 4 pada `HomeScreen.kt`.")
    md.append("- Validasi otomatis cakupan 1.000 kosakata dijalankan melalui `python3 tools/check_hsk4_words.py`, dilengkapi verifikasi kontrak per bab `tools/verify_bab{N}_contract.py` serta `./gradlew compileDebugKotlin testDebugUnitTest`.")
    md.append("")

    with open(DOC_PATH, "w", encoding="utf-8") as f:
        f.write("\n".join(md))
    print(f"[+] Generated {DOC_PATH} ({os.path.getsize(DOC_PATH)} bytes)")


JSON_FIXES = {
    161: {"id_meaning": "jatuh, terjatuh, turun"},
    283: {"id_meaning": "samudra, lautan"},
    419: {"pinyin": "kāi wánxiào", "id_meaning": "bercanda, bergurau", "en": "to joke, to make fun of"},
    458: {"id_meaning": "selalu, terus-menerus"},
    494: {"id_meaning": "merepotkan, mengganggu; kerepotan, masalah"},
    792: {"id_meaning": "teliti, cermat, penuh perhatian"},
}


def main():
    with open(JSON_PATH, "r", encoding="utf-8") as f:
        raw_data = json.load(f)
    for item in raw_data:
        fix = JSON_FIXES.get(item["id"])
        if fix:
            item.update(fix)
    assert len(raw_data) == 1000, f"Expected 1000 words, got {len(raw_data)}"
    chapters = build_chapters(raw_data)
    write_module_files(chapters)
    write_markdown(chapters)
    print("[+] Done! All 50 HSK 4 chapters (1,000 words) built successfully.")


if __name__ == "__main__":
    main()
