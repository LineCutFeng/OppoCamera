package com.oplus.deepthinker.sdk.app.awareness.intent;

import android.os.Bundle;
import com.oplus.aiunit.vision.h19;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.DeviceEventResult;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventQueryListener;
import com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision.IntentResult;
import kotlin.Metadata;
import kotlin.Unit;

/* compiled from: AwarenessIntentQueryListener.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/intent/AwarenessIntentQueryListener;", "Lcom/oplus/deepthinker/sdk/app/aidl/eventfountain/EventQueryListener;", "()V", "onFailure", "", "errorCode", "", "onQueryIntentFailure", "errorMessage", "", "onQueryIntentSuccess", "result", "Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/IntentResult;", "onSuccess", "Lcom/oplus/deepthinker/sdk/app/aidl/eventfountain/DeviceEventResult;", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public abstract class AwarenessIntentQueryListener extends EventQueryListener {
    @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventQueryListener, com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventQueryListener
    public final void onFailure(int i) {
        onQueryIntentFailure(i, h19.l(i));
    }

    public abstract void onQueryIntentFailure(int i, String str);

    public abstract void onQueryIntentSuccess(IntentResult intentResult);

    @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventQueryListener, com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventQueryListener
    public final void onSuccess(DeviceEventResult deviceEventResult) {
        Bundle bundle;
        IntentResult intentResult;
        Unit unit = null;
        if (deviceEventResult == null) {
            bundle = null;
        } else {
            bundle = deviceEventResult.getExtraData();
        }
        if (bundle == null) {
            intentResult = null;
        } else {
            intentResult = (IntentResult) bundle.getParcelable(IntentResult.BUNDLE_KEY_INTENT_RESULT);
        }
        if (intentResult != null) {
            onQueryIntentSuccess(intentResult);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            onFailure(32);
        }
    }
}
