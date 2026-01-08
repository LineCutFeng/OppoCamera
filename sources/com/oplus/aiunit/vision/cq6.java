package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.GalleryVideoThumbnailView;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.b;
import com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoCustomTrimTouchView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorRingtoneUIController.kt */
/* loaded from: classes11.dex */
public final class cq6 implements b.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorRingtoneUIController f2953a;

    /* compiled from: EditorRingtoneUIController.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $tmpTimeStamp;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$tmpTimeStamp = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScrollStateChanged() tmpTimeStamp:" + this.$tmpTimeStamp;
        }
    }

    /* compiled from: EditorRingtoneUIController.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $pos;
        final /* synthetic */ long $tmpTimeStamp;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, long j) {
            super(0);
            this.$pos = i;
            this.$tmpTimeStamp = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScrolled, pos =" + this.$pos + ", tmpTimeStamp:" + this.$tmpTimeStamp;
        }
    }

    public cq6(EditorRingtoneUIController editorRingtoneUIController) {
        this.f2953a = editorRingtoneUIController;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b.a
    public final void a(int i) {
        EditorRingtoneUIController editorRingtoneUIController = this.f2953a;
        if (i == 1 || (editorRingtoneUIController.B == 1 && i == 2)) {
            if (!editorRingtoneUIController.C) {
                editorRingtoneUIController.o0().f15787a.o();
            }
            editorRingtoneUIController.C = true;
        }
        if (editorRingtoneUIController.C && i == 0) {
            editorRingtoneUIController.C = false;
            GalleryVideoThumbnailView galleryVideoThumbnailView = editorRingtoneUIController.w;
            GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView = null;
            if (galleryVideoThumbnailView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
                galleryVideoThumbnailView = null;
            }
            GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView2 = editorRingtoneUIController.x;
            if (galleryVideoCustomTrimTouchView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            } else {
                galleryVideoCustomTrimTouchView = galleryVideoCustomTrimTouchView2;
            }
            long a2 = galleryVideoThumbnailView.a(galleryVideoCustomTrimTouchView.getTrimWindowWidth());
            EditorRingtoneUIController.j0(editorRingtoneUIController, a2);
            editorRingtoneUIController.D = 0.0f;
            EditorRingtoneUIController.k0(editorRingtoneUIController);
            kg8.c("EditorRingtoneUIController", 3, new a(a2));
        }
        editorRingtoneUIController.B = i;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b.a
    public final void b(int i) {
        double d = (double) i;
        EditorRingtoneUIController editorRingtoneUIController = this.f2953a;
        GalleryVideoThumbnailView galleryVideoThumbnailView = editorRingtoneUIController.w;
        if (galleryVideoThumbnailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
            galleryVideoThumbnailView = null;
        }
        long floor = ((long) Math.floor((d / galleryVideoThumbnailView.getPixelPerMicrosecond()) + 0.5d)) / 1000;
        kg8.c("EditorRingtoneUIController", 3, new b(i, floor));
        editorRingtoneUIController.getClass();
        if (editorRingtoneUIController.C) {
            EditorRingtoneUIController.j0(editorRingtoneUIController, floor);
        }
        EditorRingtoneUIController.k0(editorRingtoneUIController);
    }
}
