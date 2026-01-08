package com.oplus.aiunit.vision;

/* compiled from: ToastChainAlert.kt */
/* loaded from: classes8.dex */
public final class fim implements y2a {

    /* renamed from: a  reason: collision with root package name */
    public final int f4157a;
    public final String b;
    public final d3a<fim> c;

    public fim() {
        throw null;
    }

    public fim(int i, String str, d3a d3a) {
        this.f4157a = i;
        this.b = str;
        this.c = d3a;
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final void show() {
        kim.h(this.b);
        d3a<fim> d3a = this.c;
        if (d3a != null) {
            d3a.a(this);
        }
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final int type() {
        return this.f4157a;
    }

    @Override // com.oplus.aiunit.vision.y2a
    public final void dismiss() {
    }
}
