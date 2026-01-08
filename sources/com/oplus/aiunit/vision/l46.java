package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class l46 extends Lambda implements Function1<AlbumViewData, Boolean> {
    public static final l46 INSTANCE = new l46();

    public l46() {
        super(1);
    }

    public final Boolean invoke(AlbumViewData albumViewData) {
        boolean z = true;
        if (!(albumViewData != null && albumViewData.getAlbumId() == pr4.u()) || !(albumViewData instanceof MediaAlbumViewData)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
