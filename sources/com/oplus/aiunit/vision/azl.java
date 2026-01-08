package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.aiunit.vision.re8;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;

/* compiled from: TextureClipRotateTask.java */
/* loaded from: classes10.dex */
public final class azl implements re8.a<yyl> {

    /* renamed from: a  reason: collision with root package name */
    public final yyl f2162a;
    public final Matrix b;
    public final Pose c;
    public final RectF d;

    public azl(yyl yyl, Matrix matrix, RectF rectF, Pose pose) {
        this.f2162a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.f2162a = yyl;
        this.b = matrix;
        this.c = pose;
        this.d = rectF;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean a(re8.c cVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        if (cVar.d != null) {
            z = true;
        } else {
            z = false;
        }
        yyl yyl = this.f2162a;
        if (yyl != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        RectF rectF = this.d;
        if (rectF == null || rectF.isEmpty()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (this.b != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        Object[] objArr = new Object[5];
        objArr[0] = Boolean.valueOf(z);
        if (yyl == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        objArr[1] = Boolean.valueOf(z5);
        if (yyl == null || !yyl.g()) {
            z6 = false;
        } else {
            z6 = true;
        }
        objArr[2] = Boolean.valueOf(z6);
        objArr[3] = Boolean.valueOf(z3);
        objArr[4] = Boolean.valueOf(z4);
        kg8.e("TextureClipRotateTask", String.format("[onPrepare] isCanvasValid = %s, isTextureNull = %s, isTextureValid = %s, isClipRectValid = %s, isTransformValid = %s", objArr), null);
        if (!z || !z2 || !z3 || !z4) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(18:8|(1:10)|11|(16:13|(1:(2:16|(2:18|(1:21))(1:22))(1:23))(1:24)|25|26|(11:31|(2:33|(2:35|(1:38))(1:39))(1:40)|41|(1:43)|44|59|45|(1:48)|49|50|(1:54))|37|41|(0)|44|59|45|(0)|48|49|50|(0))|20|26|(0)|37|41|(0)|44|59|45|(0)|48|49|50|(0)) */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x023e, code lost:
        r3 = null;
        com.oplus.aiunit.vision.kg8.o("TextureClipRotateTask", "[TextureClipRotateTask] RTT failed, task halt!", null);
        r6.i();
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0163  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0166  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0168 A[FALL_THROUGH, PHI: r9 
      PHI: (r9v21 int) = (r9v8 int), (r9v22 int) binds: [B:26:0x0160, B:28:0x0166] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x016d  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x01f3  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0202 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0251  */
    @Override // com.oplus.aiunit.vision.re8.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(com.oplus.aiunit.vision.re8.c r33) {
        /*
        // Method dump skipped, instructions count: 630
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.azl.b(com.oplus.aiunit.vision.re8$c):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean onRelease() {
        return false;
    }
}
