package com.oplus.aiunit.vision;

import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectResolutionDialog.kt */
/* loaded from: classes11.dex */
public final class drj implements COUISeekBar.OnSeekBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ brj f3391a;

    public drj(brj brj) {
        this.f3391a = brj;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        Intrinsics.checkNotNullParameter(cOUISeekBar, "couiSeekBar");
        COUISeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f3391a.e;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onProgressChanged(cOUISeekBar, i, z);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
        Intrinsics.checkNotNullParameter(cOUISeekBar, "couiSeekBar");
        COUISeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f3391a.e;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStartTrackingTouch(cOUISeekBar);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        Intrinsics.checkNotNullParameter(cOUISeekBar, "couiSeekBar");
        COUISeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.f3391a.e;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStopTrackingTouch(cOUISeekBar);
        }
        VideoEditorTrackerHelper.b("702", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
    }
}
