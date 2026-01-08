package com.oplus.gallery.framework.abilities.ocloudsync.errorhandling;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.zt4;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ErrorHandler.kt */
/* loaded from: classes9.dex */
public final class ErrorHandler {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14184a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ErrorHandler.kt */
    @VisibleForTesting
    /* loaded from: classes9.dex */
    public static final class RetryScheduler {

        /* renamed from: a  reason: collision with root package name */
        public volatile int f14185a;
        public volatile long b = SystemClock.elapsedRealtime();
        public PendingIntent c;

        /* compiled from: ErrorHandler.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "resetRetryCountIfNeeded: reset retry count";
            }
        }

        /* compiled from: ErrorHandler.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ long $delay;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j) {
                super(0);
                this.$delay = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "scheduleRetryInternal: delay=" + this.$delay;
            }
        }

        /* compiled from: ErrorHandler.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "scheduleRetryInternal: alarm manager is null";
            }
        }

        public RetryScheduler() {
            ErrorHandler$RetryScheduler$receiver$1 errorHandler$RetryScheduler$receiver$1 = new ErrorHandler$RetryScheduler$receiver$1(this);
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            IntentFilter intentFilter = new IntentFilter("oplus.intent.action.GALLERY_SYNC_RETRY");
            Intrinsics.checkNotNullParameter(context, "<this>");
            context.registerReceiver(errorHandler$RetryScheduler$receiver$1, intentFilter, "com.oppo.gallery3d.self.component.safe.permission", null, 2);
        }

        public final void a() {
            if (SystemClock.elapsedRealtime() - this.b > 1800000) {
                this.b = SystemClock.elapsedRealtime();
                this.f14185a = 0;
                kg8.c("ErrorHandler", 3, a.INSTANCE);
            }
        }

        public final void b(long j) {
            kg8.c("ErrorHandler", 3, new b(j));
            Context context = zt4.f13129a;
            Unit unit = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, new Intent("oplus.intent.action.GALLERY_SYNC_RETRY"), 201326592);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
            if (alarmManager != null) {
                alarmManager.set(3, SystemClock.elapsedRealtime() + j, broadcast);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                kg8.H("ErrorHandler", 3, c.INSTANCE);
            }
            this.c = broadcast;
        }
    }

    /* compiled from: ErrorHandler.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<RetryScheduler> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final RetryScheduler invoke() {
            return new RetryScheduler();
        }
    }
}
