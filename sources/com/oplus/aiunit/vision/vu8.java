package com.oplus.aiunit.vision;

import android.icu.util.ChineseCalendar;
import android.icu.util.IslamicCalendar;
import com.oplus.aiunit.vision.nt7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: GeneralFestivals.java */
/* loaded from: classes8.dex */
public final class vu8 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f11423a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();

    /* compiled from: GeneralFestivals.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final IslamicCalendar f11424a = new IslamicCalendar();

        static {
            new ChineseCalendar();
        }

        public static String a(long j, Locale locale) {
            IslamicCalendar islamicCalendar = f11424a;
            islamicCalendar.clear();
            islamicCalendar.setTimeInMillis(j);
            if (islamicCalendar == null) {
                return "";
            }
            int i = islamicCalendar.get(1);
            int i2 = islamicCalendar.get(5);
            return i + String.format(locale, "-%02d", Integer.valueOf(islamicCalendar.get(2) + 1)) + String.format(locale, "-%02d", Integer.valueOf(i2));
        }
    }

    public static void a(HashMap<String, q65> hashMap, String str, int i, q65 q65) {
        q65 q652 = hashMap.get(str);
        if (q652 == null) {
            q65 q653 = new q65();
            q653.b = q65.b;
            ArrayList arrayList = new ArrayList();
            q653.c = arrayList;
            arrayList.addAll(q65.c);
            hashMap.put(str, q653);
            return;
        }
        q652.c.addAll(q65.c);
    }

    public final void b(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            kg8.e("GeneralFestivals", "buildFestivalConfig, festivalInfoList is null!", null);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            nt7.b bVar = (nt7.b) it.next();
            synchronized (this.f11423a) {
                this.f11423a.add(bVar);
            }
            int i = bVar.b;
            if (i == 1) {
                synchronized (this.c) {
                    this.c.add(bVar);
                }
            } else if (i == 2) {
                synchronized (this.b) {
                    this.b.add(bVar);
                }
            } else if (i == 3) {
                synchronized (this.d) {
                    this.d.add(bVar);
                }
            } else {
                continue;
            }
        }
    }
}
