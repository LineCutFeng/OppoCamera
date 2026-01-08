package com.oplus.aiunit.vision;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: PhotoSlotLoadingProxy.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoSlotLoadingProxy", f = "PhotoSlotLoadingProxy.kt", i = {0, 0, 0, 0}, l = {289}, m = "setSlotThumbnail", n = {"this", "reply", "itemViewData", "$this$setSlotThumbnail_u24lambda_u240"}, s = {"L$0", "L$1", "L$2", "L$4"})
/* loaded from: classes9.dex */
public final class hwg extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ vvg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hwg(vvg vvg, Continuation<? super hwg> continuation) {
        super(continuation);
        this.this$0 = vvg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return vvg.e(this.this$0, null, null, this);
    }
}
