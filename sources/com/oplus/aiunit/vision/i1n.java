package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelYearAlbumSetModel.kt */
/* loaded from: classes9.dex */
public final class i1n extends vi0 {

    /* compiled from: TravelYearAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "prepareCoverItems exception, end index more album set size";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i1n(fue fue, boolean z) {
        super(fue, "/Travel/TravelYearAlbumSet", z);
        Intrinsics.checkNotNullParameter(fue, "path");
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void prepareCoverItems(int i, int i2) {
        int i3;
        int i4 = i + i2;
        wmc mediaSet = getMediaSet();
        if (mediaSet != null) {
            i3 = mediaSet.q();
        } else {
            i3 = 0;
        }
        if (i4 <= i3) {
            wmc mediaSet2 = getMediaSet();
            Intrinsics.checkNotNull(mediaSet2, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.travel.set.TravelYearAlbumSet");
            ((h1n) mediaSet2).j0(i, i2);
            return;
        }
        kg8.H("TravelYearAlbumSetModel", 3, a.INSTANCE);
    }
}
