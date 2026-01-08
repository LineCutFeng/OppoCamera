package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.bt;

/* compiled from: ActiveResources.java */
/* loaded from: classes5.dex */
public final class at implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ bt f2066a;

    public at(bt btVar) {
        this.f2066a = btVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bt btVar = this.f2066a;
        btVar.getClass();
        while (true) {
            try {
                btVar.b((bt.a) btVar.d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
