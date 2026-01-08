package com.oplus.aiwidgets.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiwidgets.sdk.data.AIWidgetInfo;
import com.oplus.aiwidgets.sdk.data.AIWidgetMessage;
import com.oplus.aiwidgets.sdk.data.AIWidgetResponse;
import java.util.List;

/* loaded from: classes7.dex */
public interface IAIWidgetResolverCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback";

    /* loaded from: classes7.dex */
    public static class a {
        public static void a(Parcel parcel, List list) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                b(parcel, (Parcelable) list.get(i));
            }
        }

        public static void b(Parcel parcel, Parcelable parcelable) {
            if (parcelable != null) {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, 0);
                return;
            }
            parcel.writeInt(0);
        }
    }

    @Override // com.oplus.aiunit.vision.cka
    void onAbort(long j, AIWidgetMessage aIWidgetMessage);

    @Override // com.oplus.aiunit.vision.cka
    void onComplete(long j, AIWidgetMessage aIWidgetMessage);

    @Override // com.oplus.aiunit.vision.cka
    void onError(int i);

    @Override // com.oplus.aiunit.vision.cka
    void onRefresh();

    @Override // com.oplus.aiunit.vision.cka
    void onResponse(long j, List<AIWidgetInfo> list, List<AIWidgetResponse> list2);

    /* loaded from: classes7.dex */
    public static class Default implements IAIWidgetResolverCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback, com.oplus.aiunit.vision.cka
        public void onRefresh() {
        }

        @Override // com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback, com.oplus.aiunit.vision.cka
        public void onError(int i) {
        }

        @Override // com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback, com.oplus.aiunit.vision.cka
        public void onAbort(long j, AIWidgetMessage aIWidgetMessage) {
        }

        @Override // com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback, com.oplus.aiunit.vision.cka
        public void onComplete(long j, AIWidgetMessage aIWidgetMessage) {
        }

        @Override // com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback, com.oplus.aiunit.vision.cka
        public void onResponse(long j, List<AIWidgetInfo> list, List<AIWidgetResponse> list2) {
        }
    }

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements IAIWidgetResolverCallback {
        static final int TRANSACTION_onAbort = 2;
        static final int TRANSACTION_onComplete = 3;
        static final int TRANSACTION_onError = 5;
        static final int TRANSACTION_onRefresh = 4;
        static final int TRANSACTION_onResponse = 1;

        /* loaded from: classes7.dex */
        public static class Proxy implements IAIWidgetResolverCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAIWidgetResolverCallback.DESCRIPTOR;
            }

            @Override // com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback, com.oplus.aiunit.vision.cka
            public void onAbort(long j, AIWidgetMessage aIWidgetMessage) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAIWidgetResolverCallback.DESCRIPTOR);
                    obtain.writeLong(j);
                    a.b(obtain, aIWidgetMessage);
                    this.mRemote.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback, com.oplus.aiunit.vision.cka
            public void onComplete(long j, AIWidgetMessage aIWidgetMessage) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAIWidgetResolverCallback.DESCRIPTOR);
                    obtain.writeLong(j);
                    a.b(obtain, aIWidgetMessage);
                    this.mRemote.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback, com.oplus.aiunit.vision.cka
            public void onError(int i) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAIWidgetResolverCallback.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(5, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback, com.oplus.aiunit.vision.cka
            public void onRefresh() {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAIWidgetResolverCallback.DESCRIPTOR);
                    this.mRemote.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback, com.oplus.aiunit.vision.cka
            public void onResponse(long j, List<AIWidgetInfo> list, List<AIWidgetResponse> list2) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAIWidgetResolverCallback.DESCRIPTOR);
                    obtain.writeLong(j);
                    a.a(obtain, list);
                    a.a(obtain, list2);
                    this.mRemote.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IAIWidgetResolverCallback.DESCRIPTOR);
        }

        public static IAIWidgetResolverCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IAIWidgetResolverCallback.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IAIWidgetResolverCallback)) {
                return new Proxy(iBinder);
            }
            return (IAIWidgetResolverCallback) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IAIWidgetResolverCallback.DESCRIPTOR);
            }
            if (i != 1598968902) {
                if (i != 1) {
                    AIWidgetMessage aIWidgetMessage = null;
                    if (i == 2) {
                        long readLong = parcel.readLong();
                        Parcelable.Creator<AIWidgetMessage> creator = AIWidgetMessage.CREATOR;
                        if (parcel.readInt() != 0) {
                            aIWidgetMessage = creator.createFromParcel(parcel);
                        }
                        onAbort(readLong, aIWidgetMessage);
                    } else if (i == 3) {
                        long readLong2 = parcel.readLong();
                        Parcelable.Creator<AIWidgetMessage> creator2 = AIWidgetMessage.CREATOR;
                        if (parcel.readInt() != 0) {
                            aIWidgetMessage = creator2.createFromParcel(parcel);
                        }
                        onComplete(readLong2, aIWidgetMessage);
                    } else if (i == 4) {
                        onRefresh();
                    } else if (i != 5) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    } else {
                        onError(parcel.readInt());
                    }
                } else {
                    onResponse(parcel.readLong(), parcel.createTypedArrayList(AIWidgetInfo.CREATOR), parcel.createTypedArrayList(AIWidgetResponse.CREATOR));
                }
                return true;
            }
            parcel2.writeString(IAIWidgetResolverCallback.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
