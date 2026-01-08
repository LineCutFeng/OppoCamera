package com.oplus.gallery.videoeditorpage.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.coui.appcompat.textview.COUITextView;

/* loaded from: classes11.dex */
public final class VideoeditorMusicLibraryFragmentBinding implements ViewBinding {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final ConstraintLayout f15640a;
    @NonNull
    public final COUITextView b;
    @NonNull
    public final ViewPager c;
    @NonNull
    public final COUISegmentButtonLayout d;

    public VideoeditorMusicLibraryFragmentBinding(@NonNull ConstraintLayout constraintLayout, @NonNull COUITextView cOUITextView, @NonNull ViewPager viewPager, @NonNull COUISegmentButtonLayout cOUISegmentButtonLayout) {
        this.f15640a = constraintLayout;
        this.b = cOUITextView;
        this.c = viewPager;
        this.d = cOUISegmentButtonLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.f15640a;
    }
}
