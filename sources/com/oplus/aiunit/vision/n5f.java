package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetScanner.kt */
/* loaded from: classes9.dex */
public final class n5f extends Lambda implements Function0<String> {
    final /* synthetic */ o4f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n5f(o4f o4f) {
        super(0);
        this.this$0 = o4f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("scan,  end. Scan image count = ");
        sb.append(this.this$0.mScanImageCount);
        sb.append(", video count = ");
        sb.append(this.this$0.mScanVideoCount);
        sb.append(", cost:");
        long j = this.this$0.mStartScanTime;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
