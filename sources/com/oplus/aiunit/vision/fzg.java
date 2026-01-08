package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineAnimator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class fzg implements RecyclerView.ItemAnimator.ItemAnimatorFinishedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoThumbLineAnimator f4352a;

    public /* synthetic */ fzg(PhotoThumbLineAnimator photoThumbLineAnimator) {
        this.f4352a = photoThumbLineAnimator;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.ItemAnimatorFinishedListener
    public final void onAnimationsFinished() {
        Lazy<COUISpringInterpolator> lazy = PhotoThumbLineAnimator.s;
        PhotoThumbLineAnimator photoThumbLineAnimator = this.f4352a;
        Intrinsics.checkNotNullParameter(photoThumbLineAnimator, "this$0");
        photoThumbLineAnimator.m.invoke();
    }
}
