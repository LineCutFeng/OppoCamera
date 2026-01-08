package com.oplus.cast.service.sdk;

import android.content.ComponentName;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.cast.service.sdk.ICastModeFlagChangeListener;
import com.oplus.cast.service.sdk.IConnectStateListener;
import com.oplus.cast.service.sdk.IContextDataSource;
import com.oplus.cast.service.sdk.IDeviceControlListener;
import com.oplus.cast.service.sdk.IDeviceSearchListener;
import com.oplus.cast.service.sdk.IHeyCastPermissionResultListener;
import com.oplus.cast.service.sdk.IPrivacyAndPermissionListener;
import com.oplus.cast.service.sdk.IRemotePlayListener;
import com.oplus.cast.service.sdk.IScreenRecordAuthorizeCallback;
import com.oplus.cast.service.sdk.ISynergyCmdListener;
import java.util.List;

/* loaded from: classes7.dex */
public interface IHeyCastService extends IInterface {
    void addVolume();

    void changeCastMode(int i, Bundle bundle);

    boolean checkHasAgreePrivacy();

    boolean checkHasPartialPermissions(List<String> list);

    boolean checkHasPermission();

    void checkShowPartialPermissions(List<String> list);

    void checkShowPermission();

    void checkShowPrivacy();

    void connectDevice(DeviceInfo deviceInfo);

    boolean disConnectDevice(DeviceInfo deviceInfo);

    List<String> getAllNeedPermissions();

    long getCastServiceVersionCode();

    List<DeviceInfo> getConnectedDevice();

    CastModeFlagInfo getCurrentCastModeFlagInfo();

    long getCurrentProgress();

    String getEngineName();

    int getMirrorState();

    List<DeviceInfo> getMirroringDevice();

    int getPlayState();

    long getRequestId(String str);

    String getSdkVersion();

    List<DeviceInfo> getSearchedContentDeviceList();

    List<DeviceInfo> getSearchedDeviceList();

    List<DeviceInfo> getSearchedMirrorDeviceList();

    boolean getTalkbackStatus();

    VirtualDisplayInfo getVirtualDisplayInfo(int i, Bundle bundle);

    boolean hasDeviceConnected();

    boolean hasSupportMirrorDeviceConnected();

    void infoStreamPlayTrigger(String str);

    void initSdk(int i);

    boolean isGoogleCastSupport();

    boolean isSupportOContent();

    boolean needWaitScreenRecordAuthorize(DeviceInfo deviceInfo);

    void notifyCastLelinkConnected(DeviceInfo deviceInfo);

    void notifyCastLelinkDisConnected(DeviceInfo deviceInfo);

    void notifyChannelState(int i, String str);

    void notifyRemoteCtrlResult(String str, long j);

    void notifyRemoteCustomResult(String str, String str2, long j);

    void notifyTVAbility(int i, Bundle bundle);

    void pause();

    void pauseByType(int i, int i2);

    void prepareMirror(String str, Bundle bundle);

    int queryCurrentCastMode();

    void registerCastModeFlagListener(ICastModeFlagChangeListener iCastModeFlagChangeListener);

    void registerConnectStateListener(IConnectStateListener iConnectStateListener);

    void registerControlListener(IDeviceControlListener iDeviceControlListener);

    void registerDataSourceListener(IContextDataSource iContextDataSource);

    void registerDeviceSearchListener(IDeviceSearchListener iDeviceSearchListener);

    void registerPermissionResultListener(IHeyCastPermissionResultListener iHeyCastPermissionResultListener);

    void registerPrivacyAndPermissionListener(IPrivacyAndPermissionListener iPrivacyAndPermissionListener);

    void registerRemotePlayListener(IRemotePlayListener iRemotePlayListener);

    void registerSynergyCmdListener(ISynergyCmdListener iSynergyCmdListener);

    void resume();

    void resumeByType(int i, int i2);

    void seekTo(int i);

    void sendStreamPlay(String str, Bundle bundle);

    void setMirageVirtualDisplayId(DeviceInfo deviceInfo);

    void setMute(int i);

    int setPowerSaveFlag(boolean z, Bundle bundle);

    int setPrivacyFlag(boolean z, Bundle bundle);

    int setSmallWindowMode(boolean z, int i, ComponentName componentName, Bundle bundle);

    void setVolume(int i);

    void startMirror(DeviceInfo deviceInfo);

    int startMirrorMoreInfo(DeviceInfo deviceInfo, IScreenRecordAuthorizeCallback iScreenRecordAuthorizeCallback, Bundle bundle);

    void startOContent(DeviceInfo deviceInfo, String str, Bundle bundle);

    void startPlayMedia(MediaSource mediaSource);

    void startSearch(int i);

    void startSlide(int i, boolean z);

    void stop();

    void stopMirror();

    void stopMirrorOnDevice(DeviceInfo deviceInfo);

    void stopSearch();

    void stopSlide();

    void subVolume();

    void synergyCallBack(String str);

    void unregisterCastModeFlagListener(ICastModeFlagChangeListener iCastModeFlagChangeListener);

    void unregisterConnectStateListener(IConnectStateListener iConnectStateListener);

    void unregisterControlListener(IDeviceControlListener iDeviceControlListener);

    void unregisterDataSourceListener(IContextDataSource iContextDataSource);

    void unregisterDeviceSearchListener(IDeviceSearchListener iDeviceSearchListener);

    void unregisterPermissionResultListener(IHeyCastPermissionResultListener iHeyCastPermissionResultListener);

    void unregisterPrivacyAndPermissionListener(IPrivacyAndPermissionListener iPrivacyAndPermissionListener);

    void unregisterRemotePlayListener(IRemotePlayListener iRemotePlayListener);

    void unregisterSynergyCmdListener(ISynergyCmdListener iSynergyCmdListener);

    void updateMirrorConfig(int i, Bundle bundle);

    /* loaded from: classes7.dex */
    public static class Default implements IHeyCastService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public boolean checkHasAgreePrivacy() {
            return false;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public boolean checkHasPartialPermissions(List<String> list) {
            return false;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public boolean checkHasPermission() {
            return false;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public boolean disConnectDevice(DeviceInfo deviceInfo) {
            return false;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public List<String> getAllNeedPermissions() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public long getCastServiceVersionCode() {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public List<DeviceInfo> getConnectedDevice() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public CastModeFlagInfo getCurrentCastModeFlagInfo() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public long getCurrentProgress() {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public String getEngineName() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public int getMirrorState() {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public List<DeviceInfo> getMirroringDevice() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public int getPlayState() {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public long getRequestId(String str) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public String getSdkVersion() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public List<DeviceInfo> getSearchedContentDeviceList() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public List<DeviceInfo> getSearchedDeviceList() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public List<DeviceInfo> getSearchedMirrorDeviceList() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public boolean getTalkbackStatus() {
            return false;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public VirtualDisplayInfo getVirtualDisplayInfo(int i, Bundle bundle) {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public boolean hasDeviceConnected() {
            return false;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public boolean hasSupportMirrorDeviceConnected() {
            return false;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public boolean isGoogleCastSupport() {
            return false;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public boolean isSupportOContent() {
            return false;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public boolean needWaitScreenRecordAuthorize(DeviceInfo deviceInfo) {
            return false;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public int queryCurrentCastMode() {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public int setPowerSaveFlag(boolean z, Bundle bundle) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public int setPrivacyFlag(boolean z, Bundle bundle) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public int setSmallWindowMode(boolean z, int i, ComponentName componentName, Bundle bundle) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public int startMirrorMoreInfo(DeviceInfo deviceInfo, IScreenRecordAuthorizeCallback iScreenRecordAuthorizeCallback, Bundle bundle) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void addVolume() {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void checkShowPermission() {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void checkShowPrivacy() {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void pause() {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void resume() {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void stop() {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void stopMirror() {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void stopSearch() {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void stopSlide() {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void subVolume() {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void checkShowPartialPermissions(List<String> list) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void connectDevice(DeviceInfo deviceInfo) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void infoStreamPlayTrigger(String str) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void initSdk(int i) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void notifyCastLelinkConnected(DeviceInfo deviceInfo) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void notifyCastLelinkDisConnected(DeviceInfo deviceInfo) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void registerCastModeFlagListener(ICastModeFlagChangeListener iCastModeFlagChangeListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void registerConnectStateListener(IConnectStateListener iConnectStateListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void registerControlListener(IDeviceControlListener iDeviceControlListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void registerDataSourceListener(IContextDataSource iContextDataSource) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void registerDeviceSearchListener(IDeviceSearchListener iDeviceSearchListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void registerPermissionResultListener(IHeyCastPermissionResultListener iHeyCastPermissionResultListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void registerPrivacyAndPermissionListener(IPrivacyAndPermissionListener iPrivacyAndPermissionListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void registerRemotePlayListener(IRemotePlayListener iRemotePlayListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void registerSynergyCmdListener(ISynergyCmdListener iSynergyCmdListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void seekTo(int i) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void setMirageVirtualDisplayId(DeviceInfo deviceInfo) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void setMute(int i) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void setVolume(int i) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void startMirror(DeviceInfo deviceInfo) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void startPlayMedia(MediaSource mediaSource) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void startSearch(int i) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void stopMirrorOnDevice(DeviceInfo deviceInfo) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void synergyCallBack(String str) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void unregisterCastModeFlagListener(ICastModeFlagChangeListener iCastModeFlagChangeListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void unregisterConnectStateListener(IConnectStateListener iConnectStateListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void unregisterControlListener(IDeviceControlListener iDeviceControlListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void unregisterDataSourceListener(IContextDataSource iContextDataSource) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void unregisterDeviceSearchListener(IDeviceSearchListener iDeviceSearchListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void unregisterPermissionResultListener(IHeyCastPermissionResultListener iHeyCastPermissionResultListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void unregisterPrivacyAndPermissionListener(IPrivacyAndPermissionListener iPrivacyAndPermissionListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void unregisterRemotePlayListener(IRemotePlayListener iRemotePlayListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void unregisterSynergyCmdListener(ISynergyCmdListener iSynergyCmdListener) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void changeCastMode(int i, Bundle bundle) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void notifyChannelState(int i, String str) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void notifyRemoteCtrlResult(String str, long j) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void notifyTVAbility(int i, Bundle bundle) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void pauseByType(int i, int i2) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void prepareMirror(String str, Bundle bundle) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void resumeByType(int i, int i2) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void sendStreamPlay(String str, Bundle bundle) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void startSlide(int i, boolean z) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void updateMirrorConfig(int i, Bundle bundle) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void notifyRemoteCustomResult(String str, String str2, long j) {
        }

        @Override // com.oplus.cast.service.sdk.IHeyCastService
        public void startOContent(DeviceInfo deviceInfo, String str, Bundle bundle) {
        }
    }

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements IHeyCastService {
        private static final String DESCRIPTOR = "com.oplus.cast.service.sdk.IHeyCastService";
        static final int TRANSACTION_addVolume = 24;
        static final int TRANSACTION_changeCastMode = 78;
        static final int TRANSACTION_checkHasAgreePrivacy = 56;
        static final int TRANSACTION_checkHasPartialPermissions = 59;
        static final int TRANSACTION_checkHasPermission = 43;
        static final int TRANSACTION_checkShowPartialPermissions = 60;
        static final int TRANSACTION_checkShowPermission = 42;
        static final int TRANSACTION_checkShowPrivacy = 57;
        static final int TRANSACTION_connectDevice = 13;
        static final int TRANSACTION_disConnectDevice = 14;
        static final int TRANSACTION_getAllNeedPermissions = 58;
        static final int TRANSACTION_getCastServiceVersionCode = 61;
        static final int TRANSACTION_getConnectedDevice = 17;
        static final int TRANSACTION_getCurrentCastModeFlagInfo = 49;
        static final int TRANSACTION_getCurrentProgress = 23;
        static final int TRANSACTION_getEngineName = 1;
        static final int TRANSACTION_getMirrorState = 40;
        static final int TRANSACTION_getMirroringDevice = 39;
        static final int TRANSACTION_getPlayState = 34;
        static final int TRANSACTION_getRequestId = 75;
        static final int TRANSACTION_getSdkVersion = 3;
        static final int TRANSACTION_getSearchedContentDeviceList = 12;
        static final int TRANSACTION_getSearchedDeviceList = 9;
        static final int TRANSACTION_getSearchedMirrorDeviceList = 35;
        static final int TRANSACTION_getTalkbackStatus = 66;
        static final int TRANSACTION_getVirtualDisplayInfo = 65;
        static final int TRANSACTION_hasDeviceConnected = 15;
        static final int TRANSACTION_hasSupportMirrorDeviceConnected = 16;
        static final int TRANSACTION_infoStreamPlayTrigger = 73;
        static final int TRANSACTION_initSdk = 4;
        static final int TRANSACTION_isGoogleCastSupport = 2;
        static final int TRANSACTION_isSupportOContent = 79;
        static final int TRANSACTION_needWaitScreenRecordAuthorize = 84;
        static final int TRANSACTION_notifyCastLelinkConnected = 52;
        static final int TRANSACTION_notifyCastLelinkDisConnected = 53;
        static final int TRANSACTION_notifyChannelState = 70;
        static final int TRANSACTION_notifyRemoteCtrlResult = 77;
        static final int TRANSACTION_notifyRemoteCustomResult = 76;
        static final int TRANSACTION_notifyTVAbility = 83;
        static final int TRANSACTION_pause = 19;
        static final int TRANSACTION_pauseByType = 63;
        static final int TRANSACTION_prepareMirror = 82;
        static final int TRANSACTION_queryCurrentCastMode = 80;
        static final int TRANSACTION_registerCastModeFlagListener = 50;
        static final int TRANSACTION_registerConnectStateListener = 10;
        static final int TRANSACTION_registerControlListener = 27;
        static final int TRANSACTION_registerDataSourceListener = 29;
        static final int TRANSACTION_registerDeviceSearchListener = 7;
        static final int TRANSACTION_registerPermissionResultListener = 44;
        static final int TRANSACTION_registerPrivacyAndPermissionListener = 54;
        static final int TRANSACTION_registerRemotePlayListener = 67;
        static final int TRANSACTION_registerSynergyCmdListener = 71;
        static final int TRANSACTION_resume = 20;
        static final int TRANSACTION_resumeByType = 64;
        static final int TRANSACTION_seekTo = 22;
        static final int TRANSACTION_sendStreamPlay = 69;
        static final int TRANSACTION_setMirageVirtualDisplayId = 62;
        static final int TRANSACTION_setMute = 33;
        static final int TRANSACTION_setPowerSaveFlag = 48;
        static final int TRANSACTION_setPrivacyFlag = 47;
        static final int TRANSACTION_setSmallWindowMode = 46;
        static final int TRANSACTION_setVolume = 26;
        static final int TRANSACTION_startMirror = 36;
        static final int TRANSACTION_startMirrorMoreInfo = 85;
        static final int TRANSACTION_startOContent = 81;
        static final int TRANSACTION_startPlayMedia = 18;
        static final int TRANSACTION_startSearch = 5;
        static final int TRANSACTION_startSlide = 31;
        static final int TRANSACTION_stop = 21;
        static final int TRANSACTION_stopMirror = 37;
        static final int TRANSACTION_stopMirrorOnDevice = 38;
        static final int TRANSACTION_stopSearch = 6;
        static final int TRANSACTION_stopSlide = 32;
        static final int TRANSACTION_subVolume = 25;
        static final int TRANSACTION_synergyCallBack = 74;
        static final int TRANSACTION_unregisterCastModeFlagListener = 51;
        static final int TRANSACTION_unregisterConnectStateListener = 11;
        static final int TRANSACTION_unregisterControlListener = 28;
        static final int TRANSACTION_unregisterDataSourceListener = 30;
        static final int TRANSACTION_unregisterDeviceSearchListener = 8;
        static final int TRANSACTION_unregisterPermissionResultListener = 45;
        static final int TRANSACTION_unregisterPrivacyAndPermissionListener = 55;
        static final int TRANSACTION_unregisterRemotePlayListener = 68;
        static final int TRANSACTION_unregisterSynergyCmdListener = 72;
        static final int TRANSACTION_updateMirrorConfig = 41;

        /* loaded from: classes7.dex */
        public static class Proxy implements IHeyCastService {
            public static IHeyCastService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void addVolume() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(24, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().addVolume();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void changeCastMode(int i, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(78, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().changeCastMode(i, bundle);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public boolean checkHasAgreePrivacy() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z = false;
                    if (!this.mRemote.transact(56, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().checkHasAgreePrivacy();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public boolean checkHasPartialPermissions(List<String> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeStringList(list);
                    boolean z = false;
                    if (!this.mRemote.transact(59, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().checkHasPartialPermissions(list);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public boolean checkHasPermission() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z = false;
                    if (!this.mRemote.transact(43, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().checkHasPermission();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void checkShowPartialPermissions(List<String> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeStringList(list);
                    if (this.mRemote.transact(60, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().checkShowPartialPermissions(list);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void checkShowPermission() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(42, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().checkShowPermission();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void checkShowPrivacy() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(57, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().checkShowPrivacy();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void connectDevice(DeviceInfo deviceInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (deviceInfo != null) {
                        obtain.writeInt(1);
                        deviceInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(13, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().connectDevice(deviceInfo);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public boolean disConnectDevice(DeviceInfo deviceInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z = true;
                    if (deviceInfo != null) {
                        obtain.writeInt(1);
                        deviceInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(14, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().disConnectDevice(deviceInfo);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() == 0) {
                        z = false;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public List<String> getAllNeedPermissions() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(58, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAllNeedPermissions();
                    }
                    obtain2.readException();
                    return obtain2.createStringArrayList();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public long getCastServiceVersionCode() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(61, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getCastServiceVersionCode();
                    }
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public List<DeviceInfo> getConnectedDevice() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(17, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getConnectedDevice();
                    }
                    obtain2.readException();
                    return obtain2.createTypedArrayList(DeviceInfo.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public CastModeFlagInfo getCurrentCastModeFlagInfo() {
                CastModeFlagInfo castModeFlagInfo;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(49, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getCurrentCastModeFlagInfo();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        castModeFlagInfo = CastModeFlagInfo.CREATOR.createFromParcel(obtain2);
                    } else {
                        castModeFlagInfo = null;
                    }
                    return castModeFlagInfo;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public long getCurrentProgress() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(23, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getCurrentProgress();
                    }
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public String getEngineName() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getEngineName();
                    }
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public int getMirrorState() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(40, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getMirrorState();
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public List<DeviceInfo> getMirroringDevice() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(39, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getMirroringDevice();
                    }
                    obtain2.readException();
                    return obtain2.createTypedArrayList(DeviceInfo.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public int getPlayState() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(34, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getPlayState();
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public long getRequestId(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (!this.mRemote.transact(75, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRequestId(str);
                    }
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public String getSdkVersion() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(3, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSdkVersion();
                    }
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public List<DeviceInfo> getSearchedContentDeviceList() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(12, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSearchedContentDeviceList();
                    }
                    obtain2.readException();
                    return obtain2.createTypedArrayList(DeviceInfo.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public List<DeviceInfo> getSearchedDeviceList() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(9, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSearchedDeviceList();
                    }
                    obtain2.readException();
                    return obtain2.createTypedArrayList(DeviceInfo.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public List<DeviceInfo> getSearchedMirrorDeviceList() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(35, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSearchedMirrorDeviceList();
                    }
                    obtain2.readException();
                    return obtain2.createTypedArrayList(DeviceInfo.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public boolean getTalkbackStatus() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z = false;
                    if (!this.mRemote.transact(66, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getTalkbackStatus();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public VirtualDisplayInfo getVirtualDisplayInfo(int i, Bundle bundle) {
                VirtualDisplayInfo virtualDisplayInfo;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(65, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getVirtualDisplayInfo(i, bundle);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        virtualDisplayInfo = VirtualDisplayInfo.CREATOR.createFromParcel(obtain2);
                    } else {
                        virtualDisplayInfo = null;
                    }
                    return virtualDisplayInfo;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public boolean hasDeviceConnected() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z = false;
                    if (!this.mRemote.transact(15, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().hasDeviceConnected();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public boolean hasSupportMirrorDeviceConnected() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z = false;
                    if (!this.mRemote.transact(16, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().hasSupportMirrorDeviceConnected();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void infoStreamPlayTrigger(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (this.mRemote.transact(73, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().infoStreamPlayTrigger(str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void initSdk(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (this.mRemote.transact(4, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().initSdk(i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public boolean isGoogleCastSupport() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z = false;
                    if (!this.mRemote.transact(2, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isGoogleCastSupport();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public boolean isSupportOContent() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z = false;
                    if (!this.mRemote.transact(79, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isSupportOContent();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public boolean needWaitScreenRecordAuthorize(DeviceInfo deviceInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z = true;
                    if (deviceInfo != null) {
                        obtain.writeInt(1);
                        deviceInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(84, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().needWaitScreenRecordAuthorize(deviceInfo);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() == 0) {
                        z = false;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void notifyCastLelinkConnected(DeviceInfo deviceInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (deviceInfo != null) {
                        obtain.writeInt(1);
                        deviceInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(52, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().notifyCastLelinkConnected(deviceInfo);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void notifyCastLelinkDisConnected(DeviceInfo deviceInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (deviceInfo != null) {
                        obtain.writeInt(1);
                        deviceInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(53, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().notifyCastLelinkDisConnected(deviceInfo);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void notifyChannelState(int i, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    if (this.mRemote.transact(70, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().notifyChannelState(i, str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void notifyRemoteCtrlResult(String str, long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(77, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().notifyRemoteCtrlResult(str, j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void notifyRemoteCustomResult(String str, String str2, long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(76, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().notifyRemoteCustomResult(str, str2, j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void notifyTVAbility(int i, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(83, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().notifyTVAbility(i, bundle);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void pause() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(19, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().pause();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void pauseByType(int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(63, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().pauseByType(i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void prepareMirror(String str, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(82, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().prepareMirror(str, bundle);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public int queryCurrentCastMode() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(80, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().queryCurrentCastMode();
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void registerCastModeFlagListener(ICastModeFlagChangeListener iCastModeFlagChangeListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iCastModeFlagChangeListener != null) {
                        iBinder = iCastModeFlagChangeListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(50, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerCastModeFlagListener(iCastModeFlagChangeListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void registerConnectStateListener(IConnectStateListener iConnectStateListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iConnectStateListener != null) {
                        iBinder = iConnectStateListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(10, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerConnectStateListener(iConnectStateListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void registerControlListener(IDeviceControlListener iDeviceControlListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iDeviceControlListener != null) {
                        iBinder = iDeviceControlListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(27, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerControlListener(iDeviceControlListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void registerDataSourceListener(IContextDataSource iContextDataSource) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iContextDataSource != null) {
                        iBinder = iContextDataSource.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(29, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerDataSourceListener(iContextDataSource);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void registerDeviceSearchListener(IDeviceSearchListener iDeviceSearchListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iDeviceSearchListener != null) {
                        iBinder = iDeviceSearchListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(7, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerDeviceSearchListener(iDeviceSearchListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void registerPermissionResultListener(IHeyCastPermissionResultListener iHeyCastPermissionResultListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iHeyCastPermissionResultListener != null) {
                        iBinder = iHeyCastPermissionResultListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(44, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerPermissionResultListener(iHeyCastPermissionResultListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void registerPrivacyAndPermissionListener(IPrivacyAndPermissionListener iPrivacyAndPermissionListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iPrivacyAndPermissionListener != null) {
                        iBinder = iPrivacyAndPermissionListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(54, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerPrivacyAndPermissionListener(iPrivacyAndPermissionListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void registerRemotePlayListener(IRemotePlayListener iRemotePlayListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iRemotePlayListener != null) {
                        iBinder = iRemotePlayListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(67, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerRemotePlayListener(iRemotePlayListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void registerSynergyCmdListener(ISynergyCmdListener iSynergyCmdListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iSynergyCmdListener != null) {
                        iBinder = iSynergyCmdListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(71, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerSynergyCmdListener(iSynergyCmdListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void resume() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(20, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().resume();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void resumeByType(int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(64, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().resumeByType(i, i2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void seekTo(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (this.mRemote.transact(22, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().seekTo(i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void sendStreamPlay(String str, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(69, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().sendStreamPlay(str, bundle);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void setMirageVirtualDisplayId(DeviceInfo deviceInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (deviceInfo != null) {
                        obtain.writeInt(1);
                        deviceInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(62, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setMirageVirtualDisplayId(deviceInfo);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void setMute(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (this.mRemote.transact(33, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setMute(i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public int setPowerSaveFlag(boolean z, Bundle bundle) {
                int i;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(48, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setPowerSaveFlag(z, bundle);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public int setPrivacyFlag(boolean z, Bundle bundle) {
                int i;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(47, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setPrivacyFlag(z, bundle);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public int setSmallWindowMode(boolean z, int i, ComponentName componentName, Bundle bundle) {
                int i2;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (z) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    obtain.writeInt(i2);
                    obtain.writeInt(i);
                    if (componentName != null) {
                        obtain.writeInt(1);
                        componentName.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(46, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setSmallWindowMode(z, i, componentName, bundle);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void setVolume(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (this.mRemote.transact(26, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setVolume(i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void startMirror(DeviceInfo deviceInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (deviceInfo != null) {
                        obtain.writeInt(1);
                        deviceInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(36, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().startMirror(deviceInfo);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public int startMirrorMoreInfo(DeviceInfo deviceInfo, IScreenRecordAuthorizeCallback iScreenRecordAuthorizeCallback, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (deviceInfo != null) {
                        obtain.writeInt(1);
                        deviceInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (iScreenRecordAuthorizeCallback != null) {
                        iBinder = iScreenRecordAuthorizeCallback.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(85, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().startMirrorMoreInfo(deviceInfo, iScreenRecordAuthorizeCallback, bundle);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void startOContent(DeviceInfo deviceInfo, String str, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (deviceInfo != null) {
                        obtain.writeInt(1);
                        deviceInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(81, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().startOContent(deviceInfo, str, bundle);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void startPlayMedia(MediaSource mediaSource) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (mediaSource != null) {
                        obtain.writeInt(1);
                        mediaSource.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(18, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().startPlayMedia(mediaSource);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void startSearch(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (this.mRemote.transact(5, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().startSearch(i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void startSlide(int i, boolean z) {
                int i2;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (z) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(31, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().startSlide(i, z);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void stop() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(21, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stop();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void stopMirror() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(37, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopMirror();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void stopMirrorOnDevice(DeviceInfo deviceInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (deviceInfo != null) {
                        obtain.writeInt(1);
                        deviceInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(38, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopMirrorOnDevice(deviceInfo);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void stopSearch() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(6, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopSearch();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void stopSlide() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(32, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopSlide();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void subVolume() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(25, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().subVolume();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void synergyCallBack(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (this.mRemote.transact(74, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().synergyCallBack(str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void unregisterCastModeFlagListener(ICastModeFlagChangeListener iCastModeFlagChangeListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iCastModeFlagChangeListener != null) {
                        iBinder = iCastModeFlagChangeListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(51, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterCastModeFlagListener(iCastModeFlagChangeListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void unregisterConnectStateListener(IConnectStateListener iConnectStateListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iConnectStateListener != null) {
                        iBinder = iConnectStateListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(11, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterConnectStateListener(iConnectStateListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void unregisterControlListener(IDeviceControlListener iDeviceControlListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iDeviceControlListener != null) {
                        iBinder = iDeviceControlListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(28, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterControlListener(iDeviceControlListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void unregisterDataSourceListener(IContextDataSource iContextDataSource) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iContextDataSource != null) {
                        iBinder = iContextDataSource.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(30, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterDataSourceListener(iContextDataSource);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void unregisterDeviceSearchListener(IDeviceSearchListener iDeviceSearchListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iDeviceSearchListener != null) {
                        iBinder = iDeviceSearchListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(8, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterDeviceSearchListener(iDeviceSearchListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void unregisterPermissionResultListener(IHeyCastPermissionResultListener iHeyCastPermissionResultListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iHeyCastPermissionResultListener != null) {
                        iBinder = iHeyCastPermissionResultListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(45, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterPermissionResultListener(iHeyCastPermissionResultListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void unregisterPrivacyAndPermissionListener(IPrivacyAndPermissionListener iPrivacyAndPermissionListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iPrivacyAndPermissionListener != null) {
                        iBinder = iPrivacyAndPermissionListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(55, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterPrivacyAndPermissionListener(iPrivacyAndPermissionListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void unregisterRemotePlayListener(IRemotePlayListener iRemotePlayListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iRemotePlayListener != null) {
                        iBinder = iRemotePlayListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(68, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterRemotePlayListener(iRemotePlayListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void unregisterSynergyCmdListener(ISynergyCmdListener iSynergyCmdListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iSynergyCmdListener != null) {
                        iBinder = iSynergyCmdListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(72, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterSynergyCmdListener(iSynergyCmdListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeyCastService
            public void updateMirrorConfig(int i, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(41, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().updateMirrorConfig(i, bundle);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IHeyCastService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IHeyCastService)) {
                return new Proxy(iBinder);
            }
            return (IHeyCastService) queryLocalInterface;
        }

        public static IHeyCastService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IHeyCastService iHeyCastService) {
            if (Proxy.sDefaultImpl != null || iHeyCastService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iHeyCastService;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1598968902) {
                boolean z = false;
                DeviceInfo deviceInfo = null;
                Bundle bundle = null;
                DeviceInfo deviceInfo2 = null;
                Bundle bundle2 = null;
                Bundle bundle3 = null;
                Bundle bundle4 = null;
                Bundle bundle5 = null;
                Bundle bundle6 = null;
                Bundle bundle7 = null;
                DeviceInfo deviceInfo3 = null;
                DeviceInfo deviceInfo4 = null;
                DeviceInfo deviceInfo5 = null;
                Bundle bundle8 = null;
                Bundle bundle9 = null;
                Bundle bundle10 = null;
                Bundle bundle11 = null;
                DeviceInfo deviceInfo6 = null;
                DeviceInfo deviceInfo7 = null;
                MediaSource mediaSource = null;
                DeviceInfo deviceInfo8 = null;
                switch (i) {
                    case 1:
                        parcel.enforceInterface(DESCRIPTOR);
                        String engineName = getEngineName();
                        parcel2.writeNoException();
                        parcel2.writeString(engineName);
                        return true;
                    case 2:
                        parcel.enforceInterface(DESCRIPTOR);
                        boolean isGoogleCastSupport = isGoogleCastSupport();
                        parcel2.writeNoException();
                        parcel2.writeInt(isGoogleCastSupport ? 1 : 0);
                        return true;
                    case 3:
                        parcel.enforceInterface(DESCRIPTOR);
                        String sdkVersion = getSdkVersion();
                        parcel2.writeNoException();
                        parcel2.writeString(sdkVersion);
                        return true;
                    case 4:
                        parcel.enforceInterface(DESCRIPTOR);
                        initSdk(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface(DESCRIPTOR);
                        startSearch(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface(DESCRIPTOR);
                        stopSearch();
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface(DESCRIPTOR);
                        registerDeviceSearchListener(IDeviceSearchListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        parcel.enforceInterface(DESCRIPTOR);
                        unregisterDeviceSearchListener(IDeviceSearchListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        parcel.enforceInterface(DESCRIPTOR);
                        List<DeviceInfo> searchedDeviceList = getSearchedDeviceList();
                        parcel2.writeNoException();
                        parcel2.writeTypedList(searchedDeviceList);
                        return true;
                    case 10:
                        parcel.enforceInterface(DESCRIPTOR);
                        registerConnectStateListener(IConnectStateListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 11:
                        parcel.enforceInterface(DESCRIPTOR);
                        unregisterConnectStateListener(IConnectStateListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 12:
                        parcel.enforceInterface(DESCRIPTOR);
                        List<DeviceInfo> searchedContentDeviceList = getSearchedContentDeviceList();
                        parcel2.writeNoException();
                        parcel2.writeTypedList(searchedContentDeviceList);
                        return true;
                    case 13:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            deviceInfo = DeviceInfo.CREATOR.createFromParcel(parcel);
                        }
                        connectDevice(deviceInfo);
                        parcel2.writeNoException();
                        return true;
                    case 14:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            deviceInfo8 = DeviceInfo.CREATOR.createFromParcel(parcel);
                        }
                        boolean disConnectDevice = disConnectDevice(deviceInfo8);
                        parcel2.writeNoException();
                        parcel2.writeInt(disConnectDevice ? 1 : 0);
                        return true;
                    case 15:
                        parcel.enforceInterface(DESCRIPTOR);
                        boolean hasDeviceConnected = hasDeviceConnected();
                        parcel2.writeNoException();
                        parcel2.writeInt(hasDeviceConnected ? 1 : 0);
                        return true;
                    case 16:
                        parcel.enforceInterface(DESCRIPTOR);
                        boolean hasSupportMirrorDeviceConnected = hasSupportMirrorDeviceConnected();
                        parcel2.writeNoException();
                        parcel2.writeInt(hasSupportMirrorDeviceConnected ? 1 : 0);
                        return true;
                    case 17:
                        parcel.enforceInterface(DESCRIPTOR);
                        List<DeviceInfo> connectedDevice = getConnectedDevice();
                        parcel2.writeNoException();
                        parcel2.writeTypedList(connectedDevice);
                        return true;
                    case 18:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            mediaSource = MediaSource.CREATOR.createFromParcel(parcel);
                        }
                        startPlayMedia(mediaSource);
                        parcel2.writeNoException();
                        return true;
                    case 19:
                        parcel.enforceInterface(DESCRIPTOR);
                        pause();
                        parcel2.writeNoException();
                        return true;
                    case 20:
                        parcel.enforceInterface(DESCRIPTOR);
                        resume();
                        parcel2.writeNoException();
                        return true;
                    case 21:
                        parcel.enforceInterface(DESCRIPTOR);
                        stop();
                        parcel2.writeNoException();
                        return true;
                    case 22:
                        parcel.enforceInterface(DESCRIPTOR);
                        seekTo(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 23:
                        parcel.enforceInterface(DESCRIPTOR);
                        long currentProgress = getCurrentProgress();
                        parcel2.writeNoException();
                        parcel2.writeLong(currentProgress);
                        return true;
                    case 24:
                        parcel.enforceInterface(DESCRIPTOR);
                        addVolume();
                        parcel2.writeNoException();
                        return true;
                    case 25:
                        parcel.enforceInterface(DESCRIPTOR);
                        subVolume();
                        parcel2.writeNoException();
                        return true;
                    case 26:
                        parcel.enforceInterface(DESCRIPTOR);
                        setVolume(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 27:
                        parcel.enforceInterface(DESCRIPTOR);
                        registerControlListener(IDeviceControlListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 28:
                        parcel.enforceInterface(DESCRIPTOR);
                        unregisterControlListener(IDeviceControlListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 29:
                        parcel.enforceInterface(DESCRIPTOR);
                        registerDataSourceListener(IContextDataSource.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 30:
                        parcel.enforceInterface(DESCRIPTOR);
                        unregisterDataSourceListener(IContextDataSource.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 31:
                        parcel.enforceInterface(DESCRIPTOR);
                        int readInt = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        startSlide(readInt, z);
                        parcel2.writeNoException();
                        return true;
                    case 32:
                        parcel.enforceInterface(DESCRIPTOR);
                        stopSlide();
                        parcel2.writeNoException();
                        return true;
                    case 33:
                        parcel.enforceInterface(DESCRIPTOR);
                        setMute(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 34:
                        parcel.enforceInterface(DESCRIPTOR);
                        int playState = getPlayState();
                        parcel2.writeNoException();
                        parcel2.writeInt(playState);
                        return true;
                    case 35:
                        parcel.enforceInterface(DESCRIPTOR);
                        List<DeviceInfo> searchedMirrorDeviceList = getSearchedMirrorDeviceList();
                        parcel2.writeNoException();
                        parcel2.writeTypedList(searchedMirrorDeviceList);
                        return true;
                    case 36:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            deviceInfo7 = DeviceInfo.CREATOR.createFromParcel(parcel);
                        }
                        startMirror(deviceInfo7);
                        parcel2.writeNoException();
                        return true;
                    case 37:
                        parcel.enforceInterface(DESCRIPTOR);
                        stopMirror();
                        parcel2.writeNoException();
                        return true;
                    case 38:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            deviceInfo6 = DeviceInfo.CREATOR.createFromParcel(parcel);
                        }
                        stopMirrorOnDevice(deviceInfo6);
                        parcel2.writeNoException();
                        return true;
                    case 39:
                        parcel.enforceInterface(DESCRIPTOR);
                        List<DeviceInfo> mirroringDevice = getMirroringDevice();
                        parcel2.writeNoException();
                        parcel2.writeTypedList(mirroringDevice);
                        return true;
                    case 40:
                        parcel.enforceInterface(DESCRIPTOR);
                        int mirrorState = getMirrorState();
                        parcel2.writeNoException();
                        parcel2.writeInt(mirrorState);
                        return true;
                    case 41:
                        parcel.enforceInterface(DESCRIPTOR);
                        int readInt2 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle11 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        updateMirrorConfig(readInt2, bundle11);
                        parcel2.writeNoException();
                        return true;
                    case 42:
                        parcel.enforceInterface(DESCRIPTOR);
                        checkShowPermission();
                        parcel2.writeNoException();
                        return true;
                    case 43:
                        parcel.enforceInterface(DESCRIPTOR);
                        boolean checkHasPermission = checkHasPermission();
                        parcel2.writeNoException();
                        parcel2.writeInt(checkHasPermission ? 1 : 0);
                        return true;
                    case 44:
                        parcel.enforceInterface(DESCRIPTOR);
                        registerPermissionResultListener(IHeyCastPermissionResultListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 45:
                        parcel.enforceInterface(DESCRIPTOR);
                        unregisterPermissionResultListener(IHeyCastPermissionResultListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 46:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        int readInt3 = parcel.readInt();
                        ComponentName componentName = parcel.readInt() != 0 ? (ComponentName) ComponentName.CREATOR.createFromParcel(parcel) : null;
                        if (parcel.readInt() != 0) {
                            bundle10 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        int smallWindowMode = setSmallWindowMode(z, readInt3, componentName, bundle10);
                        parcel2.writeNoException();
                        parcel2.writeInt(smallWindowMode);
                        return true;
                    case 47:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        if (parcel.readInt() != 0) {
                            bundle9 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        int privacyFlag = setPrivacyFlag(z, bundle9);
                        parcel2.writeNoException();
                        parcel2.writeInt(privacyFlag);
                        return true;
                    case 48:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        if (parcel.readInt() != 0) {
                            bundle8 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        int powerSaveFlag = setPowerSaveFlag(z, bundle8);
                        parcel2.writeNoException();
                        parcel2.writeInt(powerSaveFlag);
                        return true;
                    case 49:
                        parcel.enforceInterface(DESCRIPTOR);
                        CastModeFlagInfo currentCastModeFlagInfo = getCurrentCastModeFlagInfo();
                        parcel2.writeNoException();
                        if (currentCastModeFlagInfo != null) {
                            parcel2.writeInt(1);
                            currentCastModeFlagInfo.writeToParcel(parcel2, 1);
                        } else {
                            parcel2.writeInt(0);
                        }
                        return true;
                    case 50:
                        parcel.enforceInterface(DESCRIPTOR);
                        registerCastModeFlagListener(ICastModeFlagChangeListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 51:
                        parcel.enforceInterface(DESCRIPTOR);
                        unregisterCastModeFlagListener(ICastModeFlagChangeListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 52:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            deviceInfo5 = DeviceInfo.CREATOR.createFromParcel(parcel);
                        }
                        notifyCastLelinkConnected(deviceInfo5);
                        parcel2.writeNoException();
                        return true;
                    case 53:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            deviceInfo4 = DeviceInfo.CREATOR.createFromParcel(parcel);
                        }
                        notifyCastLelinkDisConnected(deviceInfo4);
                        parcel2.writeNoException();
                        return true;
                    case 54:
                        parcel.enforceInterface(DESCRIPTOR);
                        registerPrivacyAndPermissionListener(IPrivacyAndPermissionListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 55:
                        parcel.enforceInterface(DESCRIPTOR);
                        unregisterPrivacyAndPermissionListener(IPrivacyAndPermissionListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 56:
                        parcel.enforceInterface(DESCRIPTOR);
                        boolean checkHasAgreePrivacy = checkHasAgreePrivacy();
                        parcel2.writeNoException();
                        parcel2.writeInt(checkHasAgreePrivacy ? 1 : 0);
                        return true;
                    case 57:
                        parcel.enforceInterface(DESCRIPTOR);
                        checkShowPrivacy();
                        parcel2.writeNoException();
                        return true;
                    case 58:
                        parcel.enforceInterface(DESCRIPTOR);
                        List<String> allNeedPermissions = getAllNeedPermissions();
                        parcel2.writeNoException();
                        parcel2.writeStringList(allNeedPermissions);
                        return true;
                    case 59:
                        parcel.enforceInterface(DESCRIPTOR);
                        boolean checkHasPartialPermissions = checkHasPartialPermissions(parcel.createStringArrayList());
                        parcel2.writeNoException();
                        parcel2.writeInt(checkHasPartialPermissions ? 1 : 0);
                        return true;
                    case 60:
                        parcel.enforceInterface(DESCRIPTOR);
                        checkShowPartialPermissions(parcel.createStringArrayList());
                        parcel2.writeNoException();
                        return true;
                    case 61:
                        parcel.enforceInterface(DESCRIPTOR);
                        long castServiceVersionCode = getCastServiceVersionCode();
                        parcel2.writeNoException();
                        parcel2.writeLong(castServiceVersionCode);
                        return true;
                    case 62:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            deviceInfo3 = DeviceInfo.CREATOR.createFromParcel(parcel);
                        }
                        setMirageVirtualDisplayId(deviceInfo3);
                        parcel2.writeNoException();
                        return true;
                    case 63:
                        parcel.enforceInterface(DESCRIPTOR);
                        pauseByType(parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 64:
                        parcel.enforceInterface(DESCRIPTOR);
                        resumeByType(parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 65:
                        parcel.enforceInterface(DESCRIPTOR);
                        int readInt4 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle7 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        VirtualDisplayInfo virtualDisplayInfo = getVirtualDisplayInfo(readInt4, bundle7);
                        parcel2.writeNoException();
                        if (virtualDisplayInfo != null) {
                            parcel2.writeInt(1);
                            virtualDisplayInfo.writeToParcel(parcel2, 1);
                        } else {
                            parcel2.writeInt(0);
                        }
                        return true;
                    case 66:
                        parcel.enforceInterface(DESCRIPTOR);
                        boolean talkbackStatus = getTalkbackStatus();
                        parcel2.writeNoException();
                        parcel2.writeInt(talkbackStatus ? 1 : 0);
                        return true;
                    case 67:
                        parcel.enforceInterface(DESCRIPTOR);
                        registerRemotePlayListener(IRemotePlayListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 68:
                        parcel.enforceInterface(DESCRIPTOR);
                        unregisterRemotePlayListener(IRemotePlayListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 69:
                        parcel.enforceInterface(DESCRIPTOR);
                        String readString = parcel.readString();
                        if (parcel.readInt() != 0) {
                            bundle6 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        sendStreamPlay(readString, bundle6);
                        parcel2.writeNoException();
                        return true;
                    case 70:
                        parcel.enforceInterface(DESCRIPTOR);
                        notifyChannelState(parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 71:
                        parcel.enforceInterface(DESCRIPTOR);
                        registerSynergyCmdListener(ISynergyCmdListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 72:
                        parcel.enforceInterface(DESCRIPTOR);
                        unregisterSynergyCmdListener(ISynergyCmdListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 73:
                        parcel.enforceInterface(DESCRIPTOR);
                        infoStreamPlayTrigger(parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 74:
                        parcel.enforceInterface(DESCRIPTOR);
                        synergyCallBack(parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 75:
                        parcel.enforceInterface(DESCRIPTOR);
                        long requestId = getRequestId(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeLong(requestId);
                        return true;
                    case 76:
                        parcel.enforceInterface(DESCRIPTOR);
                        notifyRemoteCustomResult(parcel.readString(), parcel.readString(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 77:
                        parcel.enforceInterface(DESCRIPTOR);
                        notifyRemoteCtrlResult(parcel.readString(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 78:
                        parcel.enforceInterface(DESCRIPTOR);
                        int readInt5 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle5 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        changeCastMode(readInt5, bundle5);
                        parcel2.writeNoException();
                        return true;
                    case 79:
                        parcel.enforceInterface(DESCRIPTOR);
                        boolean isSupportOContent = isSupportOContent();
                        parcel2.writeNoException();
                        parcel2.writeInt(isSupportOContent ? 1 : 0);
                        return true;
                    case 80:
                        parcel.enforceInterface(DESCRIPTOR);
                        int queryCurrentCastMode = queryCurrentCastMode();
                        parcel2.writeNoException();
                        parcel2.writeInt(queryCurrentCastMode);
                        return true;
                    case 81:
                        parcel.enforceInterface(DESCRIPTOR);
                        DeviceInfo createFromParcel = parcel.readInt() != 0 ? DeviceInfo.CREATOR.createFromParcel(parcel) : null;
                        String readString2 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            bundle4 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        startOContent(createFromParcel, readString2, bundle4);
                        parcel2.writeNoException();
                        return true;
                    case 82:
                        parcel.enforceInterface(DESCRIPTOR);
                        String readString3 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            bundle3 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        prepareMirror(readString3, bundle3);
                        parcel2.writeNoException();
                        return true;
                    case 83:
                        parcel.enforceInterface(DESCRIPTOR);
                        int readInt6 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        notifyTVAbility(readInt6, bundle2);
                        parcel2.writeNoException();
                        return true;
                    case 84:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            deviceInfo2 = DeviceInfo.CREATOR.createFromParcel(parcel);
                        }
                        boolean needWaitScreenRecordAuthorize = needWaitScreenRecordAuthorize(deviceInfo2);
                        parcel2.writeNoException();
                        parcel2.writeInt(needWaitScreenRecordAuthorize ? 1 : 0);
                        return true;
                    case 85:
                        parcel.enforceInterface(DESCRIPTOR);
                        DeviceInfo createFromParcel2 = parcel.readInt() != 0 ? DeviceInfo.CREATOR.createFromParcel(parcel) : null;
                        IScreenRecordAuthorizeCallback asInterface = IScreenRecordAuthorizeCallback.Stub.asInterface(parcel.readStrongBinder());
                        if (parcel.readInt() != 0) {
                            bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        int startMirrorMoreInfo = startMirrorMoreInfo(createFromParcel2, asInterface, bundle);
                        parcel2.writeNoException();
                        parcel2.writeInt(startMirrorMoreInfo);
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            } else {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
