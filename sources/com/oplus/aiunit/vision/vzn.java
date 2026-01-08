package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkStyleUserConfigLoaderImpl.kt */
/* loaded from: classes9.dex */
public final class vzn extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isFromCameraEditType;
    final /* synthetic */ Throwable $it;
    final /* synthetic */ List<String> $styleIds;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vzn(List<String> list, boolean z, Throwable th) {
        super(0);
        this.$styleIds = list;
        this.$isFromCameraEditType = z;
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[clearUserConfigFromFileAndCache] failed, styleId");
        sb.append(this.$styleIds);
        sb.append(", isFromCameraEditType");
        sb.append(this.$isFromCameraEditType);
        sb.append(", error = ");
        return hb5.b(this.$it, sb);
    }
}
