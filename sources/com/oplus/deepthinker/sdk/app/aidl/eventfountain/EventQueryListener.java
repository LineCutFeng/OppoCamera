package com.oplus.deepthinker.sdk.app.aidl.eventfountain;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventQueryListener;

/* loaded from: classes7.dex */
public abstract class EventQueryListener extends IEventQueryListener.Stub {
    @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventQueryListener
    public abstract void onFailure(int i);

    @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventQueryListener
    public abstract void onSuccess(DeviceEventResult deviceEventResult);
}
