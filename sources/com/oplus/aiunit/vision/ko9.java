package com.oplus.aiunit.vision;

/* compiled from: InputArgumentsVM.kt */
/* loaded from: classes10.dex */
public final class ko9 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f6403a;
    public final boolean b;

    public ko9(boolean z, boolean z2) {
        this.f6403a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        ko9 ko9;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ko9) && this.f6403a == (ko9 = (ko9) obj).f6403a && this.b == ko9.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f6403a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HasselWatermarkStatus(hasHasselWatermark=");
        sb.append(this.f6403a);
        sb.append(", isHasselWatermarkEditable=");
        return lg2.c(sb, this.b, ')');
    }
}
