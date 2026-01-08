package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntegrationUIState.kt */
/* loaded from: classes9.dex */
public final class x4b {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicBoolean f11966a = new AtomicBoolean(false);
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);
    public static final Lazy c = LazyKt.lazy(b.INSTANCE);

    /* compiled from: IntegrationUIState.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<HandlerThread> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerThread invoke() {
            return de3.a("IntegrationUIStateThread");
        }
    }

    /* compiled from: IntegrationUIState.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<a> {
        public static final b INSTANCE = new b();

        /* compiled from: IntegrationUIState.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Handler {
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                if (message.what == 11) {
                    x4b.f11966a.set(false);
                }
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            AtomicBoolean atomicBoolean = x4b.f11966a;
            return new a(((HandlerThread) x4b.b.getValue()).getLooper());
        }
    }
}
