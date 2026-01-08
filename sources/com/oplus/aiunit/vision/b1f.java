package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetGroupAlbumSet.kt */
/* loaded from: classes8.dex */
public final class b1f extends Lambda implements Function0<String> {
    final /* synthetic */ int $count;
    final /* synthetic */ int $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b1f(int i, int i2) {
        super(0);
        this.$start = i;
        this.$count = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getFilterEmptyGroupSubMediaSet exception, start:" + this.$start + " count:" + this.$count;
    }
}
