package com.nearme.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.nearme.aidl.ICallBack;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;

/* loaded from: classes6.dex */
public interface IAskTokenByAppCode extends IInterface {
    void registerCallback(ICallBack iCallBack);

    UserEntity reqReSignin(String str, String str2);

    UserEntity reqSwitchAccount(String str, String str2);

    UserEntity reqToken(String str, String str2);

    void unregisterCallback(ICallBack iCallBack);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements IAskTokenByAppCode {
        private static final String DESCRIPTOR = UCCommonXor8Provider.getNormalStrByDecryptXOR8("kge&fmizem&iald&AI{c\\gcmfJqIxxKglm");
        static final int TRANSACTION_registerCallback = 1;
        static final int TRANSACTION_reqReSignin = 4;
        static final int TRANSACTION_reqSwitchAccount = 5;
        static final int TRANSACTION_reqToken = 3;
        static final int TRANSACTION_unregisterCallback = 2;

        /* loaded from: classes6.dex */
        public static class Proxy implements IAskTokenByAppCode {
            public static IAskTokenByAppCode sDefaultImpl;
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

            @Override // com.nearme.aidl.IAskTokenByAppCode
            public void registerCallback(ICallBack iCallBack) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iCallBack != null) {
                        iBinder = iCallBack.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerCallback(iCallBack);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.nearme.aidl.IAskTokenByAppCode
            public UserEntity reqReSignin(String str, String str2) {
                UserEntity userEntity;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (!this.mRemote.transact(4, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().reqReSignin(str, str2);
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

            @Override // com.nearme.aidl.IAskTokenByAppCode
            public UserEntity reqSwitchAccount(String str, String str2) {
                UserEntity userEntity;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (!this.mRemote.transact(5, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().reqSwitchAccount(str, str2);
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

            @Override // com.nearme.aidl.IAskTokenByAppCode
            public UserEntity reqToken(String str, String str2) {
                UserEntity userEntity;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (!this.mRemote.transact(3, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().reqToken(str, str2);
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

            @Override // com.nearme.aidl.IAskTokenByAppCode
            public void unregisterCallback(ICallBack iCallBack) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iCallBack != null) {
                        iBinder = iCallBack.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterCallback(iCallBack);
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

        public static IAskTokenByAppCode asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IAskTokenByAppCode)) {
                return new Proxy(iBinder);
            }
            return (IAskTokenByAppCode) queryLocalInterface;
        }

        public static IAskTokenByAppCode getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IAskTokenByAppCode iAskTokenByAppCode) {
            if (Proxy.sDefaultImpl != null || iAskTokenByAppCode == null) {
                return false;
            }
            Proxy.sDefaultImpl = iAskTokenByAppCode;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = DESCRIPTOR;
            if (i == 1) {
                parcel.enforceInterface(str);
                registerCallback(ICallBack.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(str);
                unregisterCallback(ICallBack.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            } else if (i == 3) {
                parcel.enforceInterface(str);
                UserEntity reqToken = reqToken(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                if (reqToken != null) {
                    parcel2.writeInt(1);
                    reqToken.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            } else if (i == 4) {
                parcel.enforceInterface(str);
                UserEntity reqReSignin = reqReSignin(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                if (reqReSignin != null) {
                    parcel2.writeInt(1);
                    reqReSignin.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            } else if (i == 5) {
                parcel.enforceInterface(str);
                UserEntity reqSwitchAccount = reqSwitchAccount(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                if (reqSwitchAccount != null) {
                    parcel2.writeInt(1);
                    reqSwitchAccount.writeToParcel(parcel2, 1);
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

    /* loaded from: classes6.dex */
    public static class Default implements IAskTokenByAppCode {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.nearme.aidl.IAskTokenByAppCode
        public UserEntity reqReSignin(String str, String str2) {
            return null;
        }

        @Override // com.nearme.aidl.IAskTokenByAppCode
        public UserEntity reqSwitchAccount(String str, String str2) {
            return null;
        }

        @Override // com.nearme.aidl.IAskTokenByAppCode
        public UserEntity reqToken(String str, String str2) {
            return null;
        }

        @Override // com.nearme.aidl.IAskTokenByAppCode
        public void registerCallback(ICallBack iCallBack) {
        }

        @Override // com.nearme.aidl.IAskTokenByAppCode
        public void unregisterCallback(ICallBack iCallBack) {
        }
    }
}
