package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionAdapter.kt */
/* loaded from: classes9.dex */
public final class slg extends Lambda implements Function0<Unit> {
    final /* synthetic */ o6f $adapter;
    final /* synthetic */ Rect $focusItemRect;
    final /* synthetic */ plg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public slg(plg plg, Rect rect, o6f o6f) {
        super(0);
        this.this$0 = plg;
        this.$focusItemRect = rect;
        this.$adapter = o6f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        wy4 A = this.this$0.A(this.$focusItemRect);
        o6f o6f = this.$adapter;
        evh evh = this.this$0.m;
        if (evh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewTransition");
            evh = null;
        }
        o6f.b(evh.d(), A, this.this$0.B());
    }
}
