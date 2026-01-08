package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ALog.kt */
/* loaded from: classes8.dex */
public final class cj {

    /* renamed from: a */
    public static Function5<? super String, ? super String, ? super Throwable, ? super Integer, ? super Function0<String>, Unit> f2810a = e.INSTANCE;
    public static Function5<? super String, ? super String, ? super Throwable, ? super Integer, ? super Function0<String>, Unit> b = a.INSTANCE;
    public static Function5<? super String, ? super String, ? super Throwable, ? super Integer, ? super Function0<String>, Unit> c = b.INSTANCE;
    public static Function5<? super String, ? super String, ? super Throwable, ? super Integer, ? super Function0<String>, Unit> d = d.INSTANCE;
    public static Function5<? super String, ? super String, ? super Throwable, ? super Integer, ? super Function0<String>, Unit> e = f.INSTANCE;
    public static Function5<? super String, ? super String, ? super Throwable, ? super Integer, ? super Function0<String>, Unit> f = c.INSTANCE;

    /* compiled from: ALog.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function5<String, String, Throwable, Integer, Function0<? extends String>, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(5);
        }

        public final void invoke(String str, String str2, Throwable th, int i, Function0<String> function0) {
            Intrinsics.checkNotNullParameter(function0, "<anonymous parameter 4>");
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Throwable th, Integer num, Function0<? extends String> function0) {
            invoke(str, str2, th, num.intValue(), (Function0<String>) function0);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ALog.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function5<String, String, Throwable, Integer, Function0<? extends String>, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(5);
        }

        public final void invoke(String str, String str2, Throwable th, int i, Function0<String> function0) {
            Intrinsics.checkNotNullParameter(function0, "<anonymous parameter 4>");
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Throwable th, Integer num, Function0<? extends String> function0) {
            invoke(str, str2, th, num.intValue(), (Function0<String>) function0);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ALog.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function5<String, String, Throwable, Integer, Function0<? extends String>, Unit> {
        public static final c INSTANCE = new c();

        public c() {
            super(5);
        }

        public final void invoke(String str, String str2, Throwable th, int i, Function0<String> function0) {
            Intrinsics.checkNotNullParameter(function0, "<anonymous parameter 4>");
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Throwable th, Integer num, Function0<? extends String> function0) {
            invoke(str, str2, th, num.intValue(), (Function0<String>) function0);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ALog.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function5<String, String, Throwable, Integer, Function0<? extends String>, Unit> {
        public static final d INSTANCE = new d();

        public d() {
            super(5);
        }

        public final void invoke(String str, String str2, Throwable th, int i, Function0<String> function0) {
            Intrinsics.checkNotNullParameter(function0, "<anonymous parameter 4>");
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Throwable th, Integer num, Function0<? extends String> function0) {
            invoke(str, str2, th, num.intValue(), (Function0<String>) function0);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ALog.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function5<String, String, Throwable, Integer, Function0<? extends String>, Unit> {
        public static final e INSTANCE = new e();

        public e() {
            super(5);
        }

        public final void invoke(String str, String str2, Throwable th, int i, Function0<String> function0) {
            Intrinsics.checkNotNullParameter(function0, "<anonymous parameter 4>");
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Throwable th, Integer num, Function0<? extends String> function0) {
            invoke(str, str2, th, num.intValue(), (Function0<String>) function0);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ALog.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function5<String, String, Throwable, Integer, Function0<? extends String>, Unit> {
        public static final f INSTANCE = new f();

        public f() {
            super(5);
        }

        public final void invoke(String str, String str2, Throwable th, int i, Function0<String> function0) {
            Intrinsics.checkNotNullParameter(function0, "<anonymous parameter 4>");
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Throwable th, Integer num, Function0<? extends String> function0) {
            invoke(str, str2, th, num.intValue(), (Function0<String>) function0);
            return Unit.INSTANCE;
        }
    }

    public static void a(String str, Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        b.invoke(null, str, null, 3, function0);
    }

    public static void b(String str, Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        c.invoke(null, str, null, 3, function0);
    }

    @JvmStatic
    @JvmOverloads
    public static final void c(String str, Throwable th, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        f.invoke(null, str, th, 3, function0);
    }

    public static /* synthetic */ void d(String str, Throwable th, Function0 function0, int i) {
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            function0 = dj.f3296a;
        }
        c(str, th, function0);
    }

    public static void e(String str, Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        d.invoke(null, str, null, 3, function0);
    }

    public static void f(String str, Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        f2810a.invoke(null, str, null, 3, function0);
    }

    @JvmStatic
    @JvmOverloads
    public static final void g(String str, Throwable th, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        e.invoke(null, str, th, 3, function0);
    }
}
