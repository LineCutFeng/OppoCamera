package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.graphics.Insets;
import com.oplus.aiunit.vision.q91;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentLoadingViewModel.kt */
/* loaded from: classes8.dex */
public final class rnh extends Lambda implements Function0<q91> {
    final /* synthetic */ snh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rnh(snh snh) {
        super(0);
        this.this$0 = snh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final q91 invoke() {
        int i = this.this$0.h;
        Insets insets = Insets.NONE;
        Intrinsics.checkNotNullExpressionValue(insets, "NONE");
        snh snh = this.this$0;
        q91.g gVar = new q91.g(i, insets, snh.i, snh.j);
        Context context = this.this$0.c.getContext();
        snh snh2 = this.this$0;
        return new q91(context, snh2.d, snh2.f, snh2.g, gVar);
    }
}
