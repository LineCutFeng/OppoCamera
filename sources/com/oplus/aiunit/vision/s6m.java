package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.o6m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailTransitionDrawable.kt */
/* loaded from: classes9.dex */
public final class s6m extends Lambda implements Function0<String> {
    final /* synthetic */ o6m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s6m(o6m o6m) {
        super(0);
        this.this$0 = o6m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[isTransitionResQuickContentQualityReady] endDrawableWrapper.contentQuality = ");
        o6m.b bVar = this.this$0.j;
        sb.append(bVar != null ? bVar.b : null);
        sb.append(" is not ContentQuality.HIGH , return");
        return sb.toString();
    }
}
