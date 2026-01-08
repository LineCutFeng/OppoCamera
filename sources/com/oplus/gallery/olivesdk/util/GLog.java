package com.oplus.gallery.olivesdk.util;

import android.util.Log;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes9.dex */
public final class GLog {

    /* renamed from: a  reason: collision with root package name */
    public static final LogEnum f14265a = LogEnum.Release;

    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes9.dex */
    public static final class LogEnum extends Enum<LogEnum> implements a {
        public static final LogEnum Debug = new a("Debug", 0);
        public static final LogEnum Release = new b("Release", 1);
        public static final LogEnum LogNone = new LogEnum("LogNone", 2);
        private static final /* synthetic */ LogEnum[] $VALUES = $values();

        /* loaded from: classes9.dex */
        public static final class a extends LogEnum {
            /* JADX WARN: Incorrect args count in method signature: ()V */
            public a(String str, int i) {
                super(str, i, null);
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum
            public long a(long j) {
                return System.currentTimeMillis() - j;
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public /* bridge */ /* synthetic */ void b(String str, String str2, Throwable th) {
                super.b(str, str2, th);
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public /* bridge */ /* synthetic */ void c(String str, String str2, Throwable th) {
                super.c(str, str2, th);
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public /* bridge */ /* synthetic */ void d(String str, String str2, Throwable th) {
                super.d(str, str2, th);
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public /* bridge */ /* synthetic */ void e(String str, String str2, Throwable th) {
                super.e(str, str2, th);
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public /* bridge */ /* synthetic */ void a(String str, String str2, Throwable th) {
                super.a(str, str2, th);
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public void b(String str, Throwable th, Function0<String> function0) {
                Intrinsics.checkNotNullParameter(function0, "msgBlock");
                Log.i(str, Intrinsics.stringPlus(function0.invoke(), GLog.a(th)));
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public void c(String str, Throwable th, Function0<String> function0) {
                Intrinsics.checkNotNullParameter(function0, "msgBlock");
                Log.e(str, Intrinsics.stringPlus(function0.invoke(), GLog.a(th)));
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public void d(String str, Throwable th, Function0<String> function0) {
                Intrinsics.checkNotNullParameter(function0, "msgBlock");
                Log.w(str, Intrinsics.stringPlus(function0.invoke(), GLog.a(th)));
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public void e(String str, Throwable th, Function0<String> function0) {
                Intrinsics.checkNotNullParameter(function0, "msgBlock");
                Log.v(str, Intrinsics.stringPlus(function0.invoke(), GLog.a(th)));
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public void a(String str, Throwable th, Function0<String> function0) {
                Intrinsics.checkNotNullParameter(function0, "msgBlock");
                Log.d(str, Intrinsics.stringPlus(function0.invoke(), GLog.a(th)));
            }
        }

        /* loaded from: classes9.dex */
        public static final class b extends LogEnum {
            /* JADX WARN: Incorrect args count in method signature: ()V */
            public b(String str, int i) {
                super(str, i, null);
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum
            public long a(long j) {
                return System.currentTimeMillis() - j;
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public /* bridge */ /* synthetic */ void b(String str, String str2, Throwable th) {
                super.b(str, str2, th);
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public /* bridge */ /* synthetic */ void c(String str, String str2, Throwable th) {
                super.c(str, str2, th);
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public /* bridge */ /* synthetic */ void d(String str, String str2, Throwable th) {
                super.d(str, str2, th);
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public /* bridge */ /* synthetic */ void e(String str, String str2, Throwable th) {
                super.e(str, str2, th);
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public /* bridge */ /* synthetic */ void a(String str, String str2, Throwable th) {
                super.a(str, str2, th);
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public void b(String str, Throwable th, Function0 function0) {
                Intrinsics.checkNotNullParameter(function0, "msgBlock");
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public void c(String str, Throwable th, Function0<String> function0) {
                Intrinsics.checkNotNullParameter(function0, "msgBlock");
                Log.e(str, Intrinsics.stringPlus(function0.invoke(), GLog.a(th)));
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public void d(String str, Throwable th, Function0<String> function0) {
                Intrinsics.checkNotNullParameter(function0, "msgBlock");
                Log.w(str, Intrinsics.stringPlus(function0.invoke(), GLog.a(th)));
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public void e(String str, Throwable th, Function0 function0) {
                Intrinsics.checkNotNullParameter(function0, "msgBlock");
            }

            @Override // com.oplus.gallery.olivesdk.util.GLog.LogEnum, com.oplus.gallery.olivesdk.util.GLog.a
            public void a(String str, Throwable th, Function0 function0) {
                Intrinsics.checkNotNullParameter(function0, "msgBlock");
            }
        }

        private static final /* synthetic */ LogEnum[] $values() {
            return new LogEnum[]{Debug, Release, LogNone};
        }

        private LogEnum(String str, int i) {
        }

        public static LogEnum valueOf(String str) {
            return (LogEnum) Enum.valueOf(LogEnum.class, str);
        }

        public static LogEnum[] values() {
            return (LogEnum[]) $VALUES.clone();
        }

        public long a(long j) {
            return System.currentTimeMillis() - j;
        }

        @Override // com.oplus.gallery.olivesdk.util.GLog.a
        public /* bridge */ /* synthetic */ void b(String str, String str2, Throwable th) {
            super.b(str, str2, th);
        }

        @Override // com.oplus.gallery.olivesdk.util.GLog.a
        public /* bridge */ /* synthetic */ void c(String str, String str2, Throwable th) {
            super.c(str, str2, th);
        }

        @Override // com.oplus.gallery.olivesdk.util.GLog.a
        public /* bridge */ /* synthetic */ void d(String str, String str2, Throwable th) {
            super.d(str, str2, th);
        }

        @Override // com.oplus.gallery.olivesdk.util.GLog.a
        public /* bridge */ /* synthetic */ void e(String str, String str2, Throwable th) {
            super.e(str, str2, th);
        }

        public /* synthetic */ LogEnum(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i);
        }

        @Override // com.oplus.gallery.olivesdk.util.GLog.a
        public /* bridge */ /* synthetic */ void a(String str, String str2, Throwable th) {
            super.a(str, str2, th);
        }

        @Override // com.oplus.gallery.olivesdk.util.GLog.a
        public void b(String str, Throwable th, Function0 function0) {
            Intrinsics.checkNotNullParameter(function0, "msgBlock");
        }

        @Override // com.oplus.gallery.olivesdk.util.GLog.a
        public void c(String str, Throwable th, Function0 function0) {
            Intrinsics.checkNotNullParameter(function0, "msgBlock");
        }

        @Override // com.oplus.gallery.olivesdk.util.GLog.a
        public void d(String str, Throwable th, Function0 function0) {
            Intrinsics.checkNotNullParameter(function0, "msgBlock");
        }

        @Override // com.oplus.gallery.olivesdk.util.GLog.a
        public void e(String str, Throwable th, Function0 function0) {
            Intrinsics.checkNotNullParameter(function0, "msgBlock");
        }

        @Override // com.oplus.gallery.olivesdk.util.GLog.a
        public void a(String str, Throwable th, Function0 function0) {
            Intrinsics.checkNotNullParameter(function0, "msgBlock");
        }
    }

    /* loaded from: classes9.dex */
    public interface a {

        /* renamed from: com.oplus.gallery.olivesdk.util.GLog$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0829a extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f14266a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0829a(String str) {
                super(0);
                this.f14266a = str;
            }

            /* renamed from: a */
            public final String invoke() {
                return this.f14266a;
            }
        }

        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f14267a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(0);
                this.f14267a = str;
            }

            /* renamed from: a */
            public final String invoke() {
                return this.f14267a;
            }
        }

        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f14268a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(0);
                this.f14268a = str;
            }

            /* renamed from: a */
            public final String invoke() {
                return this.f14268a;
            }
        }

        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f14269a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str) {
                super(0);
                this.f14269a = str;
            }

            /* renamed from: a */
            public final String invoke() {
                return this.f14269a;
            }
        }

        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function0<String> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f14270a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(String str) {
                super(0);
                this.f14270a = str;
            }

            /* renamed from: a */
            public final String invoke() {
                return this.f14270a;
            }
        }

        default void a(String str, String str2, Throwable th) {
            d(str, th, new e(str2));
        }

        default void b(String str, String str2, Throwable th) {
            a(str, th, new C0829a(str2));
        }

        default void c(String str, String str2, Throwable th) {
            c(str, th, new b(str2));
        }

        void c(String str, Throwable th, Function0<String> function0);

        default void d(String str, String str2, Throwable th) {
            b(str, th, new c(str2));
        }

        void d(String str, Throwable th, Function0<String> function0);

        default void e(String str, String str2, Throwable th) {
            e(str, th, new d(str2));
        }

        default void a(String str, Throwable th, Function0<String> function0) {
            Intrinsics.checkNotNullParameter(function0, "msgBlock");
        }

        default void b(String str, Throwable th, Function0<String> function0) {
            Intrinsics.checkNotNullParameter(function0, "msgBlock");
        }

        default void e(String str, Throwable th, Function0<String> function0) {
            Intrinsics.checkNotNullParameter(function0, "msgBlock");
        }
    }

    public static final String a(Throwable th) {
        if (th != null) {
            StringBuilder sb = new StringBuilder();
            sb.append((Object) th.getMessage());
            sb.append(' ');
            StackTraceElement[] stackTrace = th.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "it.stackTrace");
            sb.append(ArraysKt.getOrNull(stackTrace, 0));
            String sb2 = sb.toString();
            if (sb2 != null) {
                return sb2;
            }
        }
        return "";
    }

    public static void b(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        f14265a.a("OliveView", (Throwable) null, function0);
    }
}
