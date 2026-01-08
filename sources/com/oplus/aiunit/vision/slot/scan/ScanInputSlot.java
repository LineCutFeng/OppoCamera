package com.oplus.aiunit.vision.slot.scan;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.protocol.common.ImageFormat;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.result.scan.CodeFormat;
import com.oplus.aiunit.vision.vm2;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ScanInputSlot.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0002\u0013\u0014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u001c\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J4\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "aiContext", "Lcom/oplus/aiunit/core/base/AIContext;", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "clearTrack", "", "setValue", "", "bitmap", "Landroid/graphics/Bitmap;", "scanOptions", "Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions;", "byteArray", "", "width", "height", "format", "Lcom/oplus/aiunit/core/protocol/common/ImageFormat;", "Companion", "ScanOptions", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanInputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanInputSlot.kt\ncom/oplus/aiunit/vision/slot/scan/ScanInputSlot\n+ 2 ScanInputSlot.kt\ncom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions$Companion\n*L\n1#1,146:1\n96#2:147\n96#2:148\n96#2:149\n*S KotlinDebug\n*F\n+ 1 ScanInputSlot.kt\ncom/oplus/aiunit/vision/slot/scan/ScanInputSlot\n*L\n34#1:147\n50#1:148\n56#1:149\n*E\n"})
/* loaded from: classes7.dex */
public final class ScanInputSlot extends BitmapInputSlot {
    public static final Companion Companion = new Companion(null);

    /* compiled from: ScanInputSlot.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: ScanInputSlot.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\b\b\u0018\u0000 C2\u00020\u0001:\u0002BCBW\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0002\u0010\u0011J\u0006\u0010/\u001a\u000200J\u0006\u00101\u001a\u00020\u0000J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u000bHÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\t\u00108\u001a\u00020\u000bHÆ\u0003J\t\u00109\u001a\u00020\u000bHÆ\u0003J\t\u0010:\u001a\u00020\u000bHÆ\u0003J\t\u0010;\u001a\u00020\u000fHÆ\u0003Jm\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000bHÆ\u0001J\u0013\u0010=\u001a\u00020\u000b2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0003HÖ\u0001J\b\u0010@\u001a\u00020AH\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\f\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\r\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001a\u0010\u0010\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u0019R\u001a\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\b\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*¨\u0006D"}, d2 = {"Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions;", "", "runType", "", "screenWidth", "screenHeight", "codeFormat", "Lcom/oplus/aiunit/vision/result/scan/CodeFormat;", "rect", "Landroid/graphics/Rect;", "isReturnImage", "", "enableTrack", "forceDetect", "point", "Landroid/graphics/Point;", "optimizeTrack", "(IIILcom/oplus/aiunit/vision/result/scan/CodeFormat;Landroid/graphics/Rect;ZZZLandroid/graphics/Point;Z)V", "getCodeFormat", "()Lcom/oplus/aiunit/vision/result/scan/CodeFormat;", "setCodeFormat", "(Lcom/oplus/aiunit/vision/result/scan/CodeFormat;)V", "getEnableTrack", "()Z", "setEnableTrack", "(Z)V", "getForceDetect", "setForceDetect", "setReturnImage", "getOptimizeTrack", "setOptimizeTrack", "getPoint", "()Landroid/graphics/Point;", "setPoint", "(Landroid/graphics/Point;)V", "getRect", "()Landroid/graphics/Rect;", "setRect", "(Landroid/graphics/Rect;)V", "getRunType", "()I", "setRunType", "(I)V", "getScreenHeight", "setScreenHeight", "getScreenWidth", "setScreenWidth", "applyParam", "Lcom/oplus/aiunit/core/ParamPackage;", "clone", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "Builder", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class ScanOptions {
        public static final Companion Companion = new Companion(null);
        private static final String PARAM_KEY_CODE_FORMAT = "custom::code_format";
        private static final String PARAM_KEY_ENABLE_TRACK = "custom::enable_track";
        private static final String PARAM_KEY_FORCE_DETECT = "custom::force_detect";
        private static final String PARAM_KEY_POINT_X = "custom::point_x";
        private static final String PARAM_KEY_POINT_Y = "custom::point_y";
        private static final String PARAM_KEY_RECT_BOTTOM = "custom::rect_bottom";
        private static final String PARAM_KEY_RECT_LEFT = "custom::rect_left";
        private static final String PARAM_KEY_RECT_RIGHT = "custom::rect_right";
        private static final String PARAM_KEY_RECT_TOP = "custom::rect_top";
        private static final String PARAM_KEY_RETURN_IMAGE = "custom::is_return_image";
        private static final String PARAM_KEY_SCAN_RUN_TYPE = "custom::scan_run_type";
        public static final String PARAM_KEY_SCREEN_HEIGHT = "custom::screen_height";
        public static final String PARAM_KEY_SCREEN_WIDTH = "custom::screen_width";
        public static final int RUN_TYPE_CLEAR_TRACK = 3;
        public static final int RUN_TYPE_DECODE = 2;
        public static final int RUN_TYPE_DEFAULT = 0;
        public static final int RUN_TYPE_DETECT = 1;
        private CodeFormat codeFormat;
        private boolean enableTrack;
        private boolean forceDetect;
        private boolean isReturnImage;
        private boolean optimizeTrack;
        private Point point;
        private Rect rect;
        private int runType;
        private int screenHeight;
        private int screenWidth;

        /* compiled from: ScanInputSlot.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010/\u001a\u000200R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0017\u001a\u00020\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020$X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\u001a\u0010,\u001a\u00020$X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions$Builder;", "", "()V", "codeFormat", "Lcom/oplus/aiunit/vision/result/scan/CodeFormat;", "getCodeFormat", "()Lcom/oplus/aiunit/vision/result/scan/CodeFormat;", "setCodeFormat", "(Lcom/oplus/aiunit/vision/result/scan/CodeFormat;)V", "enableTrack", "", "getEnableTrack", "()Z", "setEnableTrack", "(Z)V", "forceDetect", "getForceDetect", "setForceDetect", "isReturnImage", "setReturnImage", "optimizeTrack", "getOptimizeTrack", "setOptimizeTrack", "point", "Landroid/graphics/Point;", "getPoint", "()Landroid/graphics/Point;", "setPoint", "(Landroid/graphics/Point;)V", "rect", "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "setRect", "(Landroid/graphics/Rect;)V", "runType", "", "getRunType", "()I", "setRunType", "(I)V", "screenHeight", "getScreenHeight", "setScreenHeight", "screenWidth", "getScreenWidth", "setScreenWidth", "build", "Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes7.dex */
        public static final class Builder {
            private boolean enableTrack;
            private boolean forceDetect;
            private boolean isReturnImage;
            private int runType;
            private int screenHeight;
            private int screenWidth;
            private CodeFormat codeFormat = CodeFormat.QR_CODE;
            private Rect rect = new Rect();
            private Point point = new Point();
            private boolean optimizeTrack = true;

            public final ScanOptions build() {
                return new ScanOptions(this.runType, this.screenWidth, this.screenHeight, this.codeFormat, this.rect, this.isReturnImage, this.enableTrack, this.forceDetect, this.point, this.optimizeTrack, null);
            }

            public final CodeFormat getCodeFormat() {
                return this.codeFormat;
            }

            public final boolean getEnableTrack() {
                return this.enableTrack;
            }

            public final boolean getForceDetect() {
                return this.forceDetect;
            }

            public final boolean getOptimizeTrack() {
                return this.optimizeTrack;
            }

            public final Point getPoint() {
                return this.point;
            }

            public final Rect getRect() {
                return this.rect;
            }

            public final int getRunType() {
                return this.runType;
            }

            public final int getScreenHeight() {
                return this.screenHeight;
            }

            public final int getScreenWidth() {
                return this.screenWidth;
            }

            public final boolean isReturnImage() {
                return this.isReturnImage;
            }

            public final void setCodeFormat(CodeFormat codeFormat) {
                Intrinsics.checkNotNullParameter(codeFormat, "<set-?>");
                this.codeFormat = codeFormat;
            }

            public final void setEnableTrack(boolean z) {
                this.enableTrack = z;
            }

            public final void setForceDetect(boolean z) {
                this.forceDetect = z;
            }

            public final void setOptimizeTrack(boolean z) {
                this.optimizeTrack = z;
            }

            public final void setPoint(Point point) {
                Intrinsics.checkNotNullParameter(point, "<set-?>");
                this.point = point;
            }

            public final void setRect(Rect rect) {
                Intrinsics.checkNotNullParameter(rect, "<set-?>");
                this.rect = rect;
            }

            public final void setReturnImage(boolean z) {
                this.isReturnImage = z;
            }

            public final void setRunType(int i) {
                this.runType = i;
            }

            public final void setScreenHeight(int i) {
                this.screenHeight = i;
            }

            public final void setScreenWidth(int i) {
                this.screenWidth = i;
            }
        }

        /* compiled from: ScanInputSlot.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0016\u001a\u00020\u00172\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\bø\u0001\u0000R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions$Companion;", "", "()V", "PARAM_KEY_CODE_FORMAT", "", "PARAM_KEY_ENABLE_TRACK", "PARAM_KEY_FORCE_DETECT", "PARAM_KEY_POINT_X", "PARAM_KEY_POINT_Y", "PARAM_KEY_RECT_BOTTOM", "PARAM_KEY_RECT_LEFT", "PARAM_KEY_RECT_RIGHT", "PARAM_KEY_RECT_TOP", "PARAM_KEY_RETURN_IMAGE", "PARAM_KEY_SCAN_RUN_TYPE", "PARAM_KEY_SCREEN_HEIGHT", "PARAM_KEY_SCREEN_WIDTH", "RUN_TYPE_CLEAR_TRACK", "", "RUN_TYPE_DECODE", "RUN_TYPE_DEFAULT", "RUN_TYPE_DETECT", "build", "Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions;", "block", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions$Builder;", "", "Lkotlin/ExtensionFunctionType;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes7.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            public final ScanOptions build(Function1<? super Builder, Unit> function1) {
                Intrinsics.checkNotNullParameter(function1, "block");
                Builder builder = new Builder();
                function1.invoke(builder);
                return builder.build();
            }
        }

        public /* synthetic */ ScanOptions(int i, int i2, int i3, CodeFormat codeFormat, Rect rect, boolean z, boolean z2, boolean z3, Point point, boolean z4, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, i3, codeFormat, rect, z, z2, z3, point, z4);
        }

        @JvmStatic
        public static final ScanOptions build(Function1<? super Builder, Unit> function1) {
            return Companion.build(function1);
        }

        public static /* synthetic */ ScanOptions copy$default(ScanOptions scanOptions, int i, int i2, int i3, CodeFormat codeFormat, Rect rect, boolean z, boolean z2, boolean z3, Point point, boolean z4, int i4, Object obj) {
            return scanOptions.copy((i4 & 1) != 0 ? scanOptions.runType : i, (i4 & 2) != 0 ? scanOptions.screenWidth : i2, (i4 & 4) != 0 ? scanOptions.screenHeight : i3, (i4 & 8) != 0 ? scanOptions.codeFormat : codeFormat, (i4 & 16) != 0 ? scanOptions.rect : rect, (i4 & 32) != 0 ? scanOptions.isReturnImage : z, (i4 & 64) != 0 ? scanOptions.enableTrack : z2, (i4 & 128) != 0 ? scanOptions.forceDetect : z3, (i4 & 256) != 0 ? scanOptions.point : point, (i4 & 512) != 0 ? scanOptions.optimizeTrack : z4);
        }

        public final ParamPackage applyParam() {
            ParamPackage paramPackage = new ParamPackage();
            paramPackage.setParam(PARAM_KEY_SCAN_RUN_TYPE, Integer.valueOf(this.runType));
            paramPackage.setParam(PARAM_KEY_SCREEN_WIDTH, Integer.valueOf(this.screenWidth));
            paramPackage.setParam(PARAM_KEY_SCREEN_HEIGHT, Integer.valueOf(this.screenHeight));
            paramPackage.setParam(PARAM_KEY_CODE_FORMAT, Integer.valueOf(this.codeFormat.getFormat()));
            paramPackage.setParam(PARAM_KEY_RECT_LEFT, Integer.valueOf(this.rect.left));
            paramPackage.setParam(PARAM_KEY_RECT_TOP, Integer.valueOf(this.rect.top));
            paramPackage.setParam(PARAM_KEY_RECT_RIGHT, Integer.valueOf(this.rect.right));
            paramPackage.setParam(PARAM_KEY_RECT_BOTTOM, Integer.valueOf(this.rect.bottom));
            paramPackage.setParam(PARAM_KEY_RETURN_IMAGE, Boolean.valueOf(this.isReturnImage));
            paramPackage.setParam(PARAM_KEY_ENABLE_TRACK, Boolean.valueOf(this.enableTrack));
            paramPackage.setParam(PARAM_KEY_FORCE_DETECT, Boolean.valueOf(this.forceDetect));
            paramPackage.setParam(PARAM_KEY_POINT_X, Integer.valueOf(this.point.x));
            paramPackage.setParam(PARAM_KEY_POINT_Y, Integer.valueOf(this.point.y));
            return paramPackage;
        }

        public final ScanOptions clone() {
            return copy$default(this, 0, 0, 0, null, null, false, false, false, null, false, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES, null);
        }

        public final int component1() {
            return this.runType;
        }

        public final boolean component10() {
            return this.optimizeTrack;
        }

        public final int component2() {
            return this.screenWidth;
        }

        public final int component3() {
            return this.screenHeight;
        }

        public final CodeFormat component4() {
            return this.codeFormat;
        }

        public final Rect component5() {
            return this.rect;
        }

        public final boolean component6() {
            return this.isReturnImage;
        }

        public final boolean component7() {
            return this.enableTrack;
        }

        public final boolean component8() {
            return this.forceDetect;
        }

        public final Point component9() {
            return this.point;
        }

        public final ScanOptions copy(int i, int i2, int i3, CodeFormat codeFormat, Rect rect, boolean z, boolean z2, boolean z3, Point point, boolean z4) {
            Intrinsics.checkNotNullParameter(codeFormat, "codeFormat");
            Intrinsics.checkNotNullParameter(rect, "rect");
            Intrinsics.checkNotNullParameter(point, "point");
            return new ScanOptions(i, i2, i3, codeFormat, rect, z, z2, z3, point, z4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ScanOptions)) {
                return false;
            }
            ScanOptions scanOptions = (ScanOptions) obj;
            if (this.runType == scanOptions.runType && this.screenWidth == scanOptions.screenWidth && this.screenHeight == scanOptions.screenHeight && this.codeFormat == scanOptions.codeFormat && Intrinsics.areEqual(this.rect, scanOptions.rect) && this.isReturnImage == scanOptions.isReturnImage && this.enableTrack == scanOptions.enableTrack && this.forceDetect == scanOptions.forceDetect && Intrinsics.areEqual(this.point, scanOptions.point) && this.optimizeTrack == scanOptions.optimizeTrack) {
                return true;
            }
            return false;
        }

        public final CodeFormat getCodeFormat() {
            return this.codeFormat;
        }

        public final boolean getEnableTrack() {
            return this.enableTrack;
        }

        public final boolean getForceDetect() {
            return this.forceDetect;
        }

        public final boolean getOptimizeTrack() {
            return this.optimizeTrack;
        }

        public final Point getPoint() {
            return this.point;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final int getRunType() {
            return this.runType;
        }

        public final int getScreenHeight() {
            return this.screenHeight;
        }

        public final int getScreenWidth() {
            return this.screenWidth;
        }

        public int hashCode() {
            int a2 = l65.a(this.screenHeight, l65.a(this.screenWidth, Integer.hashCode(this.runType) * 31, 31), 31);
            int a3 = rd5.a(this.forceDetect, rd5.a(this.enableTrack, rd5.a(this.isReturnImage, vm2.a(this.rect, (this.codeFormat.hashCode() + a2) * 31, 31), 31), 31), 31);
            return Boolean.hashCode(this.optimizeTrack) + ((this.point.hashCode() + a3) * 31);
        }

        public final boolean isReturnImage() {
            return this.isReturnImage;
        }

        public final void setCodeFormat(CodeFormat codeFormat) {
            Intrinsics.checkNotNullParameter(codeFormat, "<set-?>");
            this.codeFormat = codeFormat;
        }

        public final void setEnableTrack(boolean z) {
            this.enableTrack = z;
        }

        public final void setForceDetect(boolean z) {
            this.forceDetect = z;
        }

        public final void setOptimizeTrack(boolean z) {
            this.optimizeTrack = z;
        }

        public final void setPoint(Point point) {
            Intrinsics.checkNotNullParameter(point, "<set-?>");
            this.point = point;
        }

        public final void setRect(Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "<set-?>");
            this.rect = rect;
        }

        public final void setReturnImage(boolean z) {
            this.isReturnImage = z;
        }

        public final void setRunType(int i) {
            this.runType = i;
        }

        public final void setScreenHeight(int i) {
            this.screenHeight = i;
        }

        public final void setScreenWidth(int i) {
            this.screenWidth = i;
        }

        public String toString() {
            return "DupOptions[runType: " + this.runType + ", screenWidth: " + this.screenWidth + "screenHeight: " + this.screenHeight + "codeFormat: " + this.codeFormat + "rect: " + this.rect + ']';
        }

        private ScanOptions(int i, int i2, int i3, CodeFormat codeFormat, Rect rect, boolean z, boolean z2, boolean z3, Point point, boolean z4) {
            this.runType = i;
            this.screenWidth = i2;
            this.screenHeight = i3;
            this.codeFormat = codeFormat;
            this.rect = rect;
            this.isReturnImage = z;
            this.enableTrack = z2;
            this.forceDetect = z3;
            this.point = point;
            this.optimizeTrack = z4;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ScanInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public static /* synthetic */ int setValue$default(ScanInputSlot scanInputSlot, Bitmap bitmap, ScanOptions scanOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            scanOptions = null;
        }
        return scanInputSlot.setValue(bitmap, scanOptions);
    }

    public final void clearTrack() {
        ScanOptions.Companion companion = ScanOptions.Companion;
        ScanOptions.Builder builder = new ScanOptions.Builder();
        builder.setRunType(3);
        getCustomParam().mergeParam(builder.build().applyParam());
    }

    @JvmOverloads
    public final int setValue(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return setValue$default(this, bitmap, null, 2, null);
    }

    public static /* synthetic */ int setValue$default(ScanInputSlot scanInputSlot, byte[] bArr, int i, int i2, ImageFormat imageFormat, ScanOptions scanOptions, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            scanOptions = null;
        }
        return scanInputSlot.setValue(bArr, i, i2, imageFormat, scanOptions);
    }

    @JvmOverloads
    public final int setValue(byte[] bArr, int i, int i2, ImageFormat imageFormat) {
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        Intrinsics.checkNotNullParameter(imageFormat, "format");
        return setValue$default(this, bArr, i, i2, imageFormat, null, 16, null);
    }

    @JvmOverloads
    public final int setValue(Bitmap bitmap, ScanOptions scanOptions) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (scanOptions == null) {
            ScanOptions.Companion companion = ScanOptions.Companion;
            scanOptions = new ScanOptions.Builder().build();
        }
        getCustomParam().mergeParam(scanOptions.applyParam());
        return setValue(bitmap, false);
    }

    @JvmOverloads
    public final int setValue(byte[] bArr, int i, int i2, ImageFormat imageFormat, ScanOptions scanOptions) {
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        Intrinsics.checkNotNullParameter(imageFormat, "format");
        if (bArr.length == 0) {
            return transErrorCode(-1).value();
        }
        if (scanOptions == null) {
            ScanOptions.Companion companion = ScanOptions.Companion;
            scanOptions = new ScanOptions.Builder().build();
        }
        getCustomParam().mergeParam(scanOptions.applyParam());
        return setTargetData(bArr, i, i2, imageFormat);
    }
}
