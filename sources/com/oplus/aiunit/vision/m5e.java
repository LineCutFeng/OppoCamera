package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class m5e extends Lambda implements Function0<String> {
    final /* synthetic */ w3e $bean;
    final /* synthetic */ npd $olivePhoto;
    final /* synthetic */ t6e $videoRecordFromStack;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m5e(w3e w3e, t6e t6e, npd npd) {
        super(0);
        this.$bean = w3e;
        this.$videoRecordFromStack = t6e;
        this.$olivePhoto = npd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyRecoverData] bean=" + this.$bean + " oliveVideoRecord=" + this.$videoRecordFromStack + " olivePhoto=" + this.$olivePhoto;
    }
}
