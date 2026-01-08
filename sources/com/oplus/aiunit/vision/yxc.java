package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MenuVM.kt */
/* loaded from: classes10.dex */
public final class yxc extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isMenuPartition;
    final /* synthetic */ List<List<sl6>> $partitionMenuList;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends java.util.List<? extends com.oplus.aiunit.vision.sl6>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yxc(boolean z, List<? extends List<? extends sl6>> list) {
        super(0);
        this.$isMenuPartition = z;
        this.$partitionMenuList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[resolveMenuPartition] isMenuPartition:");
        sb.append(this.$isMenuPartition);
        sb.append(". menuListSize=");
        return dic.a(this.$partitionMenuList, sb);
    }
}
