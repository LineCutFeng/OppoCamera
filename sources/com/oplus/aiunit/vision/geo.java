package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.atlas.statistic.uploader.StatisticUpLoadListener;
import com.customer.feedback.sdk.feedbacka;
import com.oplus.aiunit.vision.ig6;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import okhttp3.Request;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class geo implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4558a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ geo(int i, Object obj, Object obj2, Object obj3) {
        this.f4558a = i;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Pose pose;
        int i = this.f4558a;
        Object obj = this.d;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (i) {
            case 0:
                feedbacka.feedbacka((Context) obj3, (String) obj2, (feedbacka.feedbackb) obj);
                return;
            case 1:
                ig6 ig6 = (ig6) obj3;
                String str = (String) obj2;
                ig6.a aVar = (ig6.a) obj;
                float[] fArr = ig6.c0;
                if (ig6.u) {
                    kg8.b("EditorDoodleUIController", 5, "asyncUpdatePaintViewPosition, runnable pass cause cur view destroyed");
                    return;
                }
                cy8 cy8 = ig6.Q;
                synchronized (cy8) {
                    pose = cy8.j;
                }
                Matrix affine = pose.affine();
                float[] fArr2 = ig6.c0;
                affine.getValues(fArr2);
                ig6.E = fArr2[0];
                ig6.F = fArr2[2];
                ig6.G = fArr2[5];
                if (bi8.g0()) {
                    StringBuilder a2 = yxh.a("update reason", str, " matrix:scale:");
                    a2.append(ig6.E);
                    a2.append(",tx,");
                    a2.append(ig6.F);
                    a2.append(",ty,");
                    a2.append(ig6.G);
                    kg8.e("EditorDoodleUIController", a2.toString(), null);
                }
                if (ig6.b0) {
                    Bitmap bitmap = ig6.D;
                    if (bitmap == null || bitmap.isRecycled()) {
                        kg8.G(5, "EditorDoodleUIController", "mOriginBitmap is null or recycled, cannot set background");
                    } else {
                        ig6.B.setBackground(ig6.D);
                        ig6.b0 = false;
                    }
                }
                ig6.B.updateCanvas(fArr2);
                if (aVar != null) {
                    ((ig6) ((pf5) aVar).f8478a).W = false;
                    return;
                }
                return;
            default:
                ((tfb) obj3).getClass();
                tfb.f10326a.newCall(((Request.Builder) obj).build()).enqueue(new sfb((StatisticUpLoadListener) obj2));
                return;
        }
    }
}
