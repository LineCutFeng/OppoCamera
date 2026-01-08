package com.oplus.aiunit.vision;

import android.os.IBinder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureManager.kt */
/* loaded from: classes8.dex */
public final class cr7 extends Lambda implements Function0<String> {
    final /* synthetic */ IBinder $this_asRemoteBitmapProxy;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cr7(IBinder iBinder) {
        super(0);
        this.$this_asRemoteBitmapProxy = iBinder;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[asBitmapMappingProxy] Unknown Binder(" + this.$this_asRemoteBitmapProxy.getInterfaceDescriptor() + ')';
    }
}
