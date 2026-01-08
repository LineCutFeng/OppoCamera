package com.oplus.aiunit.vision;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.parser.moshi.a;
import java.util.ArrayList;

/* compiled from: AnimatablePathValueParser.java */
/* loaded from: classes.dex */
public final class bw0 {

    /* renamed from: a  reason: collision with root package name */
    public static final JsonReader.a f2550a = JsonReader.a.a("k", "x", "y");

    public static zv0 a(a aVar, y0c y0c) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (aVar.t0() == JsonReader.Token.BEGIN_ARRAY) {
            aVar.a();
            while (aVar.n()) {
                if (aVar.t0() == JsonReader.Token.BEGIN_OBJECT) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new nue(y0c, jfb.b(aVar, y0c, q9n.c(), wrb.f11823a, z, false)));
            }
            aVar.k();
            lfb.b(arrayList);
        } else {
            arrayList.add(new ffb(beb.b(aVar, q9n.c())));
        }
        return new zv0(arrayList);
    }

    public static ww0 b(a aVar, y0c y0c) {
        aVar.c();
        zv0 zv0 = null;
        uv0 uv0 = null;
        boolean z = false;
        uv0 uv02 = null;
        while (aVar.t0() != JsonReader.Token.END_OBJECT) {
            int U0 = aVar.U0(f2550a);
            if (U0 == 0) {
                zv0 = a(aVar, y0c);
            } else if (U0 != 1) {
                if (U0 != 2) {
                    aVar.Y0();
                    aVar.a1();
                } else if (aVar.t0() == JsonReader.Token.STRING) {
                    aVar.a1();
                    z = true;
                } else {
                    uv0 = s58.I(aVar, y0c, true);
                }
            } else if (aVar.t0() == JsonReader.Token.STRING) {
                aVar.a1();
                z = true;
            } else {
                uv02 = s58.I(aVar, y0c, true);
            }
        }
        aVar.m();
        if (z) {
            y0c.a("Lottie doesn't support expressions.");
        }
        if (zv0 != null) {
            return zv0;
        }
        return new jw0(uv02, uv0);
    }
}
