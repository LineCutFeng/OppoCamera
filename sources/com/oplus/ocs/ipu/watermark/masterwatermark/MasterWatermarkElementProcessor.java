package com.oplus.ocs.ipu.watermark.masterwatermark;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RectShape;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.abc;
import com.oplus.aiunit.vision.bbc;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e4d;
import com.oplus.aiunit.vision.eab;
import com.oplus.aiunit.vision.fbc;
import com.oplus.aiunit.vision.gj4;
import com.oplus.aiunit.vision.ibc;
import com.oplus.aiunit.vision.kbc;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.m0c;
import com.oplus.aiunit.vision.o58;
import com.oplus.aiunit.vision.pbc;
import com.oplus.aiunit.vision.qbc;
import com.oplus.aiunit.vision.rec;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.sam;
import com.oplus.aiunit.vision.sbc;
import com.oplus.aiunit.vision.tam;
import com.oplus.aiunit.vision.v0o;
import com.oplus.aiunit.vision.ydo;
import com.oplus.aiunit.vision.zac;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.ocs.ipu.watermark.beans.WatermarkShotInfo;
import com.oplus.ocs.ipu.watermark.beans.WatermarkYuvInfo;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkElementProcessor;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.ocs.ipu.watermark.masterwatermark.aimasterwatermark.AiWatermarkElementExtInfo;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.ArrayList;
import java.util.function.Function;
import java.util.function.Supplier;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class MasterWatermarkElementProcessor {
    private static final int DEFAULT_FONT_WEIGHT;
    private static final String SPACE_EMPTY;
    private static final String TAG;
    private static final Object mLock = new Object();
    private static final int[][] COLOR_BLOCK_ARR = {new int[]{1, 1, 1, 3, 3, 4}, new int[]{1, 0, 1, 2, 2, 4}, new int[]{0, 0, 2, 2, 4, 4}};
    private static Bitmap sLogoBitmap = null;
    private static String sLastProcessStyleId = null;
    private static String sLastBitmapResName = null;

    public static int dp2Pixel(WatermarkYuvInfo watermarkYuvInfo, double d, int i) {
        return dp2Pixel(watermarkYuvInfo.mPictureSize, d, i);
    }

    public static int dp2PixelByMax(Size size, double d, int i) {
        int max = (int) ((d * ((double) Math.max(size.getWidth(), size.getHeight()))) / ((double) i));
        if (max % 2 != 0) {
            return max + 1;
        }
        return max;
    }

    public static int dp2PixelByReal(WatermarkYuvInfo watermarkYuvInfo, double d, int i) {
        return dp2PixelByReal(watermarkYuvInfo.mPictureSize, d, i);
    }

    private static String getShotInfoText(String str, boolean z, WatermarkShotInfo watermarkShotInfo) {
        float f;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -2008311157:
                if (str.equals(MasterWatermarkJsonReader.TextSourceChild.SHUTTER_TITLE)) {
                    c = 0;
                    break;
                }
                break;
            case -1837929019:
                if (str.equals(MasterWatermarkJsonReader.TextSourceChild.S_TITLE)) {
                    c = 1;
                    break;
                }
                break;
            case -1836327714:
                if (str.equals(MasterWatermarkJsonReader.TextSourceChild.S_VALUE)) {
                    c = 2;
                    break;
                }
                break;
            case -921796187:
                if (str.equals(MasterWatermarkJsonReader.TextSourceChild.LOWER_CASE_S_TITLE)) {
                    c = 3;
                    break;
                }
                break;
            case -42617550:
                if (str.equals(MasterWatermarkJsonReader.TextSourceChild.FL_TITLE)) {
                    c = 4;
                    break;
                }
                break;
            case 1367018739:
                if (str.equals("ISOTitle")) {
                    c = 5;
                    break;
                }
                break;
            case 1368620044:
                if (str.equals("ISOValue")) {
                    c = 6;
                    break;
                }
                break;
            case 1552466056:
                if (str.equals(MasterWatermarkJsonReader.TextSourceChild.APERTURE_TITLE)) {
                    c = 7;
                    break;
                }
                break;
            case 1554067361:
                if (str.equals("ApertureValue")) {
                    c = '\b';
                    break;
                }
                break;
            case 1903570072:
                if (str.equals(MasterWatermarkJsonReader.TextSourceChild.MM_TITLE)) {
                    c = '\t';
                    break;
                }
                break;
            case 1905171377:
                if (str.equals(MasterWatermarkJsonReader.TextSourceChild.MM_VALUE)) {
                    c = '\n';
                    break;
                }
                break;
            case 2084859314:
                if (str.equals(MasterWatermarkJsonReader.TextSourceChild.F_TITLE)) {
                    c = 11;
                    break;
                }
                break;
            case 2086460619:
                if (str.equals(MasterWatermarkJsonReader.TextSourceChild.F_VALUE)) {
                    c = '\f';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "Shutter";
            case 1:
                return ExifInterface.LATITUDE_SOUTH;
            case 2:
                String exposureTime = watermarkShotInfo.getExposureTime();
                if (exposureTime != null) {
                    f = Float.parseFloat(exposureTime);
                } else {
                    f = 0.0f;
                }
                return WatermarkShotInfo.shutterConvert(f);
            case 3:
                return "s";
            case 4:
                return "FL";
            case 5:
                return ExifInterface.TAG_RW2_ISO;
            case 6:
                return watermarkShotInfo.getIso();
            case 7:
                return "Aperture";
            case '\b':
                return "f/" + WatermarkShotInfo.apertureConvert(watermarkShotInfo.getLensAperture(), z);
            case '\t':
                return "mm";
            case '\n':
                return watermarkShotInfo.getFocalLength35mm();
            case 11:
                return Const.IPU_FILTER_RANG_TYPE_DEFAULT;
            case '\f':
                return watermarkShotInfo.getLensApertureText(z);
            default:
                return "";
        }
    }

    public static float getWatermarkScale(Context context, WatermarkYuvInfo watermarkYuvInfo, int i) {
        int i2;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        if (!watermarkYuvInfo.isHasselbladXpanType()) {
            i2 = Math.min(watermarkYuvInfo.mPictureSize.getWidth(), watermarkYuvInfo.mPictureSize.getHeight());
        } else {
            i2 = Math.min(watermarkYuvInfo.mXpanCropSize.getWidth(), watermarkYuvInfo.mXpanCropSize.getHeight());
        }
        if (i != 0) {
            return (((float) i2) * 1.0f) / (((float) i) * displayMetrics.density);
        }
        return 0.0f;
    }

    public static /* synthetic */ String lambda$needXpanData$19() {
        return "needXpanData, gallery need";
    }

    public static /* synthetic */ String lambda$needXpanData$20() {
        return "needXpanData, camera need";
    }

    public static /* synthetic */ String lambda$processElement$0() {
        return "processElement, invisible";
    }

    public static /* synthetic */ String lambda$processImage$1(boolean z, Size size, boolean z2) {
        return "processImage, isXpanImage: " + z + ", pictureSize: " + size + ", isGallery: " + z2;
    }

    public static /* synthetic */ String lambda$processImage$2(double d, double d2, Float f) {
        return "processImage return! maxScale: " + d + ", minScale: " + d2 + ", xpanScale: " + f;
    }

    public static /* synthetic */ String lambda$processImage$4() {
        return "processImage return! no 4k live image";
    }

    public static /* synthetic */ String lambda$processImage$5(int i, String str, String str2) {
        StringBuilder b = s13.b("processImage, bitmapSourceType: ", i, ", styleId: ", str, ", mLastProcessStyleId: ");
        ydo.a(b, sLastProcessStyleId, ", bitmapResName: ", str2, ", mLastBitmapResName: ");
        b.append(sLastBitmapResName);
        return b.toString();
    }

    public static /* synthetic */ String lambda$processImage$6() {
        return "processImage, finish";
    }

    public static /* synthetic */ String lambda$processInnerElements$13() {
        return "processInnerElements, inner layout is frame layout";
    }

    public static /* synthetic */ String lambda$processShape$10() {
        return "processShape, preContent is null, no need to add divider.";
    }

    public static /* synthetic */ String lambda$processShape$11(int i, TextView textView) {
        boolean z;
        StringBuilder a2 = be8.a("processShape, lastViewIndex: ", i, ", textView is not null: ");
        if (textView != null) {
            z = true;
        } else {
            z = false;
        }
        a2.append(z);
        return a2.toString();
    }

    public static /* synthetic */ String lambda$processShape$12(Size size) {
        return "processShape, shapeWidth: " + size.getWidth() + ", shapeHeight: " + size.getHeight();
    }

    public static /* synthetic */ String lambda$processShotInfo$25() {
        return "processShotInfo, text is null, remove preDivider.";
    }

    public static /* synthetic */ String lambda$processText$8(int i, TextView textView) {
        StringBuilder a2 = be8.a("processText, textSource: ", i, ", text: ");
        a2.append((Object) textView.getText());
        return a2.toString();
    }

    public static /* synthetic */ String lambda$processTextColor$24() {
        return "processTextColor, do not have gradientType";
    }

    public static /* synthetic */ String lambda$setLocationText$16() {
        return "setLocationText, address is null, remove preDivider.";
    }

    public static /* synthetic */ String lambda$setTextPaint$17() {
        return "setTextPaint, default fontWeight";
    }

    public static /* synthetic */ String lambda$setTextPaint$18() {
        return "setTextPaint, do not have alpha";
    }

    private static boolean needXpanData(MasterWatermarkCustomParams masterWatermarkCustomParams, JSONObject jSONObject, boolean z) {
        try {
            if (masterWatermarkCustomParams.getYuvInfo().mbIsGallery) {
                if (!jSONObject.has("xpanMaxScale") || !jSONObject.has("xpanMinScale")) {
                    return false;
                }
                double d = jSONObject.getDouble("xpanMaxScale");
                double d2 = jSONObject.getDouble("xpanMinScale");
                double max = (double) (((float) Math.max(masterWatermarkCustomParams.getYuvInfo().mPictureSize.getWidth(), masterWatermarkCustomParams.getYuvInfo().mPictureSize.getHeight())) / ((float) Math.min(masterWatermarkCustomParams.getYuvInfo().mPictureSize.getWidth(), masterWatermarkCustomParams.getYuvInfo().mPictureSize.getHeight())));
                if (max < d2 || max > d || masterWatermarkCustomParams.getYuvInfo().mPictureSize.getWidth() <= masterWatermarkCustomParams.getYuvInfo().mPictureSize.getHeight() || !z) {
                    return false;
                }
                m0c.b(TAG, new zac());
                return true;
            } else if (!"xpan".equals(masterWatermarkCustomParams.getYuvInfo().mModeName) || masterWatermarkCustomParams.getYuvInfo().mPictureSize.getWidth() <= masterWatermarkCustomParams.getYuvInfo().mPictureSize.getHeight() || !z) {
                return false;
            } else {
                m0c.b(TAG, new kbc());
                return true;
            }
        } catch (Exception e) {
            m0c.d(TAG, "needXpanData error!", e);
            return false;
        }
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x013d  */
    /* JADX WARNING: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static android.graphics.Bitmap processColorCard(org.json.JSONObject r17, com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkCustomParams r18, int r19, org.json.JSONObject r20) {
        /*
        // Method dump skipped, instructions count: 546
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkElementProcessor.processColorCard(org.json.JSONObject, com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkCustomParams, int, org.json.JSONObject):android.graphics.Bitmap");
    }

    public static void processElement(Context context, MasterWatermarkCustomParams masterWatermarkCustomParams, JSONObject jSONObject, ViewGroup viewGroup, int i, ArrayList<byte[]> arrayList, JSONObject jSONObject2, boolean z) {
        try {
            AiWatermarkElementExtInfo aiWatermarkElementExtInfo = new AiWatermarkElementExtInfo();
            aiWatermarkElementExtInfo.elementId = jSONObject.getInt("id");
            char c = 0;
            if (!jSONObject.has("visible") || jSONObject.getBoolean("visible")) {
                aiWatermarkElementExtInfo.visible = true;
                JSONObject jSONObject3 = jSONObject.getJSONObject("content");
                String string = jSONObject3.getString("type");
                switch (string.hashCode()) {
                    case -8339209:
                        if (string.equals("elements")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3556653:
                        if (string.equals("text")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 100313435:
                        if (string.equals("image")) {
                            break;
                        }
                        c = 65535;
                        break;
                    case 109399969:
                        if (string.equals("shape")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 109637894:
                        if (string.equals("space")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                if (c == 0) {
                    processImage(context, jSONObject, masterWatermarkCustomParams, viewGroup, i, aiWatermarkElementExtInfo, z);
                } else if (c == 1) {
                    processText(context, jSONObject, masterWatermarkCustomParams, viewGroup, i, aiWatermarkElementExtInfo, jSONObject2, z);
                } else if (c == 2) {
                    processShape(context, jSONObject, jSONObject3, masterWatermarkCustomParams, viewGroup, i, z);
                } else if (c == 3) {
                    processInnerElements(context, jSONObject, masterWatermarkCustomParams, viewGroup, i, arrayList, jSONObject2, z);
                } else if (c == 4 && z) {
                    processSpace(context, jSONObject, viewGroup);
                }
                arrayList.add(aiWatermarkElementExtInfo.toByteBuffer().array());
                return;
            }
            m0c.b(TAG, new gj4(2));
            aiWatermarkElementExtInfo.visible = false;
            arrayList.add(aiWatermarkElementExtInfo.toByteBuffer().array());
        } catch (JSONException e) {
            m0c.d(TAG, "processElement error!", e);
        }
    }

    private static void processImage(Context context, JSONObject jSONObject, MasterWatermarkCustomParams masterWatermarkCustomParams, ViewGroup viewGroup, int i, AiWatermarkElementExtInfo aiWatermarkElementExtInfo, boolean z) {
        Bitmap processColorCard;
        try {
            if (jSONObject.has(MasterWatermarkJsonReader.ElementChild.IS_XPAN_IMAGE)) {
                boolean z2 = jSONObject.getBoolean(MasterWatermarkJsonReader.ElementChild.IS_XPAN_IMAGE);
                Size size = masterWatermarkCustomParams.getYuvInfo().mPictureSize;
                boolean z3 = masterWatermarkCustomParams.getYuvInfo().mbIsGallery;
                m0c.b(TAG, new Supplier(z2, size, z3) { // from class: com.oplus.aiunit.vision.nbc

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ boolean f7522a;
                    public final /* synthetic */ Size b;
                    public final /* synthetic */ boolean c;

                    {
                        this.f7522a = r1;
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return MasterWatermarkElementProcessor.lambda$processImage$1(this.f7522a, this.b, this.c);
                    }
                });
                if (z2) {
                    if (z3) {
                        double d = jSONObject.getDouble("xpanMaxScale");
                        double d2 = jSONObject.getDouble("xpanMinScale");
                        float max = ((float) Math.max(size.getWidth(), size.getHeight())) / ((float) Math.min(size.getWidth(), size.getHeight()));
                        double d3 = (double) max;
                        if (d3 > d || d3 < d2) {
                            m0c.a(TAG, new Function(d, d2) { // from class: com.oplus.aiunit.vision.obc

                                /* renamed from: a  reason: collision with root package name */
                                public final /* synthetic */ double f7969a;
                                public final /* synthetic */ double b;

                                {
                                    this.f7969a = r1;
                                    this.b = r3;
                                }

                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return MasterWatermarkElementProcessor.lambda$processImage$2(this.f7969a, this.b, (Float) obj);
                                }
                            }, Float.valueOf(max));
                            return;
                        }
                    } else {
                        String str = masterWatermarkCustomParams.getYuvInfo().mModeName;
                        if (!str.equals("xpan")) {
                            m0c.b(TAG, new pbc(str, 0));
                            return;
                        }
                    }
                }
            }
            if (!jSONObject.has(MasterWatermarkJsonReader.ElementChild.IS_HIGH_PIXEL_4K_LIVE_IMAGE) || !jSONObject.getBoolean(MasterWatermarkJsonReader.ElementChild.IS_HIGH_PIXEL_4K_LIVE_IMAGE) || masterWatermarkCustomParams.getYuvInfo().mbNeedDraw4KLiveImage) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("content");
                int i2 = jSONObject2.getInt(MasterWatermarkJsonReader.ElementContentChild.BITMAP_SOURCE_TYPE);
                String string = jSONObject2.getString(MasterWatermarkJsonReader.ElementContentChild.BITMAP_RES_NAME);
                Context context2 = context;
                ImageView imageView = new ImageView(context);
                String styleId = masterWatermarkCustomParams.getStyleId();
                String string2 = jSONObject2.getString("bitmap");
                if (i2 == 0) {
                    String packageName = context.getPackageName();
                    if (!"com.oplus.camera".equals(context.getPackageName()) && masterWatermarkCustomParams.getYuvInfo().plugName != null) {
                        packageName = packageName + "." + masterWatermarkCustomParams.getYuvInfo().plugName;
                    }
                    imageView.setImageResource(context.getResources().getIdentifier(string2, "drawable", packageName));
                } else if (i2 == 1 || i2 == 2 || i2 == 3) {
                    m0c.f(TAG, new Supplier(i2, styleId, string) { // from class: com.oplus.aiunit.vision.rbc

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ int f9358a;
                        public final /* synthetic */ String b;
                        public final /* synthetic */ String c;

                        {
                            this.f9358a = r1;
                            this.b = r2;
                            this.c = r3;
                        }

                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return MasterWatermarkElementProcessor.lambda$processImage$5(this.f9358a, this.b, this.c);
                        }
                    });
                    synchronized (mLock) {
                        if (sLogoBitmap == null || !styleId.equals(sLastProcessStyleId) || !string.equals(sLastBitmapResName)) {
                            if (3 != i2) {
                                context2 = null;
                            }
                            sLogoBitmap = readImageFromProvider(context2, string2, masterWatermarkCustomParams);
                        }
                        imageView.setImageBitmap(sLogoBitmap);
                        sLastProcessStyleId = styleId;
                        sLastBitmapResName = string;
                    }
                } else if (i2 == 4 && (processColorCard = processColorCard(jSONObject, masterWatermarkCustomParams, i, jSONObject2)) != null) {
                    imageView.setImageBitmap(processColorCard);
                }
                aiWatermarkElementExtInfo.bitmapType = (short) i2;
                aiWatermarkElementExtInfo.bitmapResName = string;
                aiWatermarkElementExtInfo.bitmap = string2;
                setImageLayoutParam(jSONObject, jSONObject2, i, masterWatermarkCustomParams, imageView, z);
                setImageScaleType(jSONObject2, imageView);
                viewGroup.addView(imageView);
                m0c.f(TAG, new sam(1));
                return;
            }
            m0c.b(TAG, new qbc(0));
        } catch (Exception e) {
            m0c.d(TAG, "processImage error!", e);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v10, resolved type: android.widget.LinearLayout */
    /* JADX WARN: Multi-variable type inference failed */
    private static void processInnerElements(Context context, JSONObject jSONObject, MasterWatermarkCustomParams masterWatermarkCustomParams, ViewGroup viewGroup, int i, ArrayList<byte[]> arrayList, JSONObject jSONObject2, boolean z) {
        int i2;
        FrameLayout frameLayout;
        double d;
        double d2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z2;
        try {
            JSONObject jSONObject3 = jSONObject.getJSONObject("content");
            if (jSONObject.has(MasterWatermarkJsonReader.ElementChild.INNER_LAYOUT)) {
                i2 = jSONObject.getInt(MasterWatermarkJsonReader.ElementChild.INNER_LAYOUT);
            } else {
                i2 = 0;
            }
            if (i2 == 0) {
                LinearLayout linearLayout = new LinearLayout(context);
                if (jSONObject3.getInt("orientation") == 0) {
                    linearLayout.setOrientation(0);
                    frameLayout = linearLayout;
                } else {
                    linearLayout.setOrientation(1);
                    frameLayout = linearLayout;
                }
            } else {
                FrameLayout frameLayout2 = new FrameLayout(context);
                m0c.b(TAG, new tam(1));
                frameLayout = frameLayout2;
            }
            if (jSONObject3.has("width")) {
                d = jSONObject3.getDouble("width");
                if (-1.0d != d) {
                    d = (double) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), d, i);
                }
            } else {
                d = -2.0d;
            }
            if (jSONObject3.has("height")) {
                d2 = jSONObject3.getDouble("height");
                if (-1.0d != d2) {
                    d2 = (double) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), d2, i);
                }
            } else {
                d2 = -2.0d;
            }
            if (z) {
                marginLayoutParams = new LinearLayout.LayoutParams((int) d, (int) d2);
            } else {
                marginLayoutParams = new FrameLayout.LayoutParams((int) d, (int) d2);
            }
            if (jSONObject.has("position")) {
                JSONObject jSONObject4 = jSONObject.getJSONObject("position");
                if (z && jSONObject4.has("gravity")) {
                    setGravity((LinearLayout) viewGroup, jSONObject4.getString("gravity"));
                }
                setLocation(jSONObject4, masterWatermarkCustomParams, marginLayoutParams, i);
            }
            frameLayout.setLayoutParams(marginLayoutParams);
            int i3 = 0;
            for (JSONArray jSONArray = jSONObject.getJSONArray("elements"); i3 < jSONArray.length(); jSONArray = jSONArray) {
                JSONObject jSONObject5 = jSONArray.getJSONObject(i3);
                if (i2 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                processElement(context, masterWatermarkCustomParams, jSONObject5, frameLayout, i, arrayList, jSONObject2, z2);
                i3++;
            }
            viewGroup.addView(frameLayout);
        } catch (JSONException e) {
            m0c.d(TAG, "processInnerElements error!", e);
        }
    }

    private static void processShape(Context context, JSONObject jSONObject, JSONObject jSONObject2, MasterWatermarkCustomParams masterWatermarkCustomParams, ViewGroup viewGroup, int i, boolean z) {
        TextView textView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        double d;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        try {
            int childCount = viewGroup.getChildCount() - 1;
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof TextView) {
                textView = (TextView) childAt;
            } else {
                textView = null;
            }
            if (childCount < 0 || textView == null || !TextUtils.isEmpty(textView.getText())) {
                m0c.b(TAG, new Supplier(childCount, textView) { // from class: com.oplus.aiunit.vision.gbc

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f4507a;
                    public final /* synthetic */ TextView b;

                    {
                        this.f4507a = r1;
                        this.b = r2;
                    }

                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return MasterWatermarkElementProcessor.lambda$processShape$11(this.f4507a, this.b);
                    }
                });
                View view = new View(context);
                view.setTag(0);
                String string = jSONObject2.getString("shape");
                if (z) {
                    marginLayoutParams = new LinearLayout.LayoutParams(0, 0);
                } else {
                    marginLayoutParams = new FrameLayout.LayoutParams(0, 0);
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                if ("circle".equals(string)) {
                    double dp2Pixel = (double) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), jSONObject2.getDouble(MasterWatermarkJsonReader.ElementContentChild.DIAMETER), i);
                    if (z) {
                        int i2 = (int) dp2Pixel;
                        marginLayoutParams3 = new LinearLayout.LayoutParams(i2, i2);
                    } else {
                        int i3 = (int) dp2Pixel;
                        marginLayoutParams3 = new FrameLayout.LayoutParams(i3, i3);
                    }
                    marginLayoutParams = marginLayoutParams3;
                } else if ("rectangle".equals(string)) {
                    double dp2Pixel2 = (double) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), jSONObject2.getDouble("width"), i);
                    if (0.0d == dp2Pixel2) {
                        dp2Pixel2 = 1.0d;
                    }
                    double dp2Pixel3 = (double) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), jSONObject2.getDouble("height"), i);
                    if (0.0d == dp2Pixel3) {
                        d = 1.0d;
                    } else {
                        d = dp2Pixel3;
                    }
                    if (z) {
                        marginLayoutParams2 = new LinearLayout.LayoutParams((int) dp2Pixel2, (int) d);
                    } else {
                        marginLayoutParams2 = new FrameLayout.LayoutParams((int) dp2Pixel2, (int) d);
                    }
                    marginLayoutParams = marginLayoutParams2;
                    ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RectShape());
                    m0c.a(TAG, new rec(3), new Size((int) dp2Pixel2, (int) d));
                    shapeDrawable = shapeDrawable2;
                }
                JSONObject jSONObject3 = jSONObject.getJSONObject(MasterWatermarkJsonReader.ElementChild.PAINT);
                processShapeColor(view, jSONObject3, shapeDrawable, i, masterWatermarkCustomParams);
                setShadowLayer(jSONObject3, view, shapeDrawable, i, masterWatermarkCustomParams);
                if (jSONObject.has("position")) {
                    setLocation(jSONObject.getJSONObject("position"), masterWatermarkCustomParams, marginLayoutParams, i);
                }
                view.setLayoutParams(marginLayoutParams);
                viewGroup.addView(view);
                return;
            }
            textView.setVisibility(8);
            m0c.b(TAG, new fbc());
        } catch (Exception e) {
            m0c.d(TAG, "processShape error!", e);
        }
    }

    private static void processShapeColor(View view, JSONObject jSONObject, ShapeDrawable shapeDrawable, int i, MasterWatermarkCustomParams masterWatermarkCustomParams) {
        try {
            int i2 = jSONObject.getInt(MasterWatermarkJsonReader.ElementPaintChild.GRADIENT_TYPE);
            JSONArray jSONArray = jSONObject.getJSONArray("colors");
            if (-1 == i2) {
                shapeDrawable.getPaint().setColor(Color.parseColor((String) jSONArray.get(0)));
                shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
                view.setBackground(shapeDrawable);
                return;
            }
            shapeDrawable.getPaint().setShader(produceColorGradientShader(jSONObject, jSONArray, i2, i, masterWatermarkCustomParams, null, -1));
            view.setBackground(shapeDrawable);
        } catch (JSONException e) {
            while (true) {
                m0c.d(TAG, "processShapeColor error!", e);
                return;
            }
        }
    }

    private static void processShotInfo(MasterWatermarkCustomParams masterWatermarkCustomParams, JSONObject jSONObject, TextView textView, ViewGroup viewGroup) {
        String str;
        int childCount;
        View childAt;
        try {
            WatermarkShotInfo watermarkShotInfo = masterWatermarkCustomParams.getYuvInfo().mWatermarkUserConfigure.mShotInfo;
            String str2 = "";
            if (watermarkShotInfo == null) {
                str = str2;
            } else if (jSONObject.has(MasterWatermarkJsonReader.ElementContentChild.TEXT_SOURCE_PART)) {
                str = getShotInfoText(jSONObject.getString(MasterWatermarkJsonReader.ElementContentChild.TEXT_SOURCE_PART), masterWatermarkCustomParams.getYuvInfo().mbOplusR, watermarkShotInfo);
            } else {
                str = watermarkShotInfo.getShotInfoText(masterWatermarkCustomParams.getYuvInfo().isFromVisual, masterWatermarkCustomParams.getYuvInfo().mbOplusR, false);
            }
            if (TextUtils.equals(str, str2) && (childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1)) != null) {
                Integer num = (Integer) childAt.getTag();
                if (childCount > 0 && num != null && num.intValue() == 0) {
                    childAt.setVisibility(8);
                    m0c.b(TAG, new sbc());
                }
            }
            if (!TextUtils.isEmpty(str)) {
                str2 = str;
            }
            textView.setText(str2);
        } catch (JSONException e) {
            m0c.d(TAG, "processShotInfo error!", e);
        }
    }

    private static void processSpace(Context context, JSONObject jSONObject, ViewGroup viewGroup) {
        try {
            View view = new View(context);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
            layoutParams.weight = (float) jSONObject.getInt(MasterWatermarkJsonReader.ElementChild.WEIGHT);
            view.setLayoutParams(layoutParams);
            viewGroup.addView(view);
        } catch (JSONException e) {
            m0c.d(TAG, "processSpace error!", e);
        }
    }

    private static void processText(Context context, JSONObject jSONObject, MasterWatermarkCustomParams masterWatermarkCustomParams, ViewGroup viewGroup, int i, AiWatermarkElementExtInfo aiWatermarkElementExtInfo, JSONObject jSONObject2, boolean z) {
        try {
            JSONObject jSONObject3 = jSONObject.getJSONObject("content");
            TextView textView = new TextView(eab.f3601a);
            textView.setMaxLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            setTextLayoutParams(jSONObject3, jSONObject, masterWatermarkCustomParams, i, textView, jSONObject2, z);
            setTextPaint(context, masterWatermarkCustomParams, textView, jSONObject.getJSONObject(MasterWatermarkJsonReader.ElementChild.PAINT), i);
            int i2 = jSONObject3.getInt(MasterWatermarkJsonReader.ElementContentChild.TEXT_SOURCE);
            StringBuilder sb = new StringBuilder();
            String str = masterWatermarkCustomParams.getYuvInfo().mWatermarkUserConfigure.mWatermarkTime;
            String str2 = masterWatermarkCustomParams.getYuvInfo().mWatermarkUserConfigure.mUserAddress;
            aiWatermarkElementExtInfo.textSource = (short) i2;
            switch (i2) {
                case -1:
                case 6:
                    if (jSONObject3.has("content")) {
                        String string = jSONObject3.getString("content");
                        aiWatermarkElementExtInfo.content = string;
                        textView.setText(string);
                        break;
                    }
                    break;
                case 0:
                    if (jSONObject3.has(MasterWatermarkJsonReader.ElementContentChild.IS_EXTEND_MODEL)) {
                        if (!jSONObject3.getBoolean(MasterWatermarkJsonReader.ElementContentChild.IS_EXTEND_MODEL)) {
                            if (jSONObject3.has(MasterWatermarkJsonReader.ElementContentChild.MODEL_SUFFIX)) {
                                String string2 = jSONObject3.getString(MasterWatermarkJsonReader.ElementContentChild.MODEL_SUFFIX);
                                String str3 = masterWatermarkCustomParams.getYuvInfo().marketName;
                                if (str3 != null) {
                                    textView.setText(str3.replace(string2, "").trim());
                                    break;
                                }
                            }
                        } else if (jSONObject3.has(MasterWatermarkJsonReader.ElementContentChild.MODEL_SUFFIX)) {
                            textView.setText(jSONObject3.getString(MasterWatermarkJsonReader.ElementContentChild.MODEL_SUFFIX));
                            break;
                        }
                    } else {
                        textView.setText(masterWatermarkCustomParams.getYuvInfo().marketName);
                        break;
                    }
                    break;
                case 1:
                    processShotInfo(masterWatermarkCustomParams, jSONObject3, textView, viewGroup);
                    break;
                case 2:
                    setTimeLocationText(sb, str, str2, textView);
                    break;
                case 3:
                    if (!TextUtils.isEmpty(str)) {
                        textView.setText(str);
                        break;
                    }
                    break;
                case 4:
                    setLocationText(str2, textView, viewGroup);
                    break;
                case 5:
                    setAiContentText(jSONObject3, aiWatermarkElementExtInfo, textView);
                    break;
                case 7:
                    String str4 = masterWatermarkCustomParams.getYuvInfo().mWatermarkUserConfigure.mWatermarkEffectKey;
                    if (!TextUtils.isEmpty(str4) && !"none".equals(str4)) {
                        textView.setText(str4);
                        break;
                    }
                    break;
            }
            if (4 == i2 || 2 == i2) {
                m0c.b(TAG, new Supplier(i2) { // from class: com.oplus.aiunit.vision.mbc

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f7107a;

                    {
                        this.f7107a = r1;
                    }

                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return bic.a("processText, textSource: ", this.f7107a);
                    }
                });
            } else {
                m0c.b(TAG, new Supplier(i2, textView) { // from class: com.oplus.aiunit.vision.lbc

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f6697a;
                    public final /* synthetic */ TextView b;

                    {
                        this.f6697a = r1;
                        this.b = r2;
                    }

                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return MasterWatermarkElementProcessor.lambda$processText$8(this.f6697a, this.b);
                    }
                });
            }
            viewGroup.addView(textView);
        } catch (JSONException e) {
            m0c.d(TAG, "processText error!", e);
        }
    }

    private static void processTextColor(TextView textView, JSONObject jSONObject, int i, MasterWatermarkCustomParams masterWatermarkCustomParams) {
        int i2;
        try {
            if (jSONObject.has(MasterWatermarkJsonReader.ElementPaintChild.GRADIENT_TYPE)) {
                i2 = jSONObject.getInt(MasterWatermarkJsonReader.ElementPaintChild.GRADIENT_TYPE);
            } else {
                m0c.b(TAG, new ibc());
                i2 = -1;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("colors");
            if (-1 == i2) {
                textView.setTextColor(Color.parseColor((String) jSONArray.get(0)));
                return;
            }
            textView.getPaint().setShader(produceColorGradientShader(jSONObject, jSONArray, i2, i, masterWatermarkCustomParams, null, -1));
        } catch (JSONException e) {
            m0c.d(TAG, "processTextColor error!", e);
        }
    }

    private static void processTextFontStyle(JSONObject jSONObject, TextView textView, String str, int i) {
        try {
            if (jSONObject.has(MasterWatermarkJsonReader.ElementPaintChild.FONT_FILE_TYPE)) {
                int i2 = jSONObject.getInt(MasterWatermarkJsonReader.ElementPaintChild.FONT_FILE_TYPE);
                if (i2 == 0) {
                    int i3 = jSONObject.getInt(MasterWatermarkJsonReader.ElementPaintChild.FONT_TTC_INDEX);
                    textView.setTypeface(v0o.a(str, i3, -1, true));
                    m0c.f(TAG, new Supplier(i3) { // from class: com.oplus.aiunit.vision.cbc

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ int f2708a;

                        {
                            this.f2708a = r1;
                        }

                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return bic.a("processTextFontStyle ttcIndex: ", this.f2708a);
                        }
                    });
                } else if (i2 == 1 || i2 == 2) {
                    textView.setTypeface(v0o.a(str, -1, i, false));
                    m0c.f(TAG, new Supplier(i) { // from class: com.oplus.aiunit.vision.dbc

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ int f3183a;

                        {
                            this.f3183a = r1;
                        }

                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return bic.a("processTextFontStyle fontWeight: ", this.f3183a);
                        }
                    });
                }
            }
            m0c.f(TAG, new Supplier(str) { // from class: com.oplus.aiunit.vision.ebc

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f3619a;

                {
                    this.f3619a = r1;
                }

                @Override // java.util.function.Supplier
                public final Object get() {
                    return lda.b("processTextFontStyle, fontFilePath: ", this.f3619a);
                }
            });
        } catch (Exception e) {
            m0c.d(TAG, "processTextFontStyle error!", e);
        }
    }

    private static Shader produceColorGradientShader(JSONObject jSONObject, JSONArray jSONArray, int i, int i2, MasterWatermarkCustomParams masterWatermarkCustomParams, Size size, int i3) {
        Shader sweepGradient;
        try {
            JSONArray jSONArray2 = jSONObject.getJSONArray(MasterWatermarkJsonReader.ElementPaintChild.COLOR_POSITION);
            JSONArray jSONArray3 = jSONObject.getJSONArray(MasterWatermarkJsonReader.ElementPaintChild.COORDINATE_ARRAY);
            int[] iArr = new int[jSONArray.length()];
            float[] fArr = new float[jSONArray2.length()];
            if (jSONArray2.length() > jSONArray.length()) {
                m0c.c(TAG, "processColorGradient, json config error, positionArray length > colorArray length");
                return null;
            }
            for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                iArr[i4] = Color.parseColor(jSONArray.getString(i4));
            }
            for (int i5 = 0; i5 < jSONArray2.length(); i5++) {
                fArr[i5] = (float) jSONArray2.getDouble(i5);
            }
            if (i != 0) {
                float dp2Pixel = (float) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), (double) ((float) jSONArray3.getDouble(0)), i2);
                float dp2Pixel2 = (float) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), (double) ((float) jSONArray3.getDouble(1)), i2);
                if (1 == i) {
                    return new RadialGradient(dp2Pixel, dp2Pixel2, (float) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), (double) ((float) jSONArray3.getDouble(2)), i2), iArr, fArr, Shader.TileMode.CLAMP);
                }
                if (2 != i) {
                    return null;
                }
                sweepGradient = new SweepGradient(dp2Pixel, dp2Pixel2, iArr, fArr);
            } else if (size == null) {
                sweepGradient = new LinearGradient((float) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), (double) ((float) jSONArray3.getDouble(0)), i2), (float) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), (double) ((float) jSONArray3.getDouble(1)), i2), (float) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), (double) ((float) jSONArray3.getDouble(2)), i2), (float) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), (double) ((float) jSONArray3.getDouble(3)), i2), iArr, (float[]) null, Shader.TileMode.CLAMP);
            } else if (1 == i3) {
                sweepGradient = new LinearGradient(0.0f, 0.0f, (float) size.getWidth(), 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                sweepGradient = new LinearGradient(0.0f, 0.0f, 0.0f, (float) size.getHeight(), iArr, (float[]) null, Shader.TileMode.CLAMP);
            }
            return sweepGradient;
        } catch (JSONException e) {
            m0c.d(TAG, "processColorGradient error!", e);
            return null;
        }
    }

    public static boolean producedGradientBackground(MasterWatermarkCustomParams masterWatermarkCustomParams, JSONObject jSONObject, Size size, int i, int i2) {
        int i3;
        if (5 != i) {
            return false;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("colors");
            if (jSONObject.has(MasterWatermarkJsonReader.BitmapChild.GRADIENT_ORIENTATION)) {
                i3 = jSONObject.getInt(MasterWatermarkJsonReader.BitmapChild.GRADIENT_ORIENTATION);
            } else {
                i3 = 1;
            }
            Shader produceColorGradientShader = produceColorGradientShader(jSONObject, jSONArray, 0, i2, masterWatermarkCustomParams, new Size(size.getWidth(), size.getHeight()), i3);
            Bitmap createBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(produceColorGradientShader);
            canvas.drawRect(0.0f, 0.0f, (float) size.getWidth(), (float) size.getHeight(), paint);
            masterWatermarkCustomParams.getBitmapList()[5] = createBitmap;
            masterWatermarkCustomParams.getBitmapWidthList()[5] = size.getWidth();
            masterWatermarkCustomParams.getBitmapHeightList()[5] = size.getHeight();
            masterWatermarkCustomParams.setBackgroundType(4);
            String str = jSONArray + Constants.DataMigration.SPLIT_TAG + i3;
            masterWatermarkCustomParams.setBackgroundPath(str);
            m0c.b(TAG, new Supplier(str) { // from class: com.oplus.aiunit.vision.jbc

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f5824a;

                {
                    this.f5824a = r1;
                }

                @Override // java.util.function.Supplier
                public final Object get() {
                    return lda.b("producedGradientBackground, gradient background produced, colorAndOrientation: ", this.f5824a);
                }
            });
            return true;
        } catch (JSONException e) {
            m0c.d(TAG, "producedGradientBackground error!", e);
            return false;
        }
    }

    private static Bitmap readImageFromProvider(Context context, String str, MasterWatermarkCustomParams masterWatermarkCustomParams) {
        String str2;
        String str3;
        if (context == null) {
            Log.v(m0c.e(TAG), lda.b("readImageFromProvider, null context, filePath: ", str));
            return BitmapFactory.decodeFile(str);
        }
        if (masterWatermarkCustomParams.getYuvInfo().isCaptureModeType) {
            boolean z = masterWatermarkCustomParams.getYuvInfo().afterRebuildChangeStyle;
            StringBuilder sb = new StringBuilder("/photo_watermark");
            if (z) {
                str3 = "/" + masterWatermarkCustomParams.getYuvInfo().photoStyleId;
            } else {
                str3 = "";
            }
            sb.append(str3);
            str2 = sb.toString();
        } else {
            str2 = "/video_watermark";
        }
        String str4 = context.getFilesDir() + str2 + "/" + str;
        if (masterWatermarkCustomParams.getYuvInfo().oTestPath != null) {
            str4 = o58.a(new StringBuilder(), masterWatermarkCustomParams.getYuvInfo().oTestPath, "/", str);
        }
        Log.v(m0c.e(TAG), lambda$readImageFromProvider$15(str4));
        return BitmapFactory.decodeFile(str4);
    }

    private static void setAiContentText(JSONObject jSONObject, AiWatermarkElementExtInfo aiWatermarkElementExtInfo, TextView textView) {
        try {
            if (jSONObject.has(MasterWatermarkJsonReader.ElementContentChild.AI_CONTENT)) {
                String string = jSONObject.getString(MasterWatermarkJsonReader.ElementContentChild.AI_CONTENT);
                aiWatermarkElementExtInfo.aiContent = string;
                textView.setText(string);
            }
        } catch (JSONException e) {
            m0c.d(TAG, "setAiContentText error!", e);
        }
    }

    public static void setGravity(LinearLayout linearLayout, String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1848845145:
                if (str.equals("rightVerticalCenter")) {
                    c = 0;
                    break;
                }
                break;
            case -1436089959:
                if (str.equals("rightTop")) {
                    c = 1;
                    break;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    c = 2;
                    break;
                }
                break;
            case -1337346389:
                if (str.equals("topHorCenter")) {
                    c = 3;
                    break;
                }
                break;
            case -926273685:
                if (str.equals("verticalCenter")) {
                    c = 4;
                    break;
                }
                break;
            case -901823641:
                if (str.equals("rightBottom")) {
                    c = 5;
                    break;
                }
                break;
            case -450133166:
                if (str.equals("leftVerticalCenter")) {
                    c = 6;
                    break;
                }
                break;
            case 55433166:
                if (str.equals("leftTop")) {
                    c = 7;
                    break;
                }
                break;
            case 1005940373:
                if (str.equals("bottomHorCenter")) {
                    c = '\b';
                    break;
                }
                break;
            case 1292740736:
                if (str.equals("horCenter")) {
                    c = '\t';
                    break;
                }
                break;
            case 1626916114:
                if (str.equals("leftBottom")) {
                    c = '\n';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                linearLayout.setGravity(21);
                return;
            case 1:
                linearLayout.setGravity(53);
                return;
            case 2:
                linearLayout.setGravity(17);
                return;
            case 3:
                linearLayout.setGravity(49);
                return;
            case 4:
                linearLayout.setGravity(16);
                return;
            case 5:
                linearLayout.setGravity(85);
                return;
            case 6:
                linearLayout.setGravity(19);
                return;
            case 7:
                linearLayout.setGravity(51);
                return;
            case '\b':
                linearLayout.setGravity(81);
                return;
            case '\t':
                linearLayout.setGravity(1);
                return;
            case '\n':
                linearLayout.setGravity(83);
                return;
            default:
                return;
        }
    }

    private static void setImageLayoutParam(JSONObject jSONObject, JSONObject jSONObject2, int i, MasterWatermarkCustomParams masterWatermarkCustomParams, ImageView imageView, boolean z) {
        boolean z2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        try {
            double d = jSONObject2.getDouble("width");
            double d2 = jSONObject2.getDouble("height");
            if (!jSONObject2.has(MasterWatermarkJsonReader.ElementContentChild.XPAN_WIDTH) || !jSONObject2.has(MasterWatermarkJsonReader.ElementContentChild.XPAN_HEIGHT)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (needXpanData(masterWatermarkCustomParams, jSONObject, z2)) {
                d = jSONObject2.getDouble(MasterWatermarkJsonReader.ElementContentChild.XPAN_WIDTH);
                d2 = jSONObject2.getDouble(MasterWatermarkJsonReader.ElementContentChild.XPAN_HEIGHT);
            }
            double dp2Pixel = (double) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), d, i);
            double dp2Pixel2 = (double) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), d2, i);
            if (z) {
                marginLayoutParams = new LinearLayout.LayoutParams((int) dp2Pixel, (int) dp2Pixel2);
            } else {
                marginLayoutParams = new FrameLayout.LayoutParams((int) dp2Pixel, (int) dp2Pixel2);
            }
            if (jSONObject.has("position")) {
                setLocation(jSONObject.getJSONObject("position"), masterWatermarkCustomParams, marginLayoutParams, i);
            }
            imageView.setLayoutParams(marginLayoutParams);
        } catch (Exception e) {
            m0c.d(TAG, "setImageLayoutParam error!", e);
        }
    }

    private static void setImageScaleType(JSONObject jSONObject, ImageView imageView) {
        try {
            int i = jSONObject.getInt(MasterWatermarkJsonReader.ElementContentChild.SCALE_TYPE);
            if (i == 0) {
                imageView.setScaleType(ImageView.ScaleType.CENTER);
            } else if (i == 1) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } else if (i == 2) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            } else if (i == 3) {
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            } else if (i == 4) {
                imageView.setScaleType(ImageView.ScaleType.FIT_START);
            } else if (i == 5) {
                imageView.setScaleType(ImageView.ScaleType.FIT_END);
            }
        } catch (JSONException e) {
            while (true) {
                m0c.d(TAG, "setImageScaleType error!", e);
                return;
            }
        }
    }

    private static void setLayoutGravity(String str, ViewGroup.MarginLayoutParams marginLayoutParams) {
        str.getClass();
        int i = 1;
        char c = 65535;
        switch (str.hashCode()) {
            case -1848845145:
                if (str.equals("rightVerticalCenter")) {
                    c = 0;
                    break;
                }
                break;
            case -1436089959:
                if (str.equals("rightTop")) {
                    c = 1;
                    break;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    c = 2;
                    break;
                }
                break;
            case -1337346389:
                if (str.equals("topHorCenter")) {
                    c = 3;
                    break;
                }
                break;
            case -926273685:
                if (str.equals("verticalCenter")) {
                    c = 4;
                    break;
                }
                break;
            case -901823641:
                if (str.equals("rightBottom")) {
                    c = 5;
                    break;
                }
                break;
            case -450133166:
                if (str.equals("leftVerticalCenter")) {
                    c = 6;
                    break;
                }
                break;
            case 55433166:
                if (str.equals("leftTop")) {
                    c = 7;
                    break;
                }
                break;
            case 1005940373:
                if (str.equals("bottomHorCenter")) {
                    c = '\b';
                    break;
                }
                break;
            case 1292740736:
                if (str.equals("horCenter")) {
                    c = '\t';
                    break;
                }
                break;
            case 1626916114:
                if (str.equals("leftBottom")) {
                    c = '\n';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                i = 21;
                break;
            case 1:
                i = 53;
                break;
            case 2:
                i = 17;
                break;
            case 3:
                i = 49;
                break;
            case 4:
                i = 16;
                break;
            case 5:
                i = 85;
                break;
            case 6:
                i = 19;
                break;
            case 7:
                i = 51;
                break;
            case '\b':
                i = 81;
                break;
            case '\t':
                break;
            case '\n':
                i = 83;
                break;
            default:
                i = 0;
                break;
        }
        if (marginLayoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) marginLayoutParams).gravity = i;
        } else {
            ((FrameLayout.LayoutParams) marginLayoutParams).gravity = i;
        }
    }

    private static void setLocation(JSONObject jSONObject, MasterWatermarkCustomParams masterWatermarkCustomParams, ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        double d;
        double d2;
        double d3;
        try {
            if (jSONObject.has(MasterWatermarkJsonReader.ElementPositionChild.LAYOUT_GRAVITY_ENABLE) && jSONObject.getBoolean(MasterWatermarkJsonReader.ElementPositionChild.LAYOUT_GRAVITY_ENABLE) && jSONObject.has(MasterWatermarkJsonReader.ElementPositionChild.LAYOUT_GRAVITY)) {
                setLayoutGravity(jSONObject.getString(MasterWatermarkJsonReader.ElementPositionChild.LAYOUT_GRAVITY), marginLayoutParams);
            }
            double d4 = 0.0d;
            if (jSONObject.has("leftMargin")) {
                d = (double) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), (double) jSONObject.getInt("leftMargin"), i);
            } else {
                d = 0.0d;
            }
            if (jSONObject.has("topMargin")) {
                d2 = (double) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), (double) jSONObject.getInt("topMargin"), i);
            } else {
                d2 = 0.0d;
            }
            if (jSONObject.has("rightMargin")) {
                d3 = (double) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), (double) jSONObject.getInt("rightMargin"), i);
            } else {
                d3 = 0.0d;
            }
            if (jSONObject.has("bottomMargin")) {
                d4 = (double) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), (double) jSONObject.getInt("bottomMargin"), i);
            }
            marginLayoutParams.setMargins((int) d, (int) d2, (int) d3, (int) d4);
        } catch (JSONException e) {
            m0c.d(TAG, "setLocation error!", e);
        }
    }

    private static void setLocationText(String str, TextView textView, ViewGroup viewGroup) {
        if (TextUtils.isEmpty(str)) {
            int childCount = viewGroup.getChildCount() - 1;
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt != null) {
                Integer num = (Integer) childAt.getTag();
                if (childCount > 0 && num != null && num.intValue() == 0) {
                    childAt.setVisibility(8);
                    m0c.b(TAG, new e4d(1));
                    return;
                }
                return;
            }
            return;
        }
        textView.setText(str);
    }

    private static void setShadowLayer(JSONObject jSONObject, View view, ShapeDrawable shapeDrawable, int i, MasterWatermarkCustomParams masterWatermarkCustomParams) {
        try {
            if (jSONObject.has(MasterWatermarkJsonReader.ElementPaintChild.WITH_SHADOW) && jSONObject.getBoolean(MasterWatermarkJsonReader.ElementPaintChild.WITH_SHADOW)) {
                JSONArray jSONArray = jSONObject.getJSONArray(MasterWatermarkJsonReader.ElementPaintChild.SHADOW_VALUES);
                float dp2Pixel = (float) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), (double) ((float) jSONArray.getDouble(0)), i);
                float dp2Pixel2 = (float) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), (double) ((float) jSONArray.getDouble(1)), i);
                float dp2Pixel3 = (float) dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), (double) ((float) jSONArray.getDouble(2)), i);
                String string = jSONObject.getString(MasterWatermarkJsonReader.ElementPaintChild.SHADOW_COLOR);
                if (shapeDrawable != null) {
                    shapeDrawable.getPaint().setShadowLayer(dp2Pixel, dp2Pixel2, dp2Pixel3, Color.parseColor(string));
                } else {
                    ((TextView) view).setShadowLayer(dp2Pixel, dp2Pixel2, dp2Pixel3, Color.parseColor(string));
                }
            }
        } catch (JSONException e) {
            while (true) {
                m0c.d(TAG, "processShapeColor error!", e);
                return;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r13v3, resolved type: android.widget.LinearLayout$LayoutParams */
    /* JADX WARN: Multi-variable type inference failed */
    private static void setTextLayoutParams(JSONObject jSONObject, JSONObject jSONObject2, MasterWatermarkCustomParams masterWatermarkCustomParams, int i, TextView textView, JSONObject jSONObject3, boolean z) {
        FrameLayout.LayoutParams layoutParams;
        int i2;
        int i3;
        try {
            if (jSONObject.has(MasterWatermarkJsonReader.ElementContentChild.TEXTVIEW_MAX_WIDTH)) {
                if (needXpanData(masterWatermarkCustomParams, jSONObject, jSONObject.has(MasterWatermarkJsonReader.ElementContentChild.TEXTVIEW_MAX_WIDTH_HORIZONTAL))) {
                    i2 = jSONObject.getInt(MasterWatermarkJsonReader.ElementContentChild.TEXTVIEW_MAX_WIDTH_HORIZONTAL);
                } else {
                    i2 = jSONObject.getInt(MasterWatermarkJsonReader.ElementContentChild.TEXTVIEW_MAX_WIDTH);
                }
                if (jSONObject3.has("rotation")) {
                    if (masterWatermarkCustomParams.getYuvInfo().mPictureSize.getWidth() > masterWatermarkCustomParams.getYuvInfo().mPictureSize.getHeight()) {
                        i3 = dp2Pixel(masterWatermarkCustomParams.getYuvInfo().mPictureSize, (double) i2, i / 2);
                    } else {
                        i3 = dp2PixelByMax(masterWatermarkCustomParams.getYuvInfo().mPictureSize, (double) i2, i);
                    }
                } else if (masterWatermarkCustomParams.getYuvInfo().mPictureSize.getWidth() > masterWatermarkCustomParams.getYuvInfo().mPictureSize.getHeight()) {
                    i3 = dp2PixelByMax(masterWatermarkCustomParams.getYuvInfo().mPictureSize, (double) i2, i);
                } else {
                    i3 = dp2Pixel(masterWatermarkCustomParams.getYuvInfo().mPictureSize, (double) i2, i);
                }
                textView.setMaxWidth(i3);
                m0c.c(TAG, "processText maxWidth: " + i3);
            }
            if (z) {
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams = layoutParams2;
                if (jSONObject2.has(MasterWatermarkJsonReader.ElementChild.WEIGHT)) {
                    layoutParams2.weight = (float) jSONObject2.getInt(MasterWatermarkJsonReader.ElementChild.WEIGHT);
                    layoutParams = layoutParams2;
                }
            } else {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
            }
            if (jSONObject2.has("position")) {
                setLocation(jSONObject2.getJSONObject("position"), masterWatermarkCustomParams, layoutParams, i);
            }
            textView.setLayoutParams(layoutParams);
        } catch (Exception e) {
            m0c.d(TAG, "setTextLayoutParams error!", e);
        }
    }

    private static void setTextPaint(Context context, MasterWatermarkCustomParams masterWatermarkCustomParams, TextView textView, JSONObject jSONObject, int i) {
        boolean z;
        String str;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        String str2;
        String str3;
        try {
            if (!jSONObject.has(MasterWatermarkJsonReader.ElementPaintChild.FONT_WEIGHT_XPAN) || !jSONObject.has(MasterWatermarkJsonReader.ElementPaintChild.TEXT_SIZE_XPAN) || !jSONObject.has(MasterWatermarkJsonReader.ElementPaintChild.LETTER_SPACING_XPAN) || !jSONObject.has(MasterWatermarkJsonReader.ElementPaintChild.LINE_HEIGHT_XPAN)) {
                z = false;
            } else {
                z = true;
            }
            boolean needXpanData = needXpanData(masterWatermarkCustomParams, jSONObject, z);
            int i4 = jSONObject.getInt(MasterWatermarkJsonReader.ElementPaintChild.FONT_TYPE);
            String string = jSONObject.getString(MasterWatermarkJsonReader.ElementPaintChild.FONT);
            if (1 == i4) {
                if (masterWatermarkCustomParams.getYuvInfo().isCaptureModeType) {
                    boolean z2 = masterWatermarkCustomParams.getYuvInfo().afterRebuildChangeStyle;
                    str = MasterWatermarkJsonReader.ElementPaintChild.LETTER_SPACING_XPAN;
                    StringBuilder sb = new StringBuilder("/photo_watermark");
                    if (z2) {
                        str3 = "/" + masterWatermarkCustomParams.getYuvInfo().photoStyleId;
                    } else {
                        str3 = "";
                    }
                    sb.append(str3);
                    str2 = sb.toString();
                } else {
                    str = MasterWatermarkJsonReader.ElementPaintChild.LETTER_SPACING_XPAN;
                    str2 = "/video_watermark";
                }
                String str4 = context.getFilesDir() + str2 + "/" + string;
                if (masterWatermarkCustomParams.getYuvInfo().oTestPath != null) {
                    str4 = masterWatermarkCustomParams.getYuvInfo().oTestPath + "/" + string;
                }
                string = str4;
            } else {
                str = MasterWatermarkJsonReader.ElementPaintChild.LETTER_SPACING_XPAN;
            }
            if (!jSONObject.has("fontWeight")) {
                m0c.b(TAG, new abc(0));
                i2 = 400;
            } else if (needXpanData) {
                i2 = jSONObject.getInt(MasterWatermarkJsonReader.ElementPaintChild.FONT_WEIGHT_XPAN);
            } else {
                i2 = jSONObject.getInt("fontWeight");
            }
            processTextFontStyle(jSONObject, textView, string, i2);
            if (needXpanData) {
                i3 = jSONObject.getInt(MasterWatermarkJsonReader.ElementPaintChild.TEXT_SIZE_XPAN);
            } else {
                i3 = jSONObject.getInt("textSize");
            }
            textView.setTextSize(1, ((float) i3) * cj0.j(masterWatermarkCustomParams.getYuvInfo()));
            if (jSONObject.has("alpha")) {
                f = (float) jSONObject.getDouble("alpha");
            } else {
                m0c.b(TAG, new bbc(0));
                f = 1.0f;
            }
            textView.setAlpha(f);
            textView.setPaintFlags(1);
            setShadowLayer(jSONObject, textView, null, i, masterWatermarkCustomParams);
            processTextColor(textView, jSONObject, i, masterWatermarkCustomParams);
            if (jSONObject.has(MasterWatermarkJsonReader.ElementPaintChild.LETTER_SPACING)) {
                if (needXpanData) {
                    f3 = Float.parseFloat(jSONObject.getString(str));
                } else {
                    f3 = Float.parseFloat(jSONObject.getString(MasterWatermarkJsonReader.ElementPaintChild.LETTER_SPACING));
                }
                textView.setLetterSpacing(f3);
            }
            if (jSONObject.has(MasterWatermarkJsonReader.ElementPaintChild.LINE_HEIGHT)) {
                if (needXpanData) {
                    f2 = Float.parseFloat(jSONObject.getString(MasterWatermarkJsonReader.ElementPaintChild.LINE_HEIGHT_XPAN));
                } else {
                    f2 = Float.parseFloat(jSONObject.getString(MasterWatermarkJsonReader.ElementPaintChild.LINE_HEIGHT));
                }
                textView.setLineHeight(dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), (double) f2, i));
            }
        } catch (Exception e) {
            m0c.d(TAG, "setTextPaint error!", e);
        }
    }

    private static void setTimeLocationText(StringBuilder sb, String str, String str2, TextView textView) {
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            if (!TextUtils.isEmpty(str2)) {
                sb.append("  ");
                sb.append(str2);
            }
        } else if (!TextUtils.isEmpty(str2)) {
            sb.append(str2);
        }
        int length = sb.length();
        String str3 = sb;
        if (length == 0) {
            str3 = "";
        }
        textView.setText(str3);
    }

    public static int dp2Pixel(Size size, double d, int i) {
        int min = (int) ((d * ((double) Math.min(size.getWidth(), size.getHeight()))) / ((double) i));
        return min % 2 != 0 ? min + 1 : min;
    }

    public static int dp2PixelByReal(Size size, double d, int i) {
        return (int) ((d * ((double) Math.min(size.getWidth(), size.getHeight()))) / ((double) i));
    }
}
