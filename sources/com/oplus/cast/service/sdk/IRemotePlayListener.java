package com.oplus.cast.service.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes7.dex */
public interface IRemotePlayListener extends IInterface {
    void onCurrentPlayInfo(PlayContentInfo playContentInfo);

    void onCurrentPlayer(String str, long j);

    void onCustomResult(String str, long j);

    void onError(String str, long j);

    void onGetDeviceInfo(RemoteDeviceContentInfo remoteDeviceContentInfo, long j);

    void onGetTriggerType(int i, long j);

    void onGetUri(String str, long j);

    void onMediaNext(long j);

    void onMediaPrevious(long j);

    void onMediaRotate(long j);

    void onMediaScale(long j);

    void onMediaSyncCache(long j);

    void onMediaTransform(long j);

    void onMediaTranslate(long j);

    void onPause(long j);

    void onPlay(long j);

    void onPositionUpdate(long j, long j2, long j3);

    void onQueryResult(PlayContentInfo playContentInfo, long j);

    void onRemoteAppMessage(String str);

    void onRemoteConnectStatus(int i, long j);

    void onRemoteCustomMsg(String str, long j);

    void onRemoteMediaNextCtrl(long j);

    void onRemoteMediaPreviousCtrl(long j);

    void onRemoteMediaSeekCtrl(int i, long j);

    void onRemotePlayState(int i, long j);

    void onRemotePreparedResult(int i);

    void onSeek(long j);

    void onSetUri(long j);

    void onStop(long j);

    void onVolumeChanged(int i, long j);

    void onVolumeMuted(boolean z, long j);

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements IRemotePlayListener {
        private static final String DESCRIPTOR = "com.oplus.cast.service.sdk.IRemotePlayListener";
        static final int TRANSACTION_onCurrentPlayInfo = 14;
        static final int TRANSACTION_onCurrentPlayer = 17;
        static final int TRANSACTION_onCustomResult = 18;
        static final int TRANSACTION_onError = 20;
        static final int TRANSACTION_onGetDeviceInfo = 19;
        static final int TRANSACTION_onGetTriggerType = 6;
        static final int TRANSACTION_onGetUri = 5;
        static final int TRANSACTION_onMediaNext = 22;
        static final int TRANSACTION_onMediaPrevious = 23;
        static final int TRANSACTION_onMediaRotate = 30;
        static final int TRANSACTION_onMediaScale = 26;
        static final int TRANSACTION_onMediaSyncCache = 27;
        static final int TRANSACTION_onMediaTransform = 31;
        static final int TRANSACTION_onMediaTranslate = 29;
        static final int TRANSACTION_onPause = 8;
        static final int TRANSACTION_onPlay = 7;
        static final int TRANSACTION_onPositionUpdate = 2;
        static final int TRANSACTION_onQueryResult = 13;
        static final int TRANSACTION_onRemoteAppMessage = 15;
        static final int TRANSACTION_onRemoteConnectStatus = 1;
        static final int TRANSACTION_onRemoteCustomMsg = 16;
        static final int TRANSACTION_onRemoteMediaNextCtrl = 24;
        static final int TRANSACTION_onRemoteMediaPreviousCtrl = 25;
        static final int TRANSACTION_onRemoteMediaSeekCtrl = 28;
        static final int TRANSACTION_onRemotePlayState = 3;
        static final int TRANSACTION_onRemotePreparedResult = 21;
        static final int TRANSACTION_onSeek = 9;
        static final int TRANSACTION_onSetUri = 4;
        static final int TRANSACTION_onStop = 10;
        static final int TRANSACTION_onVolumeChanged = 11;
        static final int TRANSACTION_onVolumeMuted = 12;

        /* loaded from: classes7.dex */
        public static class Proxy implements IRemotePlayListener {
            public static IRemotePlayListener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onCurrentPlayInfo(PlayContentInfo playContentInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (playContentInfo != null) {
                        obtain.writeInt(1);
                        playContentInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(14, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onCurrentPlayInfo(playContentInfo);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onCurrentPlayer(String str, long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(17, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onCurrentPlayer(str, j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onCustomResult(String str, long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(18, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onCustomResult(str, j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onError(String str, long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(20, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onError(str, j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onGetDeviceInfo(RemoteDeviceContentInfo remoteDeviceContentInfo, long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (remoteDeviceContentInfo != null) {
                        obtain.writeInt(1);
                        remoteDeviceContentInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeLong(j);
                    if (this.mRemote.transact(19, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onGetDeviceInfo(remoteDeviceContentInfo, j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onGetTriggerType(int i, long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(6, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onGetTriggerType(i, j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onGetUri(String str, long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(5, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onGetUri(str, j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onMediaNext(long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(22, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onMediaNext(j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onMediaPrevious(long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(23, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onMediaPrevious(j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onMediaRotate(long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(30, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onMediaRotate(j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onMediaScale(long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(26, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onMediaScale(j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onMediaSyncCache(long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(27, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onMediaSyncCache(j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onMediaTransform(long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(31, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onMediaTransform(j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onMediaTranslate(long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(29, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onMediaTranslate(j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onPause(long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(8, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPause(j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onPlay(long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(7, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPlay(j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onPositionUpdate(long j, long j2, long j3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeLong(j);
                    obtain.writeLong(j2);
                    obtain.writeLong(j3);
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPositionUpdate(j, j2, j3);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onQueryResult(PlayContentInfo playContentInfo, long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (playContentInfo != null) {
                        obtain.writeInt(1);
                        playContentInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeLong(j);
                    if (this.mRemote.transact(13, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onQueryResult(playContentInfo, j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onRemoteAppMessage(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (this.mRemote.transact(15, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onRemoteAppMessage(str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onRemoteConnectStatus(int i, long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onRemoteConnectStatus(i, j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onRemoteCustomMsg(String str, long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(16, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onRemoteCustomMsg(str, j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onRemoteMediaNextCtrl(long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(24, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onRemoteMediaNextCtrl(j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onRemoteMediaPreviousCtrl(long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(25, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onRemoteMediaPreviousCtrl(j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onRemoteMediaSeekCtrl(int i, long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(28, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onRemoteMediaSeekCtrl(i, j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onRemotePlayState(int i, long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(3, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onRemotePlayState(i, j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onRemotePreparedResult(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (this.mRemote.transact(21, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onRemotePreparedResult(i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onSeek(long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(9, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onSeek(j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onSetUri(long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(4, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onSetUri(j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onStop(long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(10, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onStop(j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onVolumeChanged(int i, long j) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeLong(j);
                    if (this.mRemote.transact(11, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onVolumeChanged(i, j);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IRemotePlayListener
            public void onVolumeMuted(boolean z, long j) {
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
                    obtain.writeLong(j);
                    if (this.mRemote.transact(12, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onVolumeMuted(z, j);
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

        public static IRemotePlayListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IRemotePlayListener)) {
                return new Proxy(iBinder);
            }
            return (IRemotePlayListener) queryLocalInterface;
        }

        public static IRemotePlayListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IRemotePlayListener iRemotePlayListener) {
            if (Proxy.sDefaultImpl != null || iRemotePlayListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = iRemotePlayListener;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            if (i != 1598968902) {
                PlayContentInfo playContentInfo = null;
                RemoteDeviceContentInfo remoteDeviceContentInfo = null;
                PlayContentInfo playContentInfo2 = null;
                switch (i) {
                    case 1:
                        parcel.enforceInterface(DESCRIPTOR);
                        onRemoteConnectStatus(parcel.readInt(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface(DESCRIPTOR);
                        onPositionUpdate(parcel.readLong(), parcel.readLong(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface(DESCRIPTOR);
                        onRemotePlayState(parcel.readInt(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface(DESCRIPTOR);
                        onSetUri(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface(DESCRIPTOR);
                        onGetUri(parcel.readString(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface(DESCRIPTOR);
                        onGetTriggerType(parcel.readInt(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface(DESCRIPTOR);
                        onPlay(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        parcel.enforceInterface(DESCRIPTOR);
                        onPause(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        parcel.enforceInterface(DESCRIPTOR);
                        onSeek(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 10:
                        parcel.enforceInterface(DESCRIPTOR);
                        onStop(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 11:
                        parcel.enforceInterface(DESCRIPTOR);
                        onVolumeChanged(parcel.readInt(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 12:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        onVolumeMuted(z, parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 13:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            playContentInfo = PlayContentInfo.CREATOR.createFromParcel(parcel);
                        }
                        onQueryResult(playContentInfo, parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 14:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            playContentInfo2 = PlayContentInfo.CREATOR.createFromParcel(parcel);
                        }
                        onCurrentPlayInfo(playContentInfo2);
                        parcel2.writeNoException();
                        return true;
                    case 15:
                        parcel.enforceInterface(DESCRIPTOR);
                        onRemoteAppMessage(parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 16:
                        parcel.enforceInterface(DESCRIPTOR);
                        onRemoteCustomMsg(parcel.readString(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 17:
                        parcel.enforceInterface(DESCRIPTOR);
                        onCurrentPlayer(parcel.readString(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 18:
                        parcel.enforceInterface(DESCRIPTOR);
                        onCustomResult(parcel.readString(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 19:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            remoteDeviceContentInfo = RemoteDeviceContentInfo.CREATOR.createFromParcel(parcel);
                        }
                        onGetDeviceInfo(remoteDeviceContentInfo, parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 20:
                        parcel.enforceInterface(DESCRIPTOR);
                        onError(parcel.readString(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 21:
                        parcel.enforceInterface(DESCRIPTOR);
                        onRemotePreparedResult(parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 22:
                        parcel.enforceInterface(DESCRIPTOR);
                        onMediaNext(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 23:
                        parcel.enforceInterface(DESCRIPTOR);
                        onMediaPrevious(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 24:
                        parcel.enforceInterface(DESCRIPTOR);
                        onRemoteMediaNextCtrl(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 25:
                        parcel.enforceInterface(DESCRIPTOR);
                        onRemoteMediaPreviousCtrl(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 26:
                        parcel.enforceInterface(DESCRIPTOR);
                        onMediaScale(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 27:
                        parcel.enforceInterface(DESCRIPTOR);
                        onMediaSyncCache(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 28:
                        parcel.enforceInterface(DESCRIPTOR);
                        onRemoteMediaSeekCtrl(parcel.readInt(), parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 29:
                        parcel.enforceInterface(DESCRIPTOR);
                        onMediaTranslate(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 30:
                        parcel.enforceInterface(DESCRIPTOR);
                        onMediaRotate(parcel.readLong());
                        parcel2.writeNoException();
                        return true;
                    case 31:
                        parcel.enforceInterface(DESCRIPTOR);
                        onMediaTransform(parcel.readLong());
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

    /* loaded from: classes7.dex */
    public static class Default implements IRemotePlayListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onCurrentPlayInfo(PlayContentInfo playContentInfo) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onMediaNext(long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onMediaPrevious(long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onMediaRotate(long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onMediaScale(long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onMediaSyncCache(long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onMediaTransform(long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onMediaTranslate(long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onPause(long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onPlay(long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onRemoteAppMessage(String str) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onRemoteMediaNextCtrl(long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onRemoteMediaPreviousCtrl(long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onRemotePreparedResult(int i) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onSeek(long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onSetUri(long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onStop(long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onCurrentPlayer(String str, long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onCustomResult(String str, long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onError(String str, long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onGetDeviceInfo(RemoteDeviceContentInfo remoteDeviceContentInfo, long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onGetTriggerType(int i, long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onGetUri(String str, long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onQueryResult(PlayContentInfo playContentInfo, long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onRemoteConnectStatus(int i, long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onRemoteCustomMsg(String str, long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onRemoteMediaSeekCtrl(int i, long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onRemotePlayState(int i, long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onVolumeChanged(int i, long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onVolumeMuted(boolean z, long j) {
        }

        @Override // com.oplus.cast.service.sdk.IRemotePlayListener
        public void onPositionUpdate(long j, long j2, long j3) {
        }
    }
}
