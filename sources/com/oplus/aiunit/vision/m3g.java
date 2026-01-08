package com.oplus.aiunit.vision;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: PhotoMenuCShotActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuCShotActionRule", f = "PhotoMenuCShotActionRule.kt", i = {}, l = {271}, m = "getThumbnailBinder", n = {}, s = {})
/* loaded from: classes8.dex */
public final class m3g extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ o3g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m3g(o3g o3g, Continuation<? super m3g> continuation) {
        super(continuation);
        this.this$0 = o3g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return o3g.r(this.this$0, this);
    }
}
