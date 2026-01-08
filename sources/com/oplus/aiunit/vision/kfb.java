package com.oplus.aiunit.vision;

import com.oplus.anim.parser.moshi.JsonReader;
import java.util.ArrayList;

/* compiled from: KeyframesParser.java */
/* loaded from: classes7.dex */
public final class kfb {

    /* renamed from: a  reason: collision with root package name */
    public static final JsonReader.a f6285a = JsonReader.a.a("k");

    public static ArrayList a(JsonReader jsonReader, ky6 ky6, float f, nan nan, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.t0() == JsonReader.Token.STRING) {
            ky6.a("Effective doesn't support expressions.");
            return arrayList;
        }
        jsonReader.c();
        while (jsonReader.n()) {
            if (jsonReader.U0(f6285a) != 0) {
                jsonReader.a1();
            } else if (jsonReader.t0() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.a();
                if (jsonReader.t0() == JsonReader.Token.NUMBER) {
                    arrayList.add(ifb.b(jsonReader, ky6, f, nan, false, z));
                } else {
                    while (jsonReader.n()) {
                        arrayList.add(ifb.b(jsonReader, ky6, f, nan, true, z));
                    }
                }
                jsonReader.k();
            } else {
                arrayList.add(ifb.b(jsonReader, ky6, f, nan, false, z));
            }
        }
        jsonReader.m();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i;
        T t;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            efb efb = (efb) arrayList.get(i2);
            i2++;
            efb efb2 = (efb) arrayList.get(i2);
            efb.h = Float.valueOf(efb2.g);
            if (efb.c == 0 && (t = efb2.b) != 0) {
                efb.c = t;
                if (efb instanceof mue) {
                    ((mue) efb).d();
                }
            }
        }
        efb efb3 = (efb) arrayList.get(i);
        if ((efb3.b == 0 || efb3.c == 0) && arrayList.size() > 1) {
            arrayList.remove(efb3);
        }
    }
}
