package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pyn;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkReadUtil.kt */
/* loaded from: classes10.dex */
public final class ryn extends Lambda implements Function0<String> {
    final /* synthetic */ pyn.h $deviceStruct;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ryn(pyn.h hVar) {
        super(0);
        this.$deviceStruct = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getDevice] The watermark data has been corrupted,so initialize it. Disordered device name is " + this.$deviceStruct.b().b;
    }
}
