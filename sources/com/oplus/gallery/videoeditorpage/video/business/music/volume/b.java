package com.oplus.gallery.videoeditorpage.video.business.music.volume;

import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.gallery.videoeditorpage.video.business.music.volume.EditorVolumeUIController;

/* compiled from: EditorVolumeUIController.java */
/* loaded from: classes11.dex */
public final class b implements COUISeekBar.OnSeekBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorVolumeUIController f15766a;

    public b(EditorVolumeUIController editorVolumeUIController) {
        this.f15766a = editorVolumeUIController;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        EditorVolumeUIController.a aVar;
        EditorVolumeUIController editorVolumeUIController = this.f15766a;
        editorVolumeUIController.C.setText(String.valueOf(i));
        if (z && (aVar = editorVolumeUIController.A) != null) {
            aVar.m(((float) i) / 100.0f);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        int i;
        EditorVolumeUIController editorVolumeUIController = this.f15766a;
        EditorVolumeUIController.a aVar = editorVolumeUIController.A;
        if (aVar != null) {
            COUISeekBar cOUISeekBar2 = editorVolumeUIController.B;
            if (cOUISeekBar2 != null) {
                i = cOUISeekBar2.getProgress();
            } else {
                i = 0;
            }
            aVar.m(((float) i) / 100.0f);
            editorVolumeUIController.A.v();
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
    }
}
