package com.oplus.aiunit.vision;

import java.util.TimerTask;

/* compiled from: MeicamFileConverter.java */
/* loaded from: classes11.dex */
public final class jqc extends TimerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f6001a;
    public final /* synthetic */ kqc b;

    public jqc(kqc kqc, String str) {
        this.b = kqc;
        this.f6001a = str;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        kaa kaa;
        long currentTimeMillis = System.currentTimeMillis();
        kqc kqc = this.b;
        if ((currentTimeMillis - kqc.f) * 1000 > kqc.g && !kqc.j.booleanValue() && (kaa = kqc.d) != null) {
            kaa.X0(this.f6001a);
            kqc.d();
        }
    }
}
