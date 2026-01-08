package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ScreenUtils.kt */
@SourceDebugExtension({"SMAP\nScreenUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenUtils.kt\ncom/oplus/gallery/videoeditorpage/utlis/ScreenUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,175:1\n1#2:176\n*E\n"})
/* loaded from: classes11.dex */
public final class rgj {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f9475a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ScreenUtils.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String str;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Lazy lazy = rgj.f9475a;
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
            boolean z = false;
            boolean z2 = identifier > 0 ? resources.getBoolean(identifier) : false;
            try {
                Class<?> cls = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
                Object invoke = cls.getMethod("get", String.class).invoke(cls, "qemu.hw.mainkeys");
                Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.String");
                str = (String) invoke;
            } catch (ReflectiveOperationException e) {
                kg8.G(3, "ScreenUtils", "hasNavigationBar, e " + e);
            }
            if (!Intrinsics.areEqual("1", str)) {
                if (Intrinsics.areEqual("0", str)) {
                    z = true;
                }
                z = z2;
            }
            return Boolean.valueOf(z);
        }
    }

    @JvmStatic
    public static final int a(una una) {
        int i;
        if (una != null) {
            i = una.i1(true);
        } else {
            i = 0;
        }
        mq.b("getNavigationBarHeight, navigationBarHeight = ", i, "ScreenUtils", 3);
        return i;
    }

    @JvmStatic
    public static final int b(una una) {
        if (una == null || !c()) {
            return 0;
        }
        return a(una);
    }

    @JvmStatic
    public static final boolean c() {
        int i;
        boolean z = false;
        if (!((Boolean) f9475a.getValue()).booleanValue()) {
            return false;
        }
        try {
            Class<?> cls = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
            Method method = cls.getMethod(CloudAcrossProcDataProvider.METHOD_GET_INT, String.class, Integer.TYPE);
            method.setAccessible(true);
            i = ((Integer) method.invoke(cls, "oppo.hide.navigationbar", 0)).intValue();
        } catch (Exception e) {
            kg8.j(3, "SystemProperties", "getInt, fail:" + e.getMessage());
            i = 0;
        }
        if (1 == i) {
            z = true;
        }
        return !z;
    }

    @JvmStatic
    public static final void d(Window window) {
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setNavigationBarColor(0);
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            decorView.setSystemUiVisibility(1024);
            window.setStatusBarColor(0);
            decorView.setSystemUiVisibility(5380);
            View decorView2 = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView2, "getDecorView(...)");
            kg8.b("ScreenUtils", 3, "setStatusBarContentColor decorView = " + decorView2);
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & -8193);
        }
    }
}
