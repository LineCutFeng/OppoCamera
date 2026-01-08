package com.oplusos.vfxsdk.doodleengine.util;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.view.Surface;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: NativePaint.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/util/NativePaint;", "", "<init>", "()V", "paint_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class NativePaint {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f16295a = 0;

    static {
        System.loadLibrary(MasterWatermarkJsonReader.ElementChild.PAINT);
    }

    @JvmStatic
    public static final native void clear(long j);

    @JvmStatic
    public static final native void destroyRenderThread(long j);

    @JvmStatic
    public static final native void drawSizePoint(long j, float f);

    @JvmStatic
    public static final native void enableOverlay(long j);

    @JvmStatic
    public static final native void exit(long j);

    @JvmStatic
    public static final native void extendCanvas(long j, float f);

    @JvmStatic
    public static final native void getCanvasBitmap(long j, Bitmap bitmap);

    @JvmStatic
    public static final native int getCanvasHeight(long j);

    @JvmStatic
    public static final native void getCaptureBitmap(long j, Bitmap bitmap);

    @JvmStatic
    public static final native float getContentOffsetX(long j);

    @JvmStatic
    public static final native float getContentOffsetY(long j);

    @JvmStatic
    public static final native float getContentScale(long j);

    @JvmStatic
    public static final native int getDisplayHeight(long j);

    @JvmStatic
    public static final native int getLoadedStatus(long j);

    @JvmStatic
    public static final native int getMaxPaintHeight(long j);

    @JvmStatic
    public static final native long getPaintFileSize(long j);

    @JvmStatic
    public static final native int getPaintHeight(long j);

    @JvmStatic
    public static final native boolean getRedoStatus(long j);

    @JvmStatic
    public static final native void getRelativeCanvasBitmap(long j, Bitmap bitmap);

    @JvmStatic
    public static final native int getSavedStatus(long j);

    @JvmStatic
    public static final native float getTopBlank(long j);

    @JvmStatic
    public static final native String getTrackInfo(long j);

    @JvmStatic
    public static final native boolean getUndoStatus(long j);

    @JvmStatic
    public static final native void initContentTrans(long j, float f, float f2, float f3);

    @JvmStatic
    public static final native void initImageViewTrans(long j, float f, float f2, float f3);

    @JvmStatic
    public static final native long initRenderThread(long j, PaintInstance paintInstance, AssetManager assetManager, String str, int i, int i2, float f, float f2, float f3, float f4, int i3, int i4, int i5, boolean z);

    @JvmStatic
    public static final native void invalidate(long j);

    @JvmStatic
    public static final native boolean isChanged(long j);

    @JvmStatic
    public static final native boolean isStrokeEmpty(long j);

    @JvmStatic
    public static final native int isThereMore(int i, int i2, String str);

    @JvmStatic
    public static final native int load(long j, String str, String str2);

    @JvmStatic
    public static final native float menuHeightValue(long j);

    @JvmStatic
    public static final native float menuPositionX(long j);

    @JvmStatic
    public static final native float menuPositionY(long j);

    @JvmStatic
    public static final native float menuRotateValue(long j);

    @JvmStatic
    public static final native int menuType(long j);

    @JvmStatic
    public static final native float menuWidthValue(long j);

    @JvmStatic
    public static final native void moveBy(long j, float f, float f2);

    @JvmStatic
    public static final native void readCanvasData(long j, int i, int i2);

    @JvmStatic
    public static final native void redo(long j);

    @JvmStatic
    public static final native void refreshScreen(long j);

    @JvmStatic
    public static final native void releaseBackGroundGlobalRef(long j);

    @JvmStatic
    public static final native void reset(long j);

    @JvmStatic
    public static final native void rollEnd(long j);

    @JvmStatic
    public static final native void rollStart(long j, boolean z);

    @JvmStatic
    public static final native void rolling(long j, float f, boolean z, boolean z2);

    @JvmStatic
    public static final native float rotateIconPositionX(long j);

    @JvmStatic
    public static final native float rotateIconPositionY(long j);

    @JvmStatic
    public static final native int save(long j, String str, String str2, int i, long j2);

    @JvmStatic
    public static final native void saveDrawings(long j, String str, long j2);

    @JvmStatic
    public static final native void savePreview(long j, String str, long j2);

    @JvmStatic
    public static final native void saveRelativeCanvasInfo(long j, int i, int i2, int i3, int i4, int i5, int i6, long j2);

    @JvmStatic
    public static final native void setAlpha(long j, float f);

    @JvmStatic
    public static final native void setBackground(long j, Bitmap bitmap);

    @JvmStatic
    public static final native void setCanvasRect(long j, int i, int i2);

    @JvmStatic
    public static final native void setCaptureSize(long j, int i, int i2);

    @JvmStatic
    public static final native void setColor(long j, float f, float f2, float f3);

    @JvmStatic
    public static final native void setContentTrans(long j, float f, float f2, float f3);

    @JvmStatic
    public static final native void setDarkTheme(long j, boolean z);

    @JvmStatic
    public static final native void setDrawablePages(long j, int i, boolean z);

    @JvmStatic
    public static final native void setEraser(long j, int i, float f);

    @JvmStatic
    public static final native void setFingerZoomEnabled(long j, boolean z);

    @JvmStatic
    public static final native void setImageViewTrans(long j, float f, float f2, float f3);

    @JvmStatic
    public static final native void setInputType(long j, boolean z);

    @JvmStatic
    public static final native void setMaxScaleFactor(long j, float f);

    @JvmStatic
    public static final native void setMinScaleFactor(long j, float f);

    @JvmStatic
    public static final native void setOnlyStylusDrawing(long j, boolean z);

    @JvmStatic
    public static final native void setPaintType(long j, int i, float f, float f2, float f3, float f4, float f5, int i2);

    @JvmStatic
    public static final native void setPaintViewSize(long j, int i, int i2);

    @JvmStatic
    public static final native void setRefreshRate(long j, float f);

    @JvmStatic
    public static final native void setSelector(long j);

    @JvmStatic
    public static final native void setSelectorOperation(long j, int i);

    @JvmStatic
    public static final native void setSize(long j, float f);

    @JvmStatic
    public static final native void setSmoothFilterInfo(long j, int i, float f);

    @JvmStatic
    public static final native void setTopBlank(long j, float f);

    @JvmStatic
    public static final native void setUnlimitedScale(long j, boolean z);

    @JvmStatic
    public static final native void shapeRegular(long j);

    @JvmStatic
    public static final native void showCanvasBounds(long j, boolean z);

    @JvmStatic
    public static final native void surfaceChanged(long j, Surface surface);

    @JvmStatic
    public static final native void surfaceChangedNoWait(long j, Surface surface);

    @JvmStatic
    public static final native void surfaceCreated(long j, Surface surface);

    @JvmStatic
    public static final native void surfaceCreatedNoWait(long j, Surface surface);

    @JvmStatic
    public static final native void surfaceDestroyed(long j);

    @JvmStatic
    public static final native void surfaceDestroyedWithSurface(long j, Surface surface);

    @JvmStatic
    public static final native void touchEvent(long j, int i, long j2, int i2, int i3, float[] fArr);

    @JvmStatic
    public static final native void undo(long j);
}
