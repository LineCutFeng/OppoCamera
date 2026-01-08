package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotScratch.kt */
/* loaded from: classes10.dex */
public final class pxk extends Lambda implements Function0<String> {
    final /* synthetic */ d $photoSlot;
    final /* synthetic */ axk $slotHolder;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pxk(d dVar, axk axk) {
        super(0);
        this.$photoSlot = dVar;
        this.$slotHolder = axk;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryBindSlotHolder] photoSlot=" + this.$photoSlot.b + ", slotHolder.photoSlot=" + this.$slotHolder.k();
    }
}
