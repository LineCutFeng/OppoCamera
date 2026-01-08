package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class fmg extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoPageTransitionManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fmg(PhotoPageTransitionManager photoPageTransitionManager) {
        super(0);
        this.this$0 = photoPageTransitionManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoPageTransitionManager photoPageTransitionManager = this.this$0;
        evh evh = photoPageTransitionManager.b;
        float f = evh.c;
        float g = evh.e.g();
        photoPageTransitionManager.e.u((g * (evh.d - f)) + f);
    }
}
