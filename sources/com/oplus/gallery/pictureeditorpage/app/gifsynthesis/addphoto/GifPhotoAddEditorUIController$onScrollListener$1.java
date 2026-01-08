package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.yq1;
import com.oplus.gallery.photoeditor.widget.ThumbnailRecyclerView;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GifPhotoAddEditorUIController.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/pictureeditorpage/app/gifsynthesis/addphoto/GifPhotoAddEditorUIController$onScrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class GifPhotoAddEditorUIController$onScrollListener$1 extends RecyclerView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GifPhotoAddEditorUIController f15270a;

    public GifPhotoAddEditorUIController$onScrollListener$1(GifPhotoAddEditorUIController gifPhotoAddEditorUIController) {
        this.f15270a = gifPhotoAddEditorUIController;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recycler");
        super.onScrolled(recyclerView, i, i2);
        GifPhotoAddEditorUIController gifPhotoAddEditorUIController = this.f15270a;
        ThumbnailRecyclerView thumbnailRecyclerView = gifPhotoAddEditorUIController.E;
        if (thumbnailRecyclerView != null && thumbnailRecyclerView.f15163a) {
            PhotoMenuThumbAdapter photoMenuThumbAdapter = gifPhotoAddEditorUIController.F;
            if (photoMenuThumbAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoMenuThumbAdapter");
                photoMenuThumbAdapter = null;
            }
            int i3 = photoMenuThumbAdapter.f;
            int centerVisiblePosition = thumbnailRecyclerView.getCenterVisiblePosition();
            RecyclerView.LayoutManager layoutManager = thumbnailRecyclerView.getLayoutManager();
            if (layoutManager == null || i3 < qmi.a(layoutManager) || i3 > qmi.b(layoutManager)) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                thumbnailRecyclerView.post(new yq1(centerVisiblePosition, 1, gifPhotoAddEditorUIController));
            }
        }
    }
}
