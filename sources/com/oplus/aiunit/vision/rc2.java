package com.oplus.aiunit.vision;

import android.os.Build;
import android.text.TextUtils;
import com.customer.feedback.sdk.model.RequestData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: BrandUtils.kt */
/* loaded from: classes11.dex */
public final class rc2 {
    public static final String b;

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f9364a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(rc2.class), RequestData.TYPE_BRAND, "getBrand()I"))};
    public static final rc2 e = new rc2();
    public static final String c = dpl.b("ro.product.brand.sub");
    public static final Lazy d = LazyKt.lazy(a.INSTANCE);

    /* compiled from: BrandUtils.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'int' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Object obj;
            boolean booleanValue;
            rc2.e.getClass();
            String str = rc2.c;
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = rc2.b;
            boolean z = false;
            if ((!isEmpty && (StringsKt__StringsJVMKt.equals(str, sr4.c, true))) || (!TextUtils.isEmpty(str2) && (StringsKt__StringsJVMKt.equals(str2, sr4.c, true)))) {
                return 2;
            }
            if (!(str2.length() > 0) || !(StringsKt__StringsJVMKt.equals(str2, sr4.b, true))) {
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.m99constructorimpl(Boolean.valueOf(h79.b().getPackageManager().hasSystemFeature(sr4.l)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    i0c.d(tmm.f10424a, "BrandUtils", "isBrandOneplus error = [" + tmm.b(r0) + ']', null, 12);
                }
                obj = Boolean.FALSE;
                if (Result.m105isFailureimpl(obj)) {
                }
                booleanValue = ((Boolean) obj).booleanValue();
            } else {
                booleanValue = true;
            }
            if (booleanValue) {
                return 3;
            }
            if (!TextUtils.isEmpty(str2) && (StringsKt__StringsJVMKt.equals(str2, sr4.f10046a, true))) {
                z = true;
            }
            if (z) {
                return 1;
            }
            return -1;
        }
    }

    static {
        String str = Build.BRAND;
        Intrinsics.checkExpressionValueIsNotNull(str, "Build.BRAND");
        b = str;
    }
}
