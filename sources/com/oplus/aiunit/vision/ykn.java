package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.cln;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoWatermarkEditorImpl.kt */
/* loaded from: classes10.dex */
public final class ykn extends Lambda implements Function0<String> {
    final /* synthetic */ cln.a $currentEffect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ykn(cln.a aVar) {
        super(0);
        this.$currentEffect = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        cln.a aVar = this.$currentEffect;
        return "scaleEffectIfNeed currentEffect:" + aVar.b + ' ' + aVar.d + ' ' + aVar.c;
    }
}
