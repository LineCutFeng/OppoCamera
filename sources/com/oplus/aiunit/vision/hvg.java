package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotContract.kt */
/* loaded from: classes9.dex */
public final class hvg extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isHdrVideo;
    final /* synthetic */ boolean $isThumbVisible;
    final /* synthetic */ d $photoSlot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hvg(d dVar, boolean z, boolean z2) {
        super(0);
        this.$photoSlot = dVar;
        this.$isThumbVisible = z;
        this.$isHdrVideo = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<onVideoPrepared> photoSlot=");
        sb.append(this.$photoSlot);
        sb.append(" isThumbVisible=");
        sb.append(this.$isThumbVisible);
        sb.append(" isHdrVideo=");
        return lg2.c(sb, this.$isHdrVideo, ' ');
    }
}
