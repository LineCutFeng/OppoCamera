package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncImpl;
import com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncMgr;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.sdk.teenageauth.AcIDTeenageVerifyAgent;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class im3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5549a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ im3(Context context, Context context2, String str, String str2, AcCallback acCallback) {
        this.d = context;
        this.e = context2;
        this.b = str;
        this.c = str2;
        this.f = acCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5549a;
        String str = this.c;
        String str2 = this.b;
        Object obj = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        switch (i) {
            case 0:
                CloudMetaDataSyncMgr.lambda$reportSyncEnd$32(str2, str, (CloudDataType) obj3, (String) obj2, (CloudMetaDataSyncImpl.ReportSyncEndCallBack) obj);
                return;
            default:
                AcIDTeenageVerifyAgent.a((Context) obj2, (Context) obj3, str2, str, (AcCallback) obj);
                return;
        }
    }

    public /* synthetic */ im3(String str, String str2, CloudDataType cloudDataType, String str3, CloudMetaDataSyncImpl.ReportSyncEndCallBack reportSyncEndCallBack) {
        this.b = str;
        this.c = str2;
        this.e = cloudDataType;
        this.d = str3;
        this.f = reportSyncEndCallBack;
    }
}
