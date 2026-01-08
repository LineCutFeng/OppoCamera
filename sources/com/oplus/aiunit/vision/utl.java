package com.oplus.aiunit.vision;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PrivacyPersonalInfoTableHelper.kt */
/* loaded from: classes9.dex */
public final class utl {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentLinkedQueue<a> f10977a = new ConcurrentLinkedQueue<>();
    public final AtomicBoolean b = new AtomicBoolean(false);

    /* compiled from: PrivacyPersonalInfoTableHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final Runnable f10978a;

        public a(oxh oxh) {
            Intrinsics.checkNotNullParameter(oxh, "taskRunnable");
            this.f10978a = oxh;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f10978a.run();
        }
    }
}
