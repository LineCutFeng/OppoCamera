package com.oplus.gallery.videoeditorpage.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.coui.appcompat.button.COUIButton;

/* loaded from: classes11.dex */
public final class VideoeditorFragmentMusicListBinding implements ViewBinding {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final ConstraintLayout f15638a;
    @NonNull
    public final RecyclerView b;
    @NonNull
    public final COUIButton c;

    public VideoeditorFragmentMusicListBinding(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull COUIButton cOUIButton) {
        this.f15638a = constraintLayout;
        this.b = recyclerView;
        this.c = cOUIButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.f15638a;
    }
}
