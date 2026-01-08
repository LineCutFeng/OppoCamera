package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.EditorWallpaperTrimUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class tw6 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorWallpaperTrimUIController f10555a;

    public /* synthetic */ tw6(EditorWallpaperTrimUIController editorWallpaperTrimUIController) {
        this.f10555a = editorWallpaperTrimUIController;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = EditorWallpaperTrimUIController.b0;
        EditorWallpaperTrimUIController editorWallpaperTrimUIController = this.f10555a;
        Intrinsics.checkNotNullParameter(editorWallpaperTrimUIController, "this$0");
        if (i != i5 || i3 != i7 || i2 != i6 || i4 != i8) {
            editorWallpaperTrimUIController.y.post(new lzj(editorWallpaperTrimUIController, 12));
        }
    }
}
