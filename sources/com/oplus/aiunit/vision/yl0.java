package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.b;
import com.oplus.gallery.foundation.database.trigger.operator.entry.UseType;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class yl0 extends Lambda implements Function1<b, Boolean> {
    final /* synthetic */ List<b> $updateBuckets;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yl0(List<b> list) {
        super(1);
        this.$updateBuckets = list;
    }

    public final Boolean invoke(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "it");
        this.$updateBuckets.add(new dge(bVar.f13971a, UseType.INSERT, bVar));
        return Boolean.TRUE;
    }
}
