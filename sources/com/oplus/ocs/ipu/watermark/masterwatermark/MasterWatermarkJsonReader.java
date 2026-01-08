package com.oplus.ocs.ipu.watermark.masterwatermark;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.gon;
import com.oplus.aiunit.vision.jj4;
import com.oplus.aiunit.vision.m0c;
import com.oplus.aiunit.vision.wbc;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Supplier;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class MasterWatermarkJsonReader {
    private static final String BACKGROUND = "background";
    public static final String BASE_IMAGE_SIZE = "baseImageSize";
    private static final String BITMAP = "bitmaps";
    private static final String COLOR_CARD = "colorcard";
    private static final String IMAGE_OFFSET = "imageOffset";
    private static final String INSPIRATIONPHOTO = "realme_brand_imprint_inspirationPhoto";
    public static final String SIZE = "size";
    private static final String STYLE_ID = "styleId";
    private static final String TAG = "MasterWatermarkJsonReader-aiMaster";
    private static final String THRESHOLD_SCALE = "thresholdScale";
    private JSONObject mBackground;
    private int mBaseImageSize;
    private JSONArray mBitmapArray;
    private JSONObject mOffset;
    private JSONObject mSize;
    private String mStyleId;

    /* loaded from: classes11.dex */
    public @interface AiMasterWatermarkResPath {
        public static final String PHOTO_RES_PATH = "/photo_watermark";
        public static final String VIDEO_RES_PATH = "/video_watermark";
    }

    /* loaded from: classes11.dex */
    public @interface Background {
        public static final String BACKGROUND_COLOR = "color";
        public static final String BACKGROUND_NEED_SELECT_COLOR = "needSelectColor";
        public static final String BACKGROUND_PATH = "backgroundPath";
        public static final String BACKGROUND_SYNC_BITMAP = "needSyncBitmap";
        public static final String BACKGROUND_TYPE = "backgroundType";
    }

    /* loaded from: classes11.dex */
    public @interface BitmapChild {
        public static final String COLOR = "colors";
        public static final String COMPOSITE = "composite";
        public static final String DIRECTION = "direction";
        public static final String DRAW_FIRST = "needDrawFirst";
        public static final String ELEMENTS = "elements";
        public static final String GRADIENT_ORIENTATION = "gradientOrientation";
        public static final String HEIGHT = "height";
        public static final String HEIGHT_INCLUDE_MARGIN = "heightIncludeMargin";
        public static final String LAYOUT = "layout";
        public static final String ORIENTATION = "orientation";
        public static final String POSITION = "position";
        public static final String ROTATION = "rotation";
        public static final String WIDTH = "width";
        public static final String WIDTH_INCLUDE_MARGIN = "widthIncludeMargin";
    }

    /* loaded from: classes11.dex */
    public @interface BitmapSourceType {
        public static final int COLOR_CARD = 4;
        public static final int FILE_NAME = 0;
        public static final int PATH = 1;
        public static final int PROVIDER = 3;
        public static final int URL = 2;
    }

    /* loaded from: classes11.dex */
    public @interface ColorCard {
        public static final String COLOR_BLUR_SCOPE = "colorBlurScope";
        public static final String COLOR_COUNT = "colorCount";
        public static final String COLOR_DISTANCE = "colorDistance";
        public static final String COLOR_RADIUS = "colorRadius";
        public static final String COLOR_TYPE = "colorType";
        public static final String COLOR_X = "colorX";
        public static final String COLOR_Y = "colorY";
    }

    /* loaded from: classes11.dex */
    public @interface ColorCardType {
        public static final int COLOR_TYPE_BLOCK = 1;
        public static final int COLOR_TYPE_DEFAULT = 0;
        public static final int COLOR_TYPE_STYLE = 2;
    }

    /* loaded from: classes11.dex */
    public @interface ColorCoordinate {
        public static final int CENTER_X = 0;
        public static final int CENTER_Y = 1;
        public static final int RADIUS = 2;
        public static final int X0 = 0;
        public static final int X1 = 2;
        public static final int Y0 = 1;
        public static final int Y1 = 3;
    }

    /* loaded from: classes11.dex */
    public @interface CompositeChild {
        public static final String POSITION = "position";
        public static final String TEXT_SIZE = "textSize";
    }

    /* loaded from: classes11.dex */
    public @interface CompositeIndex {
        public static final int POSITION = 1;
        public static final int TEXT_SIZE = 0;
    }

    /* loaded from: classes11.dex */
    public @interface CompositePosition {
        public static final int OVERLAY_POSITION_BOTTOM_CENTER = 3;
        public static final int OVERLAY_POSITION_BOTTOM_LINE_CENTER = 7;
        public static final int OVERLAY_POSITION_CENTER = 2;
        public static final int OVERLAY_POSITION_LEFT_BOTTOM = 1;
        public static final int OVERLAY_POSITION_LEFT_TOP = 0;
        public static final int OVERLAY_POSITION_LINE_CENTER = 9;
        public static final int OVERLAY_POSITION_RIGHT_BOTTOM = 5;
        public static final int OVERLAY_POSITION_RIGHT_TOP = 4;
        public static final int OVERLAY_POSITION_TOP_CENTER = 6;
        public static final int OVERLAY_POSITION_TOP_LINE_CENTER = 8;
    }

    /* loaded from: classes11.dex */
    public @interface ContentType {
        public static final String ELEMENTS = "elements";
        public static final String IMAGE = "image";
        public static final String SHAPE = "shape";
        public static final String SPACE = "space";
        public static final String TEXT = "text";
    }

    /* loaded from: classes11.dex */
    public @interface ElementChild {
        public static final String CONTENT = "content";
        public static final String ELEMENTS = "elements";
        public static final String ID = "id";
        public static final String INNER_LAYOUT = "innerLayout";
        public static final String IS_HIGH_PIXEL_4K_LIVE_IMAGE = "isHighPixel4kLiveImage";
        public static final String IS_XPAN_IMAGE = "isXpanImage";
        public static final String PAINT = "paint";
        public static final String POSITION = "position";
        public static final String VISIBLE = "visible";
        public static final String WEIGHT = "layoutWeight";
        public static final String XPAN_MAX_SCALE = "xpanMaxScale";
        public static final String XPAN_MIN_SCALE = "xpanMinScale";
    }

    /* loaded from: classes11.dex */
    public @interface ElementContentChild {
        public static final String AI_CONTENT = "aiContent";
        public static final String BITMAP = "bitmap";
        public static final String BITMAP_RES_NAME = "bitmapResName";
        public static final String BITMAP_SOURCE_TYPE = "bitmapSourceType";
        public static final String COLOR_CARD = "colorCard";
        public static final String CONTENT = "content";
        public static final String DIAMETER = "diameter";
        public static final String HEIGHT = "height";
        public static final String IS_EXTEND_MODEL = "isExtendModel";
        public static final String MODEL_SUFFIX = "modelSuffix";
        public static final String ORIENTATION = "orientation";
        public static final String SCALE_TYPE = "scaleType";
        public static final String SHAPE = "shape";
        public static final String TEXTVIEW_MAX_WIDTH = "maxWidth";
        public static final String TEXTVIEW_MAX_WIDTH_HORIZONTAL = "maxWidthHorizontal";
        public static final String TEXT_SOURCE = "textSource";
        public static final String TEXT_SOURCE_PART = "textSourcePart";
        public static final String TYPE = "type";
        public static final String WIDTH = "width";
        public static final String XPAN_HEIGHT = "xpanHeight";
        public static final String XPAN_WIDTH = "xpanWidth";
    }

    /* loaded from: classes11.dex */
    public @interface ElementPaintChild {
        public static final String ALPHA = "alpha";
        public static final String COLOR = "colors";
        public static final String COLOR_POSITION = "colorPositions";
        public static final String COORDINATE_ARRAY = "coordinateArray";
        public static final String FONT = "font";
        public static final String FONT_FILE_TYPE = "fontFileType";
        public static final String FONT_STYLE = "fontStyle";
        public static final String FONT_TTC_INDEX = "ttcIndex";
        public static final String FONT_TYPE = "fontType";
        public static final String FONT_URL = "fontUrl";
        public static final String FONT_WEIGHT = "fontWeight";
        public static final String FONT_WEIGHT_XPAN = "fontWeightXpan";
        public static final String GRADIENT_TYPE = "gradientType";
        public static final String LETTER_SPACING = "letterSpacing";
        public static final String LETTER_SPACING_XPAN = "letterSpacingXpan";
        public static final String LINE_HEIGHT = "lineHeight";
        public static final String LINE_HEIGHT_XPAN = "lineHeightXpan";
        public static final String SHADOW_COLOR = "shadowColor";
        public static final String SHADOW_VALUES = "shadowValues";
        public static final String TEXT_SIZE = "textSize";
        public static final String TEXT_SIZE_XPAN = "textSizeXpan";
        public static final String WITH_SHADOW = "withShadow";
        public static final String XPAN_MAX_SCALE = "xpanMaxScale";
        public static final String XPAN_MIN_SCALE = "xpanMinScale";
    }

    /* loaded from: classes11.dex */
    public @interface ElementPositionChild {
        public static final String BOTTOM_MARGIN = "bottomMargin";
        public static final String GRAVITY = "gravity";
        public static final String LAYOUT_GRAVITY = "layoutGravity";
        public static final String LAYOUT_GRAVITY_ENABLE = "layoutGravityEnable";
        public static final String LEFT_MARGIN = "leftMargin";
        public static final String RIGHT_MARGIN = "rightMargin";
        public static final String TOP_MARGIN = "topMargin";
    }

    /* loaded from: classes11.dex */
    public @interface ElementType {
        public static final int SHAPE = 0;
    }

    /* loaded from: classes11.dex */
    public @interface FontFileType {
        public static final int FONT_FILE_TYPE_OTF = 2;
        public static final int FONT_FILE_TYPE_TTC = 0;
        public static final int FONT_FILE_TYPE_TTF = 1;
    }

    /* loaded from: classes11.dex */
    public @interface FontType {
        public static final int FILE_NAME = 1;
        public static final int PATH = 0;
    }

    /* loaded from: classes11.dex */
    public @interface GradientOrientation {
        public static final int HORIZONTAL = 1;
        public static final int VERTICAL = 0;
    }

    /* loaded from: classes11.dex */
    public @interface GradientType {
        public static final int INVALID = -1;
        public static final int LINEAR = 0;
        public static final int RADIAL = 1;
        public static final int SEEP = 2;
    }

    /* loaded from: classes11.dex */
    public @interface LayoutType {
        public static final int FRAME_LAYOUT = 1;
        public static final int LINEAR_LAYOUT = 0;
    }

    /* loaded from: classes11.dex */
    public @interface Location {
        public static final String BOTTOM_HORIZONTAL_CENTER = "bottomHorCenter";
        public static final String CENTER = "center";
        public static final String HORIZONTAL_CENTER = "horCenter";
        public static final String LEFT_BOTTOM = "leftBottom";
        public static final String LEFT_TOP = "leftTop";
        public static final String LEFT_VERTICAL_CENTER = "leftVerticalCenter";
        public static final String RIGHT_BOTTOM = "rightBottom";
        public static final String RIGHT_TOP = "rightTop";
        public static final String RIGHT_VERTICAL_CENTER = "rightVerticalCenter";
        public static final String TOP_HORIZONTAL_CENTER = "topHorCenter";
        public static final String VERTICAL_CENTER = "verticalCenter";
    }

    /* loaded from: classes11.dex */
    public @interface OffsetChild {
        public static final String START_X = "startX";
        public static final String START_Y = "startY";
    }

    /* loaded from: classes11.dex */
    public @interface Orientation {
        public static final int HORIZONTAL = 0;
        public static final int VERTICAL = 1;
    }

    /* loaded from: classes11.dex */
    public @interface PositionChild {
        public static final String BORDER_X = "borderX";
        public static final String BORDER_Y = "borderY";
        public static final String GRAVITY = "gravity";
    }

    /* loaded from: classes11.dex */
    public @interface ResPath {
        public static final String PHOTO_RES_PATH = "/photo_watermark";
        public static final String VIDEO_RES_PATH = "/video_watermark";
    }

    /* loaded from: classes11.dex */
    public @interface ScaleType {
        public static final int CENTER = 0;
        public static final int CENTER_CROP = 1;
        public static final int CENTER_INSIDE = 2;
        public static final int FIT_CENTER = 3;
        public static final int FIT_END = 5;
        public static final int FIT_START = 4;
    }

    /* loaded from: classes11.dex */
    public @interface ShadowValues {
        public static final int RADIUS = 0;
        public static final int X = 1;
        public static final int Y = 2;
    }

    /* loaded from: classes11.dex */
    public @interface ShapeType {
        public static final String CIRCLE = "circle";
        public static final String RECTANGLE = "rectangle";
    }

    /* loaded from: classes11.dex */
    public @interface SizeChild {
        public static final String BOTTOM_MARGIN = "bottomMargin";
        public static final String LEFT_MARGIN = "leftMargin";
        public static final String RIGHT_MARGIN = "rightMargin";
        public static final String TOP_MARGIN = "topMargin";
    }

    /* loaded from: classes11.dex */
    public @interface TextSource {
        public static final int AI_MASTER_TEXT = 5;
        public static final int CONTENT = -1;
        public static final int CUSTOM = 6;
        public static final int FILTER = 7;
        public static final int LOCATION = 4;
        public static final int MARKET_NAME = 0;
        public static final int SHOT_INFO = 1;
        public static final int TIME = 3;
        public static final int TIME_LOCATION = 2;
    }

    /* loaded from: classes11.dex */
    public @interface TextSourceChild {
        public static final String APERTURE_TITLE = "ApertureTitle";
        public static final String APERTURE_VALUE = "ApertureValue";
        public static final String FL_TITLE = "FLTitle";
        public static final String F_TITLE = "FTitle";
        public static final String F_VALUE = "FValue";
        public static final String ISO_TITLE = "ISOTitle";
        public static final String ISO_VALUE = "ISOValue";
        public static final String LOWER_CASE_S_TITLE = "sTitle";
        public static final String MM_TITLE = "MMTitle";
        public static final String MM_VALUE = "MMValue";
        public static final String SHUTTER_TITLE = "ShutterTitle";
        public static final String S_TITLE = "STitle";
        public static final String S_VALUE = "SValue";
    }

    public MasterWatermarkJsonReader(@NonNull Context context, MasterWatermarkCustomParams masterWatermarkCustomParams, @NonNull JSONObject jSONObject) {
        try {
            String string = jSONObject.getString(STYLE_ID);
            this.mStyleId = string;
            masterWatermarkCustomParams.setStyleId(string);
            this.mBaseImageSize = jSONObject.getInt(BASE_IMAGE_SIZE);
            this.mSize = jSONObject.getJSONObject("size");
            this.mOffset = jSONObject.getJSONObject(IMAGE_OFFSET);
            this.mBitmapArray = jSONObject.getJSONArray(BITMAP);
            if (jSONObject.has("background")) {
                this.mBackground = jSONObject.getJSONObject("background");
            }
            masterWatermarkCustomParams.getYuvInfo().scaleRatio = MasterWatermarkElementProcessor.getWatermarkScale(context, masterWatermarkCustomParams.getYuvInfo(), this.mBaseImageSize);
        } catch (JSONException e) {
            m0c.d(TAG, "init error!", e);
        }
    }

    private void buildElementsExtendData(MasterWatermarkCustomParams masterWatermarkCustomParams, int i, ArrayList<byte[]> arrayList, int[] iArr) {
        if (i == 0) {
            masterWatermarkCustomParams.setElementExtInfosLeft(arrayList);
        } else if (i == 1) {
            masterWatermarkCustomParams.setElementExtInfosTop(arrayList);
        } else if (i == 2) {
            masterWatermarkCustomParams.setElementExtInfosRight(arrayList);
        } else if (i == 3) {
            masterWatermarkCustomParams.setElementExtInfosBottom(arrayList);
        } else if (i == 4) {
            masterWatermarkCustomParams.setElementExtInfosOverlay(arrayList);
            masterWatermarkCustomParams.setCompositeExtInfo(iArr);
        } else if (i == 5) {
            masterWatermarkCustomParams.setElementExtInfosBackground(arrayList);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$backgroundNeedSelectColor$0() {
        return "not read needSelectColor, so return false";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$processOverlayBorderXY$4(int i, Size size, double[] dArr) {
        return "processOverlayBorderXY overlayPosition: " + i + ", pictureSize: " + size + ", borderXYArray: " + Arrays.toString(dArr);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$traverseElements$2() {
        return "traverseElements, current layout is frameLayout.";
    }

    private void processBitmapBaseInfo(JSONObject jSONObject, JSONObject jSONObject2, LinearLayout linearLayout) {
        try {
            if (jSONObject.has("gravity")) {
                MasterWatermarkElementProcessor.setGravity(linearLayout, jSONObject.getString("gravity"));
            }
            if (jSONObject2.getInt("orientation") == 0) {
                linearLayout.setOrientation(0);
            } else {
                linearLayout.setOrientation(1);
            }
        } catch (JSONException e) {
            m0c.d(TAG, "processBitmapBaseInfo error!", e);
        }
    }

    private Size processBitmapSize(MasterWatermarkCustomParams masterWatermarkCustomParams, JSONObject jSONObject, ViewGroup viewGroup, int i, double d, boolean z) {
        Size size;
        int i2;
        int i3;
        ViewGroup.LayoutParams layoutParams;
        try {
            if (masterWatermarkCustomParams.getYuvInfo().isHasselbladXpanType()) {
                size = masterWatermarkCustomParams.getYuvInfo().mXpanCropSize;
            } else {
                size = masterWatermarkCustomParams.getYuvInfo().mPictureSize;
            }
            int i4 = jSONObject.getInt("width");
            if (i4 != -1) {
                i2 = MasterWatermarkElementProcessor.dp2Pixel(size, (double) i4, this.mBaseImageSize);
            } else if (4 == i) {
                i2 = size.getWidth() - ((int) (2.0d * d));
            } else if (jSONObject.has("rotation")) {
                i2 = size.getHeight();
            } else {
                i2 = size.getWidth();
            }
            int i5 = jSONObject.getInt("height");
            if (i5 == -1) {
                i3 = size.getHeight();
            } else {
                i3 = MasterWatermarkElementProcessor.dp2Pixel(size, (double) i5, this.mBaseImageSize);
            }
            if (jSONObject.has(BitmapChild.WIDTH_INCLUDE_MARGIN) && jSONObject.getBoolean(BitmapChild.WIDTH_INCLUDE_MARGIN)) {
                i2 = i2 + masterWatermarkCustomParams.getLeftMargin() + masterWatermarkCustomParams.getRightMargin();
            }
            if (jSONObject.has(BitmapChild.HEIGHT_INCLUDE_MARGIN) && jSONObject.getBoolean(BitmapChild.HEIGHT_INCLUDE_MARGIN)) {
                i3 = i3 + masterWatermarkCustomParams.getTopMargin() + masterWatermarkCustomParams.getBottomMargin();
            }
            if (!z) {
                layoutParams = new FrameLayout.LayoutParams(i2, i3);
            } else {
                layoutParams = new LinearLayout.LayoutParams(i2, i3);
            }
            viewGroup.setLayoutParams(layoutParams);
            m0c.c(TAG, "processBitmapSize bitmapWidth: " + i2 + ", bitmapHeight: " + i3 + ", pictureSize: " + size);
            return new Size(i2, i3);
        } catch (JSONException e) {
            m0c.d(TAG, "processBitmapSize error!", e);
            return new Size(0, 0);
        }
    }

    private double processBorderX(JSONObject jSONObject, MasterWatermarkCustomParams masterWatermarkCustomParams, int i) {
        try {
            double dp2Pixel = (double) MasterWatermarkElementProcessor.dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), jSONObject.getDouble(PositionChild.BORDER_X), this.mBaseImageSize);
            if (2 == i) {
                dp2Pixel += (double) masterWatermarkCustomParams.getYuvInfo().mPictureSize.getWidth();
            }
            if (masterWatermarkCustomParams.getYuvInfo().mImageStageType == 0) {
                return dp2Pixel;
            }
            return (double) gon.c((int) dp2Pixel);
        } catch (JSONException e) {
            m0c.d(TAG, "processBorderX error!", e);
            return 0.0d;
        }
    }

    private double processBorderY(JSONObject jSONObject, MasterWatermarkCustomParams masterWatermarkCustomParams, int i) {
        try {
            double dp2Pixel = (double) MasterWatermarkElementProcessor.dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), jSONObject.getDouble(PositionChild.BORDER_Y), this.mBaseImageSize);
            if (1 == i) {
                dp2Pixel += (double) masterWatermarkCustomParams.getYuvInfo().mPictureSize.getHeight();
            }
            if (masterWatermarkCustomParams.getYuvInfo().mImageStageType == 0) {
                return dp2Pixel;
            }
            return (double) gon.c((int) dp2Pixel);
        } catch (JSONException e) {
            m0c.d(TAG, "processBorderY error!", e);
            return 0.0d;
        }
    }

    private double[] processOverlayBorderXY(int i, double d, double d2, int i2, int i3, Size size) {
        double[] dArr = new double[2];
        dArr[0] = d;
        dArr[1] = d2;
        if (i != 0) {
            switch (i) {
                case 2:
                case 9:
                    dArr[0] = ((double) (size.getWidth() - i2)) / 2.0d;
                    dArr[1] = ((double) (size.getHeight() - i3)) / 2.0d;
                    break;
                case 3:
                case 7:
                    dArr[0] = ((double) (size.getWidth() - i2)) / 2.0d;
                    break;
                case 4:
                    dArr[0] = ((double) (size.getWidth() - i2)) - d;
                    dArr[1] = ((double) (size.getHeight() - i3)) - d2;
                    break;
                case 5:
                    dArr[0] = ((double) (size.getWidth() - i2)) - d;
                    break;
                case 6:
                case 8:
                    dArr[0] = ((double) (size.getWidth() - i2)) / 2.0d;
                    dArr[1] = ((double) (size.getHeight() - i3)) - d2;
                    break;
            }
        } else {
            dArr[1] = ((double) (size.getHeight() - i3)) - d2;
        }
        m0c.f(TAG, new Supplier(i, size, dArr) { // from class: com.oplus.aiunit.vision.vbc

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f11178a;
            public final /* synthetic */ Size b;
            public final /* synthetic */ double[] c;

            {
                this.f11178a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return MasterWatermarkJsonReader.a(this.f11178a, this.b, this.c);
            }
        });
        return dArr;
    }

    private void processRotation(MasterWatermarkCustomParams masterWatermarkCustomParams, JSONObject jSONObject, Bitmap bitmap, int i, boolean z) {
        try {
            if (jSONObject.has("rotation")) {
                int i2 = jSONObject.getInt("rotation");
                Matrix matrix = new Matrix();
                matrix.setRotate((float) i2);
                Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                masterWatermarkCustomParams.getBitmapList()[i] = createBitmap;
                separateToUpperDownList(masterWatermarkCustomParams, i, z, createBitmap);
                masterWatermarkCustomParams.getBitmapWidthList()[i] = createBitmap.getWidth();
                masterWatermarkCustomParams.getBitmapHeightList()[i] = createBitmap.getHeight();
                masterWatermarkCustomParams.setIsRotateStyle(true);
                bitmap.recycle();
                return;
            }
            masterWatermarkCustomParams.setIsRotateStyle(false);
            masterWatermarkCustomParams.getBitmapList()[i] = bitmap;
            separateToUpperDownList(masterWatermarkCustomParams, i, z, bitmap);
        } catch (JSONException e) {
            while (true) {
                m0c.d(TAG, "processRotation error!", e);
                return;
            }
        }
    }

    private static File searchForBackgroundYuvFile(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return null;
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                searchForBackgroundYuvFile(file2);
            } else {
                String lowerCase = file2.getName().toLowerCase();
                if (lowerCase.endsWith(".yuv") || lowerCase.endsWith(".jpg")) {
                    return file2;
                }
            }
        }
        return null;
    }

    private void separateToUpperDownList(MasterWatermarkCustomParams masterWatermarkCustomParams, int i, boolean z, Bitmap bitmap) {
        if (z) {
            masterWatermarkCustomParams.getDownBitmapList()[i] = bitmap;
        } else {
            masterWatermarkCustomParams.getUpperBitmapList()[i] = bitmap;
        }
    }

    private void traverseElements(Context context, MasterWatermarkCustomParams masterWatermarkCustomParams, JSONObject jSONObject, Size size) {
        String str;
        Exception e;
        boolean z;
        boolean z2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z3;
        ViewGroup viewGroup3;
        try {
            int i = jSONObject.getInt(BitmapChild.DIRECTION);
            if (jSONObject.has(BitmapChild.DRAW_FIRST)) {
                z = jSONObject.getBoolean(BitmapChild.DRAW_FIRST);
            } else {
                z = false;
            }
            if (!MasterWatermarkElementProcessor.producedGradientBackground(masterWatermarkCustomParams, jSONObject, size, i, this.mBaseImageSize)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("position");
                double processBorderX = processBorderX(jSONObject2, masterWatermarkCustomParams, i);
                double processBorderY = processBorderY(jSONObject2, masterWatermarkCustomParams, i);
                boolean startsWith = this.mStyleId.startsWith(INSPIRATIONPHOTO);
                m0c.b(TAG, new Supplier(startsWith) { // from class: com.oplus.aiunit.vision.tbc

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ boolean f10278a;

                    {
                        this.f10278a = r1;
                    }

                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return MasterWatermarkJsonReader.e(this.f10278a);
                    }
                });
                if (jSONObject.has("layout")) {
                    if (1 == jSONObject.getInt("layout")) {
                        viewGroup3 = new FrameLayout(context);
                        m0c.b(TAG, new jj4(1));
                        z3 = false;
                    } else {
                        viewGroup3 = new LinearLayout(context);
                        z3 = true;
                    }
                    z2 = z3;
                    viewGroup = viewGroup3;
                } else {
                    viewGroup = new LinearLayout(context);
                    z2 = true;
                }
                JSONObject jSONObject3 = this.mBackground;
                if (jSONObject3 != null && jSONObject3.has(Background.BACKGROUND_SYNC_BITMAP) && this.mBackground.getBoolean(Background.BACKGROUND_SYNC_BITMAP) && this.mBackground.getInt(Background.BACKGROUND_TYPE) == 0 && !startsWith) {
                    String string = this.mBackground.getString("color");
                    viewGroup.setBackgroundColor(Color.parseColor(string));
                    m0c.b(TAG, new Supplier(string) { // from class: com.oplus.aiunit.vision.ubc

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ String f10740a;

                        {
                            this.f10740a = r1;
                        }

                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return MasterWatermarkJsonReader.d(this.f10740a);
                        }
                    });
                }
                str = TAG;
                try {
                    Size processBitmapSize = processBitmapSize(masterWatermarkCustomParams, jSONObject, viewGroup, i, processBorderX, z2);
                    int width = processBitmapSize.getWidth();
                    int height = processBitmapSize.getHeight();
                    if (width > 0 && height > 0) {
                        if (z2) {
                            viewGroup2 = viewGroup;
                            processBitmapBaseInfo(jSONObject2, jSONObject, (LinearLayout) viewGroup2);
                        } else {
                            viewGroup2 = viewGroup;
                        }
                        ArrayList<byte[]> arrayList = new ArrayList<>();
                        int[] iArr = {-1, -1};
                        int i2 = 0;
                        for (JSONArray jSONArray = jSONObject.getJSONArray("elements"); i2 < jSONArray.length(); jSONArray = jSONArray) {
                            MasterWatermarkElementProcessor.processElement(context, masterWatermarkCustomParams, jSONArray.getJSONObject(i2), viewGroup2, this.mBaseImageSize, arrayList, jSONObject, z2);
                            i2++;
                            iArr = iArr;
                            arrayList = arrayList;
                            height = height;
                            viewGroup2 = viewGroup2;
                            width = width;
                        }
                        if (jSONObject.has(BitmapChild.COMPOSITE)) {
                            JSONObject jSONObject4 = jSONObject.getJSONObject(BitmapChild.COMPOSITE);
                            if (jSONObject4.has("textSize")) {
                                iArr[0] = jSONObject4.getInt("textSize");
                            }
                            if (jSONObject4.has("position")) {
                                int i3 = jSONObject4.getInt("position");
                                iArr[1] = i3;
                                double[] processOverlayBorderXY = processOverlayBorderXY(i3, processBorderX, processBorderY, width, height, masterWatermarkCustomParams.getYuvInfo().mPictureSize);
                                processBorderX = processOverlayBorderXY[0];
                                processBorderY = processOverlayBorderXY[1];
                            }
                        }
                        buildElementsExtendData(masterWatermarkCustomParams, i, arrayList, iArr);
                        masterWatermarkCustomParams.getBorderXList()[i] = (int) processBorderX;
                        masterWatermarkCustomParams.getBorderYList()[i] = (int) processBorderY;
                        masterWatermarkCustomParams.getBitmapWidthList()[i] = width;
                        masterWatermarkCustomParams.getBitmapHeightList()[i] = height;
                        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
                        viewGroup2.layout(0, 0, viewGroup2.getMeasuredWidth(), viewGroup2.getMeasuredHeight());
                        viewGroup2.draw(canvas);
                        if (masterWatermarkCustomParams.getYuvInfo().isVideoWaterMarkMirror) {
                            createBitmap = gon.g(createBitmap);
                        }
                        processRotation(masterWatermarkCustomParams, jSONObject, createBitmap, i, z);
                    }
                } catch (Exception e2) {
                    e = e2;
                    m0c.d(str, "traverseElements error!", e);
                }
            }
        } catch (Exception e3) {
            e = e3;
            str = TAG;
        }
    }

    public boolean backgroundNeedSelectColor(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.getBoolean(Background.BACKGROUND_NEED_SELECT_COLOR);
        } catch (JSONException unused) {
            m0c.b(TAG, new wbc());
            return false;
        }
    }

    public void readBackground(Context context, MasterWatermarkCustomParams masterWatermarkCustomParams) {
        String str;
        try {
            JSONObject jSONObject = this.mBackground;
            if (jSONObject != null) {
                int i = jSONObject.getInt(Background.BACKGROUND_TYPE);
                masterWatermarkCustomParams.setBackgroundType(i);
                if (i != 0) {
                    if (i == 1) {
                        if ("com.oplus.camera".equals(context.getPackageName())) {
                            boolean z = masterWatermarkCustomParams.getYuvInfo().afterRebuildChangeStyle;
                            StringBuilder sb = new StringBuilder("/photo_watermark");
                            if (z) {
                                str = "/" + masterWatermarkCustomParams.getYuvInfo().photoStyleId;
                            } else {
                                str = "";
                            }
                            sb.append(str);
                            String sb2 = sb.toString();
                            if (!masterWatermarkCustomParams.getYuvInfo().isCaptureModeType) {
                                sb2 = "/video_watermark";
                            }
                            String str2 = context.getFilesDir() + sb2;
                            if (masterWatermarkCustomParams.getYuvInfo().oTestPath != null) {
                                str2 = masterWatermarkCustomParams.getYuvInfo().oTestPath;
                            }
                            File searchForBackgroundYuvFile = searchForBackgroundYuvFile(new File(str2));
                            Log.d(TAG, "readBackground path: " + str2);
                            if (searchForBackgroundYuvFile != null) {
                                Log.d(TAG, "readBackground file: " + searchForBackgroundYuvFile.getAbsolutePath());
                                masterWatermarkCustomParams.setBackgroundPath(searchForBackgroundYuvFile.getAbsolutePath());
                                return;
                            }
                            return;
                        }
                        masterWatermarkCustomParams.setBackgroundPath(this.mBackground.getString(Background.BACKGROUND_PATH));
                    }
                } else if (backgroundNeedSelectColor(this.mBackground)) {
                    String str3 = masterWatermarkCustomParams.getYuvInfo().mCardColors;
                    if (TextUtils.isEmpty(str3) && masterWatermarkCustomParams.getYuvInfo().mColorSelectBitmap != null) {
                        str3 = gon.h(masterWatermarkCustomParams.getYuvInfo().mColorSelectBitmap, 1);
                    }
                    if (TextUtils.isEmpty(str3)) {
                        masterWatermarkCustomParams.setBackgroundColor(this.mBackground.getString("color"));
                    } else {
                        masterWatermarkCustomParams.setBackgroundColor(str3);
                    }
                } else {
                    masterWatermarkCustomParams.setBackgroundColor(this.mBackground.getString("color"));
                }
            }
        } catch (JSONException e) {
            m0c.d(TAG, "readOffsetScales error!", e);
        }
    }

    public void readOffsetScales(MasterWatermarkCustomParams masterWatermarkCustomParams) {
        try {
            masterWatermarkCustomParams.setStartX(MasterWatermarkElementProcessor.dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), this.mOffset.getDouble(OffsetChild.START_X), this.mBaseImageSize));
            masterWatermarkCustomParams.setStartY(MasterWatermarkElementProcessor.dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), this.mOffset.getDouble(OffsetChild.START_Y), this.mBaseImageSize));
        } catch (JSONException e) {
            m0c.d(TAG, "readOffsetScales error!", e);
        }
    }

    public void readSize(MasterWatermarkCustomParams masterWatermarkCustomParams) {
        try {
            masterWatermarkCustomParams.setLeftMargin(MasterWatermarkElementProcessor.dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), this.mSize.getDouble("leftMargin"), this.mBaseImageSize));
            masterWatermarkCustomParams.setTopMargin(MasterWatermarkElementProcessor.dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), this.mSize.getDouble("topMargin"), this.mBaseImageSize));
            masterWatermarkCustomParams.setRightMargin(MasterWatermarkElementProcessor.dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), this.mSize.getDouble("rightMargin"), this.mBaseImageSize));
            masterWatermarkCustomParams.setBottomMargin(MasterWatermarkElementProcessor.dp2Pixel(masterWatermarkCustomParams.getYuvInfo(), this.mSize.getDouble("bottomMargin"), this.mBaseImageSize));
        } catch (JSONException e) {
            m0c.d(TAG, "readSize error!", e);
        }
    }

    public void traverseBitmapArray(Context context, MasterWatermarkCustomParams masterWatermarkCustomParams, Size size) {
        for (int i = 0; i < this.mBitmapArray.length(); i++) {
            try {
                traverseElements(context, masterWatermarkCustomParams, this.mBitmapArray.getJSONObject(i), size);
            } catch (JSONException e) {
                m0c.d(TAG, "traverseBitmapArray error!", e);
                return;
            }
        }
    }
}
