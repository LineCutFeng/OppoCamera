package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PlaybackCtrlParser.kt */
/* loaded from: classes8.dex */
public final class hch extends il<gch> {
    public final bo4 c = new bo4("PlaybackCtrl", gch.g);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hch(c0l c0l) {
        super(c0l);
        Intrinsics.checkNotNullParameter(c0l, "spec");
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final bo4 b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.yn4
    public final nn4 f() {
        return new gch();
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
