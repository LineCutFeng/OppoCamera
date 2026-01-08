package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.template.editor.adapter.ImageMenuAdapter;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.GPOptimizationOption;
import com.oplus.gallery.pictureeditorpage.app.text.a;
import com.oplus.gallery.videoeditorpage.video.business.filter.EditorFilterSubUIController;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class h40 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4907a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h40(Object obj, int i) {
        this.f4907a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i = this.f4907a;
        Object obj = this.b;
        switch (i) {
            case 0:
                l40 l40 = (l40) obj;
                Intrinsics.checkNotNullParameter(l40, "this$0");
                xb6 xb6 = l40.z;
                if (xb6 != null) {
                    p6f p6f = l40.t;
                    ArrayList<p6f> arrayList = xb6.A;
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (p6f == null || arrayList.get(i2).f8358a != p6f.f8358a) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            xb6.D = i2;
                            xb6.E = i2;
                            ImageMenuAdapter imageMenuAdapter = xb6.B;
                            if (imageMenuAdapter == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                imageMenuAdapter = null;
                            }
                            imageMenuAdapter.L(i2);
                            xb6.o.scrollToPosition(i2);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                ((zg6) obj).I0();
                return;
            case 2:
                bj6 bj6 = (bj6) obj;
                bj6.getClass();
                bj6.T0(GPOptimizationOption.OPTION_RESOLUTION, new zj6(bj6));
                return;
            case 3:
                ((a) obj).z0();
                return;
            default:
                EditorFilterSubUIController editorFilterSubUIController = (EditorFilterSubUIController) obj;
                Intrinsics.checkNotNullParameter(editorFilterSubUIController, "this$0");
                editorFilterSubUIController.r0(editorFilterSubUIController.B.f15742a, 0);
                return;
        }
    }
}
