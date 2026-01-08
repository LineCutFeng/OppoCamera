package com.oplus.cast.service.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.KeyEvent;
import android.view.Surface;
import com.oplus.cast.service.sdk.IHeySinkListener;

/* loaded from: classes7.dex */
public interface IHeySink extends IInterface {

    /* loaded from: classes7.dex */
    public static class Default implements IHeySink {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.cast.service.sdk.IHeySink
        public int createClient(IHeySinkListener iHeySinkListener) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeySink
        public int destroySinkClient(int i) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeySink
        public int getState(int i) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeySink
        public int pause(int i) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeySink
        public int resume(int i) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeySink
        public int sendKeyEvent(int i, KeyEvent keyEvent, int i2) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeySink
        public int sendScrollEvent(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeySink
        public int sendTouchEvent(int i, int i2, int i3, int i4, int i5, int[] iArr, int[] iArr2, int[] iArr3, int i6) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeySink
        public int setDisplay(int i, int i2, int i3) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeySink
        public int setSurface(int i, Surface surface) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeySink
        public int startClient(int i, String str, int i2, int i3, int i4, int i5) {
            return 0;
        }

        @Override // com.oplus.cast.service.sdk.IHeySink
        public int stopClient(int i) {
            return 0;
        }
    }

    int createClient(IHeySinkListener iHeySinkListener);

    int destroySinkClient(int i);

    int getState(int i);

    int pause(int i);

    int resume(int i);

    int sendKeyEvent(int i, KeyEvent keyEvent, int i2);

    int sendScrollEvent(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8);

    int sendTouchEvent(int i, int i2, int i3, int i4, int i5, int[] iArr, int[] iArr2, int[] iArr3, int i6);

    int setDisplay(int i, int i2, int i3);

    int setSurface(int i, Surface surface);

    int startClient(int i, String str, int i2, int i3, int i4, int i5);

    int stopClient(int i);

    /* loaded from: classes7.dex */
    public static abstract class Stub extends Binder implements IHeySink {
        private static final String DESCRIPTOR = "com.oplus.cast.service.sdk.IHeySink";
        static final int TRANSACTION_createClient = 1;
        static final int TRANSACTION_destroySinkClient = 4;
        static final int TRANSACTION_getState = 9;
        static final int TRANSACTION_pause = 11;
        static final int TRANSACTION_resume = 12;
        static final int TRANSACTION_sendKeyEvent = 6;
        static final int TRANSACTION_sendScrollEvent = 8;
        static final int TRANSACTION_sendTouchEvent = 7;
        static final int TRANSACTION_setDisplay = 10;
        static final int TRANSACTION_setSurface = 5;
        static final int TRANSACTION_startClient = 2;
        static final int TRANSACTION_stopClient = 3;

        /* loaded from: classes7.dex */
        public static class Proxy implements IHeySink {
            public static IHeySink sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.cast.service.sdk.IHeySink
            public int createClient(IHeySinkListener iHeySinkListener) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iHeySinkListener != null) {
                        iBinder = iHeySinkListener.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (!this.mRemote.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().createClient(iHeySinkListener);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeySink
            public int destroySinkClient(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(4, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().destroySinkClient(i);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.oplus.cast.service.sdk.IHeySink
            public int getState(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(9, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getState(i);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeySink
            public int pause(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(11, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().pause(i);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeySink
            public int resume(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(12, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().resume(i);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeySink
            public int sendKeyEvent(int i, KeyEvent keyEvent, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (keyEvent != null) {
                        obtain.writeInt(1);
                        keyEvent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(i2);
                    if (!this.mRemote.transact(6, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().sendKeyEvent(i, keyEvent, i2);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeySink
            public int sendScrollEvent(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeInt(i4);
                    obtain.writeInt(i5);
                    obtain.writeInt(i6);
                    obtain.writeInt(i7);
                    obtain.writeInt(i8);
                    if (!this.mRemote.transact(8, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().sendScrollEvent(i, i2, i3, i4, i5, i6, i7, i8);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeySink
            public int sendTouchEvent(int i, int i2, int i3, int i4, int i5, int[] iArr, int[] iArr2, int[] iArr3, int i6) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeInt(i4);
                    obtain.writeInt(i5);
                    obtain.writeIntArray(iArr);
                    obtain.writeIntArray(iArr2);
                    obtain.writeIntArray(iArr3);
                    obtain.writeInt(i6);
                    if (!this.mRemote.transact(7, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().sendTouchEvent(i, i2, i3, i4, i5, iArr, iArr2, iArr3, i6);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeySink
            public int setDisplay(int i, int i2, int i3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    if (!this.mRemote.transact(10, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setDisplay(i, i2, i3);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeySink
            public int setSurface(int i, Surface surface) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (surface != null) {
                        obtain.writeInt(1);
                        surface.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(5, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setSurface(i, surface);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeySink
            public int startClient(int i, String str, int i2, int i3, int i4, int i5) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeInt(i4);
                    obtain.writeInt(i5);
                    if (!this.mRemote.transact(2, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().startClient(i, str, i2, i3, i4, i5);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.cast.service.sdk.IHeySink
            public int stopClient(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(3, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().stopClient(i);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IHeySink asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IHeySink)) {
                return new Proxy(iBinder);
            }
            return (IHeySink) queryLocalInterface;
        }

        public static IHeySink getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IHeySink iHeySink) {
            if (Proxy.sDefaultImpl != null || iHeySink == null) {
                return false;
            }
            Proxy.sDefaultImpl = iHeySink;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1598968902) {
                Surface surface = null;
                KeyEvent keyEvent = null;
                switch (i) {
                    case 1:
                        parcel.enforceInterface(DESCRIPTOR);
                        int createClient = createClient(IHeySinkListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        parcel2.writeInt(createClient);
                        return true;
                    case 2:
                        parcel.enforceInterface(DESCRIPTOR);
                        int startClient = startClient(parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(startClient);
                        return true;
                    case 3:
                        parcel.enforceInterface(DESCRIPTOR);
                        int stopClient = stopClient(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(stopClient);
                        return true;
                    case 4:
                        parcel.enforceInterface(DESCRIPTOR);
                        int destroySinkClient = destroySinkClient(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(destroySinkClient);
                        return true;
                    case 5:
                        parcel.enforceInterface(DESCRIPTOR);
                        int readInt = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            surface = (Surface) Surface.CREATOR.createFromParcel(parcel);
                        }
                        int surface2 = setSurface(readInt, surface);
                        parcel2.writeNoException();
                        parcel2.writeInt(surface2);
                        return true;
                    case 6:
                        parcel.enforceInterface(DESCRIPTOR);
                        int readInt2 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            keyEvent = (KeyEvent) KeyEvent.CREATOR.createFromParcel(parcel);
                        }
                        int sendKeyEvent = sendKeyEvent(readInt2, keyEvent, parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(sendKeyEvent);
                        return true;
                    case 7:
                        parcel.enforceInterface(DESCRIPTOR);
                        int sendTouchEvent = sendTouchEvent(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.createIntArray(), parcel.createIntArray(), parcel.createIntArray(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(sendTouchEvent);
                        return true;
                    case 8:
                        parcel.enforceInterface(DESCRIPTOR);
                        int sendScrollEvent = sendScrollEvent(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(sendScrollEvent);
                        return true;
                    case 9:
                        parcel.enforceInterface(DESCRIPTOR);
                        int state = getState(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(state);
                        return true;
                    case 10:
                        parcel.enforceInterface(DESCRIPTOR);
                        int display = setDisplay(parcel.readInt(), parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(display);
                        return true;
                    case 11:
                        parcel.enforceInterface(DESCRIPTOR);
                        int pause = pause(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(pause);
                        return true;
                    case 12:
                        parcel.enforceInterface(DESCRIPTOR);
                        int resume = resume(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(resume);
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            } else {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
