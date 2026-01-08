package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* compiled from: WatermarkPersonalizedEditTextureItem.kt */
/* loaded from: classes10.dex */
public final class qxn extends fy1 {

    /* renamed from: a  reason: collision with root package name */
    public final String f9207a;
    public final String b;
    public final Bitmap c;
    public final int d;
    public final String e;
    public final String f;
    public final List<rwn> g;
    public final List<String> h;
    public final Integer i;
    public final List<Float> j;
    public final List<Float> k;
    public final List<Pair<Integer, List<String>>> l;

    public qxn() {
        throw null;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qxn(String str, String str2, Bitmap bitmap, int i, String str3, String str4, ArrayList arrayList, List list, Integer num, List list2, List list3, ArrayList arrayList2, int i2) {
        super(-1, true, true, false, 8, null);
        ArrayList arrayList3 = null;
        String str5 = (i2 & 2) != 0 ? null : str;
        String str6 = (i2 & 4) != 0 ? null : str2;
        Bitmap bitmap2 = (i2 & 8) != 0 ? null : bitmap;
        int i3 = (i2 & 16) != 0 ? 3 : i;
        String str7 = (i2 & 32) != 0 ? null : str3;
        String str8 = (i2 & 64) != 0 ? null : str4;
        ArrayList arrayList4 = (i2 & 128) != 0 ? null : arrayList;
        List list4 = (i2 & 256) != 0 ? null : list;
        Integer num2 = (i2 & 512) != 0 ? null : num;
        List list5 = (i2 & 1024) != 0 ? null : list2;
        List list6 = (i2 & 2048) != 0 ? null : list3;
        arrayList3 = (i2 & 4096) == 0 ? arrayList2 : arrayList3;
        this.f9207a = str5;
        this.b = str6;
        this.c = bitmap2;
        this.d = i3;
        this.e = str7;
        this.f = str8;
        this.g = arrayList4;
        this.h = list4;
        this.i = num2;
        this.j = list5;
        this.k = list6;
        this.l = arrayList3;
    }
}
