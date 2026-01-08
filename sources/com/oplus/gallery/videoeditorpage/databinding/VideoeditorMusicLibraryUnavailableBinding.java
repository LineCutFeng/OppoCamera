package com.oplus.gallery.videoeditorpage.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import com.oplus.gallery.videoeditorpage.common.ui.SuitableSizeG2TextView;

/* loaded from: classes11.dex */
public final class VideoeditorMusicLibraryUnavailableBinding implements ViewBinding {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f15641a;
    @NonNull
    public final ImageView b;
    @NonNull
    public final SuitableSizeG2TextView c;
    @NonNull
    public final LinearLayout d;

    public VideoeditorMusicLibraryUnavailableBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull SuitableSizeG2TextView suitableSizeG2TextView, @NonNull LinearLayout linearLayout2) {
        this.f15641a = linearLayout;
        this.b = imageView;
        this.c = suitableSizeG2TextView;
        this.d = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.f15641a;
    }
}
