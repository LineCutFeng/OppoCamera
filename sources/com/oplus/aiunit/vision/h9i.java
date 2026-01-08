package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.ConditionVariable;
import com.heytap.msp.push.callback.ICallBackResultService;
import kotlin.jvm.internal.Ref;

/* compiled from: PushManager.kt */
/* loaded from: classes9.dex */
public final class h9i implements ICallBackResultService {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f4983a;
    public final /* synthetic */ Ref.ObjectRef<String> b;
    public final /* synthetic */ ConditionVariable c;

    public h9i(Context context, Ref.ObjectRef<String> objectRef, ConditionVariable conditionVariable) {
        this.f4983a = context;
        this.b = objectRef;
        this.c = conditionVariable;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public final void onRegister(int i, String str) {
        boolean z;
        kg8.e("PushManager", "onRegister: " + i + ' ' + str, null);
        if (i == 0) {
            if (str == 0 || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                r8j.l(this.f4983a, "pref_component", "register_id", str);
                this.b.element = str;
                this.c.open();
            }
        }
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public final void onUnRegister(int i) {
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public final void onError(int i, String str) {
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public final void onGetNotificationStatus(int i, int i2) {
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public final void onGetPushStatus(int i, int i2) {
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public final void onSetPushTime(int i, String str) {
    }
}
