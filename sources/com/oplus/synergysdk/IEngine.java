package com.oplus.synergysdk;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.synergysdk.IEngineStatusCallback;
import com.oplus.synergysdk.IRequestSessionCallback;

/* loaded from: classes9.dex */
public interface IEngine extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.synergysdk.IEngine";

    /* loaded from: classes9.dex */
    public static class Default implements IEngine {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.synergysdk.IEngine
        public boolean registerEngineStatusCallback(IEngineStatusCallback iEngineStatusCallback) {
            return false;
        }

        @Override // com.oplus.synergysdk.IEngine
        public boolean requestIManagerSession(int i, IRequestSessionCallback iRequestSessionCallback) {
            return false;
        }

        @Override // com.oplus.synergysdk.IEngine
        public boolean setBundle(Bundle bundle) {
            return false;
        }

        @Override // com.oplus.synergysdk.IEngine
        public boolean setIEngineSession(int i, IBinder iBinder) {
            return false;
        }
    }

    boolean registerEngineStatusCallback(IEngineStatusCallback iEngineStatusCallback);

    boolean requestIManagerSession(int i, IRequestSessionCallback iRequestSessionCallback);

    boolean setBundle(Bundle bundle);

    boolean setIEngineSession(int i, IBinder iBinder);

    /* loaded from: classes9.dex */
    public static abstract class Stub extends Binder implements IEngine {
        static final int TRANSACTION_registerEngineStatusCallback = 4;
        static final int TRANSACTION_requestIManagerSession = 2;
        static final int TRANSACTION_setBundle = 3;
        static final int TRANSACTION_setIEngineSession = 1;

        /* loaded from: classes9.dex */
        public static class Proxy implements IEngine {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IEngine.DESCRIPTOR;
            }

            @Override // com.oplus.synergysdk.IEngine
            public boolean registerEngineStatusCallback(IEngineStatusCallback iEngineStatusCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IEngine.DESCRIPTOR);
                    obtain.writeStrongInterface(iEngineStatusCallback);
                    boolean z = false;
                    this.mRemote.transact(4, obtain, obtain2, 0);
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

            @Override // com.oplus.synergysdk.IEngine
            public boolean requestIManagerSession(int i, IRequestSessionCallback iRequestSessionCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IEngine.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeStrongInterface(iRequestSessionCallback);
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

            @Override // com.oplus.synergysdk.IEngine
            public boolean setBundle(Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IEngine.DESCRIPTOR);
                    boolean z = true;
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(3, obtain, obtain2, 0);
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

            @Override // com.oplus.synergysdk.IEngine
            public boolean setIEngineSession(int i, IBinder iBinder) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IEngine.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeStrongBinder(iBinder);
                    boolean z = false;
                    this.mRemote.transact(1, obtain, obtain2, 0);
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
        }

        public Stub() {
            attachInterface(this, IEngine.DESCRIPTOR);
        }

        public static IEngine asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IEngine.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IEngine)) {
                return new Proxy(iBinder);
            }
            return (IEngine) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Object obj;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IEngine.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i == 1) {
                    boolean iEngineSession = setIEngineSession(parcel.readInt(), parcel.readStrongBinder());
                    parcel2.writeNoException();
                    parcel2.writeInt(iEngineSession ? 1 : 0);
                } else if (i == 2) {
                    boolean requestIManagerSession = requestIManagerSession(parcel.readInt(), IRequestSessionCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(requestIManagerSession ? 1 : 0);
                } else if (i == 3) {
                    Parcelable.Creator creator = Bundle.CREATOR;
                    if (parcel.readInt() != 0) {
                        obj = creator.createFromParcel(parcel);
                    } else {
                        obj = null;
                    }
                    boolean bundle = setBundle((Bundle) obj);
                    parcel2.writeNoException();
                    parcel2.writeInt(bundle ? 1 : 0);
                } else if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    boolean registerEngineStatusCallback = registerEngineStatusCallback(IEngineStatusCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(registerEngineStatusCallback ? 1 : 0);
                }
                return true;
            }
            parcel2.writeString(IEngine.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
