package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotScratch.kt */
/* loaded from: classes10.dex */
public final class rxk extends Lambda implements Function0<String> {
    final /* synthetic */ String $reason;
    final /* synthetic */ axk $slotHolder;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rxk(String str, axk axk) {
        super(0);
        this.$reason = str;
        this.$slotHolder = axk;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.$reason);
        sb.append(".tryUnbindSlotHolder] photoSlot=");
        d k = this.$slotHolder.k();
        sb.append(k != null ? Integer.valueOf(k.b) : null);
        sb.append(", slotHolder=");
        sb.append(this.$slotHolder.k());
        return sb.toString();
    }
}
