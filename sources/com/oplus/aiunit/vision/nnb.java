package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.os.WaveformEffect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LinearMotorVibratorWrapper.kt */
/* loaded from: classes6.dex */
public final class nnb {

    /* renamed from: a  reason: collision with root package name */
    public LinearmotorVibrator f7669a;

    public nnb(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        a(context);
    }

    @SuppressLint({"WrongConstant"})
    public final void a(Context context) {
        Object systemService = context.getSystemService("linearmotor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type com.oplus.os.LinearmotorVibrator");
        this.f7669a = (LinearmotorVibrator) systemService;
    }

    public final void b(int i) {
        WaveformEffect build = new WaveformEffect.Builder().setEffectType(i).setAsynchronous(true).build();
        LinearmotorVibrator linearmotorVibrator = this.f7669a;
        if (linearmotorVibrator != null) {
            linearmotorVibrator.vibrate(build);
        }
    }
}
