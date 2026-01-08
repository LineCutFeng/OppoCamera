package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneVM;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.GalleryVideoThumbnailView;
import com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoCustomTrimTouchView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class op6 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorRingtoneUIController f8152a;

    public /* synthetic */ op6(EditorRingtoneUIController editorRingtoneUIController) {
        this.f8152a = editorRingtoneUIController;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        EditorRingtoneUIController editorRingtoneUIController = this.f8152a;
        Intrinsics.checkNotNullParameter(editorRingtoneUIController, "this$0");
        if (i != i5 || i3 != i7 || i2 != i6 || i4 != i8) {
            view.post(new Runnable(i, i3, i2, i4) { // from class: com.oplus.aiunit.vision.qp6
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;
                public final /* synthetic */ int d;
                public final /* synthetic */ int e;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    EditorRingtoneUIController editorRingtoneUIController2 = EditorRingtoneUIController.this;
                    Intrinsics.checkNotNullParameter(editorRingtoneUIController2, "this$0");
                    kg8.c("EditorRingtoneUIController", 3, new zp6(this.b, this.c, this.d, this.e));
                    GalleryVideoThumbnailView galleryVideoThumbnailView = editorRingtoneUIController2.w;
                    GalleryVideoThumbnailView galleryVideoThumbnailView2 = null;
                    if (galleryVideoThumbnailView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
                        galleryVideoThumbnailView = null;
                    }
                    GalleryVideoThumbnailView galleryVideoThumbnailView3 = editorRingtoneUIController2.w;
                    if (galleryVideoThumbnailView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
                        galleryVideoThumbnailView3 = null;
                    }
                    int paddingTop = galleryVideoThumbnailView3.getPaddingTop();
                    GalleryVideoThumbnailView galleryVideoThumbnailView4 = editorRingtoneUIController2.w;
                    if (galleryVideoThumbnailView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
                        galleryVideoThumbnailView4 = null;
                    }
                    galleryVideoThumbnailView.setPadding(0, paddingTop, 0, galleryVideoThumbnailView4.getPaddingBottom());
                    EditorRingtoneVM o0 = editorRingtoneUIController2.o0();
                    GalleryVideoThumbnailView galleryVideoThumbnailView5 = editorRingtoneUIController2.w;
                    if (galleryVideoThumbnailView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
                        galleryVideoThumbnailView5 = null;
                    }
                    long min = Math.min(editorRingtoneUIController2.v, editorRingtoneUIController2.E / 1000);
                    GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView = editorRingtoneUIController2.x;
                    if (galleryVideoCustomTrimTouchView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
                        galleryVideoCustomTrimTouchView = null;
                    }
                    int trimWindowWidth = galleryVideoCustomTrimTouchView.getTrimWindowWidth();
                    o0.getClass();
                    Intrinsics.checkNotNullParameter(galleryVideoThumbnailView5, "parent");
                    o0.f15787a.k0(galleryVideoThumbnailView5, min, trimWindowWidth);
                    GalleryVideoThumbnailView galleryVideoThumbnailView6 = editorRingtoneUIController2.w;
                    if (galleryVideoThumbnailView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
                    } else {
                        galleryVideoThumbnailView2 = galleryVideoThumbnailView6;
                    }
                    galleryVideoThumbnailView2.setScrollListener(editorRingtoneUIController2.T);
                }
            });
        }
    }
}
