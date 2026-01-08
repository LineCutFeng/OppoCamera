package com.oplus.aiunit.vision;

import com.oplus.gallery.sharepage.view.ShareViewBinding;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class eak extends Lambda implements Function1<opj, Unit> {
    final /* synthetic */ ShareViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eak(ShareViewBinding shareViewBinding) {
        super(1);
        this.this$0 = shareViewBinding;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(opj opj) {
        invoke(opj);
        return Unit.INSTANCE;
    }

    public final void invoke(opj opj) {
        ShareViewBinding shareViewBinding = this.this$0;
        Intrinsics.checkNotNull(opj);
        kpj kpj = shareViewBinding.j;
        if (kpj != null) {
            kpj.b(opj.f8156a, opj.b, opj.c, opj.d);
        }
    }
}
