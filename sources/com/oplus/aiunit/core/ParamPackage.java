package com.oplus.aiunit.core;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.core.base.SdkParamCompat;
import com.oplus.aiunit.core.data.ParamsKt;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.ydo;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public class ParamPackage implements Parcelable {
    private static final String BLACK_REGEX = "uuid";
    private static final String BLACK_STR_KEY = "text";
    public static final Parcelable.Creator<ParamPackage> CREATOR = new Parcelable.Creator<ParamPackage>() { // from class: com.oplus.aiunit.core.ParamPackage.1
        @Override // android.os.Parcelable.Creator
        public ParamPackage createFromParcel(Parcel parcel) {
            return new ParamPackage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ParamPackage[] newArray(int i) {
            return new ParamPackage[i];
        }
    };
    private static final int STRING_MAX_LENGTH_TO_PRINT = 1000;
    private static final String TAG = "ParamPackage";
    private final Map<String, Object> mPackageInfo = new HashMap();
    private Bundle mExtra = new Bundle();

    public ParamPackage() {
    }

    public void cleanParam() {
        this.mPackageInfo.clear();
    }

    public void delParam(String str) {
        this.mPackageInfo.remove(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public Bundle getDetectorExtras() {
        if (!this.mPackageInfo.containsKey(ParamsKt.PARAM_KEY_DETECTOR_EXTRAS) || !(this.mPackageInfo.get(ParamsKt.PARAM_KEY_DETECTOR_EXTRAS) instanceof Bundle)) {
            return null;
        }
        return (Bundle) this.mPackageInfo.get(ParamsKt.PARAM_KEY_DETECTOR_EXTRAS);
    }

    public Object getParam(String str) {
        return this.mPackageInfo.get(str);
    }

    public boolean getParamBoolean(String str) {
        String paramStr = getParamStr(str);
        if (paramStr == null || paramStr.isEmpty()) {
            return false;
        }
        return Boolean.parseBoolean(paramStr);
    }

    public <T> T getParamCallback(String str) {
        IBinder iBinder;
        if (this.mPackageInfo.containsKey(str) && (this.mPackageInfo.get(str) instanceof IBinder) && (iBinder = (IBinder) this.mPackageInfo.get(str)) != null) {
            try {
                return (T) Class.forName(getParamStr(str + "::class")).getMethod("asInterface", IBinder.class).invoke(null, iBinder);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public <T> T getParamCallbackDirectly(String str) {
        T t;
        if (!this.mPackageInfo.containsKey(str) || !(this.mPackageInfo.get(str) instanceof IBinder) || (t = (T) ((IBinder) this.mPackageInfo.get(str))) == null) {
            return null;
        }
        return t;
    }

    public Bundle getParamExtra() {
        return this.mExtra;
    }

    public float getParamFloat(String str) {
        String paramStr = getParamStr(str);
        if (paramStr == null || paramStr.isEmpty()) {
            return 0.0f;
        }
        return Float.parseFloat(paramStr);
    }

    public int getParamInt(String str) {
        String paramStr = getParamStr(str);
        if (paramStr == null || paramStr.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(paramStr);
    }

    public Map<String, Object> getParamMap() {
        return this.mPackageInfo;
    }

    @SuppressLint({"NewApi"})
    public <T> T getParamParcelable(String str, Class<T> cls) {
        return (T) this.mExtra.getParcelable(str, cls);
    }

    public String getParamStr(String str) {
        if (!this.mPackageInfo.containsKey(str) || !(this.mPackageInfo.get(str) instanceof String)) {
            return "";
        }
        return (String) this.mPackageInfo.get(str);
    }

    public Set<Map.Entry<String, String>> getParamStrEntrySet() {
        HashSet hashSet = new HashSet();
        for (Map.Entry<String, Object> entry : this.mPackageInfo.entrySet()) {
            if (entry.getValue() instanceof String) {
                hashSet.add(new AbstractMap.SimpleEntry(entry.getKey(), (String) entry.getValue()));
            }
        }
        return hashSet;
    }

    public void mergeParam(ParamPackage paramPackage) {
        for (Map.Entry<String, Object> entry : paramPackage.getParamMap().entrySet()) {
            setParam(entry.getKey(), entry.getValue());
        }
        if (!(this.mExtra == null || paramPackage.getParamExtra() == null)) {
            this.mExtra.putAll(paramPackage.getParamExtra());
        }
    }

    public void readFromParcel(Parcel parcel) {
        parcel.readMap(this.mPackageInfo, null);
        try {
            this.mExtra = parcel.readBundle(getClass().getClassLoader());
        } catch (IllegalStateException e) {
            AILog.e(TAG, "readFromParcel: " + e);
        }
        SdkParamCompat.compat(this.mPackageInfo);
    }

    public String removeParamStr(String str) {
        Object remove = this.mPackageInfo.remove(str);
        if (remove == null) {
            return "";
        }
        return remove.toString();
    }

    public void setClassLoader(ClassLoader classLoader) {
        this.mExtra.setClassLoader(classLoader);
    }

    public void setDetectorExtras(Bundle bundle) {
        setParam(ParamsKt.PARAM_KEY_DETECTOR_EXTRAS, bundle);
    }

    public <E> void setParam(String str, E e) {
        String str2;
        if (e instanceof IBinder) {
            try {
                str2 = ((IBinder) e).getInterfaceDescriptor();
            } catch (RemoteException e2) {
                e2.printStackTrace();
                str2 = "";
            }
            this.mPackageInfo.put(str, e);
            Map<String, Object> map = this.mPackageInfo;
            String a2 = eq.a(str, "::class");
            map.put(a2, str2 + "$Stub");
        } else if (e instanceof Parcelable) {
            this.mPackageInfo.put(str, e);
        } else {
            this.mPackageInfo.put(str, String.valueOf(e));
        }
    }

    public void setParamExtra(Bundle bundle) {
        if (bundle != null) {
            this.mExtra = bundle;
        }
    }

    public <E extends Parcelable> void setParamParcelable(String str, E e) {
        this.mExtra.putParcelable(str, e);
    }

    public void setParamStr(String str, String str2) {
        setParam(str, str2);
    }

    public void setParamStringNoPrint(String str, String str2) {
        this.mPackageInfo.put(str, str2);
    }

    @Override // java.lang.Object
    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ParamPackage {");
        for (Map.Entry<String, Object> entry : this.mPackageInfo.entrySet()) {
            if (entry.getKey().contains("package::json_source") || entry.getKey().contains("package::json_result") || entry.getKey().contains("text")) {
                String obj = entry.getValue().toString();
                int length = obj.length();
                if (length > 4) {
                    obj = obj.substring(0, 2) + "****" + obj.substring(length - 2, length);
                }
                sb.append("\n\t[");
                ydo.a(sb, entry.getKey(), EventType.EventAssociationExtra.JOINT, obj, "]");
            } else if (!entry.getKey().contains(BLACK_REGEX)) {
                sb.append("\n\t[");
                sb.append(entry.getKey());
                sb.append(EventType.EventAssociationExtra.JOINT);
                sb.append(entry.getValue());
                sb.append("]");
            }
        }
        sb.append("\n}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.mPackageInfo);
        parcel.writeBundle(this.mExtra);
    }

    public ParamPackage(Parcel parcel) {
        readFromParcel(parcel);
    }
}
