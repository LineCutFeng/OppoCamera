package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: PlaybackContract.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class xbh extends AdaptedFunctionReference implements Function2<jj5, Continuation<? super Unit>, Object>, SuspendFunction {
    public xbh(Object obj) {
        super(2, obj, ubh.class, "updateFocusViewData", "updateFocusViewData(Lcom/oplus/gallery/photo_page/viewmodel/dataloading/DiffedPhotoItemViewData;)V", 4);
    }

    public final Object invoke(jj5 jj5, Continuation<? super Unit> continuation) {
        ubh ubh = (ubh) this.receiver;
        ubh.getClass();
        qi8.b("PlaybackContract.focusSlotViewData", new bch(ubh, jj5));
        return Unit.INSTANCE;
    }
}
