package com.oplus.gallery.framework.abilities.hardware;

import android.content.Context;
import android.os.PowerManager;
import com.oplus.aiunit.vision.h7a;
import com.oplus.aiunit.vision.kk;
import com.oplus.aiunit.vision.tkh;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HardwareScreenImpl.kt */
@SourceDebugExtension({"SMAP\nHardwareScreenImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HardwareScreenImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/AutoBrightnessAnimationBrightnessModeSwitcher$sysMaxBrightness$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,611:1\n1#2:612\n*E\n"})
/* loaded from: classes9.dex */
public final class b extends Lambda implements Function0<Integer> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        int i;
        Context context = this.this$0.c;
        Integer num = null;
        try {
            Result.Companion companion = Result.Companion;
            Object systemService = context != null ? context.getSystemService("power") : null;
            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            i = Result.m99constructorimpl(Integer.valueOf(powerManager != null ? tkh.a(powerManager) : 255));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            i = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(i);
        if (r3 != null) {
            kk.c("[loadMaxScreenBrightness] ", r3, "HardwareScreenImpl", r3);
        }
        i = 255;
        if (Result.m105isFailureimpl(i)) {
        }
        int intValue = ((Number) i).intValue();
        h7a h7a = this.this$0.f14139a;
        if (h7a != null) {
            num = h7a.d4(0, "max_brightness");
        }
        if (num != null && num.intValue() == 0) {
            num = Integer.valueOf(intValue);
        }
        if (num != null) {
            intValue = num.intValue();
        }
        return Integer.valueOf(intValue);
    }
}
