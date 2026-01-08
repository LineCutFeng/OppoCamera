package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotContract.kt */
/* loaded from: classes9.dex */
public final class cvg extends Lambda implements Function0<String> {
    final /* synthetic */ yug this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cvg(yug yug) {
        super(0);
        this.this$0 = yug;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onCurrentSlotPanelAnimateEnd] slot=");
        d p = this.this$0.p();
        sb.append(p != null ? Integer.valueOf(p.b) : null);
        sb.append(" isTransitionExpand=");
        sb.append(this.this$0.s());
        return sb.toString();
    }
}
