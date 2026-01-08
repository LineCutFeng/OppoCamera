package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Environment;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AppConstants.kt */
/* loaded from: classes10.dex */
public final class j21 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f5721a = LazyKt.lazy(c.INSTANCE);
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);
    public static final Lazy c = LazyKt.lazy(g.INSTANCE);
    public static final Lazy d = LazyKt.lazy(d.INSTANCE);
    public static final Lazy e = LazyKt.lazy(e.INSTANCE);
    public static final Lazy f = LazyKt.lazy(f.INSTANCE);
    public static final Lazy g = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AppConstants.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getAbsolutePath() + "/图片转文档";
        }
    }

    /* compiled from: AppConstants.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "/DCIM/.convert_tmp_files/";
        }
    }

    /* compiled from: AppConstants.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "/DCIM/.convert_security_files/";
        }
    }

    /* compiled from: AppConstants.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            sb.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getPath());
            return vdo.a(sb, tt7.c, "Lift and shift");
        }
    }

    /* compiled from: AppConstants.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            sb.append(context.getFilesDir().getPath());
            sb.append("/stickers/");
            return sb.toString();
        }
    }

    /* compiled from: AppConstants.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getAbsolutePath() + "/Pictures to documents";
        }
    }

    /* compiled from: AppConstants.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return ".nomedia";
        }
    }

    public static final String a() {
        return (String) b.getValue();
    }

    public static final String b() {
        return (String) c.getValue();
    }
}
