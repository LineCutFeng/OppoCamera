package com.oplus.aiunit.health.classify;

import android.content.Context;
import android.util.Log;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.data.AIConfig;
import com.oplus.aiunit.core.data.DetectData;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.health.classify.slot.ClassifyInputSlot;
import com.oplus.aiunit.health.classify.slot.ClassifyOutputSlot;
import com.oplus.aiunit.toolkits.AISettings;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0006J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/health/classify/ClassifyClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/health/classify/slot/ClassifyInputSlot;", "Lcom/oplus/aiunit/health/classify/slot/ClassifyOutputSlot;", "", "getModelVersion", "", "isHealthClassifyValid", "", "text", "", "process", "(Ljava/lang/String;)Ljava/lang/Integer;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Companion", "aiunit.sdk.healthClassify_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ClassifyClient extends AIConnector<ClassifyInputSlot, ClassifyOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1691a;
    public final long b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/health/classify/ClassifyClient$Companion;", "", "", "TAG", "Ljava/lang/String;", "aiunit.sdk.healthClassify_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ClassifyClient(Context context) {
        super(context, new ClassifyDetector(context), "ClassifyClient");
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        DetectData detectData$default = AISettings.getDetectData$default(context, "health_file_classify", null, 4, null);
        String tag = getTAG();
        Log.i(tag, "health_file_classify detectData:" + detectData$default);
        if (!detectData$default.isSupport() || !detectData$default.isAvailable()) {
            z = false;
        } else {
            z = true;
        }
        this.f1691a = z;
        List<AIConfig> configList = detectData$default.getConfigList();
        if (configList != null) {
            for (AIConfig aIConfig : configList) {
                if (Intrinsics.areEqual(aIConfig.getDetectName(), "health_file_classify") && aIConfig.getUnitVersion() > this.b) {
                    this.b = aIConfig.getUnitVersion();
                }
            }
        }
    }

    public final long getModelVersion() {
        return this.b;
    }

    public final boolean isHealthClassifyValid() {
        return this.f1691a;
    }

    public final Integer process(String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        return (Integer) runAction(new AIConnector.Action<Integer>(this, str) { // from class: com.oplus.aiunit.health.classify.ClassifyClient$process$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ClassifyClient f1692a;
            public final /* synthetic */ String b;

            {
                this.f1692a = r1;
                this.b = r2;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Integer failure(ErrorCode errorCode, String str2) {
                return (Integer) AIConnector.Action.DefaultImpls.failure(this, errorCode, str2);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Integer run() {
                FrameInputSlot createInputSlot = ClassifyClient.access$getDetector(this.f1692a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                ClassifyInputSlot classifyInputSlot = (ClassifyInputSlot) createInputSlot;
                FrameOutputSlot createOutputSlot = ClassifyClient.access$getDetector(this.f1692a).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                ClassifyOutputSlot classifyOutputSlot = (ClassifyOutputSlot) createOutputSlot;
                classifyInputSlot.setScheduleValue(this.b);
                ClassifyClient.access$getDetector(this.f1692a).process(classifyInputSlot, classifyOutputSlot);
                return Integer.valueOf(classifyOutputSlot.getPredictResult());
            }
        });
    }
}
