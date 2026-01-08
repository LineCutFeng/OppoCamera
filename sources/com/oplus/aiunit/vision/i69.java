package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GifSynthesisViewModel.kt */
/* loaded from: classes10.dex */
public final class i69 extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ long $timeMs;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i69(GifSynthesisViewModel gifSynthesisViewModel, long j) {
        super(1);
        this.this$0 = gifSynthesisViewModel;
        this.$timeMs = j;
    }

    public final void invoke(Bitmap bitmap) {
        kg8.o("GifSynthesisViewModel", "updatePreviewResDataFromPath, onSuccess", null);
        GifSynthesisViewModel gifSynthesisViewModel = this.this$0;
        long j = this.$timeMs;
        gifSynthesisViewModel.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(gifSynthesisViewModel, Dispatchers.getIO(), null, new x59(gifSynthesisViewModel, j, null), 2, null);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke(bitmap);
        return Unit.INSTANCE;
    }
}
