package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisAddPhotoViewModel.kt */
/* loaded from: classes10.dex */
public final class w29 extends Lambda implements Function1<Throwable, Unit> {
    public static final w29 INSTANCE = new w29();

    public w29() {
        super(1);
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
        kg8.o("GifSynthesisAddPhotoViewModel", "decodeSelectionCShotPhoto error it " + th, null);
    }
}
