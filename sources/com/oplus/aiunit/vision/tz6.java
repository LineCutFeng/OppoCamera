package com.oplus.aiunit.vision;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.oplus.anim.model.layer.Layer;
import com.oplus.anim.parser.moshi.JsonReader;
import com.oplus.anim.parser.moshi.a;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import java.util.ArrayList;
import java.util.HashMap;
import okhttp3.httpdns.IpInfo;

/* compiled from: EffectiveCompositionParser.java */
/* loaded from: classes7.dex */
public final class tz6 {

    /* renamed from: a  reason: collision with root package name */
    public static final JsonReader.a f10588a = JsonReader.a.a("w", "h", IpInfo.COLUMN_IP, OpMergeEffect.EFFECT_NAME, "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static final JsonReader.a b = JsonReader.a.a("id", "layers", "w", "h", "p", "u");
    public static final JsonReader.a c = JsonReader.a.a("list");
    public static final JsonReader.a d = JsonReader.a.a("cm", "tm", "dr");

    public static ky6 a(a aVar) {
        float f;
        HashMap hashMap;
        ArrayList arrayList;
        SparseArrayCompat<n48> sparseArrayCompat;
        float f2;
        float f3;
        LongSparseArray<Layer> longSparseArray;
        float f4;
        HashMap hashMap2;
        ArrayList arrayList2;
        SparseArrayCompat<n48> sparseArrayCompat2;
        int i;
        LongSparseArray<Layer> longSparseArray2;
        float f5;
        float f6;
        boolean z;
        int i2;
        float f7;
        LongSparseArray<Layer> longSparseArray3;
        float f8;
        float f9;
        float c2 = s9n.c();
        LongSparseArray<Layer> longSparseArray4 = new LongSparseArray<>();
        ArrayList arrayList3 = new ArrayList();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        HashMap hashMap5 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        SparseArrayCompat<n48> sparseArrayCompat3 = new SparseArrayCompat<>();
        ky6 ky6 = new ky6();
        aVar.c();
        int i3 = 0;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        int i4 = 0;
        while (aVar.n()) {
            switch (aVar.U0(f10588a)) {
                case 0:
                    f = c2;
                    hashMap = hashMap5;
                    arrayList = arrayList4;
                    sparseArrayCompat = sparseArrayCompat3;
                    f2 = f11;
                    f3 = f12;
                    longSparseArray = longSparseArray4;
                    i4 = aVar.X();
                    longSparseArray4 = longSparseArray;
                    f10 = f10;
                    c2 = f;
                    f11 = f2;
                    arrayList4 = arrayList;
                    f12 = f3;
                    hashMap5 = hashMap;
                    sparseArrayCompat3 = sparseArrayCompat;
                case 1:
                    f = c2;
                    hashMap = hashMap5;
                    arrayList = arrayList4;
                    sparseArrayCompat = sparseArrayCompat3;
                    f2 = f11;
                    f3 = f12;
                    longSparseArray = longSparseArray4;
                    i3 = aVar.X();
                    longSparseArray4 = longSparseArray;
                    f10 = f10;
                    c2 = f;
                    f11 = f2;
                    arrayList4 = arrayList;
                    f12 = f3;
                    hashMap5 = hashMap;
                    sparseArrayCompat3 = sparseArrayCompat;
                case 2:
                    f4 = c2;
                    hashMap2 = hashMap5;
                    arrayList2 = arrayList4;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    i = i3;
                    longSparseArray2 = longSparseArray4;
                    f11 = (float) aVar.Q();
                    f10 = f10;
                    longSparseArray4 = longSparseArray2;
                    c2 = f4;
                    arrayList4 = arrayList2;
                    hashMap5 = hashMap2;
                    sparseArrayCompat3 = sparseArrayCompat2;
                    i3 = i;
                case 3:
                    f4 = c2;
                    hashMap2 = hashMap5;
                    arrayList2 = arrayList4;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    i = i3;
                    longSparseArray2 = longSparseArray4;
                    f12 = ((float) aVar.Q()) - 0.01f;
                    f10 = f10;
                    longSparseArray4 = longSparseArray2;
                    c2 = f4;
                    arrayList4 = arrayList2;
                    hashMap5 = hashMap2;
                    sparseArrayCompat3 = sparseArrayCompat2;
                    i3 = i;
                case 4:
                    f4 = c2;
                    hashMap2 = hashMap5;
                    arrayList2 = arrayList4;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    i = i3;
                    longSparseArray2 = longSparseArray4;
                    f10 = (float) aVar.Q();
                    longSparseArray4 = longSparseArray2;
                    c2 = f4;
                    arrayList4 = arrayList2;
                    hashMap5 = hashMap2;
                    sparseArrayCompat3 = sparseArrayCompat2;
                    i3 = i;
                case 5:
                    f4 = c2;
                    hashMap2 = hashMap5;
                    arrayList2 = arrayList4;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    i = i3;
                    f5 = f11;
                    f6 = f12;
                    longSparseArray2 = longSparseArray4;
                    String[] split = aVar.n0().split("\\.");
                    int parseInt = Integer.parseInt(split[0]);
                    int parseInt2 = Integer.parseInt(split[1]);
                    int parseInt3 = Integer.parseInt(split[2]);
                    if (parseInt >= 4 && (parseInt > 4 || (parseInt2 >= 4 && (parseInt2 > 4 || parseInt3 >= 0)))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        ky6.a("EffectiveAnimation only supports bodymovin >= 4.4.0");
                    }
                    f10 = f10;
                    f11 = f5;
                    f12 = f6;
                    longSparseArray4 = longSparseArray2;
                    c2 = f4;
                    arrayList4 = arrayList2;
                    hashMap5 = hashMap2;
                    sparseArrayCompat3 = sparseArrayCompat2;
                    i3 = i;
                case 6:
                    f4 = c2;
                    LongSparseArray<Layer> longSparseArray5 = longSparseArray4;
                    hashMap2 = hashMap5;
                    arrayList2 = arrayList4;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    i = i3;
                    f5 = f11;
                    f6 = f12;
                    aVar.a();
                    int i5 = 0;
                    while (aVar.n()) {
                        Layer a2 = xkb.a(aVar, ky6);
                        if (a2.e == Layer.LayerType.IMAGE) {
                            i5++;
                        }
                        arrayList3.add(a2);
                        longSparseArray5.put(a2.d, a2);
                        if (i5 > 4) {
                            l0c.b("You have " + i5 + " images. EffectiveAnimation should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                        longSparseArray5 = longSparseArray5;
                    }
                    longSparseArray2 = longSparseArray5;
                    aVar.k();
                    f10 = f10;
                    f11 = f5;
                    f12 = f6;
                    longSparseArray4 = longSparseArray2;
                    c2 = f4;
                    arrayList4 = arrayList2;
                    hashMap5 = hashMap2;
                    sparseArrayCompat3 = sparseArrayCompat2;
                    i3 = i;
                case 7:
                    arrayList2 = arrayList4;
                    f5 = f11;
                    f6 = f12;
                    aVar.a();
                    while (aVar.n()) {
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray6 = new LongSparseArray();
                        aVar.c();
                        String str = null;
                        String str2 = null;
                        int i6 = 0;
                        int i7 = 0;
                        while (aVar.n()) {
                            int U0 = aVar.U0(b);
                            if (U0 != 0) {
                                i2 = i3;
                                if (U0 == 1) {
                                    aVar.a();
                                    while (aVar.n()) {
                                        Layer a3 = xkb.a(aVar, ky6);
                                        longSparseArray6.put(a3.d, a3);
                                        arrayList5.add(a3);
                                        c2 = c2;
                                        longSparseArray4 = longSparseArray4;
                                    }
                                    f7 = c2;
                                    longSparseArray3 = longSparseArray4;
                                    aVar.k();
                                } else if (U0 == 2) {
                                    i6 = aVar.X();
                                } else if (U0 == 3) {
                                    i7 = aVar.X();
                                } else if (U0 == 4) {
                                    str2 = aVar.n0();
                                } else if (U0 != 5) {
                                    aVar.Y0();
                                    aVar.a1();
                                    f7 = c2;
                                    longSparseArray3 = longSparseArray4;
                                } else {
                                    aVar.n0();
                                }
                                c2 = f7;
                                sparseArrayCompat3 = sparseArrayCompat3;
                                i3 = i2;
                                longSparseArray4 = longSparseArray3;
                            } else {
                                i2 = i3;
                                str = aVar.n0();
                            }
                            sparseArrayCompat3 = sparseArrayCompat3;
                            i3 = i2;
                        }
                        aVar.m();
                        if (str2 != null) {
                            hashMap4.put(str, new vz6(i6, i7, str, str2));
                        } else {
                            hashMap3.put(str, arrayList5);
                        }
                        c2 = c2;
                        hashMap5 = hashMap5;
                        sparseArrayCompat3 = sparseArrayCompat3;
                        i3 = i3;
                        longSparseArray4 = longSparseArray4;
                    }
                    f4 = c2;
                    hashMap2 = hashMap5;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    i = i3;
                    aVar.k();
                    longSparseArray2 = longSparseArray4;
                    f10 = f10;
                    f11 = f5;
                    f12 = f6;
                    longSparseArray4 = longSparseArray2;
                    c2 = f4;
                    arrayList4 = arrayList2;
                    hashMap5 = hashMap2;
                    sparseArrayCompat3 = sparseArrayCompat2;
                    i3 = i;
                case 8:
                    f5 = f11;
                    f6 = f12;
                    aVar.c();
                    while (aVar.n()) {
                        if (aVar.U0(c) != 0) {
                            aVar.Y0();
                            aVar.a1();
                        } else {
                            aVar.a();
                            while (aVar.n()) {
                                JsonReader.a aVar2 = r48.f9273a;
                                aVar.c();
                                String str3 = null;
                                String str4 = null;
                                String str5 = null;
                                while (aVar.n()) {
                                    int U02 = aVar.U0(r48.f9273a);
                                    if (U02 != 0) {
                                        if (U02 == 1) {
                                            str4 = aVar.n0();
                                        } else if (U02 == 2) {
                                            str5 = aVar.n0();
                                        } else if (U02 != 3) {
                                            aVar.Y0();
                                            aVar.a1();
                                        } else {
                                            aVar.Q();
                                        }
                                        arrayList4 = arrayList4;
                                    } else {
                                        str3 = aVar.n0();
                                    }
                                }
                                aVar.m();
                                hashMap5.put(str4, new h48(str3, str4, str5));
                                arrayList4 = arrayList4;
                            }
                            aVar.k();
                        }
                    }
                    arrayList2 = arrayList4;
                    aVar.m();
                    f4 = c2;
                    hashMap2 = hashMap5;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    i = i3;
                    longSparseArray2 = longSparseArray4;
                    f10 = f10;
                    f11 = f5;
                    f12 = f6;
                    longSparseArray4 = longSparseArray2;
                    c2 = f4;
                    arrayList4 = arrayList2;
                    hashMap5 = hashMap2;
                    sparseArrayCompat3 = sparseArrayCompat2;
                    i3 = i;
                case 9:
                    f5 = f11;
                    f6 = f12;
                    aVar.a();
                    while (aVar.n()) {
                        JsonReader.a aVar3 = p48.f8335a;
                        ArrayList arrayList6 = new ArrayList();
                        aVar.c();
                        double d2 = 0.0d;
                        String str6 = null;
                        String str7 = null;
                        char c3 = 0;
                        while (aVar.n()) {
                            int U03 = aVar.U0(p48.f8335a);
                            if (U03 == 0) {
                                c3 = aVar.n0().charAt(0);
                            } else if (U03 == 1) {
                                aVar.Q();
                            } else if (U03 == 2) {
                                d2 = aVar.Q();
                            } else if (U03 == 3) {
                                str6 = aVar.n0();
                            } else if (U03 == 4) {
                                str7 = aVar.n0();
                            } else if (U03 != 5) {
                                aVar.Y0();
                                aVar.a1();
                            } else {
                                aVar.c();
                                while (aVar.n()) {
                                    if (aVar.U0(p48.b) != 0) {
                                        aVar.Y0();
                                        aVar.a1();
                                    } else {
                                        aVar.a();
                                        while (aVar.n()) {
                                            arrayList6.add((k5k) zs4.a(aVar, ky6));
                                        }
                                        aVar.k();
                                    }
                                }
                                aVar.m();
                            }
                        }
                        aVar.m();
                        n48 n48 = new n48(arrayList6, c3, d2, str6, str7);
                        sparseArrayCompat3.put(n48.hashCode(), n48);
                    }
                    aVar.k();
                    f4 = c2;
                    hashMap2 = hashMap5;
                    arrayList2 = arrayList4;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    i = i3;
                    longSparseArray2 = longSparseArray4;
                    f10 = f10;
                    f11 = f5;
                    f12 = f6;
                    longSparseArray4 = longSparseArray2;
                    c2 = f4;
                    arrayList4 = arrayList2;
                    hashMap5 = hashMap2;
                    sparseArrayCompat3 = sparseArrayCompat2;
                    i3 = i;
                case 10:
                    aVar.a();
                    while (aVar.n()) {
                        aVar.c();
                        String str8 = null;
                        float f13 = 0.0f;
                        float f14 = 0.0f;
                        while (aVar.n()) {
                            int U04 = aVar.U0(d);
                            if (U04 != 0) {
                                f8 = f12;
                                if (U04 == 1) {
                                    f9 = f11;
                                    f13 = (float) aVar.Q();
                                } else if (U04 != 2) {
                                    aVar.Y0();
                                    aVar.a1();
                                } else {
                                    f9 = f11;
                                    f14 = (float) aVar.Q();
                                }
                                f11 = f9;
                            } else {
                                f8 = f12;
                                str8 = aVar.n0();
                            }
                            f12 = f8;
                        }
                        aVar.m();
                        arrayList4.add(new o9c(str8, f13, f14));
                        f11 = f11;
                        f12 = f12;
                    }
                    f5 = f11;
                    f6 = f12;
                    aVar.k();
                    f4 = c2;
                    hashMap2 = hashMap5;
                    arrayList2 = arrayList4;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    i = i3;
                    longSparseArray2 = longSparseArray4;
                    f10 = f10;
                    f11 = f5;
                    f12 = f6;
                    longSparseArray4 = longSparseArray2;
                    c2 = f4;
                    arrayList4 = arrayList2;
                    hashMap5 = hashMap2;
                    sparseArrayCompat3 = sparseArrayCompat2;
                    i3 = i;
                default:
                    f4 = c2;
                    hashMap2 = hashMap5;
                    arrayList2 = arrayList4;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    i = i3;
                    f5 = f11;
                    f6 = f12;
                    longSparseArray2 = longSparseArray4;
                    aVar.Y0();
                    aVar.a1();
                    f10 = f10;
                    f11 = f5;
                    f12 = f6;
                    longSparseArray4 = longSparseArray2;
                    c2 = f4;
                    arrayList4 = arrayList2;
                    hashMap5 = hashMap2;
                    sparseArrayCompat3 = sparseArrayCompat2;
                    i3 = i;
            }
        }
        ky6.j = new Rect(0, 0, (int) (((float) i4) * c2), (int) (((float) i3) * c2));
        ky6.k = f11;
        ky6.l = f12;
        ky6.m = f10;
        ky6.i = arrayList3;
        ky6.h = longSparseArray4;
        ky6.c = hashMap3;
        ky6.d = hashMap4;
        ky6.g = sparseArrayCompat3;
        ky6.e = hashMap5;
        ky6.f = arrayList4;
        return ky6;
    }
}
