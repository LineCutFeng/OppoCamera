package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.oplus.anim.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: ShapeDataParser.java */
/* loaded from: classes7.dex */
public final class e5k implements nan<c5k> {

    /* renamed from: a  reason: collision with root package name */
    public static final e5k f3552a = new e5k();
    public static final JsonReader.a b = JsonReader.a.a("c", "v", "i", "o");

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.nan
    public final c5k b(JsonReader jsonReader, float f) {
        if (jsonReader.t0() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.a();
        }
        jsonReader.c();
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        boolean z = false;
        while (jsonReader.n()) {
            int U0 = jsonReader.U0(b);
            if (U0 == 0) {
                z = jsonReader.s();
            } else if (U0 == 1) {
                arrayList = ceb.c(jsonReader, f);
            } else if (U0 == 2) {
                arrayList2 = ceb.c(jsonReader, f);
            } else if (U0 != 3) {
                jsonReader.Y0();
                jsonReader.a1();
            } else {
                arrayList3 = ceb.c(jsonReader, f);
            }
        }
        jsonReader.m();
        if (jsonReader.t0() == JsonReader.Token.END_ARRAY) {
            jsonReader.k();
        }
        if (arrayList == null || arrayList2 == null || arrayList3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        } else if (arrayList.isEmpty()) {
            return new c5k(new PointF(), false, Collections.emptyList());
        } else {
            int size = arrayList.size();
            PointF pointF = (PointF) arrayList.get(0);
            ArrayList arrayList4 = new ArrayList(size);
            for (int i = 1; i < size; i++) {
                PointF pointF2 = (PointF) arrayList.get(i);
                int i2 = i - 1;
                arrayList4.add(new i05(w0d.a((PointF) arrayList.get(i2), (PointF) arrayList3.get(i2)), w0d.a(pointF2, (PointF) arrayList2.get(i)), pointF2));
            }
            if (z) {
                PointF pointF3 = (PointF) arrayList.get(0);
                int i3 = size - 1;
                arrayList4.add(new i05(w0d.a((PointF) arrayList.get(i3), (PointF) arrayList3.get(i3)), w0d.a(pointF3, (PointF) arrayList2.get(0)), pointF3));
            }
            return new c5k(pointF, z, arrayList4);
        }
    }
}
