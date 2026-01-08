package com.oplus.aiunit.vision;

import android.view.Surface;
import com.oplus.gallery.cobox.codec.frameprovider.impl.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class rfn extends Lambda implements Function0<String> {
    final /* synthetic */ i this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rfn(i iVar) {
        super(0);
        this.this$0 = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Surface surface = this.this$0.E;
        if (surface == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surface");
            surface = null;
        }
        boolean isValid = surface.isValid();
        long j = this.this$0.s;
        return "[onDrainOutputBuffer] first frame decoded, surface:" + isValid + ", firstFramePts: " + j;
    }
}
