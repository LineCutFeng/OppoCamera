package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveThumbnailLayoutAdapter;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveThumbnailSeekBar;
import com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class gn6 implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorOliveUIController f4666a;

    public /* synthetic */ gn6(EditorOliveUIController editorOliveUIController) {
        this.f4666a = editorOliveUIController;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        List<pqd> list = (List) obj;
        EditorOliveUIController editorOliveUIController = this.f4666a;
        Intrinsics.checkNotNullParameter(editorOliveUIController, "this$0");
        Intrinsics.checkNotNullParameter(list, "thumbnailList");
        kg8.e("EditorOliveUIController", "[oLiveThumbnailDataLiveDataObserver] size = " + list.size(), null);
        OLiveThumbnailLayoutAdapter oLiveThumbnailLayoutAdapter = (OLiveThumbnailLayoutAdapter) editorOliveUIController.T.getValue();
        oLiveThumbnailLayoutAdapter.getClass();
        Intrinsics.checkNotNullParameter(list, "oLiveThumbnailData");
        oLiveThumbnailLayoutAdapter.b = list;
        oLiveThumbnailLayoutAdapter.notifyDataSetChanged();
        if (editorOliveUIController.f0 != -1) {
            OLiveThumbnailSeekBar F0 = editorOliveUIController.F0();
            long j = editorOliveUIController.e0;
            F0.d(j, editorOliveUIController.f0, 0, j);
        }
        editorOliveUIController.g0(new vwn(2, editorOliveUIController, editorOliveUIController.d0.a()));
        editorOliveUIController.z0(editorOliveUIController.Z, new ln6(editorOliveUIController));
        editorOliveUIController.z0(editorOliveUIController.b0, new nn6(editorOliveUIController));
        editorOliveUIController.K0();
        editorOliveUIController.H0(editorOliveUIController.f0);
    }
}
