package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: SearchKeywordHelper.java */
/* loaded from: classes10.dex */
public final class zjj {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList<CharSequence> f13028a = new ArrayList<>();
    public static int b;

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0009, code lost:
        if (r4.isEmpty() != false) goto L_0x000b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized java.lang.String a(java.util.ArrayList r4) {
        /*
            java.lang.Class<com.oplus.aiunit.vision.zjj> r0 = com.oplus.aiunit.vision.zjj.class
            monitor-enter(r0)
            if (r4 == 0) goto L_0x000b
            boolean r1 = r4.isEmpty()     // Catch: all -> 0x0046
            if (r1 == 0) goto L_0x000d
        L_0x000b:
            java.util.ArrayList<java.lang.CharSequence> r4 = com.oplus.aiunit.vision.zjj.f13028a     // Catch: all -> 0x0046
        L_0x000d:
            boolean r1 = r4.isEmpty()     // Catch: all -> 0x0046
            if (r1 == 0) goto L_0x0017
            java.lang.String r4 = ""
            monitor-exit(r0)
            return r4
        L_0x0017:
            java.lang.StringBuffer r1 = new java.lang.StringBuffer     // Catch: all -> 0x0046
            r1.<init>()     // Catch: all -> 0x0046
            r2 = 0
        L_0x001d:
            int r3 = r4.size()     // Catch: all -> 0x0046
            if (r2 >= r3) goto L_0x003c
            java.lang.Object r3 = r4.get(r2)     // Catch: all -> 0x0046
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: all -> 0x0046
            r1.append(r3)     // Catch: all -> 0x0046
            int r3 = r4.size()     // Catch: all -> 0x0046
            int r3 = r3 + -1
            if (r2 == r3) goto L_0x0039
            java.lang.String r3 = " "
            r1.append(r3)     // Catch: all -> 0x0046
        L_0x0039:
            int r2 = r2 + 1
            goto L_0x001d
        L_0x003c:
            java.lang.String r4 = r1.toString()     // Catch: all -> 0x0046
            java.lang.String r4 = r4.trim()     // Catch: all -> 0x0046
            monitor-exit(r0)
            return r4
        L_0x0046:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zjj.a(java.util.ArrayList):java.lang.String");
    }

    public static synchronized ArrayList<CharSequence> b() {
        ArrayList<CharSequence> arrayList;
        synchronized (zjj.class) {
            arrayList = f13028a;
        }
        return arrayList;
    }

    public static synchronized ArrayList<CharSequence> c(String str) {
        ArrayList<CharSequence> arrayList;
        synchronized (zjj.class) {
            if (TextUtils.isEmpty(str)) {
                ArrayList<CharSequence> arrayList2 = f13028a;
                arrayList2.clear();
                return arrayList2;
            }
            ArrayList<CharSequence> arrayList3 = new ArrayList<>();
            int i = 0;
            String str2 = str;
            while (true) {
                arrayList = f13028a;
                if (i >= arrayList.size()) {
                    break;
                }
                CharSequence charSequence = arrayList.get(i);
                if (!TextUtils.isEmpty(charSequence) && str.contains(charSequence)) {
                    arrayList3.add(charSequence.toString());
                    str2 = str2.replaceFirst(jyl.d(charSequence.toString()), "");
                }
                i++;
            }
            String trim = str2.trim();
            if (!TextUtils.isEmpty(trim)) {
                arrayList3.add(trim);
            }
            kg8.d("SearchKeywordHelper", "repackKeyword, text = " + str + ", sKeywords = " + arrayList + ", newKeywords = " + arrayList3);
            return arrayList3;
        }
    }

    public static synchronized ArrayList<CharSequence> d(ArrayList<String> arrayList) {
        synchronized (zjj.class) {
            if (arrayList.isEmpty()) {
                ArrayList<CharSequence> arrayList2 = f13028a;
                arrayList2.clear();
                return arrayList2;
            }
            ArrayList<CharSequence> arrayList3 = new ArrayList<>();
            arrayList3.addAll(arrayList);
            return arrayList3;
        }
    }

    public static synchronized void e(String str) {
        synchronized (zjj.class) {
            ArrayList<CharSequence> arrayList = f13028a;
            arrayList.clear();
            synchronized (zjj.class) {
                if (!TextUtils.isEmpty(str)) {
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
    }

    public static synchronized void f(ArrayList<CharSequence> arrayList) {
        synchronized (zjj.class) {
            if (arrayList != null) {
                if (!arrayList.isEmpty()) {
                    ArrayList<CharSequence> arrayList2 = f13028a;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
            }
        }
    }
}
