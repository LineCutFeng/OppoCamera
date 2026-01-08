package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.faceapi.FaceAttribute;
import com.oplus.faceapi.FaceCluster;
import com.oplus.faceapi.FaceLibrary;
import com.oplus.faceapi.FaceVerify;
import com.oplus.faceapi.FaceVideoCluster;
import com.oplus.faceapi.ModulePathSet;
import com.oplus.faceapi.model.FaceAttrInfo;
import com.oplus.faceapi.model.FaceFeature;
import com.oplus.faceapi.model.FaceVideoInfo;
import com.oplus.faceapi.utils.ColorConvertUtil;
import com.oplus.facedetectionapi.FaceDetect;
import com.oplus.facedetectionapi.model.CvPixelFormat;
import com.oplus.facedetectionapi.model.FaceConfig;
import com.oplus.facedetectionapi.model.FaceInfo;
import com.oplus.facedetectionapi.model.FaceOrientation;
import com.oplus.facedetectionapi.model.ResultCode;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CvFaceEngine.java */
/* loaded from: classes9.dex */
public final class x15 implements baa {
    public static boolean i = false;
    public static boolean j = false;

    /* renamed from: a  reason: collision with root package name */
    public final Context f11930a;
    public FaceDetect b;
    public FaceVerify c;
    public FaceCluster d;
    public FaceVideoCluster e = null;
    public wm7 f;
    public long g;
    public final z1a h;

    public x15(Context context, z1a z1a) {
        this.f11930a = context;
        this.h = z1a;
    }

    public static hta a(FaceVideoInfo faceVideoInfo) {
        hta hta = new hta();
        hta.b = faceVideoInfo.feature;
        FaceInfo faceInfo = new FaceInfo();
        faceInfo.eyeDist = faceVideoInfo.eyeDist;
        faceInfo.facePoints = faceVideoInfo.points;
        faceInfo.faceRect = faceVideoInfo.rect;
        faceInfo.id = faceVideoInfo.groupId;
        faceInfo.pitch = faceVideoInfo.pitch;
        faceInfo.roll = faceVideoInfo.roll;
        faceInfo.yaw = faceVideoInfo.yaw;
        faceInfo.score = faceVideoInfo.score;
        zn7 b = jn7.b(faceInfo);
        Intrinsics.checkNotNullParameter(b, "<set-?>");
        hta.c = b;
        xm7 xm7 = new xm7(jn7.a(faceVideoInfo.attr_info));
        hta.i = xm7;
        hta.g = ((float) xm7.c) / ((float) 100);
        hta.h = xm7.g;
        return hta;
    }

    public static void k() {
        if (!j) {
            try {
                System.loadLibrary("hci_face_album_api_detection_cluster");
                kg8.b("CvFaceEngine", 3, "loadCvFaceDefaultLib load HCI_FACE_ALBUM_API_DETECTION_CLUSTER_SO success.");
                System.loadLibrary("jni_hci_face_album_api");
                kg8.b("CvFaceEngine", 3, "loadCvFaceDefaultLib load JNI_HCI_FACE_ALBUM_API_SO success.");
                j = true;
            } catch (Exception e) {
                kg8.o("CvFaceEngine", "loadCvFaceDefaultLib failed, ", e);
            }
        }
    }

    public static boolean m() {
        if (i) {
            return true;
        }
        io7 io7 = new io7();
        if (!io7.o()) {
            kg8.b("CvFaceEngine", 3, "loadExistedNativeLibs model is not ready yet.");
            return false;
        }
        String f = io7.f().f();
        if (TextUtils.isEmpty(f)) {
            kg8.b("CvFaceEngine", 3, "loadExistedNativeLibs path empty");
            return false;
        }
        try {
            kg8.e("CvFaceEngine", "loadExistedNativeLibs success", null);
            k();
            ModulePathSet.ModuleType moduleType = ModulePathSet.ModuleType.AttributeType;
            StringBuilder sb = new StringBuilder();
            sb.append(f);
            String str = tt7.c;
            sb.append(str);
            sb.append("fa_preview.mnn");
            ModulePathSet.setModulePath(moduleType, new String[]{sb.toString()});
            ModulePathSet.ModuleType moduleType2 = ModulePathSet.ModuleType.ClusterType;
            ModulePathSet.setModulePath(moduleType2, new String[]{f + str + "fc.mnn"});
            ModulePathSet.ModuleType moduleType3 = ModulePathSet.ModuleType.QualityType;
            ModulePathSet.setModulePath(moduleType3, new String[]{f + str + "fq.mnn"});
            ModulePathSet.ModuleType moduleType4 = ModulePathSet.ModuleType.VerifyType;
            ModulePathSet.setModulePath(moduleType4, new String[]{f + str + "fv.mnn"});
            i = true;
        } catch (UnsatisfiedLinkError e) {
            kg8.K("CvFaceEngine", "loadExistedNativeLibs Throwable:", e);
        }
        return i;
    }

    @Override // com.oplus.aiunit.vision.baa
    public final hta[] H5(qlc qlc, @NonNull Bitmap bitmap, int i2) {
        String str;
        Exception e;
        FaceOrientation faceOrientation;
        boolean z;
        if (bitmap == null) {
            return new hta[0];
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.g = System.currentTimeMillis();
        byte[] bArr = new byte[bitmap.getHeight() * bitmap.getWidth() * 3];
        ColorConvertUtil.getBGRFromBitmap(bitmap, bArr);
        if (bArr.length == 0) {
            return new hta[0];
        }
        try {
            if (i2 == 0) {
                faceOrientation = FaceOrientation.UP;
            } else if (i2 == 90) {
                faceOrientation = FaceOrientation.LEFT;
            } else if (i2 == 180) {
                faceOrientation = FaceOrientation.DOWN;
            } else if (i2 != 270) {
                faceOrientation = FaceOrientation.UNKNOWN;
            } else {
                faceOrientation = FaceOrientation.RIGHT;
            }
            if (this.b == null) {
                this.b = new FaceDetect(null, FaceConfig.FaceImageResize.DEFAULT_CONFIG, FaceConfig.FaceKeyPointCount.POINT_COUNT_106);
            }
            str = "CvFaceEngine";
        } catch (Exception e2) {
            e = e2;
            str = "CvFaceEngine";
        }
        try {
            FaceInfo[] detect = this.b.detect(bArr, CvPixelFormat.BGR888, width, height, width * 3, faceOrientation);
            kg8.d(str, "face detection time:" + (System.currentTimeMillis() - this.g) + "ms");
            if (!(detect == null || detect.length == 0)) {
                this.g = System.currentTimeMillis();
                int length = detect.length;
                hta[] htaArr = new hta[length];
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < length; i3++) {
                    hta n = n(bArr, detect[i3], width, height);
                    if (n != null) {
                        if (detect.length >= 5) {
                            z = true;
                        } else {
                            z = false;
                        }
                        n.f = z;
                        qlc.F();
                        htaArr[i3] = n;
                        arrayList.add(n);
                    }
                }
                kg8.d(str, "feature extraction time:" + (System.currentTimeMillis() - this.g) + "ms, length: " + detect.length + ", list.size: " + arrayList.size());
                if (!(arrayList.isEmpty() || arrayList.size() == length)) {
                    return (hta[]) arrayList.toArray(new hta[arrayList.size()]);
                }
                if (arrayList.isEmpty()) {
                    return new hta[0];
                }
                return htaArr;
            }
            return new hta[0];
        } catch (Exception e3) {
            e = e3;
            kg8.l(str, 3, "getImageFeatures, fail", e);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.baa
    public final int[] I7(int i2) {
        if (c().isInitialized()) {
            return c().getBestCover(i2, 100);
        }
        kg8.l("CvFaceEngine", 3, "[getTopBestCoverIndex] FaceCluster initialized error", null);
        return null;
    }

    public final FaceCluster c() {
        if (this.d == null) {
            this.d = new FaceCluster(null);
        }
        return this.d;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        kg8.d("CvFaceEngine", "release");
        FaceDetect faceDetect = this.b;
        if (faceDetect != null) {
            faceDetect.release();
            this.b = null;
        }
        FaceVerify faceVerify = this.c;
        if (faceVerify != null) {
            faceVerify.release();
            this.c = null;
        }
        FaceCluster faceCluster = this.d;
        if (faceCluster != null) {
            faceCluster.release();
            this.d = null;
        }
        FaceVideoCluster faceVideoCluster = this.e;
        if (faceVideoCluster != null) {
            faceVideoCluster.release();
            this.e = null;
        }
        wm7 wm7 = this.f;
        if (wm7 != null) {
            FaceAttribute faceAttribute = wm7.f11761a;
            if (faceAttribute != null) {
                faceAttribute.release();
                wm7.f11761a = null;
            }
            this.f = null;
        }
    }

    @Override // com.oplus.aiunit.vision.baa
    public final int[] k6(List<? extends y15> list) {
        boolean z;
        boolean z2;
        if (list.isEmpty()) {
            return null;
        }
        this.g = System.currentTimeMillis();
        int size = list.size();
        int[] iArr = new int[size];
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((y15) list.get(i2)).d;
        }
        Intrinsics.checkNotNullParameter(list, "faceList");
        List<? extends y15> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (y15 y15 : list2) {
            FaceFeature faceFeature = new FaceFeature();
            faceFeature.setGroupId(y15.d);
            faceFeature.setFeature(y15.r);
            arrayList.add(faceFeature);
        }
        int faceCluste = c().faceCluste(arrayList, iArr);
        FaceCluster c = c();
        if (faceCluste != ResultCode.OK.getValue()) {
            z = true;
        } else {
            z = false;
        }
        if (c == null || c.isInitialized()) {
            z2 = false;
        } else {
            z2 = true;
        }
        kg8.b("CvFaceEngine", 3, x8b.a("[checkGroupResultError] isGroupError== ", z, "isCvFaceClusterInitError == ", z2));
        if (z2 || z) {
            z3 = true;
        }
        if (z3) {
            kg8.l("CvFaceEngine", 3, "[groupFace] please check FaceCluster error", null);
            return null;
        }
        kg8.e("CvFaceEngine", "group time:" + (System.currentTimeMillis() - this.g) + ",result:" + faceCluste, null);
        return iArr;
    }

    public final hta n(byte[] bArr, FaceInfo faceInfo, int i2, int i3) {
        xm7 xm7;
        if (this.f == null) {
            this.f = new wm7();
        }
        wm7 wm7 = this.f;
        int i4 = i2 * 3;
        if (wm7.f11761a == null) {
            k();
            wm7.f11761a = new FaceAttribute(null, FaceConfig.FaceImageResize.DEFAULT_CONFIG);
        }
        FaceAttribute faceAttribute = wm7.f11761a;
        CvPixelFormat cvPixelFormat = CvPixelFormat.BGR888;
        FaceAttrInfo attribute = faceAttribute.attribute(bArr, cvPixelFormat, i2, i3, i4, faceInfo);
        if (attribute != null) {
            faceInfo.age = attribute.age;
            faceInfo.happyScore = attribute.happyScore;
            faceInfo.surpriseScore = attribute.surpriseScore;
            xm7 = new xm7(jn7.a(attribute));
        } else {
            xm7 = null;
        }
        if (this.c == null) {
            this.c = new FaceVerify(null);
        }
        byte[] feature = this.c.getFeature(bArr, cvPixelFormat, i2, i3, i4, faceInfo);
        if (feature == null) {
            kg8.K("CvFaceEngine", "getImageFeatures, feature is null!", null);
            return null;
        }
        if (fo7.h("debug.gallery.scan.testmodel", false)) {
            kg8.A("CvFaceEngine", "getImageFeatures, feature:" + Arrays.toString(feature));
        }
        hta hta = new hta();
        hta.b = feature;
        zn7 b = jn7.b(faceInfo);
        Intrinsics.checkNotNullParameter(b, "<set-?>");
        hta.c = b;
        hta.d = i2;
        hta.e = i3;
        hta.i = xm7;
        if (xm7 != null) {
            hta.g = ((float) xm7.c) / ((float) 100);
            hta.h = xm7.g;
        }
        return hta;
    }

    public final FaceVideoInfo[] s(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.e == null) {
            this.e = new FaceVideoCluster(null, null, null);
        }
        FaceVideoInfo[] videoCluster = this.e.videoCluster(str);
        if (videoCluster != null) {
            kg8.d("CvFaceEngine", "videoDetect, videoInfoArray.length = " + videoCluster.length);
        }
        return videoCluster;
    }

    @Override // com.oplus.aiunit.vision.baa
    public final hta[] v8(String str) {
        boolean z;
        try {
            FaceVideoInfo[] s = s(str);
            if (s == null) {
                return new hta[0];
            }
            hta[] htaArr = new hta[s.length];
            for (int i2 = 0; i2 < s.length; i2++) {
                hta a2 = a(s[i2]);
                htaArr[i2] = a2;
                if (s.length >= 5) {
                    z = true;
                } else {
                    z = false;
                }
                a2.f = z;
            }
            return htaArr;
        } catch (Exception e) {
            kg8.l("CvFaceEngine", 3, "getVideoFeatures, fail", e);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.baa
    public final boolean x5(boolean z, @NonNull y1d y1d, qpi qpi) {
        int i2;
        Context context = this.f11930a;
        boolean z2 = false;
        int i3 = r8j.f(context, "pref_component").getInt("face_component_version", 0);
        k71.f().getClass();
        int e = k71.e(context, "face_component_default_version");
        kg8.b("CvFaceEngine", 3, cfi.a("init defaultVersion is: ", e, ", currentVersion is: ", i3));
        this.g = System.currentTimeMillis();
        if (qpi != null && (i2 = qpi.b) > y1d.e()) {
            jo7 jo7 = new jo7(context, y1d, null);
            y1d.e = qpi;
            z1a z1a = this.h;
            if (z1a != null) {
                kg8.b("CvFaceEngine", 3, "init, start download model, remoteVersion is: " + i2 + " , waitUntilDownloaded = " + z);
                if (!z) {
                    ((IDownloadAbility) z1a.c(IDownloadAbility.class)).j4(IDownloadAbility.Priority.BACKGROUND, null, jo7, true);
                    return false;
                } else if (!((IDownloadAbility) z1a.c(IDownloadAbility.class)).N0(jo7, null).b) {
                    return false;
                }
            }
        }
        kg8.b("CvFaceEngine", 3, "loadDefaultComponents");
        if (!m()) {
            kg8.G(3, "CvFaceEngine", "loadDefaultComponents loadExistedNativeLibs fail");
        } else {
            String clusterVersion = FaceCluster.getClusterVersion();
            FaceLibrary.setDebug(false);
            kg8.b("CvFaceEngine", 3, "loadDefaultComponentsLocal = " + clusterVersion);
            String g = r8j.g(context, null, "cv_face_version_key", null);
            if (g == null || !g.equals(clusterVersion)) {
                r8j.l(context, null, "cv_face_version_key", clusterVersion);
                r8j.h(context, "pref_component", "has_face_data_update_success", true);
                r8j.h(context, "pref_component", "has_hd_face_foreground_scan_over", false);
                r8j.h(context, "pref_component", "has_face_scan_over", false);
            }
            r8j.j(context, "pref_component", "face_component_version", e);
            z2 = true;
        }
        kg8.b("CvFaceEngine", 3, "init time:" + (System.currentTimeMillis() - this.g) + "ms,result:" + z2);
        return z2;
    }
}
