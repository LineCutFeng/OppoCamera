package com.oplus.aiunit.vision;

import android.app.Activity;
import android.provider.Settings;
import androidx.annotation.WorkerThread;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ColorDirectOperator.kt */
/* loaded from: classes9.dex */
public final class dk4 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f3311a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ColorDirectOperator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        /* compiled from: ColorDirectOperator.kt */
        /* renamed from: com.oplus.aiunit.vision.dk4$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0154a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0154a(boolean z) {
                super(0);
                this.$it = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<isSupportSettingRulePrevent> support=" + this.$it;
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Boolean bool = (Boolean) voe.d("com.coloros.colordirectservice", "isSupportSettingRulePrevent");
            Boolean valueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
            kg8.i("ColorDirectOperator", new C0154a(valueOf.booleanValue()), 2);
            return valueOf;
        }
    }

    @JvmStatic
    @WorkerThread
    public static final void a(Activity activity) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!((Boolean) f3311a.getValue()).booleanValue()) {
            kg8.P("ColorDirectOperator", null, zj4.INSTANCE, 2);
            return;
        }
        String className = activity.getComponentName().getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        try {
            Result.Companion companion = Result.Companion;
            bool = Result.m99constructorimpl(Boolean.valueOf(Settings.System.putString(activity.getContentResolver(), "close_direct_touch_class_name", className)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(bool);
        if (r0 != null) {
            kg8.u("ColorDirectOperator", null, new ak4(r0), 2);
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        ((Boolean) bool).booleanValue();
    }
}
