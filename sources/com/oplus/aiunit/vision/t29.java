package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisAddPhotoViewModel.kt */
/* loaded from: classes10.dex */
public final class t29 extends Lambda implements Function1<List<dxf>, Unit> {
    final /* synthetic */ int $invalidImageCount;
    final /* synthetic */ GifSynthesisAddPhotoViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t29(GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel, int i) {
        super(1);
        this.this$0 = gifSynthesisAddPhotoViewModel;
        this.$invalidImageCount = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<dxf> list) {
        invoke(list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<dxf> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        this.this$0.b.setValue(list);
        int i = this.$invalidImageCount;
        if (i != 0) {
            this.this$0.c.setValue(Integer.valueOf(i));
        }
    }
}
