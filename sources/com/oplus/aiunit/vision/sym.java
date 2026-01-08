package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mxm;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class sym extends Lambda implements Function0<String> {
    final /* synthetic */ mxm.b $entry;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sym(mxm.b bVar) {
        super(0);
        this.$entry = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadTravelAlbumDetail, travelItem is null, path:" + this.$entry.c;
    }
}
