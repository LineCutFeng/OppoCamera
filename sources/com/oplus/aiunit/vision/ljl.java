package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.GestureType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextSelectionLayout.kt */
/* loaded from: classes8.dex */
public final class ljl extends Lambda implements Function0<String> {
    final /* synthetic */ GestureType $gestureType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ljl(GestureType gestureType) {
        super(0);
        this.$gestureType = gestureType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "processShowTextToolConditionsAfterLeft set event consumed gestureType=" + this.$gestureType;
    }
}
