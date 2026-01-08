package com.android.dlna.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes.dex */
public interface IDlnaService extends IInterface {
    public static final String DESCRIPTOR = "com.android.dlna.service.IDlnaService";

    int getCurrentPostion();

    int getDeviceID();

    List<String> getDlnaDeviceList();

    int getDlnaMode();

    boolean isDlnaAuto();

    void pause();

    boolean play(String str, int i, int i2);

    void seekTo(int i, int i2);

    boolean setDateSource(String str, int i, int i2, String[] strArr);

    void setDlnaMode(int i);

    void setVolume(int i);

    void start();

    void stop();

    /* loaded from: classes.dex */
    public static class Default implements IDlnaService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.dlna.service.IDlnaService
        public int getCurrentPostion() {
            return 0;
        }

        @Override // com.android.dlna.service.IDlnaService
        public int getDeviceID() {
            return 0;
        }

        @Override // com.android.dlna.service.IDlnaService
        public List<String> getDlnaDeviceList() {
            return null;
        }

        @Override // com.android.dlna.service.IDlnaService
        public int getDlnaMode() {
            return 0;
        }

        @Override // com.android.dlna.service.IDlnaService
        public boolean isDlnaAuto() {
            return false;
        }

        @Override // com.android.dlna.service.IDlnaService
        public boolean play(String str, int i, int i2) {
            return false;
        }

        @Override // com.android.dlna.service.IDlnaService
        public boolean setDateSource(String str, int i, int i2, String[] strArr) {
            return false;
        }

        @Override // com.android.dlna.service.IDlnaService
        public void pause() {
        }

        @Override // com.android.dlna.service.IDlnaService
        public void start() {
        }

        @Override // com.android.dlna.service.IDlnaService
        public void stop() {
        }

        @Override // com.android.dlna.service.IDlnaService
        public void setDlnaMode(int i) {
        }

        @Override // com.android.dlna.service.IDlnaService
        public void setVolume(int i) {
        }

        @Override // com.android.dlna.service.IDlnaService
        public void seekTo(int i, int i2) {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements IDlnaService {
        static final int TRANSACTION_getCurrentPostion = 8;
        static final int TRANSACTION_getDeviceID = 13;
        static final int TRANSACTION_getDlnaDeviceList = 7;
        static final int TRANSACTION_getDlnaMode = 11;
        static final int TRANSACTION_isDlnaAuto = 10;
        static final int TRANSACTION_pause = 2;
        static final int TRANSACTION_play = 5;
        static final int TRANSACTION_seekTo = 6;
        static final int TRANSACTION_setDateSource = 4;
        static final int TRANSACTION_setDlnaMode = 12;
        static final int TRANSACTION_setVolume = 9;
        static final int TRANSACTION_start = 3;
        static final int TRANSACTION_stop = 1;

        /* loaded from: classes.dex */
        public static class Proxy implements IDlnaService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.android.dlna.service.IDlnaService
            public int getCurrentPostion() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDlnaService.DESCRIPTOR);
                    this.mRemote.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.IDlnaService
            public int getDeviceID() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDlnaService.DESCRIPTOR);
                    this.mRemote.transact(13, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.IDlnaService
            public List<String> getDlnaDeviceList() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDlnaService.DESCRIPTOR);
                    this.mRemote.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createStringArrayList();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.IDlnaService
            public int getDlnaMode() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDlnaService.DESCRIPTOR);
                    this.mRemote.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IDlnaService.DESCRIPTOR;
            }

            @Override // com.android.dlna.service.IDlnaService
            public boolean isDlnaAuto() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDlnaService.DESCRIPTOR);
                    boolean z = false;
                    this.mRemote.transact(10, obtain, obtain2, 0);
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

            @Override // com.android.dlna.service.IDlnaService
            public void pause() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDlnaService.DESCRIPTOR);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.IDlnaService
            public boolean play(String str, int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDlnaService.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    boolean z = false;
                    this.mRemote.transact(5, obtain, obtain2, 0);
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

            @Override // com.android.dlna.service.IDlnaService
            public void seekTo(int i, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDlnaService.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.IDlnaService
            public boolean setDateSource(String str, int i, int i2, String[] strArr) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDlnaService.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeStringArray(strArr);
                    boolean z = false;
                    this.mRemote.transact(4, obtain, obtain2, 0);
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

            @Override // com.android.dlna.service.IDlnaService
            public void setDlnaMode(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDlnaService.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.IDlnaService
            public void setVolume(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDlnaService.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.IDlnaService
            public void start() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDlnaService.DESCRIPTOR);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.android.dlna.service.IDlnaService
            public void stop() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IDlnaService.DESCRIPTOR);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IDlnaService.DESCRIPTOR);
        }

        public static IDlnaService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IDlnaService.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IDlnaService)) {
                return new Proxy(iBinder);
            }
            return (IDlnaService) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IDlnaService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IDlnaService.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    stop();
                    parcel2.writeNoException();
                    break;
                case 2:
                    pause();
                    parcel2.writeNoException();
                    break;
                case 3:
                    start();
                    parcel2.writeNoException();
                    break;
                case 4:
                    boolean dateSource = setDateSource(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.createStringArray());
                    parcel2.writeNoException();
                    parcel2.writeInt(dateSource ? 1 : 0);
                    break;
                case 5:
                    boolean play = play(parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(play ? 1 : 0);
                    break;
                case 6:
                    seekTo(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    break;
                case 7:
                    List<String> dlnaDeviceList = getDlnaDeviceList();
                    parcel2.writeNoException();
                    parcel2.writeStringList(dlnaDeviceList);
                    break;
                case 8:
                    int currentPostion = getCurrentPostion();
                    parcel2.writeNoException();
                    parcel2.writeInt(currentPostion);
                    break;
                case 9:
                    setVolume(parcel.readInt());
                    parcel2.writeNoException();
                    break;
                case 10:
                    boolean isDlnaAuto = isDlnaAuto();
                    parcel2.writeNoException();
                    parcel2.writeInt(isDlnaAuto ? 1 : 0);
                    break;
                case 11:
                    int dlnaMode = getDlnaMode();
                    parcel2.writeNoException();
                    parcel2.writeInt(dlnaMode);
                    break;
                case 12:
                    setDlnaMode(parcel.readInt());
                    parcel2.writeNoException();
                    break;
                case 13:
                    int deviceID = getDeviceID();
                    parcel2.writeNoException();
                    parcel2.writeInt(deviceID);
                    break;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
