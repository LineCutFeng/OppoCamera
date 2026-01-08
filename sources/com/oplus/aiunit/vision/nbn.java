package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsVideoFx;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoAdjustEditorImpl.kt */
/* loaded from: classes10.dex */
public final class nbn extends Lambda implements Function1<NvsVideoFx, Unit> {
    public static final nbn INSTANCE = new nbn();

    public nbn() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NvsVideoFx nvsVideoFx) {
        invoke(nvsVideoFx);
        return Unit.INSTANCE;
    }

    public final void invoke(NvsVideoFx nvsVideoFx) {
        Intrinsics.checkNotNullParameter(nvsVideoFx, "it");
        nvsVideoFx.setBooleanVal(Const.NVE_KEY_ADJUSTMENT_VIDEO_MODE, true);
    }
}
