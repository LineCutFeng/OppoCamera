package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryScanPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class mr8 extends Lambda implements Function0<String> {
    final /* synthetic */ List<cq1> $list;
    final /* synthetic */ StringBuilder $this_apply;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.cq1> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mr8(List<? extends cq1> list, StringBuilder sb) {
        super(0);
        this.$list = list;
        this.$this_apply = sb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("deleteImages, list.size=");
        nd5.a(this.$list, sb, ", Delete From pet WHERE ");
        sb.append((Object) this.$this_apply);
        return sb.toString();
    }
}
