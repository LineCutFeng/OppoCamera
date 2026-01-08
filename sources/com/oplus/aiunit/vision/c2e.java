package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveSection.kt */
/* loaded from: classes10.dex */
public final class c2e extends Lambda implements Function0<String> {
    final /* synthetic */ List<pqd> $thumbnailList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c2e(List<pqd> list) {
        super(0);
        this.$thumbnailList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$thumbnailList, new StringBuilder("[onThumbnailListChange] size: "));
    }
}
