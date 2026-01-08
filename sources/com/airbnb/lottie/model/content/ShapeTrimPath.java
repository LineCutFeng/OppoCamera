package com.airbnb.lottie.model.content;

import com.airbnb.lottie.model.layer.a;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.es4;
import com.oplus.aiunit.vision.g1c;
import com.oplus.aiunit.vision.p1n;
import com.oplus.aiunit.vision.uv0;
import com.oplus.aiunit.vision.ys4;

/* loaded from: classes.dex */
public final class ShapeTrimPath implements ys4 {

    /* renamed from: a  reason: collision with root package name */
    public final Type f465a;
    public final uv0 b;
    public final uv0 c;
    public final uv0 d;
    public final boolean e;

    /* loaded from: classes.dex */
    public enum Type {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static Type forId(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException(bic.a("Unknown trim path type ", i));
        }
    }

    public ShapeTrimPath(String str, Type type, uv0 uv0, uv0 uv02, uv0 uv03, boolean z) {
        this.f465a = type;
        this.b = uv0;
        this.c = uv02;
        this.d = uv03;
        this.e = z;
    }

    @Override // com.oplus.aiunit.vision.ys4
    public final es4 a(g1c g1c, a aVar) {
        return new p1n(aVar, this);
    }

    public final String toString() {
        return "Trim Path: {start: " + this.b + ", end: " + this.c + ", offset: " + this.d + "}";
    }
}
