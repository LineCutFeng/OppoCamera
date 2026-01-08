package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.lifecycle.Observer;
import com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class fn6 implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorOliveUIController f4215a;

    public /* synthetic */ fn6(EditorOliveUIController editorOliveUIController) {
        this.f4215a = editorOliveUIController;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        vod vod = (vod) obj;
        EditorOliveUIController editorOliveUIController = this.f4215a;
        Intrinsics.checkNotNullParameter(editorOliveUIController, "this$0");
        Intrinsics.checkNotNullParameter(vod, "coverItem");
        Bitmap bitmap = vod.f11359a;
        if (bitmap != null) {
            boolean z = true;
            if (!bitmap.isRecycled()) {
                z = false;
            }
            if (!z) {
                if (editorOliveUIController.Z == vod.b) {
                    editorOliveUIController.a0 = vod.f11359a;
                    return;
                }
                return;
            }
        }
        kg8.P("EditorOliveUIController", null, new EditorOliveUIController.b(editorOliveUIController, vod), 2);
    }
}
