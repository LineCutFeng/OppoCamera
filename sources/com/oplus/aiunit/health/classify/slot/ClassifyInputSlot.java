package com.oplus.aiunit.health.classify.slot;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.nlp.slot.NlpInputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/health/classify/slot/ClassifyInputSlot;", "Lcom/oplus/aiunit/nlp/slot/NlpInputSlot;", "context", "Lcom/oplus/aiunit/core/base/AIContext;", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "setScheduleValue", "", "text", "", "Companion", "aiunit.sdk.healthClassify_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ClassifyInputSlot extends NlpInputSlot {
    public static final Companion Companion = new Companion(null);
    public static final String PARAM_KEY_HEALTH_FILE_CLASSIFY_TEXT = "health_file_classify_text";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/health/classify/slot/ClassifyInputSlot$Companion;", "", "", "PARAM_KEY_HEALTH_FILE_CLASSIFY_TEXT", "Ljava/lang/String;", "aiunit.sdk.healthClassify_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ClassifyInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "context");
    }

    public final void setScheduleValue(String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        setCustomParam(PARAM_KEY_HEALTH_FILE_CLASSIFY_TEXT, str);
        setValue(str);
    }
}
