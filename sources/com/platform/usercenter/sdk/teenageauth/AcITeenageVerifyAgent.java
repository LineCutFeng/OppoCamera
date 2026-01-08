package com.platform.usercenter.sdk.teenageauth;

import android.content.Context;
import androidx.annotation.NonNull;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;

/* loaded from: classes4.dex */
public interface AcITeenageVerifyAgent {
    int getVersionCode();

    String getVersionName();

    void startTeenageVerifyForResult(Context context, String str, String str2, @NonNull AcCallback<AcApiResponse<AcTeenagerVerifyResult>> acCallback);
}
