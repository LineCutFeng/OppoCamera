package com.oplus.anim.model.content;

import android.graphics.PointF;
import com.oplus.aiunit.vision.az6;
import com.oplus.aiunit.vision.ds4;
import com.oplus.aiunit.vision.ihh;
import com.oplus.aiunit.vision.ky6;
import com.oplus.aiunit.vision.tv0;
import com.oplus.aiunit.vision.uw0;
import com.oplus.aiunit.vision.xs4;
import com.oplus.anim.model.layer.a;

/* loaded from: classes7.dex */
public final class PolystarShape implements xs4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f13216a;
    public final Type b;
    public final tv0 c;
    public final uw0<PointF, PointF> d;
    public final tv0 e;
    public final tv0 f;
    public final tv0 g;
    public final tv0 h;
    public final tv0 i;
    public final boolean j;
    public final boolean k;

    /* loaded from: classes7.dex */
    public enum Type {
        STAR(1),
        POLYGON(2);
        
        private final int value;

        Type(int i) {
            this.value = i;
        }

        public static Type forValue(int i) {
            Type[] values = values();
            for (Type type : values) {
                if (type.value == i) {
                    return type;
                }
            }
            return null;
        }
    }

    public PolystarShape(String str, Type type, tv0 tv0, uw0<PointF, PointF> uw0, tv0 tv02, tv0 tv03, tv0 tv04, tv0 tv05, tv0 tv06, boolean z, boolean z2) {
        this.f13216a = str;
        this.b = type;
        this.c = tv0;
        this.d = uw0;
        this.e = tv02;
        this.f = tv03;
        this.g = tv04;
        this.h = tv05;
        this.i = tv06;
        this.j = z;
        this.k = z2;
    }

    @Override // com.oplus.aiunit.vision.xs4
    public final ds4 a(az6 az6, ky6 ky6, a aVar) {
        return new ihh(az6, aVar, this);
    }
}
