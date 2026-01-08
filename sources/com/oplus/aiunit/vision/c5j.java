package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.framework.abilities.videoedit.data.VideoRatio;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.EditorWallpaperTrimUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class c5j implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2653a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c5j(Object obj, int i) {
        this.f2653a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.f2653a;
        Object obj = this.b;
        switch (i9) {
            case 0:
                e5j e5j = (e5j) obj;
                Intrinsics.checkNotNullParameter(e5j, "this$0");
                if (i != i5 || i3 != i7 || i2 != i6 || i4 != i8) {
                    kg8.b("RingtoneInvoker", 3, "[layoutChange] liveWindow");
                    ch6 ch6 = e5j.b;
                    e5j.f3551a.runOnUiThread(new d5j(new VideoRatio(ch6.i, ch6.j), i3 - i, i4 - i2, e5j));
                    return;
                }
                return;
            default:
                EditorWallpaperTrimUIController editorWallpaperTrimUIController = (EditorWallpaperTrimUIController) obj;
                int i10 = EditorWallpaperTrimUIController.b0;
                Intrinsics.checkNotNullParameter(editorWallpaperTrimUIController, "this$0");
                kg8.c("EditorWallpaperTrimUIController", 3, new EditorWallpaperTrimUIController.g(editorWallpaperTrimUIController, i3, i));
                if (i != i5 || i3 != i7 || i2 != i6 || i4 != i8) {
                    editorWallpaperTrimUIController.y.post(new c31(editorWallpaperTrimUIController, 7));
                    return;
                }
                return;
        }
    }
}
