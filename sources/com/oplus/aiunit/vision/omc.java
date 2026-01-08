package com.oplus.aiunit.vision;

/* compiled from: MediaDetailsExtractor.kt */
/* loaded from: classes10.dex */
public final class omc {

    /* renamed from: a  reason: collision with root package name */
    public final int f8117a = 0;
    public final int b = 1;
    public final float c = ((float) 0) / ((float) 1);

    public final boolean equals(Object obj) {
        omc omc;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof omc) && this.f8117a == (omc = (omc) obj).f8117a && this.b == omc.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f8117a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaRational(numerator=");
        sb.append(this.f8117a);
        sb.append(", denominator=");
        return kj1.a(sb, this.b, ')');
    }
}
