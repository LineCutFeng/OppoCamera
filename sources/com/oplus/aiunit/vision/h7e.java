package com.oplus.aiunit.vision;

import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkFileOperation.kt */
/* loaded from: classes9.dex */
public final class h7e extends Lambda implements Function0<String> {
    final /* synthetic */ int $byteRead;
    final /* synthetic */ byte[] $subVideoContent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h7e(int i, byte[] bArr) {
        super(0);
        this.$byteRead = i;
        this.$subVideoContent = bArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[saveSubVideoForOLive] read sub video error. read length:" + this.$byteRead + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.$subVideoContent.length;
    }
}
