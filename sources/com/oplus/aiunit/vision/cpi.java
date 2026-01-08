package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class cpi extends zoi {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cpi(wni wni, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        super(wni, arrayList, arrayList2, z, str);
        Intrinsics.checkNotNullParameter(wni, "data");
        Intrinsics.checkNotNullParameter(arrayList, "selectedIds");
        Intrinsics.checkNotNullParameter(arrayList2, "selectFiles");
        Intrinsics.checkNotNullParameter(str, "filePath");
    }

    @Override // com.oplus.aiunit.vision.zoi
    public final tt7 b() {
        return new tt7(this.h).n();
    }
}
