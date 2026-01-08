package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.oplus.aiunit.vision.l9n;
import com.oplus.aiunit.vision.omb;
import com.oplus.aiunit.vision.rmb;
import java.util.HashSet;
import java.util.Iterator;

/* access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class LifecycleLifecycle implements omb, LifecycleObserver {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f1274a = new HashSet();
    @NonNull
    public final Lifecycle b;

    public LifecycleLifecycle(Lifecycle lifecycle) {
        this.b = lifecycle;
        lifecycle.addObserver(this);
    }

    @Override // com.oplus.aiunit.vision.omb
    public final void b(@NonNull rmb rmb) {
        this.f1274a.add(rmb);
        Lifecycle lifecycle = this.b;
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            rmb.onDestroy();
        } else if (lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            rmb.onStart();
        } else {
            rmb.onStop();
        }
    }

    @Override // com.oplus.aiunit.vision.omb
    public final void c(@NonNull rmb rmb) {
        this.f1274a.remove(rmb);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = l9n.d(this.f1274a).iterator();
        while (it.hasNext()) {
            ((rmb) it.next()).onDestroy();
        }
        lifecycleOwner.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = l9n.d(this.f1274a).iterator();
        while (it.hasNext()) {
            ((rmb) it.next()).onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = l9n.d(this.f1274a).iterator();
        while (it.hasNext()) {
            ((rmb) it.next()).onStop();
        }
    }
}
