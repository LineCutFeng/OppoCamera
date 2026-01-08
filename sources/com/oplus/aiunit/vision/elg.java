package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.transition.widget.PhotoClipBoundTransitionView;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class elg implements BaseActivity.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoClipBoundTransitionView f3745a;

    public /* synthetic */ elg(PhotoClipBoundTransitionView photoClipBoundTransitionView) {
        this.f3745a = photoClipBoundTransitionView;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity.c
    public final void a() {
        PhotoClipBoundTransitionView photoClipBoundTransitionView = this.f3745a;
        Intrinsics.checkNotNullParameter(photoClipBoundTransitionView, "$preTransition");
        photoClipBoundTransitionView.invalidate();
    }
}
