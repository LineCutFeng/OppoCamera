package com.oplus.aiunit.core;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import com.oplus.aiunit.core.callback.ConnectionCallback;
import com.oplus.aiunit.core.data.DetectData;
import com.oplus.aiunit.core.data.DetectInfo;
import com.oplus.aiunit.core.data.ServiceType;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.service.IServiceManager;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIUnit.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/core/AIUnit;", "", "()V", "Companion", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AIUnit {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AIUnit";

    /* compiled from: AIUnit.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0006H\u0007J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000e\u001a\u00020\u0004H\u0007J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J$\u0010\u0014\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J&\u0010\u0015\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\rH\u0007J\u001a\u0010\u0019\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u001a\u001a\u00020\u0013H\u0007J\b\u0010\u001b\u001a\u00020\u0017H\u0007J$\u0010\u001c\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0004H\u0007J\u0018\u0010 \u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004H\u0007J\u0018\u0010!\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004H\u0007J\u0010\u0010#\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/core/AIUnit$Companion;", "", "()V", "TAG", "", "addCallback", "", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/core/callback/ConnectionCallback;", Action.LIFE_CIRCLE_VALUE_DESTROY, "getDetectData", "Lcom/oplus/aiunit/core/data/DetectData;", "context", "Landroid/content/Context;", "detectName", "extras", "Landroid/os/Bundle;", "getStableRunningInfo", "getUnitState", "", "getUnstableRunningInfo", "init", "debug", "", "isAIUnitCompatSupported", "isAIUnitSupported", "minVersionCode", "isConnected", "isDetectSupported", "isDeviceSupported", "isHardwareBitmapSupported", "isStartedAndAvailable", "isUnitSupported", "queryDetectInfo", "Lcom/oplus/aiunit/core/data/DetectInfo;", EventType.STATE_PACKAGE_CHANGED_REMOVE, "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ DetectData getDetectData$default(Companion companion, Context context, String str, Bundle bundle, int i, Object obj) {
            if ((i & 4) != 0) {
                bundle = null;
            }
            return companion.getDetectData(context, str, bundle);
        }

        public static /* synthetic */ int getUnitState$default(Companion companion, Context context, String str, Bundle bundle, int i, Object obj) {
            if ((i & 4) != 0) {
                bundle = null;
            }
            return companion.getUnitState(context, str, bundle);
        }

        public static /* synthetic */ Bundle getUnstableRunningInfo$default(Companion companion, Context context, String str, Bundle bundle, int i, Object obj) {
            if ((i & 4) != 0) {
                bundle = null;
            }
            return companion.getUnstableRunningInfo(context, str, bundle);
        }

        public static /* synthetic */ void init$default(Companion companion, Context context, ConnectionCallback connectionCallback, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                connectionCallback = null;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            companion.init(context, connectionCallback, z);
        }

        public static /* synthetic */ boolean isAIUnitSupported$default(Companion companion, Context context, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 400001;
            }
            return companion.isAIUnitSupported(context, i);
        }

        public static /* synthetic */ boolean isDetectSupported$default(Companion companion, Context context, String str, Bundle bundle, int i, Object obj) {
            if ((i & 4) != 0) {
                bundle = null;
            }
            return companion.isDetectSupported(context, str, bundle);
        }

        @JvmStatic
        public final void addCallback(ConnectionCallback connectionCallback) {
            Intrinsics.checkNotNullParameter(connectionCallback, Constants.METHOD_CALLBACK);
            IServiceManager.Companion.getInstance().addConnectionCallback(connectionCallback);
        }

        @JvmStatic
        public final void destroy() {
            IServiceManager.Companion.getInstance().destroy();
        }

        @JvmStatic
        @JvmOverloads
        public final DetectData getDetectData(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "detectName");
            return getDetectData$default(this, context, str, null, 4, null);
        }

        @JvmStatic
        public final Bundle getStableRunningInfo(String str) {
            Intrinsics.checkNotNullParameter(str, "detectName");
            return IServiceManager.Companion.getInstance().getRunningUnitInfo(str);
        }

        @JvmStatic
        public final int getUnitState(Context context, String str, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "detectName");
            return AIProtocol.getUnitState(context, str, bundle);
        }

        @JvmStatic
        @JvmOverloads
        public final Bundle getUnstableRunningInfo(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "detectName");
            return getUnstableRunningInfo$default(this, context, str, null, 4, null);
        }

        @JvmStatic
        @JvmOverloads
        public final void init(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            init$default(this, context, null, false, 6, null);
        }

        @JvmStatic
        public final boolean isAIUnitCompatSupported(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return AIProtocol.isAIUnitCompatSupported(context);
        }

        @JvmStatic
        @JvmOverloads
        public final boolean isAIUnitSupported(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return isAIUnitSupported$default(this, context, 0, 2, null);
        }

        @JvmStatic
        public final boolean isConnected() {
            return IServiceManager.Companion.getInstance().isConnected();
        }

        @JvmStatic
        @JvmOverloads
        public final boolean isDetectSupported(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "detectName");
            return isDetectSupported$default(this, context, str, null, 4, null);
        }

        @JvmStatic
        public final boolean isDeviceSupported(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return AIProtocol.isDeviceSupported(context);
        }

        @JvmStatic
        public final boolean isHardwareBitmapSupported(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return AIProtocol.isHardwareBitmapSupported(context);
        }

        @JvmStatic
        public final boolean isStartedAndAvailable(String str) {
            Intrinsics.checkNotNullParameter(str, "detectName");
            return IServiceManager.Companion.getInstance().isStarted(str);
        }

        @Deprecated(message = "no use", replaceWith = @ReplaceWith(expression = "isDetectSupported", imports = {}))
        @JvmStatic
        public final boolean isUnitSupported(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "detectName");
            return AIProtocol.isUnitSupported(context, str);
        }

        @Deprecated(message = "No longer use", replaceWith = @ReplaceWith(expression = "getDetectData", imports = {}))
        @JvmStatic
        public final DetectInfo queryDetectInfo(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "detectName");
            return AISettings.getDetectData$default(context, str, null, 4, null).toDetectInfo();
        }

        @JvmStatic
        public final void remove(ConnectionCallback connectionCallback) {
            Intrinsics.checkNotNullParameter(connectionCallback, Constants.METHOD_CALLBACK);
            IServiceManager.Companion.getInstance().removeConnectionCallback(connectionCallback);
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        public final DetectData getDetectData(Context context, String str, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "detectName");
            return AISettings.getDetectData(context, str, bundle);
        }

        @JvmStatic
        @JvmOverloads
        public final Bundle getUnstableRunningInfo(Context context, String str, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "detectName");
            Bundle stableRunningInfo = getStableRunningInfo(str);
            return stableRunningInfo == null ? getDetectData(context, str, bundle).getData() : stableRunningInfo;
        }

        @JvmStatic
        @JvmOverloads
        public final void init(Context context, ConnectionCallback connectionCallback) {
            Intrinsics.checkNotNullParameter(context, "context");
            init$default(this, context, connectionCallback, false, 4, null);
        }

        @JvmStatic
        @JvmOverloads
        public final boolean isAIUnitSupported(Context context, int i) {
            Intrinsics.checkNotNullParameter(context, "context");
            return AIProtocol.isAIUnitSupported(context, i);
        }

        @JvmStatic
        @JvmOverloads
        public final boolean isDetectSupported(Context context, String str, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "detectName");
            return AIProtocol.isDetectSupported(context, str, bundle);
        }

        @JvmStatic
        @JvmOverloads
        public final void init(Context context, ConnectionCallback connectionCallback, boolean z) {
            boolean isEnabled;
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                if (Trace.isEnabled()) {
                    Trace.beginSection("AIUnit#init");
                }
                AILog.init(context, z);
                ServiceType acquireServiceType = AIProtocol.acquireServiceType(context);
                AILog.i(AIUnit.TAG, "init for service: " + acquireServiceType);
                if (acquireServiceType == ServiceType.NONE) {
                    if (connectionCallback != null) {
                        connectionCallback.onServiceConnectFailed(ErrorCode.kErrorDeviceNotSupported.value());
                    }
                    if (!isEnabled) {
                        return;
                    }
                    return;
                }
                IServiceManager.Companion.getInstance().init(context, connectionCallback, acquireServiceType);
                if (Trace.isEnabled()) {
                    Trace.endSection();
                }
            } finally {
                if (Trace.isEnabled()) {
                    Trace.endSection();
                }
            }
        }
    }

    private AIUnit() {
    }

    @JvmStatic
    public static final void addCallback(ConnectionCallback connectionCallback) {
        Companion.addCallback(connectionCallback);
    }

    @JvmStatic
    public static final void destroy() {
        Companion.destroy();
    }

    @JvmStatic
    @JvmOverloads
    public static final DetectData getDetectData(Context context, String str) {
        return Companion.getDetectData(context, str);
    }

    @JvmStatic
    public static final Bundle getStableRunningInfo(String str) {
        return Companion.getStableRunningInfo(str);
    }

    @JvmStatic
    public static final int getUnitState(Context context, String str, Bundle bundle) {
        return Companion.getUnitState(context, str, bundle);
    }

    @JvmStatic
    @JvmOverloads
    public static final Bundle getUnstableRunningInfo(Context context, String str) {
        return Companion.getUnstableRunningInfo(context, str);
    }

    @JvmStatic
    @JvmOverloads
    public static final void init(Context context) {
        Companion.init(context);
    }

    @JvmStatic
    public static final boolean isAIUnitCompatSupported(Context context) {
        return Companion.isAIUnitCompatSupported(context);
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean isAIUnitSupported(Context context) {
        return Companion.isAIUnitSupported(context);
    }

    @JvmStatic
    public static final boolean isConnected() {
        return Companion.isConnected();
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean isDetectSupported(Context context, String str) {
        return Companion.isDetectSupported(context, str);
    }

    @JvmStatic
    public static final boolean isDeviceSupported(Context context) {
        return Companion.isDeviceSupported(context);
    }

    @JvmStatic
    public static final boolean isHardwareBitmapSupported(Context context) {
        return Companion.isHardwareBitmapSupported(context);
    }

    @JvmStatic
    public static final boolean isStartedAndAvailable(String str) {
        return Companion.isStartedAndAvailable(str);
    }

    @Deprecated(message = "no use", replaceWith = @ReplaceWith(expression = "isDetectSupported", imports = {}))
    @JvmStatic
    public static final boolean isUnitSupported(Context context, String str) {
        return Companion.isUnitSupported(context, str);
    }

    @Deprecated(message = "No longer use", replaceWith = @ReplaceWith(expression = "getDetectData", imports = {}))
    @JvmStatic
    public static final DetectInfo queryDetectInfo(Context context, String str) {
        return Companion.queryDetectInfo(context, str);
    }

    @JvmStatic
    public static final void remove(ConnectionCallback connectionCallback) {
        Companion.remove(connectionCallback);
    }

    @JvmStatic
    @JvmOverloads
    public static final DetectData getDetectData(Context context, String str, Bundle bundle) {
        return Companion.getDetectData(context, str, bundle);
    }

    @JvmStatic
    @JvmOverloads
    public static final Bundle getUnstableRunningInfo(Context context, String str, Bundle bundle) {
        return Companion.getUnstableRunningInfo(context, str, bundle);
    }

    @JvmStatic
    @JvmOverloads
    public static final void init(Context context, ConnectionCallback connectionCallback) {
        Companion.init(context, connectionCallback);
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean isAIUnitSupported(Context context, int i) {
        return Companion.isAIUnitSupported(context, i);
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean isDetectSupported(Context context, String str, Bundle bundle) {
        return Companion.isDetectSupported(context, str, bundle);
    }

    @JvmStatic
    @JvmOverloads
    public static final void init(Context context, ConnectionCallback connectionCallback, boolean z) {
        Companion.init(context, connectionCallback, z);
    }
}
