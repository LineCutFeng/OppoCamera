package com.nearme.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.nearme.aidl.ICallBack;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;

/* loaded from: classes6.dex */
public interface IAskToken extends IInterface {
    void registerCallback(ICallBack iCallBack);

    UserEntity reqCheckPwd(String str);

    UserEntity reqReSignin(String str);

    UserEntity reqToken(String str);

    void unregisterCallback(ICallBack iCallBack);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements IAskToken {
        private static final String DESCRIPTOR = UCCommonXor8Provider.getNormalStrByDecryptXOR8("kge&fmizem&iald&AI{c\\gcmf");
        static final int TRANSACTION_registerCallback = 1;
        static final int TRANSACTION_reqCheckPwd = 5;
        static final int TRANSACTION_reqReSignin = 4;
        static final int TRANSACTION_reqToken = 3;
        static final int TRANSACTION_unregisterCallback = 2;

        /* loaded from: classes6.dex */
        public static class Proxy implements IAskToken {
            public static IAskToken sDefaultImpl;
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

            @Override // com.nearme.aidl.IAskToken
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

            @Override // com.nearme.aidl.IAskToken
            public UserEntity reqCheckPwd(String str) {
                UserEntity userEntity;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (!this.mRemote.transact(5, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().reqCheckPwd(str);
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

            @Override // com.nearme.aidl.IAskToken
            public UserEntity reqReSignin(String str) {
                UserEntity userEntity;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (!this.mRemote.transact(4, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().reqReSignin(str);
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

            @Override // com.nearme.aidl.IAskToken
            public UserEntity reqToken(String str) {
                UserEntity userEntity;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    if (!this.mRemote.transact(3, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().reqToken(str);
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

            @Override // com.nearme.aidl.IAskToken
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

        public static IAskToken asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IAskToken)) {
                return new Proxy(iBinder);
            }
            return (IAskToken) queryLocalInterface;
        }

        public static IAskToken getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IAskToken iAskToken) {
            if (Proxy.sDefaultImpl != null || iAskToken == null) {
                return false;
            }
            Proxy.sDefaultImpl = iAskToken;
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
                UserEntity reqToken = reqToken(parcel.readString());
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
                UserEntity reqReSignin = reqReSignin(parcel.readString());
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
                UserEntity reqCheckPwd = reqCheckPwd(parcel.readString());
                parcel2.writeNoException();
                if (reqCheckPwd != null) {
                    parcel2.writeInt(1);
                    reqCheckPwd.writeToParcel(parcel2, 1);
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
    public static class Default implements IAskToken {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.nearme.aidl.IAskToken
        public UserEntity reqCheckPwd(String str) {
            return null;
        }

        @Override // com.nearme.aidl.IAskToken
        public UserEntity reqReSignin(String str) {
            return null;
        }

        @Override // com.nearme.aidl.IAskToken
        public UserEntity reqToken(String str) {
            return null;
        }

        @Override // com.nearme.aidl.IAskToken
        public void registerCallback(ICallBack iCallBack) {
        }

        @Override // com.nearme.aidl.IAskToken
        public void unregisterCallback(ICallBack iCallBack) {
        }
    }
}
