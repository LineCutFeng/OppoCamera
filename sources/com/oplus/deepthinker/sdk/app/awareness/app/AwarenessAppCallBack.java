package com.oplus.deepthinker.sdk.app.awareness.app;

import android.os.Bundle;
import com.oplus.aiunit.vision.m8j;
import com.oplus.aiunit.vision.uic;
import com.oplus.aiunit.vision.wi1;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.DeviceEventResult;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision.AppData;
import com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision.AppResult;
import com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision.Service;
import com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision.ServiceResult;
import com.oplus.deepthinker.sdk.app.api.ApiCallBack;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AwarenessAppCallBack.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/app/AwarenessAppCallBack;", "Lcom/oplus/deepthinker/sdk/app/api/ApiCallBack;", "", TriggerEvent.NOTIFICATION_TAG, "", "(Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "onAppResultChanged", "result", "Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/AppResult;", "onEventStateChanged", "Lcom/oplus/deepthinker/sdk/app/aidl/eventfountain/DeviceEventResult;", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public abstract class AwarenessAppCallBack extends ApiCallBack<Unit> {
    private final String tag;

    public AwarenessAppCallBack() {
        this(null, 1, null);
    }

    public final String getTag() {
        return this.tag;
    }

    public abstract void onAppResultChanged(AppResult appResult);

    @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventCallback, com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventCallback
    public final void onEventStateChanged(DeviceEventResult deviceEventResult) {
        AppResult appResult;
        boolean z;
        if (deviceEventResult != null) {
            int eventType = deviceEventResult.getEventType();
            if (eventType == 527 || eventType == 526) {
                int eventStateType = deviceEventResult.getEventStateType();
                if (eventStateType == 0) {
                    Bundle extraData = deviceEventResult.getExtraData();
                    if (extraData != null) {
                        Intrinsics.checkNotNullParameter(extraData, "<this>");
                        int i = extraData.getInt("rep_code");
                        Intrinsics.checkNotNullParameter(extraData, "<this>");
                        onFailure(i, extraData.getString("rep_msg"));
                    }
                } else if (eventStateType == 1) {
                    onSuccess(Unit.INSTANCE);
                } else if (eventStateType != 2) {
                    m8j.f("AwarenessAppCallBack: unknown event state type");
                } else {
                    Bundle extraData2 = deviceEventResult.getExtraData();
                    if (extraData2 != null) {
                        if (eventType == 527) {
                            appResult = (AppResult) extraData2.getParcelable(AppResult.BUNDLE_KEY_APP_RESULT);
                        } else {
                            ServiceResult serviceResult = (ServiceResult) extraData2.getParcelable(ServiceResult.BUNDLE_KEY_SERVICE_RESULT);
                            if (serviceResult == null) {
                                appResult = null;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                Iterator<T> it = serviceResult.getServices().iterator();
                                while (true) {
                                    boolean z2 = false;
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    if (((Service) next).getServiceScore() >= 0.2d) {
                                        z2 = true;
                                    }
                                    if (z2) {
                                        arrayList.add(next);
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    Object next2 = it2.next();
                                    if (((Service) next2).getPackageName() != null) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        arrayList2.add(next2);
                                    }
                                }
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj : CollectionsKt.sortedWith(arrayList2, new wi1())) {
                                    if (hashSet.add(((Service) obj).getPackageName())) {
                                        arrayList3.add(obj);
                                    }
                                }
                                ArrayList arrayList4 = new ArrayList();
                                Iterator it3 = arrayList3.iterator();
                                while (it3.hasNext()) {
                                    Service service = (Service) it3.next();
                                    arrayList4.add(new AppData(service.getPackageName(), null, service.getServiceScore(), CollectionsKt.listOf(Integer.valueOf(service.getServiceChannel())), 2, null));
                                }
                                m8j.d("AwarenessAppClient", Intrinsics.stringPlus("convertToAppResult: apps size = ", Integer.valueOf(arrayList4.size())));
                                AppResult appResult2 = new AppResult(arrayList4);
                                Bundle a2 = uic.a(AppResult.BUNDLE_KEY_APP_RECOMMEND_VERSION, 0);
                                a2.putLong(AppResult.BUNDLE_KEY_TRACE_ID, System.currentTimeMillis());
                                appResult2.setExtra(a2);
                                appResult = appResult2;
                            }
                        }
                        m8j.a(getTag(), Intrinsics.stringPlus("onEventStateChanged: appResult = ", appResult));
                        if (appResult != null) {
                            onAppResultChanged(appResult);
                        }
                    }
                }
            } else {
                m8j.g(this.tag, Intrinsics.stringPlus("onEventStateChanged: unknown event type = ", Integer.valueOf(eventType)));
            }
        }
    }

    public /* synthetic */ AwarenessAppCallBack(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "awareness_app" : str);
    }

    public AwarenessAppCallBack(String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.tag = str;
    }
}
