package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.data.DownloadType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SceneDownloadStateConfig.kt */
/* loaded from: classes9.dex */
public final class lfj extends Lambda implements Function0<String> {
    final /* synthetic */ String $detectName;
    final /* synthetic */ DownloadType $downloadType;
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lfj(DownloadType downloadType, String str, long j) {
        super(0);
        this.$downloadType = downloadType;
        this.$detectName = str;
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getDownloadState] type:");
        sb.append(this.$downloadType);
        sb.append(", detectName:");
        sb.append(this.$detectName);
        sb.append(" cost time:");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, " ms");
    }
}
