package com.videoeditor.requestconverter.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class CommonUtils {
    private static boolean sIsCN;
    private static boolean sIsEu;

    public static Iterator clearIteratorNullElements(Collection collection) {
        return clearIteratorNullElements(collection != null ? collection.iterator() : null);
    }

    public static void initialize(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            sIsCN = !packageManager.hasSystemFeature("oppo.version.exp");
        }
        sIsEu = SystemProperties.get("ro.oppo.regionmark", "").equalsIgnoreCase("EUEX");
        Debugger.d("CommonUtils", "initialize, sIsCN:" + sIsCN + " sIsEu:" + sIsEu);
    }

    public static boolean isCN() {
        return sIsCN;
    }

    public static boolean isEu() {
        return sIsEu;
    }

    public static <T extends Parcelable> List<T> readFromParcelWithTypeParam(Parcel parcel) {
        Parcelable parcelable;
        if (parcel == null) {
            return null;
        }
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < readInt; i++) {
            try {
                parcelable = parcel.readParcelable(Class.forName(parcel.readString()).getClassLoader());
            } catch (Exception e) {
                e.printStackTrace();
                parcelable = null;
            }
            arrayList.add(parcelable);
        }
        return arrayList;
    }

    public static <T extends Parcelable> T readOneFromParcelWithTypeParam(Parcel parcel) {
        List readFromParcelWithTypeParam = readFromParcelWithTypeParam(parcel);
        if (readFromParcelWithTypeParam == null || readFromParcelWithTypeParam.isEmpty()) {
            return null;
        }
        return (T) ((Parcelable) readFromParcelWithTypeParam.get(0));
    }

    public static <T extends Parcelable> void writeToParcelWithTypeParam(Parcel parcel, int i, T t) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(t);
        writeToParcelWithTypeParam(parcel, i, arrayList);
    }

    public static Iterator clearIteratorNullElements(Iterator it) {
        if (it == null) {
            return null;
        }
        while (it.hasNext()) {
            if (it.next() == null) {
                it.remove();
            }
        }
        return it;
    }

    public static <T extends Parcelable> void writeToParcelWithTypeParam(Parcel parcel, int i, List<T> list) {
        if (parcel != null && list != null && !list.isEmpty()) {
            parcel.writeInt(list.size());
            Object obj = new Object();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                T next = it.next();
                parcel.writeString((next == null ? obj : next).getClass().getCanonicalName());
                parcel.writeParcelable(next, i);
            }
        }
    }
}
