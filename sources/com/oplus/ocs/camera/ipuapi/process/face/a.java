package com.oplus.ocs.camera.ipuapi.process.face;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.ao7;
import com.oplus.aiunit.vision.bo7;
import com.oplus.aiunit.vision.ko7;
import com.oplus.aiunit.vision.lo7;
import com.oplus.aiunit.vision.mo7;
import com.oplus.aiunit.vision.no7;
import com.oplus.ocs.camera.ipuapi.process.ProcessConfig;
import com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager;
import com.oplus.ocs.camera.ipusdk.IPULog;
import com.oplus.ocs.camera.ipusdk.processunit.IProcessUnitSDK;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;
import com.oplus.ocs.camera.ipusdk.processunit.face.FaceProcessUnitSDK;
import java.util.ArrayList;

/* compiled from: FaceProcessUnit.java */
/* loaded from: classes11.dex */
public final class a extends com.oplus.ocs.camera.ipuapi.process.a<bo7, lo7, mo7> {
    public static FaceBeautyItemsManager d;
    public static int e;
    @NonNull
    public final FaceProcessUnitSDK b = new FaceProcessUnitSDK();
    @NonNull
    public final Context c;

    /* compiled from: FaceProcessUnit.java */
    /* renamed from: com.oplus.ocs.camera.ipuapi.process.face.a$a  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public static /* synthetic */ class C1055a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15988a;

        static {
            int[] iArr = new int[FaceBeautyItemsManager.FaceBeautyItem.FaceBeautyType.values().length];
            f15988a = iArr;
            try {
                iArr[FaceBeautyItemsManager.FaceBeautyItem.FaceBeautyType.NATIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15988a[FaceBeautyItemsManager.FaceBeautyItem.FaceBeautyType.CLASSICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public a(@NonNull Context context) {
        this.c = context;
    }

    public static ArrayList g() {
        e = 0;
        if (d == null) {
            d = new FaceBeautyItemsManager();
        }
        d.getClass();
        if (FaceBeautyItemsManager.e()) {
            return d.b();
        }
        d.getClass();
        if (FaceBeautyItemsManager.f()) {
            return d.c();
        }
        return d.a();
    }

    @Override // com.oplus.ocs.camera.ipuapi.process.a
    @NonNull
    public final IProcessUnitSDK c() {
        return this.b;
    }

    /* renamed from: h */
    public final int b(bo7 bo7, Bitmap bitmap) {
        d(bo7);
        j(bo7, bitmap);
        return this.b.init(this.c);
    }

    /* renamed from: i */
    public final mo7 a(lo7 lo7, ProcessConfig processConfig) {
        int i;
        int i2;
        super.a(lo7, processConfig);
        IPULog.e("FaceProcessUnit", "processImage, algoType: " + lo7.a());
        RequestKey<Integer> requestKey = ko7.c;
        Integer valueOf = Integer.valueOf(lo7.e());
        FaceProcessUnitSDK faceProcessUnitSDK = this.b;
        faceProcessUnitSDK.setProcessParameter(requestKey, valueOf);
        faceProcessUnitSDK.setProcessParameter(ko7.d, Integer.valueOf(lo7.f()));
        faceProcessUnitSDK.setProcessParameter(ko7.e, Integer.valueOf(lo7.h()));
        faceProcessUnitSDK.setProcessParameter(ko7.f, Integer.valueOf(lo7.i()));
        faceProcessUnitSDK.setProcessParameter(ko7.g, Integer.valueOf(lo7.g()));
        faceProcessUnitSDK.setProcessParameter(ko7.h, Integer.valueOf(lo7.c()));
        faceProcessUnitSDK.setProcessParameter(ko7.i, Integer.valueOf(lo7.d()));
        faceProcessUnitSDK.setProcessParameter(ko7.f6402a, Integer.valueOf(lo7.a()));
        if (lo7.b() != null) {
            RequestKey<int[]> requestKey2 = ko7.b;
            int[] b = lo7.b();
            if (d == null) {
                d = new FaceBeautyItemsManager();
            }
            int[] iArr = new int[14];
            d.getClass();
            if (FaceBeautyItemsManager.e()) {
                iArr[0] = b[2];
                iArr[1] = b[4];
                iArr[2] = b[6];
                iArr[3] = 0;
                iArr[4] = b[7];
                iArr[5] = b[13];
                iArr[6] = b[5];
                iArr[7] = b[14];
                iArr[8] = b[9];
                iArr[9] = b[8];
                iArr[10] = b[10];
                iArr[11] = b[11];
                iArr[12] = b[12];
                iArr[13] = b[3];
            } else {
                d.getClass();
                if (FaceBeautyItemsManager.f()) {
                    iArr[0] = b[1];
                    iArr[1] = b[2];
                    iArr[2] = b[3];
                    iArr[3] = 0;
                    iArr[4] = b[4];
                    iArr[5] = b[10];
                    iArr[6] = 30;
                    iArr[7] = 30;
                    iArr[8] = b[6];
                    iArr[9] = b[5];
                    iArr[10] = b[7];
                    iArr[11] = b[8];
                    iArr[12] = b[9];
                    iArr[13] = -1;
                } else {
                    boolean d2 = d.d(e);
                    iArr[0] = b[1];
                    iArr[1] = b[2];
                    iArr[2] = b[6];
                    iArr[3] = b[5];
                    iArr[4] = b[3];
                    iArr[5] = b[4];
                    if (d2) {
                        i = b[7];
                    } else {
                        i = 0;
                    }
                    iArr[6] = i;
                    if (d2) {
                        i2 = b[8];
                    } else {
                        i2 = b[7];
                    }
                    iArr[7] = i2;
                    iArr[8] = 0;
                    iArr[9] = 0;
                    iArr[10] = 0;
                    iArr[11] = 0;
                    iArr[12] = 0;
                    iArr[13] = 0;
                }
            }
            faceProcessUnitSDK.setProcessParameter(requestKey2, iArr);
        } else {
            IPULog.e("FaceProcessUnit", "processImage, beauty params is null");
        }
        faceProcessUnitSDK.processImage();
        mo7 mo7 = new mo7();
        mo7.setResultCode(((Integer) faceProcessUnitSDK.getProcessResult(no7.f7681a)).intValue());
        Integer num = (Integer) faceProcessUnitSDK.getProcessResult(no7.b);
        if (num != null) {
            mo7.a(num.intValue());
        }
        return mo7;
    }

    public final void j(@NonNull bo7 bo7, Bitmap bitmap) {
        RequestKey<Integer> requestKey = ao7.f2011a;
        Integer valueOf = Integer.valueOf(bo7.a());
        FaceProcessUnitSDK faceProcessUnitSDK = this.b;
        faceProcessUnitSDK.setInitParameter(requestKey, valueOf);
        faceProcessUnitSDK.setInitParameter(ao7.b, Boolean.valueOf(bo7.k()));
        faceProcessUnitSDK.setInitParameter(ao7.c, Float.valueOf(bo7.g()));
        faceProcessUnitSDK.setInitParameter(ao7.d, Integer.valueOf(bo7.h()));
        faceProcessUnitSDK.setInitParameter(ao7.e, Float.valueOf(bo7.p()));
        faceProcessUnitSDK.setInitParameter(ao7.f, Float.valueOf(bo7.j()));
        faceProcessUnitSDK.setInitParameter(ao7.g, Integer.valueOf(bo7.c()));
        faceProcessUnitSDK.setInitParameter(ao7.h, Integer.valueOf(bo7.b()));
        faceProcessUnitSDK.setInitParameter(ao7.i, Integer.valueOf(bo7.l()));
        faceProcessUnitSDK.setInitParameter(ao7.j, Integer.valueOf(bo7.d()));
        faceProcessUnitSDK.setInitParameter(ao7.k, Integer.valueOf(bo7.i()));
        faceProcessUnitSDK.setInitParameter(ao7.l, Integer.valueOf(bo7.n()));
        faceProcessUnitSDK.setInitParameter(ao7.m, Integer.valueOf(bo7.f()));
        faceProcessUnitSDK.setInitParameter(ao7.n, Integer.valueOf(bo7.m()));
        faceProcessUnitSDK.setInitParameter(ao7.o, Integer.valueOf(bo7.e()));
        faceProcessUnitSDK.setInitParameter(ao7.p, bo7.o());
        faceProcessUnitSDK.setInitParameter(ao7.q, bitmap);
        faceProcessUnitSDK.setInitParameter(ao7.r, Integer.valueOf(bitmap.getWidth()));
        faceProcessUnitSDK.setInitParameter(ao7.s, Integer.valueOf(bitmap.getHeight()));
        faceProcessUnitSDK.setInitParameter(ao7.t, 5);
    }
}
