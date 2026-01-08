package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: TravelAlbumModel.kt */
/* loaded from: classes9.dex */
public final class cwm extends dh0 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cwm(fue fue, boolean z) {
        super(fue, "/Travel/TravelAlbum", z);
        Intrinsics.checkNotNullParameter(fue, "path");
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final String getDescription() {
        if (!(getMediaSet() instanceof wvm)) {
            return "";
        }
        shc mediaSet = getMediaSet();
        Intrinsics.checkNotNull(mediaSet, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.travel.set.TravelAlbum");
        long j = ((wvm) mediaSet).A;
        shc mediaSet2 = getMediaSet();
        Intrinsics.checkNotNull(mediaSet2, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.travel.set.TravelAlbum");
        String s = uam.s(j, ((wvm) mediaSet2).B);
        Intrinsics.checkNotNullExpressionValue(s, "getTravelDateRange(...)");
        return s;
    }
}
