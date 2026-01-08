package com.oplus.aiunit.vision;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MapMaskAlphaAnimator.kt */
/* loaded from: classes8.dex */
public final class l7c {

    /* renamed from: a  reason: collision with root package name */
    public final long f6651a = 300;
    public final float b = 1.0f;
    public final float c = 0.0f;
    public final WeakReference<View> d;
    public ObjectAnimator e;
    public volatile Float f;

    /* compiled from: MapMaskAlphaAnimator.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ float $scale;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f) {
            super(0);
            this.$scale = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadAnimatorScale, animator scale: " + this.$scale;
        }
    }

    /* compiled from: MapMaskAlphaAnimator.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("loadAnimatorScale, failed to load animator scale: "));
        }
    }

    public l7c(FrameLayout frameLayout) {
        Context context;
        Intrinsics.checkNotNullParameter(frameLayout, "maskView");
        WeakReference<View> weakReference = new WeakReference<>(frameLayout);
        this.d = weakReference;
        View view = weakReference.get();
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if (context != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new m7c(this, context, null), 2, null);
        }
    }

    public final void a(Context context) {
        Float f;
        try {
            Result.Companion companion = Result.Companion;
            float f2 = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
            kg8.c("MaskAlphaAnimator", 3, new a(f2));
            f = Result.m99constructorimpl(Float.valueOf(f2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            f = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(f);
        if (r3 != null) {
            kg8.s("MaskAlphaAnimator", 3, null, new b(r3), 4);
        }
        Float valueOf = Float.valueOf(1.0f);
        if (Result.m105isFailureimpl(f)) {
            f = valueOf;
        }
        this.f = (Float) f;
    }
}
