package com.oplus.aiunit.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.core.IUnit;
import java.util.List;

/* loaded from: classes6.dex */
public interface IService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.aiunit.core.IService";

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

    int access(ParamPackage paramPackage);

    int acquire(ParamPackage paramPackage);

    int attach(ConfigPackage configPackage);

    int authorize(ParamPackage paramPackage);

    int detach(String str);

    IUnit drive(ParamPackage paramPackage);

    void infer(FramePackage framePackage);

    void init(List<String> list);

    boolean isActive(ParamPackage paramPackage);

    void onSystemNotify(int i, int i2, String str, byte[] bArr);

    void prepare(ParamPackage paramPackage);

    int process(FramePackage framePackage);

    void release(ParamPackage paramPackage);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements IService {
        static final int TRANSACTION_access = 3;
        static final int TRANSACTION_acquire = 10;
        static final int TRANSACTION_attach = 11;
        static final int TRANSACTION_authorize = 2;
        static final int TRANSACTION_detach = 12;
        static final int TRANSACTION_drive = 5;
        static final int TRANSACTION_infer = 8;
        static final int TRANSACTION_init = 4;
        static final int TRANSACTION_isActive = 6;
        static final int TRANSACTION_onSystemNotify = 1;
        static final int TRANSACTION_prepare = 7;
        static final int TRANSACTION_process = 13;
        static final int TRANSACTION_release = 9;

        /* loaded from: classes6.dex */
        public static class Proxy implements IService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.oplus.aiunit.core.IService
            public int access(ParamPackage paramPackage) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IService.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, paramPackage, 0);
                    this.mRemote.transact(3, obtain, obtain2, 0);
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

            @Override // com.oplus.aiunit.core.IService
            public int acquire(ParamPackage paramPackage) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IService.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, paramPackage, 0);
                    this.mRemote.transact(10, obtain, obtain2, 0);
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

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.aiunit.core.IService
            public int attach(ConfigPackage configPackage) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IService.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, configPackage, 0);
                    this.mRemote.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiunit.core.IService
            public int authorize(ParamPackage paramPackage) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IService.DESCRIPTOR);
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

            @Override // com.oplus.aiunit.core.IService
            public int detach(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IService.DESCRIPTOR);
                    obtain.writeString(str);
                    this.mRemote.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiunit.core.IService
            public IUnit drive(ParamPackage paramPackage) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IService.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, paramPackage, 0);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    IUnit asInterface = IUnit.Stub.asInterface(obtain2.readStrongBinder());
                    if (obtain2.readInt() != 0) {
                        paramPackage.readFromParcel(obtain2);
                    }
                    return asInterface;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IService.DESCRIPTOR;
            }

            @Override // com.oplus.aiunit.core.IService
            public void infer(FramePackage framePackage) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IService.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, framePackage, 0);
                    this.mRemote.transact(8, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiunit.core.IService
            public void init(List<String> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IService.DESCRIPTOR);
                    obtain.writeStringList(list);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiunit.core.IService
            public boolean isActive(ParamPackage paramPackage) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IService.DESCRIPTOR);
                    boolean z = false;
                    _Parcel.writeTypedObject(obtain, paramPackage, 0);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    if (obtain2.readInt() != 0) {
                        paramPackage.readFromParcel(obtain2);
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiunit.core.IService
            public void onSystemNotify(int i, int i2, String str, byte[] bArr) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeString(str);
                    obtain.writeByteArray(bArr);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiunit.core.IService
            public void prepare(ParamPackage paramPackage) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IService.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, paramPackage, 0);
                    this.mRemote.transact(7, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiunit.core.IService
            public int process(FramePackage framePackage) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IService.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, framePackage, 0);
                    this.mRemote.transact(13, obtain, obtain2, 0);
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

            @Override // com.oplus.aiunit.core.IService
            public void release(ParamPackage paramPackage) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IService.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, paramPackage, 0);
                    this.mRemote.transact(9, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IService.DESCRIPTOR);
        }

        public static IService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IService.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IService)) {
                return new Proxy(iBinder);
            }
            return (IService) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IService.DESCRIPTOR);
            }
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        onSystemNotify(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.createByteArray());
                        parcel2.writeNoException();
                        break;
                    case 2:
                        ParamPackage paramPackage = (ParamPackage) _Parcel.readTypedObject(parcel, ParamPackage.CREATOR);
                        int authorize = authorize(paramPackage);
                        parcel2.writeNoException();
                        parcel2.writeInt(authorize);
                        _Parcel.writeTypedObject(parcel2, paramPackage, 1);
                        break;
                    case 3:
                        ParamPackage paramPackage2 = (ParamPackage) _Parcel.readTypedObject(parcel, ParamPackage.CREATOR);
                        int access = access(paramPackage2);
                        parcel2.writeNoException();
                        parcel2.writeInt(access);
                        _Parcel.writeTypedObject(parcel2, paramPackage2, 1);
                        break;
                    case 4:
                        init(parcel.createStringArrayList());
                        parcel2.writeNoException();
                        break;
                    case 5:
                        ParamPackage paramPackage3 = (ParamPackage) _Parcel.readTypedObject(parcel, ParamPackage.CREATOR);
                        IUnit drive = drive(paramPackage3);
                        parcel2.writeNoException();
                        parcel2.writeStrongInterface(drive);
                        _Parcel.writeTypedObject(parcel2, paramPackage3, 1);
                        break;
                    case 6:
                        ParamPackage paramPackage4 = (ParamPackage) _Parcel.readTypedObject(parcel, ParamPackage.CREATOR);
                        boolean isActive = isActive(paramPackage4);
                        parcel2.writeNoException();
                        parcel2.writeInt(isActive ? 1 : 0);
                        _Parcel.writeTypedObject(parcel2, paramPackage4, 1);
                        break;
                    case 7:
                        prepare((ParamPackage) _Parcel.readTypedObject(parcel, ParamPackage.CREATOR));
                        break;
                    case 8:
                        infer((FramePackage) _Parcel.readTypedObject(parcel, FramePackage.CREATOR));
                        break;
                    case 9:
                        release((ParamPackage) _Parcel.readTypedObject(parcel, ParamPackage.CREATOR));
                        break;
                    case 10:
                        ParamPackage paramPackage5 = (ParamPackage) _Parcel.readTypedObject(parcel, ParamPackage.CREATOR);
                        int acquire = acquire(paramPackage5);
                        parcel2.writeNoException();
                        parcel2.writeInt(acquire);
                        _Parcel.writeTypedObject(parcel2, paramPackage5, 1);
                        break;
                    case 11:
                        int attach = attach((ConfigPackage) _Parcel.readTypedObject(parcel, ConfigPackage.CREATOR));
                        parcel2.writeNoException();
                        parcel2.writeInt(attach);
                        break;
                    case 12:
                        int detach = detach(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(detach);
                        break;
                    case 13:
                        FramePackage framePackage = (FramePackage) _Parcel.readTypedObject(parcel, FramePackage.CREATOR);
                        int process = process(framePackage);
                        parcel2.writeNoException();
                        parcel2.writeInt(process);
                        _Parcel.writeTypedObject(parcel2, framePackage, 1);
                        break;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
                return true;
            }
            parcel2.writeString(IService.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes6.dex */
    public static class Default implements IService {
        @Override // com.oplus.aiunit.core.IService
        public int access(ParamPackage paramPackage) {
            return 0;
        }

        @Override // com.oplus.aiunit.core.IService
        public int acquire(ParamPackage paramPackage) {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.aiunit.core.IService
        public int attach(ConfigPackage configPackage) {
            return 0;
        }

        @Override // com.oplus.aiunit.core.IService
        public int authorize(ParamPackage paramPackage) {
            return 0;
        }

        @Override // com.oplus.aiunit.core.IService
        public int detach(String str) {
            return 0;
        }

        @Override // com.oplus.aiunit.core.IService
        public IUnit drive(ParamPackage paramPackage) {
            return null;
        }

        @Override // com.oplus.aiunit.core.IService
        public boolean isActive(ParamPackage paramPackage) {
            return false;
        }

        @Override // com.oplus.aiunit.core.IService
        public int process(FramePackage framePackage) {
            return 0;
        }

        @Override // com.oplus.aiunit.core.IService
        public void infer(FramePackage framePackage) {
        }

        @Override // com.oplus.aiunit.core.IService
        public void init(List<String> list) {
        }

        @Override // com.oplus.aiunit.core.IService
        public void prepare(ParamPackage paramPackage) {
        }

        @Override // com.oplus.aiunit.core.IService
        public void release(ParamPackage paramPackage) {
        }

        @Override // com.oplus.aiunit.core.IService
        public void onSystemNotify(int i, int i2, String str, byte[] bArr) {
        }
    }
}
