package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryScanPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class hr8 extends Lambda implements Function0<String> {
    final /* synthetic */ List<cq1> $list;
    final /* synthetic */ StringBuilder $this_apply;
    final /* synthetic */ boolean $withMediaId;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.cq1> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hr8(boolean z, List<? extends cq1> list, StringBuilder sb) {
        super(0);
        this.$withMediaId = z;
        this.$list = list;
        this.$this_apply = sb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("addUpdateOperations[");
        sb.append(this.$withMediaId);
        sb.append("], list.size=");
        nd5.a(this.$list, sb, ", Update pet WHERE ");
        sb.append((Object) this.$this_apply);
        return sb.toString();
    }
}
