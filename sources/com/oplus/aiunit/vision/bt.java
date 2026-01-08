package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.q87;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: ActiveResources.java */
/* loaded from: classes5.dex */
public final class bt {
    public final Executor b;
    public q87.a e;
    @VisibleForTesting
    public final HashMap c = new HashMap();
    public final ReferenceQueue<q87<?>> d = new ReferenceQueue<>();

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2506a = false;

    /* compiled from: ActiveResources.java */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    public static final class a extends WeakReference<q87<?>> {

        /* renamed from: a  reason: collision with root package name */
        public final heb f2507a;
        public final boolean b;
        @Nullable
        public zwi<?> c;

        public a(@NonNull heb heb, @NonNull q87<?> q87, @NonNull ReferenceQueue<? super q87<?>> referenceQueue, boolean z) {
            super(q87, referenceQueue);
            zwi<?> zwi;
            im5.b(heb);
            this.f2507a = heb;
            if (!q87.f8861a || !z) {
                zwi = null;
            } else {
                zwi = q87.c;
                im5.b(zwi);
            }
            this.c = zwi;
            this.b = q87.f8861a;
        }
    }

    public bt() {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new zs());
        this.b = newSingleThreadExecutor;
        newSingleThreadExecutor.execute(new at(this));
    }

    public final synchronized void a(heb heb, q87<?> q87) {
        a aVar = (a) this.c.put(heb, new a(heb, q87, this.d, this.f2506a));
        if (aVar != null) {
            aVar.c = null;
            aVar.clear();
        }
    }

    public final void b(@NonNull a aVar) {
        zwi<?> zwi;
        synchronized (this) {
            this.c.remove(aVar.f2507a);
            if (aVar.b && (zwi = aVar.c) != null) {
                this.e.a(aVar.f2507a, new q87<>(zwi, true, false, aVar.f2507a, this.e));
            }
        }
    }
}
