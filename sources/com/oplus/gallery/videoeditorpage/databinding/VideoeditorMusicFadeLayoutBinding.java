package com.oplus.gallery.videoeditorpage.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.coui.appcompat.seekbar.COUISeekBar;

/* loaded from: classes11.dex */
public final class VideoeditorMusicFadeLayoutBinding implements ViewBinding {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final ConstraintLayout f15639a;
    @NonNull
    public final ConstraintLayout b;
    @NonNull
    public final COUISeekBar c;
    @NonNull
    public final COUISeekBar d;
    @NonNull
    public final TextView e;
    @NonNull
    public final TextView f;

    public VideoeditorMusicFadeLayoutBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull COUISeekBar cOUISeekBar, @NonNull COUISeekBar cOUISeekBar2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f15639a = constraintLayout;
        this.b = constraintLayout2;
        this.c = cOUISeekBar;
        this.d = cOUISeekBar2;
        this.e = textView;
        this.f = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.f15639a;
    }
}
