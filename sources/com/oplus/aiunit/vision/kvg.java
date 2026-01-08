package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotContract.kt */
/* loaded from: classes9.dex */
public final class kvg extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $enable;
    final /* synthetic */ d $photoSlot;
    final /* synthetic */ String $reason;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kvg(boolean z, d dVar, String str) {
        super(0);
        this.$enable = z;
        this.$photoSlot = dVar;
        this.$reason = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setPhotoSlotDumpingAbility] enable = " + this.$enable + " slot = " + this.$photoSlot.b + " reason = " + this.$reason;
    }
}
