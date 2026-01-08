package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.zhc;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrameProviderCtrl.kt */
/* loaded from: classes8.dex */
public interface xa8 extends wa8 {

    /* compiled from: FrameProviderCtrl.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a(zhc.b bVar);

        void b(zhc.c cVar);
    }

    /* compiled from: FrameProviderCtrl.kt */
    /* loaded from: classes8.dex */
    public interface b {

        /* compiled from: FrameProviderCtrl.kt */
        /* loaded from: classes8.dex */
        public static final class a implements b {
            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                ((a) obj).getClass();
                if (!Intrinsics.areEqual((Object) null, (Object) null)) {
                    return false;
                }
                return true;
            }

            public final int hashCode() {
                throw null;
            }

            public final String toString() {
                return "Image(bound=null)";
            }
        }
    }

    a b();

    @WorkerThread
    Object c();

    @WorkerThread
    Object d();

    void e(ehm ehm);

    boolean isReady();

    @WorkerThread
    void release();

    @WorkerThread
    boolean stop();
}
