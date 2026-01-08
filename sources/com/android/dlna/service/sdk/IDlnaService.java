package com.android.dlna.service.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.android.dlna.service.sdk.IConnectStateListener;
import com.android.dlna.service.sdk.IDeviceControlListener;
import com.android.dlna.service.sdk.IDeviceSearchListener;
import com.android.dlna.service.sdk.IDlnaPermissionResultListener;
import java.util.List;

/* loaded from: classes.dex */
public interface IDlnaService extends IInterface {
    void addVolume();

    boolean checkHasPermission();

    void checkShowPermission();

    void connectDevice(DeviceInfo deviceInfo);

    boolean disConnectDevice(DeviceInfo deviceInfo);

    List<DeviceInfo> getConnectedDevice();

    long getCurrentProgress();

    String getEngineName();

    int getPlayState();

    List<DeviceInfo> getSearchedDeviceList();

    boolean hasDeviceConnected();

    boolean hasSupportMirrorDeviceConnected();

    void pause();

    void registerConnectStateListener(IConnectStateListener iConnectStateListener);

    void registerControlListener(IDeviceControlListener iDeviceControlListener);

    void registerDeviceSearchListener(IDeviceSearchListener iDeviceSearchListener);

    void registerPermissionResultListener(IDlnaPermissionResultListener iDlnaPermissionResultListener);

    void resume();

    void seekTo(int i);

    void setVolume(int i);

    void startMirror(DeviceInfo deviceInfo);

    void startPlayMedia(MediaSource mediaSource);

    void startSearch();

    void stop();

    void stopMirror();

    void stopSearch();

    void subVolume();

    void unregisterConnectStateListener(IConnectStateListener iConnectStateListener);

    void unregisterControlListener(IDeviceControlListener iDeviceControlListener);

    void unregisterDeviceSearchListener(IDeviceSearchListener iDeviceSearchListener);

    void unregisterPermissionResultListener(IDlnaPermissionResultListener iDlnaPermissionResultListener);

    /* loaded from: classes.dex */
    public static class Default implements IDlnaService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public boolean checkHasPermission() {
            return false;
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public boolean disConnectDevice(DeviceInfo deviceInfo) {
            return false;
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public List<DeviceInfo> getConnectedDevice() {
            return null;
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public long getCurrentProgress() {
            return 0;
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public String getEngineName() {
            return null;
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public int getPlayState() {
            return 0;
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public List<DeviceInfo> getSearchedDeviceList() {
            return null;
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public boolean hasDeviceConnected() {
            return false;
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public boolean hasSupportMirrorDeviceConnected() {
            return false;
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void addVolume() {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void checkShowPermission() {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void pause() {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void resume() {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void startSearch() {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void stop() {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void stopMirror() {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void stopSearch() {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void subVolume() {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void connectDevice(DeviceInfo deviceInfo) {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void registerConnectStateListener(IConnectStateListener iConnectStateListener) {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void registerControlListener(IDeviceControlListener iDeviceControlListener) {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void registerDeviceSearchListener(IDeviceSearchListener iDeviceSearchListener) {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void registerPermissionResultListener(IDlnaPermissionResultListener iDlnaPermissionResultListener) {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void seekTo(int i) {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void setVolume(int i) {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void startMirror(DeviceInfo deviceInfo) {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void startPlayMedia(MediaSource mediaSource) {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void unregisterConnectStateListener(IConnectStateListener iConnectStateListener) {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void unregisterControlListener(IDeviceControlListener iDeviceControlListener) {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void unregisterDeviceSearchListener(IDeviceSearchListener iDeviceSearchListener) {
        }

        @Override // com.android.dlna.service.sdk.IDlnaService
        public void unregisterPermissionResultListener(IDlnaPermissionResultListener iDlnaPermissionResultListener) {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements IDlnaService {
        private static final String DESCRIPTOR = "com.android.dlna.service.sdk.IDlnaService";
        static final int TRANSACTION_addVolume = 20;
        static final int TRANSACTION_checkHasPermission = 29;
        static final int TRANSACTION_checkShowPermission = 28;
        static final int TRANSACTION_connectDevice = 7;
        static final int TRANSACTION_disConnectDevice = 8;
        static final int TRANSACTION_getConnectedDevice = 13;
        static final int TRANSACTION_getCurrentProgress = 19;
        static final int TRANSACTION_getEngineName = 1;
        static final int TRANSACTION_getPlayState = 27;
        static final int TRANSACTION_getSearchedDeviceList = 6;
        static final int TRANSACTION_hasDeviceConnected = 11;
        static final int TRANSACTION_hasSupportMirrorDeviceConnected = 12;
        static final int TRANSACTION_pause = 15;
        static final int TRANSACTION_registerConnectStateListener = 9;
        static final int TRANSACTION_registerControlListener = 25;
        static final int TRANSACTION_registerDeviceSearchListener = 4;
        static final int TRANSACTION_registerPermissionResultListener = 30;
        static final int TRANSACTION_resume = 16;
        static final int TRANSACTION_seekTo = 18;
        static final int TRANSACTION_setVolume = 22;
        static final int TRANSACTION_startMirror = 23;
        static final int TRANSACTION_startPlayMedia = 14;
        static final int TRANSACTION_startSearch = 2;
        static final int TRANSACTION_stop = 17;
        static final int TRANSACTION_stopMirror = 24;
        static final int TRANSACTION_stopSearch = 3;
        static final int TRANSACTION_subVolume = 21;
        static final int TRANSACTION_unregisterConnectStateListener = 10;
        static final int TRANSACTION_unregisterControlListener = 26;
        static final int TRANSACTION_unregisterDeviceSearchListener = 5;
        static final int TRANSACTION_unregisterPermissionResultListener = 31;

        /* loaded from: classes.dex */
        public static class Proxy implements IDlnaService {
            public static IDlnaService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
            public void addVolume() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(20, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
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

            @Override // com.android.dlna.service.sdk.IDlnaService
            public boolean checkHasPermission() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z = false;
                    if (!this.mRemote.transact(29, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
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

            @Override // com.android.dlna.service.sdk.IDlnaService
            public void checkShowPermission() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(28, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().checkShowPermission();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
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
                    if (this.mRemote.transact(7, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().connectDevice(deviceInfo);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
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
                    if (!this.mRemote.transact(8, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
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

            @Override // com.android.dlna.service.sdk.IDlnaService
            public List<DeviceInfo> getConnectedDevice() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(13, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getConnectedDevice();
                    }
                    obtain2.readException();
                    return obtain2.createTypedArrayList(DeviceInfo.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
            public long getCurrentProgress() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(19, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getCurrentProgress();
                    }
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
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

            @Override // com.android.dlna.service.sdk.IDlnaService
            public int getPlayState() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(27, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getPlayState();
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
            public List<DeviceInfo> getSearchedDeviceList() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(6, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSearchedDeviceList();
                    }
                    obtain2.readException();
                    return obtain2.createTypedArrayList(DeviceInfo.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
            public boolean hasDeviceConnected() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z = false;
                    if (!this.mRemote.transact(11, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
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

            @Override // com.android.dlna.service.sdk.IDlnaService
            public boolean hasSupportMirrorDeviceConnected() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z = false;
                    if (!this.mRemote.transact(12, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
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

            @Override // com.android.dlna.service.sdk.IDlnaService
            public void pause() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(15, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().pause();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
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
                    if (this.mRemote.transact(9, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerConnectStateListener(iConnectStateListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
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
                    if (this.mRemote.transact(25, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerControlListener(iDeviceControlListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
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
                    if (this.mRemote.transact(4, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerDeviceSearchListener(iDeviceSearchListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
            public void registerPermissionResultListener(IDlnaPermissionResultListener iDlnaPermissionResultListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iDlnaPermissionResultListener != null) {
                        iBinder = iDlnaPermissionResultListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(30, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerPermissionResultListener(iDlnaPermissionResultListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
            public void resume() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(16, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().resume();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
            public void seekTo(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (this.mRemote.transact(18, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().seekTo(i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
            public void setVolume(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (this.mRemote.transact(22, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setVolume(i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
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
                    if (this.mRemote.transact(23, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().startMirror(deviceInfo);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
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
                    if (this.mRemote.transact(14, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().startPlayMedia(mediaSource);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
            public void startSearch() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().startSearch();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
            public void stop() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(17, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stop();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
            public void stopMirror() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(24, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopMirror();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
            public void stopSearch() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(3, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopSearch();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
            public void subVolume() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(21, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().subVolume();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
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
                    if (this.mRemote.transact(10, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterConnectStateListener(iConnectStateListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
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
                    if (this.mRemote.transact(26, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterControlListener(iDeviceControlListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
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
                    if (this.mRemote.transact(5, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterDeviceSearchListener(iDeviceSearchListener);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.sdk.IDlnaService
            public void unregisterPermissionResultListener(IDlnaPermissionResultListener iDlnaPermissionResultListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iDlnaPermissionResultListener != null) {
                        iBinder = iDlnaPermissionResultListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(31, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterPermissionResultListener(iDlnaPermissionResultListener);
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

        public static IDlnaService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IDlnaService)) {
                return new Proxy(iBinder);
            }
            return (IDlnaService) queryLocalInterface;
        }

        public static IDlnaService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IDlnaService iDlnaService) {
            if (Proxy.sDefaultImpl != null || iDlnaService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iDlnaService;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1598968902) {
                DeviceInfo deviceInfo = null;
                DeviceInfo deviceInfo2 = null;
                MediaSource mediaSource = null;
                DeviceInfo deviceInfo3 = null;
                switch (i) {
                    case 1:
                        parcel.enforceInterface(DESCRIPTOR);
                        String engineName = getEngineName();
                        parcel2.writeNoException();
                        parcel2.writeString(engineName);
                        return true;
                    case 2:
                        parcel.enforceInterface(DESCRIPTOR);
                        startSearch();
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface(DESCRIPTOR);
                        stopSearch();
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface(DESCRIPTOR);
                        registerDeviceSearchListener(IDeviceSearchListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface(DESCRIPTOR);
                        unregisterDeviceSearchListener(IDeviceSearchListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface(DESCRIPTOR);
                        List<DeviceInfo> searchedDeviceList = getSearchedDeviceList();
                        parcel2.writeNoException();
                        parcel2.writeTypedList(searchedDeviceList);
                        return true;
                    case 7:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            deviceInfo = DeviceInfo.CREATOR.createFromParcel(parcel);
                        }
                        connectDevice(deviceInfo);
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            deviceInfo3 = DeviceInfo.CREATOR.createFromParcel(parcel);
                        }
                        boolean disConnectDevice = disConnectDevice(deviceInfo3);
                        parcel2.writeNoException();
                        parcel2.writeInt(disConnectDevice ? 1 : 0);
                        return true;
                    case 9:
                        parcel.enforceInterface(DESCRIPTOR);
                        registerConnectStateListener(IConnectStateListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 10:
                        parcel.enforceInterface(DESCRIPTOR);
                        unregisterConnectStateListener(IConnectStateListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 11:
                        parcel.enforceInterface(DESCRIPTOR);
                        boolean hasDeviceConnected = hasDeviceConnected();
                        parcel2.writeNoException();
                        parcel2.writeInt(hasDeviceConnected ? 1 : 0);
                        return true;
                    case 12:
                        parcel.enforceInterface(DESCRIPTOR);
                        boolean hasSupportMirrorDeviceConnected = hasSupportMirrorDeviceConnected();
                        parcel2.writeNoException();
                        parcel2.writeInt(hasSupportMirrorDeviceConnected ? 1 : 0);
                        return true;
                    case 13:
                        parcel.enforceInterface(DESCRIPTOR);
                        List<DeviceInfo> connectedDevice = getConnectedDevice();
                        parcel2.writeNoException();
                        parcel2.writeTypedList(connectedDevice);
                        return true;
                    case 14:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            mediaSource = MediaSource.CREATOR.createFromParcel(parcel);
                        }
                        startPlayMedia(mediaSource);
                        parcel2.writeNoException();
                        return true;
                    case 15:
                        parcel.enforceInterface(DESCRIPTOR);
                        pause();
                        parcel2.writeNoException();
                        return true;
                    case 16:
                        parcel.enforceInterface(DESCRIPTOR);
                        resume();
                        parcel2.writeNoException();
                        return true;
                    case 17:
                        parcel.enforceInterface(DESCRIPTOR);
                        stop();
                        parcel2.writeNoException();
                        return true;
                    case 18:
                        parcel.enforceInterface(DESCRIPTOR);
                        seekTo(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 19:
                        parcel.enforceInterface(DESCRIPTOR);
                        long currentProgress = getCurrentProgress();
                        parcel2.writeNoException();
                        parcel2.writeLong(currentProgress);
                        return true;
                    case 20:
                        parcel.enforceInterface(DESCRIPTOR);
                        addVolume();
                        parcel2.writeNoException();
                        return true;
                    case 21:
                        parcel.enforceInterface(DESCRIPTOR);
                        subVolume();
                        parcel2.writeNoException();
                        return true;
                    case 22:
                        parcel.enforceInterface(DESCRIPTOR);
                        setVolume(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 23:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            deviceInfo2 = DeviceInfo.CREATOR.createFromParcel(parcel);
                        }
                        startMirror(deviceInfo2);
                        parcel2.writeNoException();
                        return true;
                    case 24:
                        parcel.enforceInterface(DESCRIPTOR);
                        stopMirror();
                        parcel2.writeNoException();
                        return true;
                    case 25:
                        parcel.enforceInterface(DESCRIPTOR);
                        registerControlListener(IDeviceControlListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 26:
                        parcel.enforceInterface(DESCRIPTOR);
                        unregisterControlListener(IDeviceControlListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 27:
                        parcel.enforceInterface(DESCRIPTOR);
                        int playState = getPlayState();
                        parcel2.writeNoException();
                        parcel2.writeInt(playState);
                        return true;
                    case 28:
                        parcel.enforceInterface(DESCRIPTOR);
                        checkShowPermission();
                        parcel2.writeNoException();
                        return true;
                    case 29:
                        parcel.enforceInterface(DESCRIPTOR);
                        boolean checkHasPermission = checkHasPermission();
                        parcel2.writeNoException();
                        parcel2.writeInt(checkHasPermission ? 1 : 0);
                        return true;
                    case 30:
                        parcel.enforceInterface(DESCRIPTOR);
                        registerPermissionResultListener(IDlnaPermissionResultListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 31:
                        parcel.enforceInterface(DESCRIPTOR);
                        unregisterPermissionResultListener(IDlnaPermissionResultListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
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
