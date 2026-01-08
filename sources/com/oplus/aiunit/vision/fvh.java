package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.aiunit.vision.gvh;
import com.oplus.gallery.videoeditorpage.video.business.adjust.EditorAdjustSubUIController;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class fvh implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4296a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fvh(gvh gvh, int i, ioa ioa) {
        this.c = gvh;
        this.b = i;
        this.d = ioa;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wyl k;
        wyl k2;
        int i = this.f4296a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                gvh gvh = (gvh) obj2;
                ioa ioa = (ioa) obj;
                Intrinsics.checkNotNullParameter(gvh, "this$0");
                Intrinsics.checkNotNullParameter(ioa, "$preTexture");
                kg8.c("PreviewVM", 3, new gvh.n0(i2, ioa));
                int i3 = i2 + 1;
                boolean z = !gvh.d0.containsKey(Integer.valueOf(i3));
                kg8.c("PreviewVM", 3, new hvh(i2, z));
                LinkedHashMap linkedHashMap = gvh.d0;
                if (z) {
                    ioa ioa2 = (ioa) linkedHashMap.remove(Integer.valueOf(i2));
                    if (!(ioa2 == null || (k2 = ioa2.k()) == null)) {
                        k2.a();
                    }
                    wyl k3 = ioa.k();
                    if (k3.z()) {
                        linkedHashMap.put(Integer.valueOf(i2), ioa.k().f(null).O());
                        k8i<Integer> k8i = gvh.w;
                        if (k8i != null) {
                            k8i.a(Integer.valueOf(i2));
                        }
                    } else {
                        kg8.s("PreviewVM", 3, null, new gvh.o0(k3), 4);
                    }
                } else {
                    ioa ioa3 = (ioa) linkedHashMap.remove(Integer.valueOf(i3));
                    if (!(ioa3 == null || (k = ioa3.k()) == null)) {
                        k.a();
                    }
                }
                ioa.p();
                return;
            default:
                EditorAdjustSubUIController editorAdjustSubUIController = (EditorAdjustSubUIController) obj2;
                View view = (View) obj;
                Intrinsics.checkNotNullParameter(editorAdjustSubUIController, "this$0");
                Intrinsics.checkNotNullParameter(view, "$view");
                editorAdjustSubUIController.a0(i2, view);
                return;
        }
    }

    public /* synthetic */ fvh(EditorAdjustSubUIController editorAdjustSubUIController, View view, int i) {
        this.c = editorAdjustSubUIController;
        this.d = view;
        this.b = i;
    }
}
