package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.gallery.concisephotopage.ui.section.playback.PhotoConcisePlaybackSection;

/* compiled from: PhotoConcisePlaybackSection.kt */
/* loaded from: classes8.dex */
public final class tef implements COUISeekBar.OnSeekBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoConcisePlaybackSection f10317a;

    public tef(PhotoConcisePlaybackSection photoConcisePlaybackSection) {
        this.f10317a = photoConcisePlaybackSection;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        if (z) {
            COUIEaseInterpolator cOUIEaseInterpolator = PhotoConcisePlaybackSection.n;
            PhotoConcisePlaybackSection photoConcisePlaybackSection = this.f10317a;
            photoConcisePlaybackSection.c0().A(((double) i) / ((double) photoConcisePlaybackSection.d0().getMax()));
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
        COUIEaseInterpolator cOUIEaseInterpolator = PhotoConcisePlaybackSection.n;
        PhotoConcisePlaybackSection photoConcisePlaybackSection = this.f10317a;
        photoConcisePlaybackSection.c0().D.e.m();
        mln.a(photoConcisePlaybackSection.e0(), PhotoConcisePlaybackSection.p);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        COUIEaseInterpolator cOUIEaseInterpolator = PhotoConcisePlaybackSection.n;
        PhotoConcisePlaybackSection photoConcisePlaybackSection = this.f10317a;
        photoConcisePlaybackSection.c0().D.e.e();
        mln.b(photoConcisePlaybackSection.e0(), PhotoConcisePlaybackSection.p);
    }
}
