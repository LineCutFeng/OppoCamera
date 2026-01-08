package com.oplus.aiunit.vision;

import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;

/* compiled from: MemoriesActivity.java */
/* loaded from: classes11.dex */
public final class psc implements COUISeekBar.OnSeekBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MemoriesActivity f8678a;

    public psc(MemoriesActivity memoriesActivity) {
        this.f8678a = memoriesActivity;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        if (z) {
            MemoriesActivity memoriesActivity = this.f8678a;
            long j = (long) i;
            memoriesActivity.c0.setText(rdn.b(j, memoriesActivity));
            memoriesActivity.S.f7335a.g(j);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
        MemoriesActivity memoriesActivity = this.f8678a;
        memoriesActivity.f0 = true;
        memoriesActivity.c0.setText(rdn.b((long) cOUISeekBar.getProgress(), memoriesActivity));
        memoriesActivity.S.f7335a.g((long) cOUISeekBar.getProgress());
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        MemoriesActivity memoriesActivity = this.f8678a;
        memoriesActivity.f0 = false;
        if (memoriesActivity.hasWindowFocus()) {
            memoriesActivity.S.F2();
        }
    }
}
