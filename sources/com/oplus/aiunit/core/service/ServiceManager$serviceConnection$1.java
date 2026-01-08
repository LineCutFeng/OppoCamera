package com.oplus.aiunit.core.service;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.auth.AuthCallback;
import com.oplus.aiunit.auth.AuthClient;
import com.oplus.aiunit.core.IService;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.data.ParamsKt;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.service.ServiceManager;
import com.oplus.aiunit.core.utils.AILog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ServiceManager.kt */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/oplus/aiunit/core/service/ServiceManager$serviceConnection$1", "Landroid/content/ServiceConnection;", "onServiceConnected", "", "name", "Landroid/content/ComponentName;", NotificationCompat.CATEGORY_SERVICE, "Landroid/os/IBinder;", "onServiceDisconnected", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ServiceManager$serviceConnection$1 implements ServiceConnection {
    final /* synthetic */ ServiceManager this$0;

    public ServiceManager$serviceConnection$1(ServiceManager serviceManager) {
        this.this$0 = serviceManager;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IService iService;
        boolean z;
        ParamPackage authorizeAfterConnect;
        int paramInt;
        AILog.i("ServiceManager", "onServiceConnected");
        this.this$0.mainHandler.removeMessages(100);
        Object obj = this.this$0.serviceLock;
        ServiceManager serviceManager = this.this$0;
        synchronized (obj) {
            serviceManager.mService = IService.Stub.asInterface(iBinder);
            serviceManager.serviceLatch.countDown();
            iService = serviceManager.mService;
            if (iService == null) {
                AILog.e("ServiceManager", "current app can't get service, please check permission");
                z = true;
            } else {
                z = false;
            }
            Unit unit = Unit.INSTANCE;
        }
        if (z) {
            this.this$0.notifyConnectFailed(ErrorCode.kErrorAuthorizeFail.value());
            this.this$0.destroy();
            return;
        }
        if (iService != null) {
            try {
                IBinder asBinder = iService.asBinder();
                if (asBinder != null) {
                    asBinder.linkToDeath(this.this$0, 0);
                }
            } catch (RemoteException e) {
                AILog.e("ServiceManager", "linkToDeath failed: " + e.getMessage());
                this.this$0.notifyConnectFailed(ErrorCode.kErrorInvalidServiceState.value());
                this.this$0.destroy();
                return;
            }
        }
        try {
            authorizeAfterConnect = this.this$0.authorizeAfterConnect();
            paramInt = authorizeAfterConnect.getParamInt(ParamsKt.PARAM_KEY_ERROR_CODE);
        } catch (RemoteException e2) {
            AILog.e("ServiceManager", "onServiceConnected exception: " + e2.getMessage());
        }
        if (paramInt != ErrorCode.kErrorNone.value()) {
            AILog.e("ServiceManager", "authorizeAfterConnect failed, code = " + paramInt);
            this.this$0.serviceLatch.countDown();
            this.this$0.notifyConnectFailed(paramInt);
            this.this$0.destroy();
            return;
        }
        boolean paramBoolean = authorizeAfterConnect.getParamBoolean(ParamsKt.PARAM_KEY_AIUNIT_OCS_SWITCH);
        AILog.i("ServiceManager", "onServiceConnected serverOcsAuthEnable = " + paramBoolean);
        if (paramBoolean) {
            AuthClient authClient = this.this$0.authClient;
            AuthClient authClient2 = null;
            if (authClient == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authClient");
                authClient = null;
            }
            if (authClient.isOcsAuthMode()) {
                AuthClient authClient3 = this.this$0.authClient;
                if (authClient3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("authClient");
                } else {
                    authClient2 = authClient3;
                }
                authClient2.authorize(new AuthCallback(this.this$0) { // from class: com.oplus.aiunit.core.service.ServiceManager$serviceConnection$1$onServiceConnected$2
                    final /* synthetic */ ServiceManager this$0;

                    {
                        this.this$0 = r1;
                    }

                    @Override // com.oplus.aiunit.auth.AuthCallback
                    public void onFail(int i) {
                        this.this$0.notifyConnectFailed(ErrorCode.kErrorAuthorizeFail.value());
                        this.this$0.destroy();
                    }

                    @Override // com.oplus.aiunit.auth.AuthCallback
                    public void onSuccess() {
                        this.this$0.notifyConnectSuccess();
                    }
                });
                this.this$0.setState(ServiceManager.ConnectState.CONNECTED);
            }
        }
        this.this$0.notifyConnectSuccess();
        this.this$0.setState(ServiceManager.ConnectState.CONNECTED);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        AILog.w("ServiceManager", "onServiceDisconnected");
        this.this$0.detectorMap.clear();
        if (this.this$0.isConnected()) {
            this.this$0.notifyDisconnect();
        }
        this.this$0.setState(ServiceManager.ConnectState.DISCONNECT);
        this.this$0.unbind();
    }
}
