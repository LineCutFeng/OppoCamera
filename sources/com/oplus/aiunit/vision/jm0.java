package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncUtil.kt */
/* loaded from: classes9.dex */
public final class jm0 extends Lambda implements Function0<String> {
    final /* synthetic */ List<Object> $albums;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jm0(List<Object> list) {
        super(0);
        this.$albums = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$albums, new StringBuilder("sortAlbumsByCover: album not need sort, size="));
    }
}
