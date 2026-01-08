package com.oplus.aiunit.nlp.slot;

import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.protocol.common.ImageFormat;
import com.oplus.aiunit.core.utils.AILog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NlpInputSlot.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/nlp/slot/NlpInputSlot;", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "aiContext", "Lcom/oplus/aiunit/core/base/AIContext;", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "setJsonValue", "", "json", "", "setValue", "text", "Companion", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public class NlpInputSlot extends FrameInputSlot {
    public static final Companion Companion = new Companion(null);
    private static final String JSON_KEY = "processedSource";
    private static final String TAG = "BitmapInputSlot";

    /* compiled from: NlpInputSlot.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/nlp/slot/NlpInputSlot$Companion;", "", "()V", "JSON_KEY", "", "TAG", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public NlpInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public final int setJsonValue(String str) {
        Intrinsics.checkNotNullParameter(str, "json");
        setJsonSource(str);
        cleanExistFrameUnit();
        FrameUnit applyFrameUnit = getAIContext().applyFrameUnit(0);
        if (applyFrameUnit == null) {
            setError(ErrorCode.kErrorInvalidParam);
            return getErrorCode().value();
        }
        applyFrameUnit.setFlag(1);
        applyFrameUnit.setWidth(1);
        applyFrameUnit.setHeight(1);
        applyFrameUnit.setChannel(1);
        applyFrameUnit.setImageFormatDirectly(ImageFormat.IGNORED);
        addFrameUnit(applyFrameUnit);
        return getErrorCode().value();
    }

    public final int setValue(String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(JSON_KEY, str);
            String jSONObject2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
            return setJsonValue(jSONObject2);
        } catch (JSONException e) {
            AILog.e(TAG, "setJsonValue err. " + e.getMessage());
            setError(ErrorCode.kErrorInvalidParam);
            return getErrorCode().value();
        }
    }
}
