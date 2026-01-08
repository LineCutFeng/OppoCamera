package com.oplus.aiunit.vision;

/* compiled from: CompatibleFormatStatus.kt */
/* loaded from: classes8.dex */
public final class cn4 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2906a;
    public boolean b;

    public final cn4 a() {
        cn4 cn4 = new cn4();
        cn4.f2906a = this.f2906a;
        cn4.b = this.b;
        return cn4;
    }

    public final boolean b() {
        if (!this.f2906a || !this.b) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompatibleFormatStatus(hasConvertFormat:");
        sb.append(this.f2906a);
        sb.append(", enabled:");
        return lg2.c(sb, this.b, ')');
    }
}
