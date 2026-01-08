package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.aiunit.vision.na1;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrImageClipAndRotate.kt */
/* loaded from: classes10.dex */
public final class hp9 implements tra {

    /* renamed from: a  reason: collision with root package name */
    public final vn6 f5167a;

    public hp9(vn6 vn6) {
        Intrinsics.checkNotNullParameter(vn6, "adapter");
        this.f5167a = vn6;
    }

    @Override // com.oplus.aiunit.vision.tra
    public final boolean a(yyl yyl, Matrix matrix, RectF rectF, Pose pose, Function2<? super yyl, ? super Bitmap, Unit> function2) {
        Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(matrix, "imageMatrix");
        Intrinsics.checkNotNullParameter(rectF, "imageClipRect");
        Intrinsics.checkNotNullParameter(pose, "imagePose");
        Intrinsics.checkNotNullParameter(function2, "onDone");
        vn6 vn6 = this.f5167a;
        float f = ((float) vn6.b.e.f()) / ((float) yyl.f());
        Matrix matrix2 = new Matrix();
        matrix2.set(matrix);
        matrix2.scale(f, f, 1.0f);
        Pose pose2 = new Pose();
        pose2.set(pose.getX(), pose.getY(), (int) pose.getZ(), pose.getScaleX() * f, pose.getScaleY() * f, pose.getScaleZ() * f, pose.getRotate());
        Triple triple = new Triple(matrix2, rectF, pose2);
        vn6.h.b(new azl(yyl, (Matrix) triple.component1(), (RectF) triple.component2(), (Pose) triple.component3()), new na1.c() { // from class: com.oplus.aiunit.vision.gp9
            @Override // com.oplus.aiunit.vision.na1.c
            public final void a(Object obj) {
                yyl yyl2 = (yyl) obj;
                Function2 function22 = Function2.this;
                Intrinsics.checkNotNullParameter(function22, "$onDone");
                Bitmap a0 = pe8.a0(yyl2.e(), yyl2.f(), yyl2.d());
                Bitmap copy = a0.copy(Bitmap.Config.ALPHA_8, true);
                a0.recycle();
                function22.invoke(yyl2, copy);
            }
        });
        return true;
    }
}
