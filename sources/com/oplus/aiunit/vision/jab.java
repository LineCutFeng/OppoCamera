package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.na1;
import com.oplus.gallery.foundation.cvimageprocess.detect.FaceDetectVendor;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IpuFaceDetectTask.kt */
/* loaded from: classes10.dex */
public final class jab implements na1.b<on7> {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f5816a;
    public final m9b b;

    public jab(Bitmap bitmap, m9b m9b) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(m9b, "ipuBeautyExtendData");
        this.f5816a = bitmap;
        this.b = m9b;
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean a() {
        if (this.f5816a == null || this.b == null) {
            return false;
        }
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.na1.b
    public final on7 b(na1.d dVar) {
        if (dVar == null || !dVar.isCancelled()) {
            long currentTimeMillis = System.currentTimeMillis();
            FaceDetectVendor faceDetectVendor = FaceDetectVendor.IPU_BEAUTY;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            un7 un7 = new un7(faceDetectVendor, context);
            try {
                Bitmap bitmap = this.f5816a;
                m9b m9b = this.b;
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Intrinsics.checkNotNullParameter(m9b, "inputData");
                on7 a2 = ((eaa) un7.f10895a.getValue()).a(bitmap, m9b);
                AutoCloseableKt.closeFinally(un7, null);
                kg8.P("IpuFaceDetectTask", null, new hab(currentTimeMillis), 2);
                if (dVar == null || !dVar.isCancelled()) {
                    return a2;
                }
                kg8.c("IpuFaceDetectTask", 5, iab.INSTANCE);
                return new on7(false);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(un7, th);
                    throw th2;
                }
            }
        } else {
            kg8.c("IpuFaceDetectTask", 5, gab.INSTANCE);
            return new on7(false);
        }
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean onRelease() {
        return false;
    }
}
