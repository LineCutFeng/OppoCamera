package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class h7k implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShareGalleryRecyclerAdapter f4948a;

    public /* synthetic */ h7k(ShareGalleryRecyclerAdapter shareGalleryRecyclerAdapter) {
        this.f4948a = shareGalleryRecyclerAdapter;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ShareGalleryRecyclerAdapter shareGalleryRecyclerAdapter = this.f4948a;
        Intrinsics.checkNotNullParameter(shareGalleryRecyclerAdapter, "this$0");
        if (i3 - i != i7 - i5) {
            Intrinsics.checkNotNull(view);
            shareGalleryRecyclerAdapter.z(view);
        }
    }
}
