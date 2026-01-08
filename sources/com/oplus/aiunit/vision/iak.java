package com.oplus.aiunit.vision;

import com.coui.appcompat.checkbox.COUICheckBox;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class iak extends Lambda implements Function1<cn4, Unit> {
    final /* synthetic */ ShareViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iak(ShareViewBinding shareViewBinding) {
        super(1);
        this.this$0 = shareViewBinding;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(cn4 cn4) {
        invoke(cn4);
        return Unit.INSTANCE;
    }

    public final void invoke(cn4 cn4) {
        ShareViewBinding shareViewBinding = this.this$0;
        Intrinsics.checkNotNull(cn4);
        kpj kpj = shareViewBinding.j;
        if (kpj != null) {
            boolean z = cn4.b;
            kpj.y = z;
            COUICheckBox cOUICheckBox = kpj.t;
            if (cOUICheckBox != null) {
                cOUICheckBox.setChecked(z);
            }
        }
    }
}
