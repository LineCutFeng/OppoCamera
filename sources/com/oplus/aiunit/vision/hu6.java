package com.oplus.aiunit.vision;

/* compiled from: EditorTrackListenerConfig.kt */
/* loaded from: classes11.dex */
public final class hu6 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5229a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public hu6() {
        this(false, false, 31);
    }

    public final boolean equals(Object obj) {
        hu6 hu6;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof hu6) && this.f5229a == (hu6 = (hu6) obj).f5229a && this.b == hu6.b && this.c == hu6.c && this.d == hu6.d && this.e == hu6.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + rd5.a(this.d, rd5.a(this.c, rd5.a(this.b, Boolean.hashCode(this.f5229a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EditorTrackListenerConfig(listenerAsAdd=");
        sb.append(this.f5229a);
        sb.append(", isListenScrolling=");
        sb.append(this.b);
        sb.append(", isListenClipChange=");
        sb.append(this.c);
        sb.append(", isListenClipScale=");
        sb.append(this.d);
        sb.append(", isListenMainTrackIconClick=");
        return lg2.c(sb, this.e, ')');
    }

    public /* synthetic */ hu6(boolean z, boolean z2, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, false, false, false);
    }

    public hu6(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.f5229a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }
}
