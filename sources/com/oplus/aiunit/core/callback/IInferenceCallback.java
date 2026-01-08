package com.oplus.aiunit.core.callback;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.core.FramePackage;

/* loaded from: classes6.dex */
public interface IInferenceCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.aiunit.core.callback.IInferenceCallback";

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

    void onInferenceCallback(FramePackage framePackage);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements IInferenceCallback {
        static final int TRANSACTION_onInferenceCallback = 1;

        /* loaded from: classes6.dex */
        public static class Proxy implements IInferenceCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IInferenceCallback.DESCRIPTOR;
            }

            @Override // com.oplus.aiunit.core.callback.IInferenceCallback
            public void onInferenceCallback(FramePackage framePackage) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IInferenceCallback.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, framePackage, 0);
                    this.mRemote.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IInferenceCallback.DESCRIPTOR);
        }

        public static IInferenceCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IInferenceCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IInferenceCallback)) {
                return new Proxy(iBinder);
            }
            return (IInferenceCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IInferenceCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IInferenceCallback.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                onInferenceCallback((FramePackage) _Parcel.readTypedObject(parcel, FramePackage.CREATOR));
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes6.dex */
    public static class Default implements IInferenceCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.aiunit.core.callback.IInferenceCallback
        public void onInferenceCallback(FramePackage framePackage) {
        }
    }
}
