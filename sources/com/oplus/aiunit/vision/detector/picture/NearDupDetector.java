package com.oplus.aiunit.vision.detector.picture;

import android.content.Context;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.data.Parameters;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import com.oplus.aiunit.vision.slot.picture.DupOutputSlot;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NearDupDetector.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0003\u0018\u0000 \r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\r\u000eB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot;", "Lcom/oplus/aiunit/vision/slot/picture/DupOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "createInputSlot", "createOutputSlot", "getConfigMemoryPool", "", "Companion", "DupParameters", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class NearDupDetector extends FrameDetector<DupInputSlot, DupOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final Context f3239a;

    /* compiled from: NearDupDetector.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: NearDupDetector.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0001H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters;", "Lcom/oplus/aiunit/core/data/Parameters;", EventType.EventAssociationExtra.THRESHOLD, "", "featureLength", "", "configType", "(FII)V", "getConfigType", "()I", "setConfigType", "(I)V", "getFeatureLength", "setFeatureLength", "getThreshold", "()F", "setThreshold", "(F)V", "applyParam", "Lcom/oplus/aiunit/core/ParamPackage;", "clone", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Builder", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class DupParameters extends Parameters {
        public static final Companion Companion = new Companion(null);
        public static final int DEFAULT_CONFIG_TYPE = 0;
        public static final int DEFAULT_FEATURE_LEN = 256;
        public static final float DEFAULT_THRESHOLD = 0.35f;
        private static final String PARAM_KEY_CONFIG_TYPE = "custom::near_dup_config_type";
        private static final String PARAM_KEY_FEATURE_LEN = "custom::near_dup_feature_len";
        private static final String PARAM_KEY_THRESHOLD = "custom::near_dup_threshold";
        private int configType;
        private int featureLength;
        private float threshold;

        /* compiled from: NearDupDetector.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters$Builder;", "", "()V", "configType", "", "getConfigType", "()I", "setConfigType", "(I)V", "featureLength", "getFeatureLength", "setFeatureLength", EventType.EventAssociationExtra.THRESHOLD, "", "getThreshold", "()F", "setThreshold", "(F)V", "build", "Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes7.dex */
        public static final class Builder {
            private int configType;
            private float threshold = 0.35f;
            private int featureLength = 256;

            public final DupParameters build() {
                return new DupParameters(this.threshold, this.featureLength, this.configType, null);
            }

            public final int getConfigType() {
                return this.configType;
            }

            public final int getFeatureLength() {
                return this.featureLength;
            }

            public final float getThreshold() {
                return this.threshold;
            }

            public final void setConfigType(int i) {
                this.configType = i;
            }

            public final void setFeatureLength(int i) {
                this.featureLength = i;
            }

            public final void setThreshold(float f) {
                this.threshold = f;
            }
        }

        /* compiled from: NearDupDetector.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\f\u001a\u00020\r2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012H\bø\u0001\u0000R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tXT¢\u0006\u0002\n\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters$Companion;", "", "()V", "DEFAULT_CONFIG_TYPE", "", "DEFAULT_FEATURE_LEN", "DEFAULT_THRESHOLD", "", "PARAM_KEY_CONFIG_TYPE", "", "PARAM_KEY_FEATURE_LEN", "PARAM_KEY_THRESHOLD", "build", "Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters;", "block", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters$Builder;", "", "Lkotlin/ExtensionFunctionType;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes7.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            public final DupParameters build(Function1<? super Builder, Unit> function1) {
                Intrinsics.checkNotNullParameter(function1, "block");
                Builder builder = new Builder();
                function1.invoke(builder);
                return builder.build();
            }
        }

        public /* synthetic */ DupParameters(float f, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(f, i, i2);
        }

        @JvmStatic
        public static final DupParameters build(Function1<? super Builder, Unit> function1) {
            return Companion.build(function1);
        }

        public static /* synthetic */ DupParameters copy$default(DupParameters dupParameters, float f, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                f = dupParameters.threshold;
            }
            if ((i3 & 2) != 0) {
                i = dupParameters.featureLength;
            }
            if ((i3 & 4) != 0) {
                i2 = dupParameters.configType;
            }
            return dupParameters.copy(f, i, i2);
        }

        @Override // com.oplus.aiunit.core.data.Parameters
        public ParamPackage applyParam() {
            ParamPackage paramPackage = new ParamPackage();
            paramPackage.setParam(PARAM_KEY_THRESHOLD, Float.valueOf(this.threshold));
            paramPackage.setParam(PARAM_KEY_FEATURE_LEN, Integer.valueOf(this.featureLength));
            paramPackage.setParam(PARAM_KEY_CONFIG_TYPE, Integer.valueOf(this.configType));
            return paramPackage;
        }

        @Override // com.oplus.aiunit.core.data.Parameters
        public Parameters clone() {
            return copy$default(this, 0.0f, 0, 0, 7, null);
        }

        public final float component1() {
            return this.threshold;
        }

        public final int component2() {
            return this.featureLength;
        }

        public final int component3() {
            return this.configType;
        }

        public final DupParameters copy(float f, int i, int i2) {
            return new DupParameters(f, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DupParameters)) {
                return false;
            }
            DupParameters dupParameters = (DupParameters) obj;
            if (Float.compare(this.threshold, dupParameters.threshold) == 0 && this.featureLength == dupParameters.featureLength && this.configType == dupParameters.configType) {
                return true;
            }
            return false;
        }

        public final int getConfigType() {
            return this.configType;
        }

        public final int getFeatureLength() {
            return this.featureLength;
        }

        public final float getThreshold() {
            return this.threshold;
        }

        public int hashCode() {
            return Integer.hashCode(this.configType) + l65.a(this.featureLength, Float.hashCode(this.threshold) * 31, 31);
        }

        public final void setConfigType(int i) {
            this.configType = i;
        }

        public final void setFeatureLength(int i) {
            this.featureLength = i;
        }

        public final void setThreshold(float f) {
            this.threshold = f;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("DupParameters[threshold: ");
            sb.append(this.threshold);
            sb.append(", featureLength: ");
            sb.append(this.featureLength);
            sb.append(", configType: ");
            return kj1.a(sb, this.configType, ']');
        }

        private DupParameters(float f, int i, int i2) {
            this.threshold = f;
            this.featureLength = i;
            this.configType = i2;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public NearDupDetector(Context context) {
        super(context, "image_near_dup");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3239a = context;
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    public int[] getConfigMemoryPool() {
        return new int[]{1024, 1024};
    }

    public final Context getContext() {
        return this.f3239a;
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public DupInputSlot createInputSlot() {
        return new DupInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public DupOutputSlot createOutputSlot() {
        return new DupOutputSlot(this);
    }
}
