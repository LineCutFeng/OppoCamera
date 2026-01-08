package com.oplus.aiunit.vision;

/* compiled from: PhotoItemViewData.kt */
/* loaded from: classes7.dex */
public final class yvk {

    /* renamed from: a  reason: collision with root package name */
    public final int f12739a;
    public final int b;

    public yvk(int i, int i2) {
        this.f12739a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        yvk yvk;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof yvk) && this.f12739a == (yvk = (yvk) obj).f12739a && this.b == yvk.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f12739a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotContentRelatedExtra(oliveVideoWidth=");
        sb.append(this.f12739a);
        sb.append(", oliveVideoHeight=");
        return kj1.a(sb, this.b, ')');
    }
}
