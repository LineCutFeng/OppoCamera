package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkCameraSection.kt */
/* loaded from: classes10.dex */
public final class xon extends Lambda implements Function1<Boolean, Boolean> {
    final /* synthetic */ Function0<Unit> $block;
    final /* synthetic */ WatermarkCameraSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xon(WatermarkCameraSection watermarkCameraSection, Function0<Unit> function0) {
        super(1);
        this.this$0 = watermarkCameraSection;
        this.$block = function0;
    }

    public final Boolean invoke(boolean z) {
        boolean z2;
        u4c.a("[waitDataSent] isSending = ", z, "WatermarkCameraSection", 3);
        if (z) {
            WatermarkCameraSection watermarkCameraSection = this.this$0;
            int i = WatermarkCameraSection.a1;
            han.e(watermarkCameraSection.j, "NotificationVM/NotificationAction", new NotificationAction.f(null, false, true, 0, 0, null, null, null, false, 4077));
            z2 = false;
        } else {
            WatermarkCameraSection watermarkCameraSection2 = this.this$0;
            int i2 = WatermarkCameraSection.a1;
            watermarkCameraSection2.q0(0);
            this.$block.invoke();
            z2 = true;
        }
        return Boolean.valueOf(z2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
        return invoke(bool.booleanValue());
    }
}
