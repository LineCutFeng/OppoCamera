package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIBestTakeState.kt */
/* loaded from: classes10.dex */
public final class gn7 {

    /* renamed from: a  reason: collision with root package name */
    public final long f4667a;
    public final long b;
    public boolean c;
    public final String d;
    public final int e;

    public gn7(int i, String str, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "refFaceKey");
        this.f4667a = j;
        this.b = j2;
        this.c = z;
        this.d = str;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gn7)) {
            return false;
        }
        gn7 gn7 = (gn7) obj;
        if (this.f4667a == gn7.f4667a && this.b == gn7.b && this.c == gn7.c && Intrinsics.areEqual(this.d, gn7.d) && this.e == gn7.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + nl.b(this.d, rd5.a(this.c, u8b.a(this.b, Long.hashCode(this.f4667a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FaceContent(mainFaceID=");
        sb.append(this.f4667a);
        sb.append(", faceId=");
        sb.append(this.b);
        sb.append(", isSelected=");
        sb.append(this.c);
        sb.append(", refFaceKey=");
        sb.append(this.d);
        sb.append(", expressionDetail=");
        return kj1.a(sb, this.e, ')');
    }
}
