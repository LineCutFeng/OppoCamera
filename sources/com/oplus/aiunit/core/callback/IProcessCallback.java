package com.oplus.aiunit.core.callback;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.core.ParamPackage;

/* loaded from: classes6.dex */
public interface IProcessCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.aiunit.core.callback.IProcessCallback";

    /* loaded from: classes6.dex */
    public static class Default implements IProcessCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.aiunit.core.callback.IProcessCallback
        public String name() {
            return null;
        }

        @Override // com.oplus.aiunit.core.callback.IProcessCallback
        public int onCallback(ParamPackage paramPackage) {
            return 0;
        }
    }

    /* loaded from: classes6.dex */
    public static class _Parcel {
        /* access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t != null) {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
                return;
            }
            parcel.writeInt(0);
        }
    }

    String name();

    int onCallback(ParamPackage paramPackage);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements IProcessCallback {
        static final int TRANSACTION_name = 1;
        static final int TRANSACTION_onCallback = 2;

        /* loaded from: classes6.dex */
        public static class Proxy implements IProcessCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IProcessCallback.DESCRIPTOR;
            }

            @Override // com.oplus.aiunit.core.callback.IProcessCallback
            public String name() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IProcessCallback.DESCRIPTOR);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiunit.core.callback.IProcessCallback
            public int onCallback(ParamPackage paramPackage) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IProcessCallback.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, paramPackage, 0);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    int readInt = obtain2.readInt();
                    if (obtain2.readInt() != 0) {
                        paramPackage.readFromParcel(obtain2);
                    }
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IProcessCallback.DESCRIPTOR);
        }

        public static IProcessCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IProcessCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IProcessCallback)) {
                return new Proxy(iBinder);
            }
            return (IProcessCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IProcessCallback.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i == 1) {
                    String name = name();
                    parcel2.writeNoException();
                    parcel2.writeString(name);
                } else if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    ParamPackage paramPackage = (ParamPackage) _Parcel.readTypedObject(parcel, ParamPackage.CREATOR);
                    int onCallback = onCallback(paramPackage);
                    parcel2.writeNoException();
                    parcel2.writeInt(onCallback);
                    _Parcel.writeTypedObject(parcel2, paramPackage, 1);
                }
                return true;
            }
            parcel2.writeString(IProcessCallback.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
