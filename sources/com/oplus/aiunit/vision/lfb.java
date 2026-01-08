package com.oplus.aiunit.vision;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;

/* compiled from: KeyframesParser.java */
/* loaded from: classes.dex */
public final class lfb {

    /* renamed from: a  reason: collision with root package name */
    public static final JsonReader.a f6746a = JsonReader.a.a("k");

    public static ArrayList a(JsonReader jsonReader, y0c y0c, float f, oan oan, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.t0() == JsonReader.Token.STRING) {
            y0c.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.c();
        while (jsonReader.n()) {
            if (jsonReader.U0(f6746a) != 0) {
                jsonReader.a1();
            } else if (jsonReader.t0() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.a();
                if (jsonReader.t0() == JsonReader.Token.NUMBER) {
                    arrayList.add(jfb.b(jsonReader, y0c, f, oan, false, z));
                } else {
                    while (jsonReader.n()) {
                        arrayList.add(jfb.b(jsonReader, y0c, f, oan, true, z));
                    }
                }
                jsonReader.k();
            } else {
                arrayList.add(jfb.b(jsonReader, y0c, f, oan, false, z));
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
            ffb ffb = (ffb) arrayList.get(i2);
            i2++;
            ffb ffb2 = (ffb) arrayList.get(i2);
            ffb.h = Float.valueOf(ffb2.g);
            if (ffb.c == 0 && (t = ffb2.b) != 0) {
                ffb.c = t;
                if (ffb instanceof nue) {
                    ((nue) ffb).d();
                }
            }
        }
        ffb ffb3 = (ffb) arrayList.get(i);
        if ((ffb3.b == 0 || ffb3.c == 0) && arrayList.size() > 1) {
            arrayList.remove(ffb3);
        }
    }
}
