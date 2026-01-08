package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: PropertyCompat.kt */
/* loaded from: classes10.dex */
public final class j7i {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f5791a = LazyKt.lazy(e.INSTANCE);
    public static final Lazy b = LazyKt.lazy(d.INSTANCE);
    public static final Lazy c = LazyKt.lazy(f.INSTANCE);
    public static final Lazy d = LazyKt.lazy(b.INSTANCE);
    public static final Lazy e = LazyKt.lazy(c.INSTANCE);
    public static final Lazy f = LazyKt.lazy(a.INSTANCE);

    /* compiled from: PropertyCompat.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            l7i a2 = j7i.a();
            a2.getClass();
            return Boolean.valueOf((StringsKt__StringsJVMKt.equals(GalleryOpenProvider.STRING_TRUE, l7i.a(a2, "persist.sys.assert.panic"), true)) || (StringsKt__StringsJVMKt.equals(GalleryOpenProvider.STRING_TRUE, l7i.a(a2, "persist.sys.assert.enable"), true)));
        }
    }

    /* compiled from: PropertyCompat.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            l7i a2 = j7i.a();
            a2.getClass();
            return l7i.a(a2, "ro.build.version.release");
        }
    }

    /* compiled from: PropertyCompat.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            j7i.a().getClass();
            String b = pg2.b();
            return b == null ? "V3.0.0" : b;
        }
    }

    /* compiled from: PropertyCompat.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            l7i a2 = j7i.a();
            a2.getClass();
            return l7i.a(a2, "ro.product.name");
        }
    }

    /* compiled from: PropertyCompat.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<l7i> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final l7i invoke() {
            return l7i.f6652a;
        }
    }

    /* compiled from: PropertyCompat.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            l7i a2 = j7i.a();
            a2.getClass();
            return l7i.a(a2, HeaderInfoHelper.RO_BUILD_ID);
        }
    }

    public static final l7i a() {
        return (l7i) f5791a.getValue();
    }
}
