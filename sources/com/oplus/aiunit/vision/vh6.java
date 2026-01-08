package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.framework.abilities.videoedit.data.VideoRatio;
import com.oplus.gallery.videoeditorpage.video.business.exportolive.EditorExportOliveUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class vh6 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11261a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vh6(Object obj, int i) {
        this.f11261a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.f11261a;
        Object obj = this.b;
        switch (i9) {
            case 0:
                EditorExportOliveUIController editorExportOliveUIController = (EditorExportOliveUIController) obj;
                Intrinsics.checkNotNullParameter(editorExportOliveUIController, "this$0");
                if (i != i5 || i3 != i7 || i2 != i6 || i4 != i8) {
                    editorExportOliveUIController.Q = true;
                    view.post(new v3c(editorExportOliveUIController, 5));
                    return;
                }
                return;
            default:
                li7 li7 = (li7) obj;
                Intrinsics.checkNotNullParameter(li7, "this$0");
                if (i != i5 || i3 != i7 || i2 != i6 || i4 != i8) {
                    kg8.b("ExportOliveInvoker", 3, "[layoutChange] liveWindow");
                    ch6 ch6 = li7.b;
                    li7.f6779a.runOnUiThread(new ki7(new VideoRatio(ch6.i, ch6.j), i3 - i, i4 - i2, li7));
                    return;
                }
                return;
        }
    }
}
