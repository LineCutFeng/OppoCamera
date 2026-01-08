package com.oplus.aiunit.vision;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: AppExitReasonHelper.kt */
/* loaded from: classes11.dex */
public final class t21 {
    public static long d;
    public static ApplicationExitInfo e;

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f10184a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(t21.class), "manager", "getManager()Landroid/app/ActivityManager;"))};
    public static final t21 f = new t21();
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);
    public static String c = "";

    /* compiled from: AppExitReasonHelper.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<ActivityManager> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ActivityManager invoke() {
            Object obj;
            Object systemService;
            try {
                Result.Companion companion = Result.Companion;
                systemService = h79.b().getSystemService("activity");
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (systemService != null) {
                obj = Result.m99constructorimpl((ActivityManager) systemService);
                if (Result.m105isFailureimpl(obj)) {
                    obj = null;
                }
                return (ActivityManager) obj;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager");
        }
    }
}
