package com.oplus.aiunit.vision;

import androidx.activity.ComponentActivity;
import com.itgsa.opensdk.wm.ActivityMultiWindowAllowanceObserver;
import com.itgsa.opensdk.wm.MultiWindowTrigger;
import com.oplus.aiunit.vision.e4l;
import com.oplus.gallery.opensdk.wm.ActivityMultiWindowAllowanceObserverWrapper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MultiWindowTriggerWrapper.kt */
/* loaded from: classes9.dex */
public final class tdd {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f10299a = LazyKt.lazy(new a(this));

    /* compiled from: MultiWindowTriggerWrapper.kt */
    @SourceDebugExtension({"SMAP\nMultiWindowTriggerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiWindowTriggerWrapper.kt\ncom/oplus/gallery/opensdk/wm/MultiWindowTriggerWrapper$multiWindowTrigger$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<MultiWindowTrigger> {
        final /* synthetic */ tdd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(tdd tdd) {
            super(0);
            this.this$0 = tdd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final MultiWindowTrigger invoke() {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(new MultiWindowTrigger());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            return (MultiWindowTrigger) obj;
        }
    }

    public final MultiWindowTrigger a() {
        return (MultiWindowTrigger) this.f10299a.getValue();
    }

    public final Boolean b(ComponentActivity componentActivity) {
        Intrinsics.checkNotNullParameter(componentActivity, "context");
        MultiWindowTrigger a2 = a();
        if (a2 != null) {
            return Boolean.valueOf(a2.isDeviceSupport(componentActivity));
        }
        return null;
    }

    public final void c(ComponentActivity componentActivity, ActivityMultiWindowAllowanceObserverWrapper activityMultiWindowAllowanceObserverWrapper) {
        ActivityMultiWindowAllowanceObserver activityMultiWindowAllowanceObserver;
        Intrinsics.checkNotNullParameter(componentActivity, "activity");
        MultiWindowTrigger a2 = a();
        if (a2 != null) {
            if (activityMultiWindowAllowanceObserverWrapper != null) {
                activityMultiWindowAllowanceObserver = activityMultiWindowAllowanceObserverWrapper.getObserver();
            } else {
                activityMultiWindowAllowanceObserver = null;
            }
            a2.registerActivityMultiWindowAllowanceObserver(componentActivity, activityMultiWindowAllowanceObserver);
        }
    }

    public final Boolean d(ComponentActivity componentActivity, e4l.a aVar) {
        Intrinsics.checkNotNullParameter(componentActivity, "activity");
        Intrinsics.checkNotNullParameter(aVar, "splitScreenParamsWrapper");
        MultiWindowTrigger a2 = a();
        if (a2 != null) {
            return Boolean.valueOf(a2.requestSwitchToSplitScreen(componentActivity, aVar.a().build()));
        }
        return null;
    }

    public final void e(ComponentActivity componentActivity, ActivityMultiWindowAllowanceObserverWrapper activityMultiWindowAllowanceObserverWrapper) {
        ActivityMultiWindowAllowanceObserver activityMultiWindowAllowanceObserver;
        Intrinsics.checkNotNullParameter(componentActivity, "activity");
        MultiWindowTrigger a2 = a();
        if (a2 != null) {
            if (activityMultiWindowAllowanceObserverWrapper != null) {
                activityMultiWindowAllowanceObserver = activityMultiWindowAllowanceObserverWrapper.getObserver();
            } else {
                activityMultiWindowAllowanceObserver = null;
            }
            a2.unregisterActivityMultiWindowAllowanceObserver(componentActivity, activityMultiWindowAllowanceObserver);
        }
    }
}
