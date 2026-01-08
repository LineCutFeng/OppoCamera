package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoAdjustEffect.kt */
/* loaded from: classes10.dex */
public final class pbn {

    /* renamed from: a  reason: collision with root package name */
    public HashMap<String, Object> f8423a;
    public HashMap<String, Object> b;
    public HashMap<String, Object> c;
    public HashMap<String, Object> d;
    public HashMap<String, Object> e;
    public final HashMap<String, Object> f;
    public HashMap<String, Object> g;

    public pbn() {
        this(null);
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        HashMap<String, Object> hashMap = this.f8423a;
        if (hashMap != null && !hashMap.isEmpty()) {
            sb.append("BasicImageAdjust = [");
            for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
                sb.append("name = " + entry.getKey() + ", value = " + entry.getValue());
            }
            sb.append(" ] \n ");
        }
        HashMap<String, Object> hashMap2 = this.b;
        if (hashMap2 != null && !hashMap2.isEmpty()) {
            sb.append("Tint, = [");
            for (Map.Entry<String, Object> entry2 : hashMap2.entrySet()) {
                sb.append("name = " + entry2.getKey() + ", value = " + entry2.getValue() + ' ');
            }
            sb.append(" ] \n");
        }
        HashMap<String, Object> hashMap3 = this.c;
        if (hashMap3 != null && !hashMap3.isEmpty()) {
            sb.append("Sharpen, = [");
            for (Map.Entry<String, Object> entry3 : hashMap3.entrySet()) {
                sb.append("name = " + entry3.getKey() + ", value = " + entry3.getValue() + ' ');
            }
            sb.append(" ] \n ");
        }
        HashMap<String, Object> hashMap4 = this.d;
        if (hashMap4 != null && !hashMap4.isEmpty()) {
            sb.append("Definition, = [");
            for (Map.Entry<String, Object> entry4 : hashMap4.entrySet()) {
                sb.append("name = " + entry4.getKey() + ", value = " + entry4.getValue() + ' ');
            }
            sb.append(" ] \n");
        }
        HashMap<String, Object> hashMap5 = this.e;
        if (hashMap5 != null && !hashMap5.isEmpty()) {
            sb.append("Vivid Vignette, = [");
            for (Map.Entry<String, Object> entry5 : hashMap5.entrySet()) {
                sb.append("name = " + entry5.getKey() + ", value = " + entry5.getValue() + ' ');
            }
            sb.append(" ] \n");
        }
        HashMap<String, Object> hashMap6 = this.f;
        if (hashMap6 != null && !hashMap6.isEmpty()) {
            sb.append("Vivid Vignette, = [");
            for (Map.Entry<String, Object> entry6 : hashMap6.entrySet()) {
                sb.append("name = " + entry6.getKey() + ", value = " + entry6.getValue() + ' ');
            }
            sb.append(" ] \n ");
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pbn)) {
            return false;
        }
        pbn pbn = (pbn) obj;
        if (Intrinsics.areEqual(this.f8423a, pbn.f8423a) && Intrinsics.areEqual(this.b, pbn.b) && Intrinsics.areEqual(this.c, pbn.c) && Intrinsics.areEqual(this.d, pbn.d) && Intrinsics.areEqual(this.e, pbn.e) && Intrinsics.areEqual(this.f, pbn.f) && Intrinsics.areEqual(this.g, pbn.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        HashMap<String, Object> hashMap = this.f8423a;
        int i7 = 0;
        if (hashMap == null) {
            i = 0;
        } else {
            i = hashMap.hashCode();
        }
        int i8 = i * 31;
        HashMap<String, Object> hashMap2 = this.b;
        if (hashMap2 == null) {
            i2 = 0;
        } else {
            i2 = hashMap2.hashCode();
        }
        int i9 = (i8 + i2) * 31;
        HashMap<String, Object> hashMap3 = this.c;
        if (hashMap3 == null) {
            i3 = 0;
        } else {
            i3 = hashMap3.hashCode();
        }
        int i10 = (i9 + i3) * 31;
        HashMap<String, Object> hashMap4 = this.d;
        if (hashMap4 == null) {
            i4 = 0;
        } else {
            i4 = hashMap4.hashCode();
        }
        int i11 = (i10 + i4) * 31;
        HashMap<String, Object> hashMap5 = this.e;
        if (hashMap5 == null) {
            i5 = 0;
        } else {
            i5 = hashMap5.hashCode();
        }
        int i12 = (i11 + i5) * 31;
        HashMap<String, Object> hashMap6 = this.f;
        if (hashMap6 == null) {
            i6 = 0;
        } else {
            i6 = hashMap6.hashCode();
        }
        int i13 = (i12 + i6) * 31;
        HashMap<String, Object> hashMap7 = this.g;
        if (hashMap7 != null) {
            i7 = hashMap7.hashCode();
        }
        return i13 + i7;
    }

    public final String toString() {
        return "VideoAdjustEffect(basicImageAdjustPropertyMap=" + this.f8423a + ", tintMapProperty=" + this.b + ", sharpenPropertyMap=" + this.c + ", definitionPropertyMap=" + this.d + ", vignettePropertyMap=" + this.e + ", vignetteColorPropertyMap=" + this.f + ", denoisePropertyMap=" + this.g + ')';
    }

    public pbn(Object obj) {
        this.f8423a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
    }
}
