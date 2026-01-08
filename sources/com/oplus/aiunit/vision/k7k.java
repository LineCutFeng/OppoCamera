package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.sharepage.widget.ShareGallerySnapHelper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class k7k implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShareGallerySnapHelper f6204a;

    public /* synthetic */ k7k(ShareGallerySnapHelper shareGallerySnapHelper) {
        this.f6204a = shareGallerySnapHelper;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ShareGallerySnapHelper shareGallerySnapHelper = this.f6204a;
        Intrinsics.checkNotNullParameter(shareGallerySnapHelper, "this$0");
        RecyclerView recyclerView = shareGallerySnapHelper.b;
        if (recyclerView != null && recyclerView.getScrollState() == 0) {
            shareGallerySnapHelper.b(shareGallerySnapHelper.c, false);
        }
    }
}
