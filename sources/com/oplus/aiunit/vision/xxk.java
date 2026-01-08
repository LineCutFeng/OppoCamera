package com.oplus.aiunit.vision;

/* compiled from: PhotoItemViewData.kt */
/* loaded from: classes7.dex */
public final class xxk {

    /* renamed from: a  reason: collision with root package name */
    public final int f12315a;
    public final int b;
    public final int c;
    public final int d;

    public xxk(int i, int i2, int i3, int i4) {
        this.f12315a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        xxk xxk;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof xxk) && this.f12315a == (xxk = (xxk) obj).f12315a && this.b == xxk.b && this.c == xxk.c && this.d == xxk.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f12315a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotUiRelatedExtra(oliveVideoWidthWithoutWatermark=");
        sb.append(this.f12315a);
        sb.append(", oliveVideoHeightWithoutWatermark=");
        sb.append(this.b);
        sb.append(", pictureWidthWithoutWatermark=");
        sb.append(this.c);
        sb.append(", pictureHeightWithoutWatermark=");
        return kj1.a(sb, this.d, ')');
    }
}
