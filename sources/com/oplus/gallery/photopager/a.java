package com.oplus.gallery.photopager;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPager.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ int $count;
    final /* synthetic */ int $startSlot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i, int i2) {
        super(0);
        this.$startSlot = i;
        this.$count = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onSlotBatchChanged] startSlot: " + this.$startSlot + ", count: " + this.$count;
    }
}
