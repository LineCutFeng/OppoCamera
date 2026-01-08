package com.heytap.synergy.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes6.dex */
public interface ISynergyFileTransferCallback extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.synergy.api.ISynergyFileTransferCallback";

    /* loaded from: classes6.dex */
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

    void onDisplayStateChange(int i);

    void onFileOpen(FileInfo fileInfo);

    void onFileOpenFail(FileInfo fileInfo);

    boolean onFileOpenSaved(String str, String str2);

    void onFileOpenSuccess(FileInfo fileInfo);

    List<FileInfo> onGetFileInfo(FilePosition filePosition);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements ISynergyFileTransferCallback {
        static final int TRANSACTION_onDisplayStateChange = 1;
        static final int TRANSACTION_onFileOpen = 3;
        static final int TRANSACTION_onFileOpenFail = 5;
        static final int TRANSACTION_onFileOpenSaved = 2;
        static final int TRANSACTION_onFileOpenSuccess = 4;
        static final int TRANSACTION_onGetFileInfo = 6;

        /* loaded from: classes6.dex */
        public static class Proxy implements ISynergyFileTransferCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISynergyFileTransferCallback.DESCRIPTOR;
            }

            @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
            public void onDisplayStateChange(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyFileTransferCallback.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
            public void onFileOpen(FileInfo fileInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyFileTransferCallback.DESCRIPTOR);
                    a.b(obtain, fileInfo);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
            public void onFileOpenFail(FileInfo fileInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyFileTransferCallback.DESCRIPTOR);
                    a.b(obtain, fileInfo);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
            public boolean onFileOpenSaved(String str, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyFileTransferCallback.DESCRIPTOR);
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

            @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
            public void onFileOpenSuccess(FileInfo fileInfo) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyFileTransferCallback.DESCRIPTOR);
                    a.b(obtain, fileInfo);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
            public List<FileInfo> onGetFileInfo(FilePosition filePosition) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISynergyFileTransferCallback.DESCRIPTOR);
                    a.b(obtain, filePosition);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(FileInfo.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISynergyFileTransferCallback.DESCRIPTOR);
        }

        public static ISynergyFileTransferCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ISynergyFileTransferCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ISynergyFileTransferCallback)) {
                return new Proxy(iBinder);
            }
            return (ISynergyFileTransferCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISynergyFileTransferCallback.DESCRIPTOR);
            }
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        onDisplayStateChange(parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 2:
                        boolean onFileOpenSaved = onFileOpenSaved(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(onFileOpenSaved ? 1 : 0);
                        break;
                    case 3:
                        onFileOpen((FileInfo) a.a(parcel, FileInfo.CREATOR));
                        parcel2.writeNoException();
                        break;
                    case 4:
                        onFileOpenSuccess((FileInfo) a.a(parcel, FileInfo.CREATOR));
                        parcel2.writeNoException();
                        break;
                    case 5:
                        onFileOpenFail((FileInfo) a.a(parcel, FileInfo.CREATOR));
                        parcel2.writeNoException();
                        break;
                    case 6:
                        List<FileInfo> onGetFileInfo = onGetFileInfo((FilePosition) a.a(parcel, FilePosition.CREATOR));
                        parcel2.writeNoException();
                        if (onGetFileInfo == null) {
                            parcel2.writeInt(-1);
                            break;
                        } else {
                            int size = onGetFileInfo.size();
                            parcel2.writeInt(size);
                            for (int i3 = 0; i3 < size; i3++) {
                                parcel2.writeTypedObject(onGetFileInfo.get(i3), 1);
                            }
                            break;
                        }
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
                return true;
            }
            parcel2.writeString(ISynergyFileTransferCallback.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes6.dex */
    public static class Default implements ISynergyFileTransferCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
        public boolean onFileOpenSaved(String str, String str2) {
            return false;
        }

        @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
        public List<FileInfo> onGetFileInfo(FilePosition filePosition) {
            return null;
        }

        @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
        public void onDisplayStateChange(int i) {
        }

        @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
        public void onFileOpen(FileInfo fileInfo) {
        }

        @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
        public void onFileOpenFail(FileInfo fileInfo) {
        }

        @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
        public void onFileOpenSuccess(FileInfo fileInfo) {
        }
    }
}
