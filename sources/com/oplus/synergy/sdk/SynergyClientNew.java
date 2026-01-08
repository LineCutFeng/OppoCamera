package com.oplus.synergy.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.aiunit.vision.al2;
import com.oplus.synergy.api.FileInfo;
import com.oplus.synergy.api.ISynergyService;
import com.oplus.synergy.api.router.SynergyFileTransferCallbackRouter;
import com.oplus.synergy.api.router.SynergyResponseCallbackRouter;
import com.oplus.synergy.sdk.bean.SynergyFileInfo;
import com.oplus.synergy.sdk.listener.SynergyClientManagerDelegate;
import com.oplus.synergy.sdk.listener.SynergyFileTransferCallback;
import com.oplus.synergy.sdk.listener.SynergyResponseCallback;
import java.util.List;

/* loaded from: classes9.dex */
public class SynergyClientNew implements ISynergyClient {
    private static final String FEATURE_PCCONNECT = "oplus.software.pcconnect.support";
    private static final String FEATURE_PCCONNECT_DISABLED = "oplus.heysynergy.pcconnect.disable";
    private static final String LINKER_PACKAGE = "com.oplus.linker";
    private static final String TAG = "SynergyClient";
    private Context mContext;
    private boolean mIsBind;
    private SynergyClientManagerDelegate mManagerDelegate;
    private ISynergyService mService;
    private ServiceConnection mServiceConnection = new ServiceConnection() { // from class: com.oplus.synergy.sdk.SynergyClientNew.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.d(SynergyClientNew.TAG, "onServiceConnected");
            SynergyClientNew.this.mService = ISynergyService.Stub.asInterface(iBinder);
            if (SynergyClientNew.this.mService != null) {
                SynergyClientNew.this.mIsBind = true;
                try {
                    SynergyClientNew.this.mService.registerFileTransferCallback(SynergyClientNew.this.mSynergyFileTransferCallbackRouter);
                    SynergyClientNew.this.mService.registerTVStreamCallback(SynergyClientNew.this.mSynergyTVStreamCallbackRouter);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                if (SynergyClientNew.this.mManagerDelegate != null) {
                    SynergyClientNew.this.mManagerDelegate.onOpen();
                    return;
                }
                return;
            }
            Log.e(SynergyClientNew.TAG, "onServiceConnected but ISynergyService is null");
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d(SynergyClientNew.TAG, "onServiceDisconnected");
            SynergyClientNew.this.mService = null;
            SynergyClientNew.this.mIsBind = false;
            if (SynergyClientNew.this.mManagerDelegate != null) {
                SynergyClientNew.this.mManagerDelegate.onClose();
            }
        }
    };
    private SynergyFileTransferCallbackRouter mSynergyFileTransferCallbackRouter = new SynergyFileTransferCallbackRouter();
    private SynergyResponseCallbackRouter mSynergyTVStreamCallbackRouter = new SynergyResponseCallbackRouter();

    public SynergyClientNew(Context context) {
        this.mContext = context;
    }

    private boolean checkMergeFlag(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            boolean z = packageManager.getApplicationInfo("com.oplus.linker", 128).metaData.getBoolean("heysynergy_op_merge");
            Log.d(TAG, "merge flag result -> " + z);
            return z;
        } catch (Exception e) {
            Log.e(TAG, "get package error" + e);
            return false;
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public void close() {
        al2.a(new StringBuilder("close mIsBind:"), this.mIsBind, TAG);
        if (this.mIsBind) {
            this.mIsBind = false;
            SynergyClientManagerDelegate synergyClientManagerDelegate = this.mManagerDelegate;
            if (synergyClientManagerDelegate != null) {
                synergyClientManagerDelegate.onClose();
            }
            try {
                this.mService.unregisterFileTransferCallback(this.mSynergyFileTransferCallbackRouter);
                this.mService.unregisterTVStreamCallback(this.mSynergyTVStreamCallbackRouter);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            this.mContext.unbindService(this.mServiceConnection);
            return;
        }
        Log.d(TAG, "is closing");
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public int dragFileOnRemote(List<FileInfo> list) {
        ISynergyService iSynergyService = this.mService;
        if (iSynergyService == null) {
            return -3;
        }
        try {
            return iSynergyService.dragFileOnRemote(list);
        } catch (RemoteException e) {
            e.printStackTrace();
            return -3;
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public int getDisplayState() {
        ISynergyService iSynergyService = this.mService;
        if (iSynergyService == null) {
            return -1;
        }
        try {
            return iSynergyService.getDisplayState();
        } catch (RemoteException e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public String getSdkVersion() {
        ISynergyService iSynergyService = this.mService;
        if (iSynergyService == null) {
            return "service not connected";
        }
        try {
            return iSynergyService.getSdkVersion();
        } catch (RemoteException e) {
            e.printStackTrace();
            return "RemoteException";
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public boolean isCastingPC() {
        ISynergyService iSynergyService = this.mService;
        if (iSynergyService == null) {
            Log.e(TAG, "mService = null");
            return false;
        }
        try {
            return iSynergyService.isCastingPC();
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public boolean isConnected() {
        ISynergyService iSynergyService = this.mService;
        if (iSynergyService == null) {
            Log.e(TAG, "mService = null");
            return false;
        }
        try {
            return iSynergyService.isConnected();
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public boolean isPCConnectSupport() {
        ISynergyService iSynergyService = this.mService;
        if (iSynergyService == null) {
            Log.e(TAG, "mService = null");
            return false;
        }
        try {
            return iSynergyService.isPCConnectSupport();
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public void linkToDeath(IBinder.DeathRecipient deathRecipient) {
        if (this.mService != null) {
            try {
                Log.d("SynergyClientManager", "linkToDeath");
                this.mService.asBinder().linkToDeath(deathRecipient, 0);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public void open() {
        String str;
        al2.a(new StringBuilder("open mIsBind:"), this.mIsBind, TAG);
        SynergyClientManagerDelegate synergyClientManagerDelegate = this.mManagerDelegate;
        if (synergyClientManagerDelegate == null) {
            Log.d(TAG, "not register SynergyClientManagerDelegate");
        } else if (!this.mIsBind) {
            Intent intent = new Intent();
            intent.setAction("com.oplus.synergy.service.command");
            if (!checkMergeFlag(this.mContext)) {
                intent.setPackage(SynergyClientBuilder.SYNERGY_PACKAGE_NAME_NEW);
                str = "1111";
            } else {
                intent.setPackage("com.oplus.linker");
                str = "22222";
            }
            Log.d(TAG, str);
            this.mContext.bindService(intent, this.mServiceConnection, 1);
        } else {
            synergyClientManagerDelegate.onOpen();
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public int openFileOnRemote(SynergyFileInfo synergyFileInfo) {
        ISynergyService iSynergyService = this.mService;
        if (iSynergyService == null) {
            return -3;
        }
        try {
            return iSynergyService.openFileOnRemote(FileInfo.fromSynergyFileInfo(synergyFileInfo));
        } catch (RemoteException e) {
            e.printStackTrace();
            return -3;
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public void registerClientManagerDelegate(SynergyClientManagerDelegate synergyClientManagerDelegate) {
        this.mManagerDelegate = synergyClientManagerDelegate;
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public void registerFileTransferCallback(SynergyFileTransferCallback synergyFileTransferCallback) {
        SynergyFileTransferCallbackRouter synergyFileTransferCallbackRouter = this.mSynergyFileTransferCallbackRouter;
        if (synergyFileTransferCallbackRouter != null) {
            synergyFileTransferCallbackRouter.setAppCallback(synergyFileTransferCallback);
            ISynergyService iSynergyService = this.mService;
            if (iSynergyService != null && this.mIsBind) {
                iSynergyService.registerFileTransferCallback(this.mSynergyFileTransferCallbackRouter);
            }
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public void registerResponseCallback(SynergyResponseCallback synergyResponseCallback) {
        SynergyResponseCallbackRouter synergyResponseCallbackRouter = this.mSynergyTVStreamCallbackRouter;
        if (synergyResponseCallbackRouter != null) {
            synergyResponseCallbackRouter.setCallback(synergyResponseCallback);
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public boolean setCommand(String str, String str2) {
        ISynergyService iSynergyService = this.mService;
        if (iSynergyService == null) {
            return false;
        }
        try {
            return iSynergyService.setCommand(str, str2);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public void startMirrorCast() {
        ISynergyService iSynergyService = this.mService;
        if (iSynergyService == null) {
            Log.e(TAG, "mService = null");
            return;
        }
        try {
            iSynergyService.startMirrorCast();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public void stopMirrorCast() {
        ISynergyService iSynergyService = this.mService;
        if (iSynergyService == null) {
            Log.e(TAG, "mService = null");
            return;
        }
        try {
            iSynergyService.stopMirrorCast();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public int transFileState(int i, String str) {
        ISynergyService iSynergyService = this.mService;
        if (iSynergyService == null) {
            return -3;
        }
        try {
            return iSynergyService.transFileState(i, str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return -3;
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public void unRegisterClientManagerDelegate() {
        this.mManagerDelegate = null;
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public void unRegisterResponseCallback(SynergyResponseCallback synergyResponseCallback) {
        SynergyResponseCallbackRouter synergyResponseCallbackRouter = this.mSynergyTVStreamCallbackRouter;
        if (synergyResponseCallbackRouter != null) {
            synergyResponseCallbackRouter.setCallback(null);
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public void unlinkToDeath(IBinder.DeathRecipient deathRecipient) {
        Log.d("SynergyClientManager", "unlinkToDeath");
        ISynergyService iSynergyService = this.mService;
        if (iSynergyService != null) {
            iSynergyService.asBinder().unlinkToDeath(deathRecipient, 0);
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public void unregisterFileTransferCallback(SynergyFileTransferCallback synergyFileTransferCallback) {
        SynergyFileTransferCallbackRouter synergyFileTransferCallbackRouter = this.mSynergyFileTransferCallbackRouter;
        if (synergyFileTransferCallbackRouter != null) {
            synergyFileTransferCallbackRouter.setAppCallback(null);
            ISynergyService iSynergyService = this.mService;
            if (iSynergyService != null && this.mIsBind) {
                iSynergyService.unregisterFileTransferCallback(this.mSynergyFileTransferCallbackRouter);
            }
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public boolean setCommand(String str, String str2, String str3) {
        ISynergyService iSynergyService = this.mService;
        if (iSynergyService == null) {
            Log.e(TAG, "mService = null");
            return false;
        }
        try {
            return iSynergyService.setCommandWithCategory(str, str2, str3);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public void open(Intent intent) {
        al2.a(new StringBuilder("open with intent, mIsBind:"), this.mIsBind, TAG);
        SynergyClientManagerDelegate synergyClientManagerDelegate = this.mManagerDelegate;
        if (synergyClientManagerDelegate == null) {
            Log.d(TAG, "not register SynergyClientManagerDelegate");
        } else if (!this.mIsBind) {
            this.mContext.bindService(intent, this.mServiceConnection, 1);
        } else {
            synergyClientManagerDelegate.onOpen();
        }
    }
}
