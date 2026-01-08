package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelinePreLoader.kt */
/* loaded from: classes8.dex */
public final class ucm extends Lambda implements Function0<String> {
    final /* synthetic */ List<qlc> $it;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.qlc> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ucm(List<? extends qlc> list) {
        super(0);
        this.$it = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$it, new StringBuilder("getPreloadMediaItems, return size = "));
    }
}
