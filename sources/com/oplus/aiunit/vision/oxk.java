package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotScratch.kt */
/* loaded from: classes10.dex */
public final class oxk extends Lambda implements Function0<String> {
    final /* synthetic */ d $photoSlot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oxk(d dVar) {
        super(0);
        this.$photoSlot = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestUnbindFromView], photoSlot=" + this.$photoSlot;
    }
}
