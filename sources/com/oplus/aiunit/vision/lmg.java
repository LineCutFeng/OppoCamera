package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class lmg extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<String, Unit> $doTransitionFinished;
    final /* synthetic */ PhotoPageTransitionManager this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lmg(PhotoPageTransitionManager photoPageTransitionManager, Function1<? super String, Unit> function1) {
        super(0);
        this.this$0 = photoPageTransitionManager;
        this.$doTransitionFinished = function1;
    }

    public static final void invoke$lambda$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "$doTransitionFinished");
        function1.invoke("onCancel");
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.c(this.this$0.e.p());
        View view = this.this$0.f13477a.getView();
        Function1<String, Unit> function1 = this.$doTransitionFinished;
        if (view != null) {
            view.post(new b21(function1, 3));
        } else {
            function1.invoke("onCancel");
        }
    }
}
