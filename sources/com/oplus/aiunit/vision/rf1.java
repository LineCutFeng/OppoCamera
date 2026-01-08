package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.WorkerThread;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.yy4;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AutoCrop.kt */
@SourceDebugExtension({"SMAP\nAutoCrop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoCrop.kt\ncom/oplus/gallery/framework/abilities/scan/autocrop/AutoCrop\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,301:1\n29#2:302\n81#3:303\n1549#4:304\n1620#4,3:305\n1855#4:308\n1856#4:326\n1549#4:338\n1620#4,3:339\n135#5,9:309\n215#5:318\n216#5:321\n144#5:322\n1#6:319\n1#6:320\n13374#7,3:323\n11115#7:327\n11450#7,3:328\n13374#7,3:333\n37#8,2:331\n37#8,2:336\n37#8,2:342\n37#8,2:344\n*S KotlinDebug\n*F\n+ 1 AutoCrop.kt\ncom/oplus/gallery/framework/abilities/scan/autocrop/AutoCrop\n*L\n83#1:302\n83#1:303\n116#1:304\n116#1:305,3\n117#1:308\n117#1:326\n272#1:338\n272#1:339,3\n122#1:309,9\n122#1:318\n122#1:321\n122#1:322\n122#1:320\n131#1:323,3\n148#1:327\n148#1:328,3\n200#1:333,3\n148#1:331,2\n234#1:336,2\n280#1:342,2\n288#1:344,2\n*E\n"})
/* loaded from: classes9.dex */
public final class rf1 {

    /* renamed from: a  reason: collision with root package name */
    public static final rf1 f9438a = new rf1();
    public static final String[] b = {"no_face", "_data", "rect_left", "rect_top", "rect_right", "rect_bottom", "thumb_width", "thumb_height"};
    public static final com.oplus.gallery.foundation.cvimageprocess.autocrop.a c = new com.oplus.gallery.foundation.cvimageprocess.autocrop.a();
    public static daa d;
    public static faa e;
    public static boolean f;
    public static volatile int g;

    /* compiled from: AutoCrop.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Rect f9439a;
        public final Size b;

        public a(Size size, Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            Intrinsics.checkNotNullParameter(size, "referSize");
            this.f9439a = rect;
            this.b = size;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f9439a, aVar.f9439a) && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f9439a.hashCode() * 31);
        }

        public final String toString() {
            return "FaceRect(rect=" + this.f9439a + ", referSize=" + this.b + ')';
        }
    }

    /* compiled from: AutoCrop.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<String, List<a>> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final List<a> invoke(String str) {
            return vk4.b(str, "it");
        }
    }

    public static Rect[] a(Map map, String str, Bitmap bitmap) {
        List<Rect> list;
        Integer num;
        oo7 G7;
        if (map.containsKey(str)) {
            List list2 = (List) map.get(str);
            if (list2 == null) {
                return null;
            }
            List<a> list3 = list2;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            for (a aVar : list3) {
                double max = ((double) Math.max(bitmap.getWidth(), bitmap.getHeight())) / ((double) Math.max(aVar.b.getWidth(), aVar.b.getHeight()));
                Rect rect = aVar.f9439a;
                arrayList.add(new Rect((int) (((double) rect.left) * max), (int) (((double) rect.top) * max), (int) (((double) rect.right) * max), (int) (((double) rect.bottom) * max)));
            }
            return (Rect[]) arrayList.toArray(new Rect[0]);
        }
        long currentTimeMillis = System.currentTimeMillis();
        daa daa = d;
        if (daa == null || (G7 = daa.G7(bitmap)) == null) {
            list = null;
        } else {
            list = G7.f8137a;
        }
        if (bi8.f2380a) {
            StringBuilder sb = new StringBuilder("checkAndDetectFaceRect cost:");
            edo.a(currentTimeMillis, sb, ", count:");
            if (list != null) {
                num = Integer.valueOf(list.size());
            } else {
                num = null;
            }
            yn.c(sb, num, "AutoCrop", null);
        }
        if (list != null) {
            return (Rect[]) list.toArray(new Rect[0]);
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v7, resolved type: android.graphics.Rect[] */
    /* JADX WARN: Multi-variable type inference failed */
    public static Rect[] c(Bitmap bitmap, String str, CropRatio[] cropRatioArr, Map map, Rect[] rectArr) {
        boolean z;
        int i = 0;
        if (cropRatioArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            StringBuilder sb = new StringBuilder("getCropRect. filePath:");
            xr4.c(que.b, str, sb, ", recommendRects=");
            String arrays = Arrays.toString(rectArr);
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
            sb.append(arrays);
            kg8.e("AutoCrop", sb.toString(), null);
            g++;
            Rect[] rectArr2 = new Rect[cropRatioArr.length];
            try {
                Rect[] c2 = c.c(bitmap, cropRatioArr, map, rectArr);
                if (c2 != null) {
                    int length = cropRatioArr.length;
                    int i2 = 0;
                    while (i < length) {
                        int i3 = i2 + 1;
                        rectArr2[ArraysKt___ArraysKt.indexOf((CropRatio[]) ((Serializable[]) cropRatioArr), cropRatioArr[i])] = ArraysKt.getOrNull(c2, i2);
                        i++;
                        i2 = i3;
                    }
                }
                return rectArr2;
            } finally {
                g--;
            }
        } else {
            throw new IllegalArgumentException("targetCropTypes is empty!");
        }
    }

    public static Map e(List list) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 6;
        aVar.f = b;
        aVar.g = m65.G(list.size(), "_data");
        aVar.h = (String[]) list.toArray(new String[0]);
        aVar.m = new yyc(1);
        return (Map) loi.a(aVar, "exec(...)");
    }

    @WorkerThread
    public final LinkedHashMap b(Context context, List list, CropRatio[] cropRatioArr) {
        dsa dsa;
        Bitmap bitmap;
        Pair pair;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(cropRatioArr, "targetCropTypes");
        d(context);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list.isEmpty()) {
            return linkedHashMap;
        }
        List<qlc> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (qlc qlc : list2) {
            arrayList.add(qlc.w());
        }
        Map e2 = e(arrayList);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            qlc qlc2 = (qlc) it.next();
            gcb gcb = gcb.f4527a;
            rxi rxi = new rxi(1, 0, 0, null, null, null, 62);
            Intrinsics.checkNotNullParameter(qlc2, MapController.ITEM_LAYER_TAG);
            Intrinsics.checkNotNullParameter(gcb, "jobContext");
            Intrinsics.checkNotNullParameter(rxi, "options");
            int i = 0;
            ecb b2 = kxa.b(tb5.b, qlc2, rxi, 0);
            if (b2 != null) {
                dsa = (dsa) b2.e(gcb);
            } else {
                dsa = null;
            }
            if (dsa != null) {
                bitmap = dsa.f;
            } else {
                bitmap = null;
            }
            if (bitmap == null) {
                kg8.K("AutoCrop", "getThumbnail, thumbnail is null, media id is " + qlc2.F(), null);
                bitmap = null;
            }
            if (bitmap == null) {
                return linkedHashMap;
            }
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            ArrayList arrayList2 = new ArrayList();
            LinkedHashMap a2 = yy4.a.a(qlc2.o());
            ArrayList arrayList3 = new ArrayList();
            for (Map.Entry entry : a2.entrySet()) {
                CropRatio cropRatio = (CropRatio) entry.getKey();
                Rect b3 = ((wy4) entry.getValue()).b(bitmap.getWidth(), bitmap.getHeight(), 0);
                if (b3 != null) {
                    pair = TuplesKt.to(cropRatio, b3);
                } else {
                    pair = null;
                }
                if (pair != null) {
                    arrayList3.add(pair);
                }
            }
            Map map = MapsKt.toMap(arrayList3);
            String w = qlc2.w();
            Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
            String w2 = qlc2.w();
            Intrinsics.checkNotNullExpressionValue(w2, "getFilePath(...)");
            Rect[] c2 = c(bitmap, w, cropRatioArr, map, a(e2, w2, bitmap));
            int length = c2.length;
            int i2 = 0;
            while (i < length) {
                Rect rect = c2[i];
                int i3 = i2 + 1;
                if (rect != null) {
                    arrayList2.add(new wy4(width, rect, cropRatioArr[i2].getTypeName(), height));
                }
                i++;
                it = it;
                i2 = i3;
            }
            String w3 = qlc2.w();
            Intrinsics.checkNotNullExpressionValue(w3, "getFilePath(...)");
            linkedHashMap.put(w3, arrayList2);
            w42.g(bitmap);
            it = it;
        }
        return linkedHashMap;
    }

    public final synchronized void d(Context context) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        rn7 rn7;
        if (!f) {
            long currentTimeMillis = System.currentTimeMillis();
            com.oplus.gallery.foundation.cvimageprocess.autocrop.a aVar = c;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            if (aVar.e(context, true)) {
                f = true;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            Context applicationContext2 = applicationContext.getApplicationContext();
            if (applicationContext2 instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext2;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(faa.class);
            } else {
                autoCloseable = null;
            }
            faa faa = (faa) autoCloseable;
            e = faa;
            if (faa != null) {
                rn7 = faa.D6();
            } else {
                rn7 = null;
            }
            d = rn7;
            StringBuilder sb = new StringBuilder("init, cost:");
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            kg8.e("AutoCrop", sb.toString(), null);
        }
    }
}
