package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.photo_page.ui.section.details.collaborator.contract.PanelContractEffectState;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DecorationViewsContract.kt */
/* loaded from: classes9.dex */
public final class n6i {

    /* renamed from: a  reason: collision with root package name */
    public boolean f7459a;
    public boolean b;
    public float c;
    public Function1<? super PanelContractEffectState, Unit> d;
    public final Lazy e = LazyKt.lazy(b.INSTANCE);
    public final Lazy f = LazyKt.lazy(a.INSTANCE);

    /* compiled from: DecorationViewsContract.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            float f = (float) 70;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf((int) (f * context.getResources().getDisplayMetrics().density));
        }
    }

    /* compiled from: DecorationViewsContract.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            float f = (float) 70;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf((int) (f * context.getResources().getDisplayMetrics().density));
        }
    }
}
