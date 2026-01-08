package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import com.oplus.aiunit.vision.y11;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SynergyTouchHelper.kt */
/* loaded from: classes9.dex */
public final class lol extends Lambda implements Function0<String> {
    final /* synthetic */ MotionEvent $event;
    final /* synthetic */ boolean $isFromSynergyDevice;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lol(boolean z, MotionEvent motionEvent) {
        super(0);
        this.$isFromSynergyDevice = z;
        this.$event = motionEvent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isTouchEventFromSynergyDevice. isFromSynergyDevice=" + this.$isFromSynergyDevice + ",deviceId=" + this.$event.getDeviceId() + ",castVersion=" + ((Number) y11.b.f12348a.getValue()).longValue();
    }
}
