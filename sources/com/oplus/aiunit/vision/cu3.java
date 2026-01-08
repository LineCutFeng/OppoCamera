package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.service.FunctionScopeRsp;
import java.util.Objects;

/* compiled from: CloudSyncStatusManager.java */
/* loaded from: classes9.dex */
public final class cu3 implements r6a<FunctionScopeRsp> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ au3 f2989a;

    public cu3(au3 au3) {
        this.f2989a = au3;
    }

    @Override // com.oplus.aiunit.vision.r6a
    public final void onError(@NonNull CloudKitError cloudKitError) {
        this.f2989a.B(false);
        kg8.j(3, "CloudSyncStatusManager", "[requestCloudState] onError: " + cloudKitError.getErrorMsg());
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.r6a
    public final void onSuccess(@NonNull FunctionScopeRsp functionScopeRsp) {
        boolean z;
        FunctionScopeRsp functionScopeRsp2 = functionScopeRsp;
        if (!functionScopeRsp2.globalEnabled || !Objects.equals(functionScopeRsp2.ocloudRegionState, "enabled")) {
            z = false;
        } else {
            z = true;
        }
        this.f2989a.B(z);
        kg8.j(3, "CloudSyncStatusManager", "[requestCloudState] onSuccess: globalEnabled:" + functionScopeRsp2.globalEnabled + " ocloudRegionState:" + functionScopeRsp2.ocloudRegionState);
    }
}
