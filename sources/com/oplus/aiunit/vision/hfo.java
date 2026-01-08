package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class hfo {

    /* renamed from: a  reason: collision with root package name */
    public final Object f5046a;
    public final List<String> b;

    public hfo(Object obj) {
        if (obj != null) {
            this.f5046a = obj;
            this.b = new ArrayList();
            return;
        }
        throw new NullPointerException("null reference");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List<java.lang.String>, java.util.ArrayList] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.Object r2, java.lang.String r3) {
        /*
            r1 = this;
            java.util.List<java.lang.String> r1 = r1.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r3)
            java.lang.String r3 = "="
            r0.append(r3)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L_0x0020
            r1.add(r2)
            return
        L_0x0020:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Given String is empty or null"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hfo.a(java.lang.Object, java.lang.String):void");
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List<java.lang.String>, java.util.ArrayList] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String toString() {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 100
            r0.<init>(r1)
            java.lang.Object r1 = r4.f5046a
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            r1 = 123(0x7b, float:1.72E-43)
            r0.append(r1)
            java.util.List<java.lang.String> r4 = r4.b
            int r1 = r4.size()
            r2 = 0
        L_0x0020:
            if (r2 < r1) goto L_0x002c
            r4 = 125(0x7d, float:1.75E-43)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
        L_0x002c:
            java.lang.Object r3 = r4.get(r2)
            java.lang.String r3 = (java.lang.String) r3
            r0.append(r3)
            int r3 = r1 + -1
            if (r2 >= r3) goto L_0x003e
            java.lang.String r3 = ", "
            r0.append(r3)
        L_0x003e:
            int r2 = r2 + 1
            goto L_0x0020
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hfo.toString():java.lang.String");
    }
}
