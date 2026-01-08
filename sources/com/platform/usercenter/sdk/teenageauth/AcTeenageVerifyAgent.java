package com.platform.usercenter.sdk.teenageauth;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.common.constants.AcBaseConstants;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRefInvokeUtil;

@Keep
/* loaded from: classes4.dex */
public class AcTeenageVerifyAgent {
    private static final String TAG = "AcTeenageVerifyAgent";
    private static volatile AcITeenageVerifyAgent sIDTeenageAgent;
    private static volatile AcITeenageVerifyAgent sOpenTeenageAgent;

    private static synchronized AcITeenageVerifyAgent getAgent(boolean z) {
        synchronized (AcTeenageVerifyAgent.class) {
            AcLogUtil.e(TAG, "getOAuthAgent isOpen " + z);
            if (z) {
                if (sOpenTeenageAgent == null) {
                    sOpenTeenageAgent = (AcITeenageVerifyAgent) AcRefInvokeUtil.createObject(AcBaseConstants.OPEN_SDK_TEENAGE_VERIFY_AGENT_CLASS_NAME, AcITeenageVerifyAgent.class);
                }
                return sOpenTeenageAgent;
            }
            if (sIDTeenageAgent == null) {
                sIDTeenageAgent = (AcITeenageVerifyAgent) AcRefInvokeUtil.createObject(AcBaseConstants.ID_SDK_TEENAGE_VERIFY_AGENT_CLASS_NAME, AcITeenageVerifyAgent.class);
            }
            return sIDTeenageAgent;
        }
    }

    public static void startTeenageVerifyForResult(Context context, String str, String str2, @NonNull AcCallback<AcApiResponse<AcTeenagerVerifyResult>> acCallback) {
        startTeenageVerifyForResult(context, str, str2, acCallback, false);
    }

    public static void startTeenageVerifyForResult(Context context, String str, String str2, @NonNull AcCallback<AcApiResponse<AcTeenagerVerifyResult>> acCallback, boolean z) {
        AcLogUtil.i(TAG, "startOperateVerify");
        AcAppHelper.init(context);
        AcITeenageVerifyAgent agent = getAgent(z);
        AcAppHelper.setSdkVersionData(agent.getVersionName(), agent.getVersionCode());
        agent.startTeenageVerifyForResult(context, str, str2, acCallback);
    }
}
