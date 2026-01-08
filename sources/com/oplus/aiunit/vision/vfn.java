package com.oplus.aiunit.vision;

import android.os.Message;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class vfn extends Lambda implements Function1<Message, Unit> {
    public static final vfn INSTANCE = new vfn();

    public vfn() {
        super(1);
    }

    public final void invoke(Message message) {
        Intrinsics.checkNotNullParameter(message, "$this$null");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Message message) {
        invoke(message);
        return Unit.INSTANCE;
    }
}
