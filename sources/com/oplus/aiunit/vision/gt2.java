package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheAlbumHelper.kt */
/* loaded from: classes8.dex */
public final class gt2 extends Lambda implements Function0<String> {
    final /* synthetic */ String $coverPath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gt2(String str) {
        super(0);
        this.$coverPath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return q62.a(que.b, this.$coverPath, new StringBuilder("makeAlbumPathByCover: invalid bucket id "));
    }
}
