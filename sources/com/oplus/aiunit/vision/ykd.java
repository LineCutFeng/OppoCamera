package com.oplus.aiunit.vision;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: NomediaScanner.java */
/* loaded from: classes9.dex */
public final class ykd {
    public static final ArrayList<String> e;
    public static volatile ykd f;

    /* renamed from: a  reason: collision with root package name */
    public Handler f12587a = null;
    public ijl b = null;
    public int c = 0;
    public a d = null;

    /* compiled from: NomediaScanner.java */
    /* loaded from: classes9.dex */
    public interface a {
    }

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        e = arrayList;
        arrayList.add("");
        arrayList.add("Alarms");
        arrayList.add("Audiobooks");
        arrayList.add(oj5.e.f8082a);
        arrayList.add(oj5.i.f8082a);
        arrayList.add("DCIM/Collage");
        arrayList.add("DCIM/Facebook");
        arrayList.add("DCIM/Pictures");
        arrayList.add(oj5.m.f8082a);
        arrayList.add("Pictures/Screenshots");
        arrayList.add("Documents");
        arrayList.add(oj5.g.f8082a);
        arrayList.add("immomo");
        arrayList.add("Movies");
        arrayList.add("Movies/Instagram");
        arrayList.add(oj5.h.f8082a);
        arrayList.add("Movies/Instagram");
        arrayList.add("Notifications");
        arrayList.add("Pictures/Facebook");
        arrayList.add("Pictures/Instagram");
        arrayList.add("Pictures/Telegram");
        arrayList.add("Pictures/WeChat");
        arrayList.add("Pictures/WeiXin");
        arrayList.add("Podcasts");
        arrayList.add("QQ_Screenshot");
        arrayList.add("Ringtones");
        arrayList.add("sina/weibo/storage/photoalbum_save/weibo");
        arrayList.add("sina/weibo/weibo");
        arrayList.add("Snapseed");
        arrayList.add("tencent/MicroMsg/WeiXin");
        arrayList.add("Tencent/QQ_Collection");
        arrayList.add("tencent/QQ_Images");
        arrayList.add("Tencent/QQfile_recv");
        arrayList.add("Tencent/QQi_Images");
        arrayList.add("Whatapps/Media/WhatApps Audio");
        arrayList.add("Whatapps/Media/WhatApps Documents");
        arrayList.add("Whatapps/Media/WhatApps Images");
        arrayList.add("Whatapps/Media/WhatApps Video");
        arrayList.add("Whatapps/Media/WhatApps Voice Notes");
    }

    public static boolean a(String str, String str2, HashMap<String, String> hashMap, HashMap<String, tt7> hashMap2) {
        if (str2 == null || str.equalsIgnoreCase(str2)) {
            return false;
        }
        str2.lastIndexOf("/");
        boolean a2 = a(str, str2.substring(0, str2.lastIndexOf("/")), hashMap, hashMap2);
        StringBuilder b = zm7.b(str2, "/");
        b.append(j21.b());
        tt7 tt7 = new tt7(b.toString());
        if (!tt7.e()) {
            return a2;
        }
        if (!hashMap2.containsKey(str2)) {
            hashMap2.put(str2, tt7);
        }
        if (!a2 && !hashMap.containsKey(str2)) {
            hashMap.put(str2, str2);
        }
        return true;
    }

    public static ykd b() {
        if (f == null) {
            synchronized (ykd.class) {
                if (f == null) {
                    f = new ykd();
                }
            }
        }
        return f;
    }
}
