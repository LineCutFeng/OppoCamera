package com.oplus.ocs.ipu.watermark.masterwatermark;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import com.oplus.ocs.ipu.watermark.beans.WatermarkBitmapHold;

/* loaded from: classes11.dex */
public class MasterWatermarkAssembler {
    private static final String TAG = "MasterWatermarkAssembler-aiMaster";
    private static final String WATERMARK_JNI = "WaterMark-Jni";
    private static final String WATERMARK_PHOTO = "watermark_photo";
    private static Bitmap sCropTextureBackgroundBitmap;
    private static String sLastCropTextureResourcePath;
    private static Size sLastSize;
    private static String sLastTextureResourcePath;
    private static Bitmap sTextureBackgroundBitmap;

    static {
        System.loadLibrary(WATERMARK_JNI);
        System.loadLibrary(WATERMARK_PHOTO);
    }

    public static void assemble(WatermarkBitmapHold watermarkBitmapHold, int i, Object obj, boolean z, int i2) {
        long j;
        Log.i(TAG, "assemble, hardwareBufferAllocate");
        long hardwareBufferAllocate = hardwareBufferAllocate(watermarkBitmapHold.getMakeupImageWidth(), watermarkBitmapHold.getMakeupImageHeight(), i2);
        if (i == 0 || 4 == i || 5 == i) {
            Bitmap bitmap = (Bitmap) obj;
            Log.d(TAG, "assemble, format change, bitmapWidth: " + bitmap.getWidth() + ", bitmapHeight: " + bitmap.getHeight() + ", outputWidth: " + watermarkBitmapHold.getMakeupImageWidth() + ", outputHeight: " + watermarkBitmapHold.getMakeupImageHeight() + ", pictureSize: " + watermarkBitmapHold.getYuvInfo().mPictureSize);
            if (bitmap.getWidth() > watermarkBitmapHold.getMakeupImageWidth() || bitmap.getHeight() > watermarkBitmapHold.getMakeupImageHeight()) {
                watermarkBitmapHold.setFinalBitmap(bitmap);
                releaseHardwareBuffer(hardwareBufferAllocate);
                Log.e(TAG, "assemble, input size bigger than output, bitmapWidth: " + bitmap.getWidth() + ", bitmapHeight: " + bitmap.getHeight() + ", outputWidth: " + watermarkBitmapHold.getMakeupImageWidth() + ", outputHeight: " + watermarkBitmapHold.getMakeupImageHeight() + ", pictureSize: " + watermarkBitmapHold.getYuvInfo().mPictureSize);
                return;
            }
            j = bitmapToHardwareBuffer(bitmap);
        } else if (obj instanceof Long) {
            j = ((Long) obj).longValue();
        } else {
            j = Long.parseLong((String) obj);
        }
        Log.i(TAG, "assemble, drawBackground");
        drawBackground(hardwareBufferAllocate, j, watermarkBitmapHold, i);
        Log.i(TAG, "assemble, draw downBitmapList");
        drawBitmaps(hardwareBufferAllocate, watermarkBitmapHold.getDownBitmapList(), watermarkBitmapHold);
        Log.i(TAG, "assemble, drawOriginBitmap");
        drawOriginBitmap(hardwareBufferAllocate, j, watermarkBitmapHold);
        Log.i(TAG, "assemble, draw upperBitmapList");
        drawBitmaps(hardwareBufferAllocate, watermarkBitmapHold.getUpperBitmapList(), watermarkBitmapHold);
        if (z) {
            Log.i(TAG, "assemble, hardwareBufferToBitmap");
            watermarkBitmapHold.setFinalBitmap(hardwareBufferToBitmap(hardwareBufferAllocate));
        }
        Log.i(TAG, "assemble, inputBuffer: " + hardwareBufferAllocate);
        watermarkBitmapHold.setFinalBuffer(hardwareBufferAllocate);
        if (i == 0 || 4 == i || 5 == i) {
            releaseHardwareBuffer(j);
            if (4 == i) {
                releaseHardwareBuffer(hardwareBufferAllocate);
            }
        }
    }

    public static native long bitmapToHardwareBuffer(Bitmap bitmap);

    public static native Bitmap convertBitmapColorGamut(Bitmap bitmap);

    public static native String convertRGBColorGamut(String str);

    public static native int copyBufferToCoord(long j, long j2, int i, int i2);

    public static Bitmap cropBitmap(Bitmap bitmap) {
        boolean z;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean z2 = true;
        if (width % 2 != 0) {
            width--;
            z = true;
        } else {
            z = false;
        }
        if (height % 2 != 0) {
            height--;
        } else {
            z2 = z;
        }
        if (z2) {
            return Bitmap.createScaledBitmap(bitmap, width, height, false);
        }
        return bitmap;
    }

    public static native long cropOriginBuffer(long j, int i, int i2);

    public static native long cropTextureBackgroundRes(Bitmap bitmap, int i, int i2);

    private static void drawBackground(long j, long j2, WatermarkBitmapHold watermarkBitmapHold, int i) {
        Bitmap bitmap = watermarkBitmapHold.getBitmapList()[5];
        if (bitmap != null) {
            long bitmapToHardwareBuffer = bitmapToHardwareBuffer(bitmap);
            copyBufferToCoord(bitmapToHardwareBuffer, j, 0, 0);
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
                Log.i(TAG, "drawBackground-GRADIENT, recycle bitmap");
            }
            releaseHardwareBuffer(bitmapToHardwareBuffer);
            return;
        }
        int backgroundType = watermarkBitmapHold.getBackgroundType();
        if (backgroundType == 0) {
            fillBufferWithColor(j, watermarkBitmapHold.getBackgroundColor());
        } else if (backgroundType == 1) {
            String backgroundPath = watermarkBitmapHold.getBackgroundPath();
            if (backgroundPath == null || backgroundPath.isEmpty()) {
                Log.e(TAG, "drawBackground-TEXTURE, bgPath is null or empty");
                return;
            }
            long cropTextureBackgroundRes = cropTextureBackgroundRes(readTextureBackgroundBitmap(backgroundPath), watermarkBitmapHold.getMakeupImageWidth(), watermarkBitmapHold.getMakeupImageHeight());
            copyBufferToCoord(cropTextureBackgroundRes, j, 0, 0);
            releaseHardwareBuffer(cropTextureBackgroundRes);
        } else if (backgroundType == 2) {
            if (i == 0) {
                fillBufferWithColor(j, "#808080");
            } else {
                gaussianBlur(j, j2, 25, 10.0f);
            }
            Log.d(TAG, "drawBackground-BLUR, gaussianBlur");
        }
    }

    private static synchronized void drawBitmaps(long j, Bitmap[] bitmapArr, WatermarkBitmapHold watermarkBitmapHold) {
        synchronized (MasterWatermarkAssembler.class) {
            for (int i = 0; i < bitmapArr.length; i++) {
                if (bitmapArr[i] != null) {
                    CompositionParams compositionParams = new CompositionParams();
                    compositionParams.mSrcImageWidth = watermarkBitmapHold.getMakeupImageWidth();
                    compositionParams.mSrcImageHeight = watermarkBitmapHold.getMakeupImageHeight();
                    compositionParams.mDisplayMetricsWidth = watermarkBitmapHold.getYuvInfo().mScreenSize.getWidth();
                    compositionParams.mDisplayMetricsHeight = watermarkBitmapHold.getYuvInfo().mScreenSize.getHeight();
                    compositionParams.mOrientation = 0;
                    compositionParams.mBorderX = watermarkBitmapHold.getBorderXList()[i];
                    compositionParams.mBorderY = watermarkBitmapHold.getBorderYList()[i];
                    compositionParams.mRefWidth = watermarkBitmapHold.getRefWidthArray()[i];
                    Log.d(TAG, "drawBitmaps, srcImageWidth: " + watermarkBitmapHold.getMakeupImageWidth() + ", srcImageHeight: " + watermarkBitmapHold.getMakeupImageHeight() + ", displayMetricsWidth: " + watermarkBitmapHold.getYuvInfo().mScreenSize.getWidth() + ", displayMetricsHeight: " + watermarkBitmapHold.getYuvInfo().mScreenSize.getHeight() + ", orientation: " + watermarkBitmapHold.getYuvInfo().mOrientation + ", borderX: " + watermarkBitmapHold.getBorderXList()[i] + ", borderY: " + watermarkBitmapHold.getBorderYList()[i] + ", refWidth: " + watermarkBitmapHold.getRefWidthArray()[i]);
                    watermarkComposite(j, bitmapArr[i], compositionParams);
                }
            }
        }
    }

    private static void drawOriginBitmap(long j, long j2, WatermarkBitmapHold watermarkBitmapHold) {
        copyBufferToCoord(j2, j, watermarkBitmapHold.getMakeupImageStartX(), watermarkBitmapHold.getMakeupImageStartY());
    }

    public static native int fillBufferWithColor(long j, String str);

    public static native int gaussianBlur(long j, long j2, int i, float f);

    public static Bitmap getTextureBackgroundForLivePhoto(WatermarkBitmapHold watermarkBitmapHold) {
        String backgroundPath = watermarkBitmapHold.getBackgroundPath();
        Log.d(TAG, "getTextureBackgroundForLivePhoto bgPath: " + backgroundPath);
        if (needUpdateTextureBackground(watermarkBitmapHold)) {
            long cropTextureBackgroundRes = cropTextureBackgroundRes(readTextureBackgroundBitmap(backgroundPath), watermarkBitmapHold.getMakeupImageWidth(), watermarkBitmapHold.getMakeupImageHeight());
            sCropTextureBackgroundBitmap = hardwareBufferToBitmap(cropTextureBackgroundRes);
            releaseHardwareBuffer(cropTextureBackgroundRes);
            Log.e(TAG, "getTextureBackgroundForLivePhoto regenerate, orientation: " + watermarkBitmapHold.getYuvInfo().mOrientation + ", width: " + watermarkBitmapHold.getMakeupImageWidth() + ", height: " + watermarkBitmapHold.getMakeupImageHeight());
        }
        sLastCropTextureResourcePath = backgroundPath;
        sLastSize = watermarkBitmapHold.getYuvInfo().mPictureSize;
        return sCropTextureBackgroundBitmap;
    }

    public static native long hardwareBufferAllocate(int i, int i2, int i3);

    public static native Bitmap hardwareBufferToBitmap(long j);

    public static boolean needUpdateTextureBackground(WatermarkBitmapHold watermarkBitmapHold) {
        Log.e(TAG, "needUpdateTextureBackground pictureSize: " + watermarkBitmapHold.getYuvInfo().mPictureSize + ", width: " + watermarkBitmapHold.getMakeupImageWidth() + ", height: " + watermarkBitmapHold.getMakeupImageHeight());
        if (!TextUtils.equals(watermarkBitmapHold.getBackgroundPath(), sLastCropTextureResourcePath) || sLastSize != watermarkBitmapHold.getYuvInfo().mPictureSize) {
            return true;
        }
        return false;
    }

    private static synchronized Bitmap readTextureBackgroundBitmap(String str) {
        Bitmap bitmap;
        synchronized (MasterWatermarkAssembler.class) {
            if (sTextureBackgroundBitmap == null || !TextUtils.equals(str, sLastTextureResourcePath)) {
                new BitmapFactory.Options().inPreferredConfig = Bitmap.Config.ARGB_8888;
                sTextureBackgroundBitmap = BitmapFactory.decodeFile(str);
            }
            sLastTextureResourcePath = str;
            bitmap = sTextureBackgroundBitmap;
        }
        return bitmap;
    }

    public static native int releaseHardwareBuffer(long j);

    public static native int watermarkComposite(long j, Bitmap bitmap, CompositionParams compositionParams);
}
