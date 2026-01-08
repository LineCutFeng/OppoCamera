package com.oplus.deepthinker.sdk.app.awareness.capability.impl;

import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import com.oplus.deepthinker.sdk.app.awareness.capability.AwarenessEventQueryListener;
import com.oplus.deepthinker.sdk.app.awareness.capability.CapabilityEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActivityRecognizeEventListener.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH&J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0012\u0010\u000b\u001a\u00020\u00042\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/ActivityRecognizeEventListener;", "Lcom/oplus/deepthinker/sdk/app/awareness/capability/AwarenessEventQueryListener;", "()V", "onQueryActivityRecognizeEventFailure", "", "errorCode", "", "onQueryActivityRecognizeEventSuccess", NotificationCompat.CATEGORY_EVENT, "Lcom/oplus/deepthinker/sdk/app/awareness/capability/impl/ActivityRecognizeEvent;", "onQueryEventFailure", "onQueryEventSuccess", "capabilityEvent", "Lcom/oplus/deepthinker/sdk/app/awareness/capability/CapabilityEvent;", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public abstract class ActivityRecognizeEventListener extends AwarenessEventQueryListener {
    public abstract void onQueryActivityRecognizeEventFailure(int i);

    public abstract void onQueryActivityRecognizeEventSuccess(ActivityRecognizeEvent activityRecognizeEvent);

    @Override // com.oplus.deepthinker.sdk.app.awareness.capability.AwarenessEventQueryListener
    public final void onQueryEventFailure(int i) {
        onQueryActivityRecognizeEventFailure(i);
    }

    @Override // com.oplus.deepthinker.sdk.app.awareness.capability.AwarenessEventQueryListener
    public final void onQueryEventSuccess(CapabilityEvent<?> capabilityEvent) {
        Intrinsics.checkNotNullParameter(capabilityEvent, "capabilityEvent");
        Parcelable capabilityEvent2 = capabilityEvent.getCapabilityEvent();
        if (capabilityEvent2 instanceof ActivityRecognizeEvent) {
            onQueryActivityRecognizeEventSuccess((ActivityRecognizeEvent) capabilityEvent2);
        } else {
            onQueryActivityRecognizeEventFailure(32);
        }
    }
}
