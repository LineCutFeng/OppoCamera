package com.oplus.gallery.videoeditorpage.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.gallery.videoeditorpage.widget.CenteredHorizontalScrollView;

/* loaded from: classes11.dex */
public final class VideoeditorSongSubmenuLayoutBinding implements ViewBinding {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final CenteredHorizontalScrollView f15644a;
    @NonNull
    public final Group b;
    @NonNull
    public final COUITextView c;
    @NonNull
    public final COUITextView d;
    @NonNull
    public final COUITextView e;
    @NonNull
    public final COUITextView f;
    @NonNull
    public final COUITextView g;
    @NonNull
    public final COUITextView h;
    @NonNull
    public final COUITextView i;

    public VideoeditorSongSubmenuLayoutBinding(@NonNull CenteredHorizontalScrollView centeredHorizontalScrollView, @NonNull Group group, @NonNull COUITextView cOUITextView, @NonNull COUITextView cOUITextView2, @NonNull COUITextView cOUITextView3, @NonNull COUITextView cOUITextView4, @NonNull COUITextView cOUITextView5, @NonNull COUITextView cOUITextView6, @NonNull COUITextView cOUITextView7) {
        this.f15644a = centeredHorizontalScrollView;
        this.b = group;
        this.c = cOUITextView;
        this.d = cOUITextView2;
        this.e = cOUITextView3;
        this.f = cOUITextView4;
        this.g = cOUITextView5;
        this.h = cOUITextView6;
        this.i = cOUITextView7;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.f15644a;
    }
}
