package com.heytap.cloudkit.libsync.service;

import com.heytap.cloudkit.libsync.bean.CloudApplySpaceResult;
import com.heytap.cloudkit.libsync.ext.ICloudApplySpaceCallback;
import com.heytap.cloudkit.libsync.service.CloudSyncService;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class a implements ICloudApplySpaceCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ICloudApplySpaceInterface f1542a;
    public final /* synthetic */ String b;

    public /* synthetic */ a(ICloudApplySpaceInterface iCloudApplySpaceInterface, String str) {
        this.f1542a = iCloudApplySpaceInterface;
        this.b = str;
    }

    @Override // com.heytap.cloudkit.libsync.ext.ICloudApplySpaceCallback
    public final void onResult(CloudApplySpaceResult cloudApplySpaceResult) {
        CloudSyncService.AnonymousClass1.lambda$applySpace$0(this.f1542a, this.b, cloudApplySpaceResult);
    }
}
