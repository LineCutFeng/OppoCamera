package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: MovableCardCaseInfo.kt */
/* loaded from: classes8.dex */
public class g8d {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f4466a;
    public final y53 b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public g8d(boolean z, y53 y53) {
        Intrinsics.checkNotNullParameter(y53, "data");
        this.f4466a = z;
        this.b = y53;
        this.c = y53.f12409a;
        this.d = y53.b;
        this.e = y53.c;
        this.f = y53.d;
    }

    public final boolean a() {
        if (this.c > 0 || this.d > 0 || this.e > 0 || this.f > 0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        g8d g8d;
        if ((obj instanceof g8d) && this.f4466a == (g8d = (g8d) obj).f4466a && this.c == g8d.c && this.d == g8d.d && this.e == g8d.e && this.f == g8d.f) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.f4466a) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f;
    }

    public String toString() {
        return "MovableCardInfo(shouldShowGuide=" + this.f4466a + ", certificates=" + this.c + ", bankCards=" + this.d + ", bills=" + this.e + "), healthCares=" + this.f;
    }
}
