package com.oplus.aisubsystem.core.client;

import android.os.Bundle;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.Constants;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\rH&J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u0014\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u0014\u0010\u0017\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&¨\u0006\u0019"}, d2 = {"Lcom/oplus/aisubsystem/core/client/IAiClient;", "", Action.LIFE_CIRCLE_VALUE_DESTROY, "", "getRunningInfo", "Landroid/os/Bundle;", "getRunningType", "", "getUnitState", "infer", "framePackage", "Lcom/oplus/aiunit/core/FramePackage;", "isActive", "", "isSupported", "prepare", "paramPackage", "Lcom/oplus/aiunit/core/ParamPackage;", "registerUnitStatus", Constants.METHOD_CALLBACK, "Lcom/oplus/aisubsystem/core/client/AiClientCallback;", "release", "start", Action.LIFE_CIRCLE_VALUE_STOP, "unregisterUnitStatus", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface IAiClient {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void start$default(IAiClient iAiClient, ParamPackage paramPackage, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    paramPackage = null;
                }
                iAiClient.start(paramPackage);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
        }

        public static /* synthetic */ void stop$default(IAiClient iAiClient, ParamPackage paramPackage, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    paramPackage = null;
                }
                iAiClient.stop(paramPackage);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stop");
        }
    }

    void destroy();

    Bundle getRunningInfo();

    int getRunningType();

    int getUnitState();

    void infer(FramePackage framePackage);

    boolean isActive();

    boolean isSupported();

    void prepare(ParamPackage paramPackage);

    void registerUnitStatus(AiClientCallback aiClientCallback);

    void release(ParamPackage paramPackage);

    void start(ParamPackage paramPackage);

    void stop(ParamPackage paramPackage);

    void unregisterUnitStatus(AiClientCallback aiClientCallback);
}
