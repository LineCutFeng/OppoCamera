package com.oplus.linker.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.linker.api.IChannelEstablishStateCallback;
import com.oplus.linker.api.IConnectDeviceCallback;
import com.oplus.linker.api.IMirrorConnectCallback;
import com.oplus.linker.api.IQueryDeviceCallback;
import com.oplus.linker.api.ISynergyResponseCallback;

/* loaded from: classes11.dex */
public interface ICastEngineServiceInterface extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.linker.api.ICastEngineServiceInterface";

    /* loaded from: classes11.dex */
    public static class a {
        public static Object a(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static void b(Parcel parcel, Parcelable parcelable) {
            if (parcelable != null) {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, 0);
                return;
            }
            parcel.writeInt(0);
        }
    }

    void cancelConnecting();

    void disconnect();

    boolean isAdaptiveContentConnected();

    boolean isConnected();

    boolean isTvRelayConnected();

    boolean needCloseCastEngine();

    void registerTVStreamCallback(ISynergyResponseCallback iSynergyResponseCallback);

    void setBusinessRunning(boolean z);

    boolean setCommandWithCategory(String str, String str2, String str3);

    void startCast(DisplayDevice displayDevice, IMirrorConnectCallback iMirrorConnectCallback);

    void startCastWithQrResult(String str, IMirrorConnectCallback iMirrorConnectCallback);

    void startChannelEstablish(DisplayDevice displayDevice, IChannelEstablishStateCallback iChannelEstablishStateCallback);

    void startConnect(DisplayDevice displayDevice, IConnectDeviceCallback iConnectDeviceCallback);

    void startConnectFromCp(DisplayDevice displayDevice, IConnectDeviceCallback iConnectDeviceCallback);

    void startDiscovery(IQueryDeviceCallback iQueryDeviceCallback);

    void startMiracastDirect(DisplayDevice displayDevice);

    void startNfcCast();

    void startWXCast();

    void stopCast();

    void stopDiscovery();

    void stopWXCast();

    void updatePlayState();

    /* loaded from: classes11.dex */
    public static class Default implements ICastEngineServiceInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public boolean isAdaptiveContentConnected() {
            return false;
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public boolean isConnected() {
            return false;
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public boolean isTvRelayConnected() {
            return false;
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public boolean needCloseCastEngine() {
            return false;
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public boolean setCommandWithCategory(String str, String str2, String str3) {
            return false;
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void cancelConnecting() {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void disconnect() {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void startNfcCast() {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void startWXCast() {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void stopCast() {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void stopDiscovery() {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void stopWXCast() {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void updatePlayState() {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void registerTVStreamCallback(ISynergyResponseCallback iSynergyResponseCallback) {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void setBusinessRunning(boolean z) {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void startDiscovery(IQueryDeviceCallback iQueryDeviceCallback) {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void startMiracastDirect(DisplayDevice displayDevice) {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void startCast(DisplayDevice displayDevice, IMirrorConnectCallback iMirrorConnectCallback) {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void startCastWithQrResult(String str, IMirrorConnectCallback iMirrorConnectCallback) {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void startChannelEstablish(DisplayDevice displayDevice, IChannelEstablishStateCallback iChannelEstablishStateCallback) {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void startConnect(DisplayDevice displayDevice, IConnectDeviceCallback iConnectDeviceCallback) {
        }

        @Override // com.oplus.linker.api.ICastEngineServiceInterface
        public void startConnectFromCp(DisplayDevice displayDevice, IConnectDeviceCallback iConnectDeviceCallback) {
        }
    }

    /* loaded from: classes11.dex */
    public static abstract class Stub extends Binder implements ICastEngineServiceInterface {
        static final int TRANSACTION_cancelConnecting = 108;
        static final int TRANSACTION_disconnect = 107;
        static final int TRANSACTION_isAdaptiveContentConnected = 122;
        static final int TRANSACTION_isConnected = 110;
        static final int TRANSACTION_isTvRelayConnected = 118;
        static final int TRANSACTION_needCloseCastEngine = 121;
        static final int TRANSACTION_registerTVStreamCallback = 111;
        static final int TRANSACTION_setBusinessRunning = 117;
        static final int TRANSACTION_setCommandWithCategory = 112;
        static final int TRANSACTION_startCast = 105;
        static final int TRANSACTION_startCastWithQrResult = 109;
        static final int TRANSACTION_startChannelEstablish = 120;
        static final int TRANSACTION_startConnect = 104;
        static final int TRANSACTION_startConnectFromCp = 123;
        static final int TRANSACTION_startDiscovery = 102;
        static final int TRANSACTION_startMiracastDirect = 124;
        static final int TRANSACTION_startNfcCast = 119;
        static final int TRANSACTION_startWXCast = 113;
        static final int TRANSACTION_stopCast = 115;
        static final int TRANSACTION_stopDiscovery = 103;
        static final int TRANSACTION_stopWXCast = 114;
        static final int TRANSACTION_updatePlayState = 116;

        /* loaded from: classes11.dex */
        public static class Proxy implements ICastEngineServiceInterface {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void cancelConnecting() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    this.mRemote.transact(108, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void disconnect() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    this.mRemote.transact(107, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ICastEngineServiceInterface.DESCRIPTOR;
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public boolean isAdaptiveContentConnected() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(122, obtain, obtain2, 0);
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

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public boolean isConnected() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(110, obtain, obtain2, 0);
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

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public boolean isTvRelayConnected() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(118, obtain, obtain2, 0);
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

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public boolean needCloseCastEngine() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(121, obtain, obtain2, 0);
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

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void registerTVStreamCallback(ISynergyResponseCallback iSynergyResponseCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    obtain.writeStrongInterface(iSynergyResponseCallback);
                    this.mRemote.transact(111, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void setBusinessRunning(boolean z) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(117, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public boolean setCommandWithCategory(String str, String str2, String str3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    boolean z = false;
                    this.mRemote.transact(112, obtain, obtain2, 0);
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

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void startCast(DisplayDevice displayDevice, IMirrorConnectCallback iMirrorConnectCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    a.b(obtain, displayDevice);
                    obtain.writeStrongInterface(iMirrorConnectCallback);
                    this.mRemote.transact(105, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void startCastWithQrResult(String str, IMirrorConnectCallback iMirrorConnectCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeStrongInterface(iMirrorConnectCallback);
                    this.mRemote.transact(109, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void startChannelEstablish(DisplayDevice displayDevice, IChannelEstablishStateCallback iChannelEstablishStateCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    a.b(obtain, displayDevice);
                    obtain.writeStrongInterface(iChannelEstablishStateCallback);
                    this.mRemote.transact(120, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void startConnect(DisplayDevice displayDevice, IConnectDeviceCallback iConnectDeviceCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    a.b(obtain, displayDevice);
                    obtain.writeStrongInterface(iConnectDeviceCallback);
                    this.mRemote.transact(104, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void startConnectFromCp(DisplayDevice displayDevice, IConnectDeviceCallback iConnectDeviceCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    a.b(obtain, displayDevice);
                    obtain.writeStrongInterface(iConnectDeviceCallback);
                    this.mRemote.transact(123, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void startDiscovery(IQueryDeviceCallback iQueryDeviceCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    obtain.writeStrongInterface(iQueryDeviceCallback);
                    this.mRemote.transact(102, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void startMiracastDirect(DisplayDevice displayDevice) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    a.b(obtain, displayDevice);
                    this.mRemote.transact(124, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void startNfcCast() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    this.mRemote.transact(119, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void startWXCast() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    this.mRemote.transact(113, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void stopCast() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    this.mRemote.transact(115, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void stopDiscovery() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    this.mRemote.transact(103, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void stopWXCast() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    this.mRemote.transact(114, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.linker.api.ICastEngineServiceInterface
            public void updatePlayState() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ICastEngineServiceInterface.DESCRIPTOR);
                    this.mRemote.transact(116, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ICastEngineServiceInterface.DESCRIPTOR);
        }

        public static ICastEngineServiceInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ICastEngineServiceInterface.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ICastEngineServiceInterface)) {
                return new Proxy(iBinder);
            }
            return (ICastEngineServiceInterface) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            boolean z2;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ICastEngineServiceInterface.DESCRIPTOR);
            }
            if (i != 1598968902) {
                switch (i) {
                    case 102:
                        startDiscovery(IQueryDeviceCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 103:
                        stopDiscovery();
                        parcel2.writeNoException();
                        return true;
                    case 104:
                        startConnect((DisplayDevice) a.a(parcel, DisplayDevice.CREATOR), IConnectDeviceCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 105:
                        startCast((DisplayDevice) a.a(parcel, DisplayDevice.CREATOR), IMirrorConnectCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 106:
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                    case 107:
                        disconnect();
                        parcel2.writeNoException();
                        return true;
                    case 108:
                        cancelConnecting();
                        parcel2.writeNoException();
                        return true;
                    case 109:
                        startCastWithQrResult(parcel.readString(), IMirrorConnectCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 110:
                        z = isConnected();
                        parcel2.writeNoException();
                        int i3 = z ? 1 : 0;
                        int i4 = z ? 1 : 0;
                        int i5 = z ? 1 : 0;
                        int i6 = z ? 1 : 0;
                        int i7 = z ? 1 : 0;
                        int i8 = z ? 1 : 0;
                        parcel2.writeInt(i3);
                        return true;
                    case 111:
                        registerTVStreamCallback(ISynergyResponseCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 112:
                        z = setCommandWithCategory(parcel.readString(), parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        int i3 = z ? 1 : 0;
                        int i4 = z ? 1 : 0;
                        int i5 = z ? 1 : 0;
                        int i6 = z ? 1 : 0;
                        int i7 = z ? 1 : 0;
                        int i8 = z ? 1 : 0;
                        parcel2.writeInt(i3);
                        return true;
                    case 113:
                        startWXCast();
                        parcel2.writeNoException();
                        return true;
                    case 114:
                        stopWXCast();
                        parcel2.writeNoException();
                        return true;
                    case 115:
                        stopCast();
                        parcel2.writeNoException();
                        return true;
                    case 116:
                        updatePlayState();
                        parcel2.writeNoException();
                        return true;
                    case 117:
                        if (parcel.readInt() != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        setBusinessRunning(z2);
                        parcel2.writeNoException();
                        return true;
                    case 118:
                        z = isTvRelayConnected();
                        parcel2.writeNoException();
                        int i3 = z ? 1 : 0;
                        int i4 = z ? 1 : 0;
                        int i5 = z ? 1 : 0;
                        int i6 = z ? 1 : 0;
                        int i7 = z ? 1 : 0;
                        int i8 = z ? 1 : 0;
                        parcel2.writeInt(i3);
                        return true;
                    case 119:
                        startNfcCast();
                        parcel2.writeNoException();
                        return true;
                    case 120:
                        startChannelEstablish((DisplayDevice) a.a(parcel, DisplayDevice.CREATOR), IChannelEstablishStateCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 121:
                        z = needCloseCastEngine();
                        parcel2.writeNoException();
                        int i3 = z ? 1 : 0;
                        int i4 = z ? 1 : 0;
                        int i5 = z ? 1 : 0;
                        int i6 = z ? 1 : 0;
                        int i7 = z ? 1 : 0;
                        int i8 = z ? 1 : 0;
                        parcel2.writeInt(i3);
                        return true;
                    case 122:
                        z = isAdaptiveContentConnected();
                        parcel2.writeNoException();
                        int i3 = z ? 1 : 0;
                        int i4 = z ? 1 : 0;
                        int i5 = z ? 1 : 0;
                        int i6 = z ? 1 : 0;
                        int i7 = z ? 1 : 0;
                        int i8 = z ? 1 : 0;
                        parcel2.writeInt(i3);
                        return true;
                    case 123:
                        startConnectFromCp((DisplayDevice) a.a(parcel, DisplayDevice.CREATOR), IConnectDeviceCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 124:
                        startMiracastDirect((DisplayDevice) a.a(parcel, DisplayDevice.CREATOR));
                        parcel2.writeNoException();
                        return true;
                }
            } else {
                parcel2.writeString(ICastEngineServiceInterface.DESCRIPTOR);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
