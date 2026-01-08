package com.oplus.travelengine;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.travelengine.common.entity.IntelligenceAbilityConfig;

/* loaded from: classes4.dex */
public interface IConfigUpdateCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.travelengine.IConfigUpdateCallback";

    void onUpdate(IntelligenceAbilityConfig intelligenceAbilityConfig);

    /* loaded from: classes4.dex */
    public static abstract class Stub extends Binder implements IConfigUpdateCallback {
        static final int TRANSACTION_onUpdate = 1;

        /* loaded from: classes4.dex */
        public static class Proxy implements IConfigUpdateCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IConfigUpdateCallback.DESCRIPTOR;
            }

            @Override // com.oplus.travelengine.IConfigUpdateCallback
            public void onUpdate(IntelligenceAbilityConfig intelligenceAbilityConfig) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IConfigUpdateCallback.DESCRIPTOR);
                    if (intelligenceAbilityConfig != null) {
                        obtain.writeInt(1);
                        intelligenceAbilityConfig.writeToParcel(obtain, 0);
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
            attachInterface(this, IConfigUpdateCallback.DESCRIPTOR);
        }

        public static IConfigUpdateCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IConfigUpdateCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IConfigUpdateCallback)) {
                return new Proxy(iBinder);
            }
            return (IConfigUpdateCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            IntelligenceAbilityConfig intelligenceAbilityConfig;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IConfigUpdateCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IConfigUpdateCallback.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                Parcelable.Creator<IntelligenceAbilityConfig> creator = IntelligenceAbilityConfig.CREATOR;
                if (parcel.readInt() != 0) {
                    intelligenceAbilityConfig = creator.createFromParcel(parcel);
                } else {
                    intelligenceAbilityConfig = null;
                }
                onUpdate(intelligenceAbilityConfig);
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
    public static class Default implements IConfigUpdateCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.travelengine.IConfigUpdateCallback
        public void onUpdate(IntelligenceAbilityConfig intelligenceAbilityConfig) {
        }
    }
}
