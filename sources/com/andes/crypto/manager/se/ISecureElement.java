package com.andes.crypto.manager.se;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import kotlin.text.Typography;
import org.apache.commons.io.FilenameUtils;

/* loaded from: classes.dex */
public interface ISecureElement extends IInterface {
    public static final String DESCRIPTOR = "vendor$oplus$hardware$secure_element$ISecureElement".replace((char) Typography.dollar, (char) FilenameUtils.EXTENSION_SEPARATOR);
    public static final String HASH = "25b290e537996d74293658ad2447e9c2c9d01af9";
    public static final int VERSION = 1;

    /* loaded from: classes.dex */
    public static class Default implements ISecureElement {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.andes.crypto.manager.se.ISecureElement
        public String getInterfaceHash() {
            return "";
        }

        @Override // com.andes.crypto.manager.se.ISecureElement
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // com.andes.crypto.manager.se.ISecureElement
        public boolean is_device_locked() {
            return false;
        }

        @Override // com.andes.crypto.manager.se.ISecureElement
        public int is_se_broken() {
            return 0;
        }

        @Override // com.andes.crypto.manager.se.ISecureElement
        public byte[] symmetric_crypto(byte[] bArr, byte[] bArr2, int i, int i2) {
            return null;
        }
    }

    String getInterfaceHash();

    int getInterfaceVersion();

    boolean is_device_locked();

    int is_se_broken();

    byte[] symmetric_crypto(byte[] bArr, byte[] bArr2, int i, int i2);

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements ISecureElement {
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_is_device_locked = 2;
        static final int TRANSACTION_is_se_broken = 1;
        static final int TRANSACTION_symmetric_crypto = 3;

        /* loaded from: classes.dex */
        public static class Proxy implements ISecureElement {
            private IBinder mRemote;
            private int mCachedVersion = -1;
            private String mCachedHash = "-1";

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISecureElement.DESCRIPTOR;
            }

            @Override // com.andes.crypto.manager.se.ISecureElement
            public synchronized String getInterfaceHash() {
                if ("-1".equals(this.mCachedHash)) {
                    Parcel obtain = Parcel.obtain();
                    Parcel obtain2 = Parcel.obtain();
                    obtain.writeInterfaceToken(ISecureElement.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getInterfaceHash, obtain, obtain2, 0);
                    obtain2.readException();
                    this.mCachedHash = obtain2.readString();
                    obtain2.recycle();
                    obtain.recycle();
                }
                return this.mCachedHash;
            }

            @Override // com.andes.crypto.manager.se.ISecureElement
            public int getInterfaceVersion() {
                if (this.mCachedVersion == -1) {
                    Parcel obtain = Parcel.obtain();
                    Parcel obtain2 = Parcel.obtain();
                    try {
                        obtain.writeInterfaceToken(ISecureElement.DESCRIPTOR);
                        this.mRemote.transact(16777215, obtain, obtain2, 0);
                        obtain2.readException();
                        this.mCachedVersion = obtain2.readInt();
                    } finally {
                        obtain2.recycle();
                        obtain.recycle();
                    }
                }
                return this.mCachedVersion;
            }

            @Override // com.andes.crypto.manager.se.ISecureElement
            public boolean is_device_locked() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISecureElement.DESCRIPTOR);
                    if (this.mRemote.transact(2, obtain, obtain2, 0)) {
                        obtain2.readException();
                        return obtain2.readBoolean();
                    }
                    throw new RemoteException("Method is_device_locked is unimplemented.");
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.andes.crypto.manager.se.ISecureElement
            public int is_se_broken() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISecureElement.DESCRIPTOR);
                    if (this.mRemote.transact(1, obtain, obtain2, 0)) {
                        obtain2.readException();
                        return obtain2.readInt();
                    }
                    throw new RemoteException("Method is_se_broken is unimplemented.");
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.andes.crypto.manager.se.ISecureElement
            public byte[] symmetric_crypto(byte[] bArr, byte[] bArr2, int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISecureElement.DESCRIPTOR);
                    obtain.writeByteArray(bArr);
                    obtain.writeByteArray(bArr2);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (this.mRemote.transact(3, obtain, obtain2, 0)) {
                        obtain2.readException();
                        return obtain2.createByteArray();
                    }
                    throw new RemoteException("Method symmetric_crypto is unimplemented.");
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            markVintfStability();
            attachInterface(this, ISecureElement.DESCRIPTOR);
        }

        public static ISecureElement asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ISecureElement.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ISecureElement)) {
                return new Proxy(iBinder);
            }
            return (ISecureElement) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = ISecureElement.DESCRIPTOR;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(str);
            }
            switch (i) {
                case TRANSACTION_getInterfaceHash /* 16777214 */:
                    parcel2.writeNoException();
                    parcel2.writeString(getInterfaceHash());
                    return true;
                case 16777215:
                    parcel2.writeNoException();
                    parcel2.writeInt(getInterfaceVersion());
                    return true;
                case 1598968902:
                    parcel2.writeString(str);
                    return true;
                default:
                    if (i == 1) {
                        int is_se_broken = is_se_broken();
                        parcel2.writeNoException();
                        parcel2.writeInt(is_se_broken);
                    } else if (i == 2) {
                        boolean is_device_locked = is_device_locked();
                        parcel2.writeNoException();
                        parcel2.writeBoolean(is_device_locked);
                    } else if (i != 3) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    } else {
                        byte[] createByteArray = parcel.createByteArray();
                        byte[] createByteArray2 = parcel.createByteArray();
                        int readInt = parcel.readInt();
                        int readInt2 = parcel.readInt();
                        parcel.enforceNoDataAvail();
                        byte[] symmetric_crypto = symmetric_crypto(createByteArray, createByteArray2, readInt, readInt2);
                        parcel2.writeNoException();
                        parcel2.writeByteArray(symmetric_crypto);
                    }
                    return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
