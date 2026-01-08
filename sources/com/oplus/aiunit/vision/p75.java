package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.widget.SeekBar;
import android.widget.TextView;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitColorPicker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeToolkitColorPicker.kt */
/* loaded from: classes4.dex */
public final class p75 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeToolkitColorPicker f8368a;

    public p75(DeToolkitColorPicker deToolkitColorPicker) {
        this.f8368a = deToolkitColorPicker;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        if (z) {
            DeToolkitColorPicker.b(this.f8368a, seekBar, i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        int progress = seekBar.getProgress();
        DeToolkitColorPicker deToolkitColorPicker = this.f8368a;
        DeToolkitColorPicker.b(deToolkitColorPicker, seekBar, progress);
        if (deToolkitColorPicker.D < 0.0f) {
            TextView textView = deToolkitColorPicker.o;
            Intrinsics.checkNotNull(textView);
            deToolkitColorPicker.D = textView.getTranslationY();
        }
        deToolkitColorPicker.B.cancel();
        ValueAnimator valueAnimator = deToolkitColorPicker.A;
        valueAnimator.cancel();
        valueAnimator.start();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        DeToolkitColorPicker deToolkitColorPicker = this.f8368a;
        ValueAnimator valueAnimator = deToolkitColorPicker.B;
        valueAnimator.cancel();
        deToolkitColorPicker.A.cancel();
        valueAnimator.start();
    }
}
