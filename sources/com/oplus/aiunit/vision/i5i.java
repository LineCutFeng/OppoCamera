package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProcessUtils.kt */
/* loaded from: classes9.dex */
public final class i5i {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f5357a = LazyKt.lazy(b.INSTANCE);
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);
    public static final String c = b() + ":memories";

    /* compiled from: ProcessUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return Application.getProcessName();
        }
    }

    /* compiled from: ProcessUtils.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getPackageName();
        }
    }

    public static final String a() {
        Object value = b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public static final String b() {
        Object value = f5357a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public static final boolean c() {
        return Intrinsics.areEqual(b(), a());
    }
}
