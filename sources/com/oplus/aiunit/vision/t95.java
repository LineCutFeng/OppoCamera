package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.fvi;
import com.oplus.aiunit.vision.kr4;
import com.oplus.aiunit.vision.rsk;

/* compiled from: DefaultConnectivityMonitor.java */
/* loaded from: classes5.dex */
public final class t95 implements kr4 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10257a;
    public final kr4.a b;

    public t95(@NonNull Context context, @NonNull fvi.b bVar) {
        this.f10257a = context.getApplicationContext();
        this.b = bVar;
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onStart() {
        rsk a2 = rsk.a(this.f10257a);
        kr4.a aVar = this.b;
        synchronized (a2) {
            a2.b.add(aVar);
            a2.b();
        }
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onStop() {
        rsk a2 = rsk.a(this.f10257a);
        kr4.a aVar = this.b;
        synchronized (a2) {
            a2.b.remove(aVar);
            if (a2.c && a2.b.isEmpty()) {
                rsk.c cVar = a2.f9605a;
                cVar.c.get().unregisterNetworkCallback(cVar.d);
                a2.c = false;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onDestroy() {
    }
}
