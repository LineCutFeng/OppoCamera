package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: VideoTypeUtils.kt */
/* loaded from: classes11.dex */
public final class bkn extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $videoEditorType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bkn(Ref.IntRef intRef) {
        super(0);
        this.$videoEditorType = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getVideoEditorType, videoEditorType: " + this.$videoEditorType.element;
    }
}
