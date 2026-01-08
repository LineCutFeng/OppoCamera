package com.oplus.linker.api;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.vg2;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes11.dex */
public final class Bundleable implements Parcelable {
    @NonNull
    public static final Parcelable.Creator<Bundleable> CREATOR = new a();
    private final Bundle mBundle;

    /* loaded from: classes11.dex */
    public class a implements Parcelable.Creator<Bundleable> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Bundleable createFromParcel(Parcel parcel) {
            Bundle readBundle = parcel.readBundle(a.class.getClassLoader());
            Objects.requireNonNull(readBundle);
            return new Bundleable(readBundle);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Bundleable[] newArray(int i) {
            return new Bundleable[i];
        }
    }

    public Bundleable(Bundle bundle) {
        this.mBundle = bundle;
    }

    @NonNull
    public static Bundleable create(@NonNull Object obj) {
        return new Bundleable(obj);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public Object get() {
        return vg2.b(this.mBundle);
    }

    public Bundle getBundle() {
        return this.mBundle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeBundle(this.mBundle);
    }

    private Bundleable(Object obj) {
        String str;
        ArrayMap arrayMap = vg2.f11242a;
        Class<?> cls = obj.getClass();
        String str2 = (String) vg2.f11242a.get(cls);
        if (str2 == null) {
            if (List.class.isAssignableFrom(cls)) {
                str = "<List>";
            } else if (Map.class.isAssignableFrom(cls)) {
                str = "<Map>";
            } else if (Set.class.isAssignableFrom(cls)) {
                str = "<Set>";
            }
            Log.d("opsynergy.bundler", "Bundling ".concat(str));
            this.mBundle = vg2.f(obj);
        }
        str = str2 == null ? cls.getSimpleName() : str2;
        Log.d("opsynergy.bundler", "Bundling ".concat(str));
        this.mBundle = vg2.f(obj);
    }
}
