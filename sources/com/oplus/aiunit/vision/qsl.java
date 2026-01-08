package com.oplus.aiunit.vision;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: TargetTracker.java */
/* loaded from: classes5.dex */
public final class qsl implements rmb {

    /* renamed from: a  reason: collision with root package name */
    public final Set<osl<?>> f9151a = Collections.newSetFromMap(new WeakHashMap());

    @Override // com.oplus.aiunit.vision.rmb
    public final void onDestroy() {
        Iterator it = l9n.d(this.f9151a).iterator();
        while (it.hasNext()) {
            ((osl) it.next()).onDestroy();
        }
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onStart() {
        Iterator it = l9n.d(this.f9151a).iterator();
        while (it.hasNext()) {
            ((osl) it.next()).onStart();
        }
    }

    @Override // com.oplus.aiunit.vision.rmb
    public final void onStop() {
        Iterator it = l9n.d(this.f9151a).iterator();
        while (it.hasNext()) {
            ((osl) it.next()).onStop();
        }
    }
}
