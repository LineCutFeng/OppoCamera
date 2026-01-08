package com.oplus.travelengine;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.travelengine.common.entity.ImNaviMessageDetails;

/* loaded from: classes4.dex */
public interface IImNaviMessageListener extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.travelengine.IImNaviMessageListener";

    void onImNaviMessage(int i, ImNaviMessageDetails imNaviMessageDetails);

    /* loaded from: classes4.dex */
    public static abstract class Stub extends Binder implements IImNaviMessageListener {
        static final int TRANSACTION_onImNaviMessage = 1;

        /* loaded from: classes4.dex */
        public static class Proxy implements IImNaviMessageListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IImNaviMessageListener.DESCRIPTOR;
            }

            @Override // com.oplus.travelengine.IImNaviMessageListener
            public void onImNaviMessage(int i, ImNaviMessageDetails imNaviMessageDetails) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IImNaviMessageListener.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (imNaviMessageDetails != null) {
                        obtain.writeInt(1);
                        imNaviMessageDetails.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IImNaviMessageListener.DESCRIPTOR);
        }

        public static IImNaviMessageListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IImNaviMessageListener.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IImNaviMessageListener)) {
                return new Proxy(iBinder);
            }
            return (IImNaviMessageListener) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            ImNaviMessageDetails imNaviMessageDetails;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IImNaviMessageListener.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IImNaviMessageListener.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                int readInt = parcel.readInt();
                Parcelable.Creator<ImNaviMessageDetails> creator = ImNaviMessageDetails.CREATOR;
                if (parcel.readInt() != 0) {
                    imNaviMessageDetails = creator.createFromParcel(parcel);
                } else {
                    imNaviMessageDetails = null;
                }
                onImNaviMessage(readInt, imNaviMessageDetails);
                parcel2.writeNoException();
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public static class Default implements IImNaviMessageListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.travelengine.IImNaviMessageListener
        public void onImNaviMessage(int i, ImNaviMessageDetails imNaviMessageDetails) {
        }
    }
}
