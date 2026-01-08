package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuDefinition.kt */
/* loaded from: classes8.dex */
public final class bg2 {

    /* renamed from: a  reason: collision with root package name */
    public final long f2349a;
    public final long b;
    public final ag2 c;

    public bg2(long j, long j2, ag2 ag2) {
        Intrinsics.checkNotNullParameter(ag2, "eventAction");
        this.f2349a = j;
        this.b = j2;
        this.c = ag2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bg2)) {
            return false;
        }
        bg2 bg2 = (bg2) obj;
        if (this.f2349a == bg2.f2349a && this.b == bg2.b && Intrinsics.areEqual(this.c, bg2.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + u8b.a(this.b, Long.hashCode(this.f2349a) * 31, 31);
    }

    public final String toString() {
        return "BubbleWindowState(eventId=" + this.f2349a + ", eventTime=" + this.b + ", eventAction=" + this.c + ')';
    }
}
