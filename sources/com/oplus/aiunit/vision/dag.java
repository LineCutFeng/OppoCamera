package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: PhotoMenuGifActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuGifActionRule", f = "PhotoMenuGifActionRule.kt", i = {0, 0}, l = {PsExtractor.VIDEO_STREAM_MASK}, m = "doPrepareGifSynthesisEditParamForOlive", n = {"this", "mediaItem"}, s = {"L$0", "L$1"})
/* loaded from: classes8.dex */
public final class dag extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ gag this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dag(gag gag, Continuation<? super dag> continuation) {
        super(continuation);
        this.this$0 = gag;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return gag.t(this.this$0, null, this);
    }
}
