package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheAlbumBackupRestore.kt */
/* loaded from: classes8.dex */
public final class fs2 extends Lambda implements Function1<hh0, Boolean> {
    final /* synthetic */ Set<Integer> $infoIds;
    final /* synthetic */ List<hh0> $oldAlbumsBeforeMore;
    final /* synthetic */ ns2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fs2(Set<Integer> set, ns2 ns2, List<hh0> list) {
        super(1);
        this.$infoIds = set;
        this.this$0 = ns2;
        this.$oldAlbumsBeforeMore = list;
    }

    public final Boolean invoke(hh0 hh0) {
        Intrinsics.checkNotNullParameter(hh0, "newAlbum");
        boolean contains = this.$infoIds.contains(Integer.valueOf(hh0.c()));
        if (contains) {
            ns2.b(this.this$0, hh0, this.$oldAlbumsBeforeMore);
        }
        return Boolean.valueOf(contains);
    }
}
