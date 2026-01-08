package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.util.Size;
import androidx.annotation.NonNull;
import com.oplus.ocs.camera.ipuapi.process.ProcessConfig;
import com.oplus.ocs.camera.ipuapi.process.a;
import com.oplus.ocs.camera.ipuapi.process.watermark.result.WatermarkProcessResult;
import com.oplus.ocs.camera.ipusdk.processunit.IProcessUnitSDK;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;
import com.oplus.ocs.camera.ipusdk.processunit.watermark.WatermarkProcessUnitSDK;
import com.oplus.ocs.ipu.watermark.beans.WatermarkBitmapHold;
import com.oplus.ocs.ipu.watermark.beans.WatermarkYuvInfo;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkAssembler;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkCreator;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkElementProcessor;
import java.util.Objects;

/* compiled from: WatermarkProcessUnit.java */
/* loaded from: classes11.dex */
public class kyn extends a<usn, iyn, WatermarkProcessResult> {
    public final WatermarkProcessUnitSDK b = j();
    @NonNull
    public final Context c;
    public Bitmap d;
    public Size e;
    public Size f;

    public kyn(@NonNull Context context) {
        Log.i("WatermarkProcessUnit", "WatermarkProcessUnit");
        long currentTimeMillis = System.currentTimeMillis();
        this.c = context;
        Log.i("WatermarkProcessUnit", "WatermarkProcessUnit X, spend time: " + (System.currentTimeMillis() - currentTimeMillis));
    }

    public static int[] g(@NonNull Size size, int i, int i2, int i3, int i4, int i5) {
        try {
            Objects.requireNonNull(size);
            return MasterWatermarkCreator.getWatermarkFinalPictureParams(size, i, i2, i3, i4, i5);
        } catch (NoSuchMethodError unused) {
            Log.w("WatermarkProcessUnit", "getFinalWatermarkPictureParams fail, No Such Method Exception!");
            Log.w("WatermarkProcessUnit", "NOTICE: this method is deprecated, use getFinalWatermarkPictureParams(Size, int, int, int, int, int) replace please.");
            int dp2Pixel = MasterWatermarkElementProcessor.dp2Pixel(size, (double) i2, i);
            int dp2Pixel2 = MasterWatermarkElementProcessor.dp2Pixel(size, (double) i3, i);
            int dp2Pixel3 = MasterWatermarkElementProcessor.dp2Pixel(size, (double) i4, i);
            int dp2Pixel4 = MasterWatermarkElementProcessor.dp2Pixel(size, (double) i5, i);
            return new int[]{dp2Pixel, dp2Pixel2, dp2Pixel3, dp2Pixel4, gon.c(size.getWidth() + dp2Pixel + dp2Pixel3), gon.c(size.getHeight() + dp2Pixel2 + dp2Pixel4)};
        }
    }

    @Override // com.oplus.ocs.camera.ipuapi.process.a
    @NonNull
    public final IProcessUnitSDK c() {
        return this.b;
    }

    @Override // com.oplus.ocs.camera.ipuapi.process.a
    public final boolean e() {
        return super.e();
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0133  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0171  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0173  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0183  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x018a  */
    /* renamed from: h */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int b(com.oplus.aiunit.vision.usn r14, android.graphics.Bitmap r15) {
        /*
        // Method dump skipped, instructions count: 545
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kyn.b(com.oplus.aiunit.vision.usn, android.graphics.Bitmap):int");
    }

    public int i(usn usn, Bitmap bitmap, long j) {
        Log.e("WatermarkProcessUnit", "init, mPictureSize:" + this.f);
        m(bitmap);
        int init = this.b.init(this.c);
        Log.i("WatermarkProcessUnit", "init X, spend time: " + (System.currentTimeMillis() - j));
        return init;
    }

    public WatermarkProcessUnitSDK j() {
        return new WatermarkProcessUnitSDK();
    }

    /* renamed from: k */
    public final WatermarkProcessResult a(@NonNull iyn iyn, ProcessConfig processConfig) {
        Log.i("WatermarkProcessUnit", "processImage");
        super.a(iyn, processConfig);
        Context context = this.c;
        if ("com.oplus.camera".equals(context.getPackageName())) {
            WatermarkBitmapHold a2 = x0o.a(iyn, iyn.a(context, false), this.c, this.f, this.e, false);
            WatermarkProcessResult watermarkProcessResult = new WatermarkProcessResult();
            watermarkProcessResult.setResultCode(0);
            watermarkProcessResult.setWatermarkBitmapHold(a2);
            Log.i("WatermarkProcessUnit", "processImage X");
            return watermarkProcessResult;
        }
        WatermarkYuvInfo a3 = iyn.a(context, true);
        WatermarkBitmapHold a4 = x0o.a(iyn, a3, this.c, this.f, this.e, true);
        WatermarkProcessResult watermarkProcessResult2 = new WatermarkProcessResult();
        if (9 == iyn.m) {
            MasterWatermarkAssembler.assemble(a4, 4, this.d, true, 17);
            watermarkProcessResult2.setResultCode(0);
            watermarkProcessResult2.setResultBitmap(a4.getFinalBitmap());
            watermarkProcessResult2.setWatermarkBitmapHold(a4);
        } else {
            watermarkProcessResult2 = l(a3, a4, iyn);
        }
        Log.i("WatermarkProcessUnit", "processImage X");
        return watermarkProcessResult2;
    }

    public final WatermarkProcessResult l(WatermarkYuvInfo watermarkYuvInfo, WatermarkBitmapHold watermarkBitmapHold, iyn iyn) {
        RequestKey<Integer> requestKey = hyn.f5281a;
        Integer valueOf = Integer.valueOf(this.e.getWidth());
        WatermarkProcessUnitSDK watermarkProcessUnitSDK = this.b;
        watermarkProcessUnitSDK.setProcessParameter(requestKey, valueOf);
        watermarkProcessUnitSDK.setProcessParameter(hyn.b, Integer.valueOf(this.e.getHeight()));
        watermarkProcessUnitSDK.setProcessParameter(hyn.c, Integer.valueOf(watermarkBitmapHold.getBorderX()));
        watermarkProcessUnitSDK.setProcessParameter(hyn.e, Integer.valueOf(watermarkBitmapHold.getBorderY()));
        if (watermarkBitmapHold.getSize() != null) {
            if (1 == watermarkBitmapHold.getSize().getWidth() && 1 == watermarkBitmapHold.getSize().getHeight() && 1 == watermarkBitmapHold.getRefWidth()) {
                Log.e("WatermarkProcessUnit", "processImage holder create fail.");
                return null;
            }
            watermarkProcessUnitSDK.setProcessParameter(hyn.g, Integer.valueOf(watermarkBitmapHold.getSize().getWidth()));
            watermarkProcessUnitSDK.setProcessParameter(hyn.i, Integer.valueOf(watermarkBitmapHold.getSize().getHeight()));
        }
        watermarkProcessUnitSDK.setProcessParameter(hyn.o, Integer.valueOf(watermarkBitmapHold.getRefWidth()));
        watermarkProcessUnitSDK.setProcessParameter(hyn.q, Integer.valueOf(watermarkYuvInfo.mOrientation));
        if (2 == iyn.b() || 6 == iyn.b() || 4 == iyn.b() || 5 == iyn.b() || 7 == iyn.b() || 8 == iyn.b() || 9 == iyn.b()) {
            watermarkProcessUnitSDK.setProcessParameter(hyn.r, 1);
        } else {
            watermarkProcessUnitSDK.setProcessParameter(hyn.r, 0);
        }
        if (watermarkBitmapHold.isColorUseBlackBackground()) {
            watermarkProcessUnitSDK.setProcessParameter(hyn.D, Boolean.TRUE);
        }
        if (!watermarkBitmapHold.isColorEnable() || 9 != iyn.b()) {
            watermarkProcessUnitSDK.setProcessParameter(hyn.E, Boolean.FALSE);
        } else {
            watermarkProcessUnitSDK.setProcessParameter(hyn.E, Boolean.valueOf(watermarkBitmapHold.isColorEnable()));
            watermarkProcessUnitSDK.setProcessParameter(hyn.F, Integer.valueOf(watermarkBitmapHold.getColorX()));
            watermarkProcessUnitSDK.setProcessParameter(hyn.G, Integer.valueOf(watermarkBitmapHold.getColorY()));
            watermarkProcessUnitSDK.setProcessParameter(hyn.H, Integer.valueOf(watermarkBitmapHold.getColorType()));
            watermarkProcessUnitSDK.setProcessParameter(hyn.I, Integer.valueOf(watermarkBitmapHold.getColorDistance()));
            watermarkProcessUnitSDK.setProcessParameter(hyn.K, Integer.valueOf(watermarkBitmapHold.getColorRadius()));
            watermarkProcessUnitSDK.setProcessParameter(hyn.J, Integer.valueOf(watermarkBitmapHold.getColorCount()));
            watermarkProcessUnitSDK.setProcessParameter(hyn.L, Integer.valueOf(watermarkBitmapHold.getColorBlurScope()));
        }
        watermarkProcessUnitSDK.setProcessParameter(hyn.s, Integer.valueOf(watermarkBitmapHold.getMakeupImageWidth()));
        watermarkProcessUnitSDK.setProcessParameter(hyn.t, Integer.valueOf(watermarkBitmapHold.getMakeupImageHeight()));
        watermarkProcessUnitSDK.setProcessParameter(hyn.u, Integer.valueOf(watermarkBitmapHold.getMakeupImageStartX()));
        watermarkProcessUnitSDK.setProcessParameter(hyn.v, Integer.valueOf(watermarkBitmapHold.getMakeupImageStartY()));
        if (9 == iyn.b()) {
            watermarkProcessUnitSDK.setProcessParameter(hyn.p, watermarkBitmapHold.getRefWidthArray());
            watermarkProcessUnitSDK.setProcessParameter(hyn.d, watermarkBitmapHold.getBorderXList());
            watermarkProcessUnitSDK.setProcessParameter(hyn.f, watermarkBitmapHold.getBorderYList());
            watermarkProcessUnitSDK.setProcessParameter(hyn.h, watermarkBitmapHold.getWatermarkWidthArray());
            watermarkProcessUnitSDK.setProcessParameter(hyn.j, watermarkBitmapHold.getWatermarkHeightArray());
            watermarkProcessUnitSDK.setProcessParameter(hyn.k, Boolean.TRUE);
            watermarkProcessUnitSDK.setProcessParameter(hyn.l, Integer.valueOf(watermarkBitmapHold.getBackgroundType()));
            watermarkProcessUnitSDK.setProcessParameter(hyn.m, watermarkBitmapHold.getBackgroundColor());
            watermarkProcessUnitSDK.setProcessParameter(hyn.n, watermarkBitmapHold.getBackgroundPath());
            watermarkProcessUnitSDK.setProcessParameter(hyn.w, watermarkBitmapHold.getBitmapList()[0]);
            watermarkProcessUnitSDK.setProcessParameter(hyn.x, watermarkBitmapHold.getBitmapList()[1]);
            watermarkProcessUnitSDK.setProcessParameter(hyn.y, watermarkBitmapHold.getBitmapList()[2]);
            watermarkProcessUnitSDK.setProcessParameter(hyn.z, watermarkBitmapHold.getBitmapList()[3]);
            watermarkProcessUnitSDK.setProcessParameter(hyn.A, watermarkBitmapHold.getBitmapList()[4]);
            watermarkProcessUnitSDK.setProcessParameter(hyn.B, watermarkBitmapHold.getBitmapList()[5]);
        } else {
            watermarkProcessUnitSDK.setProcessParameter(hyn.w, watermarkBitmapHold.getBitmap());
        }
        watermarkProcessUnitSDK.setProcessParameter(hyn.C, 5);
        watermarkProcessUnitSDK.processImage();
        WatermarkProcessResult watermarkProcessResult = new WatermarkProcessResult();
        watermarkProcessResult.setResultCode(((Integer) watermarkProcessUnitSDK.getProcessResult(jyn.f6095a)).intValue());
        watermarkProcessResult.setResultBitmap((Bitmap) watermarkProcessUnitSDK.getProcessResult(jyn.b));
        watermarkProcessResult.setWatermarkBitmapHold(watermarkBitmapHold);
        Log.i("WatermarkProcessUnit", "processImage X");
        return watermarkProcessResult;
    }

    public final void m(Bitmap bitmap) {
        RequestKey<Bitmap> requestKey = tsn.f10496a;
        WatermarkProcessUnitSDK watermarkProcessUnitSDK = this.b;
        watermarkProcessUnitSDK.setInitParameter(requestKey, bitmap);
        watermarkProcessUnitSDK.setInitParameter(tsn.b, Integer.valueOf(bitmap.getWidth()));
        watermarkProcessUnitSDK.setInitParameter(tsn.c, Integer.valueOf(bitmap.getHeight()));
        watermarkProcessUnitSDK.setInitParameter(tsn.d, 5);
    }
}
