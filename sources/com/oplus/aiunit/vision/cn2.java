package com.oplus.aiunit.vision;

import com.oplus.gallery.cshot_page.ui.CShotActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotActivity.kt */
/* loaded from: classes8.dex */
public final class cn2 extends Lambda implements Function0<String> {
    final /* synthetic */ int $expectedScreenOrientation;
    final /* synthetic */ CShotActivity this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cn2(CShotActivity cShotActivity, int i) {
        super(0);
        this.this$0 = cShotActivity;
        this.$expectedScreenOrientation = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setupScreenOrientationIfNeeded] requestedOrientation = " + this.this$0.getRequestedOrientation() + " , expectedScreenOrientation = " + this.$expectedScreenOrientation;
    }
}
