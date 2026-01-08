package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetAlbumSet.kt */
/* loaded from: classes8.dex */
public final class fye extends Lambda implements Function0<String> {
    final /* synthetic */ int $count;
    final /* synthetic */ int $size;
    final /* synthetic */ int $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fye(int i, int i2, int i3) {
        super(0);
        this.$start = i;
        this.$count = i2;
        this.$size = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "prepareCoverItems out of range. start:" + this.$start + ", count:" + this.$count + ", size:" + this.$size;
    }
}
