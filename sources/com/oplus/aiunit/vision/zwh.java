package com.oplus.aiunit.vision;

/* compiled from: PrivacyInfoData.kt */
/* loaded from: classes8.dex */
public final class zwh {

    /* renamed from: a  reason: collision with root package name */
    public boolean f13172a;
    public boolean b;

    public zwh() {
        this(false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zwh)) {
            return false;
        }
        zwh zwh = (zwh) obj;
        if (this.f13172a == zwh.f13172a && this.b == zwh.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f13172a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrivacyInfoData(isHasLocation=");
        sb.append(this.f13172a);
        sb.append(", isHasShotInfo=");
        return lg2.c(sb, this.b, ')');
    }

    public zwh(boolean z, boolean z2) {
        this.f13172a = z;
        this.b = z2;
    }
}
