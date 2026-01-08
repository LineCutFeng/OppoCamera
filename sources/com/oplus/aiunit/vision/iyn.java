package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.ocs.ipu.watermark.WatermarkConstant$FrameWatermarkStyle;
import com.oplus.ocs.ipu.watermark.beans.WatermarkShotInfo;
import com.oplus.ocs.ipu.watermark.beans.WatermarkUserConfigure;
import com.oplus.ocs.ipu.watermark.beans.WatermarkYuvInfo;
import java.util.List;
import org.json.JSONObject;

/* compiled from: WatermarkProcessParameter.java */
/* loaded from: classes11.dex */
public final class iyn extends kt1 {
    public boolean f;
    public WatermarkConstant$FrameWatermarkStyle g;
    public boolean h;
    public List<Integer> i;
    public String k;
    public JSONObject l;
    public int m;
    public final boolean c = true;
    public final int d = -1;
    public final int e = -1;
    public int j = 0;
    public final int n = -1;
    public b o = null;
    public c p = new c();
    public String q = null;
    public String r = "none";
    public boolean s = false;
    public String t = "";
    public final String u = "";
    public final String v = "";
    public int w = 0;
    public final String x = "";
    public Bitmap y = null;

    /* compiled from: WatermarkProcessParameter.java */
    /* loaded from: classes11.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final iyn f5686a;

        public a(String str) {
            iyn iyn = new iyn();
            this.f5686a = iyn;
            iyn.m = 7;
            iyn.q = str;
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x0047  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void a(com.oplus.aiunit.vision.iyn.b r2, java.lang.String r3, java.lang.String r4, boolean r5, java.lang.String r6, int r7) {
            /*
                r1 = this;
                com.oplus.aiunit.vision.iyn r1 = r1.f5686a
                r0 = 0
                r1.j = r0
                r1.o = r2
                r1.t = r4
                boolean r2 = android.text.TextUtils.isEmpty(r4)
                r4 = 1
                r2 = r2 ^ r4
                r1.s = r2
                r1.r = r3
                r1.h = r5
                boolean r2 = android.text.TextUtils.isEmpty(r6)
                if (r2 == 0) goto L_0x001c
                goto L_0x0042
            L_0x001c:
                java.lang.String r2 = ","
                java.lang.String[] r2 = r6.split(r2)     // Catch: Exception -> 0x003a
                java.util.stream.Stream r2 = java.util.Arrays.stream(r2)     // Catch: Exception -> 0x003a
                com.oplus.aiunit.vision.l4d r3 = new com.oplus.aiunit.vision.l4d     // Catch: Exception -> 0x003a
                r3.<init>(r4)     // Catch: Exception -> 0x003a
                java.util.stream.Stream r2 = r2.map(r3)     // Catch: Exception -> 0x003a
                java.util.stream.Collector r3 = java.util.stream.Collectors.toList()     // Catch: Exception -> 0x003a
                java.lang.Object r2 = r2.collect(r3)     // Catch: Exception -> 0x003a
                java.util.List r2 = (java.util.List) r2     // Catch: Exception -> 0x003a
                goto L_0x0043
            L_0x003a:
                r2 = move-exception
                java.lang.String r3 = "WatermarkProcessParameter"
                java.lang.String r5 = "some thing has error!"
                com.oplus.aiunit.vision.m0c.d(r3, r5, r2)
            L_0x0042:
                r2 = 0
            L_0x0043:
                r1.i = r2
                if (r2 == 0) goto L_0x0048
                r0 = r4
            L_0x0048:
                r1.f = r0
                r1.w = r7
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.iyn.a.a(com.oplus.aiunit.vision.iyn$b, java.lang.String, java.lang.String, boolean, java.lang.String, int):void");
        }
    }

    /* compiled from: WatermarkProcessParameter.java */
    /* loaded from: classes11.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f5687a;
        public final String b;
        public final String c;
        public final String d;

        public b(String str, String str2, String str3, String str4) {
            this.f5687a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
        }
    }

    /* compiled from: WatermarkProcessParameter.java */
    /* loaded from: classes11.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public boolean f5688a = true;
        public boolean b = false;
        public boolean c = false;
        public String d = null;
        public con e = null;
        public String f = null;
        public String g = "Medium";
        public String h;
    }

    public final WatermarkYuvInfo a(Context context, boolean z) {
        WatermarkYuvInfo watermarkYuvInfo = new WatermarkYuvInfo();
        watermarkYuvInfo.isFromVisual = false;
        watermarkYuvInfo.mbIsFromSetting = false;
        watermarkYuvInfo.isFromQuick = false;
        watermarkYuvInfo.finalJpegBottomHeight = 0.0f;
        watermarkYuvInfo.mXpanCropSize = null;
        watermarkYuvInfo.mModeName = null;
        watermarkYuvInfo.mXpanCropCoordinate = null;
        watermarkYuvInfo.isVideoWaterMarkMirror = false;
        watermarkYuvInfo.mOrientation = this.j;
        watermarkYuvInfo.plugName = this.k;
        watermarkYuvInfo.jsonObject = this.l;
        watermarkYuvInfo.mWatermarkMode = 0;
        watermarkYuvInfo.mPictureSize = null;
        watermarkYuvInfo.mDeviceSeries = this.n;
        watermarkYuvInfo.marketName = this.q;
        watermarkYuvInfo.is10bitEnable = false;
        watermarkYuvInfo.mIsUseBlackBackground = this.h;
        watermarkYuvInfo.mIsColorEnable = this.f;
        watermarkYuvInfo.mBorderWaterMarkColors = this.i;
        watermarkYuvInfo.mbTolFilter = this.s;
        watermarkYuvInfo.mTolTitleText = this.t;
        watermarkYuvInfo.mFestivalColors = this.u;
        watermarkYuvInfo.mFestivalCustomInfo = this.v;
        watermarkYuvInfo.mSubWatermarkType = this.w;
        watermarkYuvInfo.mCardColors = this.x;
        watermarkYuvInfo.mColorSelectBitmap = this.y;
        watermarkYuvInfo.mImageStageType = this.e;
        if (!z) {
            WatermarkConstant$FrameWatermarkStyle watermarkConstant$FrameWatermarkStyle = this.g;
            if (watermarkConstant$FrameWatermarkStyle == null) {
                if (yan.b("com.oplus.camera.support.custom.hasselblad.watermark")) {
                    watermarkConstant$FrameWatermarkStyle = WatermarkConstant$FrameWatermarkStyle.HASSELBLAD;
                } else if (yan.b("com.oplus.camera.support.custom.lonely.planet.watermark")) {
                    watermarkConstant$FrameWatermarkStyle = WatermarkConstant$FrameWatermarkStyle.LONELY_PLANET;
                } else {
                    watermarkConstant$FrameWatermarkStyle = WatermarkConstant$FrameWatermarkStyle.GENERAL;
                }
            }
            watermarkYuvInfo.mFrameWatermarkStyle = watermarkConstant$FrameWatermarkStyle;
            "highPixel".equals(null);
            watermarkYuvInfo.mbNeedDraw4KLiveImage = false;
        } else {
            WatermarkConstant$FrameWatermarkStyle watermarkConstant$FrameWatermarkStyle2 = this.g;
            if (watermarkConstant$FrameWatermarkStyle2 == null) {
                watermarkConstant$FrameWatermarkStyle2 = WatermarkConstant$FrameWatermarkStyle.NONE;
            }
            watermarkYuvInfo.mFrameWatermarkStyle = watermarkConstant$FrameWatermarkStyle2;
            watermarkYuvInfo.mbNeedDraw4KLiveImage = false;
        }
        if (this.o != null) {
            WatermarkShotInfo.Builder builder = new WatermarkShotInfo.Builder();
            builder.setIso(this.o.f5687a);
            builder.setLensAperture(this.o.c);
            builder.setExposureTime(this.o.b);
            builder.setFocalLength35mm(this.o.d);
            watermarkYuvInfo.mWatermarkUserConfigure.mShotInfo = builder.build();
        }
        WatermarkUserConfigure watermarkUserConfigure = watermarkYuvInfo.mWatermarkUserConfigure;
        watermarkUserConfigure.mWatermarkEffectKey = this.r;
        c cVar = this.p;
        watermarkUserConfigure.isWatermarkDeviceOpened = cVar.f5688a;
        watermarkUserConfigure.isWatermarkTimeOpened = cVar.b;
        watermarkUserConfigure.mWatermarkTime = cVar.d;
        watermarkUserConfigure.isWatermarkLocationOpened = cVar.c;
        watermarkUserConfigure.mCameraAddress = gq1.h(cVar.e);
        watermarkYuvInfo.mWatermarkUserConfigure.mUserAddress = gq1.w(context, this.p.e);
        WatermarkUserConfigure watermarkUserConfigure2 = watermarkYuvInfo.mWatermarkUserConfigure;
        c cVar2 = this.p;
        watermarkUserConfigure2.mWatermarkAuthor = cVar2.f;
        watermarkUserConfigure2.mTextSizeType = cVar2.g;
        watermarkUserConfigure2.displayPosition = cVar2.h;
        watermarkYuvInfo.mScreenSize = null;
        return watermarkYuvInfo;
    }

    public final int b() {
        return this.m;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkProcessParameter{mbIsNeedRescale:");
        sb.append(this.c);
        sb.append(", mbIsFromVisual:false, mbIsFromSetting:false, mbIsFromQuick:false, mIsVideoWaterMarkMirror:false, mFinalJpegBottomHeight:0.0, mImageRatioType:");
        sb.append(this.d);
        sb.append(", mWatermarkMode:0, mXpanCropCoordinate:null, mXpanCropSize:null, mPictureSize:null, mScreenSize:null, mOrientation:");
        sb.append(this.j);
        sb.append(", mCaptureCameraType:'null', mWatermarkType:");
        sb.append(this.m);
        sb.append(", mDeviceSeries:");
        sb.append(this.n);
        sb.append(", mShotInfo:");
        sb.append(this.o);
        sb.append(", mWatermarkUserConfigure:");
        sb.append(this.p);
        sb.append(", mMarketName:'");
        sb.append(this.q);
        sb.append("', mWatermarkEffectKey:'");
        sb.append(this.r);
        sb.append("', mFrameStyle:");
        sb.append(this.g);
        sb.append(",mSubWatermarkType:");
        return kj1.a(sb, this.w, '}');
    }
}
