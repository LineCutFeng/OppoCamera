package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class hi7 extends vh7 {
    public final String h = "ExportFolderCShotTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hi7(wni wni, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        super(wni, arrayList, arrayList2, z);
        Intrinsics.checkNotNullParameter(wni, "data");
        Intrinsics.checkNotNullParameter(arrayList, "selectedIds");
        Intrinsics.checkNotNullParameter(arrayList2, "selectFiles");
    }

    @Override // com.oplus.aiunit.vision.vh7
    public final tt7 b() {
        tt7 n;
        tt7 n2;
        String str = this.e;
        if (Intrinsics.areEqual(str, "") || (n = new tt7(str).n()) == null || (n2 = n.n()) == null) {
            return null;
        }
        return n2.n();
    }

    @Override // com.oplus.aiunit.vision.vh7
    public final String c() {
        return this.h;
    }
}
