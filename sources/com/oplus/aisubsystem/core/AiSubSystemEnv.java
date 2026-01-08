package com.oplus.aisubsystem.core;

import android.content.Context;
import com.oplus.aisubsystem.sdk.common.tasks.TaskExecutors;
import com.oplus.aisubsystem.sdk.common.utils.PlatformUtils;
import com.oplus.aisubsystem.sdk.common.utils.SDKLog;
import com.oplus.aiunit.core.AIUnit;
import com.oplus.aiunit.core.callback.ConnectionCallback;
import com.oplus.channel.client.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u0011\u001a\u00020\u0006H\u0007J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/oplus/aisubsystem/core/AiSubSystemEnv;", "", "()V", "TAG", "", "init", "", "options", "Lcom/oplus/aisubsystem/core/AiSubSystemOptions;", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/core/callback/ConnectionCallback;", "debug", "", "isAiSubSystemSupported", "context", "Landroid/content/Context;", "registerConnectionCallback", "release", "unregisterConnectionCallback", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AiSubSystemEnv {
    public static final AiSubSystemEnv INSTANCE = new AiSubSystemEnv();
    private static final String TAG = "AiSubSystemEnv";

    private AiSubSystemEnv() {
    }

    @JvmStatic
    public static final void init(AiSubSystemOptions aiSubSystemOptions, ConnectionCallback connectionCallback, boolean z) {
        Intrinsics.checkNotNullParameter(aiSubSystemOptions, "options");
        TaskExecutors instance = TaskExecutors.Companion.getInstance();
        instance.setCustomHandler(aiSubSystemOptions.getHandler());
        instance.setCustomExecutor(aiSubSystemOptions.getExecutor());
        instance.setCustomCoroutineScope(aiSubSystemOptions.getCoroutineScope());
        SDKLog.init(aiSubSystemOptions.getContext(), z);
        AIUnit.Companion.init(aiSubSystemOptions.getContext(), connectionCallback, z);
    }

    public static /* synthetic */ void init$default(AiSubSystemOptions aiSubSystemOptions, ConnectionCallback connectionCallback, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            connectionCallback = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        init(aiSubSystemOptions, connectionCallback, z);
    }

    @JvmStatic
    public static final boolean isAiSubSystemSupported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PlatformUtils.isAiSubSystemSupported(context);
    }

    @JvmStatic
    public static final void registerConnectionCallback(ConnectionCallback connectionCallback) {
        Intrinsics.checkNotNullParameter(connectionCallback, Constants.METHOD_CALLBACK);
        AIUnit.Companion.addCallback(connectionCallback);
    }

    @JvmStatic
    public static final void release() {
        AIUnit.Companion.destroy();
    }

    @JvmStatic
    public static final void unregisterConnectionCallback(ConnectionCallback connectionCallback) {
        Intrinsics.checkNotNullParameter(connectionCallback, Constants.METHOD_CALLBACK);
        AIUnit.Companion.remove(connectionCallback);
    }
}
