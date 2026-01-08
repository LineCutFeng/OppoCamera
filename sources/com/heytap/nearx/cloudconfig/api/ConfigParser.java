package com.heytap.nearx.cloudconfig.api;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: ConfigParser.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H&¨\u0006\t"}, d2 = {"Lcom/heytap/nearx/cloudconfig/api/ConfigParser;", "", "configInfo", "Lkotlin/Pair;", "", "", NotificationCompat.CATEGORY_SERVICE, "Ljava/lang/Class;", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public interface ConfigParser {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: ConfigParser.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/nearx/cloudconfig/api/ConfigParser$Companion;", "", "()V", "DEFAULT", "Lcom/heytap/nearx/cloudconfig/api/ConfigParser;", "getDEFAULT", "()Lcom/heytap/nearx/cloudconfig/api/ConfigParser;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final ConfigParser DEFAULT = new ConfigParser$Companion$DEFAULT$1();

        private Companion() {
        }

        public final ConfigParser getDEFAULT() {
            return DEFAULT;
        }
    }

    Pair<String, Integer> configInfo(Class<?> cls);
}
