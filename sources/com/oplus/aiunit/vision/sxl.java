package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextSection.kt */
/* loaded from: classes10.dex */
public final class sxl extends Lambda implements Function0<String> {
    final /* synthetic */ List<pya> $colorList;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.pya> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sxl(List<? extends pya> list) {
        super(0);
        this.$colorList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$colorList, new StringBuilder("[onColorListChanged] size: "));
    }
}
