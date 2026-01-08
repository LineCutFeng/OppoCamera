package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimerShaftConfig.kt */
/* loaded from: classes8.dex */
public final class dhm {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f3279a = LazyKt.lazy(a.INSTANCE);
    public static final ArrayList b = CollectionsKt.arrayListOf(new tld("DCIM/Camera", 0), new tld("DCIM/*", 0), new tld("Tencent/MobileQQ/Photo", 0), new tld("Pictures/QQ", 0), new tld("Tencent/QQ_Images", 0), new tld("Tencent/QQfile_recv", 0), new tld("Tencent/QQ_Collection/pic", 0), new tld("Movies/QQ", 0), new tld("Movies/Tim", 0), new tld("Tencent/MicroMsg/WeiXin", 0), new tld("Tencent/MicroMsg/WeChat", 0), new tld("Pictures/WeiXin", 0), new tld("Pictures/WeChat", 0), new tld("sina/weibo/weibo", 0), new tld("sina/weibo/storage/photoalbum_save/weibo", 0), new tld("Pictures/weibo", 0), new tld("DCIM/Screenshots", 0), new tld("Pictures/Screenshots", 0), new tld("Bluetooth", 0), new tld("Download/Bluetooth", 0), new tld("Pictures/OPPO Share", 0), new tld("OPPO Share/pictures", 0), new tld("Movies/OPPO Share", 0), new tld("OPPO Share/videos", 0), new tld("Pictures/OnePlus Share", 0), new tld("OnePlus Share/pictures", 0), new tld("Movies/OnePlus Share", 0), new tld("OnePlus Share/videos", 0), new tld("Pictures/realme Share", 0), new tld("realme Share/pictures", 0), new tld("Movies/realme Share", 0), new tld("realme Share/videos", 0), new tld("DCIM/Collage", 0), new tld("QQ_Screenshot", 0), new tld("Pictures/Messenger", 0), new tld("Movies/Messenger", 0), new tld("WhatsApp/Media/WhatsApp Images", 0), new tld("WhatsApp/Media/WhatsApp Video", 0), new tld("Pictures/BBM", 0), new tld("Pictures/LINE", 0), new tld("Pictures/LINE_MOVIE", 0), new tld("Telegram/Telegram Images", 0), new tld("Telegram/Telegram video", 0), new tld("Download/Mms", 0), new tld("Snapseed", 0), new tld("Pictures/TeamTalk", 0), new tld("Download/PC Connect", 0), new tld("Download/Multi-Screen Connect", 0), new tld("Pictures/O Family", 0), new tld("Pictures/MyCollections/*", 0), new tld("Pictures/Paint", 0), new tld("Pictures/Notes", 0), new tld("DCIM/weibovideo", 0), new tld("Download/*", 34), new tld("Pictures/*", 34), new tld("Pictures/news_article", 34), new tld("news_article", 34), new tld("news_article_lite", 34), new tld("UCDownloads/pictures/*", 34), new tld("UCDownloads", 34), new tld("qqmusic/timeline", 34), new tld("qqmusic/downloadalbum", 34), new tld("Quark/Download", 34), new tld("Quark/Download/websave", 34), new tld("baidu/searchbox/downloads", 34), new tld("QQBrowser/图片收藏", 34), new tld("netease/cloudmusic/网易云音乐相册", 34), new tld("netease/cloudmusic/NCM Photos", 34), new tld("Pictures/com.netease.cloudmusic", 34), new tld("netease/cloudmusic/external", 34), new tld("Android/media/com.whatsapp/WhatsApp/Media/WhatsApp Images", 34), new tld("Android/media/com.whatsapp/WhatsApp/Media/WhatsApp Video", 34), new tld("Pictures/whatsapp", 34), new tld("Movies/Notes", 0), new tld("Documents/Private", 0), new tld("AliYunPan/**", 0), new tld("Download/BaiduNetdisk/*", 0), new tld("Pictures/douyin", 0));

    /* compiled from: TimerShaftConfig.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(bi8.c0());
        }
    }

    public static void a(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        for (tld tld : b) {
            if (((Number) f3279a.getValue()).intValue() >= tld.b) {
                String str = tld.f10403a;
                int i = tld.c;
                if (i == 3) {
                    arrayList3.add(str);
                } else if ((i & 1) == 1) {
                    if (arrayList != null) {
                        arrayList.add(str);
                    }
                } else if ((i & 2) != 2) {
                    kg8.o("TimeLineShaftConfig", "getAlbumList, invalid node.mMediaTypeSupport!!", null);
                } else if (arrayList2 != null) {
                    arrayList2.add(str);
                }
            }
        }
    }
}
