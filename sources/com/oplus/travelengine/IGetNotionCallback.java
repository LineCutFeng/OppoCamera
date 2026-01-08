package com.oplus.travelengine;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.travelengine.common.entity.Notion;

/* loaded from: classes4.dex */
public interface IGetNotionCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.travelengine.IGetNotionCallback";

    void onNotion(Notion notion, boolean z);

    /* loaded from: classes4.dex */
    public static abstract class Stub extends Binder implements IGetNotionCallback {
        static final int TRANSACTION_onNotion = 1;

        /* loaded from: classes4.dex */
        public static class Proxy implements IGetNotionCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IGetNotionCallback.DESCRIPTOR;
            }

            @Override // com.oplus.travelengine.IGetNotionCallback
            public void onNotion(Notion notion, boolean z) {
                int i;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IGetNotionCallback.DESCRIPTOR);
                    if (notion != null) {
                        obtain.writeInt(1);
                        notion.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    obtain.writeInt(i);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IGetNotionCallback.DESCRIPTOR);
        }

        public static IGetNotionCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IGetNotionCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IGetNotionCallback)) {
                return new Proxy(iBinder);
            }
            return (IGetNotionCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Notion notion;
            boolean z;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IGetNotionCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IGetNotionCallback.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                Parcelable.Creator<Notion> creator = Notion.CREATOR;
                if (parcel.readInt() != 0) {
                    notion = creator.createFromParcel(parcel);
                } else {
                    notion = null;
                }
                Notion notion2 = notion;
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                onNotion(notion2, z);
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
    public static class Default implements IGetNotionCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.travelengine.IGetNotionCallback
        public void onNotion(Notion notion, boolean z) {
        }
    }
}
