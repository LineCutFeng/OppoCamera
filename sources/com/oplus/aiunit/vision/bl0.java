package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class bl0 extends Lambda implements Function0<String> {
    final /* synthetic */ a $loadedAlbum;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bl0(a aVar) {
        super(0);
        this.$loadedAlbum = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "mergeAndRemoveOrderedAlbums: duplicate:" + this.$loadedAlbum;
    }
}
