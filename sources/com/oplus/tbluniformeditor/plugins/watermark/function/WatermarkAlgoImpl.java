package com.oplus.tbluniformeditor.plugins.watermark.function;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Gainmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.location.Location;
import android.os.Build;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.con;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.kyn;
import com.oplus.ocs.camera.ipuapi.IPUClient;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.common.graphic.ImageUtil;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import com.oplus.tbluniformeditor.plugins.watermark.data.AiWatermarkMasterParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.Const;
import com.oplus.tbluniformeditor.plugins.watermark.data.LocalHdrInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.PhoneInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.PrivacyWatermarkParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.PrivacyWatermarkStyle;
import com.oplus.tbluniformeditor.plugins.watermark.data.RealmeWatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.ShootingInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.SourceInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.SpringFestivalBgColor;
import com.oplus.tbluniformeditor.plugins.watermark.data.SpringFestivalParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.SpringFestivalStyle;
import com.oplus.tbluniformeditor.plugins.watermark.data.UltraHdrInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkColorInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkContent;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkCustomInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkDevice;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkDirectorFilterInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkEditResult;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkFilterInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkPattern;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkPosition;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkTextSize;
import com.oplus.tbluniformeditor.plugins.watermark.engine.GalleryWatermarkEditor;
import com.oplus.tbluniformeditor.plugins.watermark.engine.IGraphicWatermarkEditor;
import com.oplus.tbluniformeditor.plugins.watermark.engine.IPUAiMasterWatermarkEditor;
import com.oplus.tbluniformeditor.plugins.watermark.engine.IPUWatermarkEditor;
import com.oplus.tbluniformeditor.plugins.watermark.utils.WatermarkUtil;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class WatermarkAlgoImpl implements IPluginFuncDelegate {
    private static final int MAX_BUFFER_SIZE = 118548544;
    private static final String TAG = e93.d("WatermarkAlgoImpl");
    private final PluginContext mContext;
    private GalleryWatermarkEditor mGalleryEditor;
    private volatile boolean mHasCanceled;
    private volatile boolean mHasInitialized;
    private IPUAiMasterWatermarkEditor mIPUAiMasterWatermarkEditor;
    private IPUWatermarkEditor mIPUEditor;
    private boolean mIsOsSupported;
    private PhoneInfo mPhotoInfo = null;
    private WatermarkDevice mWatermarkDevice = null;
    private WatermarkParams mWatermarkParams = null;
    private WatermarkCustomInfo mWatermarkCustomInfo = null;
    private WatermarkContent mWatermarkContent = null;
    private PrivacyWatermarkParams mPrivacyWatermarkParams = null;
    private RealmeWatermarkInfo mRealmeWatermarkInfo = null;
    private SpringFestivalParams mSpringFestivalParams = null;
    private AiWatermarkMasterParams mAiWatermarkMasterParams = null;
    private Size mPhotoSize = null;
    private Typeface mTypeface = null;
    private WatermarkInfo mWatermarkInfo = null;
    private UltraHdrInfo mUltraHdrInfo = null;
    private LocalHdrInfo mLocalHdrInfo = null;
    private ByteBuffer mBuffer = null;
    private int mBufferSize = 0;
    private int mRotation = 0;
    private boolean mIsNoCapture = false;
    private boolean mIsIPUSupportedTraditionWatermark = false;
    private boolean mIsIPUSupportAiMasterWatermark = false;
    private boolean mIsIPUFunctionSupported = false;
    private boolean mIsIPU = false;
    private volatile boolean mIsIPUHDRSupported = false;

    /* renamed from: com.oplus.tbluniformeditor.plugins.watermark.function.WatermarkAlgoImpl$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$android$graphics$Bitmap$Config;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            $SwitchMap$android$graphics$Bitmap$Config = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.RGBA_1010102.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.ARGB_8888.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private WatermarkAlgoImpl(@NonNull PluginContext pluginContext) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 34) {
            z = true;
        } else {
            z = false;
        }
        this.mIsOsSupported = z;
        this.mIPUEditor = null;
        this.mIPUAiMasterWatermarkEditor = null;
        this.mContext = pluginContext;
        this.mHasInitialized = false;
        this.mHasCanceled = false;
    }

    private void adjustWatermarkInfo(@NonNull SourceInfo sourceInfo, String str) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        if (Objects.equals(str, Const.CMD_WATERMARK_REMOVE)) {
            Size photoSize = this.mWatermarkInfo.getPhotoSize();
            Size bitmapSize = WatermarkUtil.getBitmapSize(sourceInfo.getSrcBitmap());
            if (photoSize != null && bitmapSize != null && !this.mWatermarkInfo.hasScaleRectAndCapture().booleanValue()) {
                WatermarkParams watermarkParams = this.mWatermarkParams;
                boolean z3 = false;
                Bitmap bitmap = null;
                if (watermarkParams != null) {
                    RectF displayRect = watermarkParams.getDisplayRect();
                    AiWatermarkMasterParams aiWatermarkMasterParams = this.mAiWatermarkMasterParams;
                    if (aiWatermarkMasterParams != null) {
                        jSONObject = aiWatermarkMasterParams.getmStyleJsonObject();
                    } else {
                        jSONObject = null;
                    }
                    if (this.mWatermarkParams.isFloatWatermark() || IPUAiMasterWatermarkEditor.isOnlyOverlayWatermark(jSONObject)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.mWatermarkParams.setDisplayRect(WatermarkUtil.calculateFinalScaleRect(displayRect, photoSize, bitmapSize, z));
                } else {
                    z = false;
                }
                AiWatermarkMasterParams aiWatermarkMasterParams2 = this.mAiWatermarkMasterParams;
                if (aiWatermarkMasterParams2 != null) {
                    this.mAiWatermarkMasterParams.setOverlayDisplayRect(WatermarkUtil.calculateFinalScaleRect(aiWatermarkMasterParams2.getOverlayDisplayRect(), photoSize, bitmapSize, z));
                    this.mAiWatermarkMasterParams.setImageDisplayRect(WatermarkUtil.calculateFinalScaleRect(this.mAiWatermarkMasterParams.getImageDisplayRect(), photoSize, bitmapSize, z));
                }
                Bitmap captureBitmap = sourceInfo.getCaptureBitmap();
                if (z && captureBitmap != null) {
                    float max = ((float) Math.max(bitmapSize.getWidth(), bitmapSize.getHeight())) / ((float) Math.max(photoSize.getWidth(), photoSize.getHeight()));
                    if (max != 1.0f) {
                        int i = ImageUtil.f16202a;
                        if (captureBitmap.getWidth() == 0 || captureBitmap.getHeight() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            int round = Math.round(((float) captureBitmap.getWidth()) * max);
                            int round2 = Math.round(((float) captureBitmap.getHeight()) * max);
                            if (round == captureBitmap.getWidth() && round2 == captureBitmap.getHeight()) {
                                bitmap = captureBitmap;
                            } else {
                                if (captureBitmap.getWidth() == 0 || captureBitmap.getHeight() == 0) {
                                    z3 = true;
                                }
                                if (!z3) {
                                    bitmap = Bitmap.createScaledBitmap(captureBitmap, round, round2, true);
                                }
                            }
                        }
                        sourceInfo.setCaptureBitmap(bitmap);
                    }
                }
            }
        }
    }

    private boolean copyBitmapByCanvas(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, Bitmap bitmap, Bitmap bitmap2, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Canvas canvas = new Canvas(bitmap2);
            Paint paint = new Paint();
            paint.setFilterBitmap(true);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            String str = TAG;
            cj0.c(str, "[copyBitmapByCanvas] cost time : " + (System.currentTimeMillis() - currentTimeMillis));
            return true;
        } catch (Exception e) {
            cj0.f(TAG, "[copyBitmapByCanvas] fail", e);
            WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1001);
            return false;
        }
    }

    private boolean copyBitmapByPixels(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, Bitmap bitmap, Bitmap bitmap2) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            reallocate(Math.max(bitmap.getWidth(), bitmap2.getWidth()), Math.max(bitmap.getHeight(), bitmap2.getHeight()), bitmap2.getConfig());
            bitmap.copyPixelsToBuffer(this.mBuffer);
            this.mBuffer.position(0);
            bitmap2.copyPixelsFromBuffer(this.mBuffer);
            this.mBuffer.clear();
            String str = TAG;
            cj0.c(str, "[copyBitmapByPixels] cost time : " + (System.currentTimeMillis() - currentTimeMillis));
            return true;
        } catch (Exception e) {
            cj0.f(TAG, "[copyBitmapByPixels] fail", e);
            WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1001);
            return false;
        }
    }

    private boolean copyBitmapToDst(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, Bitmap bitmap, Bitmap bitmap2, boolean z) {
        if (BitmapUtil.b(bitmap) || BitmapUtil.b(bitmap2)) {
            cj0.f(TAG, "[copyBitmapByCanvas] fail, src or dst bitmap is invalid", null);
            WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1001);
            return false;
        } else if (((long) bitmap.getWidth()) * ((long) bitmap.getHeight()) * ((long) getBytesPerPixel(bitmap.getConfig())) < 118548544) {
            return copyBitmapByPixels(iPluginArgumentsAccessor, bitmap, bitmap2);
        } else {
            return directOutputAlgoSource(iPluginArgumentsAccessor, bitmap, z);
        }
    }

    private boolean directOutputAlgoSource(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, Bitmap bitmap, boolean z) {
        if (z) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_CUSTOMIZE_OUTPUT_GAIN_BITMAP, bitmap);
            return true;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_CUSTOMIZE_OUTPUT_PRIMARY_BITMAP, bitmap);
        return true;
    }

    private boolean doAddWatermark(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo, boolean z) {
        if (sourceInfo.getSrcBitmap() != null && this.mWatermarkParams != null) {
            return doAddWatermarkAiMaster(iPluginArgumentsAccessor, sourceInfo, z);
        }
        WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1002);
        return false;
    }

    private boolean doAddWatermarkAiMaster(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo, boolean z) {
        Bitmap bitmap;
        if (this.mWatermarkInfo.getParams().getPattern() != WatermarkPattern.PATTERN_AI_MASTER) {
            return doAddWatermarkTradition(iPluginArgumentsAccessor, sourceInfo, z);
        }
        AiWatermarkMasterParams aiWatermarkMasterParams = this.mAiWatermarkMasterParams;
        if (aiWatermarkMasterParams == null || !aiWatermarkMasterParams.isValidParamsForAddWatermark()) {
            WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1002);
            return false;
        }
        WatermarkEditResult addWatermark = this.mIPUAiMasterWatermarkEditor.addWatermark(sourceInfo.getSrcBitmap(), this.mWatermarkInfo);
        if (addWatermark.isSuccess()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (sourceInfo.getDstBitmap() == null) {
                cj0.f(TAG, "doAddWatermarkAiMaster: dstBitmap is null", null);
                WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1001);
                return false;
            }
            int width = sourceInfo.getDstBitmap().getWidth();
            int height = sourceInfo.getDstBitmap().getHeight();
            iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_DEST_PRIMARY_SIZE, new Size(width, height));
            Bitmap transparentBgBitmap = addWatermark.getTransparentBgBitmap();
            if (transparentBgBitmap != null) {
                if (!(transparentBgBitmap.getWidth() == width && transparentBgBitmap.getHeight() == height)) {
                    transparentBgBitmap = Bitmap.createScaledBitmap(transparentBgBitmap, width, height, true);
                }
                iPluginArgumentsAccessor.setImmediateArg(Const.KEY_WATERMARK_TRANSPARENT, transparentBgBitmap);
            }
            JSONObject jSONObject = this.mAiWatermarkMasterParams.getmStyleJsonObject();
            if (!IPUAiMasterWatermarkEditor.isOnlyOverlayWatermark(jSONObject) || addWatermark.getDisplayRectF() == null) {
                if (IPUAiMasterWatermarkEditor.isOnlyFrameWatermark(jSONObject) && addWatermark.getImageDisplayRectF() != null) {
                    iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_AI_MASTER_IMAGE_DISPLAY_RECT, WatermarkUtil.calculateRectAccordingRotation(sourceInfo.getDstBitmap().getWidth(), sourceInfo.getDstBitmap().getHeight(), addWatermark.getImageDisplayRectF(), this.mRotation));
                } else if (!(!IPUAiMasterWatermarkEditor.isFrameAndOverlayWatermark(jSONObject) || addWatermark.getDisplayRectF() == null || addWatermark.getImageDisplayRectF() == null)) {
                    iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_AI_MASTER_OVERLAY_DISPLAY_RECT, addWatermark.getDisplayRectF());
                    Bitmap createBitmapSafe = WatermarkUtil.createBitmapSafe(sourceInfo.getDstBitmap(), (int) addWatermark.getDisplayRectF().left, (int) addWatermark.getDisplayRectF().top, (int) addWatermark.getDisplayRectF().width(), (int) addWatermark.getDisplayRectF().height());
                    if (createBitmapSafe != null) {
                        iPluginArgumentsAccessor.setImmediateArg(Const.KEY_WATERMARK_CAPTURE, createBitmapSafe);
                    }
                    iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_AI_MASTER_IMAGE_DISPLAY_RECT, addWatermark.getImageDisplayRectF());
                }
                bitmap = null;
            } else {
                RectF calculateRectAccordingRotation = WatermarkUtil.calculateRectAccordingRotation(sourceInfo.getDstBitmap().getWidth(), sourceInfo.getDstBitmap().getHeight(), addWatermark.getDisplayRectF(), this.mRotation);
                iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_AI_MASTER_OVERLAY_DISPLAY_RECT, calculateRectAccordingRotation);
                Bitmap createBitmapSafe2 = WatermarkUtil.createBitmapSafe(sourceInfo.getDstBitmap(), (int) calculateRectAccordingRotation.left, (int) calculateRectAccordingRotation.top, (int) calculateRectAccordingRotation.width(), (int) calculateRectAccordingRotation.height());
                bitmap = WatermarkUtil.createBitmapSafe(addWatermark.getTransparentBgBitmap(), (int) calculateRectAccordingRotation.left, (int) calculateRectAccordingRotation.top, (int) calculateRectAccordingRotation.width(), (int) calculateRectAccordingRotation.height());
                if (createBitmapSafe2 != null) {
                    iPluginArgumentsAccessor.setImmediateArg(Const.KEY_WATERMARK_CAPTURE, createBitmapSafe2);
                }
            }
            Bitmap bitmap2 = addWatermark.getBitmap();
            if (bitmap2 == null) {
                cj0.f(TAG, "doAddWatermarkAiMaster: resultBitmap is null", null);
                WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1001);
                return false;
            }
            if (!(bitmap2.getWidth() == width && bitmap2.getHeight() == height)) {
                bitmap2 = Bitmap.createScaledBitmap(bitmap2, width, height, true);
            }
            if (!copyBitmapToDst(iPluginArgumentsAccessor, bitmap2, sourceInfo.getDstBitmap(), false)) {
                return false;
            }
            if (z) {
                if (IPUAiMasterWatermarkEditor.isOnlyOverlayWatermark(jSONObject) || IPUAiMasterWatermarkEditor.isFrameAndOverlayWatermark(jSONObject)) {
                    Bitmap srcGainBitmap = sourceInfo.getSrcGainBitmap();
                    Bitmap srcBitmap = sourceInfo.getSrcBitmap();
                    if (srcGainBitmap == null || srcBitmap == null) {
                        cj0.f(TAG, "doAddWatermarkAiMaster: srcGainBitmap or srcBitmap is null", null);
                        WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1001);
                        return false;
                    }
                    if (srcGainBitmap.getConfig() == Bitmap.Config.ARGB_8888 && bitmap != null) {
                        RectF calculateRectAccordingRotation2 = WatermarkUtil.calculateRectAccordingRotation(sourceInfo.getDstBitmap().getWidth(), sourceInfo.getDstBitmap().getHeight(), addWatermark.getDisplayRectF(), this.mRotation);
                        float width2 = (((float) srcGainBitmap.getWidth()) * 1.0f) / ((float) srcBitmap.getWidth());
                        float height2 = (((float) srcGainBitmap.getHeight()) * 1.0f) / ((float) srcBitmap.getHeight());
                        IPUAiMasterWatermarkEditor iPUAiMasterWatermarkEditor = this.mIPUAiMasterWatermarkEditor;
                        srcGainBitmap = iPUAiMasterWatermarkEditor.addOverlayWatermark(srcGainBitmap, calculateRectAccordingRotation2, iPUAiMasterWatermarkEditor.getOverlayForGainMap(bitmap), width2, height2);
                    }
                    if (!copyBitmapToDst(iPluginArgumentsAccessor, srcGainBitmap, sourceInfo.getDstGainBitmap(), true)) {
                        return false;
                    }
                } else if (IPUAiMasterWatermarkEditor.isOnlyFrameWatermark(jSONObject)) {
                    WatermarkUtil.addGainWatermarkAiMaster(this.mContext.getContext(), jSONObject, this.mRotation, sourceInfo, this.mUltraHdrInfo);
                }
            }
            setHdrInfoToPipeline(iPluginArgumentsAccessor);
            WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 0);
            cj0.m(TAG, "ipuWatermarkCostTime afterAddWatermarkHandle costTime:" + (System.currentTimeMillis() - currentTimeMillis), null);
            return true;
        }
        WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1001);
        return false;
    }

    private boolean doAddWatermarkTradition(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo, boolean z) {
        int i;
        String checkDynamicRangeScheme = WatermarkUtil.checkDynamicRangeScheme(iPluginArgumentsAccessor);
        if (this.mIsIPU && this.mIsIPUHDRSupported && checkDynamicRangeScheme.equals(IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR) && this.mIsOsSupported && Build.VERSION.SDK_INT >= 34) {
            Gainmap gainmap = new Gainmap(sourceInfo.getSrcGainBitmap());
            float[] fArr = this.mUltraHdrInfo.mRatioMin;
            gainmap.setRatioMin(fArr[0], fArr[1], fArr[2]);
            float[] fArr2 = this.mUltraHdrInfo.mRatioMax;
            gainmap.setRatioMax(fArr2[0], fArr2[1], fArr2[2]);
            float[] fArr3 = this.mUltraHdrInfo.mGamma;
            gainmap.setGamma(fArr3[0], fArr3[1], fArr3[2]);
            float[] fArr4 = this.mUltraHdrInfo.mEpsilonSdr;
            gainmap.setEpsilonSdr(fArr4[0], fArr4[1], fArr4[2]);
            float[] fArr5 = this.mUltraHdrInfo.mEpsilonHdr;
            gainmap.setEpsilonHdr(fArr5[0], fArr5[1], fArr5[2]);
            sourceInfo.getSrcBitmap().setGainmap(gainmap);
        }
        WatermarkEditResult addWatermark = getWatermarkEditor(this.mWatermarkInfo).addWatermark(sourceInfo.getSrcBitmap(), this.mWatermarkInfo);
        if (!addWatermark.isSuccess() || addWatermark.getDisplayRectF() == null || sourceInfo.getDstBitmap() == null) {
            WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1001);
            return false;
        }
        int width = sourceInfo.getDstBitmap().getWidth();
        int height = sourceInfo.getDstBitmap().getHeight();
        iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_DEST_PRIMARY_SIZE, new Size(width, height));
        iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_DISPLAY_RECT, addWatermark.getDisplayRectF());
        Bitmap transparentBgBitmap = addWatermark.getTransparentBgBitmap();
        if (transparentBgBitmap != null) {
            if (!(transparentBgBitmap.getWidth() == width && transparentBgBitmap.getHeight() == height)) {
                transparentBgBitmap = Bitmap.createScaledBitmap(transparentBgBitmap, width, height, true);
            }
            iPluginArgumentsAccessor.setImmediateArg(Const.KEY_WATERMARK_TRANSPARENT, transparentBgBitmap);
        }
        if (this.mWatermarkInfo.getParams() != null && ((this.mWatermarkInfo.getParams().getPattern() == WatermarkPattern.PATTERN_NORMAL || this.mWatermarkInfo.getParams().getPattern() == WatermarkPattern.PATTERN_PRIVACY) && WatermarkUtil.checkDisplayRectFError(iPluginArgumentsAccessor, addWatermark.getDisplayRectF(), sourceInfo, this.mRotation))) {
            return false;
        }
        Bitmap bitmap = addWatermark.getBitmap();
        if (!(bitmap == null || (bitmap.getWidth() == width && bitmap.getHeight() == height))) {
            cj0.c(TAG, "[doAddWatermark]: ipu need to resize bitmap");
            bitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        }
        boolean copyBitmapToDst = copyBitmapToDst(iPluginArgumentsAccessor, bitmap, sourceInfo.getDstBitmap(), false);
        if (z) {
            if (!this.mIsIPU || !this.mIsIPUHDRSupported || !checkDynamicRangeScheme.equals(IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR) || !this.mIsOsSupported) {
                if (!WatermarkUtil.isFrameTypeWatermark(this.mWatermarkParams.getPattern()) || (i = this.mRotation) == 0) {
                    copyBitmapToDst = copyBitmapToDst(iPluginArgumentsAccessor, sourceInfo.getSrcGainBitmap(), sourceInfo.getDstGainBitmap(), true);
                } else {
                    WatermarkUtil.addGainWatermark(i, sourceInfo);
                }
            } else if (Build.VERSION.SDK_INT >= 34) {
                Gainmap gainmap2 = bitmap.getGainmap();
                Bitmap gainmapContents = gainmap2.getGainmapContents();
                this.mUltraHdrInfo.mRatioMin = gainmap2.getRatioMin();
                this.mUltraHdrInfo.mRatioMax = gainmap2.getRatioMax();
                this.mUltraHdrInfo.mGamma = gainmap2.getGamma();
                this.mUltraHdrInfo.mEpsilonSdr = gainmap2.getEpsilonSdr();
                this.mUltraHdrInfo.mEpsilonHdr = gainmap2.getEpsilonHdr();
                copyBitmapToDst = copyBitmapToDst(iPluginArgumentsAccessor, gainmapContents, sourceInfo.getDstGainBitmap(), true);
            }
        }
        if (!copyBitmapToDst) {
            return false;
        }
        if (this.mIsIPU) {
            WatermarkUtil.calculateIPUAddRect(iPluginArgumentsAccessor, sourceInfo, addWatermark.getDisplayRectF(), this.mRotation, z, WatermarkUtil.isFrameTypeWatermark(this.mWatermarkParams.getPattern()));
        } else {
            WatermarkUtil.calculateGalleryAddRect(iPluginArgumentsAccessor, sourceInfo, this.mRotation, z, WatermarkUtil.isFrameTypeWatermark(this.mWatermarkParams.getPattern()));
        }
        setHdrInfoToPipeline(iPluginArgumentsAccessor);
        WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    private boolean doRemoveWatermark(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo, boolean z) {
        if (sourceInfo.getSrcBitmap() != null && this.mWatermarkParams != null) {
            return doRemoveWatermarkAiMaster(iPluginArgumentsAccessor, sourceInfo, z);
        }
        WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1002);
        return false;
    }

    private boolean doRemoveWatermarkAiMaster(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo, boolean z) {
        if (this.mWatermarkParams.getPattern() != WatermarkPattern.PATTERN_AI_MASTER) {
            return doRemoveWatermarkTradition(iPluginArgumentsAccessor, sourceInfo, z);
        }
        AiWatermarkMasterParams aiWatermarkMasterParams = this.mAiWatermarkMasterParams;
        if (aiWatermarkMasterParams == null || !aiWatermarkMasterParams.isValidParamsForRemoveWatermark()) {
            WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1002);
            return false;
        }
        WatermarkEditResult removeWatermark = this.mIPUAiMasterWatermarkEditor.removeWatermark(sourceInfo.getSrcBitmap(), this.mWatermarkInfo, sourceInfo.getCaptureBitmap());
        if (!removeWatermark.isSuccess()) {
            WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1001);
            return false;
        }
        if (removeWatermark.getDisplayRectF() != null) {
            iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_AI_MASTER_OVERLAY_DISPLAY_RECT, removeWatermark.getDisplayRectF());
        }
        if (removeWatermark.getImageDisplayRectF() != null) {
            iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_AI_MASTER_IMAGE_DISPLAY_RECT, removeWatermark.getImageDisplayRectF());
        }
        if (removeWatermark.getTransparentBgBitmap() != null) {
            iPluginArgumentsAccessor.setImmediateArg(Const.KEY_WATERMARK_TRANSPARENT, removeWatermark.getTransparentBgBitmap());
        }
        if (!copyBitmapToDst(iPluginArgumentsAccessor, removeWatermark.getBitmap(), sourceInfo.getDstBitmap(), false)) {
            return false;
        }
        if (z) {
            JSONObject jSONObject = this.mAiWatermarkMasterParams.getmStyleJsonObject();
            if (IPUAiMasterWatermarkEditor.isOnlyFrameWatermark(jSONObject) || IPUAiMasterWatermarkEditor.isFrameAndOverlayWatermark(jSONObject)) {
                if (!copyBitmapToDst(iPluginArgumentsAccessor, WatermarkUtil.removeGainWatermarkAiMaster(this.mAiWatermarkMasterParams.getImageDisplayRect(), this.mRotation, sourceInfo), sourceInfo.getDstGainBitmap(), true)) {
                    return false;
                }
            } else if (IPUAiMasterWatermarkEditor.isOnlyOverlayWatermark(jSONObject)) {
                Bitmap srcGainBitmap = sourceInfo.getSrcGainBitmap();
                if (Build.VERSION.SDK_INT >= 34 && sourceInfo.getSrcGainBitmap().getConfig() == Bitmap.Config.ARGB_8888 && sourceInfo.getCaptureBitmap().getGainmap() != null) {
                    srcGainBitmap = this.mIPUAiMasterWatermarkEditor.addOverlayWatermark(sourceInfo.getSrcGainBitmap(), this.mAiWatermarkMasterParams.getOverlayDisplayRect(), sourceInfo.getCaptureBitmap().getGainmap().getGainmapContents(), (((float) sourceInfo.getSrcGainBitmap().getWidth()) * 1.0f) / ((float) sourceInfo.getSrcBitmap().getWidth()), (((float) sourceInfo.getSrcGainBitmap().getHeight()) * 1.0f) / ((float) sourceInfo.getSrcBitmap().getHeight()));
                }
                if (!copyBitmapToDst(iPluginArgumentsAccessor, srcGainBitmap, sourceInfo.getDstGainBitmap(), true)) {
                    return false;
                }
            }
        }
        setHdrInfoToPipeline(iPluginArgumentsAccessor);
        WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    private boolean doRemoveWatermarkTradition(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull SourceInfo sourceInfo, boolean z) {
        cj0.c(TAG, "[doRemoveWatermarkTradition]: using GalleryWatermarkEditor");
        WatermarkEditResult removeWatermark = this.mGalleryEditor.removeWatermark(sourceInfo.getSrcBitmap(), this.mWatermarkInfo, sourceInfo.getCaptureBitmap());
        if (removeWatermark.isSuccess()) {
            if (removeWatermark.getDisplayRectF() != null) {
                iPluginArgumentsAccessor.setStoreAbleArg(Const.KEY_WATERMARK_DISPLAY_RECT, removeWatermark.getDisplayRectF());
            }
            if (removeWatermark.getTransparentBgBitmap() != null) {
                iPluginArgumentsAccessor.setImmediateArg(Const.KEY_WATERMARK_TRANSPARENT, removeWatermark.getTransparentBgBitmap());
            }
            if (!copyBitmapToDst(iPluginArgumentsAccessor, removeWatermark.getBitmap(), sourceInfo.getDstBitmap(), false)) {
                return false;
            }
            if (!z) {
                WatermarkUtil.calculateSDRRemoveRect(iPluginArgumentsAccessor, sourceInfo, this.mRotation, WatermarkUtil.isFrameTypeWatermark(this.mWatermarkParams.getPattern()));
            } else if (!copyBitmapToDst(iPluginArgumentsAccessor, WatermarkUtil.removeGainWatermark(this.mRotation, sourceInfo, this.mWatermarkParams.getPattern()), sourceInfo.getDstGainBitmap(), true)) {
                return false;
            } else {
                WatermarkUtil.calculateHDRRemoveRect(iPluginArgumentsAccessor, sourceInfo, this.mRotation, WatermarkUtil.isFrameTypeWatermark(this.mWatermarkParams.getPattern()));
            }
            setHdrInfoToPipeline(iPluginArgumentsAccessor);
            WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 0);
            return true;
        }
        WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1001);
        return false;
    }

    private boolean doWatermark(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull String str, @NonNull SourceInfo sourceInfo, boolean z) {
        str.getClass();
        if (str.equals(Const.CMD_WATERMARK_REMOVE)) {
            return doRemoveWatermark(iPluginArgumentsAccessor, sourceInfo, z);
        }
        if (str.equals(Const.CMD_WATERMARK_ADD)) {
            return doAddWatermark(iPluginArgumentsAccessor, sourceInfo, z);
        }
        WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1002);
        return false;
    }

    private int getBytesPerPixel(Bitmap.Config config) {
        int i = AnonymousClass1.$SwitchMap$android$graphics$Bitmap$Config[config.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 4;
            }
        }
        return i2;
    }

    private IGraphicWatermarkEditor getWatermarkEditor(@NonNull WatermarkInfo watermarkInfo) {
        WatermarkPattern watermarkPattern;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        WatermarkParams params = watermarkInfo.getParams();
        if (params != null) {
            watermarkPattern = params.getPattern();
        } else {
            watermarkPattern = null;
        }
        WatermarkDevice device = watermarkInfo.getDevice();
        boolean z5 = false;
        if (device != null) {
            z = device.isHasselDevice();
        } else {
            z = false;
        }
        String str = TAG;
        StringBuilder sb = new StringBuilder("[addWatermark]: isIPUSupported[");
        sb.append(this.mIsIPUSupportedTraditionWatermark);
        sb.append("], isIPUFunctionSupported[");
        sb.append(this.mIsIPUFunctionSupported);
        sb.append("], (params != null)[");
        if (params != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append("], pattern[");
        sb.append(watermarkPattern);
        sb.append("], isHasselDevice[");
        sb.append(z);
        sb.append("], isFirstAPILevelBeforeU[");
        sb.append(this.mPhotoInfo.isFirstAPILevelBeforeU());
        sb.append("]");
        cj0.c(str, sb.toString());
        if (!this.mIsIPUSupportedTraditionWatermark || !this.mIsIPUFunctionSupported) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (params == null || !WatermarkUtil.isPatternSupportIPU(params.getPattern()) || params.isGrayImage()) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (watermarkPattern == WatermarkPattern.PATTERN_NORMAL && !z && this.mPhotoInfo.isFirstAPILevelBeforeU()) {
            z5 = true;
        }
        if (!z3 || !z4 || z5) {
            cj0.c(str, "[addWatermark]: using GalleryWatermarkEditor");
            return this.mGalleryEditor;
        }
        cj0.c(str, "[addWatermark]: using IPUWatermarkEditor");
        return this.mIPUEditor;
    }

    private con parseAddressBean(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_CONTENT_INFO, null);
        if (hashMap == null) {
            return null;
        }
        String str9 = (String) hashMap.get(Const.KEY_WATERMARK_ADDRESS_SUBTHOROIGHFACE);
        if (str9 == null) {
            str = "";
        } else {
            str = str9;
        }
        String str10 = (String) hashMap.get(Const.KEY_WATERMARK_ADDRESS_THOROIGHFACE);
        if (str10 == null) {
            str2 = "";
        } else {
            str2 = str10;
        }
        String str11 = (String) hashMap.get(Const.KEY_WATERMARK_ADDRESS_SUBLOCALITY);
        if (str11 == null) {
            str3 = "";
        } else {
            str3 = str11;
        }
        String str12 = (String) hashMap.get(Const.KEY_WATERMARK_ADDRESS_LOCALITY);
        if (str12 == null) {
            str4 = "";
        } else {
            str4 = str12;
        }
        String str13 = (String) hashMap.get(Const.KEY_WATERMARK_ADDRESS_SUBADMINAREA);
        if (str13 == null) {
            str5 = "";
        } else {
            str5 = str13;
        }
        String str14 = (String) hashMap.get(Const.KEY_WATERMARK_ADDRESS_ADMINAREA);
        if (str14 == null) {
            str6 = "";
        } else {
            str6 = str14;
        }
        String str15 = (String) hashMap.get(Const.KEY_WATERMARK_ADDRESS_COUNTRY);
        if (str15 == null) {
            str7 = "";
        } else {
            str7 = str15;
        }
        String str16 = (String) hashMap.get(Const.KEY_WATERMARK_ADDRESS_COUNTRYCODE);
        if (str16 == null) {
            str8 = "";
        } else {
            str8 = str16;
        }
        return new con(str2, str, str4, str3, str6, str5, str7, str8, (Location) hashMap.get(Const.KEY_WATERMARK_ADDRESS_LOCATION));
    }

    private void parseAiMasterWatermarkInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_AI_MASTER_INFO, null);
        if (hashMap != null) {
            this.mAiWatermarkMasterParams = new AiWatermarkMasterParams((String) hashMap.get(Const.KEY_WATERMARK_AI_MASTER_PLUGIN_NAME), (String) hashMap.get(Const.KEY_WATERMARK_AI_MASTER_STYLE_ID), (JSONObject) hashMap.get(Const.KEY_WATERMARK_AI_MASTER_STYLE_JSON), (RectF) hashMap.get(Const.KEY_WATERMARK_AI_MASTER_OVERLAY_DISPLAY_RECT), (RectF) hashMap.get(Const.KEY_WATERMARK_AI_MASTER_IMAGE_DISPLAY_RECT));
        }
    }

    private void parseHdrInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String checkDynamicRangeScheme = WatermarkUtil.checkDynamicRangeScheme(iPluginArgumentsAccessor);
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_HDR_INFO, null);
        if (hashMap != null) {
            if (checkDynamicRangeScheme.equals(IPluginMetaDelegate.HdrScheme.SCHEME_LOCAL_HDR)) {
                this.mLocalHdrInfo = new LocalHdrInfo();
                this.mLocalHdrInfo.mByteArray = (byte[]) hashMap.get(Constants.GLOBAL_KEY_LOCAL_HDR_INFO_KEY_BYTE_ARRAY);
            }
            if (checkDynamicRangeScheme.equals(IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR)) {
                this.mUltraHdrInfo = new UltraHdrInfo();
                float floatValue = ((Float) hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_DSP_RATIO_SDR)).floatValue();
                float floatValue2 = ((Float) hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_DSP_RATIO_HDR)).floatValue();
                float floatValue3 = ((Float) hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_SCALE)).floatValue();
                int intValue = ((Integer) hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_BASE_IMAGE_TYPE)).intValue();
                int intValue2 = ((Integer) hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_TYPE)).intValue();
                UltraHdrInfo ultraHdrInfo = this.mUltraHdrInfo;
                ultraHdrInfo.mRatioMin = (float[]) hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_RATIO_MIN);
                ultraHdrInfo.mRatioMax = (float[]) hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_RATIO_MAX);
                ultraHdrInfo.mGamma = (float[]) hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_GAMMA);
                ultraHdrInfo.mEpsilonSdr = (float[]) hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_EPSILON_SDR);
                ultraHdrInfo.mEpsilonHdr = (float[]) hashMap.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_EPSILON_HDR);
                ultraHdrInfo.mDisplayRatioSdr = floatValue;
                ultraHdrInfo.mDisplayRatioHdr = floatValue2;
                ultraHdrInfo.mScale = floatValue3;
                ultraHdrInfo.mBaseImageType = intValue;
                ultraHdrInfo.mType = intValue2;
            }
        }
    }

    private void parsePhotoInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_PHOTO_INFO, null);
        if (hashMap != null) {
            String str = (String) hashMap.get(Const.KEY_WATERMARK_MARKET_NAME);
            if (str == null) {
                str = Build.MODEL;
            }
            Boolean bool = (Boolean) hashMap.get(Const.KEY_WATERMARK_IS_REALME_BRAND);
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            Boolean bool2 = (Boolean) hashMap.get(Const.KEY_WATERMARK_IS_ONEPLUS_BRAND);
            if (bool2 != null) {
                z2 = bool2.booleanValue();
            } else {
                z2 = false;
            }
            Boolean bool3 = (Boolean) hashMap.get(Const.KEY_WATERMARK_IS_REGION_CN);
            if (bool3 != null) {
                z3 = bool3.booleanValue();
            } else {
                z3 = false;
            }
            Boolean bool4 = (Boolean) hashMap.get(Const.KEY_WATERMARK_IS_TABLET);
            if (bool4 != null) {
                z4 = bool4.booleanValue();
            } else {
                z4 = false;
            }
            Boolean bool5 = (Boolean) hashMap.get(Const.KEY_WATERMARK_IS_IPU_FUNCTION_SUPPORTED);
            if (bool5 != null) {
                z5 = bool5.booleanValue();
            } else {
                z5 = false;
            }
            Integer num = (Integer) hashMap.get(Const.KEY_WATERMARK_FIRST_API_LEVEL);
            if (num != null) {
                i = num.intValue();
            } else {
                i = Build.VERSION.SDK_INT;
            }
            this.mPhotoInfo = new PhoneInfo(str, z, z2, z3, z4, z5, i);
        }
    }

    private void parsePrivacyWatermarkParams(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_PRIVACY_INFO, null);
        if (hashMap != null) {
            PrivacyWatermarkStyle privacyWatermarkStyle = PrivacyWatermarkStyle.REGISTER;
            String str = (String) hashMap.get(Const.KEY_WATERMARK_PRIVACY_STYLE);
            if (str != null) {
                privacyWatermarkStyle = PrivacyWatermarkStyle.valueOf(str);
            }
            String str2 = (String) hashMap.get(Const.KEY_WATERMARK_PRIVACY_CONTENT);
            String str3 = "";
            if (str2 == null) {
                str2 = str3;
            }
            String str4 = (String) hashMap.get(Const.KEY_WATERMARK_PRIVACY_CUSTOM_INFO);
            if (str4 != null) {
                str3 = str4;
            }
            this.mPrivacyWatermarkParams = new PrivacyWatermarkParams(privacyWatermarkStyle, str2, str3);
        }
    }

    private void parseRealmeWatermarkInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_REALME_INFO, null);
        if (hashMap != null) {
            String str = (String) hashMap.get(Const.KEY_WATERMARK_FILTER_INFO);
            String str2 = "";
            if (str == null) {
                str = str2;
            }
            WatermarkFilterInfo watermarkFilterInfo = new WatermarkFilterInfo(str);
            Boolean bool = (Boolean) hashMap.get(Const.KEY_WATERMARK_IS_USE_BLACK);
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            String str3 = (String) hashMap.get(Const.KEY_WATERMARK_COLORS);
            if (str3 == null) {
                str3 = str2;
            }
            WatermarkColorInfo watermarkColorInfo = new WatermarkColorInfo(z, str3);
            String str4 = (String) hashMap.get(Const.KEY_WATERMARK_DIRECTOR_FILTER);
            if (str4 == null) {
                str4 = str2;
            }
            String str5 = (String) hashMap.get(Const.KEY_WATERMARK_DIRECTOR_DESCRIPTION);
            if (str5 != null) {
                str2 = str5;
            }
            this.mRealmeWatermarkInfo = new RealmeWatermarkInfo(watermarkFilterInfo, watermarkColorInfo, new WatermarkDirectorFilterInfo(str4, str2));
        }
    }

    private void parseSize(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        this.mPhotoSize = (Size) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_PHOTO_SIZE, null);
    }

    private void parseSpringFestivalParams(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_SPRING_INFO, null);
        if (hashMap != null) {
            SpringFestivalStyle springFestivalStyle = SpringFestivalStyle.GREETING;
            String str = (String) hashMap.get(Const.KEY_WATERMARK_SPRING_STYLE);
            if (str != null) {
                springFestivalStyle = SpringFestivalStyle.valueOf(str);
            }
            SpringFestivalBgColor springFestivalBgColor = SpringFestivalBgColor.RED;
            String str2 = (String) hashMap.get(Const.KEY_WATERMARK_SPRING_BG_COLOR);
            if (str2 != null) {
                springFestivalBgColor = SpringFestivalBgColor.valueOf(str2);
            }
            String str3 = (String) hashMap.get(Const.KEY_WATERMARK_SPRING_CONTENT);
            if (str3 == null) {
                str3 = "";
            }
            this.mSpringFestivalParams = new SpringFestivalParams(springFestivalStyle, springFestivalBgColor, str3);
        }
    }

    private void parseTypeface(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        this.mTypeface = (Typeface) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_TYPE_FACE, null);
    }

    private void parseWatermarkContent(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_CONTENT_INFO, null);
        if (hashMap != null) {
            String str9 = (String) hashMap.get(Const.KEY_WATERMARK_MAKE);
            if (str9 == null) {
                str = "";
            } else {
                str = str9;
            }
            String str10 = (String) hashMap.get(Const.KEY_WATERMARK_DEVICE_NAME);
            if (str10 == null) {
                str10 = Build.MODEL;
            }
            String str11 = (String) hashMap.get(Const.KEY_WATERMARK_LOCATION);
            if (str11 == null) {
                str2 = "";
            } else {
                str2 = str11;
            }
            String str12 = (String) hashMap.get(Const.KEY_WATERMARK_TIME);
            if (str12 == null) {
                str3 = "";
            } else {
                str3 = str12;
            }
            String str13 = (String) hashMap.get(Const.KEY_WATERMARK_FOCAL_LENGTH);
            if (str13 == null) {
                str4 = "";
            } else {
                str4 = str13;
            }
            String str14 = (String) hashMap.get(Const.KEY_WATERMARK_FOCAL_LENGTH_35MM);
            if (str14 == null) {
                str5 = "";
            } else {
                str5 = str14;
            }
            String str15 = (String) hashMap.get("key_aperture");
            if (str15 == null) {
                str6 = "";
            } else {
                str6 = str15;
            }
            String str16 = (String) hashMap.get(Const.KEY_WATERMARK_EXPOSURE_TIME);
            if (str16 == null) {
                str7 = "";
            } else {
                str7 = str16;
            }
            String str17 = (String) hashMap.get(Const.KEY_WATERMARK_ISO_SPEED_RATINGS);
            if (str17 == null) {
                str8 = "";
            } else {
                str8 = str17;
            }
            ShootingInfo shootingInfo = new ShootingInfo(str4, str5, str6, str7, str8);
            double[] dArr = (double[]) hashMap.get(Const.KEY_WATERMARK_LOCATION_ARRAY);
            if (dArr == null) {
                dArr = new double[]{Double.NaN, Double.NaN};
            }
            this.mWatermarkContent = new WatermarkContent(str, str10, str2, str3, shootingInfo, dArr, parseAddressBean(iPluginArgumentsAccessor));
        }
    }

    private void parseWatermarkCustomInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        String str = (String) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_CUSTOM_INFO, "");
        this.mWatermarkCustomInfo = new WatermarkCustomInfo(str);
        if (this.mIsNoCapture || !iyl.a(str)) {
            z = true;
        } else {
            z = false;
        }
        this.mIsNoCapture = z;
    }

    private void parseWatermarkDevice(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_DEVICE_INFO, null);
        if (hashMap != null) {
            Boolean bool = (Boolean) hashMap.get(Const.KEY_WATERMARK_IS_HASSEL_DEVICE);
            int i = 0;
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            String str = (String) hashMap.get(Const.KEY_WATERMARK_DEVICE_NAME);
            if (str == null) {
                str = Build.MODEL;
            }
            Object obj = hashMap.get(Const.KEY_WATERMARK_SUB_WATERMARK_TYPE);
            if (obj != null) {
                i = ((Integer) obj).intValue();
            }
            this.mWatermarkDevice = new WatermarkDevice(z, str, i);
        }
    }

    private void parseWatermarkInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        parseWatermarkDevice(iPluginArgumentsAccessor);
        parseWatermarkParams(iPluginArgumentsAccessor);
        parseWatermarkCustomInfo(iPluginArgumentsAccessor);
        parseSize(iPluginArgumentsAccessor);
        parseWatermarkContent(iPluginArgumentsAccessor);
        parsePrivacyWatermarkParams(iPluginArgumentsAccessor);
        parseRealmeWatermarkInfo(iPluginArgumentsAccessor);
        parseSpringFestivalParams(iPluginArgumentsAccessor);
        parseTypeface(iPluginArgumentsAccessor);
        parseAiMasterWatermarkInfo(iPluginArgumentsAccessor);
        WatermarkInfo watermarkInfo = new WatermarkInfo();
        this.mWatermarkInfo = watermarkInfo;
        watermarkInfo.setDevice(this.mWatermarkDevice);
        this.mWatermarkInfo.setParams(this.mWatermarkParams);
        this.mWatermarkInfo.setCustomInfo(this.mWatermarkCustomInfo);
        this.mWatermarkInfo.setPhotoSize(this.mPhotoSize);
        this.mWatermarkInfo.setContent(this.mWatermarkContent);
        this.mWatermarkInfo.setPrivacyWatermarkParams(this.mPrivacyWatermarkParams);
        this.mWatermarkInfo.setRealmeWatermarkInfo(this.mRealmeWatermarkInfo);
        this.mWatermarkInfo.setSpringFestivalParams(this.mSpringFestivalParams);
        this.mWatermarkInfo.setWatermarkTextTypeface(this.mTypeface);
        this.mWatermarkInfo.setAiMasterWatermarkInfo(this.mAiWatermarkMasterParams);
        this.mWatermarkInfo.setHasScaleRectAndCapture((Boolean) iPluginArgumentsAccessor.getArg(Const.KEY_HAS_SCALE_RECT_AND_CAPTURE, Boolean.TRUE));
    }

    private void parseWatermarkParams(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        double d;
        HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_PARAMS_INFO, null);
        if (hashMap != null) {
            WatermarkPattern watermarkPattern = WatermarkPattern.PATTERN_NORMAL;
            String str = (String) hashMap.get(Const.KEY_WATERMARK_PATTERN);
            if (str != null) {
                watermarkPattern = WatermarkPattern.valueOf(str);
            }
            Boolean bool = (Boolean) hashMap.get(Const.KEY_WATERMARK_IS_SHOW_DEVICE);
            boolean z6 = false;
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            boolean z7 = true;
            if (this.mIsNoCapture || z) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.mIsNoCapture = z2;
            Boolean bool2 = (Boolean) hashMap.get(Const.KEY_WATERMARK_IS_SHOW_LOCATION);
            if (bool2 != null) {
                z3 = bool2.booleanValue();
            } else {
                z3 = false;
            }
            if (this.mIsNoCapture || z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.mIsNoCapture = z4;
            Boolean bool3 = (Boolean) hashMap.get(Const.KEY_WATERMARK_IS_SHOW_TIME);
            if (bool3 != null) {
                z5 = bool3.booleanValue();
            } else {
                z5 = false;
            }
            if (!this.mIsNoCapture && !z5) {
                z7 = false;
            }
            this.mIsNoCapture = z7;
            WatermarkTextSize watermarkTextSize = WatermarkTextSize.SMALL;
            String str2 = (String) hashMap.get(Const.KEY_WATERMARK_TEXT_SIZE);
            if (str2 != null) {
                watermarkTextSize = WatermarkTextSize.valueOf(str2);
            }
            WatermarkPosition watermarkPosition = WatermarkPosition.BOTTOM;
            String str3 = (String) hashMap.get(Const.KEY_WATERMARK_POSITION);
            if (str3 != null) {
                watermarkPosition = WatermarkPosition.valueOf(str3);
            }
            RectF rectF = (RectF) hashMap.get(Const.KEY_WATERMARK_DISPLAY_RECT);
            if (rectF == null) {
                rectF = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
            }
            Integer num = (Integer) hashMap.get(Const.KEY_WATERMARK_ROTATION);
            if (num != null) {
                i = num.intValue();
            } else {
                i = 0;
            }
            this.mRotation = i;
            Double d2 = (Double) hashMap.get(Const.KEY_WATERMARK_LATITUDE);
            double d3 = 0.0d;
            if (d2 != null) {
                d = d2.doubleValue();
            } else {
                d = 0.0d;
            }
            Double d4 = (Double) hashMap.get(Const.KEY_WATERMARK_LONGITUDE);
            if (d4 != null) {
                d3 = d4.doubleValue();
            }
            Boolean bool4 = (Boolean) hashMap.get(Const.KEY_WATERMARK_IS_GRAY_IMAGE);
            if (bool4 != null) {
                z6 = bool4.booleanValue();
            }
            WatermarkParams watermarkParams = new WatermarkParams();
            this.mWatermarkParams = watermarkParams;
            watermarkParams.setPattern(watermarkPattern);
            this.mWatermarkParams.setShowDevice(Boolean.valueOf(z));
            this.mWatermarkParams.setShowLocation(z3);
            this.mWatermarkParams.setShowTime(z5);
            this.mWatermarkParams.setIsGrayImage(z6);
            this.mWatermarkParams.setTextSize(watermarkTextSize);
            this.mWatermarkParams.setPosition(watermarkPosition);
            this.mWatermarkParams.setDisplayRect(rectF);
            this.mWatermarkParams.setRotation(this.mRotation);
            this.mWatermarkParams.setLatitude(d);
            this.mWatermarkParams.setLongitude(d3);
        }
    }

    private void reallocate(int i, int i2, Bitmap.Config config) {
        int i3;
        if (config == Bitmap.Config.ALPHA_8) {
            i3 = 1;
        } else {
            i3 = 4;
        }
        int i4 = i * i2 * i3;
        if (this.mBufferSize != i4) {
            ByteBuffer byteBuffer = this.mBuffer;
            if (byteBuffer != null) {
                byteBuffer.clear();
            }
            this.mBuffer = ByteBuffer.allocate(i4);
            this.mBufferSize = i4;
        }
    }

    private void setHdrInfoToPipeline(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (((HashMap) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_HDR_INFO, null)) != null) {
            String checkDynamicRangeScheme = WatermarkUtil.checkDynamicRangeScheme(iPluginArgumentsAccessor);
            HashMap hashMap = new HashMap();
            if (checkDynamicRangeScheme.equals(IPluginMetaDelegate.HdrScheme.SCHEME_LOCAL_HDR)) {
                hashMap.put(Constants.GLOBAL_KEY_HDR_TYPE, IPluginMetaDelegate.HdrScheme.SCHEME_LOCAL_HDR);
                hashMap.put(Constants.GLOBAL_KEY_LOCAL_HDR_INFO_KEY_BYTE_ARRAY, this.mLocalHdrInfo.mByteArray);
            }
            if (checkDynamicRangeScheme.equals(IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR)) {
                hashMap.put(Constants.GLOBAL_KEY_HDR_TYPE, IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR);
                hashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_RATIO_MIN, this.mUltraHdrInfo.mRatioMin);
                hashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_RATIO_MAX, this.mUltraHdrInfo.mRatioMax);
                hashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_GAMMA, this.mUltraHdrInfo.mGamma);
                hashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_EPSILON_SDR, this.mUltraHdrInfo.mEpsilonSdr);
                hashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_EPSILON_HDR, this.mUltraHdrInfo.mEpsilonHdr);
                hashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_DSP_RATIO_SDR, Float.valueOf(this.mUltraHdrInfo.mDisplayRatioSdr));
                hashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_DSP_RATIO_HDR, Float.valueOf(this.mUltraHdrInfo.mDisplayRatioHdr));
                hashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_SCALE, Float.valueOf(this.mUltraHdrInfo.mScale));
                hashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_BASE_IMAGE_TYPE, Integer.valueOf(this.mUltraHdrInfo.mBaseImageType));
                hashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_TYPE, Integer.valueOf(this.mUltraHdrInfo.mType));
            }
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_HDR_INFO, hashMap);
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        this.mHasCanceled = true;
        WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean checkIsInputHDR;
        SourceInfo checkAndGetSourceFromPipeline;
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (WatermarkUtil.checkCommandError(str, iPluginArgumentsAccessor) || (checkAndGetSourceFromPipeline = WatermarkUtil.checkAndGetSourceFromPipeline(iPluginArgumentsAccessor, (checkIsInputHDR = WatermarkUtil.checkIsInputHDR(iPluginArgumentsAccessor)))) == null) {
            return false;
        }
        parseWatermarkInfo(iPluginArgumentsAccessor);
        parseHdrInfo(iPluginArgumentsAccessor);
        adjustWatermarkInfo(checkAndGetSourceFromPipeline, str);
        if (this.mWatermarkInfo != null && this.mGalleryEditor != null) {
            return doWatermark(iPluginArgumentsAccessor, str, checkAndGetSourceFromPipeline, checkIsInputHDR);
        }
        WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1002);
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        return this.mContext.getMeta().getName();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[getInputInfo] fail: accessor is null", null);
            return false;
        }
        boolean argFromPipelineDuringGetInputInfo = WatermarkUtil.getArgFromPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetInputInfo) {
            WatermarkUtil.setArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor, WatermarkUtil.checkIsInputHDR(iPluginArgumentsAccessor));
        }
        return argFromPipelineDuringGetInputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean argFromPipelineDuringGetOutputInfo = WatermarkUtil.getArgFromPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        if (!argFromPipelineDuringGetOutputInfo) {
            return argFromPipelineDuringGetOutputInfo;
        }
        boolean checkIsInputHDR = WatermarkUtil.checkIsInputHDR(iPluginArgumentsAccessor);
        Size calcPrimaryBitmapSize = WatermarkUtil.calcPrimaryBitmapSize(this.mContext.getContext(), iPluginArgumentsAccessor);
        if (calcPrimaryBitmapSize == null) {
            WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1002);
            return false;
        }
        boolean isIPUWatermark = WatermarkUtil.isIPUWatermark(iPluginArgumentsAccessor, this.mIsIPUSupportedTraditionWatermark, this.mIsIPUSupportAiMasterWatermark, this.mIsIPUFunctionSupported, this.mPhotoInfo);
        Size size = null;
        WatermarkPattern watermarkPattern = WatermarkPattern.PATTERN_NORMAL;
        String str = (String) ((HashMap) iPluginArgumentsAccessor.getArg(Const.KEY_WATERMARK_PARAMS_INFO, null)).get(Const.KEY_WATERMARK_PATTERN);
        if (str != null) {
            watermarkPattern = WatermarkPattern.valueOf(str);
        }
        if (isIPUWatermark && watermarkPattern != WatermarkPattern.PATTERN_AI_MASTER) {
            cj0.c(TAG, "[getOutputInfo]: cmd is watermark add and is ipu api");
            calcPrimaryBitmapSize = new Size(WatermarkUtil.getAlignedStrideUpTo4(calcPrimaryBitmapSize.getWidth()), WatermarkUtil.getAlignedStrideUpTo4(calcPrimaryBitmapSize.getHeight()));
        }
        if (!checkIsInputHDR || (size = WatermarkUtil.calcGainBitmapSize(this.mContext.getContext(), iPluginArgumentsAccessor, calcPrimaryBitmapSize)) != null) {
            return WatermarkUtil.setArgToPipelineDuringGetOutputInfo(iPluginArgumentsAccessor, checkIsInputHDR, calcPrimaryBitmapSize, size);
        }
        WatermarkUtil.setResultInfo(iPluginArgumentsAccessor, 1002);
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!this.mHasInitialized) {
            if (iPluginArgumentsAccessor == null) {
                cj0.f(TAG, "[initialize] fail: accessor is null", null);
                return false;
            }
            parsePhotoInfo(iPluginArgumentsAccessor);
            if (this.mPhotoInfo == null) {
                cj0.f(TAG, "[initialize] fail: photoInfo is null", null);
                return false;
            }
            this.mIsIPUSupportedTraditionWatermark = IPUClient.b(this.mContext.getContext(), IPUClient.IPUFeature.WATERMARK);
            this.mIsIPUSupportAiMasterWatermark = WatermarkUtil.isSupportAiMasterWatermark(this.mContext.getContext());
            this.mIPUAiMasterWatermarkEditor = new IPUAiMasterWatermarkEditor(this.mContext.getContext(), this.mPhotoInfo);
            this.mIsIPUFunctionSupported = this.mPhotoInfo.isIPUFunctionSupported();
            if (this.mIsIPUSupportedTraditionWatermark) {
                this.mIsIPUHDRSupported = ((kyn) IPUClient.a(this.mContext.getContext(), kyn.class)).e();
            }
            String str = TAG;
            cj0.c(str, "[initialize] mIsIPUSupportedTraditionWatermark[" + this.mIsIPUSupportedTraditionWatermark + "], mIsIPUFunctionSupported[" + this.mIsIPUFunctionSupported + "], mIsIPUSupportAiMasterWatermark[" + this.mIsIPUSupportAiMasterWatermark + "], mIsIPUHDRSupported[" + this.mIsIPUHDRSupported + "]");
            if (this.mIsIPUSupportedTraditionWatermark && this.mIsIPUFunctionSupported) {
                this.mIPUEditor = new IPUWatermarkEditor(this.mContext.getContext(), this.mPhotoInfo);
            }
            this.mGalleryEditor = new GalleryWatermarkEditor(this.mContext.getContext(), this.mPhotoInfo);
            this.mHasInitialized = true;
        }
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onBindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return super.onBindGL(iPluginArgumentsAccessor);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onUnbindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return super.onUnbindGL(iPluginArgumentsAccessor);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
        ByteBuffer byteBuffer = this.mBuffer;
        if (byteBuffer != null) {
            byteBuffer.clear();
            this.mBuffer = null;
        }
    }
}
