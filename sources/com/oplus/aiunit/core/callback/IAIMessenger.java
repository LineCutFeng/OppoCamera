package com.oplus.aiunit.core.callback;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.core.FramePackage;

/* loaded from: classes6.dex */
public interface IAIMessenger extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.aiunit.core.callback.IAIMessenger";

    /* loaded from: classes6.dex */
    public static class Default implements IAIMessenger {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.aiunit.core.callback.IAIMessenger
        public int send(FramePackage framePackage) {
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

    int send(FramePackage framePackage);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements IAIMessenger {
        static final int TRANSACTION_send = 1;

        /* loaded from: classes6.dex */
        public static class Proxy implements IAIMessenger {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAIMessenger.DESCRIPTOR;
            }

            @Override // com.oplus.aiunit.core.callback.IAIMessenger
            public int send(FramePackage framePackage) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAIMessenger.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, framePackage, 0);
                    this.mRemote.transact(1, obtain, obtain2, 0);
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
            attachInterface(this, IAIMessenger.DESCRIPTOR);
        }

        public static IAIMessenger asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IAIMessenger.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IAIMessenger)) {
                return new Proxy(iBinder);
            }
            return (IAIMessenger) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IAIMessenger.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IAIMessenger.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                FramePackage framePackage = (FramePackage) _Parcel.readTypedObject(parcel, FramePackage.CREATOR);
                int send = send(framePackage);
                parcel2.writeNoException();
                parcel2.writeInt(send);
                _Parcel.writeTypedObject(parcel2, framePackage, 1);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
