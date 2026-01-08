package com.oplus.aiunit.vision;

import com.coui.appcompat.checkbox.COUICheckBox;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class gak extends Lambda implements Function1<opj, Unit> {
    final /* synthetic */ ShareViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gak(ShareViewBinding shareViewBinding) {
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
            boolean z = opj.f8156a.b;
            kpj.v = z;
            COUICheckBox cOUICheckBox = kpj.q;
            if (cOUICheckBox != null) {
                cOUICheckBox.setChecked(z);
            }
        }
        kpj kpj2 = shareViewBinding.j;
        if (kpj2 != null) {
            boolean z2 = opj.b.b;
            kpj2.w = z2;
            COUICheckBox cOUICheckBox2 = kpj2.r;
            if (cOUICheckBox2 != null) {
                cOUICheckBox2.setChecked(z2);
            }
        }
    }
}
