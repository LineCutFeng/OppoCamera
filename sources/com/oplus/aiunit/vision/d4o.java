package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WindowLoadingStrategy.kt */
/* loaded from: classes10.dex */
public final class d4o extends Lambda implements Function0<String> {
    final /* synthetic */ d $photoSlot;
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d4o(int i, d dVar) {
        super(0);
        this.$position = i;
        this.$photoSlot = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[destroyStateMachineIfNeed] position=" + this.$position + ", photoSlot=" + this.$photoSlot + ", isViewBind=" + this.$photoSlot.s + ", isSlidingWindowBind=" + this.$photoSlot.t;
    }
}
