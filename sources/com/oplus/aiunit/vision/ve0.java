package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumDataCacheManager.kt */
/* loaded from: classes8.dex */
public final class ve0 extends Lambda implements Function1<String, v2a> {
    final /* synthetic */ Function0<v2a> $creator;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function0<? extends com.oplus.aiunit.vision.v2a> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ve0(Function0<? extends v2a> function0) {
        super(1);
        this.$creator = function0;
    }

    public final v2a invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return this.$creator.invoke();
    }
}
