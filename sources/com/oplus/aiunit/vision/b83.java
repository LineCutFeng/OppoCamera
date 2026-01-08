package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CastServiceOs13.kt */
/* loaded from: classes9.dex */
public final class b83 extends Lambda implements Function0<ArrayList<p5a>> {
    final /* synthetic */ x73 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b83(x73 x73) {
        super(0);
        this.this$0 = x73;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ArrayList<p5a> invoke() {
        ArrayList<p5a> arrayList = new ArrayList<>();
        x73 x73 = this.this$0;
        arrayList.add((p5a) x73.k.getValue());
        if (Intrinsics.areEqual(x73.g.l6("feature_is_support_cast_presentation", false), Boolean.TRUE)) {
            arrayList.add((p5a) x73.l.getValue());
        }
        arrayList.add((p5a) x73.j.getValue());
        return arrayList;
    }
}
