package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import com.oplus.gallery.foundation.opengl.transform.Vector;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VectorsTimeAnimator.kt */
/* loaded from: classes9.dex */
public final class xan extends i9m {
    public float j;
    public Float k;
    public final ArrayList<Vector> h = new ArrayList<>();
    public final ArrayList<Vector> i = new ArrayList<>();
    public boolean l = true;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xan(PathInterpolator pathInterpolator) {
        super(pathInterpolator);
        Intrinsics.checkNotNullParameter(pathInterpolator, "interpolator");
    }

    public final Vector b(int i) {
        Vector vector;
        float f;
        ArrayList<Vector> arrayList = this.h;
        if (arrayList.size() > i) {
            ArrayList<Vector> arrayList2 = this.i;
            if (arrayList2.size() > i) {
                Vector vector2 = arrayList.get(i);
                Intrinsics.checkNotNullExpressionValue(vector2, "get(...)");
                Vector vector3 = vector2;
                Vector vector4 = arrayList2.get(i);
                Intrinsics.checkNotNullExpressionValue(vector4, "get(...)");
                Vector vector5 = vector4;
                Intrinsics.checkNotNullParameter(vector3, "start");
                Intrinsics.checkNotNullParameter(vector5, "end");
                if (this.l) {
                    float f2 = 1.0f;
                    if (this.f) {
                        if (this.k == null) {
                            float a2 = a();
                            if (a2 < 1.0f) {
                                float f3 = this.j;
                                if (f3 < 1.0f) {
                                    f = (a2 - f3) / (1.0f - f3);
                                    this.j = a2;
                                    this.k = Float.valueOf(f);
                                    Unit unit = Unit.INSTANCE;
                                }
                            }
                            f = 1.0f;
                            this.j = a2;
                            this.k = Float.valueOf(f);
                            Unit unit = Unit.INSTANCE;
                        }
                        Float f4 = this.k;
                        if (f4 != null) {
                            f2 = f4.floatValue();
                        }
                        vector = Vector.diffSmooth(vector3, vector5, (Vector) null, Float.valueOf(f2));
                    } else {
                        float a3 = a();
                        if (a3 < 1.0f) {
                            float f5 = this.j;
                            if (f5 < 1.0f) {
                                f2 = (a3 - f5) / (1.0f - f5);
                            }
                        }
                        this.j = a3;
                        vector = Vector.diffSmooth(vector3, vector5, (Vector) null, Float.valueOf(f2));
                    }
                    Intrinsics.checkNotNull(vector);
                    return vector;
                }
                Vector diffSmooth = Vector.diffSmooth(vector3, vector5, null);
                Intrinsics.checkNotNull(diffSmooth);
                return diffSmooth;
            }
        }
        return null;
    }

    public final void c() {
        this.d = true;
        this.c = System.currentTimeMillis();
        this.e = false;
        this.j = 0.0f;
    }
}
