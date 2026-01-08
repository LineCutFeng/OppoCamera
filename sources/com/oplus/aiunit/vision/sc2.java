package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.dmp.sdk.common.log.Logger;
import com.videoeditor.requestconverter.BuildConfig;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BrandUtils.kt */
/* loaded from: classes8.dex */
public final class sc2 {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f9839a;
    public static final boolean b;
    public static final boolean c;

    static {
        try {
            boolean z = true;
            Method method = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES).getMethod("get", String.class, String.class);
            Object invoke = method.invoke(null, "ro.oplus.image.system_ext.brand", BuildConfig.FLAVOR);
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.String");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = ((String) invoke).toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolean equals = TextUtils.equals(lowerCase, "oneplus");
            b = equals;
            boolean equals2 = TextUtils.equals(lowerCase, BuildConfig.FLAVOR);
            f9839a = equals2;
            Object invoke2 = method.invoke(null, "ro.oplus.image.system_ext.area", com.oplus.dmp.sdk.BuildConfig.FLAVOR);
            Intrinsics.checkNotNull(invoke2, "null cannot be cast to non-null type kotlin.String");
            if (TextUtils.equals((String) invoke2, com.oplus.dmp.sdk.BuildConfig.FLAVOR)) {
                z = false;
            }
            c = z;
            Logger.d("BrandUtils", "init isOppo=" + equals2 + " isOnePlus=" + equals + " isExpRegin=" + z, new Object[0]);
        } catch (ClassNotFoundException e) {
            Logger.e("BrandUtils", "BrandUtils Class.forName ClassNotFoundException failed:" + e, new Object[0]);
        } catch (IllegalAccessException e2) {
            Logger.e("BrandUtils", "BrandUtils invoke IllegalAccessException failed:" + e2, new Object[0]);
        } catch (IllegalArgumentException e3) {
            Logger.e("BrandUtils", "BrandUtils invoke IllegalArgumentException failed:" + e3, new Object[0]);
        } catch (NoSuchMethodException e4) {
            Logger.e("BrandUtils", "BrandUtils getMethod NoSuchMethodException failed:" + e4, new Object[0]);
        } catch (SecurityException e5) {
            Logger.e("BrandUtils", "BrandUtils getMethod SecurityException failed:" + e5, new Object[0]);
        } catch (InvocationTargetException e6) {
            Logger.e("BrandUtils", "BrandUtils invoke InvocationTargetException failed:" + e6, new Object[0]);
        }
    }
}
