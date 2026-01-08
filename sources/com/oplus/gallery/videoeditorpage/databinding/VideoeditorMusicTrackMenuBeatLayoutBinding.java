package com.oplus.gallery.videoeditorpage.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.InternalWaveformView;
import com.oplus.gallery.videoeditorpage.widget.CustomHorizontalScrollView;

/* loaded from: classes11.dex */
public final class VideoeditorMusicTrackMenuBeatLayoutBinding implements ViewBinding {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final ConstraintLayout f15643a;
    @NonNull
    public final InternalWaveformView b;
    @NonNull
    public final ImageView c;
    @NonNull
    public final AppCompatTextView d;
    @NonNull
    public final LinearLayout e;
    @NonNull
    public final CustomHorizontalScrollView f;
    @NonNull
    public final AppCompatImageView g;
    @NonNull
    public final ImageView h;

    public VideoeditorMusicTrackMenuBeatLayoutBinding(@NonNull ConstraintLayout constraintLayout, @NonNull InternalWaveformView internalWaveformView, @NonNull ImageView imageView, @NonNull AppCompatTextView appCompatTextView, @NonNull LinearLayout linearLayout, @NonNull CustomHorizontalScrollView customHorizontalScrollView, @NonNull AppCompatImageView appCompatImageView, @NonNull ImageView imageView2) {
        this.f15643a = constraintLayout;
        this.b = internalWaveformView;
        this.c = imageView;
        this.d = appCompatTextView;
        this.e = linearLayout;
        this.f = customHorizontalScrollView;
        this.g = appCompatImageView;
        this.h = imageView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.f15643a;
    }
}
