package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.util.R$array;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AppConstants.kt */
/* loaded from: classes10.dex */
public final class k21 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f6130a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AppConstants.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return y11.a(qxi.i(R$array.permission_component_safe, context));
        }
    }
}
