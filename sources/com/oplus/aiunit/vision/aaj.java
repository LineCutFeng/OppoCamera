package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.IInterface;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SafeBoxWrapper.kt */
/* loaded from: classes8.dex */
public final class aaj {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f1841a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: SafeBoxWrapper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<gv1<? extends IInterface>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gv1<? extends IInterface> invoke() {
            return pg2.a() > 21 ? new com.oplus.encryption.a() : new com.coloros.encryption.a();
        }
    }

    public static boolean a() {
        pka b = b();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return b.a(context);
    }

    public static pka b() {
        return (pka) f1841a.getValue();
    }

    public static boolean c(Uri uri) {
        String str;
        if (uri != null) {
            str = uri.getAuthority();
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "com.oplus.encryption");
    }

    public static void d() {
        pka b = b();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        b.e(context);
    }
}
