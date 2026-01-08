package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;

/* compiled from: GifPhotoAddEditorUIController.kt */
/* loaded from: classes10.dex */
public final class k29 extends Lambda implements Function1<List<? extends GifSynthesisDataManager.b>, Job> {
    final /* synthetic */ GifSynthesisDataManager $gifSynthesisManager;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k29(GifSynthesisDataManager gifSynthesisDataManager) {
        super(1);
        this.$gifSynthesisManager = gifSynthesisDataManager;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Job invoke(List<? extends GifSynthesisDataManager.b> list) {
        return invoke((List<GifSynthesisDataManager.b>) list);
    }

    public final Job invoke(List<GifSynthesisDataManager.b> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        return GifSynthesisViewModel.X(this.$gifSynthesisManager.b(), OperateMode.EDIT, list, 0, null, null, 16);
    }
}
