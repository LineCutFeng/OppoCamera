package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class gho {

    /* renamed from: a  reason: collision with root package name */
    public boolean f4592a;
    public Object b;
    public Object c;
    public Object d;

    public gho(pgo pgo) {
        Intrinsics.checkNotNullParameter(pgo, "client");
        this.b = pgo;
        qgo qgo = new qgo(this);
        this.d = qgo;
        pgo.add(qgo);
    }

    public final synchronized void a() {
        if (!this.f4592a) {
            mzb.b("ClipClientWrapper", "destroy:" + this);
            ((pgo) this.b).remove((qgo) this.d);
            ((pgo) this.b).e();
            this.f4592a = true;
        }
    }

    public final float[] b(Bitmap bitmap, float f, boolean z) {
        boolean z2;
        Bitmap bitmap2;
        acb acb;
        s9a s9a;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        synchronized (this) {
            z2 = this.f4592a;
        }
        if (z2) {
            mzb.c("ClipClientWrapper", "embeddingImage: clip client wrapper is destroy, please use new");
            s9a s9a2 = (s9a) this.c;
            if (s9a2 == null) {
                return null;
            }
            s9a2.onError(-2000, "embeddingImage: clip client wrapper is destroy");
            return null;
        }
        pgo pgo = (pgo) this.b;
        synchronized (pgo) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            if (bitmap.getWidth() > 640 || bitmap.getHeight() > 640) {
                float max = ((float) Math.max(bitmap.getWidth(), bitmap.getHeight())) / 640.0f;
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (((float) bitmap.getWidth()) / max), (int) (((float) bitmap.getHeight()) / max), true);
                Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
                String tag = pgo.getTAG();
                mzb.b(tag, "bitmap is too big, w:" + bitmap.getWidth() + ", h:" + bitmap.getHeight() + ", resize to w:" + createScaledBitmap.getWidth() + ", h:" + createScaledBitmap.getHeight());
                bitmap2 = createScaledBitmap;
            } else {
                bitmap2 = bitmap;
            }
            acb = new acb();
            acb.c = (float[]) pgo.runAction(new odo(pgo, z, f, bitmap2, acb));
        }
        ErrorCode errorCode = acb.f1864a;
        if (!(errorCode == ErrorCode.kErrorNone || (s9a = (s9a) this.c) == null)) {
            s9a.onError(errorCode.value(), acb.b);
        }
        return (float[]) acb.c;
    }

    public final float[] c(String str) {
        boolean z;
        acb acb;
        ErrorCode errorCode;
        ErrorCode errorCode2;
        String str2;
        s9a s9a;
        List list;
        Intrinsics.checkNotNullParameter(str, "text");
        synchronized (this) {
            z = this.f4592a;
        }
        float[] fArr = null;
        if (z) {
            mzb.c("ClipClientWrapper", "embeddingText: clip client wrapper is destroy, please use new");
            s9a s9a2 = (s9a) this.c;
            if (s9a2 != null) {
                s9a2.onError(-2000, "embeddingText: clip client wrapper is destroy");
            }
            return null;
        }
        pgo pgo = (pgo) this.b;
        synchronized (pgo) {
            Intrinsics.checkNotNullParameter(str, "text");
            List listOf = CollectionsKt.listOf(str);
            synchronized (pgo) {
                Intrinsics.checkNotNullParameter(listOf, "textList");
                acb = new acb();
                acb.c = (List) pgo.runAction(new aeo(pgo, listOf, acb));
            }
            if (!(errorCode2 == errorCode || (s9a = (s9a) this.c) == null)) {
                s9a.onError(errorCode2.value(), str2);
            }
            return fArr;
        }
        errorCode = ErrorCode.kErrorNone;
        Intrinsics.checkNotNullParameter(errorCode, "code");
        errorCode2 = acb.f1864a;
        Intrinsics.checkNotNullParameter(errorCode2, "<set-?>");
        str2 = acb.b;
        Object obj = acb.c;
        if (obj != null) {
            Intrinsics.checkNotNull(obj);
            if (!((List) obj).isEmpty() && (list = (List) acb.c) != null) {
                fArr = (float[]) CollectionsKt.first((List<? extends Object>) list);
            }
        }
        if (errorCode2 == errorCode) {
            s9a.onError(errorCode2.value(), str2);
        }
        return fArr;
    }

    public final Map d() {
        boolean z;
        acb acb;
        s9a s9a;
        acb acb2;
        acb acb3;
        String str;
        synchronized (this) {
            z = this.f4592a;
        }
        if (z) {
            mzb.c("ClipClientWrapper", "getImageConfig: clip client wrapper is destroy, please use new");
            s9a s9a2 = (s9a) this.c;
            if (s9a2 != null) {
                s9a2.onError(-2000, "getImageConfig: clip client wrapper is destroy");
            }
            return null;
        }
        pgo pgo = (pgo) this.b;
        synchronized (pgo) {
            acb = new acb();
            Map map = (Map) pgo.runAction(new kfo(pgo, acb));
            acb.c = map;
            if (map == null) {
                mzb.b(pgo.getTAG(), "getImageConfig by compatible");
                synchronized (pgo) {
                    acb2 = new acb();
                    acb2.c = (Integer) pgo.runAction(new ufo(pgo, acb2));
                    synchronized (pgo) {
                        acb3 = new acb();
                        str = (String) pgo.runAction(new sfo(pgo, acb3));
                        acb3.c = str;
                    }
                }
                if (!(acb2.c == null || str == null)) {
                    ErrorCode errorCode = ErrorCode.kErrorNone;
                    Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
                    acb.f1864a = errorCode;
                    acb.b = null;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("custom_config::image_vector_size", String.valueOf(acb2.c));
                    Object obj = acb3.c;
                    Intrinsics.checkNotNull(obj);
                    linkedHashMap.put("custom_config::image_model_version", obj);
                    acb.c = linkedHashMap;
                }
            }
        }
        ErrorCode errorCode2 = acb.f1864a;
        if (!(errorCode2 == ErrorCode.kErrorNone || (s9a = (s9a) this.c) == null)) {
            s9a.onError(errorCode2.value(), acb.b);
        }
        return (Map) acb.c;
    }

    public final String e() {
        boolean z;
        acb acb;
        s9a s9a;
        synchronized (this) {
            z = this.f4592a;
        }
        if (z) {
            mzb.c("ClipClientWrapper", "getImageModelVersion: clip client wrapper is destroy, please use new");
            s9a s9a2 = (s9a) this.c;
            if (s9a2 == null) {
                return null;
            }
            s9a2.onError(-2000, "getImageModelVersion: clip client wrapper is destroy");
            return null;
        }
        pgo pgo = (pgo) this.b;
        synchronized (pgo) {
            acb = new acb();
            acb.c = (String) pgo.runAction(new sfo(pgo, acb));
        }
        ErrorCode errorCode = acb.f1864a;
        if (!(errorCode == ErrorCode.kErrorNone || (s9a = (s9a) this.c) == null)) {
            s9a.onError(errorCode.value(), acb.b);
        }
        return (String) acb.c;
    }

    public final Integer f() {
        boolean z;
        acb acb;
        s9a s9a;
        synchronized (this) {
            z = this.f4592a;
        }
        if (z) {
            mzb.c("ClipClientWrapper", "getImageVectorSize: clip client wrapper is destroy, please use new");
            s9a s9a2 = (s9a) this.c;
            if (s9a2 == null) {
                return null;
            }
            s9a2.onError(-2000, "getImageVectorSize: clip client wrapper is destroy");
            return null;
        }
        pgo pgo = (pgo) this.b;
        synchronized (pgo) {
            acb = new acb();
            acb.c = (Integer) pgo.runAction(new ufo(pgo, acb));
        }
        ErrorCode errorCode = acb.f1864a;
        if (!(errorCode == ErrorCode.kErrorNone || (s9a = (s9a) this.c) == null)) {
            s9a.onError(errorCode.value(), acb.b);
        }
        return (Integer) acb.c;
    }

    public final Float g() {
        boolean z;
        acb acb;
        s9a s9a;
        synchronized (this) {
            z = this.f4592a;
        }
        if (z) {
            mzb.c("ClipClientWrapper", "getMaxCompareThreshold: clip client wrapper is destroy, please use new");
            s9a s9a2 = (s9a) this.c;
            if (s9a2 == null) {
                return null;
            }
            s9a2.onError(-2000, "getMaxCompareThreshold: clip client wrapper is destroy");
            return null;
        }
        pgo pgo = (pgo) this.b;
        synchronized (pgo) {
            acb = new acb();
            acb.c = (Float) pgo.runAction(new zfo(pgo, acb));
        }
        ErrorCode errorCode = acb.f1864a;
        if (!(errorCode == ErrorCode.kErrorNone || (s9a = (s9a) this.c) == null)) {
            s9a.onError(errorCode.value(), acb.b);
        }
        return (Float) acb.c;
    }

    public final Float h() {
        boolean z;
        acb acb;
        s9a s9a;
        synchronized (this) {
            z = this.f4592a;
        }
        if (z) {
            mzb.c("ClipClientWrapper", "getMinCompareThreshold: clip client wrapper is destroy, please use new");
            s9a s9a2 = (s9a) this.c;
            if (s9a2 == null) {
                return null;
            }
            s9a2.onError(-2000, "getMinCompareThreshold: clip client wrapper is destroy");
            return null;
        }
        pgo pgo = (pgo) this.b;
        synchronized (pgo) {
            acb = new acb();
            acb.c = (Float) pgo.runAction(new bgo(pgo, acb));
        }
        ErrorCode errorCode = acb.f1864a;
        if (!(errorCode == ErrorCode.kErrorNone || (s9a = (s9a) this.c) == null)) {
            s9a.onError(errorCode.value(), acb.b);
        }
        return (Float) acb.c;
    }

    public final Float i() {
        boolean z;
        acb acb;
        s9a s9a;
        synchronized (this) {
            z = this.f4592a;
        }
        if (z) {
            mzb.c("ClipClientWrapper", "getRecommendThreshold: clip client wrapper is destroy, please use new");
            s9a s9a2 = (s9a) this.c;
            if (s9a2 == null) {
                return null;
            }
            s9a2.onError(-2000, "getRecommendThreshold: clip client wrapper is destroy");
            return null;
        }
        pgo pgo = (pgo) this.b;
        synchronized (pgo) {
            acb = new acb();
            acb.c = (Float) pgo.runAction(new cgo(pgo, acb));
        }
        ErrorCode errorCode = acb.f1864a;
        if (!(errorCode == ErrorCode.kErrorNone || (s9a = (s9a) this.c) == null)) {
            s9a.onError(errorCode.value(), acb.b);
        }
        return (Float) acb.c;
    }

    public final Map j() {
        boolean z;
        acb acb;
        s9a s9a;
        synchronized (this) {
            z = this.f4592a;
        }
        if (z) {
            mzb.c("ClipClientWrapper", "getRejectConfig: clip client wrapper is destroy, please use new");
            s9a s9a2 = (s9a) this.c;
            if (s9a2 == null) {
                return null;
            }
            s9a2.onError(-2000, "getRejectConfig: clip client wrapper is destroy");
            return null;
        }
        pgo pgo = (pgo) this.b;
        synchronized (pgo) {
            acb = new acb();
            Map map = (Map) pgo.runAction(new ggo(pgo, acb));
            acb.c = map;
            if (map == null) {
                mzb.b(pgo.getTAG(), "getRejectConfig by compatible");
                synchronized (pgo) {
                    acb acb2 = new acb();
                    Float f = (Float) pgo.runAction(new igo(pgo, acb2));
                    acb2.c = f;
                    ErrorCode errorCode = acb2.f1864a;
                    if (errorCode == ErrorCode.kErrorNone && f != null) {
                        Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
                        acb.f1864a = errorCode;
                        acb.b = acb2.b;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("custom_config::reject_threshold", String.valueOf(acb2.c));
                        acb.c = linkedHashMap;
                    }
                }
            }
        }
        ErrorCode errorCode2 = acb.f1864a;
        if (!(errorCode2 == ErrorCode.kErrorNone || (s9a = (s9a) this.c) == null)) {
            s9a.onError(errorCode2.value(), acb.b);
        }
        return (Map) acb.c;
    }

    public final Float k() {
        boolean z;
        acb acb;
        s9a s9a;
        synchronized (this) {
            z = this.f4592a;
        }
        if (z) {
            mzb.c("ClipClientWrapper", "getRejectThreshold: clip client wrapper is destroy, please use new");
            s9a s9a2 = (s9a) this.c;
            if (s9a2 == null) {
                return null;
            }
            s9a2.onError(-2000, "getRejectThreshold: clip client wrapper is destroy");
            return null;
        }
        pgo pgo = (pgo) this.b;
        synchronized (pgo) {
            acb = new acb();
            acb.c = (Float) pgo.runAction(new igo(pgo, acb));
        }
        ErrorCode errorCode = acb.f1864a;
        if (!(errorCode == ErrorCode.kErrorNone || (s9a = (s9a) this.c) == null)) {
            s9a.onError(errorCode.value(), acb.b);
        }
        return (Float) acb.c;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x007b A[Catch: all -> 0x0100, TRY_ENTER, TRY_LEAVE, TryCatch #3 {, blocks: (B:13:0x0021, B:15:0x0035, B:16:0x003e, B:18:0x0051, B:19:0x0052, B:21:0x0065, B:22:0x0066, B:24:0x0079, B:25:0x007a, B:27:0x008d, B:28:0x008e, B:30:0x00a1, B:31:0x00a2, B:33:0x00a6, B:35:0x00aa, B:37:0x00ae, B:40:0x00b4, B:26:0x007b, B:23:0x0067, B:20:0x0053, B:17:0x003f, B:29:0x008f), top: B:55:0x0021 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Map l() {
        /*
        // Method dump skipped, instructions count: 301
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gho.l():java.util.Map");
    }

    public final String m() {
        boolean z;
        acb acb;
        s9a s9a;
        synchronized (this) {
            z = this.f4592a;
        }
        if (z) {
            mzb.c("ClipClientWrapper", "getTextModelVersion: clip client wrapper is destroy, please use new");
            s9a s9a2 = (s9a) this.c;
            if (s9a2 == null) {
                return null;
            }
            s9a2.onError(-2000, "getTextModelVersion: clip client wrapper is destroy");
            return null;
        }
        pgo pgo = (pgo) this.b;
        synchronized (pgo) {
            acb = new acb();
            acb.c = (String) pgo.runAction(new ngo(pgo, acb));
        }
        ErrorCode errorCode = acb.f1864a;
        if (!(errorCode == ErrorCode.kErrorNone || (s9a = (s9a) this.c) == null)) {
            s9a.onError(errorCode.value(), acb.b);
        }
        return (String) acb.c;
    }

    public final Integer n() {
        boolean z;
        acb acb;
        s9a s9a;
        synchronized (this) {
            z = this.f4592a;
        }
        if (z) {
            mzb.c("ClipClientWrapper", "getTextVectorSize: clip client wrapper is destroy, please use new");
            s9a s9a2 = (s9a) this.c;
            if (s9a2 == null) {
                return null;
            }
            s9a2.onError(-2000, "getTextVectorSize: clip client wrapper is destroy");
            return null;
        }
        pgo pgo = (pgo) this.b;
        synchronized (pgo) {
            acb = new acb();
            acb.c = (Integer) pgo.runAction(new ogo(pgo, acb));
        }
        ErrorCode errorCode = acb.f1864a;
        if (!(errorCode == ErrorCode.kErrorNone || (s9a = (s9a) this.c) == null)) {
            s9a.onError(errorCode.value(), acb.b);
        }
        return (Integer) acb.c;
    }

    public gho() {
        this.b = new yl4();
        this.c = new hyj();
        this.d = new iyj();
        this.f4592a = false;
    }
}
