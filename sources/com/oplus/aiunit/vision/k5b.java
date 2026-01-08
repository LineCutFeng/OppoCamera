package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitPlugin;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntelliFuncSwitchHelper.kt */
/* loaded from: classes10.dex */
public final class k5b extends Lambda implements Function0<bi> {
    public static final k5b INSTANCE = new k5b();

    public k5b() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final bi invoke() {
        return new bi(AIUnitPlugin.INTELLI_FUNC.getDownloadPlugin(), "flaw_recognize_download_state", "update_flaw_recognize_show_timestamp");
    }
}
