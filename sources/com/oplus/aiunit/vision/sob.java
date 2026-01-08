package com.oplus.aiunit.vision;

/* compiled from: AssetsPrebuildViewModel.kt */
/* loaded from: classes8.dex */
public final class sob {

    /* renamed from: a  reason: collision with root package name */
    public final int f10021a;
    public final int b;
    public final float c;
    public final long d;
    public final long e;

    public sob(long j, long j2, float f, int i, int i2) {
        this.f10021a = i;
        this.b = i2;
        this.c = f;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        sob sob;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof sob) && this.f10021a == (sob = (sob) obj).f10021a && this.b == sob.b && Float.compare(this.c, sob.c) == 0 && this.d == sob.d && this.e == sob.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + u8b.a(this.d, ym4.a(this.c, l65.a(this.b, Integer.hashCode(this.f10021a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LivePhotoVideo(width=");
        sb.append(this.f10021a);
        sb.append(", height=");
        sb.append(this.b);
        sb.append(", fps=");
        sb.append(this.c);
        sb.append(", offset=");
        sb.append(this.d);
        sb.append(", length=");
        return mu7.a(sb, this.e, ')');
    }
}
