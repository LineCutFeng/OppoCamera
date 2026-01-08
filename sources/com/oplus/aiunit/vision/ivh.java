package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewVM.kt */
/* loaded from: classes10.dex */
public final class ivh extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<z86, Unit> $imagePack;
    final /* synthetic */ gvh this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.z86, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ivh(gvh gvh, Function1<? super z86, Unit> function1) {
        super(0);
        this.this$0 = gvh;
        this.$imagePack = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        gvh gvh = this.this$0;
        Lazy<Boolean> lazy = gvh.W0;
        xpa xpa = gvh.c;
        if (xpa != null) {
            han.j(xpa, "OperatingVM/ImagePack", this.$imagePack);
        }
    }
}
