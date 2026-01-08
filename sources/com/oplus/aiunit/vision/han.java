package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.common.utils.Constants;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.codec.language.Soundex;

/* compiled from: VVMBusExt.kt */
/* loaded from: classes10.dex */
public final class han {

    /* compiled from: VVMBusExt.kt */
    /* loaded from: classes10.dex */
    public static final class a implements Function1<T, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AtomicBoolean f4990a;
        public final /* synthetic */ Function1<T, Boolean> b;
        public final /* synthetic */ z4a c;
        public final /* synthetic */ String d;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(AtomicBoolean atomicBoolean, Function1<? super T, Boolean> function1, z4a z4a, String str) {
            this.f4990a = atomicBoolean;
            this.b = function1;
            this.c = z4a;
            this.d = str;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Object obj) {
            if (this.f4990a.getAndSet(true) && this.b.invoke(obj).booleanValue()) {
                this.c.h(this.d, this);
            }
            return Unit.INSTANCE;
        }
    }

    public static final String a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "subscriber");
        return str + Soundex.SILENT_MARKER + str2;
    }

    public static final <T> T b(z4a z4a, String str) {
        Intrinsics.checkNotNullParameter(z4a, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        s95 s95 = s95.f9809a;
        List e = z4a.e(str);
        if (e.isEmpty()) {
            return null;
        }
        return (T) e.get(0);
    }

    public static final <T> T c(z4a z4a, String str, String str2) {
        Intrinsics.checkNotNullParameter(z4a, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(str2, "subscriber");
        return (T) b(z4a, a(str, str2));
    }

    public static final <R> R d(z4a z4a, String str, Object... objArr) {
        R r;
        Intrinsics.checkNotNullParameter(z4a, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
        s95 s95 = s95.f9809a;
        gmd g = z4a.g(str);
        if (g == null || (r = (R) g.a(Arrays.copyOf(objArr, objArr.length))) == null) {
            return null;
        }
        z4a.m(str, g);
        return r;
    }

    public static final void e(z4a z4a, String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(z4a, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
        d(z4a, str, Arrays.copyOf(objArr, objArr.length));
    }

    public static final String f(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "<this>");
        List list = StringsKt__StringsKt.split$default(str, new String[]{"/"}, false, 0, 6, (Object) null);
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return (String) list.get(0);
        }
        return "";
    }

    public static k8i g(xpa xpa, String str, String str2) {
        Intrinsics.checkNotNullParameter(xpa, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(str2, "subscriber");
        return xpa.j(null, a(str, str2));
    }

    public static final <T, R> gmd<R> h(z4a z4a, String str, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(z4a, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(function1, "observer");
        s95 s95 = s95.f9809a;
        return z4a.f(str, function1);
    }

    public static final void i(vpa vpa, String str, String str2, Function1 function1) {
        Intrinsics.checkNotNullParameter(vpa, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(str2, "subscriber");
        Intrinsics.checkNotNullParameter(function1, "observer");
        l(vpa, a(str, str2), function1);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.oplus.aiunit.vision.gan, kotlin.jvm.functions.Function1] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.fan j(com.oplus.aiunit.vision.z4a r2, java.lang.String r3, kotlin.jvm.functions.Function1 r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "topic"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            com.oplus.aiunit.vision.gan r1 = new com.oplus.aiunit.vision.gan
            r1.<init>(r4, r0, r2, r3)
            r0.element = r1
            l(r2, r3, r1)
            com.oplus.aiunit.vision.fan r4 = new com.oplus.aiunit.vision.fan
            r4.<init>(r2, r3, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.han.j(com.oplus.aiunit.vision.z4a, java.lang.String, kotlin.jvm.functions.Function1):com.oplus.aiunit.vision.fan");
    }

    public static final <R> gmd<R> k(z4a z4a, String str) {
        Intrinsics.checkNotNullParameter(z4a, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        s95 s95 = s95.f9809a;
        return z4a.g(str);
    }

    public static final <T> void l(z4a z4a, String str, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(z4a, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(function1, "observer");
        z4a.n(str, s95.f9809a, function1);
    }

    public static final <T> void m(z4a z4a, String str, boolean z, Function1<? super T, Boolean> function1) {
        Intrinsics.checkNotNullParameter(z4a, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(function1, "observer");
        l(z4a, str, new a(new AtomicBoolean(z), function1, z4a, str));
    }

    public static final void n(xpa xpa, String str, kui kui, k8i k8i) {
        Intrinsics.checkNotNullParameter(xpa, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(kui, "replierChannel");
        if (k8i != null) {
            xpa.d(str, kui, k8i);
        }
    }

    public static final void o(xpa xpa, String str, String str2, k8i k8i) {
        Intrinsics.checkNotNullParameter(xpa, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(str2, "subscriber");
        if (k8i != null) {
            xpa.l(a(str, str2), k8i);
        }
    }

    public static final void p(xpa xpa, String str, k8i k8i) {
        Intrinsics.checkNotNullParameter(xpa, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        if (k8i != null) {
            xpa.l(str, k8i);
        }
    }

    public static final <T, R> void q(z4a z4a, String str, gmd<R> gmd, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(z4a, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(function1, "observer");
        if (gmd != null) {
            z4a.i(str, gmd, function1);
        }
    }

    public static final void r(vpa vpa, String str, String str2, Function1 function1) {
        Intrinsics.checkNotNullParameter(vpa, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        Intrinsics.checkNotNullParameter(str2, "subscriber");
        Intrinsics.checkNotNullParameter(function1, "observer");
        vpa.h(a(str, str2), function1);
    }

    public static final <R> void s(z4a z4a, String str, gmd<R> gmd) {
        Intrinsics.checkNotNullParameter(z4a, "<this>");
        Intrinsics.checkNotNullParameter(str, "topic");
        if (gmd != null) {
            z4a.m(str, gmd);
        }
    }
}
