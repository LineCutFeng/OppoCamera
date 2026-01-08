package com.oplus.aiunit.vision;

import android.app.ActivityOptions;
import android.content.res.Configuration;
import android.os.Bundle;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FlexibleWindowManagerWrapper.kt */
/* loaded from: classes6.dex */
public final class v28 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f11074a = LazyKt.lazy(f.INSTANCE);
    public static final Lazy b = LazyKt.lazy(e.INSTANCE);
    public static final Lazy c = LazyKt.lazy(d.INSTANCE);
    public static final Lazy d = LazyKt.lazy(a.INSTANCE);
    public static final Lazy e = LazyKt.lazy(b.INSTANCE);
    public static final Lazy f = LazyKt.lazy(c.INSTANCE);

    /* compiled from: FlexibleWindowManagerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Object obj;
            int i = 1;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(1);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                q8j.f("FlexibleWindowManagerWrapper", "FLEXIBLE_ACTIVITY_POSITION_LEFT get value failed. with exception " + r1.getMessage(), null);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            if (num != null) {
                i = num.intValue();
            } else {
                Lazy lazy = v28.f11074a;
                q8j.f("FlexibleWindowManagerWrapper", "FLEXIBLE_ACTIVITY_POSITION_LEFT get null value, will use default value.", null);
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: FlexibleWindowManagerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Object obj;
            int i = 2;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(2);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                q8j.f("FlexibleWindowManagerWrapper", "FLEXIBLE_ACTIVITY_POSITION_RIGHT get value failed. with exception " + r1.getMessage(), null);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            if (num != null) {
                i = num.intValue();
            } else {
                Lazy lazy = v28.f11074a;
                q8j.f("FlexibleWindowManagerWrapper", "FLEXIBLE_ACTIVITY_POSITION_RIGHT get null value, will use default value.", null);
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: FlexibleWindowManagerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Object obj;
            try {
                obj = Result.m99constructorimpl("androidx.activity.FlexibleDescendant");
            } catch (Throwable th) {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                q8j.f("FlexibleWindowManagerWrapper", "KEY_FLEXIBLE_ACTIVITY_DESCENDANT get value failed. with exception " + r1.getMessage(), null);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
            Lazy lazy = v28.f11074a;
            q8j.f("FlexibleWindowManagerWrapper", "KEY_FLEXIBLE_ACTIVITY_DESCENDANT get null value, will use default value.", null);
            return "androidx.activity.FlexibleDescendant";
        }
    }

    /* compiled from: FlexibleWindowManagerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Object obj;
            try {
                obj = Result.m99constructorimpl("androidx.activity.FlexiblePosition");
            } catch (Throwable th) {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                q8j.f("FlexibleWindowManagerWrapper", "KEY_FLEXIBLE_ACTIVITY_POSITION get value failed. with exception " + r1.getMessage(), null);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
            Lazy lazy = v28.f11074a;
            q8j.f("FlexibleWindowManagerWrapper", "KEY_FLEXIBLE_ACTIVITY_POSITION get null value, will use default value.", null);
            return "androidx.activity.FlexiblePosition";
        }
    }

    /* compiled from: FlexibleWindowManagerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Object obj;
            try {
                obj = Result.m99constructorimpl("androidx.flexible.newtask.fullscreen");
            } catch (Throwable th) {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                q8j.f("FlexibleWindowManagerWrapper", "KEY_FLEXIBLE_NEWTASK_FULLSCREEN get value failed. with exception " + r1.getMessage(), null);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
            Lazy lazy = v28.f11074a;
            q8j.f("FlexibleWindowManagerWrapper", "KEY_FLEXIBLE_NEWTASK_FULLSCREEN get null value, will use default value.", null);
            return "androidx.flexible.newtask.fullscreen";
        }
    }

    /* compiled from: FlexibleWindowManagerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Object obj;
            try {
                obj = Result.m99constructorimpl("androidx.activity.StartFlexibleActivity");
            } catch (Throwable th) {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                q8j.f("FlexibleWindowManagerWrapper", "KEY_FLEXIBLE_START_ACTIVITY get value failed. with exception " + r1.getMessage(), null);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
            Lazy lazy = v28.f11074a;
            q8j.f("FlexibleWindowManagerWrapper", "KEY_FLEXIBLE_START_ACTIVITY get null value, will use default value.", null);
            return "androidx.activity.StartFlexibleActivity";
        }
    }

    @JvmStatic
    public static final boolean a(boolean z, boolean z2, Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "config");
        if (z || z2) {
            try {
                Result.Companion companion = Result.Companion;
                Lazy lazy = gbn.f4514a;
                if (gbn.f(29, 29)) {
                    return FlexibleWindowManager.isFlexibleActivity(configuration);
                }
                q8j.f("FlexibleWindowManagerWrapper", "isFlexibleActivity failed, apiVersion should be greater 29.29", null);
                return false;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Object r2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                Throwable r3 = Result.m102exceptionOrNullimpl(r2);
                if (r3 != null) {
                    q8j.f("FlexibleWindowManagerWrapper", "isFlexibleActivity, e:", r3);
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m105isFailureimpl(r2)) {
                    r2 = bool;
                }
                return ((Boolean) r2).booleanValue();
            }
        } else {
            q8j.f("FlexibleWindowManagerWrapper", "<registerFlexibleActivityOnOutsideTouchListener> is not Tablet or Fold", null);
            return false;
        }
    }

    @JvmStatic
    public static final boolean b(Configuration configuration) {
        Object obj;
        Intrinsics.checkNotNullParameter(configuration, "config");
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (gbn.f(29, 29)) {
            return FlexibleWindowManager.isFlexibleActivitySuitable(configuration);
        }
        q8j.f("FlexibleWindowManagerWrapper", "isFlexibleActivitySuitable failed, apiVersion should be greater 29.29", null);
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 == null) {
            return false;
        }
        q8j.f("FlexibleWindowManagerWrapper", "isFlexibleActivitySuitable, e:", r2);
        return false;
    }

    @JvmStatic
    public static final Bundle c(ActivityOptions activityOptions, Bundle bundle) {
        Object obj;
        Intrinsics.checkNotNullParameter(activityOptions, "activityOptions");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (gbn.f(29, 29)) {
            return FlexibleWindowManager.getInstance().setExtraBundle(activityOptions, bundle);
        }
        q8j.f("FlexibleWindowManagerWrapper", "setExtraBundle failed, apiVersion should be greater 29.29", null);
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f("FlexibleWindowManagerWrapper", "setExtraBundle, e:", r2);
        }
        return bundle;
    }
}
