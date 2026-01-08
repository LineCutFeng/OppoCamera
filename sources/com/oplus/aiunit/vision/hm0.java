package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.a;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncUtil.kt */
/* loaded from: classes9.dex */
public final class hm0 extends Lambda implements Function1<a, Boolean> {
    final /* synthetic */ int $shortcutAlbumId;
    final /* synthetic */ ArrayList<a> $tempOrderedAlbums;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hm0(int i, ArrayList<a> arrayList) {
        super(1);
        this.$shortcutAlbumId = i;
        this.$tempOrderedAlbums = arrayList;
    }

    public final Boolean invoke(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "shortcutAlbum");
        boolean z = aVar.f13970a == this.$shortcutAlbumId;
        if (z) {
            this.$tempOrderedAlbums.add(aVar);
        }
        return Boolean.valueOf(z);
    }
}
