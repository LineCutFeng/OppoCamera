package com.oplus.aiunit.vision;

import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.AiLightingSection;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.ui.AiLightingSectionViewBinding;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AiLightingSectionViewBinding.kt */
/* loaded from: classes10.dex */
public final class u70 implements COUISeekBar.OnSeekBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public int f10684a = -1;
    public final /* synthetic */ AiLightingSectionViewBinding b;
    public final /* synthetic */ Function2<Float, Boolean, Unit> c;

    public u70(AiLightingSectionViewBinding aiLightingSectionViewBinding, AiLightingSection.f fVar) {
        this.b = aiLightingSectionViewBinding;
        this.c = fVar;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        int abs = Math.abs(i - this.f10684a);
        AiLightingSectionViewBinding aiLightingSectionViewBinding = this.b;
        if (abs >= 2 || i == 0 || i == aiLightingSectionViewBinding.a().getMax()) {
            this.f10684a = i;
            this.c.invoke(Float.valueOf(((float) i) / ((float) aiLightingSectionViewBinding.a().getMax())), Boolean.valueOf(z));
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
        this.f10684a = this.b.a().getProgress();
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        int i = this.f10684a;
        AiLightingSectionViewBinding aiLightingSectionViewBinding = this.b;
        if (i != aiLightingSectionViewBinding.a().getProgress()) {
            this.c.invoke(Float.valueOf(((float) aiLightingSectionViewBinding.a().getProgress()) / ((float) aiLightingSectionViewBinding.a().getMax())), Boolean.TRUE);
        }
    }
}
