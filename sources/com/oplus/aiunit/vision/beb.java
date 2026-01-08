package com.oplus.aiunit.vision;

import android.graphics.Color;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;

/* compiled from: JsonUtils.java */
/* loaded from: classes.dex */
public final class beb {

    /* renamed from: a  reason: collision with root package name */
    public static final JsonReader.a f2329a = JsonReader.a.a("x", "y");

    /* compiled from: JsonUtils.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2330a;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            f2330a = iArr;
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2330a[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2330a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @ColorInt
    public static int a(JsonReader jsonReader) {
        jsonReader.a();
        int Q = (int) (jsonReader.Q() * 255.0d);
        int Q2 = (int) (jsonReader.Q() * 255.0d);
        int Q3 = (int) (jsonReader.Q() * 255.0d);
        while (jsonReader.n()) {
            jsonReader.a1();
        }
        jsonReader.k();
        return Color.argb(255, Q, Q2, Q3);
    }

    public static PointF b(JsonReader jsonReader, float f) {
        int i = a.f2330a[jsonReader.t0().ordinal()];
        if (i == 1) {
            float Q = (float) jsonReader.Q();
            float Q2 = (float) jsonReader.Q();
            while (jsonReader.n()) {
                jsonReader.a1();
            }
            return new PointF(Q * f, Q2 * f);
        } else if (i == 2) {
            jsonReader.a();
            float Q3 = (float) jsonReader.Q();
            float Q4 = (float) jsonReader.Q();
            while (jsonReader.t0() != JsonReader.Token.END_ARRAY) {
                jsonReader.a1();
            }
            jsonReader.k();
            return new PointF(Q3 * f, Q4 * f);
        } else if (i == 3) {
            jsonReader.c();
            float f2 = 0.0f;
            float f3 = 0.0f;
            while (jsonReader.n()) {
                int U0 = jsonReader.U0(f2329a);
                if (U0 == 0) {
                    f2 = d(jsonReader);
                } else if (U0 != 1) {
                    jsonReader.Y0();
                    jsonReader.a1();
                } else {
                    f3 = d(jsonReader);
                }
            }
            jsonReader.m();
            return new PointF(f2 * f, f3 * f);
        } else {
            throw new IllegalArgumentException("Unknown point starts with " + jsonReader.t0());
        }
    }

    public static ArrayList c(JsonReader jsonReader, float f) {
        ArrayList arrayList = new ArrayList();
        jsonReader.a();
        while (jsonReader.t0() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.a();
            arrayList.add(b(jsonReader, f));
            jsonReader.k();
        }
        jsonReader.k();
        return arrayList;
    }

    public static float d(JsonReader jsonReader) {
        JsonReader.Token t0 = jsonReader.t0();
        int i = a.f2330a[t0.ordinal()];
        if (i == 1) {
            return (float) jsonReader.Q();
        }
        if (i == 2) {
            jsonReader.a();
            float Q = (float) jsonReader.Q();
            while (jsonReader.n()) {
                jsonReader.a1();
            }
            jsonReader.k();
            return Q;
        }
        throw new IllegalArgumentException("Unknown value for token of type " + t0);
    }
}
