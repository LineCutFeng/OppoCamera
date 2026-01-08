package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class rc3 implements tra {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ tc3 f9365a;

    public /* synthetic */ rc3(tc3 tc3) {
        this.f9365a = tc3;
    }

    @Override // com.oplus.aiunit.vision.tra
    public final boolean a(yyl yyl, Matrix matrix, RectF rectF, Pose pose, Function2 function2) {
        tc3 tc3 = this.f9365a;
        tc3.getClass();
        tc3.f.b(new azl(yyl, matrix, rectF, pose), new pu(tc3.c, tc3.k, new Function2() { // from class: com.oplus.aiunit.vision.sc3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return (Unit) Function2.this.invoke((yyl) obj, (Bitmap) obj2);
            }
        }));
        return true;
    }
}
