package com.oplus.aiunit.vision;

import android.view.View;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.heytap.cloudkit.libpay.widget.CloudPayCategoryGroupLayout;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.EditorWallpaperTrimUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class us7 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10957a;
    public final /* synthetic */ Object b;

    public /* synthetic */ us7(Object obj, int i) {
        this.f10957a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f10957a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((FeedbackActivity) obj).lambda$createNoticeWebView$2(view);
                return;
            case 1:
                CloudPayCategoryGroupLayout.a((CloudPayCategoryGroupLayout) obj, view);
                return;
            default:
                EditorWallpaperTrimUIController editorWallpaperTrimUIController = (EditorWallpaperTrimUIController) obj;
                int i2 = EditorWallpaperTrimUIController.b0;
                Intrinsics.checkNotNullParameter(editorWallpaperTrimUIController, "this$0");
                editorWallpaperTrimUIController.s0();
                return;
        }
    }
}
