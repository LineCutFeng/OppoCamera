package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShareViewBinding.kt */
@SourceDebugExtension({"SMAP\nShareViewBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareViewBinding.kt\ncom/oplus/gallery/sharepage/view/ShareViewBinding$snapItemToCenter$1$1\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,1533:1\n51#2:1534\n*S KotlinDebug\n*F\n+ 1 ShareViewBinding.kt\ncom/oplus/gallery/sharepage/view/ShareViewBinding$snapItemToCenter$1$1\n*L\n1345#1:1534\n*E\n"})
/* loaded from: classes10.dex */
public final class gbk implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShareGalleryRecyclerView f4513a;
    public final /* synthetic */ ShareViewBinding b;
    public final /* synthetic */ int c;

    public gbk(int i, ShareViewBinding shareViewBinding, ShareGalleryRecyclerView shareGalleryRecyclerView) {
        this.f4513a = shareGalleryRecyclerView;
        this.b = shareViewBinding;
        this.c = i;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        ShareGalleryRecyclerView shareGalleryRecyclerView = this.f4513a;
        if (shareGalleryRecyclerView.getChildCount() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.b("ShareViewBinding", 3, "snapItemToCenter: onLayoutChange");
            view.removeOnLayoutChangeListener(this);
            this.b.getClass();
            shareGalleryRecyclerView.e.b(this.c, false);
            shareGalleryRecyclerView.setVisibility(0);
        }
    }
}
