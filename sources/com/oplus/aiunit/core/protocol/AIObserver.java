package com.oplus.aiunit.core.protocol;

import com.oplus.aiunit.core.data.AIConfig;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u0000 \f2\u00020\u0001:\u0001\fJ\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/core/protocol/AIObserver;", "", "onProtocolChange", "", "detectName", "", "configList", "", "Lcom/oplus/aiunit/core/data/AIConfig;", "onSubscribeResult", "code", "", "Companion", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface AIObserver {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int ERR_CODE_SERVICE_NOT_SUPPORT = 2;
    public static final int ERR_OBSERVE_EXCEPTION = 3;
    public static final int ERR_SUBSCRIBE_REJECT = 4;
    public static final int ERR_SUBSCRIBE_SUCCESS = 1;
    public static final int ERR_UNSUBSCRIBE = 0;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/core/protocol/AIObserver$Companion;", "", "()V", "ERR_CODE_SERVICE_NOT_SUPPORT", "", "ERR_OBSERVE_EXCEPTION", "ERR_SUBSCRIBE_REJECT", "ERR_SUBSCRIBE_SUCCESS", "ERR_UNSUBSCRIBE", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int ERR_CODE_SERVICE_NOT_SUPPORT = 2;
        public static final int ERR_OBSERVE_EXCEPTION = 3;
        public static final int ERR_SUBSCRIBE_REJECT = 4;
        public static final int ERR_SUBSCRIBE_SUCCESS = 1;
        public static final int ERR_UNSUBSCRIBE = 0;

        private Companion() {
        }
    }

    void onProtocolChange(String str, List<AIConfig> list);

    void onSubscribeResult(int i);
}
