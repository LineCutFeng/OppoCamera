package com.oplus.gallery.framework.abilities.ocloudsync.account;

import com.heytap.usercenter.accountsdk.utils.UCAccountSDKInitProvider;
import com.oplus.aiunit.vision.kg8;
import kotlin.Metadata;

/* compiled from: CloudAccountInitProvider.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00062\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/account/CloudAccountInitProvider;", "Lcom/heytap/usercenter/accountsdk/utils/UCAccountSDKInitProvider;", "", "onCreate", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class CloudAccountInitProvider extends UCAccountSDKInitProvider {
    public static final a Companion = new a();
    private static final String TAG = "CloudAccountInitProvider";

    /* compiled from: CloudAccountInitProvider.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    @Override // com.heytap.usercenter.accountsdk.utils.UCAccountSDKInitProvider, android.content.ContentProvider
    public boolean onCreate() {
        kg8.e(TAG, "onCreate", null);
        return super.onCreate();
    }
}
