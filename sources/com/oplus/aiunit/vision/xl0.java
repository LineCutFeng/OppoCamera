package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.b;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class xl0 extends Lambda implements Function1<b, Boolean> {
    final /* synthetic */ List<b> $localBuckets;
    final /* synthetic */ List<b> $updateBuckets;

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<b, Boolean> {
        final /* synthetic */ b $cacheBucket;
        final /* synthetic */ List<b> $updateBuckets;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar, List<b> list) {
            super(1);
            this.$cacheBucket = bVar;
            this.$updateBuckets = list;
        }

        public final Boolean invoke(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "it");
            boolean z = this.$cacheBucket.f13971a == bVar.f13971a;
            if (z) {
                this.$updateBuckets.add(bVar);
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xl0(List<b> list, List<b> list2) {
        super(1);
        this.$localBuckets = list;
        this.$updateBuckets = list2;
    }

    public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public final Boolean invoke(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "cacheBucket");
        return Boolean.valueOf(this.$localBuckets.removeIf(new yai(new a(bVar, this.$updateBuckets), 1)));
    }
}
