package com.oplus.aiunit.toolkits;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes7.dex */
public interface IAICallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.aiunit.toolkits.IAICallback";

    /* loaded from: classes7.dex */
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

    void onCall(Bundle bundle);

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements IAICallback {
        static final int TRANSACTION_onCall = 1;

        /* loaded from: classes7.dex */
        public static class Proxy implements IAICallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAICallback.DESCRIPTOR;
            }

            @Override // com.oplus.aiunit.toolkits.IAICallback
            public void onCall(Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAICallback.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, bundle, 0);
                    this.mRemote.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IAICallback.DESCRIPTOR);
        }

        public static IAICallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IAICallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IAICallback)) {
                return new Proxy(iBinder);
            }
            return (IAICallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IAICallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IAICallback.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                onCall((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes7.dex */
    public static class Default implements IAICallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.aiunit.toolkits.IAICallback
        public void onCall(Bundle bundle) {
        }
    }
}
