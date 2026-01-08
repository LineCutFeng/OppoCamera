package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import androidx.graphics.lowlatency.CanvasFrontBufferedRenderer;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionCapsuleView;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class zy2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13183a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zy2(Object obj, int i) {
        this.f13183a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f13183a;
        Object obj = this.b;
        switch (i) {
            case 0:
                CanvasFrontBufferedRenderer.mCancelRunnable$lambda$1((CanvasFrontBufferedRenderer) obj);
                return;
            case 1:
                CarouselLayoutManager.a((CarouselLayoutManager) obj);
                return;
            case 2:
                PhotoCastingDeviceListDialog photoCastingDeviceListDialog = (PhotoCastingDeviceListDialog) obj;
                PathInterpolator pathInterpolator = PhotoCastingDeviceListDialog.A;
                Intrinsics.checkNotNullParameter(photoCastingDeviceListDialog, "this$0");
                photoCastingDeviceListDialog.h(true);
                return;
            case 3:
                Function0 function0 = (Function0) obj;
                int i2 = AiCompositionCapsuleView.y;
                Intrinsics.checkNotNullParameter(function0, "$tmp0");
                function0.invoke();
                return;
            case 4:
                fq9 fq9 = (fq9) obj;
                Intrinsics.checkNotNullParameter(fq9, "this$0");
                fq9.r.a();
                return;
            default:
                EditorActivity editorActivity = (EditorActivity) obj;
                ocb ocb = ocb.f7983a;
                Intrinsics.checkNotNullParameter(editorActivity, "$editorActivity");
                editorActivity.y0();
                return;
        }
    }
}
