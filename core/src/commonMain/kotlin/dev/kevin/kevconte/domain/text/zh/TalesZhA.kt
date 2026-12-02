package dev.kevin.kevconte.domain.text.zh

import dev.kevin.kevconte.domain.model.TaleId
import dev.kevin.kevconte.domain.model.TaleId.ANNIVERSAIRE_KOFI
import dev.kevin.kevconte.domain.model.TaleId.BALLON_PIMENT
import dev.kevin.kevconte.domain.model.TaleId.BEIGNETS_ANNIVERSAIRE
import dev.kevin.kevconte.domain.model.TaleId.BOUBOU_ENVERS
import dev.kevin.kevconte.domain.model.TaleId.BOUGIE_TAILLEUR
import dev.kevin.kevconte.domain.model.TaleId.CAMP_BORD_EAU
import dev.kevin.kevconte.domain.model.TaleId.CANARI_AWA
import dev.kevin.kevconte.domain.model.TaleId.CANARI_CLIENT
import dev.kevin.kevconte.domain.model.TaleId.CERF_VOLANT_COUR
import dev.kevin.kevconte.domain.model.TaleId.CERF_VOLANT_MARCHE
import dev.kevin.kevconte.domain.model.TaleId.CHEVRE_CANARI
import dev.kevin.kevconte.domain.model.TaleId.CHIEN_CUEILLEUR
import dev.kevin.kevconte.domain.model.TaleId.CUEILLETTE_VOLANTE
import dev.kevin.kevconte.domain.model.TaleId.FEU_VEILLEE
import dev.kevin.kevconte.domain.model.TaleId.FLEUR_KOFI
import dev.kevin.kevconte.domain.model.TaleId.GLACE_BEIGNETS
import dev.kevin.kevconte.domain.model.TaleId.GLACE_KOFI
import dev.kevin.kevconte.domain.model.TaleId.JOURNEE_AWA
import dev.kevin.kevconte.domain.model.TaleId.MAIS_KOFI
import dev.kevin.kevconte.domain.model.TaleId.MANGUE_SINGE
import dev.kevin.kevconte.domain.model.TaleId.NID_MAMIE
import dev.kevin.kevconte.domain.model.TaleId.PANIER_MANGUES
import dev.kevin.kevconte.domain.model.TaleId.PIQUE_NIQUE
import dev.kevin.kevconte.domain.model.TaleId.POISSONS_TONTON
import dev.kevin.kevconte.domain.model.TaleId.POT_FLEURS
import dev.kevin.kevconte.domain.model.TaleId.POULE_POUSSES
import dev.kevin.kevconte.domain.model.TaleId.POUSSIN_PRESSE
import dev.kevin.kevconte.domain.model.TaleId.RIZ_TONTON
import dev.kevin.kevconte.domain.model.TaleId.SIESTE_MOUSSA
import dev.kevin.kevconte.domain.model.TaleId.SINGE_IMITATEUR
import dev.kevin.kevconte.domain.text.TaleText
import dev.kevin.kevconte.domain.text.tale

/** Les contes des veillées 1 à 3, en mandarin. */
internal val TALES_ZH_A: Map<TaleId, TaleText> =
    mapOf(
        JOURNEE_AWA to
            tale(
                "阿娃的一天",
                "太阳升起来了：阿娃睁大了眼睛。",
                "中午，阿娃和小狗玩球。",
                "傍晚，小狗睡着了……就趴在阿娃的脚上！",
            ),
        GLACE_KOFI to
            tale(
                "科菲的冰淇淋",
                "科菲给自己买了一支洛神花冰淇淋。",
                "天太热了，冰淇淋顺着他的手指往下流。",
                "最后只剩一摊粉红色的水……和一只乐坏了的小猫。",
            ),
        SIESTE_MOUSSA to
            tale(
                "穆萨叔叔的午觉",
                "天刚亮，穆萨叔叔坐下来，想打个小盹。",
                "中午，他闭上一只眼，又闭上另一只。",
                "傍晚，他还在打呼噜。",
                "天黑了：他醒过来，说了声“早上好！”",
            ),
        CHEVRE_CANARI to
            tale(
                "山羊和陶罐",
                "早上，奶奶放下一罐清凉的水。",
                "中午，山羊凑了过来，一脸馋相。",
                "砰！羊角一顶：陶罐裂了。",
                "咔嚓！陶罐碎了……山羊把地上的水喝了个精光。",
            ),
        POUSSIN_PRESSE to
            tale(
                "着急的小鸡",
                "天刚破晓，母鸡在孵蛋。",
                "中午，她去喝了点水。",
                "笃笃！蛋自己裂开了。",
                "小鸡钻了出来……跟着小狗走了，还以为它是妈妈！",
            ),
        PANIER_MANGUES to
            tale(
                "一篮芒果",
                "早上，科菲爬上了芒果树。",
                "一个芒果正好掉进篮子里。",
                "接着两个、三个：篮子满了！",
                "傍晚，科菲还在树上：他不会下来！",
            ),
        CERF_VOLANT_COUR to
            tale(
                "风筝",
                "早上，科菲把风筝的零件摊开。",
                "阿娃帮他把风筝装好。",
                "中午，风把风筝带上了天！",
                "傍晚，风筝还在飞：谁都不想回家。",
            ),
        BEIGNETS_ANNIVERSAIRE to
            tale(
                "生日甜甜圈",
                "今天是阿娃的生日：一份礼物在等着她。",
                "阿娃拆开礼物：五颜六色的珠子！",
                "大家都尝了尝甜甜圈。",
                "小狗把盘子舔得干干净净……还舔了舔科菲的手指。",
            ),
        FLEUR_KOFI to
            tale(
                "科菲的花",
                "科菲种下一颗种子，就跑去踢球了。",
                "一棵嫩芽钻出了地面！",
                "噗嗤！球扎在了一根刺上。",
                "没关系：那朵花可漂亮极了。",
            ),
        FEU_VEILLEE to
            tale(
                "讲故事的篝火",
                "傍晚，穆萨叔叔把柴火堆好。",
                "天黑了：大家都在等着听故事。",
                "火点着了：故事开讲啦！",
                "只剩下余烬了：大家都睡着了，只有叔叔还在讲。",
            ),
        BOUBOU_ENVERS to
            tale(
                "穿反的长袍",
                "早上，穆萨叔叔给裁缝奶奶送来一块漂亮的布。",
                "中午，奶奶到处找剪刀……原来就在她头上。",
                "咔嚓咔嚓：布裁好了。",
                "到了傍晚，她不停地缝啊缝。",
                "穆萨叔叔穿上长袍……穿反了！",
            ),
        MANGUE_SINGE to
            tale(
                "猴子的芒果",
                "科菲买了集市上最漂亮的芒果。",
                "他咬了一大口。真好吃！",
                "太阳西斜：科菲放下芒果，去系凉鞋的带子。",
                "猴子趁机下手：一口气全吃光了！",
                "夜里，猴子肚子疼……这回轮到科菲笑了。",
            ),
        BALLON_PIMENT to
            tale(
                "球和辣椒",
                "阿娃抽奖赢了一个球和一支冰淇淋。",
                "冰淇淋开始往下滴。",
                "噗嗤！球滚到一堆辣椒上……破了。",
                "阿娃哭的时候，冰淇淋全化完了。",
                "傍晚，科菲送给她……一个辣椒。她扑哧一声笑了出来。",
            ),
        RIZ_TONTON to
            tale(
                "叔叔的米饭",
                "中午，奶奶端上一大盘香喷喷的焖饭。",
                "科菲和阿娃吃得津津有味。",
                "傍晚，奶奶把剩下的留给穆萨叔叔。",
                "可是小猫抢先一步！",
                "夜里，穆萨叔叔梦见了米饭……身边躺着一只吃饱的小猫。",
            ),
        NID_MAMIE to
            tale(
                "奶奶的鸟窝",
                "阿娃从集市带回一个鸡蛋和一份给奶奶的礼物。",
                "奶奶拆开礼物：一个小小的草窝！",
                "她把鸡蛋放进去。笃……笃……",
                "一只小鸡从窝里钻了出来！",
                "傍晚，小鸡跟着奶奶到处走：它以为奶奶是妈妈。",
            ),
        BOUGIE_TAILLEUR to
            tale(
                "裁缝的蜡烛",
                "夜里，穆萨叔叔点上一根新蜡烛来缝衣服。",
                "他裁好节日穿的花布裙。",
                "蜡烛烧掉了一半。",
                "他缝上最后一颗纽扣。",
                "蜡烛灭了：他把袖子缝到了……自己的裤子上！",
            ),
        CERF_VOLANT_MARCHE to
            tale(
                "集市上的风筝",
                "天刚亮，科菲买了竹条和纸。",
                "他和阿娃一起把风筝装好。",
                "中午，终于起风了。",
                "风筝飞过一个个摊位！",
                "傍晚，它还挂在高处：线缠在了一根天线上。",
            ),
        GLACE_BEIGNETS to
            tale(
                "冰淇淋和甜甜圈",
                "奶奶给阿娃买了冰淇淋，给科菲买了甜甜圈。",
                "科菲咬了第一个甜甜圈。",
                "阿娃说呀说……冰淇淋化了。",
                "科菲把甜甜圈全吃完了。",
                "冰淇淋化掉了：小狗来舔地上的那摊水。",
            ),
        CANARI_CLIENT to
            tale(
                "顾客的陶罐",
                "天刚亮，奶奶在集市上摆好她的陶罐。",
                "中午，一位顾客犹豫了好久。",
                "他敲了敲陶罐：罐子裂了！",
                "傍晚，他回来道歉。",
                "他深深一鞠躬，把罐子碰倒了。咔嚓！",
            ),
        CHIEN_CUEILLEUR to
            tale(
                "会摘果子的狗",
                "阿娃想装满一篮芒果拿去集市卖。",
                "一个芒果掉了下来……砸在小狗头上。",
                "小狗把它叼进了篮子！",
                "阿娃摇摇树：又滚下来一个。",
                "小狗明白了这个游戏：篮子满了！",
            ),
        POULE_POUSSES to
            tale(
                "母鸡和嫩芽",
                "奶奶在播种；母鸡就在旁边孵蛋。",
                "嫩芽钻出了地面。",
                "母鸡的蛋裂开了。",
                "一只小鸡钻出来……直奔嫩芽而去！",
                "可惜晚了一步：花已经长得太高了。",
            ),
        POISSONS_TONTON to
            tale(
                "叔叔的鱼",
                "穆萨叔叔带回满满一盘鱼。",
                "科菲生起火来烤鱼。",
                "太阳下山了；香味一直飘到村子里。",
                "大家吃得心满意足。",
                "只剩下余烬和鱼骨头：小猫生气了。",
            ),
        CUEILLETTE_VOLANTE to
            tale(
                "会飞的采摘",
                "科菲在芒果树下做风筝。",
                "瞧，装好了！",
                "风筝飞起来了……",
                "……顺路碰下来一个芒果！",
                "接着又是一个：科菲刚刚发明了“飞行采摘”。",
            ),
        PIQUE_NIQUE to
            tale(
                "野餐",
                "阿娃和科菲在河边野餐。",
                "阿娃的冰淇淋已经开始滴了。",
                "球掉进了芦苇丛：破了！",
                "太阳落在了水面上。",
                "冰淇淋化掉了：小鱼们开起了派对。",
            ),
        ANNIVERSAIRE_KOFI to
            tale(
                "科菲的生日",
                "生日那天傍晚，科菲等着朋友们来。",
                "他拆开礼物：一面鼓！",
                "大家唱歌的时候，蛋糕上的蜡烛慢慢融化了。",
                "大家都尝了蛋糕。",
                "盘子空了，蜡烛灭了：最后一块被山羊吃掉了。",
            ),
        CANARI_AWA to
            tale(
                "阿娃的陶罐",
                "天刚亮，阿娃去河边打水。",
                "中午，她一边唱歌一边把陶罐装满。",
                "她被树根绊了一下：陶罐裂了。",
                "傍晚，她慢慢地往家走……非常非常慢。",
                "到家了，她放下陶罐……咔嚓！奶奶笑出了眼泪。",
            ),
        MAIS_KOFI to
            tale(
                "科菲的玉米",
                "科菲种下了玉米。",
                "嫩芽冒出来了。",
                "玉米开花了。",
                "母鸡来帮忙收玉米……一边帮一边啄走了一半。",
                "篮子还是满的：科菲回家了，骄傲得像个国王。",
            ),
        SINGE_IMITATEUR to
            tale(
                "爱模仿的猴子",
                "猴子看着手里拿着芒果的阿娃。",
                "阿娃咬了一口芒果。",
                "猴子也摘了一个芒果，学着她的样子。",
                "阿娃吃完了她的芒果。",
                "猴子又摘了一个……送给了她！",
            ),
        CAMP_BORD_EAU to
            tale(
                "水边露营",
                "傍晚，孩子们在河边露营。",
                "穆萨叔叔生起了火。",
                "天黑了：大家轮流讲故事。",
                "大家分着吃烤花生。",
                "余烬和空盘子：小狗打着呼噜，肚子圆滚滚。",
            ),
        POT_FLEURS to
            tale(
                "花盆",
                "奶奶在水边做一条节日穿的花布裙。",
                "她把布裁好。",
                "科菲的船桨撞到了陶罐：裂了！",
                "花布裙缝好了。",
                "陶罐碎了：奶奶把它做成了……一个花盆。",
            ),
    )
