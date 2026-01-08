package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextSection.kt */
/* loaded from: classes10.dex */
public final class txl extends Lambda implements Function0<String> {
    final /* synthetic */ List<sl6> $menuList;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.sl6> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public txl(List<? extends sl6> list) {
        super(0);
        this.$menuList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$menuList, new StringBuilder("[onMenuListChanged] size: "));
    }
}
