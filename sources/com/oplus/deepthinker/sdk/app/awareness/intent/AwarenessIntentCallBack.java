package com.oplus.deepthinker.sdk.app.awareness.intent;

import android.os.Bundle;
import com.oplus.aiunit.vision.m8j;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.DeviceEventResult;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision.IntentResult;
import com.oplus.deepthinker.sdk.app.api.ApiCallBack;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AwarenessIntentCallBack.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\fH&R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/intent/AwarenessIntentCallBack;", "Lcom/oplus/deepthinker/sdk/app/api/ApiCallBack;", "", TriggerEvent.NOTIFICATION_TAG, "", "(Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "onEventStateChanged", "result", "Lcom/oplus/deepthinker/sdk/app/aidl/eventfountain/DeviceEventResult;", "onIntentResultChanged", "Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/IntentResult;", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public abstract class AwarenessIntentCallBack extends ApiCallBack<Unit> {
    private final String tag;

    public AwarenessIntentCallBack() {
        this(null, 1, null);
    }

    public final String getTag() {
        return this.tag;
    }

    @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventCallback, com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventCallback
    public final void onEventStateChanged(DeviceEventResult deviceEventResult) {
        IntentResult intentResult;
        if (deviceEventResult != null && deviceEventResult.getEventType() == 525) {
            int eventStateType = deviceEventResult.getEventStateType();
            if (eventStateType == 0) {
                Bundle extraData = deviceEventResult.getExtraData();
                Intrinsics.checkNotNullExpressionValue(extraData, "result.extraData");
                Intrinsics.checkNotNullParameter(extraData, "<this>");
                int i = extraData.getInt("rep_code");
                Bundle extraData2 = deviceEventResult.getExtraData();
                Intrinsics.checkNotNullExpressionValue(extraData2, "result.extraData");
                Intrinsics.checkNotNullParameter(extraData2, "<this>");
                onFailure(i, extraData2.getString("rep_msg"));
            } else if (eventStateType == 1) {
                onSuccess(Unit.INSTANCE);
            } else if (eventStateType != 2) {
                m8j.f("AwarenessIntentCallBack: unknown event state type");
            } else {
                Bundle extraData3 = deviceEventResult.getExtraData();
                if (extraData3 != null && (intentResult = (IntentResult) extraData3.getParcelable(IntentResult.BUNDLE_KEY_INTENT_RESULT)) != null) {
                    onIntentResultChanged(intentResult);
                }
            }
        }
    }

    public abstract void onIntentResultChanged(IntentResult intentResult);

    public /* synthetic */ AwarenessIntentCallBack(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "awareness_intent" : str);
    }

    public AwarenessIntentCallBack(String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.tag = str;
    }
}
