package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.aiask.data.Reference;

/* compiled from: ViewReference.kt */
/* loaded from: classes8.dex */
public final class c4d extends Reference {

    /* renamed from: a  reason: collision with root package name */
    public final int f2641a;

    public c4d() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof c4d) && this.f2641a == ((c4d) obj).f2641a) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.dmp.sdk.aiask.data.Reference
    public final int getDocID() {
        return this.f2641a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2641a);
    }

    public final String toString() {
        return cic.a(new StringBuilder("MoreReference(docID="), this.f2641a, ")");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c4d(int r7) {
        /*
            r6 = this;
            java.lang.Class<com.oplus.aiunit.vision.c4d> r7 = com.oplus.aiunit.vision.c4d.class
            java.lang.String r7 = r7.getName()
            int r7 = r7.hashCode()
            com.oplus.dmp.sdk.aiask.data.QueryScope r1 = com.oplus.dmp.sdk.aiask.data.QueryScope.CALENDAR
            r3 = 0
            r4 = 4
            r5 = 0
            r0 = r6
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f2641a = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c4d.<init>(int):void");
    }
}
