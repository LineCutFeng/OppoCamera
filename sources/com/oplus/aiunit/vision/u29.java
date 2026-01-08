package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisAddPhotoViewModel.kt */
/* loaded from: classes10.dex */
public final class u29 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ int $invalidImageCount;
    final /* synthetic */ GifSynthesisAddPhotoViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u29(int i, GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel) {
        super(1);
        this.$invalidImageCount = i;
        this.this$0 = gifSynthesisAddPhotoViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke(th);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "it");
        kg8.o("GifSynthesisAddPhotoViewModel", "decodeAllSelectionPhoto error it " + th, null);
        int i = this.$invalidImageCount;
        if (i != 0) {
            this.this$0.c.setValue(Integer.valueOf(i));
        }
    }
}
