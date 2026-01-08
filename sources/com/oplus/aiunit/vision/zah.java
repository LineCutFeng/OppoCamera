package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PlaceHolderAlbumSetModel.kt */
/* loaded from: classes9.dex */
public final class zah extends vi0 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zah(fue fue) {
        super("", false, 2, null);
        Intrinsics.checkNotNullParameter(fue, "path");
        setMediaSet(j45.h(fue));
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final int getCount() {
        if (getMediaSet() == null) {
            return 0;
        }
        return 1;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final List<wmc> getItems(int i, int i2) {
        List<wmc> listOf;
        if (i < 0 || i >= 1 || i2 > 1) {
            return CollectionsKt.emptyList();
        }
        wmc mediaSet = getMediaSet();
        if (mediaSet == null || (listOf = CollectionsKt.listOf(mediaSet)) == null) {
            return CollectionsKt.emptyList();
        }
        return listOf;
    }
}
