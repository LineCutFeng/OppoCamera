package com.heytap.synergy.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.heytap.synergy.api.ISynergyFileTransferCallback;
import com.heytap.synergy.api.ISynergyResponseCallback;
import java.util.List;

/* loaded from: classes6.dex */
public interface ISynergyService extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.synergy.api.ISynergyService";

    int dragFileOnRemote(List<FileInfo> list);

    int getDisplayState();

    String getSdkVersion();

    boolean isCastingPC();

    boolean isConnected();

    boolean isPCConnectSupport();

    int openFileOnRemote(FileInfo fileInfo);

    void registerFileTransferCallback(ISynergyFileTransferCallback iSynergyFileTransferCallback);

    void registerTVStreamCallback(ISynergyResponseCallback iSynergyResponseCallback);

    boolean setCommand(String str, String str2);

    boolean setCommandWithCategory(String str, String str2, String str3);

    void startMirrorCast();

    void stopMirrorCast();

    int transFileState(int i, String str);

    void unregisterFileTransferCallback(ISynergyFileTransferCallback iSynergyFileTransferCallback);

    void unregisterTVStreamCallback(ISynergyResponseCallback iSynergyResponseCallback);

    /* loaded from: classes6.dex */
    public static class Default implements ISynergyService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public int dragFileOnRemote(List<FileInfo> list) {
            return 0;
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public int getDisplayState() {
            return 0;
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public String getSdkVersion() {
            return null;
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public boolean isCastingPC() {
            return false;
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public boolean isConnected() {
            return false;
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public boolean isPCConnectSupport() {
            return false;
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public int openFileOnRemote(FileInfo fileInfo) {
            return 0;
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public boolean setCommand(String str, String str2) {
            return false;
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public boolean setCommandWithCategory(String str, String str2, String str3) {
            return false;
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public int transFileState(int i, String str) {
            return 0;
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public void startMirrorCast() {
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public void stopMirrorCast() {
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public void registerFileTransferCallback(ISynergyFileTransferCallback iSynergyFileTransferCallback) {
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public void registerTVStreamCallback(ISynergyResponseCallback iSynergyResponseCallback) {
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public void unregisterFileTransferCallback(ISynergyFileTransferCallback iSynergyFileTransferCallback) {
        }

        @Override // com.heytap.synergy.api.ISynergyService
        public void unregisterTVStreamCallback(ISynergyResponseCallback iSynergyResponseCallback) {
        }
    }

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements ISynergyService {
        static final int TRANSACTION_dragFileOnRemote = 7;
        static final int TRANSACTION_getDisplayState = 3;
        static final int TRANSACTION_getSdkVersion = 1;
        static final int TRANSACTION_isCastingPC = 15;
        static final int TRANSACTION_isConnected = 14;
        static final int TRANSACTION_isPCConnectSupport = 16;
        static final int TRANSACTION_openFileOnRemote = 6;
        static final int TRANSACTION_registerFileTransferCallback = 4;
        static final int TRANSACTION_registerTVStreamCallback = 10;
        static final int TRANSACTION_setCommand = 2;
        static final int TRANSACTION_setCommandWithCategory = 9;
        static final int TRANSACTION_startMirrorCast = 12;
        static final int TRANSACTION_stopMirrorCast = 13;
        static final int TRANSACTION_transFileState = 8;
        static final int TRANSACTION_unregisterFileTransferCallback = 5;
        static final int TRANSACTION_unregisterTVStreamCallback = 11;

        /* loaded from: classes6.dex */
        public static class Proxy implements ISynergyService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.heytap.synergy.api.ISynergyService
            public int dragFileOnRemote(List<FileInfo> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    if (list == null) {
                        obtain.writeInt(-1);
                    } else {
                        int size = list.size();
                        obtain.writeInt(size);
                        for (int i = 0; i < size; i++) {
                            obtain.writeTypedObject(list.get(i), 0);
                        }
                    }
                    this.mRemote.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.synergy.api.ISynergyService
            public int getDisplayState() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ISynergyService.DESCRIPTOR;
            }

            @Override // com.heytap.synergy.api.ISynergyService
            public String getSdkVersion() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.synergy.api.ISynergyService
            public boolean isCastingPC() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(15, obtain, obtain2, 0);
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

            @Override // com.heytap.synergy.api.ISynergyService
            public boolean isConnected() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(14, obtain, obtain2, 0);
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

            @Override // com.heytap.synergy.api.ISynergyService
            public boolean isPCConnectSupport() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(16, obtain, obtain2, 0);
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

            @Override // com.heytap.synergy.api.ISynergyService
            public int openFileOnRemote(FileInfo fileInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    if (fileInfo != null) {
                        obtain.writeInt(1);
                        fileInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.synergy.api.ISynergyService
            public void registerFileTransferCallback(ISynergyFileTransferCallback iSynergyFileTransferCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    obtain.writeStrongInterface(iSynergyFileTransferCallback);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.synergy.api.ISynergyService
            public void registerTVStreamCallback(ISynergyResponseCallback iSynergyResponseCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    obtain.writeStrongInterface(iSynergyResponseCallback);
                    this.mRemote.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.synergy.api.ISynergyService
            public boolean setCommand(String str, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    boolean z = false;
                    this.mRemote.transact(2, obtain, obtain2, 0);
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

            @Override // com.heytap.synergy.api.ISynergyService
            public boolean setCommandWithCategory(String str, String str2, String str3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    boolean z = false;
                    this.mRemote.transact(9, obtain, obtain2, 0);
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

            @Override // com.heytap.synergy.api.ISynergyService
            public void startMirrorCast() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    this.mRemote.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.synergy.api.ISynergyService
            public void stopMirrorCast() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    this.mRemote.transact(13, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.synergy.api.ISynergyService
            public int transFileState(int i, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    this.mRemote.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.synergy.api.ISynergyService
            public void unregisterFileTransferCallback(ISynergyFileTransferCallback iSynergyFileTransferCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    obtain.writeStrongInterface(iSynergyFileTransferCallback);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.synergy.api.ISynergyService
            public void unregisterTVStreamCallback(ISynergyResponseCallback iSynergyResponseCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyService.DESCRIPTOR);
                    obtain.writeStrongInterface(iSynergyResponseCallback);
                    this.mRemote.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISynergyService.DESCRIPTOR);
        }

        public static ISynergyService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ISynergyService.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ISynergyService)) {
                return new Proxy(iBinder);
            }
            return (ISynergyService) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z;
            FileInfo fileInfo;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISynergyService.DESCRIPTOR);
            }
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        String sdkVersion = getSdkVersion();
                        parcel2.writeNoException();
                        parcel2.writeString(sdkVersion);
                        break;
                    case 2:
                        z = setCommand(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(z ? 1 : 0);
                        break;
                    case 3:
                        z = getDisplayState();
                        parcel2.writeNoException();
                        parcel2.writeInt(z ? 1 : 0);
                        break;
                    case 4:
                        registerFileTransferCallback(ISynergyFileTransferCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        break;
                    case 5:
                        unregisterFileTransferCallback(ISynergyFileTransferCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        break;
                    case 6:
                        Parcelable.Creator<FileInfo> creator = FileInfo.CREATOR;
                        if (parcel.readInt() != 0) {
                            fileInfo = creator.createFromParcel(parcel);
                        } else {
                            fileInfo = null;
                        }
                        z = openFileOnRemote(fileInfo);
                        parcel2.writeNoException();
                        parcel2.writeInt(z ? 1 : 0);
                        break;
                    case 7:
                        z = dragFileOnRemote(parcel.createTypedArrayList(FileInfo.CREATOR));
                        parcel2.writeNoException();
                        parcel2.writeInt(z ? 1 : 0);
                        break;
                    case 8:
                        z = transFileState(parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(z ? 1 : 0);
                        break;
                    case 9:
                        z = setCommandWithCategory(parcel.readString(), parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(z ? 1 : 0);
                        break;
                    case 10:
                        registerTVStreamCallback(ISynergyResponseCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        break;
                    case 11:
                        unregisterTVStreamCallback(ISynergyResponseCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        break;
                    case 12:
                        startMirrorCast();
                        parcel2.writeNoException();
                        break;
                    case 13:
                        stopMirrorCast();
                        parcel2.writeNoException();
                        break;
                    case 14:
                        z = isConnected();
                        parcel2.writeNoException();
                        parcel2.writeInt(z ? 1 : 0);
                        break;
                    case 15:
                        z = isCastingPC();
                        parcel2.writeNoException();
                        parcel2.writeInt(z ? 1 : 0);
                        break;
                    case 16:
                        z = isPCConnectSupport();
                        parcel2.writeNoException();
                        parcel2.writeInt(z ? 1 : 0);
                        break;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
                return true;
            }
            parcel2.writeString(ISynergyService.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
