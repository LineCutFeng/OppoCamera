package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.IBinder;
import com.oplus.ocs.base.common.AuthResult;
import com.oplus.ocs.base.common.api.f;

/* loaded from: classes11.dex */
public interface nge {
    int a();

    <T> void addQueue(f<T> fVar);

    void connect();

    void disconnect();

    AuthResult getAuthResult();

    IBinder getRemoteService();

    boolean isConnected();

    void setOnConnectionFailedListener(m9e m9e, Handler handler);

    void setOnConnectionSucceedListener(n9e n9e, Handler handler);
}
