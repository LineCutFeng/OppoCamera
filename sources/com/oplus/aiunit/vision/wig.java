package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.cast.action.CastSlideTo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageCastingManager.kt */
/* loaded from: classes8.dex */
public final class wig extends Lambda implements Function0<String> {
    final /* synthetic */ CastSlideTo $castSlideTo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wig(CastSlideTo castSlideTo) {
        super(0);
        this.$castSlideTo = castSlideTo;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifySlotChanged] castSlideTo=" + this.$castSlideTo;
    }
}
