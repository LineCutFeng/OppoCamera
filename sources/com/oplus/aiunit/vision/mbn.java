package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsVideoFx;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoAdjustEditorImpl.kt */
/* loaded from: classes10.dex */
public final class mbn extends Lambda implements Function1<NvsVideoFx, Unit> {
    public static final mbn INSTANCE = new mbn();

    public mbn() {
        super(1);
    }

    public final void invoke(NvsVideoFx nvsVideoFx) {
        Intrinsics.checkNotNullParameter(nvsVideoFx, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NvsVideoFx nvsVideoFx) {
        invoke(nvsVideoFx);
        return Unit.INSTANCE;
    }
}
