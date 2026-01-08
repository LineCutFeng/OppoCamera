package com.heytap.usercenter.accountsdk.http;

import com.heytap.usercenter.accountsdk.AccountSDKConfig;
import com.platform.usercenter.basic.annotation.Host;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.basic.annotation.Path;
import com.platform.usercenter.tools.algorithm.XORUtils;
import java.util.Locale;

@Keep
@Host(host_dev = "`||x{2''}k;%kdamf|%|m{|&ifqgd&kge'", host_release = "`||x{2''kdamf|%}k&`mq|ixegja&kge'", host_test1 = "`||x{2''}k%kdamf|%|m{|&ifqgd&kge'", host_test3 = "`||x{2''}k;%kdamf|%|m{|&ifqgd&kge'")
@Deprecated
/* loaded from: classes6.dex */
public class UCAccountHostParam extends UCBaseRequest {
    @Override // com.heytap.usercenter.accountsdk.http.UCBaseRequest
    public String getAnnotationUrl() {
        boolean z;
        if (!getClass().isAnnotationPresent(Host.class) || !getClass().isAnnotationPresent(Path.class)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Path path = (Path) getClass().getAnnotation(Path.class);
            Host host = (Host) getClass().getAnnotation(Host.class);
            if (AccountSDKConfig.sEnv == AccountSDKConfig.ENV.ENV_TEST_1) {
                return String.format(Locale.US, "%s%s", XORUtils.encrypt(host.host_test1(), 8), path.path());
            }
            if (AccountSDKConfig.sEnv == AccountSDKConfig.ENV.ENV_TEST_3) {
                return String.format(Locale.US, "%s%s", XORUtils.encrypt(host.host_test3(), 8), path.path());
            }
            if (AccountSDKConfig.sEnv == AccountSDKConfig.ENV.ENV_DEV) {
                return String.format(Locale.US, "%s%s", XORUtils.encrypt(host.host_dev(), 8), path.path());
            }
            return String.format(Locale.US, "%s%s", XORUtils.encrypt(host.host_release(), 8), path.path());
        }
        throw new IllegalStateException("must make this class of annotations Host and Path");
    }

    @Override // com.heytap.usercenter.accountsdk.http.UCBaseRequest
    public String getRequestBody() {
        return super.getRequestBody();
    }

    @Override // com.heytap.usercenter.accountsdk.http.UCBaseRequest
    public String getUrl() {
        return getAnnotationUrl();
    }
}
