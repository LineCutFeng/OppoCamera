package com.oplus.aiunit.toolkits.callback;

import com.oplus.dmp.sdk.aiask.AIAskManager;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/toolkits/callback/RequestCallback;", "", "onResult", "", AIAskManager.TRACE_EVENT_KEY_RESULT_CODE, "", "Companion", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface RequestCallback {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int REQUEST_IPC_FAIL = 0;
    public static final int REQUEST_NO_INTERNET = 401;
    public static final int REQUEST_PRIVACY_NOT_PERMIT = 400;
    public static final int REQUEST_SET_UP_NOT_COMPLETE = 500;
    public static final int REQUEST_SUCCESS = 1;
    public static final int REQUEST_SUCCESS_IN_HOUR = 2;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/toolkits/callback/RequestCallback$Companion;", "", "()V", "REQUEST_IPC_FAIL", "", "REQUEST_NO_INTERNET", "REQUEST_PRIVACY_NOT_PERMIT", "REQUEST_SET_UP_NOT_COMPLETE", "REQUEST_SUCCESS", "REQUEST_SUCCESS_IN_HOUR", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int REQUEST_IPC_FAIL = 0;
        public static final int REQUEST_NO_INTERNET = 401;
        public static final int REQUEST_PRIVACY_NOT_PERMIT = 400;
        public static final int REQUEST_SET_UP_NOT_COMPLETE = 500;
        public static final int REQUEST_SUCCESS = 1;
        public static final int REQUEST_SUCCESS_IN_HOUR = 2;

        private Companion() {
        }
    }

    void onResult(int i);
}
