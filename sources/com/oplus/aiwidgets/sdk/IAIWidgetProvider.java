package com.oplus.aiwidgets.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback;
import com.oplus.aiwidgets.sdk.data.AIWidgetRequest;

/* loaded from: classes7.dex */
public interface IAIWidgetProvider extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.aiwidgets.sdk.IAIWidgetProvider";

    void cancel(long j);

    void queryWidgets(long j, AIWidgetRequest aIWidgetRequest);

    long setup(IAIWidgetResolverCallback iAIWidgetResolverCallback);

    void teardown(long j);

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements IAIWidgetProvider {
        static final int TRANSACTION_cancel = 3;
        static final int TRANSACTION_queryWidgets = 2;
        static final int TRANSACTION_setup = 1;
        static final int TRANSACTION_teardown = 4;

        /* loaded from: classes7.dex */
        public static class Proxy implements IAIWidgetProvider {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.aiwidgets.sdk.IAIWidgetProvider
            public void cancel(long j) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAIWidgetProvider.DESCRIPTOR);
                    obtain.writeLong(j);
                    this.mRemote.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IAIWidgetProvider.DESCRIPTOR;
            }

            @Override // com.oplus.aiwidgets.sdk.IAIWidgetProvider
            public void queryWidgets(long j, AIWidgetRequest aIWidgetRequest) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAIWidgetProvider.DESCRIPTOR);
                    obtain.writeLong(j);
                    if (aIWidgetRequest != null) {
                        obtain.writeInt(1);
                        aIWidgetRequest.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.mRemote.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiwidgets.sdk.IAIWidgetProvider
            public long setup(IAIWidgetResolverCallback iAIWidgetResolverCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAIWidgetProvider.DESCRIPTOR);
                    obtain.writeStrongInterface(iAIWidgetResolverCallback);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiwidgets.sdk.IAIWidgetProvider
            public void teardown(long j) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAIWidgetProvider.DESCRIPTOR);
                    obtain.writeLong(j);
                    this.mRemote.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IAIWidgetProvider.DESCRIPTOR);
        }

        public static IAIWidgetProvider asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IAIWidgetProvider.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IAIWidgetProvider)) {
                return new Proxy(iBinder);
            }
            return (IAIWidgetProvider) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Object obj;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IAIWidgetProvider.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i == 1) {
                    long upVar = setup(IAIWidgetResolverCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeLong(upVar);
                } else if (i == 2) {
                    long readLong = parcel.readLong();
                    AIWidgetRequest.a aVar = AIWidgetRequest.CREATOR;
                    if (parcel.readInt() != 0) {
                        obj = aVar.createFromParcel(parcel);
                    } else {
                        obj = null;
                    }
                    queryWidgets(readLong, (AIWidgetRequest) obj);
                } else if (i == 3) {
                    cancel(parcel.readLong());
                } else if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    teardown(parcel.readLong());
                }
                return true;
            }
            parcel2.writeString(IAIWidgetProvider.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes7.dex */
    public static class Default implements IAIWidgetProvider {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.aiwidgets.sdk.IAIWidgetProvider
        public long setup(IAIWidgetResolverCallback iAIWidgetResolverCallback) {
            return 0;
        }

        @Override // com.oplus.aiwidgets.sdk.IAIWidgetProvider
        public void cancel(long j) {
        }

        @Override // com.oplus.aiwidgets.sdk.IAIWidgetProvider
        public void teardown(long j) {
        }

        @Override // com.oplus.aiwidgets.sdk.IAIWidgetProvider
        public void queryWidgets(long j, AIWidgetRequest aIWidgetRequest) {
        }
    }
}
