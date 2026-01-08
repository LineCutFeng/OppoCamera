package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.na1;

/* compiled from: FaceDetectTask.java */
/* loaded from: classes10.dex */
public final class pn7 implements na1.b<Integer> {

    /* renamed from: a  reason: collision with root package name */
    public final caa f8577a;
    public final Bitmap b;
    public final vn6 c;

    public pn7(caa caa, Bitmap bitmap) {
        this.f8577a = caa;
        this.b = bitmap;
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean a() {
        if (this.f8577a != null) {
            return true;
        }
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.na1.b
    public final Integer b(na1.d dVar) {
        Bitmap bitmap;
        int i;
        if (dVar == null || !dVar.isCancelled()) {
            long currentTimeMillis = System.currentTimeMillis();
            vn6 vn6 = this.c;
            if (vn6 != null) {
                bitmap = vn6.f11337a.c;
                if (bitmap == null) {
                    bitmap = vn6.g();
                }
                if (bitmap != null) {
                    bitmap = w52.w(bitmap, 960, false);
                }
            } else {
                Bitmap bitmap2 = this.b;
                if (bitmap2 != null) {
                    bitmap = w52.w(bitmap2, 960, false);
                } else {
                    kg8.K("FaceDetectTask", "onRun, param is invalid!", null);
                    bitmap = null;
                }
            }
            if (bitmap != null) {
                i = this.f8577a.b(bitmap);
            } else {
                i = 1;
            }
            StringBuilder sb = new StringBuilder("onRun, time: ");
            kg8 kg8 = kg8.f6299a;
            xn.c(currentTimeMillis, sb, "FaceDetectTask", null);
            if (dVar == null || !dVar.isCancelled()) {
                return Integer.valueOf(i);
            }
            kg8.e("FaceDetectTask", "onRun, result cancelled!", null);
            return 3;
        }
        kg8.e("FaceDetectTask", "onRun, cancelled!", null);
        return 3;
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean onRelease() {
        return false;
    }

    public pn7(caa caa, vn6 vn6) {
        this.f8577a = caa;
        this.c = vn6;
    }
}
