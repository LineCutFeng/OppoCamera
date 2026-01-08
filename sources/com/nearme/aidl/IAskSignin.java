package com.nearme.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;

/* loaded from: classes6.dex */
public interface IAskSignin extends IInterface {

    /* loaded from: classes6.dex */
    public static class Default implements IAskSignin {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.nearme.aidl.IAskSignin
        public UserEntity reqSignin(String str, String str2, String str3, String str4, String str5) {
            return null;
        }
    }

    UserEntity reqSignin(String str, String str2, String str3, String str4, String str5);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements IAskSignin {
        private static final String DESCRIPTOR = UCCommonXor8Provider.getNormalStrByDecryptXOR8("kge&fmizem&iald&AI{c[aofaf");
        static final int TRANSACTION_reqSignin = 1;

        /* loaded from: classes6.dex */
        public static class Proxy implements IAskSignin {
            public static IAskSignin sDefaultImpl;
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

            @Override // com.nearme.aidl.IAskSignin
            public UserEntity reqSignin(String str, String str2, String str3, String str4, String str5) {
                UserEntity userEntity;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeString(str4);
                    obtain.writeString(str5);
                    if (!this.mRemote.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().reqSignin(str, str2, str3, str4, str5);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        userEntity = UserEntity.CREATOR.createFromParcel(obtain2);
                    } else {
                        userEntity = null;
                    }
                    return userEntity;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IAskSignin asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IAskSignin)) {
                return new Proxy(iBinder);
            }
            return (IAskSignin) queryLocalInterface;
        }

        public static IAskSignin getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IAskSignin iAskSignin) {
            if (Proxy.sDefaultImpl != null || iAskSignin == null) {
                return false;
            }
            Proxy.sDefaultImpl = iAskSignin;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = DESCRIPTOR;
            if (i == 1) {
                parcel.enforceInterface(str);
                UserEntity reqSignin = reqSignin(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                if (reqSignin != null) {
                    parcel2.writeInt(1);
                    reqSignin.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(str);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
