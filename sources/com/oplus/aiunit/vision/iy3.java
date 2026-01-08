package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContentTransformManager.kt */
/* loaded from: classes8.dex */
public final class iy3 extends Lambda implements Function0<String> {
    final /* synthetic */ fy3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iy3(fy3 fy3) {
        super(0);
        this.this$0 = fy3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        ra7 ra7 = this.this$0.f;
        return if3.a("[makeSnapback] content of Entity('", ra7 != null ? ra7.getName() : null, "') has NO size, transform and pose will be NaN after Snapping back");
    }
}
