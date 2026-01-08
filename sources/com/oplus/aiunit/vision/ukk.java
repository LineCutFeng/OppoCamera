package com.oplus.aiunit.vision;

/* compiled from: ShowShareDeleteData.kt */
/* loaded from: classes10.dex */
public final class ukk {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f10844a;
    public final boolean b;

    public ukk() {
        this(false, false);
    }

    public final boolean equals(Object obj) {
        ukk ukk;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ukk) && this.f10844a == (ukk = (ukk) obj).f10844a && this.b == ukk.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f10844a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowShareDeleteData(isShareDeleteSelected=");
        sb.append(this.f10844a);
        sb.append(", isShareDeleteTipsAsFirstShow=");
        return lg2.c(sb, this.b, ')');
    }

    public ukk(boolean z, boolean z2) {
        this.f10844a = z;
        this.b = z2;
    }
}
