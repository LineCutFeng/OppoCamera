package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.data.DetectData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HealthScanner.kt */
/* loaded from: classes9.dex */
public final class ow9 extends Lambda implements Function0<String> {
    final /* synthetic */ DetectData $detectData;
    final /* synthetic */ iw9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ow9(DetectData detectData, iw9 iw9) {
        super(0);
        this.$detectData = detectData;
        this.this$0 = iw9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[init], health_file_classify isSupport: ");
        sb.append(this.$detectData.isSupport());
        sb.append(", isAvailable: ");
        sb.append(this.$detectData.isAvailable());
        sb.append(", versionName: ");
        kv9 kv9 = this.this$0.b;
        sb.append(kv9 != null ? kv9.b : null);
        return sb.toString();
    }
}
