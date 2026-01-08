package com.oplus.gallery.videoeditorpage.video.business.music.fade;

import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.okn;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorMusicFadeLayoutBinding;

/* compiled from: EditorMusicFadeUIController.kt */
/* loaded from: classes11.dex */
public final class b implements COUISeekBar.OnSeekBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoeditorMusicFadeLayoutBinding f15751a;
    public final /* synthetic */ EditorMusicFadeUIController b;
    public final /* synthetic */ COUISeekBar c;

    public b(VideoeditorMusicFadeLayoutBinding videoeditorMusicFadeLayoutBinding, EditorMusicFadeUIController editorMusicFadeUIController, COUISeekBar cOUISeekBar) {
        this.f15751a = videoeditorMusicFadeLayoutBinding;
        this.b = editorMusicFadeUIController;
        this.c = cOUISeekBar;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        long j = (long) i;
        String d = okn.d(j);
        VideoeditorMusicFadeLayoutBinding videoeditorMusicFadeLayoutBinding = this.f15751a;
        videoeditorMusicFadeLayoutBinding.e.setText(d);
        this.b.z.s(j, (long) videoeditorMusicFadeLayoutBinding.d.getProgress());
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        COUISeekBar cOUISeekBar2 = this.c;
        cOUISeekBar2.announceForAccessibility(String.valueOf(cOUISeekBar2.getProgress()));
        this.b.z.J(true);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
    }
}
