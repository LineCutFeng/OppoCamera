package com.oplus.aiunit.vision;

import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Batch.kt */
/* loaded from: classes9.dex */
public abstract class kz1<T> {

    /* renamed from: a  reason: collision with root package name */
    public kz1<T> f6552a;
    public List<cyj> b = new ArrayList();
    public List<cyj> c = new ArrayList();
    public List<cq1> d = new ArrayList();
    public List<cq1> e = new ArrayList();

    public static Pair a(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "infoList");
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            cq1 cq1 = (cq1) it.next();
            int i = cq1.c;
            if (i == 1) {
                arrayList2.add(cq1);
            } else if (i != 3) {
                gf2.a(new StringBuilder("classifyInfoByMediaType. unknown media type: "), cq1.c, "Batch", null);
            } else {
                arrayList3.add(cq1);
            }
        }
        return new Pair(arrayList2, arrayList3);
    }

    public static int c(String str, List list) {
        Intrinsics.checkNotNullParameter(str, FFmpegMediaMetadataRetriever.METADATA_KEY_DATE);
        Intrinsics.checkNotNullParameter(list, "countOfPerNodeWhichScanned");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            cyj cyj = (cyj) it.next();
            if (Intrinsics.areEqual(cyj.f3046a, str)) {
                return i;
            }
            if (cyj.f3046a.compareTo(str) < 0) {
                return -1;
            }
            i = i2;
        }
        return -1;
    }

    public abstract pz1 b();

    public final T d() {
        String str;
        Boolean bool;
        boolean z;
        kz1<T> kz1;
        if (!f()) {
            return (T) b();
        }
        StringBuilder sb = new StringBuilder("getNextBatchData. nextBatch{");
        kz1<T> kz12 = this.f6552a;
        if (kz12 != null) {
            str = kz12.getClass().getSimpleName();
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("}.getNextBatchData  hasNext:");
        kz1<T> kz13 = this.f6552a;
        if (kz13 != null) {
            bool = Boolean.valueOf(kz13.e());
        } else {
            bool = null;
        }
        sb.append(bool);
        kg8.e("Batch", sb.toString(), null);
        kz1<T> kz14 = this.f6552a;
        boolean z2 = true;
        if (kz14 == null || kz14.e()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            g();
        }
        kz1<T> kz15 = this.f6552a;
        if (kz15 == null || !kz15.e()) {
            z2 = false;
        }
        if (!z2 || (kz1 = this.f6552a) == null) {
            return null;
        }
        return kz1.d();
    }

    public abstract boolean e();

    public abstract boolean f();

    public abstract void g();
}
