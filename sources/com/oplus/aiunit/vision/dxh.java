package com.oplus.aiunit.vision;

/* compiled from: PrivacyInfoStatus.kt */
/* loaded from: classes8.dex */
public final class dxh {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3469a;
    public boolean b;

    public final dxh a() {
        dxh dxh = new dxh();
        dxh.f3469a = this.f3469a;
        dxh.b = this.b;
        return dxh;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{hasInfo:");
        sb.append(this.f3469a);
        sb.append(" ,enabled:");
        return lg2.c(sb, this.b, '}');
    }
}
