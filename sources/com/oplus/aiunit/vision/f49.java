package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisPreviewUIController.kt */
/* loaded from: classes10.dex */
public final class f49 extends Lambda implements Function0<Unit> {
    final /* synthetic */ GifSynthesisViewModel $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f49(GifSynthesisViewModel gifSynthesisViewModel) {
        super(0);
        this.$this_apply = gifSynthesisViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$this_apply.c0(true, true);
    }
}
