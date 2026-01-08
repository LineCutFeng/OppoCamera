package com.oplus.aiunit.core;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public interface IUnit extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.aiunit.core.IUnit";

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

    int attach(ConfigPackage configPackage);

    int detach(String str);

    String getName();

    void getRunningInfo(Bundle bundle);

    boolean isActive();

    int process(FramePackage framePackage);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements IUnit {
        static final int TRANSACTION_attach = 1;
        static final int TRANSACTION_detach = 2;
        static final int TRANSACTION_getName = 4;
        static final int TRANSACTION_getRunningInfo = 6;
        static final int TRANSACTION_isActive = 5;
        static final int TRANSACTION_process = 3;

        /* loaded from: classes6.dex */
        public static class Proxy implements IUnit {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.aiunit.core.IUnit
            public int attach(ConfigPackage configPackage) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IUnit.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, configPackage, 0);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiunit.core.IUnit
            public int detach(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IUnit.DESCRIPTOR);
                    obtain.writeString(str);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IUnit.DESCRIPTOR;
            }

            @Override // com.oplus.aiunit.core.IUnit
            public String getName() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IUnit.DESCRIPTOR);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiunit.core.IUnit
            public void getRunningInfo(Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IUnit.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, bundle, 0);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        bundle.readFromParcel(obtain2);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiunit.core.IUnit
            public boolean isActive() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IUnit.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(5, obtain, obtain2, 0);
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

            @Override // com.oplus.aiunit.core.IUnit
            public int process(FramePackage framePackage) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IUnit.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, framePackage, 0);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    int readInt = obtain2.readInt();
                    if (obtain2.readInt() != 0) {
                        framePackage.readFromParcel(obtain2);
                    }
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IUnit.DESCRIPTOR);
        }

        public static IUnit asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IUnit.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IUnit)) {
                return new Proxy(iBinder);
            }
            return (IUnit) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IUnit.DESCRIPTOR);
            }
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        int attach = attach((ConfigPackage) _Parcel.readTypedObject(parcel, ConfigPackage.CREATOR));
                        parcel2.writeNoException();
                        parcel2.writeInt(attach);
                        break;
                    case 2:
                        int detach = detach(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(detach);
                        break;
                    case 3:
                        FramePackage framePackage = (FramePackage) _Parcel.readTypedObject(parcel, FramePackage.CREATOR);
                        int process = process(framePackage);
                        parcel2.writeNoException();
                        parcel2.writeInt(process);
                        _Parcel.writeTypedObject(parcel2, framePackage, 1);
                        break;
                    case 4:
                        String name = getName();
                        parcel2.writeNoException();
                        parcel2.writeString(name);
                        break;
                    case 5:
                        boolean isActive = isActive();
                        parcel2.writeNoException();
                        parcel2.writeInt(isActive ? 1 : 0);
                        break;
                    case 6:
                        Bundle bundle = (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR);
                        getRunningInfo(bundle);
                        parcel2.writeNoException();
                        _Parcel.writeTypedObject(parcel2, bundle, 1);
                        break;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
                return true;
            }
            parcel2.writeString(IUnit.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes6.dex */
    public static class Default implements IUnit {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.aiunit.core.IUnit
        public int attach(ConfigPackage configPackage) {
            return 0;
        }

        @Override // com.oplus.aiunit.core.IUnit
        public int detach(String str) {
            return 0;
        }

        @Override // com.oplus.aiunit.core.IUnit
        public String getName() {
            return null;
        }

        @Override // com.oplus.aiunit.core.IUnit
        public boolean isActive() {
            return false;
        }

        @Override // com.oplus.aiunit.core.IUnit
        public int process(FramePackage framePackage) {
            return 0;
        }

        @Override // com.oplus.aiunit.core.IUnit
        public void getRunningInfo(Bundle bundle) {
        }
    }
}
