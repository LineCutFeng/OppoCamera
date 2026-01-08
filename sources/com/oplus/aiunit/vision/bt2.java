package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheAlbumHelper.kt */
/* loaded from: classes8.dex */
public final class bt2 extends Lambda implements Function0<String> {
    final /* synthetic */ a $entry;
    final /* synthetic */ String $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bt2(String str, a aVar) {
        super(0);
        this.$it = str;
        this.$entry = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "ensureDBCoverValid: cover invalid " + hma.l(this.$it) + ' ' + this.$entry;
    }
}
