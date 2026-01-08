package com.oplus.aiunit.vision;

import android.net.Uri;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoToOcrScannerOperation.kt */
/* loaded from: classes8.dex */
public final class c1h extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<Uri> $uriList;
    final /* synthetic */ y0h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c1h(y0h y0h, ArrayList<Uri> arrayList) {
        super(0);
        this.this$0 = y0h;
        this.$uriList = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "startOrcScanner, isPDF=" + this.this$0.j + ",isSuperText=" + this.this$0.k + ",uriList=" + this.$uriList;
    }
}
