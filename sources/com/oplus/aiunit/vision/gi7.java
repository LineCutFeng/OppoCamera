package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class gi7 extends vh7 {
    public final String h = "ExportFlatCShotTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gi7(wni wni, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        super(wni, arrayList, arrayList2, z);
        Intrinsics.checkNotNullParameter(wni, "data");
        Intrinsics.checkNotNullParameter(arrayList, "selectedIds");
        Intrinsics.checkNotNullParameter(arrayList2, "selectFiles");
    }

    @Override // com.oplus.aiunit.vision.vh7
    public final tt7 b() {
        String str = this.e;
        if (!Intrinsics.areEqual(str, "")) {
            return new tt7(str).n();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.vh7
    public final String c() {
        return this.h;
    }
}
