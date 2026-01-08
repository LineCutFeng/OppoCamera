package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class n46 extends Lambda implements Function1<AlbumViewData, Boolean> {
    public static final n46 INSTANCE = new n46();

    public n46() {
        super(1);
    }

    public final Boolean invoke(AlbumViewData albumViewData) {
        boolean z = true;
        if (!(albumViewData != null && albumViewData.getAlbumId() == pr4.s()) || !(albumViewData instanceof MediaAlbumViewData)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
