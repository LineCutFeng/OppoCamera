package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CacheCleanUpTask.kt */
@SourceDebugExtension({"SMAP\nCacheCleanUpTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheCleanUpTask.kt\ncom/oplus/gallery/foundation/cache/diskcache/cleanup/CacheCleanUpTask$performCacheCleanUp$1$1\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,123:1\n29#2:124\n*S KotlinDebug\n*F\n+ 1 CacheCleanUpTask.kt\ncom/oplus/gallery/foundation/cache/diskcache/cleanup/CacheCleanUpTask$performCacheCleanUp$1$1\n*L\n110#1:124\n*E\n"})
/* loaded from: classes9.dex */
public final class wt2 extends Lambda implements Function0<String> {
    final /* synthetic */ tt7 $cacheFileToClean;
    final /* synthetic */ long $cleanUpCost;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wt2(long j, tt7 tt7) {
        super(0);
        this.$cleanUpCost = j;
        this.$cacheFileToClean = tt7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[performCacheCleanUp] cost ");
        sb.append(this.$cleanUpCost);
        sb.append(" ms for cleaning up file cache: ");
        String o = this.$cacheFileToClean.o();
        Intrinsics.checkNotNullExpressionValue(o, "getPath(...)");
        sb.append(Uri.parse(o));
        return sb.toString();
    }
}
