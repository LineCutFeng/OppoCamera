package com.heytap.nearx.cloudconfig.api;

import androidx.core.app.NotificationCompat;
import com.heytap.nearx.cloudconfig.anotation.Config;
import com.oplus.aiunit.vision.bdj;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ConfigParser.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016¨\u0006\b"}, d2 = {"com/heytap/nearx/cloudconfig/api/ConfigParser$Companion$DEFAULT$1", "Lcom/heytap/nearx/cloudconfig/api/ConfigParser;", "configInfo", "Lkotlin/Pair;", "", "", NotificationCompat.CATEGORY_SERVICE, "Ljava/lang/Class;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class ConfigParser$Companion$DEFAULT$1 implements ConfigParser {
    @Override // com.heytap.nearx.cloudconfig.api.ConfigParser
    public Pair<String, Integer> configInfo(Class<?> cls) {
        Intrinsics.checkParameterIsNotNull(cls, NotificationCompat.CATEGORY_SERVICE);
        Config config = (Config) cls.getAnnotation(Config.class);
        if (!(config instanceof Config)) {
            throw new IllegalArgumentException(bdj.b("make sure you have set annotation with Module: ", cls));
        } else if (!StringsKt.isBlank(config.configCode())) {
            return TuplesKt.to(config.configCode(), Integer.valueOf(config.type()));
        } else {
            throw new IllegalArgumentException("make sure you have set correct module[" + cls + "] id");
        }
    }
}
