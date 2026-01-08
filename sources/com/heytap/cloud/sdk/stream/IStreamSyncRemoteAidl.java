package com.heytap.cloud.sdk.stream;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public interface IStreamSyncRemoteAidl extends IInterface {

    /* loaded from: classes6.dex */
    public static class Default implements IStreamSyncRemoteAidl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.cloud.sdk.stream.IStreamSyncRemoteAidl
        public boolean execute(String str, int i, Map map) {
            return false;
        }

        @Override // com.heytap.cloud.sdk.stream.IStreamSyncRemoteAidl
        public boolean execute2(String str, int i, Map map, boolean z) {
            return false;
        }

        @Override // com.heytap.cloud.sdk.stream.IStreamSyncRemoteAidl
        public boolean execute3(String str, int i, Map map, Map map2) {
            return false;
        }

        @Override // com.heytap.cloud.sdk.stream.IStreamSyncRemoteAidl
        public Bundle execute4(String str, int i, Map map) {
            return null;
        }
    }

    boolean execute(String str, int i, Map map);

    boolean execute2(String str, int i, Map map, boolean z);

    boolean execute3(String str, int i, Map map, Map map2);

    Bundle execute4(String str, int i, Map map);

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements IStreamSyncRemoteAidl {
        private static final String DESCRIPTOR = "com.heytap.cloud.sdk.stream.IStreamSyncRemoteAidl";
        static final int TRANSACTION_execute = 1;
        static final int TRANSACTION_execute2 = 2;
        static final int TRANSACTION_execute3 = 3;
        static final int TRANSACTION_execute4 = 4;

        /* loaded from: classes6.dex */
        public static class Proxy implements IStreamSyncRemoteAidl {
            public static IStreamSyncRemoteAidl sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.heytap.cloud.sdk.stream.IStreamSyncRemoteAidl
            public boolean execute(String str, int i, Map map) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeMap(map);
                    boolean z = false;
                    if (!this.mRemote.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().execute(str, i, map);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloud.sdk.stream.IStreamSyncRemoteAidl
            public boolean execute2(String str, int i, Map map, boolean z) {
                int i2;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeMap(map);
                    boolean z2 = true;
                    if (z) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    obtain.writeInt(i2);
                    if (!this.mRemote.transact(2, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().execute2(str, i, map, z);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() == 0) {
                        z2 = false;
                    }
                    return z2;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloud.sdk.stream.IStreamSyncRemoteAidl
            public boolean execute3(String str, int i, Map map, Map map2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeMap(map);
                    obtain.writeMap(map2);
                    boolean z = false;
                    if (!this.mRemote.transact(3, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().execute3(str, i, map, map2);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    obtain2.readHashMap(getClass().getClassLoader());
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.heytap.cloud.sdk.stream.IStreamSyncRemoteAidl
            public Bundle execute4(String str, int i, Map map) {
                Bundle bundle;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeMap(map);
                    if (!this.mRemote.transact(4, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().execute4(str, i, map);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(obtain2);
                    } else {
                        bundle = null;
                    }
                    return bundle;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IStreamSyncRemoteAidl asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IStreamSyncRemoteAidl)) {
                return new Proxy(iBinder);
            }
            return (IStreamSyncRemoteAidl) queryLocalInterface;
        }

        public static IStreamSyncRemoteAidl getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IStreamSyncRemoteAidl iStreamSyncRemoteAidl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iStreamSyncRemoteAidl == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iStreamSyncRemoteAidl;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                boolean z = false;
                if (i == 2) {
                    parcel.enforceInterface(DESCRIPTOR);
                    String readString = parcel.readString();
                    int readInt = parcel.readInt();
                    HashMap readHashMap = parcel.readHashMap(getClass().getClassLoader());
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    boolean execute2 = execute2(readString, readInt, readHashMap, z);
                    parcel2.writeNoException();
                    parcel2.writeInt(execute2 ? 1 : 0);
                    return true;
                } else if (i == 3) {
                    parcel.enforceInterface(DESCRIPTOR);
                    String readString2 = parcel.readString();
                    int readInt2 = parcel.readInt();
                    ClassLoader classLoader = getClass().getClassLoader();
                    HashMap readHashMap2 = parcel.readHashMap(classLoader);
                    HashMap readHashMap3 = parcel.readHashMap(classLoader);
                    boolean execute3 = execute3(readString2, readInt2, readHashMap2, readHashMap3);
                    parcel2.writeNoException();
                    parcel2.writeInt(execute3 ? 1 : 0);
                    parcel2.writeMap(readHashMap3);
                    return true;
                } else if (i == 4) {
                    parcel.enforceInterface(DESCRIPTOR);
                    Bundle execute4 = execute4(parcel.readString(), parcel.readInt(), parcel.readHashMap(getClass().getClassLoader()));
                    parcel2.writeNoException();
                    if (execute4 != null) {
                        parcel2.writeInt(1);
                        execute4.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                } else if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel2.writeString(DESCRIPTOR);
                    return true;
                }
            } else {
                parcel.enforceInterface(DESCRIPTOR);
                boolean execute = execute(parcel.readString(), parcel.readInt(), parcel.readHashMap(getClass().getClassLoader()));
                parcel2.writeNoException();
                parcel2.writeInt(execute ? 1 : 0);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
