package com.oplus.anim.model.content;

import com.oplus.aiunit.vision.az6;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.ds4;
import com.oplus.aiunit.vision.ky6;
import com.oplus.aiunit.vision.o1n;
import com.oplus.aiunit.vision.tv0;
import com.oplus.aiunit.vision.xs4;
import com.oplus.anim.model.layer.a;

/* loaded from: classes7.dex */
public final class ShapeTrimPath implements xs4 {

    /* renamed from: a  reason: collision with root package name */
    public final Type f13219a;
    public final tv0 b;
    public final tv0 c;
    public final tv0 d;
    public final boolean e;

    /* loaded from: classes7.dex */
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

    public ShapeTrimPath(String str, Type type, tv0 tv0, tv0 tv02, tv0 tv03, boolean z) {
        this.f13219a = type;
        this.b = tv0;
        this.c = tv02;
        this.d = tv03;
        this.e = z;
    }

    @Override // com.oplus.aiunit.vision.xs4
    public final ds4 a(az6 az6, ky6 ky6, a aVar) {
        return new o1n(aVar, this);
    }

    public final String toString() {
        return "Trim Path: {start: " + this.b + ", end: " + this.c + ", offset: " + this.d + "}";
    }
}
