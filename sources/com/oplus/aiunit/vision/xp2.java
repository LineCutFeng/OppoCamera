package com.oplus.aiunit.vision;

import android.app.KeyguardManager;
import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class xp2 extends Lambda implements Function0<MutableLiveData<Boolean>> {
    final /* synthetic */ wp2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xp2(wp2 wp2) {
        super(0);
        this.this$0 = wp2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final MutableLiveData<Boolean> invoke() {
        Object systemService = this.this$0.c.getContext().getSystemService("keyguard");
        Boolean bool = null;
        KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
        if (keyguardManager != null) {
            bool = Boolean.valueOf(keyguardManager.isKeyguardLocked());
        }
        return new MutableLiveData<>(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
    }
}
