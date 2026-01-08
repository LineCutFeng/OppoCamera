package com.oplus.aiunit.vision;

import android.os.Build;
import com.oplus.os.OplusBuild;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VersionHelper.kt */
/* loaded from: classes6.dex */
public final class gbn {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f4514a = LazyKt.lazy(a.INSTANCE);
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);
    public static final Lazy c = LazyKt.lazy(c.INSTANCE);

    /* compiled from: VersionHelper.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return true;
        }
    }

    /* compiled from: VersionHelper.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Lazy lazy = gbn.f4514a;
            return Integer.valueOf(gbn.b() ? pg2.c() : -1);
        }
    }

    /* compiled from: VersionHelper.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Lazy lazy = gbn.f4514a;
            return Integer.valueOf(gbn.b() ? pg2.d() : -1);
        }
    }

    public static boolean a() {
        if (Build.VERSION.SDK_INT == 33) {
            return true;
        }
        return false;
    }

    public static boolean b() {
        return ((Boolean) f4514a.getValue()).booleanValue();
    }

    public static boolean c() {
        if (Build.VERSION.SDK_INT >= 34) {
            return true;
        }
        return false;
    }

    public static boolean d() {
        if (Build.VERSION.SDK_INT >= 35) {
            return true;
        }
        return false;
    }

    public static boolean e() {
        if (OplusBuild.VERSION.SDK_VERSION >= 34) {
            return true;
        }
        return false;
    }

    public static boolean f(int i, int i2) {
        if (!b()) {
            return false;
        }
        if (!(i == -1 || i2 == -1)) {
            Lazy lazy = b;
            if (((Number) lazy.getValue()).intValue() != -1) {
                Lazy lazy2 = c;
                if (((Number) lazy2.getValue()).intValue() != -1) {
                    if ((((Number) lazy.getValue()).intValue() != i || ((Number) lazy2.getValue()).intValue() < i2) && ((Number) lazy.getValue()).intValue() <= i) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return b();
    }
}
