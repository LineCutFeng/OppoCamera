package com.oplus.synergy.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.heytap.synergy.api.ISynergyService;
import com.heytap.synergy.api.Response;
import com.heytap.synergy.api.router.SynergyFileTransferCallbackRouter;
import com.heytap.synergy.api.router.SynergyResponseCallbackRouter;
import com.heytap.synergy.sdk.bean.DisplayState;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.aol;
import com.oplus.aiunit.vision.col;
import com.oplus.aiunit.vision.dol;
import com.oplus.aiunit.vision.jol;
import com.oplus.synergy.api.FileInfo;
import com.oplus.synergy.sdk.bean.SynergyFileInfo;
import com.oplus.synergy.sdk.listener.SynergyClientManagerDelegate;
import com.oplus.synergy.sdk.listener.SynergyFileTransferCallback;
import com.oplus.synergy.sdk.listener.SynergyResponseCallback;
import java.util.List;

/* loaded from: classes9.dex */
public class SynergyClient implements ISynergyClient {
    private static final String FEATURE_PCCONNECT = "oplus.software.pcconnect.support";
    private static final String FEATURE_PCCONNECT_DISABLED = "oplus.heysynergy.pcconnect.disable";
    private static final String TAG = "SynergyClient";
    private Context mContext;
    private boolean mIsBind;
    private SynergyClientManagerDelegate mManagerDelegate;
    private ISynergyService mService;
    private ServiceConnection mServiceConnection = new ServiceConnection() { // from class: com.oplus.synergy.sdk.SynergyClient.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.d(SynergyClient.TAG, "onServiceConnected");
            SynergyClient.this.mService = ISynergyService.Stub.asInterface(iBinder);
            if (SynergyClient.this.mService != null) {
                SynergyClient.this.mIsBind = true;
                try {
                    SynergyClient.this.mService.registerFileTransferCallback(SynergyClient.this.mSynergyFileTransferCallbackRouter);
                    SynergyClient.this.mService.registerTVStreamCallback(SynergyClient.this.mSynergyTVStreamCallbackRouter);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                if (SynergyClient.this.mManagerDelegate != null) {
                    SynergyClient.this.mManagerDelegate.onOpen();
                    return;
                }
                return;
            }
            Log.e(SynergyClient.TAG, "onServiceConnected but ISynergyService is null");
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d(SynergyClient.TAG, "onServiceDisconnected");
            SynergyClient.this.mService = null;
            SynergyClient.this.mIsBind = false;
            if (SynergyClient.this.mManagerDelegate != null) {
                SynergyClient.this.mManagerDelegate.onClose();
            }
        }
    };
    private SynergyFileTransferCallbackRouter mSynergyFileTransferCallbackRouter = new SynergyFileTransferCallbackRouter();
    private SynergyResponseCallbackRouter mSynergyTVStreamCallbackRouter = new SynergyResponseCallbackRouter();

    public SynergyClient(Context context) {
        this.mContext = context;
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
            return iSynergyService.dragFileOnRemote(TransferUtils.filesListTransfer(list));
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
        al2.a(new StringBuilder("open mIsBind:"), this.mIsBind, TAG);
        SynergyClientManagerDelegate synergyClientManagerDelegate = this.mManagerDelegate;
        if (synergyClientManagerDelegate == null) {
            Log.d(TAG, "not register SynergyClientManagerDelegate");
        } else if (!this.mIsBind) {
            Intent intent = new Intent();
            intent.setAction("com.heytap.synergy.service.command");
            intent.setPackage(SynergyClientBuilder.SYNERGY_PACKAGE_NAME);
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
            return iSynergyService.openFileOnRemote(com.heytap.synergy.api.FileInfo.fromSynergyFileInfo(TransferUtils.transfer(synergyFileInfo)));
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
    public void registerFileTransferCallback(final SynergyFileTransferCallback synergyFileTransferCallback) {
        SynergyFileTransferCallbackRouter synergyFileTransferCallbackRouter = this.mSynergyFileTransferCallbackRouter;
        if (synergyFileTransferCallbackRouter != null) {
            synergyFileTransferCallbackRouter.setAppCallback(new dol() { // from class: com.oplus.synergy.sdk.SynergyClient.2
                @Override // com.oplus.aiunit.vision.dol
                public void onDisplayStateChange(DisplayState displayState) {
                    synergyFileTransferCallback.onDisplayStateChange(TransferUtils.transfer(displayState));
                }

                @Override // com.oplus.aiunit.vision.dol
                public void onFileOpen(aol aol) {
                    synergyFileTransferCallback.onFileOpen(TransferUtils.transfer(aol));
                }

                @Override // com.oplus.aiunit.vision.dol
                public void onFileOpenFail(aol aol) {
                    synergyFileTransferCallback.onFileOpenFail(TransferUtils.transfer(aol));
                }

                @Override // com.oplus.aiunit.vision.dol
                public boolean onFileOpenSaved(String str, String str2) {
                    return synergyFileTransferCallback.onFileOpenSaved(str, str2);
                }

                @Override // com.oplus.aiunit.vision.dol
                public void onFileOpenSuccess(aol aol) {
                    synergyFileTransferCallback.onFileOpenSuccess(TransferUtils.transfer(aol));
                }

                @Override // com.oplus.aiunit.vision.dol
                public List<aol> onGetFileInfo(col col) {
                    return TransferUtils.transfer(synergyFileTransferCallback.onGetFileInfo(TransferUtils.transfer(col)));
                }
            });
            ISynergyService iSynergyService = this.mService;
            if (iSynergyService != null && this.mIsBind) {
                iSynergyService.registerFileTransferCallback(this.mSynergyFileTransferCallbackRouter);
            }
        }
    }

    @Override // com.oplus.synergy.sdk.ISynergyClient
    public void registerResponseCallback(final SynergyResponseCallback synergyResponseCallback) {
        SynergyResponseCallbackRouter synergyResponseCallbackRouter = this.mSynergyTVStreamCallbackRouter;
        if (synergyResponseCallbackRouter != null) {
            synergyResponseCallbackRouter.setCallback(new jol() { // from class: com.oplus.synergy.sdk.SynergyClient.3
                @Override // com.oplus.aiunit.vision.jol
                public void onCallback(Response response) {
                    synergyResponseCallback.onCallback(TransferUtils.transfer(response));
                }

                @Override // com.oplus.aiunit.vision.jol
                public void onWebSocketConnected() {
                    synergyResponseCallback.onWebSocketConnected();
                }

                @Override // com.oplus.aiunit.vision.jol
                public void onWebSocketDisConnected() {
                    synergyResponseCallback.onWebSocketDisConnected();
                }
            });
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
