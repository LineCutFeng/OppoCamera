package com.oplus.aiunit.vision;

import android.provider.Settings;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: TrackTypeHelper.kt */
/* loaded from: classes11.dex */
public final class com {
    @JvmField
    public static int c;
    @JvmField
    public static int d;
    public static final b i = new b();

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicBoolean f2930a = new AtomicBoolean(true);
    public static final bom[] b = {new bom(1, ""), new bom(2, "oplus_customize_cta_user_experience"), new bom(4, "oplus_customize_system_stable_plan_switch")};
    @JvmField
    public static String e = "";
    @JvmField
    public static int f = -1;
    @JvmField
    public static int g = -1;
    public static final Lazy h = LazyKt.lazy(a.INSTANCE);

    /* compiled from: TrackTypeHelper.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'boolean' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            a6f.o.getClass();
            try {
                Result.Companion companion = Result.Companion;
                Class<?> cls = Class.forName("com.oplus.os.OplusBuild");
                Object obj = cls.getField("OplusOS_11_3").get(null);
                if (obj != null) {
                    int intValue = ((Integer) obj).intValue();
                    Object invoke = cls.getMethod("getOplusOSVERSION", new Class[0]).invoke(null, new Object[0]);
                    if (invoke == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    } else if (((Integer) invoke).intValue() >= intValue) {
                        return 1;
                    } else {
                        Result.m99constructorimpl(Unit.INSTANCE);
                        return null;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.m99constructorimpl(ResultKt.createFailure(th));
                return null;
            }
        }
    }

    /* compiled from: TrackTypeHelper.kt */
    /* loaded from: classes11.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ KProperty[] f2931a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(b.class), "isOsVersion11_3", "isOsVersion11_3()Z"))};

        public static String a(String str) {
            if (str.length() >= com.d) {
                return str;
            }
            StringBuffer stringBuffer = new StringBuffer(str);
            while (stringBuffer.length() < com.d) {
                stringBuffer.insert(0, "0");
            }
            i0c i0c = tmm.f10424a;
            i0c.b(i0c, "TrackTypeHelper", "appendTrackTypeToMaxFigures : " + stringBuffer, null, 12);
            String stringBuffer2 = stringBuffer.toString();
            Intrinsics.checkExpressionValueIsNotNull(stringBuffer2, "sb.toString()");
            return stringBuffer2;
        }

        public static int b() {
            boolean z;
            Exception e;
            int i;
            int i2;
            bom[] bomArr = com.b;
            int i3 = 0;
            for (bom bom : bomArr) {
                if (bom.b.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    com.i.getClass();
                    String str = bom.b;
                    if (TextUtils.isEmpty(str)) {
                        i = -3;
                    } else {
                        try {
                            i = Settings.Global.getInt(h79.b().getContentResolver(), str, -3);
                            if (i == -3) {
                                try {
                                    i = Settings.System.getInt(h79.b().getContentResolver(), str, -3);
                                } catch (Exception e2) {
                                    e = e2;
                                    i0c.d(tmm.f10424a, "TrackTypeHelper", e.toString(), null, 12);
                                    i0c i0c = tmm.f10424a;
                                    StringBuilder a2 = yxh.a("getSystemTrackTypeDecimalRealTime systemProperty=[", str, "] trackType=[");
                                    i2 = bom.f2458a;
                                    a2.append(i2);
                                    a2.append("] property=[");
                                    a2.append(i);
                                    a2.append(']');
                                    i0c.b(i0c, "TrackTypeHelper", a2.toString(), null, 12);
                                    com.i.getClass();
                                    if (i != -3) {
                                    }
                                    i3 |= i2;
                                    i0c.b(tmm.f10424a, "TrackTypeHelper", ghc.a("getSystemTrackTypeDecimalRealTime trackTypeDecimal=[", i3, ']'), null, 12);
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            i = -3;
                        }
                    }
                    i0c i0c = tmm.f10424a;
                    StringBuilder a2 = yxh.a("getSystemTrackTypeDecimalRealTime systemProperty=[", str, "] trackType=[");
                    i2 = bom.f2458a;
                    a2.append(i2);
                    a2.append("] property=[");
                    a2.append(i);
                    a2.append(']');
                    i0c.b(i0c, "TrackTypeHelper", a2.toString(), null, 12);
                    com.i.getClass();
                    if (i != -3 || i == 1) {
                        i3 |= i2;
                    } else if (i == 0) {
                        i3 &= ~i2;
                    } else {
                        i3 = 0;
                    }
                }
                i0c.b(tmm.f10424a, "TrackTypeHelper", ghc.a("getSystemTrackTypeDecimalRealTime trackTypeDecimal=[", i3, ']'), null, 12);
            }
            i0c.b(tmm.f10424a, "TrackTypeHelper", bic.a("getSystemTrackTypeDecimalRealTime trackTypeDecimal is ", i3), null, 12);
            return i3;
        }

        public static int c() {
            boolean z;
            if (com.g == -1) {
                bom[] bomArr = com.b;
                int i = 0;
                for (bom bom : bomArr) {
                    if (bom.b.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i |= bom.f2458a;
                    }
                }
                com.g = l8k.b().getInt("TRACK_TYPES_USER_HAS_INIT", i);
            }
            return com.g;
        }

        public static int d() {
            boolean z;
            bom[] bomArr = com.b;
            int i = 0;
            for (bom bom : bomArr) {
                if (bom.b.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i |= bom.f2458a;
                }
            }
            int i2 = l8k.b().getInt("TRACK_TYPES_USER_DECIMAL", i);
            AtomicBoolean atomicBoolean = com.f2930a;
            return i2;
        }
    }
}
