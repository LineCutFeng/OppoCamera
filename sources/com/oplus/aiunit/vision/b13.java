package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionImageInfo.kt */
/* loaded from: classes9.dex */
public final class b13 extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<d13> $list;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b13(ArrayList<d13> arrayList) {
        super(0);
        this.$list = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.$list, new StringBuilder("buildCaptionImageInfoListForScanState, size:"));
    }
}
