package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScannedOcrResult.kt */
/* loaded from: classes8.dex */
public final class yej {

    /* renamed from: a  reason: collision with root package name */
    public final qlc f12529a;
    public final String b;

    public yej(qwb qwb, String str) {
        Intrinsics.checkNotNullParameter(qwb, "mediaItem");
        Intrinsics.checkNotNullParameter(str, "ocrContent");
        this.f12529a = qwb;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yej)) {
            return false;
        }
        yej yej = (yej) obj;
        if (Intrinsics.areEqual(this.f12529a, yej.f12529a) && Intrinsics.areEqual(this.b, yej.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f12529a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScannedOcrResult(mediaItem=");
        sb.append(this.f12529a);
        sb.append(", ocrContent=");
        return q15.a(sb, this.b, ')');
    }
}
