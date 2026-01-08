package com.oplus.aiunit.vision;

import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickerSpecialThumbnailDecoder.kt */
/* loaded from: classes9.dex */
public final class b8h extends Lambda implements Function0<String> {
    public static final b8h INSTANCE = new b8h();

    public b8h() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createAssetFileDescriptorFromBitmap] thread:" + Thread.currentThread().getName() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + Thread.currentThread().getId();
    }
}
