package com.oplus.aiunit.vision.slot.picture;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.ghc;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.result.picture.ContourPointList;
import com.oplus.aiunit.vision.result.picture.ImageShape;
import com.oplus.aiunit.vision.result.picture.MattingResult;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: MattingInputSlot.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0003\u0011\u0012\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u001c\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot;", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "aiContext", "Lcom/oplus/aiunit/core/base/AIContext;", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "setUhdInputs", "", "mattingResultList", "", "Lcom/oplus/aiunit/vision/result/picture/MattingResult;", "uhdBitmap", "Landroid/graphics/Bitmap;", "setValue", "", "bitmap", "options", "Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$MattingOptions;", "Companion", "MattingOptions", "Threshold", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMattingInputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MattingInputSlot.kt\ncom/oplus/aiunit/vision/slot/picture/MattingInputSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
/* loaded from: classes7.dex */
public final class MattingInputSlot extends FrameInputSlot {
    public static final Companion Companion = new Companion(null);

    /* compiled from: MattingInputSlot.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: MattingInputSlot.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$MattingOptions;", "", EventType.EventAssociationExtra.THRESHOLD, "Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$Threshold;", "(Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$Threshold;)V", "getThreshold", "()Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$Threshold;", "setThreshold", "component1", "copy", "equals", "", "other", "hashCode", "", "toJson", "", "toString", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @Deprecated(message = "no need")
    @SourceDebugExtension({"SMAP\nMattingInputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MattingInputSlot.kt\ncom/oplus/aiunit/vision/slot/picture/MattingInputSlot$MattingOptions\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class MattingOptions {
        private Threshold threshold;

        public MattingOptions(Threshold threshold) {
            this.threshold = threshold;
        }

        public static /* synthetic */ MattingOptions copy$default(MattingOptions mattingOptions, Threshold threshold, int i, Object obj) {
            if ((i & 1) != 0) {
                threshold = mattingOptions.threshold;
            }
            return mattingOptions.copy(threshold);
        }

        public final Threshold component1() {
            return this.threshold;
        }

        public final MattingOptions copy(Threshold threshold) {
            return new MattingOptions(threshold);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof MattingOptions) && Intrinsics.areEqual(this.threshold, ((MattingOptions) obj).threshold)) {
                return true;
            }
            return false;
        }

        public final Threshold getThreshold() {
            return this.threshold;
        }

        public int hashCode() {
            Threshold threshold = this.threshold;
            if (threshold == null) {
                return 0;
            }
            return threshold.hashCode();
        }

        public final void setThreshold(Threshold threshold) {
            this.threshold = threshold;
        }

        public final String toJson() {
            JSONObject jSONObject = new JSONObject();
            Threshold threshold = this.threshold;
            if (threshold != null) {
                jSONObject.put(EventType.EventAssociationExtra.THRESHOLD, threshold.toJson());
            }
            String jSONObject2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
            return jSONObject2;
        }

        public String toString() {
            return "MattingOptions(threshold=" + this.threshold + ')';
        }
    }

    /* compiled from: MattingInputSlot.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\t\u0010\u0015\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$Threshold;", "", "minSide", "", "maxSide", "(II)V", "getMaxSide", "()I", "setMaxSide", "(I)V", "getMinSide", "setMinSide", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toJson", "", "toString", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Threshold {
        private int maxSide;
        private int minSide;

        public Threshold() {
            this(0, 0, 3, null);
        }

        public static /* synthetic */ Threshold copy$default(Threshold threshold, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = threshold.minSide;
            }
            if ((i3 & 2) != 0) {
                i2 = threshold.maxSide;
            }
            return threshold.copy(i, i2);
        }

        public final int component1() {
            return this.minSide;
        }

        public final int component2() {
            return this.maxSide;
        }

        public final Threshold copy(int i, int i2) {
            return new Threshold(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Threshold)) {
                return false;
            }
            Threshold threshold = (Threshold) obj;
            if (this.minSide == threshold.minSide && this.maxSide == threshold.maxSide) {
                return true;
            }
            return false;
        }

        public final int getMaxSide() {
            return this.maxSide;
        }

        public final int getMinSide() {
            return this.minSide;
        }

        public int hashCode() {
            return Integer.hashCode(this.maxSide) + (Integer.hashCode(this.minSide) * 31);
        }

        public final void setMaxSide(int i) {
            this.maxSide = i;
        }

        public final void setMinSide(int i) {
            this.minSide = i;
        }

        public final String toJson() {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("minSide", this.minSide);
            jSONObject.put("maxSide", this.maxSide);
            String jSONObject2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
            return jSONObject2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Threshold(minSide=");
            sb.append(this.minSide);
            sb.append(", maxSide=");
            return kj1.a(sb, this.maxSide, ')');
        }

        public Threshold(int i, int i2) {
            this.minSide = i;
            this.maxSide = i2;
        }

        public /* synthetic */ Threshold(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MattingInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public static /* synthetic */ int setValue$default(MattingInputSlot mattingInputSlot, Bitmap bitmap, MattingOptions mattingOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            mattingOptions = null;
        }
        return mattingInputSlot.setValue(bitmap, mattingOptions);
    }

    public final void setUhdInputs(List<MattingResult> list, Bitmap bitmap) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(list, "mattingResultList");
        if (list.isEmpty()) {
            AILog.d("MattingInputSlot", "input matting result is zero");
            return;
        }
        setCustomParam("uhd_mode", "1");
        setTargetBitmap(bitmap);
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        Iterator<MattingResult> it = list.iterator();
        int i = 0;
        while (true) {
            jSONObject = null;
            if (!it.hasNext()) {
                break;
            }
            MattingResult next = it.next();
            Bitmap bitmap2 = next.getBitmap();
            if (bitmap2 != null) {
                jSONArray.put(next.getBoxInfo().toJsonObject());
                ContourPointList contourPointList = next.getContourPointList();
                if (contourPointList != null) {
                    jSONObject = contourPointList.toJsonObject();
                }
                jSONArray2.put(jSONObject);
                i += bitmap2.getByteCount();
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("cropCoorList", jSONArray);
        jSONObject2.put("contourList", jSONArray2);
        ImageShape firstShape = list.get(0).getFirstShape();
        if (firstShape != null) {
            jSONObject = firstShape.toJsonObject();
        }
        jSONObject2.put("firstShape", jSONObject);
        setJsonSource(jSONObject2.toString());
        FrameUnit applyFrameUnit = getAIContext().applyFrameUnit(i);
        Intrinsics.checkNotNullExpressionValue(applyFrameUnit, "applyFrameUnit(...)");
        applyFrameUnit.setTag("input_1");
        applyFrameUnit.setFlag(1);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Bitmap bitmap3 = list.get(i2).getBitmap();
            if (bitmap3 != null) {
                setFragmentBitmap(applyFrameUnit, bitmap3, ghc.a("matting_list[", i2, ']'));
            }
        }
        addFrameUnit(applyFrameUnit);
    }

    @JvmOverloads
    public final int setValue(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return setValue$default(this, bitmap, null, 2, null);
    }

    @JvmOverloads
    public final int setValue(Bitmap bitmap, MattingOptions mattingOptions) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (mattingOptions != null) {
            setJsonSource(mattingOptions.toJson());
        }
        return setTargetBitmap(bitmap);
    }
}
