package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.w15;
import com.oplus.aiunit.vision.y15;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class xo7 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12209a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xo7(Object obj, int i) {
        this.f12209a = i;
        this.b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v3, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r12v12, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        HashMap hashMap;
        Iterator it;
        long j;
        Object[] objArr;
        Object obj2;
        Closeable closeable;
        Cursor cursor;
        int i = this.f12209a;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                fp7 fp7 = (fp7) obj3;
                List<qlc> list = (List) obj;
                fp7.getClass();
                Throwable th = null;
                kg8.e("GalleryScan.FaceScanner", "loopScanUpdateInvisibleFace", null);
                long currentTimeMillis = System.currentTimeMillis();
                HashMap hashMap2 = new HashMap();
                ArrayList arrayList = new ArrayList();
                for (qlc qlc : list) {
                    arrayList.add(qlc.w());
                }
                Intrinsics.checkNotNullParameter(arrayList, "pathList");
                HashMap hashMap3 = new HashMap();
                if (arrayList.isEmpty()) {
                    kg8.H("GalleryScanPersonPetProviderHelper", 3, gp8.INSTANCE);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        Result.Companion companion = Result.Companion;
                        StringBuilder sb = new StringBuilder();
                        sb.append("face_visible != 1 ");
                        sb.append(" AND _data IN (");
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            sb.append("\"");
                            sb.append((String) it2.next());
                            sb.append("\"");
                            sb.append(",");
                        }
                        sb.deleteCharAt(sb.length() - 1);
                        sb.append(")");
                        ebi.a aVar = new ebi.a();
                        aVar.f6623a = 0;
                        aVar.b = 6;
                        aVar.f = yn8.d;
                        aVar.g = sb.toString();
                        aVar.m = new e93();
                        closeable = (Closeable) j35.b.c(new ebi(aVar));
                        cursor = (Cursor) closeable;
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (!(cursor == null || cursor.getCount() == 0)) {
                        boolean addAll = arrayList2.addAll(y15.a.b(cursor));
                        CloseableKt.closeFinally(closeable, null);
                        obj2 = Result.m99constructorimpl(Boolean.valueOf(addAll));
                        Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
                        if (r0 != null) {
                            kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new hp8(r0), 4);
                        }
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            y15 y15 = (y15) it3.next();
                            String str = y15.i;
                            Object obj4 = hashMap3.get(str);
                            if (obj4 == null) {
                                obj4 = new ArrayList();
                                if (str != null) {
                                    hashMap3.put(str, obj4);
                                }
                            }
                            ((ArrayList) obj4).add(y15);
                        }
                    }
                    CloseableKt.closeFinally(closeable, null);
                }
                Iterator it4 = list.iterator();
                while (true) {
                    int i2 = 1;
                    if (it4.hasNext()) {
                        qlc qlc2 = (qlc) it4.next();
                        String w = qlc2.w();
                        if (fp7.e.containsKey(w)) {
                            kg8.K("GalleryScan.FaceScanner", "loopScanUpdateInvisibleFace, path: " + qlc2.b + ",  this file is abort file!", th);
                        } else {
                            zc2 zc2 = zc2.f12928a;
                            String w2 = qlc2.w();
                            zc2.getClass();
                            zc2.d(w2);
                            boolean z = at8.d;
                            if (z) {
                                kg8.A("GalleryScan.FaceScanner", "loopScanUpdateInvisibleFace, path: " + qlc2.b);
                            }
                            int G = qlc2.G();
                            baa baa = fp7.j;
                            if (G == 1) {
                                Bitmap thumbnail = fp7.getThumbnail(qlc2);
                                if (thumbnail != null) {
                                    objArr = baa.H5(qlc2, thumbnail, qlc2.K());
                                } else {
                                    kg8.K("GalleryScan.FaceScanner", "loopScanUpdateInvisibleFace, thumbnail is null, LocalImage: " + qlc2, th);
                                }
                            } else if (fp7.isVideoAllowScan((lxb) qlc2)) {
                                qlc2.F();
                                objArr = baa.v8(w);
                            } else {
                                objArr = th;
                            }
                            if (objArr == 0) {
                                kg8.G(3, "GalleryScan.FaceScanner", "loopScanUpdateInvisibleFace, imageFeature is null, LocalImage: " + qlc2);
                            } else {
                                if (z) {
                                    kg8.A("GalleryScan.FaceScanner", "loopScanUpdateInvisibleFace, filePath-end: " + w);
                                }
                                kg8.e("GalleryScan.FaceScanner", "loopScanUpdateInvisibleFace, filePath" + w, th);
                                long currentTimeMillis2 = System.currentTimeMillis();
                                ArrayList arrayList3 = (ArrayList) hashMap3.get(w);
                                if (arrayList3 != null && !arrayList3.isEmpty()) {
                                    if (objArr.length > 0) {
                                        int length = objArr.length;
                                        int i3 = 0;
                                        hta[] htaArr = objArr;
                                        while (i3 < length) {
                                            hta hta = htaArr[i3];
                                            kg8.f("GalleryScan.FaceScanner", null, new fs3(hta, i2));
                                            Iterator it5 = arrayList3.iterator();
                                            hta[] htaArr2 = htaArr;
                                            while (it5.hasNext()) {
                                                y15 y152 = (y15) it5.next();
                                                kg8.f("GalleryScan.FaceScanner", null, new Function0() { // from class: com.oplus.aiunit.vision.bp7
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        StringBuilder sb2 = new StringBuilder("loopScanUpdateInvisibleFace, cvFaceInfo.mThumbWidth = ");
                                                        y15 y153 = y15.this;
                                                        sb2.append(y153.g);
                                                        sb2.append(", cvFaceInfo.mThumbHeight = ");
                                                        sb2.append(y153.h);
                                                        sb2.append(", cvFaceInfo.mRect=");
                                                        sb2.append(y153.b);
                                                        return sb2.toString();
                                                    }
                                                });
                                                int i4 = hta.d;
                                                int i5 = hta.e;
                                                Rect rect = hta.c.b;
                                                boolean a2 = w15.a.a(i4, i5, y152.g, rect, y152.b, y152.h);
                                                kg8.f("GalleryScan.FaceScanner", null, new Function0(a2) { // from class: com.oplus.aiunit.vision.cp7

                                                    /* renamed from: a  reason: collision with root package name */
                                                    public final /* synthetic */ boolean f2940a;

                                                    {
                                                        this.f2940a = r1;
                                                    }

                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return "loopScanUpdateInvisibleFace, isSame=" + this.f2940a;
                                                    }
                                                });
                                                if (a2) {
                                                    ContentValues d = fp7.d(currentTimeMillis2, qlc2);
                                                    d.put("score", Float.valueOf(hta.c.i));
                                                    d.put("yaw", Float.valueOf(hta.c.j));
                                                    d.put("pitch", Float.valueOf(hta.c.k));
                                                    d.put("roll", Float.valueOf(hta.c.l));
                                                    d.put("eye_dist", Float.valueOf(hta.c.m));
                                                    d.put("feature", hta.b);
                                                    d.put("best_score", Float.valueOf(hta.g));
                                                    hashMap2.put(Long.valueOf(y152.f12357a), d);
                                                    it5.remove();
                                                }
                                                hashMap3 = hashMap3;
                                                length = length;
                                                htaArr2 = htaArr2;
                                                currentTimeMillis = currentTimeMillis;
                                                arrayList3 = arrayList3;
                                            }
                                            i3++;
                                            i2 = 1;
                                            it4 = it4;
                                            htaArr = htaArr2;
                                        }
                                    }
                                    it = it4;
                                    j = currentTimeMillis;
                                    hashMap = hashMap3;
                                    if (!arrayList3.isEmpty()) {
                                        Iterator it6 = arrayList3.iterator();
                                        while (it6.hasNext()) {
                                            y15 y153 = (y15) it6.next();
                                            kg8.f("GalleryScan.FaceScanner", null, new is3(y153, 1));
                                            hashMap2.put(Long.valueOf(y153.f12357a), fp7.d(currentTimeMillis2, qlc2));
                                        }
                                    }
                                    th = null;
                                    it4 = it;
                                    hashMap3 = hashMap;
                                    currentTimeMillis = j;
                                }
                            }
                        }
                        it = it4;
                        j = currentTimeMillis;
                        hashMap = hashMap3;
                        th = null;
                        it4 = it;
                        hashMap3 = hashMap;
                        currentTimeMillis = j;
                    } else {
                        if (!hashMap2.isEmpty()) {
                            ArrayList arrayList4 = new ArrayList();
                            for (Map.Entry entry : hashMap2.entrySet()) {
                                h6n.a aVar2 = new h6n.a();
                                aVar2.f6623a = 0;
                                aVar2.b = 6;
                                aVar2.e.put("no-notify", "1");
                                aVar2.f = new bkk(entry, 1);
                                aVar2.g = "_id = ?";
                                aVar2.h = new String[]{String.valueOf(entry.getKey())};
                                arrayList4.add(new h6n(aVar2));
                            }
                            try {
                                kg8.e("GalleryScan.FaceScanner", "loopScanUpdateInvisibleFace, operations.size()=" + arrayList4.size(), null);
                                nz1.a aVar3 = new nz1.a();
                                aVar3.f6623a = 0;
                                aVar3.b(arrayList4);
                                new nz1(aVar3).a();
                                u7n.b(null, 6, 0);
                            } catch (Exception e) {
                                kg8.M("GalleryScan.FaceScanner", e);
                            }
                        }
                        wy5.a(currentTimeMillis, new StringBuilder("loopScanUpdateInvisibleFace, time: "), "ms", "GalleryScan.FaceScanner", null);
                        return Boolean.TRUE;
                    }
                }
                break;
            default:
                Function1 function1 = (Function1) obj3;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (List) function1.invoke(obj);
        }
    }
}
