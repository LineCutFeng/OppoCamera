package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotScratch.kt */
/* loaded from: classes10.dex */
public final class nxk extends Lambda implements Function0<String> {
    final /* synthetic */ d $photoSlot;
    final /* synthetic */ int $slot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nxk(int i, d dVar) {
        super(0);
        this.$slot = i;
        this.$photoSlot = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestUnbindFromSlidingWindow] position=" + this.$slot + ", photoSlot=" + this.$photoSlot;
    }
}
