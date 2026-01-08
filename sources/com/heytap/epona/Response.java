package com.heytap.epona;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public class Response implements Parcelable {
    private static final int CODE_FAILED = -1;
    private static final int CODE_SUCCESS = 1;
    public static final Parcelable.Creator<Response> CREATOR = new a();
    private static final String EXCEPTION_INFO = "epona_exception_info";
    private Bundle mBundle;
    private final int mCode;
    private final String mMessage;
    private a mParcelableException;

    /* loaded from: classes6.dex */
    public static class a implements Parcelable.Creator<Response> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Response createFromParcel(Parcel parcel) {
            return new Response(parcel, (a) null);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Response[] newArray(int i) {
            return new Response[i];
        }
    }

    public /* synthetic */ Response(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static Response defaultErrorResponse() {
        return new Response(-1, "somethings not yet...");
    }

    public static Response errorResponse(String str) {
        return new Response(-1, str);
    }

    public static Response newResponse(Bundle bundle) {
        Response response = new Response(1, "");
        response.setBundle(bundle);
        return response;
    }

    private void setBundle(Bundle bundle) {
        this.mBundle = bundle;
    }

    public <T extends Throwable> void checkThrowable(Class<T> cls) {
        Bundle bundle = this.mBundle;
        if (bundle != null) {
            if (this.mParcelableException == null) {
                ExceptionInfo exceptionInfo = (ExceptionInfo) bundle.getParcelable(EXCEPTION_INFO);
                if (exceptionInfo != null) {
                    this.mParcelableException = a.create(exceptionInfo);
                } else {
                    return;
                }
            }
            this.mParcelableException.maybeRethrow(cls);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bundle getBundle() {
        return this.mBundle;
    }

    public int getCode() {
        return this.mCode;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public boolean isSuccessful() {
        if (this.mCode == 1) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Object
    @NonNull
    public String toString() {
        return "Successful=" + isSuccessful() + ", Message=" + this.mMessage;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mCode);
        parcel.writeString(this.mMessage);
        parcel.writeBundle(this.mBundle);
    }

    private Response(int i, String str) {
        this.mCode = i;
        this.mMessage = str;
        this.mBundle = new Bundle();
    }

    public static Response errorResponse(Exception exc) {
        Response response = new Response(-1, "response has exception");
        Bundle bundle = new Bundle();
        bundle.putParcelable(EXCEPTION_INFO, new ExceptionInfo(exc));
        response.setBundle(bundle);
        return response;
    }

    private Response(Parcel parcel) {
        this.mCode = parcel.readInt();
        this.mMessage = parcel.readString();
        this.mBundle = parcel.readBundle(getClass().getClassLoader());
    }
}
