package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseShortcutRVSection.kt */
/* loaded from: classes8.dex */
public final class aw1 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<String, String> $map;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aw1(Map<String, String> map) {
        super(0);
        this.$map = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "trackAlbumSetSortByAlbumType typeCnt=" + ydb.h(this.$map);
    }
}
