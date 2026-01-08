package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GLog.kt */
/* loaded from: classes9.dex */
public final class kg8 {

    /* renamed from: a  reason: collision with root package name */
    public static final kg8 f6299a = new kg8();
    public static final ada b;

    /* compiled from: GLog.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $message;
        final /* synthetic */ String $stage;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, long j) {
            super(0);
            this.$stage = str;
            this.$message = str2;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[");
            sb.append(this.$stage);
            sb.append("] ");
            sb.append(this.$message);
            sb.append(", cost time ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    static {
        boolean z;
        ada ada;
        boolean b2 = csd.b(34);
        if (((Number) bi8.g.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!b2 || !z) {
            Log.w("GLog", "use old logger , isSupportFile : " + b2 + " , isLogLimited : " + z);
            ada = new awd();
        } else {
            Log.w("GLog", "use default logger");
            ada = new pa5();
        }
        b = ada;
    }

    public static void A(String str, String str2) {
        b.a(str, 3, str2, null);
    }

    @Deprecated(message = "过时了，后续不对业务开放", replaceWith = @ReplaceWith(expression = "使用新接口替代", imports = {}))
    @JvmStatic
    @JvmOverloads
    public static final void B(String str, String str2) {
        F(str, str2);
    }

    @Deprecated(message = "过时了，后续不对业务开放", replaceWith = @ReplaceWith(expression = "使用新接口替代", imports = {}))
    @JvmStatic
    @JvmOverloads
    public static final void C(String str, Throwable th, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        b.f(str, th, function0);
    }

    @JvmStatic
    @JvmOverloads
    public static final void D(String str, Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        b.f(str, null, function0);
    }

    @JvmStatic
    @JvmOverloads
    public static final void E(String str, String str2) {
        b.v(str, str2, null);
    }

    public static void F(String str, String str2) {
        b.v(str, str2, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void G(int i, String str, String str2) {
        b.b("", str, i, str2, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void H(String str, int i, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        b.m("", str, null, i, function0);
    }

    @Deprecated(message = "过时了，后续不对业务开放", replaceWith = @ReplaceWith(expression = "使用新接口替代", imports = {}))
    @JvmStatic
    @JvmOverloads
    public static final void I(String str, String str2) {
        K(str, str2, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void J(String str, String str2, int i, String str3, Throwable th) {
        b.b(str, str2, i, str3, th);
    }

    @Deprecated(message = "过时了，后续不对业务开放", replaceWith = @ReplaceWith(expression = "使用新接口替代", imports = {}))
    @JvmStatic
    @JvmOverloads
    public static final void K(String str, String str2, Throwable th) {
        b.b("", str, 3, str2, th);
    }

    @JvmStatic
    @JvmOverloads
    public static final void L(String str, String str2, Throwable th, int i, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        b.m(str, str2, th, i, function0);
    }

    @Deprecated(message = "过时了，后续不对业务开放", replaceWith = @ReplaceWith(expression = "使用新接口替代", imports = {}))
    @JvmStatic
    @JvmOverloads
    public static final void M(String str, Throwable th) {
        P(str, th, null, 4);
    }

    @Deprecated(message = "过时了，后续不对业务开放", replaceWith = @ReplaceWith(expression = "使用新接口替代", imports = {}))
    @JvmStatic
    @JvmOverloads
    public static final void N(String str, Throwable th, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        b.m("", str, th, 3, function0);
    }

    public static /* synthetic */ void P(String str, Throwable th, Function0 function0, int i) {
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            function0 = ng8.f7588a;
        }
        N(str, th, function0);
    }

    @JvmStatic
    @JvmOverloads
    public static final <T> T a(String str, String str2, String str3, Function0<? extends T> function0) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "stage");
        Intrinsics.checkNotNullParameter(str3, "message");
        Intrinsics.checkNotNullParameter(function0, "block");
        long currentTimeMillis = System.currentTimeMillis();
        T t = (T) function0.invoke();
        i(str, new a(str2, str3, currentTimeMillis), 2);
        return t;
    }

    @JvmStatic
    @JvmOverloads
    public static final void b(String str, int i, String str2) {
        b.l("", str, i, str2, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void c(String str, int i, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        b.c("", str, null, i, function0);
    }

    @Deprecated(message = "过时了，后续不对业务开放", replaceWith = @ReplaceWith(expression = "使用新接口替代", imports = {}))
    @JvmStatic
    @JvmOverloads
    public static final void d(String str, String str2) {
        e(str, str2, null);
    }

    @Deprecated(message = "过时了，后续不对业务开放", replaceWith = @ReplaceWith(expression = "使用新接口替代", imports = {}))
    @JvmStatic
    @JvmOverloads
    public static final void e(String str, String str2, Throwable th) {
        b.l("", str, 3, str2, th);
    }

    @Deprecated(message = "过时了，后续不对业务开放", replaceWith = @ReplaceWith(expression = "使用新接口替代", imports = {}))
    @JvmStatic
    @JvmOverloads
    public static final void f(String str, Throwable th, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        b.c("", str, th, 3, function0);
    }

    public static void h(String str, String str2, String str3) {
        b.l(str, str2, 3, str3, null);
    }

    public static /* synthetic */ void i(String str, Function0 function0, int i) {
        if ((i & 4) != 0) {
            function0 = ng8.f7588a;
        }
        f(str, null, function0);
    }

    @JvmStatic
    @JvmOverloads
    public static final void j(int i, String str, String str2) {
        l(str, i, str2, null);
    }

    @Deprecated(message = "过时了，后续不对业务开放", replaceWith = @ReplaceWith(expression = "使用新接口替代", imports = {}))
    @JvmStatic
    @JvmOverloads
    public static final void k(Exception exc) {
        u("GalleryScanProviderHelper", exc, null, 4);
    }

    @JvmStatic
    @JvmOverloads
    public static final void l(String str, int i, String str2, Throwable th) {
        b.k("", str, i, str2, th);
    }

    @JvmStatic
    @JvmOverloads
    public static final void m(String str, int i, Throwable th, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        b.d("", str, th, i, function0);
    }

    @Deprecated(message = "过时了，后续不对业务开放", replaceWith = @ReplaceWith(expression = "使用新接口替代", imports = {}))
    @JvmStatic
    @JvmOverloads
    public static final void n(String str, String str2) {
        o(str, str2, null);
    }

    @Deprecated(message = "过时了，后续不对业务开放", replaceWith = @ReplaceWith(expression = "使用新接口替代", imports = {}))
    @JvmStatic
    @JvmOverloads
    public static final void o(String str, String str2, Throwable th) {
        b.k("", str, 3, str2, th);
    }

    @JvmStatic
    @JvmOverloads
    public static final void p(String str, String str2, Throwable th, int i, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        b.d(str, str2, th, i, function0);
    }

    @Deprecated(message = "过时了，后续不对业务开放", replaceWith = @ReplaceWith(expression = "使用新接口替代", imports = {}))
    @JvmStatic
    @JvmOverloads
    public static final void q(String str, Throwable th, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        b.d("", str, th, 3, function0);
    }

    public static /* synthetic */ void s(String str, int i, Throwable th, Function0 function0, int i2) {
        if ((i2 & 4) != 0) {
            th = null;
        }
        if ((i2 & 8) != 0) {
            function0 = ng8.f7588a;
        }
        m(str, i, th, function0);
    }

    public static /* synthetic */ void u(String str, Throwable th, Function0 function0, int i) {
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            function0 = ng8.f7588a;
        }
        q(str, th, function0);
    }

    @JvmStatic
    public static final long v(long j) {
        return System.currentTimeMillis() - j;
    }

    @JvmStatic
    @JvmOverloads
    public static final void w(String str, int i, String str2) {
        b.a(str, i, str2, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void x(String str, int i, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        b.g("", str, null, i, function0);
    }

    @Deprecated(message = "过时了，后续不对业务开放", replaceWith = @ReplaceWith(expression = "使用新接口替代", imports = {}))
    @JvmStatic
    @JvmOverloads
    public static final void y(String str, String str2) {
        A(str, str2);
    }

    @Deprecated(message = "过时了，后续不对业务开放", replaceWith = @ReplaceWith(expression = "使用新接口替代", imports = {}))
    @JvmStatic
    @JvmOverloads
    public static final void z(String str, Throwable th, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        b.g("", str, th, 3, function0);
    }
}
