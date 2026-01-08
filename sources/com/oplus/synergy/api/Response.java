package com.oplus.synergy.api;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.ju9;

/* loaded from: classes9.dex */
public class Response implements Parcelable {
    public static final Parcelable.Creator<Response> CREATOR = new a();
    public String cmdBody;

    /* loaded from: classes9.dex */
    public class a implements Parcelable.Creator<Response> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Response createFromParcel(Parcel parcel) {
            return new Response(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Response[] newArray(int i) {
            return new Response[i];
        }
    }

    /* loaded from: classes9.dex */
    public static class b<E> extends ju9 {
        @Override // com.oplus.aiunit.vision.ju9
        public final String toString() {
            return "Inner{data=null}";
        }
    }

    public Response() {
    }

    public Response(Parcel parcel) {
        this.cmdBody = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public <T> T getData(Class<T> cls) {
        try {
            Log.d("MainActivity", "getData: " + this.cmdBody + ", clazz: " + cls);
            if (((b) new Gson().fromJson(this.cmdBody, new TypeToken<b<T>>() { // from class: com.oplus.synergy.api.Response.2
            }.getType())) == null) {
                return null;
            }
            Log.d("MainActivity", "ret: null");
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.cmdBody);
    }

    public Response(String str) {
        this.cmdBody = str;
    }
}
