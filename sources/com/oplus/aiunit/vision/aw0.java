package com.oplus.aiunit.vision;

import com.oplus.anim.parser.moshi.JsonReader;
import com.oplus.anim.parser.moshi.a;
import java.util.ArrayList;

/* compiled from: AnimatablePathValueParser.java */
/* loaded from: classes7.dex */
public final class aw0 {

    /* renamed from: a  reason: collision with root package name */
    public static final JsonReader.a f2117a = JsonReader.a.a("k", "x", "y");

    public static s0k a(a aVar, ky6 ky6) {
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
                arrayList.add(new mue(ky6, ifb.b(aVar, ky6, s9n.c(), w65.f11575a, z, false)));
            }
            aVar.k();
            kfb.b(arrayList);
        } else {
            arrayList.add(new efb(ceb.b(aVar, s9n.c())));
        }
        return new s0k(arrayList);
    }

    public static uw0 b(a aVar, ky6 ky6) {
        aVar.c();
        s0k s0k = null;
        tv0 tv0 = null;
        boolean z = false;
        tv0 tv02 = null;
        while (aVar.t0() != JsonReader.Token.END_OBJECT) {
            int U0 = aVar.U0(f2117a);
            if (U0 == 0) {
                s0k = a(aVar, ky6);
            } else if (U0 != 1) {
                if (U0 != 2) {
                    aVar.Y0();
                    aVar.a1();
                } else if (aVar.t0() == JsonReader.Token.STRING) {
                    aVar.a1();
                    z = true;
                } else {
                    tv0 = t28.f(aVar, ky6, true);
                }
            } else if (aVar.t0() == JsonReader.Token.STRING) {
                aVar.a1();
                z = true;
            } else {
                tv02 = t28.f(aVar, ky6, true);
            }
        }
        aVar.m();
        if (z) {
            ky6.a("EffectiveAnimation doesn't support expressions.");
        }
        if (s0k != null) {
            return s0k;
        }
        return new iw0(tv02, tv0);
    }
}
