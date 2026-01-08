package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.cache.RemovalListener;
import com.google.common.cache.RemovalListeners;
import com.google.common.cache.RemovalNotification;
import com.oplus.aiunit.vision.aqi;
import java.util.concurrent.Executor;

@ElementTypesAreNonnullByDefault
@GwtIncompatible
/* loaded from: classes5.dex */
public final class RemovalListeners {
    private RemovalListeners() {
    }

    public static <K, V> RemovalListener<K, V> asynchronous(RemovalListener<K, V> removalListener, Executor executor) {
        Preconditions.checkNotNull(removalListener);
        Preconditions.checkNotNull(executor);
        return new RemovalListener(removalListener, executor) { // from class: com.oplus.aiunit.vision.bqi

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Executor f2471a;
            public final /* synthetic */ RemovalListener b;

            {
                this.f2471a = r2;
                this.b = r1;
            }

            @Override // com.google.common.cache.RemovalListener
            public final void onRemoval(RemovalNotification removalNotification) {
                RemovalListeners.b(this.f2471a, this.b, removalNotification);
            }
        };
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$asynchronous$1(Executor executor, RemovalListener removalListener, RemovalNotification removalNotification) {
        executor.execute(new aqi(0, removalListener, removalNotification));
    }
}
