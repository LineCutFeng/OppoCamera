package com.oplus.tblplayer.utils;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.tblplayer.exception.IPCException;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class ParcelUtils {
    private static final int ARRAY_MASK = 1073741824;
    private static final int ARRAY_SHIFT = 30;
    private static final int EX_IPC = -83214;
    private static final int FLAG_ARRAY = 1073741824;
    private static final int TYPE_BINDER = 9;
    private static final int TYPE_BOOLEAN = 2;
    private static final int TYPE_BYTE = 3;
    private static final int TYPE_DOUBLE = 7;
    private static final int TYPE_FLOAT = 6;
    private static final int TYPE_INT = 4;
    private static final int TYPE_IO_EXCEPTION = 15;
    private static final int TYPE_LIST = 16;
    private static final int TYPE_LONG = 5;
    private static final int TYPE_NULL = 1;
    private static final int TYPE_OBJECTS = 14;
    private static final int TYPE_PARCEL = 10;
    private static final int TYPE_SERIAL = 13;
    private static final int TYPE_STRING = 8;

    public static Object invokeRemoteMethod(IBinder iBinder, String str, int i, Object... objArr) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        obtain.writeInterfaceToken(str);
        writeInParcel(obtain, objArr);
        try {
            iBinder.transact(i, obtain, obtain2, 0);
            readException(obtain2);
            return readParcel(obtain2);
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public static void invokeVoidRemoteMethod(IBinder iBinder, int i, Object[] objArr) {
        Parcel obtain = Parcel.obtain();
        writeInParcel(obtain, objArr);
        try {
            iBinder.transact(i, obtain, null, 0);
        } finally {
            obtain.recycle();
        }
    }

    public static void readException(Parcel parcel) {
        boolean z;
        if (parcel.readInt() == EX_IPC) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            parcel.readException();
            return;
        }
        throw new IPCException(parcel);
    }

    public static Object readParcel(Parcel parcel) {
        boolean z;
        Object valueOf;
        int readInt = parcel.readInt();
        boolean z2 = true;
        if ((readInt & 1073741824) == 1073741824) {
            z = true;
        } else {
            z = false;
        }
        switch (readInt & -1073741825) {
            case 2:
                if (z) {
                    valueOf = parcel.createBooleanArray();
                } else {
                    if (parcel.readInt() == 0) {
                        z2 = false;
                    }
                    valueOf = Boolean.valueOf(z2);
                }
                return valueOf;
            case 3:
                if (z) {
                    valueOf = parcel.createByteArray();
                } else {
                    valueOf = Byte.valueOf(parcel.readByte());
                }
                return valueOf;
            case 4:
                if (z) {
                    valueOf = parcel.createIntArray();
                } else {
                    valueOf = Integer.valueOf(parcel.readInt());
                }
                return valueOf;
            case 5:
                if (z) {
                    valueOf = parcel.createLongArray();
                } else {
                    valueOf = Long.valueOf(parcel.readLong());
                }
                return valueOf;
            case 6:
                if (z) {
                    valueOf = parcel.createFloatArray();
                } else {
                    valueOf = Float.valueOf(parcel.readFloat());
                }
                return valueOf;
            case 7:
                if (z) {
                    valueOf = parcel.createDoubleArray();
                } else {
                    valueOf = Double.valueOf(parcel.readDouble());
                }
                return valueOf;
            case 8:
                if (z) {
                    valueOf = parcel.createStringArray();
                } else {
                    valueOf = parcel.readString();
                }
                return valueOf;
            case 9:
                if (z) {
                    valueOf = parcel.createBinderArray();
                } else {
                    valueOf = parcel.readStrongBinder();
                }
                return valueOf;
            case 10:
                ClassLoader classLoader = ParcelUtils.class.getClassLoader();
                if (!z) {
                    return parcel.readParcelable(ParcelUtils.class.getClassLoader());
                }
                String readString = parcel.readString();
                Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
                if (!readString.equals(Parcelable.class.getName())) {
                    int length = readParcelableArray.length;
                    try {
                        Parcelable[] parcelableArr = (Parcelable[]) Array.newInstance(Class.forName(readString), length);
                        System.arraycopy(readParcelableArray, 0, parcelableArr, 0, length);
                        return parcelableArr;
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                return null;
            case 11:
            case 12:
            default:
                return null;
            case 13:
                return parcel.readSerializable();
            case 14:
                return readParcels(parcel);
            case 15:
                IPCException iPCException = new IPCException(parcel);
                IPCException iPCException2 = (IPCException) iPCException.getCause();
                if (iPCException2 != null) {
                    return iPCException2.toIOException();
                }
                return iPCException.toIOException();
            case 16:
                int readInt2 = parcel.readInt();
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < readInt2; i++) {
                    Object readParcel = readParcel(parcel);
                    if (readParcel != null) {
                        arrayList.add(readParcel);
                    }
                }
                return arrayList;
        }
    }

    public static Object[] readParcels(Parcel parcel) {
        int readInt = parcel.readInt();
        if (readInt == 0) {
            return new Object[0];
        }
        Object[] objArr = new Object[readInt];
        for (int i = 0; i < readInt; i++) {
            objArr[i] = readParcel(parcel);
        }
        return objArr;
    }

    public static void writeException(Parcel parcel, Exception exc) {
        if (exc == null) {
            parcel.writeInt(0);
            parcel.writeNoException();
        } else if (exc instanceof IPCException) {
            parcel.writeInt(EX_IPC);
            ((IPCException) exc).writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
            parcel.writeException(exc);
        }
    }

    public static void writeInParcel(Parcel parcel, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(objArr.length);
        for (Object obj : objArr) {
            writeObject(parcel, obj);
        }
    }

    public static void writeNoException(Parcel parcel) {
        writeException(parcel, null);
    }

    public static void writeObject(Parcel parcel, Object obj) {
        if (obj == null) {
            parcel.writeInt(1);
        } else if (obj instanceof Boolean) {
            parcel.writeInt(2);
            parcel.writeInt(((Boolean) obj).booleanValue() ? 1 : 0);
        } else if (obj instanceof Byte) {
            parcel.writeInt(3);
            parcel.writeByte(((Byte) obj).byteValue());
        } else if (obj instanceof Integer) {
            parcel.writeInt(4);
            parcel.writeInt(((Integer) obj).intValue());
        } else if (obj instanceof Long) {
            parcel.writeInt(5);
            parcel.writeLong(((Long) obj).longValue());
        } else if (obj instanceof Float) {
            parcel.writeInt(6);
            parcel.writeFloat(((Float) obj).floatValue());
        } else if (obj instanceof Double) {
            parcel.writeInt(7);
            parcel.writeDouble(((Double) obj).doubleValue());
        } else if (obj instanceof String) {
            parcel.writeInt(8);
            parcel.writeString((String) obj);
        } else if (obj instanceof IBinder) {
            parcel.writeInt(9);
            parcel.writeStrongBinder((IBinder) obj);
        } else if (obj instanceof IInterface) {
            parcel.writeInt(9);
            parcel.writeStrongBinder(((IInterface) obj).asBinder());
        } else {
            if (obj instanceof Parcelable) {
                parcel.writeInt(10);
                parcel.writeParcelable((Parcelable) obj, 0);
            } else if (obj instanceof boolean[]) {
                parcel.writeInt(1073741826);
                parcel.writeBooleanArray((boolean[]) obj);
            } else if (obj instanceof byte[]) {
                parcel.writeInt(1073741827);
                parcel.writeByteArray((byte[]) obj);
            } else if (obj instanceof int[]) {
                parcel.writeInt(1073741828);
                parcel.writeIntArray((int[]) obj);
            } else if (obj instanceof long[]) {
                parcel.writeInt(1073741829);
                parcel.writeLongArray((long[]) obj);
            } else if (obj instanceof float[]) {
                parcel.writeInt(1073741830);
                parcel.writeFloatArray((float[]) obj);
            } else if (obj instanceof double[]) {
                parcel.writeInt(1073741831);
                parcel.writeDoubleArray((double[]) obj);
            } else if (obj instanceof String[]) {
                parcel.writeInt(1073741832);
                parcel.writeStringArray((String[]) obj);
            } else if (obj instanceof IBinder[]) {
                parcel.writeInt(1073741833);
                parcel.writeBinderArray((IBinder[]) obj);
            } else if (obj instanceof Parcelable[]) {
                parcel.writeInt(1073741834);
                parcel.writeString(obj.getClass().getComponentType().getName());
                parcel.writeParcelableArray((Parcelable[]) obj, 0);
            } else if (obj.getClass().isArray() && Parcelable.class.isAssignableFrom(obj.getClass().getComponentType())) {
                parcel.writeInt(1073741834);
                parcel.writeString(obj.getClass().getComponentType().getName());
                parcel.writeParcelableArray((Parcelable[]) obj, 0);
            } else if (obj instanceof Object[]) {
                parcel.writeInt(14);
                Object[] objArr = (Object[]) obj;
                parcel.writeInt(objArr.length);
                for (Object obj2 : objArr) {
                    writeObject(parcel, obj2);
                }
            } else if (obj instanceof List) {
                parcel.writeInt(16);
                List<Object> list = (List) obj;
                parcel.writeInt(list.size());
                for (Object obj3 : list) {
                    writeObject(parcel, obj3);
                }
            } else if (obj instanceof IOException) {
                parcel.writeInt(15);
                IPCException.toIPCException((IOException) obj).writeToParcel(parcel, 0);
            } else if (obj instanceof Serializable) {
                parcel.writeInt(13);
                parcel.writeSerializable((Serializable) obj);
            } else {
                throw new IllegalArgumentException("Wrong arg." + obj.getClass());
            }
        }
    }

    public static void writeToReply(Parcel parcel, Object obj) {
        parcel.writeNoException();
        writeObject(parcel, obj);
    }
}
