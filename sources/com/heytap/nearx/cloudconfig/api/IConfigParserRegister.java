package com.heytap.nearx.cloudconfig.api;

import com.heytap.nearx.cloudconfig.Env;
import com.oplus.aiunit.vision.j0c;
import kotlin.Metadata;

/* compiled from: ICloudConfig.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001JG\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\n\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\t0\b\"\u0006\u0012\u0002\b\u00030\tH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/nearx/cloudconfig/api/IConfigParserRegister;", "", "Lcom/heytap/nearx/cloudconfig/api/ConfigParser;", "configParser", "Lcom/heytap/nearx/cloudconfig/Env;", "apiEnv", "Lcom/oplus/aiunit/vision/j0c;", "logger", "", "Ljava/lang/Class;", "clazz", "", "registerConfigParser", "(Lcom/heytap/nearx/cloudconfig/api/ConfigParser;Lcom/heytap/nearx/cloudconfig/Env;Lcom/oplus/aiunit/vision/j0c;[Ljava/lang/Class;)V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public interface IConfigParserRegister {

    /* compiled from: ICloudConfig.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void registerConfigParser$default(IConfigParserRegister iConfigParserRegister, ConfigParser configParser, Env env, j0c j0c, Class[] clsArr, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    configParser = null;
                }
                iConfigParserRegister.registerConfigParser(configParser, env, j0c, clsArr);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerConfigParser");
        }
    }

    void registerConfigParser(ConfigParser configParser, Env env, j0c j0c, Class<?>... clsArr);
}
