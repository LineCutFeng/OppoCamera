package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.a;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheAlbumHelper.kt */
/* loaded from: classes8.dex */
public final class qt2 extends Lambda implements Function0<String> {
    final /* synthetic */ int $insertPosition;
    final /* synthetic */ int $orderedPosition;
    final /* synthetic */ List<a> $sameOrderList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qt2(int i, int i2, List<a> list) {
        super(0);
        this.$insertPosition = i;
        this.$orderedPosition = i2;
        this.$sameOrderList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[updateOrderedSubPosition] update insertPosition=");
        sb.append(this.$insertPosition);
        sb.append(" order=");
        sb.append(this.$orderedPosition);
        sb.append(" size=");
        return dic.a(this.$sameOrderList, sb);
    }
}
