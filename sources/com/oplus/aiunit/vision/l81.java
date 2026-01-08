package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AssetsPlaceholderParser.kt */
/* loaded from: classes8.dex */
public final class l81 extends il<k81> {
    public final bo4 c = new bo4("AssetsPlaceholder", t71.d);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l81(c0l c0l) {
        super(c0l);
        Intrinsics.checkNotNullParameter(c0l, "spec");
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final bo4 b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final nn4 f() {
        return new k81();
    }

    @Override // com.oplus.aiunit.vision.il
    public final void i(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "value");
    }

    @Override // com.oplus.aiunit.vision.il
    public final void j(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "values");
    }
}
