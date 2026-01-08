package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.aiask.data.Reference;

/* compiled from: ViewReference.kt */
/* loaded from: classes8.dex */
public final class x67 extends Reference {

    /* renamed from: a  reason: collision with root package name */
    public final int f11989a;

    public x67() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof x67) && this.f11989a == ((x67) obj).f11989a) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.dmp.sdk.aiask.data.Reference
    public final int getDocID() {
        return this.f11989a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11989a);
    }

    public final String toString() {
        return cic.a(new StringBuilder("EmptyReference(docID="), this.f11989a, ")");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public x67(int r7) {
        /*
            r6 = this;
            java.lang.Class<com.oplus.aiunit.vision.x67> r7 = com.oplus.aiunit.vision.x67.class
            java.lang.String r7 = r7.getName()
            int r7 = r7.hashCode()
            com.oplus.dmp.sdk.aiask.data.QueryScope r1 = com.oplus.dmp.sdk.aiask.data.QueryScope.DOCUMENT
            r3 = 0
            r4 = 4
            r5 = 0
            r0 = r6
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f11989a = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x67.<init>(int):void");
    }
}
