package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class ml0 extends Lambda implements Function0<String> {
    final /* synthetic */ a $albumEntry;
    final /* synthetic */ String $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ml0(a aVar, String str) {
        super(0);
        this.$albumEntry = aVar;
        this.$it = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("restoreCoverIfNeed albumName:");
        sb.append(this.$albumEntry.b);
        sb.append(", cover path:");
        return vdo.a(sb, this.$it, " is error");
    }
}
