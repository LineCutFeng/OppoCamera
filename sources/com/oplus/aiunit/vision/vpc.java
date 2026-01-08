package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.upc;
import java.util.Iterator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class vpc implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ upc.c f11367a;
    public final /* synthetic */ long b;

    public /* synthetic */ vpc(upc.c cVar, long j) {
        this.f11367a = cVar;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = upc.this.f2793a.iterator();
        while (it.hasNext()) {
            ((rpa) it.next()).Q0(this.b);
        }
    }
}
