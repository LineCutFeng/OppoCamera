package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.model.layer.a;
import com.oplus.aiunit.vision.es4;
import com.oplus.aiunit.vision.g1c;
import com.oplus.aiunit.vision.hhh;
import com.oplus.aiunit.vision.uv0;
import com.oplus.aiunit.vision.ww0;
import com.oplus.aiunit.vision.ys4;

/* loaded from: classes.dex */
public final class PolystarShape implements ys4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f462a;
    public final Type b;
    public final uv0 c;
    public final ww0<PointF, PointF> d;
    public final uv0 e;
    public final uv0 f;
    public final uv0 g;
    public final uv0 h;
    public final uv0 i;
    public final boolean j;

    /* loaded from: classes.dex */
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

    public PolystarShape(String str, Type type, uv0 uv0, ww0<PointF, PointF> ww0, uv0 uv02, uv0 uv03, uv0 uv04, uv0 uv05, uv0 uv06, boolean z) {
        this.f462a = str;
        this.b = type;
        this.c = uv0;
        this.d = ww0;
        this.e = uv02;
        this.f = uv03;
        this.g = uv04;
        this.h = uv05;
        this.i = uv06;
        this.j = z;
    }

    @Override // com.oplus.aiunit.vision.ys4
    public final es4 a(g1c g1c, a aVar) {
        return new hhh(g1c, aVar, this);
    }
}
