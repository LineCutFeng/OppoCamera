package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisViewModel.kt */
/* loaded from: classes10.dex */
public final class g69 extends Lambda implements Function1<sxi, Unit> {
    final /* synthetic */ fue $path;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g69(GifSynthesisViewModel gifSynthesisViewModel, fue fue) {
        super(1);
        this.this$0 = gifSynthesisViewModel;
        this.$path = fue;
    }

    public final void invoke(sxi sxi) {
        kg8.o("GifSynthesisViewModel", "updatePreviewResDataFromPath, onSuccess", null);
        GifSynthesisViewModel.F(this.this$0, this.$path);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(sxi sxi) {
        invoke(sxi);
        return Unit.INSTANCE;
    }
}
