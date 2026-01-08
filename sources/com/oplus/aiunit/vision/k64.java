package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.menu.EditorMenuUIController;
import com.oplus.gallery.videoeditorpage.widget.HorizontalListView;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class k64 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6170a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k64(Object obj, int i) {
        this.f6170a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f6170a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return mz4.b((Exception) obj, new StringBuilder("getDecodeThumbnailParcelFileDescriptor , ex = "));
            default:
                EditorMenuUIController editorMenuUIController = (EditorMenuUIController) obj;
                editorMenuUIController.u.setVisibility(0);
                HorizontalListView horizontalListView = editorMenuUIController.s;
                if (horizontalListView != null) {
                    horizontalListView.setVisibility(0);
                }
                if (!editorMenuUIController.j0()) {
                    return null;
                }
                editorMenuUIController.y.setVisibility(0);
                return null;
        }
    }
}
