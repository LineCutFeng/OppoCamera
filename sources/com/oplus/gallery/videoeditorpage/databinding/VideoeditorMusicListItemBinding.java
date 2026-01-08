package com.oplus.gallery.videoeditorpage.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView;
import com.oplus.gallery.videoeditorpage.common.ui.SuitableTextView;
import com.oplus.gallery.videoeditorpage.widget.RoundProgressView;

/* loaded from: classes11.dex */
public final class VideoeditorMusicListItemBinding implements ViewBinding {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final RelativeLayout f15642a;
    @NonNull
    public final RelativeLayout b;
    @NonNull
    public final ImageView c;
    @NonNull
    public final RoundProgressView d;
    @NonNull
    public final SuitableTextView e;
    @NonNull
    public final RelativeLayout f;
    @NonNull
    public final ImageView g;
    @NonNull
    public final TextView h;
    @NonNull
    public final ImageView i;
    @NonNull
    public final ImageView j;
    @NonNull
    public final COUIButton k;
    @NonNull
    public final COUITextView l;
    @NonNull
    public final View m;
    @NonNull
    public final View n;
    @NonNull
    public final AudioWaveView o;

    public VideoeditorMusicListItemBinding(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull ImageView imageView, @NonNull RoundProgressView roundProgressView, @NonNull SuitableTextView suitableTextView, @NonNull RelativeLayout relativeLayout3, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull RelativeLayout relativeLayout4, @NonNull COUIButton cOUIButton, @NonNull COUITextView cOUITextView, @NonNull View view, @NonNull View view2, @NonNull AudioWaveView audioWaveView) {
        this.f15642a = relativeLayout;
        this.b = relativeLayout2;
        this.c = imageView;
        this.d = roundProgressView;
        this.e = suitableTextView;
        this.f = relativeLayout3;
        this.g = imageView2;
        this.h = textView;
        this.i = imageView3;
        this.j = imageView4;
        this.k = cOUIButton;
        this.l = cOUITextView;
        this.m = view;
        this.n = view2;
        this.o = audioWaveView;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.f15642a;
    }
}
