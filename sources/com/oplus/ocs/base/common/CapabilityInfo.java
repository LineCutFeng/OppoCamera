package com.oplus.ocs.base.common;

import android.os.BadParcelableException;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.aiunit.vision.ete;
import com.oplus.aiunit.vision.lda;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes11.dex */
public class CapabilityInfo implements Parcelable {
    public static final Parcelable.Creator<CapabilityInfo> CREATOR = new a();
    private AuthResult mAuthResult;
    private IBinder mBinder;
    public String mClassName;
    private List<Feature> mFeatures;
    private int mVersion;

    /* loaded from: classes11.dex */
    public class a implements Parcelable.Creator<CapabilityInfo> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final CapabilityInfo createFromParcel(Parcel parcel) {
            return new CapabilityInfo(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final CapabilityInfo[] newArray(int i) {
            return new CapabilityInfo[i];
        }
    }

    public CapabilityInfo(List<Feature> list, int i, AuthResult authResult) {
        this(list, i, authResult, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AuthResult getAuthResult() {
        return this.mAuthResult;
    }

    public IBinder getBinder() {
        return this.mBinder;
    }

    public String getClassName() {
        return this.mClassName;
    }

    public List<Feature> getFeatures() {
        return this.mFeatures;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public void setBinder(IBinder iBinder) {
        this.mBinder = iBinder;
    }

    public void setClassName(String str) {
        this.mClassName = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String str;
        parcel.writeList(this.mFeatures);
        parcel.writeInt(this.mVersion);
        AuthResult authResult = this.mAuthResult;
        if (TextUtils.isEmpty(this.mClassName)) {
            str = AuthResult.class.getName();
        } else {
            str = this.mClassName;
        }
        HashMap<ClassLoader, HashMap<String, Parcelable.Creator<?>>> hashMap = ete.f3840a;
        if (authResult == null) {
            parcel.writeString(null);
        } else {
            parcel.writeString(str);
            authResult.writeToParcel(parcel, 0);
        }
        parcel.writeStrongBinder(this.mBinder);
    }

    public CapabilityInfo(List<Feature> list, int i, AuthResult authResult, IBinder iBinder) {
        this.mFeatures = list;
        this.mVersion = i;
        this.mAuthResult = authResult;
        this.mBinder = iBinder;
    }

    public CapabilityInfo(Parcel parcel) {
        Parcelable.Creator<?> creator;
        HashMap<String, Parcelable.Creator<?>> hashMap;
        this.mFeatures = parcel.readArrayList(Feature.class.getClassLoader());
        this.mVersion = parcel.readInt();
        ClassLoader classLoader = AuthResult.class.getClassLoader();
        String name = TextUtils.isEmpty(this.mClassName) ? AuthResult.class.getName() : this.mClassName;
        HashMap<ClassLoader, HashMap<String, Parcelable.Creator<?>>> hashMap2 = ete.f3840a;
        Parcelable parcelable = null;
        if (parcel.readString() == null) {
            creator = null;
        } else {
            HashMap<ClassLoader, HashMap<String, Parcelable.Creator<?>>> hashMap3 = ete.f3840a;
            synchronized (hashMap3) {
                hashMap = hashMap3.get(classLoader);
                if (hashMap == null) {
                    hashMap = new HashMap<>();
                    hashMap3.put(classLoader, hashMap);
                }
                creator = hashMap.get(name);
            }
            if (creator == null) {
                try {
                    Class<?> cls = Class.forName(name, false, classLoader);
                    if (Parcelable.class.isAssignableFrom(cls)) {
                        Field field = cls.getField("CREATOR");
                        if ((field.getModifiers() & 8) == 0) {
                            throw new BadParcelableException("Parcelable protocol requires the CREATOR object to be static on class " + name);
                        } else if (Parcelable.Creator.class.isAssignableFrom(field.getType())) {
                            creator = (Parcelable.Creator) field.get(null);
                            if (creator != null) {
                                synchronized (hashMap3) {
                                    hashMap.put(name, creator);
                                }
                            } else {
                                throw new BadParcelableException(lda.b("Parcelable protocol requires a non-null Parcelable.Creator object called CREATOR on class ", name));
                            }
                        } else {
                            throw new BadParcelableException("Parcelable protocol requires a Parcelable.Creator object called CREATOR on class " + name);
                        }
                    } else {
                        throw new BadParcelableException("Parcelable protocol requires subclassing from Parcelable on class " + name);
                    }
                } catch (ClassNotFoundException e) {
                    Log.e("ParcelUtils", "Class not found when unmarshalling: " + name, e);
                    throw new BadParcelableException(lda.b("ClassNotFoundException when unmarshalling: ", name));
                } catch (IllegalAccessException e2) {
                    Log.e("ParcelUtils", "Illegal access when unmarshalling: " + name, e2);
                    throw new BadParcelableException(lda.b("IllegalAccessException when unmarshalling: ", name));
                } catch (NoSuchFieldException unused) {
                    throw new BadParcelableException(lda.b("Parcelable protocol requires a Parcelable.Creator object called CREATOR on class ", name));
                }
            }
        }
        if (creator != null) {
            if (creator instanceof Parcelable.ClassLoaderCreator) {
                parcelable = (Parcelable) ((Parcelable.ClassLoaderCreator) creator).createFromParcel(parcel, classLoader);
            } else {
                parcelable = (Parcelable) creator.createFromParcel(parcel);
            }
        }
        this.mAuthResult = (AuthResult) parcelable;
        this.mBinder = parcel.readStrongBinder();
    }
}
