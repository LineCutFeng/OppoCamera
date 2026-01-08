package com.heytap.cloudkit.libsync.service;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.ext.ICloudQueryIOCallback;
import com.heytap.cloudkit.libsync.service.CloudSyncService;
import java.util.List;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class b implements ICloudQueryIOCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ICloudQueryIOInterface f1543a;
    public final /* synthetic */ String b;

    public /* synthetic */ b(ICloudQueryIOInterface iCloudQueryIOInterface, String str) {
        this.f1543a = iCloudQueryIOInterface;
        this.b = str;
    }

    @Override // com.heytap.cloudkit.libsync.ext.ICloudQueryIOCallback
    public final void onResult(CloudKitError cloudKitError, List list) {
        CloudSyncService.AnonymousClass1.lambda$queryTransferFilesLimited$1(this.f1543a, this.b, cloudKitError, list);
    }
}
