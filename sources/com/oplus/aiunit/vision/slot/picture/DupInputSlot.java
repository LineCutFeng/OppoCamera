package com.oplus.aiunit.vision.slot.picture;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DupInputSlot.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0003\u0010\u0011\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\u0006J4\u0010\b\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot;", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "aiContext", "Lcom/oplus/aiunit/core/base/AIContext;", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "getMaxBitmapSize", "", "getMaxUriSize", "setValue", "imageList", "", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupImage;", "featureList", "", "options", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions;", "Companion", "DupImage", "DupOptions", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDupInputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DupInputSlot.kt\ncom/oplus/aiunit/vision/slot/picture/DupInputSlot\n+ 2 DupInputSlot.kt\ncom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,181:1\n144#2:182\n1855#3:183\n1856#3:186\n13344#4,2:184\n*S KotlinDebug\n*F\n+ 1 DupInputSlot.kt\ncom/oplus/aiunit/vision/slot/picture/DupInputSlot\n*L\n76#1:182\n89#1:183\n89#1:186\n91#1:184,2\n*E\n"})
/* loaded from: classes7.dex */
public final class DupInputSlot extends FrameInputSlot {
    public static final Companion Companion = new Companion(null);

    /* compiled from: DupInputSlot.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$Companion;", "", "()V", "MAX_TRANS_BITMAP_SIZE", "", "MAX_TRANS_URI_SIZE", "PARAM_KEY_BITMAP_PREFIX", "", "TAG", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: DupInputSlot.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\b\u0018\u0000 %2\u00020\u0001:\u0002$%B/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0000J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J;\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\b\u0010\"\u001a\u00020#H\u0016R\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0010\"\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions;", "", "runType", "", "isAutoRecycle", "", "isAutoCompress", "compressWidth", "compressHeight", "(IZZII)V", "getCompressHeight", "()I", "setCompressHeight", "(I)V", "getCompressWidth", "setCompressWidth", "()Z", "setAutoCompress", "(Z)V", "setAutoRecycle", "getRunType", "setRunType", "applyParam", "Lcom/oplus/aiunit/core/ParamPackage;", "clone", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "Builder", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class DupOptions {
        public static final Companion Companion = new Companion(null);
        public static final int DEFAULT_COMPRESS_TARGET_HEIGHT = 640;
        public static final int DEFAULT_COMPRESS_TARGET_WIDTH = 480;
        public static final int DEFAULT_RUN_TYPE = 1;
        private static final String PARAM_KEY_AUTO_COMPRESS = "custom::near_dup_auto_compress";
        private static final String PARAM_KEY_AUTO_RECYCLE = "custom::near_dup_auto_recycle";
        private static final String PARAM_KEY_COMPRESS_HEIGHT = "custom::near_dup_compress_height";
        private static final String PARAM_KEY_COMPRESS_WIDTH = "custom::near_dup_compress_width";
        private static final String PARAM_KEY_RUN_TYPE = "custom::near_dup_run_type";
        private int compressHeight;
        private int compressWidth;
        private boolean isAutoCompress;
        private boolean isAutoRecycle;
        private int runType;

        /* compiled from: DupInputSlot.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0016\u001a\u00020\u0017R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions$Builder;", "", "()V", "compressHeight", "", "getCompressHeight", "()I", "setCompressHeight", "(I)V", "compressWidth", "getCompressWidth", "setCompressWidth", "isAutoCompress", "", "()Z", "setAutoCompress", "(Z)V", "isAutoRecycle", "setAutoRecycle", "runType", "getRunType", "setRunType", "build", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes7.dex */
        public static final class Builder {
            private boolean isAutoRecycle;
            private int runType = 1;
            private boolean isAutoCompress = true;
            private int compressWidth = 480;
            private int compressHeight = DupOptions.DEFAULT_COMPRESS_TARGET_HEIGHT;

            public final DupOptions build() {
                return new DupOptions(this.runType, this.isAutoRecycle, this.isAutoCompress, this.compressWidth, this.compressHeight, null);
            }

            public final int getCompressHeight() {
                return this.compressHeight;
            }

            public final int getCompressWidth() {
                return this.compressWidth;
            }

            public final int getRunType() {
                return this.runType;
            }

            public final boolean isAutoCompress() {
                return this.isAutoCompress;
            }

            public final boolean isAutoRecycle() {
                return this.isAutoRecycle;
            }

            public final void setAutoCompress(boolean z) {
                this.isAutoCompress = z;
            }

            public final void setAutoRecycle(boolean z) {
                this.isAutoRecycle = z;
            }

            public final void setCompressHeight(int i) {
                this.compressHeight = i;
            }

            public final void setCompressWidth(int i) {
                this.compressWidth = i;
            }

            public final void setRunType(int i) {
                this.runType = i;
            }
        }

        /* compiled from: DupInputSlot.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\r\u001a\u00020\u000e2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\bø\u0001\u0000R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bXT¢\u0006\u0002\n\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions$Companion;", "", "()V", "DEFAULT_COMPRESS_TARGET_HEIGHT", "", "DEFAULT_COMPRESS_TARGET_WIDTH", "DEFAULT_RUN_TYPE", "PARAM_KEY_AUTO_COMPRESS", "", "PARAM_KEY_AUTO_RECYCLE", "PARAM_KEY_COMPRESS_HEIGHT", "PARAM_KEY_COMPRESS_WIDTH", "PARAM_KEY_RUN_TYPE", "build", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions;", "block", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions$Builder;", "", "Lkotlin/ExtensionFunctionType;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes7.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            public final DupOptions build(Function1<? super Builder, Unit> function1) {
                Intrinsics.checkNotNullParameter(function1, "block");
                Builder builder = new Builder();
                function1.invoke(builder);
                return builder.build();
            }
        }

        public /* synthetic */ DupOptions(int i, boolean z, boolean z2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, z, z2, i2, i3);
        }

        @JvmStatic
        public static final DupOptions build(Function1<? super Builder, Unit> function1) {
            return Companion.build(function1);
        }

        public static /* synthetic */ DupOptions copy$default(DupOptions dupOptions, int i, boolean z, boolean z2, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = dupOptions.runType;
            }
            if ((i4 & 2) != 0) {
                z = dupOptions.isAutoRecycle;
            }
            if ((i4 & 4) != 0) {
                z2 = dupOptions.isAutoCompress;
            }
            if ((i4 & 8) != 0) {
                i2 = dupOptions.compressWidth;
            }
            if ((i4 & 16) != 0) {
                i3 = dupOptions.compressHeight;
            }
            return dupOptions.copy(i, z, z2, i2, i3);
        }

        public final ParamPackage applyParam() {
            ParamPackage paramPackage = new ParamPackage();
            paramPackage.setParam(PARAM_KEY_RUN_TYPE, Integer.valueOf(this.runType));
            paramPackage.setParam(PARAM_KEY_AUTO_RECYCLE, Boolean.valueOf(this.isAutoRecycle));
            paramPackage.setParam(PARAM_KEY_AUTO_COMPRESS, Boolean.valueOf(this.isAutoCompress));
            paramPackage.setParam(PARAM_KEY_COMPRESS_WIDTH, Integer.valueOf(this.compressWidth));
            paramPackage.setParam(PARAM_KEY_COMPRESS_HEIGHT, Integer.valueOf(this.compressHeight));
            return paramPackage;
        }

        public final DupOptions clone() {
            return copy$default(this, 0, false, false, 0, 0, 31, null);
        }

        public final int component1() {
            return this.runType;
        }

        public final boolean component2() {
            return this.isAutoRecycle;
        }

        public final boolean component3() {
            return this.isAutoCompress;
        }

        public final int component4() {
            return this.compressWidth;
        }

        public final int component5() {
            return this.compressHeight;
        }

        public final DupOptions copy(int i, boolean z, boolean z2, int i2, int i3) {
            return new DupOptions(i, z, z2, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DupOptions)) {
                return false;
            }
            DupOptions dupOptions = (DupOptions) obj;
            if (this.runType == dupOptions.runType && this.isAutoRecycle == dupOptions.isAutoRecycle && this.isAutoCompress == dupOptions.isAutoCompress && this.compressWidth == dupOptions.compressWidth && this.compressHeight == dupOptions.compressHeight) {
                return true;
            }
            return false;
        }

        public final int getCompressHeight() {
            return this.compressHeight;
        }

        public final int getCompressWidth() {
            return this.compressWidth;
        }

        public final int getRunType() {
            return this.runType;
        }

        public int hashCode() {
            return Integer.hashCode(this.compressHeight) + l65.a(this.compressWidth, rd5.a(this.isAutoCompress, rd5.a(this.isAutoRecycle, Integer.hashCode(this.runType) * 31, 31), 31), 31);
        }

        public final boolean isAutoCompress() {
            return this.isAutoCompress;
        }

        public final boolean isAutoRecycle() {
            return this.isAutoRecycle;
        }

        public final void setAutoCompress(boolean z) {
            this.isAutoCompress = z;
        }

        public final void setAutoRecycle(boolean z) {
            this.isAutoRecycle = z;
        }

        public final void setCompressHeight(int i) {
            this.compressHeight = i;
        }

        public final void setCompressWidth(int i) {
            this.compressWidth = i;
        }

        public final void setRunType(int i) {
            this.runType = i;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("DupOptions[runType: ");
            sb.append(this.runType);
            sb.append(", isAutoRecycle: ");
            sb.append(this.isAutoRecycle);
            sb.append("isAutoCompress: ");
            sb.append(this.isAutoCompress);
            sb.append("compressWidth: ");
            sb.append(this.compressWidth);
            sb.append("compressHeight: ");
            return kj1.a(sb, this.compressHeight, ']');
        }

        private DupOptions(int i, boolean z, boolean z2, int i2, int i3) {
            this.runType = i;
            this.isAutoRecycle = z;
            this.isAutoCompress = z2;
            this.compressWidth = i2;
            this.compressHeight = i3;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DupInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.slot.picture.DupInputSlot */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ int setValue$default(DupInputSlot dupInputSlot, List list, List list2, DupOptions dupOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = null;
        }
        if ((i & 4) != 0) {
            dupOptions = null;
        }
        return dupInputSlot.setValue(list, list2, dupOptions);
    }

    public final int getMaxBitmapSize() {
        return 5;
    }

    public final int getMaxUriSize() {
        return Integer.MAX_VALUE;
    }

    @JvmOverloads
    public final int setValue(List<DupImage> list) {
        Intrinsics.checkNotNullParameter(list, "imageList");
        return setValue$default(this, list, null, null, 6, null);
    }

    @JvmOverloads
    public final int setValue(List<DupImage> list, List<float[]> list2) {
        Intrinsics.checkNotNullParameter(list, "imageList");
        return setValue$default(this, list, list2, null, 4, null);
    }

    @JvmOverloads
    public final int setValue(List<DupImage> list, List<float[]> list2, DupOptions dupOptions) {
        Intrinsics.checkNotNullParameter(list, "imageList");
        cleanExistFrameUnit();
        if (list.isEmpty()) {
            return transErrorCode(-1).value();
        }
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        Iterator<DupImage> it = list.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (it.hasNext()) {
                int i3 = i + 1;
                DupImage next = it.next();
                if (next.getUri() == null && next.getBitmap() == null) {
                    if (list2 != null && !list2.isEmpty()) {
                        z = false;
                    }
                    if (z) {
                        return transErrorCode(-1).value();
                    }
                }
                if (next.getUri() != null) {
                    if (i < getMaxUriSize()) {
                        jSONArray2.put(next.getUri());
                    }
                } else if (next.getBitmap() != null && i < getMaxBitmapSize()) {
                    i2++;
                    ParamPackage customParam = getCustomParam();
                    if (customParam != null) {
                        customParam.setParam("custom::dup_bitmap_" + next.getTag(), new IBitmap.Stub(next) { // from class: com.oplus.aiunit.vision.slot.picture.DupInputSlot$setValue$1
                            final /* synthetic */ DupInputSlot.DupImage $image;

                            {
                                this.$image = r1;
                            }

                            @Override // com.oplus.aiunit.core.data.IBitmap
                            public Bitmap getBitmap() {
                                Bitmap bitmap = this.$image.getBitmap();
                                Intrinsics.checkNotNull(bitmap);
                                return bitmap;
                            }
                        });
                    }
                }
                jSONArray.put(next.getTag());
                i = i3;
            } else {
                JSONObject jSONObject = new JSONObject();
                if (dupOptions == null) {
                    DupOptions.Companion companion = DupOptions.Companion;
                    dupOptions = new DupOptions.Builder().build();
                }
                jSONObject.put("runType", dupOptions.getRunType());
                jSONObject.put("isAutoRecycle", dupOptions.isAutoRecycle());
                jSONObject.put("isAutoCompress", dupOptions.isAutoCompress());
                jSONObject.put("compressWidth", dupOptions.getCompressWidth());
                jSONObject.put("compressHeight", dupOptions.getCompressHeight());
                jSONObject.put("tagList", jSONArray);
                if (jSONArray2.length() > 0) {
                    jSONObject.put("uriList", jSONArray2);
                }
                if (list2 != null && !list2.isEmpty()) {
                    z = false;
                }
                if (!z) {
                    JSONArray jSONArray3 = new JSONArray();
                    for (float[] fArr : list2) {
                        JSONArray jSONArray4 = new JSONArray();
                        for (float f : fArr) {
                            jSONArray4.put((double) f);
                        }
                        jSONArray3.put(jSONArray4);
                    }
                    jSONObject.putOpt("featureList", jSONArray3);
                }
                StringBuilder sb = new StringBuilder("setValue. [tag-");
                sb.append(jSONArray.length());
                sb.append(", uri-");
                sb.append(jSONArray2.length());
                sb.append(", bitmap-");
                sb.append(i2);
                sb.append(", feature-");
                sb.append(list2 != null ? Integer.valueOf(list2.size()) : null);
                sb.append(']');
                AILog.d("DupInputSlot", sb.toString());
                setJsonSource(jSONObject.toString());
                return transErrorCode(0).value();
            }
        }
    }

    /* compiled from: DupInputSlot.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\b\u0010\u001b\u001a\u00020\u0003H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupImage;", "", TriggerEvent.NOTIFICATION_TAG, "", "uri", "bitmap", "Landroid/graphics/Bitmap;", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", "(Landroid/graphics/Bitmap;)V", "getTag", "()Ljava/lang/String;", "setTag", "(Ljava/lang/String;)V", "getUri", "setUri", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class DupImage {
        private Bitmap bitmap;
        private String tag;
        private String uri;

        public DupImage(String str, String str2, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
            this.tag = str;
            this.uri = str2;
            this.bitmap = bitmap;
        }

        public static /* synthetic */ DupImage copy$default(DupImage dupImage, String str, String str2, Bitmap bitmap, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dupImage.tag;
            }
            if ((i & 2) != 0) {
                str2 = dupImage.uri;
            }
            if ((i & 4) != 0) {
                bitmap = dupImage.bitmap;
            }
            return dupImage.copy(str, str2, bitmap);
        }

        public final String component1() {
            return this.tag;
        }

        public final String component2() {
            return this.uri;
        }

        public final Bitmap component3() {
            return this.bitmap;
        }

        public final DupImage copy(String str, String str2, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
            return new DupImage(str, str2, bitmap);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DupImage)) {
                return false;
            }
            DupImage dupImage = (DupImage) obj;
            if (Intrinsics.areEqual(this.tag, dupImage.tag) && Intrinsics.areEqual(this.uri, dupImage.uri) && Intrinsics.areEqual(this.bitmap, dupImage.bitmap)) {
                return true;
            }
            return false;
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getUri() {
            return this.uri;
        }

        public int hashCode() {
            int i;
            int hashCode = this.tag.hashCode() * 31;
            String str = this.uri;
            int i2 = 0;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i3 = (hashCode + i) * 31;
            Bitmap bitmap = this.bitmap;
            if (bitmap != null) {
                i2 = bitmap.hashCode();
            }
            return i3 + i2;
        }

        public final void setBitmap(Bitmap bitmap) {
            this.bitmap = bitmap;
        }

        public final void setTag(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.tag = str;
        }

        public final void setUri(String str) {
            this.uri = str;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("DupImage[");
            sb.append(this.tag);
            sb.append(", ");
            return q15.a(sb, this.uri, ']');
        }

        public /* synthetic */ DupImage(String str, String str2, Bitmap bitmap, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bitmap);
        }
    }
}
