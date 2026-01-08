package com.oplus.aiunit.vision;

import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import java.util.HashMap;

/* compiled from: AdjustEffectConverter.kt */
/* loaded from: classes10.dex */
public final class bv {
    public static pbn a(gv gvVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        pbn pbn = new pbn(null);
        HashMap<String, Object> hashMap = new HashMap<>();
        float f15 = 0.0f;
        if (gvVar.w) {
            f = gvVar.v;
        } else {
            f = 0.0f;
        }
        hashMap.put(Const.NVE_KEY_ADJUSTMENT_BRIGHTNESS, Float.valueOf(f));
        if (gvVar.o) {
            f2 = gvVar.n;
        } else {
            f2 = 0.0f;
        }
        hashMap.put("Contrast", Float.valueOf(f2));
        if (gvVar.I) {
            f3 = gvVar.H;
        } else {
            f3 = 0.0f;
        }
        hashMap.put("Saturation", Float.valueOf(f3));
        if (gvVar.u) {
            f4 = gvVar.t;
        } else {
            f4 = 0.0f;
        }
        hashMap.put(Const.NVE_KEY_ADJUSTMENT_VIBRANCE, Float.valueOf(f4));
        if (gvVar.m) {
            f5 = gvVar.l;
        } else {
            f5 = 0.0f;
        }
        hashMap.put(Const.NVE_KEY_ADJUSTMENT_EXPOSURE, Float.valueOf(f5));
        if (gvVar.s) {
            f6 = gvVar.r;
        } else {
            f6 = 0.0f;
        }
        hashMap.put(Const.NVE_KEY_ADJUSTMENT_HIGHLIGHT, Float.valueOf(f6));
        if (gvVar.y) {
            f7 = gvVar.x;
        } else {
            f7 = 0.0f;
        }
        hashMap.put(Const.NVE_KEY_ADJUSTMENT_SHADOW, Float.valueOf(f7));
        if (gvVar.K) {
            f8 = gvVar.J;
        } else {
            f8 = 0.0f;
        }
        hashMap.put(Const.NVE_KEY_ADJUSTMENT_BLACKPOINT, Float.valueOf(f8));
        if (gvVar.O) {
            f9 = gvVar.N;
        } else {
            f9 = 0.0f;
        }
        hashMap.put(Const.NVE_KEY_ADJUSTMENT_BRILLIANCE, Float.valueOf(f9));
        pbn.f8423a = hashMap;
        HashMap<String, Object> hashMap2 = new HashMap<>();
        if (gvVar.q) {
            f10 = gvVar.p;
        } else {
            f10 = 0.0f;
        }
        hashMap2.put(Const.NVE_KEY_TINT_TEMPERATURE, Float.valueOf(f10));
        if (gvVar.A) {
            f11 = gvVar.z;
        } else {
            f11 = 0.0f;
        }
        hashMap2.put("Tint", Float.valueOf(f11));
        pbn.b = hashMap2;
        HashMap<String, Object> hashMap3 = new HashMap<>();
        if (gvVar.C) {
            f12 = gvVar.B;
        } else {
            f12 = 0.0f;
        }
        hashMap3.put(Const.NVE_KEY_SHARPEN_AMOUNT, Float.valueOf(f12));
        hashMap3.put("Radius", Float.valueOf(5.0f));
        pbn.c = hashMap3;
        HashMap<String, Object> hashMap4 = new HashMap<>();
        if (gvVar.E) {
            f13 = gvVar.D;
        } else {
            f13 = 0.0f;
        }
        hashMap4.put("Intensity", Float.valueOf(f13));
        pbn.d = hashMap4;
        HashMap<String, Object> hashMap5 = new HashMap<>();
        if (gvVar.G) {
            f14 = gvVar.F;
        } else {
            f14 = 0.0f;
        }
        hashMap5.put("Intensity", Float.valueOf(f14));
        pbn.e = hashMap5;
        HashMap<String, Object> hashMap6 = new HashMap<>();
        if (gvVar.M) {
            f15 = gvVar.L;
        }
        hashMap6.put("Intensity", Float.valueOf(f15));
        hashMap6.put(Const.NVE_KEY_DENOISE_TYPE, 1);
        pbn.g = hashMap6;
        if (bi8.J()) {
            kg8.b("AdjustEffectConverter", 5, "adjustRecordToOliveEditAdjust, record = " + gvVar + " , \n olivieEditAdjust = " + pbn.a());
        }
        return pbn;
    }
}
