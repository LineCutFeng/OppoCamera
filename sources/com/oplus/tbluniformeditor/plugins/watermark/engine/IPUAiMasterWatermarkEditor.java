package com.oplus.tbluniformeditor.plugins.watermark.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.eja;
import com.oplus.aiunit.vision.iyn;
import com.oplus.aiunit.vision.kyn;
import com.oplus.aiunit.vision.lyn;
import com.oplus.aiunit.vision.yge;
import com.oplus.ocs.camera.ipuapi.IPUClient;
import com.oplus.ocs.camera.ipuapi.process.watermark.result.WatermarkProcessResult;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.data.AiWatermarkMasterParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.PhoneInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkCode;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkContent;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkEditResult;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkPattern;
import com.oplus.tbluniformeditor.plugins.watermark.utils.WatermarkUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class IPUAiMasterWatermarkEditor extends BaseIPUWatermarkEditor {
    private static final float ADD_GAIN_MAP_FIXED_RGB_COLOR = (float) (Math.log(2.0d) / Math.log(5.0d));
    public static final int AI_MASTER_STYLE_TYPE_HASSEL_FRAME = 0;
    public static final int AI_MASTER_STYLE_TYPE_HASSEL_TEXT = 1;
    public static final int AI_MASTER_STYLE_TYPE_INVALID = -1;
    public static final int AI_MASTER_STYLE_TYPE_PERSONALIZE_FRAME = 2;
    public static final int AI_MASTER_STYLE_TYPE_RESTRICT = 4;
    public static final int AI_MASTER_STYLE_TYPE_TEXT = 3;
    public static final int FINAL_PIC_BOTTOM_MARGIN_INDEX = 3;
    public static final int FINAL_PIC_HEIGHT_INDEX = 5;
    public static final int FINAL_PIC_LEFT_MARGIN_INDEX = 0;
    public static final int FINAL_PIC_PARAMS_NUM = 6;
    public static final int FINAL_PIC_RIGHT_MARGIN_INDEX = 2;
    public static final int FINAL_PIC_TOP_MARGIN_INDEX = 1;
    public static final int FINAL_PIC_WIDTH_INDEX = 4;
    public static final String HASSEL_STYLE_PREFIX = "hassel_style";
    public static final String HASSEL_TEXT_STYLE_PREFIX = "hassel_text_style";
    private static final String JSON_BASE_IMAGE_SIZE = "baseImageSize";
    private static final String JSON_BITMAPS = "bitmaps";
    private static final String JSON_BITMAP_DIRECTION = "direction";
    private static final String JSON_BOTTOM_MARGIN = "bottomMargin";
    private static final String JSON_LEFT_MARGIN = "leftMargin";
    private static final String JSON_RIGHT_MARGIN = "rightMargin";
    private static final String JSON_SIZE = "size";
    private static final String JSON_TOP_MARGIN = "topMargin";
    public static final String PERSONALIZE_STYLE_PREFIX = "personalize_style";
    public static final String RESTRICT_STYLE_PREFIX = "restrict_style";
    public static final String TEXT_STYLE_PREFIX = "text_style";
    private static final int WATERMARK_DIRECTION_BOTTOM = 3;
    private static final int WATERMARK_DIRECTION_LEFT = 0;
    private static final int WATERMARK_DIRECTION_OVERLAY = 4;
    private static final int WATERMARK_DIRECTION_RIGHT = 2;
    private static final int WATERMARK_DIRECTION_TOP = 1;

    public IPUAiMasterWatermarkEditor(@NonNull Context context, @NonNull PhoneInfo phoneInfo) {
        super(context, phoneInfo);
    }

    private Pair<Bitmap, Pair<RectF, RectF>> captureWatermarkRegionAiMaster(WatermarkInfo watermarkInfo, Bitmap bitmap, WatermarkProcessResult watermarkProcessResult) {
        JSONObject jSONObject = watermarkInfo.getAiMasterWatermarkInfo().getmStyleJsonObject();
        if (isOnlyOverlayWatermark(jSONObject)) {
            Pair<RectF, Bitmap> captureOverlayWatermarkTransBitmapAndRect = captureOverlayWatermarkTransBitmapAndRect(bitmap, watermarkProcessResult);
            return new Pair<>(captureOverlayWatermarkTransBitmapAndRect.second, new Pair(captureOverlayWatermarkTransBitmapAndRect.first, null));
        } else if (isOnlyFrameWatermark(jSONObject)) {
            return new Pair<>(null, new Pair(null, captureSrcPictureDisplayRect(watermarkProcessResult)));
        } else {
            if (!isFrameAndOverlayWatermark(jSONObject)) {
                return new Pair<>(null, null);
            }
            Pair<RectF, Bitmap> captureOverlayWatermarkTransBitmapAndRect2 = captureOverlayWatermarkTransBitmapAndRect(bitmap, watermarkProcessResult);
            return new Pair<>(captureOverlayWatermarkTransBitmapAndRect2.second, new Pair(captureOverlayWatermarkTransBitmapAndRect2.first, captureSrcPictureDisplayRect(watermarkProcessResult)));
        }
    }

    public static int getStyleType(String str) {
        if (str.startsWith(HASSEL_STYLE_PREFIX)) {
            return 0;
        }
        if (str.startsWith(HASSEL_TEXT_STYLE_PREFIX)) {
            return 1;
        }
        if (str.startsWith(PERSONALIZE_STYLE_PREFIX)) {
            return 2;
        }
        if (str.startsWith(TEXT_STYLE_PREFIX)) {
            return 3;
        }
        if (str.startsWith(RESTRICT_STYLE_PREFIX)) {
            return 4;
        }
        return -1;
    }

    public static int[] getWatermarkFinalPictureParams(Context context, JSONObject jSONObject, Size size, int i) {
        int[] g;
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = (JSONObject) jSONObject.get("size");
            double parseDouble = Double.parseDouble(jSONObject.get("baseImageSize").toString());
            double parseDouble2 = Double.parseDouble(jSONObject2.get("leftMargin").toString());
            double parseDouble3 = Double.parseDouble(jSONObject2.get("topMargin").toString());
            double parseDouble4 = Double.parseDouble(jSONObject2.get("rightMargin").toString());
            double parseDouble5 = Double.parseDouble(jSONObject2.get("bottomMargin").toString());
            Rect rect = new Rect();
            if (i == 90) {
                rect.left = (int) parseDouble5;
                rect.top = (int) parseDouble2;
                rect.right = (int) parseDouble3;
                rect.bottom = (int) parseDouble4;
            } else if (i == 180) {
                rect.left = (int) parseDouble4;
                rect.top = (int) parseDouble5;
                rect.right = (int) parseDouble2;
                rect.bottom = (int) parseDouble3;
            } else if (i != 270) {
                rect.left = (int) parseDouble2;
                rect.top = (int) parseDouble3;
                rect.right = (int) parseDouble4;
                rect.bottom = (int) parseDouble5;
            } else {
                rect.left = (int) parseDouble3;
                rect.top = (int) parseDouble4;
                rect.right = (int) parseDouble5;
                rect.bottom = (int) parseDouble2;
            }
            kyn kyn = (kyn) IPUClient.a(context, lyn.class);
            g = kyn.g(size, (int) parseDouble, rect.left, rect.top, rect.right, rect.bottom);
        } catch (Exception e) {
            yge.b(e, new StringBuilder("getWatermarkFinalPictureParams exception:"), BaseIPUWatermarkEditor.TAG, null);
        }
        if (g.length == 6) {
            return g;
        }
        cj0.f(BaseIPUWatermarkEditor.TAG, "getWatermarkFinalPictureParams invalid finalPictureParams", null);
        return null;
    }

    public static boolean isFrameAndOverlayWatermark(JSONObject jSONObject) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(JSON_BITMAPS);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(Integer.valueOf(((JSONObject) jSONArray.get(i)).getInt("direction")));
            }
            if (arrayList.contains(4)) {
                if (Collections.frequency(arrayList, 4) != arrayList.size()) {
                    return true;
                }
            }
        } catch (JSONException e) {
            cj0.f(BaseIPUWatermarkEditor.TAG, "isOverlayWatermark failed:", e);
        }
        return false;
    }

    public static boolean isOnlyFrameWatermark(JSONObject jSONObject) {
        ArrayList arrayList;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(JSON_BITMAPS);
            arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(Integer.valueOf(((JSONObject) jSONArray.get(i)).getInt("direction")));
            }
        } catch (JSONException e) {
            cj0.f(BaseIPUWatermarkEditor.TAG, "isOverlayWatermark failed:", e);
        }
        if (!arrayList.contains(4)) {
            return true;
        }
        return false;
    }

    public static boolean isOnlyOverlayWatermark(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject == null) {
            return false;
        }
        try {
            jSONArray = jSONObject.getJSONArray(JSON_BITMAPS);
        } catch (JSONException e) {
            cj0.f(BaseIPUWatermarkEditor.TAG, "isOverlayWatermark failed:", e);
        }
        if (jSONArray.length() == 0) {
            cj0.f(BaseIPUWatermarkEditor.TAG, "isOverlayWatermark no watermark bitmaps", null);
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(Integer.valueOf(((JSONObject) jSONArray.get(i)).getInt("direction")));
        }
        if (Collections.frequency(arrayList, 4) == arrayList.size()) {
            return true;
        }
        return false;
    }

    private WatermarkEditResult removeFrameWatermark(@NonNull Bitmap bitmap, @NonNull WatermarkInfo watermarkInfo) {
        WatermarkEditResult watermarkEditResult = new WatermarkEditResult(false, WatermarkCode.REMOVE_WATERMARK, null, null, bitmap, null);
        if (bitmap.isRecycled()) {
            cj0.f(BaseIPUWatermarkEditor.TAG, "[removeFrameWatermark] error", null);
            watermarkEditResult.setErrorMsg("[removeFrameWatermark] srcBitmap is recycled");
            return watermarkEditResult;
        }
        WatermarkParams params = watermarkInfo.getParams();
        if (params != null) {
            RectF imageDisplayRect = watermarkInfo.getAiMasterWatermarkInfo().getImageDisplayRect();
            if (imageDisplayRect != null) {
                Bitmap createBitmapSafe = WatermarkUtil.createBitmapSafe(bitmap, (int) imageDisplayRect.left, (int) imageDisplayRect.top, (int) imageDisplayRect.width(), (int) imageDisplayRect.height());
                if (createBitmapSafe != bitmap) {
                    watermarkEditResult.setSuccess(true);
                    watermarkEditResult.setBitmap(createBitmapSafe);
                } else {
                    watermarkEditResult.setErrorMsg("[removeFrameWatermark] unknown rotation: " + params.getRotation());
                }
            }
            return watermarkEditResult;
        }
        watermarkEditResult.setErrorMsg("[removeFrameWatermark] params is null or displayRect is empty");
        return watermarkEditResult;
    }

    private WatermarkEditResult removeOverlayWatermark(@NonNull Bitmap bitmap, @NonNull WatermarkInfo watermarkInfo, @Nullable Bitmap bitmap2) {
        RectF rectF;
        WatermarkEditResult watermarkEditResult = new WatermarkEditResult(false, WatermarkCode.REMOVE_WATERMARK, null, null, null, null);
        Bitmap d = BitmapUtil.d(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        if (bitmap.getColorSpace() != null) {
            BitmapUtil.h(d, bitmap.getColorSpace(), "create new bitmap");
        }
        Canvas canvas = new Canvas(d);
        canvas.save();
        RectF rectF2 = new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), (float) bitmap.getHeight());
        AiWatermarkMasterParams aiMasterWatermarkInfo = watermarkInfo.getAiMasterWatermarkInfo();
        if (aiMasterWatermarkInfo != null) {
            rectF = aiMasterWatermarkInfo.getOverlayDisplayRect();
        } else {
            rectF = null;
        }
        if (bitmap2 == null || rectF == null) {
            cj0.f(BaseIPUWatermarkEditor.TAG, "[removeOverlayWatermark] data is null", null);
            canvas.restore();
            watermarkEditResult.setErrorMsg("[removeOverlayWatermark] data is null");
        } else if (bitmap.isRecycled() || bitmap2.isRecycled()) {
            String str = "[removeOverlayWatermark] srcBitmap isRecycled:" + bitmap.isRecycled() + ",captureBitmap isRecycled:" + bitmap2.isRecycled();
            cj0.f(BaseIPUWatermarkEditor.TAG, str, null);
            canvas.restore();
            watermarkEditResult.setErrorMsg(str);
        } else {
            canvas.drawBitmap(bitmap, (Rect) null, rectF2, (Paint) null);
            canvas.drawBitmap(bitmap2, (Rect) null, rectF, (Paint) null);
            canvas.restore();
            watermarkEditResult.setSuccess(true);
            watermarkEditResult.setDisplayRectF(rectF);
            watermarkEditResult.setBitmap(d);
        }
        return watermarkEditResult;
    }

    public Bitmap addOverlayWatermark(Bitmap bitmap, RectF rectF, Bitmap bitmap2, float f, float f2) {
        String str = BaseIPUWatermarkEditor.TAG;
        cj0.c(str, "addOverlayWatermark...");
        Bitmap d = BitmapUtil.d(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        if (bitmap.getColorSpace() != null) {
            BitmapUtil.h(d, bitmap.getColorSpace(), "create new bitmap");
        }
        Canvas canvas = new Canvas(d);
        RectF rectF2 = new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), (float) bitmap.getHeight());
        if (bitmap2 == null || rectF == null) {
            cj0.f(str, "[addOverlayWatermark] data is null", null);
        } else {
            RectF rectF3 = new RectF(rectF.left * f, rectF.top * f2, f * rectF.right, f2 * rectF.bottom);
            cj0.c(str, "newRect = " + rectF3);
            canvas.drawBitmap(bitmap, (Rect) null, rectF2, (Paint) null);
            canvas.drawBitmap(bitmap2, (Rect) null, rectF3, (Paint) null);
        }
        return d;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseIPUWatermarkEditor
    public eja<?, ?, ?> createWatermarkClient() {
        return IPUClient.a(this.mContext, lyn.class);
    }

    public Bitmap getOverlayForGainMap(Bitmap bitmap) {
        cj0.c(BaseIPUWatermarkEditor.TAG, "getOverlayForGainMap...");
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(createBitmap);
        float f = ADD_GAIN_MAP_FIXED_RGB_COLOR;
        canvas.drawColor(Color.rgb(f, f, f));
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseIPUWatermarkEditor
    public iyn getWatermarkProcessParameter(WatermarkInfo watermarkInfo, Bitmap bitmap) {
        String str;
        String str2;
        WatermarkContent content = watermarkInfo.getContent();
        if (content != null) {
            str = getPhotoDevice(content, watermarkInfo.hasNormalWatermark());
        } else {
            str = "";
        }
        iyn.c userConfig = getUserConfig(watermarkInfo);
        iyn.b captureInfo = getCaptureInfo(watermarkInfo);
        WatermarkPattern pattern = watermarkInfo.getParams().getPattern();
        AiWatermarkMasterParams aiMasterWatermarkInfo = watermarkInfo.getAiMasterWatermarkInfo();
        if (watermarkInfo.getRealmeWatermarkInfo() == null || watermarkInfo.getRealmeWatermarkInfo().getDirectorFilterInfo() == null) {
            str2 = "";
        } else {
            str2 = watermarkInfo.getRealmeWatermarkInfo().getDirectorFilterInfo().getDirectorFilter();
        }
        if (Objects.equals(str2, "")) {
            str2 = this.mContext.getString(R.string.tol_filter_type);
        }
        if (aiMasterWatermarkInfo == null || pattern != WatermarkPattern.PATTERN_AI_MASTER) {
            return null;
        }
        String pluginName = aiMasterWatermarkInfo.getPluginName();
        JSONObject jSONObject = aiMasterWatermarkInfo.getmStyleJsonObject();
        iyn iyn = new iyn();
        iyn.m = 9;
        iyn.k = pluginName;
        iyn.l = jSONObject;
        iyn.q = str;
        iyn.p = userConfig;
        iyn.o = captureInfo;
        iyn.r = str2;
        iyn.y = bitmap;
        return iyn;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseIPUWatermarkEditor
    public WatermarkEditResult postProcessIpuAddWatermarkResult(WatermarkInfo watermarkInfo, Bitmap bitmap, WatermarkProcessResult watermarkProcessResult, int i) {
        RectF rectF;
        RectF rectF2;
        Pair<Bitmap, Pair<RectF, RectF>> captureWatermarkRegionAiMaster = captureWatermarkRegionAiMaster(watermarkInfo, bitmap, watermarkProcessResult);
        Bitmap bitmap2 = captureWatermarkRegionAiMaster.first;
        Pair<RectF, RectF> pair = captureWatermarkRegionAiMaster.second;
        if (pair != null) {
            rectF = pair.second;
            rectF2 = pair.first;
        } else {
            rectF2 = null;
            rectF = null;
        }
        return new WatermarkEditResult(true, null, null, rectF2, BitmapUtil.g(watermarkProcessResult.getResultBitmap(), i, true), BitmapUtil.g(bitmap2, i, true), rectF);
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.BaseIPUWatermarkEditor, com.oplus.tbluniformeditor.plugins.watermark.engine.IGraphicWatermarkEditor
    @NonNull
    public WatermarkEditResult removeWatermark(@NonNull Bitmap bitmap, @NonNull WatermarkInfo watermarkInfo, @Nullable Bitmap bitmap2) {
        JSONObject jSONObject = watermarkInfo.getAiMasterWatermarkInfo().getmStyleJsonObject();
        if (isOnlyOverlayWatermark(jSONObject)) {
            return removeOverlayWatermark(bitmap, watermarkInfo, bitmap2);
        }
        if (isOnlyFrameWatermark(jSONObject)) {
            return removeFrameWatermark(bitmap, watermarkInfo);
        }
        if (!isFrameAndOverlayWatermark(jSONObject)) {
            return new WatermarkEditResult(false, WatermarkCode.REMOVE_WATERMARK, null, null, bitmap, null);
        }
        removeOverlayWatermark(bitmap, watermarkInfo, bitmap2);
        return removeFrameWatermark(bitmap, watermarkInfo);
    }
}
