package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class il0 extends Lambda implements Function0<String> {
    final /* synthetic */ long $queryTime;
    final /* synthetic */ a $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public il0(long j, a aVar) {
        super(0);
        this.$queryTime = j;
        this.$this_apply = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("queryVirtualAlbumFromLocalMedia: cost=");
        long j = this.$queryTime;
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - j);
        sb.append(' ');
        sb.append(this.$this_apply);
        return sb.toString();
    }
}
