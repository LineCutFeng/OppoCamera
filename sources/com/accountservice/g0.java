package com.accountservice;

import android.content.ContentProviderClient;
import android.os.Bundle;
import com.platform.usercenter.account.ams.apis.beans.MethodConstant;
import com.platform.usercenter.account.ams.provider.AcAccountSdkInitProvider;
import com.platform.usercenter.common.util.AcLogUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: AcRequestHelper.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "provider", "Landroid/content/ContentProviderClient;", "invoke", "(Landroid/content/ContentProviderClient;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class g0 extends Lambda implements Function1<ContentProviderClient, Boolean> {
    public final /* synthetic */ String $fileName;
    public final /* synthetic */ String $key;
    public final /* synthetic */ boolean $mustEncrypted;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g0(String str, String str2, boolean z) {
        super(1);
        this.$fileName = str;
        this.$key = str2;
        this.$mustEncrypted = z;
    }

    public final Boolean invoke(ContentProviderClient contentProviderClient) {
        boolean z = false;
        if (contentProviderClient == null) {
            AcLogUtil.e("AcRequestHelper", "clear file " + this.$fileName + " failed: provider is null");
        } else {
            Bundle bundle = new Bundle();
            String str = this.$key;
            boolean z2 = this.$mustEncrypted;
            if (str != null) {
                bundle.putString(AcAccountSdkInitProvider.EXTRA_SP_KEY, str);
            }
            bundle.putBoolean(AcAccountSdkInitProvider.EXTRA_SP_MUST_ENCRYPTED, z2);
            Bundle call = contentProviderClient.call(MethodConstant.CLEAR_CACHE, this.$fileName, bundle);
            if (call != null) {
                z = call.getBoolean(AcAccountSdkInitProvider.EXTRA_RESULT);
            }
            AcLogUtil.i("AcRequestHelper", "clear file " + this.$fileName + ' ' + z);
        }
        return Boolean.valueOf(z);
    }
}
