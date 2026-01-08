package com.oplus.aiunit.vision;

import android.database.Cursor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class hl0 extends Lambda implements Function0<String> {
    final /* synthetic */ Cursor $cursor;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hl0(Cursor cursor) {
        super(0);
        this.$cursor = cursor;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "queryVirtualAlbumFromLocalMedia local is empty or open db fail! " + this.$cursor;
    }
}
