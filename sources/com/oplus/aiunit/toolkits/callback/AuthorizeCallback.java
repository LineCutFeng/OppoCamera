package com.oplus.aiunit.toolkits.callback;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/toolkits/callback/AuthorizeCallback;", "", "onFail", "", "code", "", "onSuccess", "Companion", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface AuthorizeCallback {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int STATUS_DEFAULT = -1;
    public static final int STATUS_FAIL = 0;
    public static final int STATUS_SUCCESS = 1;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/toolkits/callback/AuthorizeCallback$Companion;", "", "()V", "STATUS_DEFAULT", "", "STATUS_FAIL", "STATUS_SUCCESS", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int STATUS_DEFAULT = -1;
        public static final int STATUS_FAIL = 0;
        public static final int STATUS_SUCCESS = 1;

        private Companion() {
        }
    }

    void onFail(int i);

    void onSuccess();
}
