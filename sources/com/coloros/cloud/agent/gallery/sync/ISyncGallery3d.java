package com.coloros.cloud.agent.gallery.sync;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes5.dex */
public interface ISyncGallery3d extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.cloud.agent.gallery.sync.ISyncGallery3d";

    /* loaded from: classes5.dex */
    public static class Default implements ISyncGallery3d {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.cloud.agent.gallery.sync.ISyncGallery3d
        public List<String> deleteRecycled(List<String> list, String str) {
            return null;
        }

        @Override // com.coloros.cloud.agent.gallery.sync.ISyncGallery3d
        public List<String> recycle(List<String> list, String str) {
            return null;
        }

        @Override // com.coloros.cloud.agent.gallery.sync.ISyncGallery3d
        public List<String> restore(List<String> list, String str) {
            return null;
        }
    }

    List<String> deleteRecycled(List<String> list, String str);

    List<String> recycle(List<String> list, String str);

    List<String> restore(List<String> list, String str);

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements ISyncGallery3d {
        static final int TRANSACTION_deleteRecycled = 3;
        static final int TRANSACTION_recycle = 1;
        static final int TRANSACTION_restore = 2;

        /* loaded from: classes5.dex */
        public static class Proxy implements ISyncGallery3d {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.coloros.cloud.agent.gallery.sync.ISyncGallery3d
            public List<String> deleteRecycled(List<String> list, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISyncGallery3d.DESCRIPTOR);
                    obtain.writeStringList(list);
                    obtain.writeString(str);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createStringArrayList();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ISyncGallery3d.DESCRIPTOR;
            }

            @Override // com.coloros.cloud.agent.gallery.sync.ISyncGallery3d
            public List<String> recycle(List<String> list, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISyncGallery3d.DESCRIPTOR);
                    obtain.writeStringList(list);
                    obtain.writeString(str);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createStringArrayList();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.coloros.cloud.agent.gallery.sync.ISyncGallery3d
            public List<String> restore(List<String> list, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ISyncGallery3d.DESCRIPTOR);
                    obtain.writeStringList(list);
                    obtain.writeString(str);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createStringArrayList();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISyncGallery3d.DESCRIPTOR);
        }

        public static ISyncGallery3d asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ISyncGallery3d.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof ISyncGallery3d)) {
                return new Proxy(iBinder);
            }
            return (ISyncGallery3d) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISyncGallery3d.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ISyncGallery3d.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                List<String> recycle = recycle(parcel.createStringArrayList(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStringList(recycle);
            } else if (i == 2) {
                List<String> restore = restore(parcel.createStringArrayList(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStringList(restore);
            } else if (i != 3) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                List<String> deleteRecycled = deleteRecycled(parcel.createStringArrayList(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStringList(deleteRecycled);
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
