package com.oplus.gallery.basebiz.transition;

import android.view.View;
import com.oplus.aiunit.vision.fmk;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class o extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoPageTransitionManager this$0;

    /* compiled from: PhotoPageTransitionManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoPageTransitionManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoPageTransitionManager photoPageTransitionManager) {
            super(0);
            this.this$0 = photoPageTransitionManager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.e.m(true);
            PhotoPageTransitionManager photoPageTransitionManager = this.this$0;
            photoPageTransitionManager.f = PhotoPageTransitionManager.a.EXIT_FINISHED;
            photoPageTransitionManager.e.e();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o(PhotoPageTransitionManager photoPageTransitionManager) {
        super(0);
        this.this$0 = photoPageTransitionManager;
    }

    public static final void invoke$lambda$0(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "$doWhenEnd");
        function0.invoke();
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.c(this.this$0.e.p());
        a aVar = new a(this.this$0);
        View view = this.this$0.f13477a.getView();
        if (view != null) {
            view.post(new fmk(aVar, 2));
        } else {
            aVar.invoke();
        }
    }
}
