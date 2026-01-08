package com.oplus.dmp.sdk.connector.impl;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.vdo;
import com.oplus.dmp.sdk.connector.api.IResponse;

/* loaded from: classes5.dex */
public class BundleResponse implements IResponse<Bundle> {
    private final int mCode;
    @Nullable
    private final Bundle mData;
    private final String mMessage;

    /* loaded from: classes5.dex */
    public static class ResponseWrapper implements IResponse.IWrapper<Bundle> {
        /* Return type fixed from 'com.oplus.dmp.sdk.connector.impl.BundleResponse' to match base method */
        @Override // com.oplus.dmp.sdk.connector.api.IResponse.IWrapper
        public IResponse<Bundle> error(int i) {
            return new BundleResponse(i, "unknown", 0);
        }

        /* Return type fixed from 'com.oplus.dmp.sdk.connector.impl.BundleResponse' to match base method */
        @Override // com.oplus.dmp.sdk.connector.api.IResponse.IWrapper
        public IResponse<Bundle> exception(int i, Exception exc) {
            return new BundleResponse(i, exc.getMessage(), 0);
        }

        public BundleResponse wrap(Bundle bundle) {
            return new BundleResponse(bundle, 0);
        }
    }

    public /* synthetic */ BundleResponse(int i, String str, int i2) {
        this(i, str);
    }

    @Override // com.oplus.dmp.sdk.connector.api.IResponse
    public int getCode() {
        return this.mCode;
    }

    @Override // com.oplus.dmp.sdk.connector.api.IResponse
    public String getMessage() {
        return this.mMessage;
    }

    @NonNull
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append(":{code:");
        sb.append(this.mCode);
        sb.append(", message:");
        sb.append(this.mMessage);
        sb.append(", data:");
        Bundle bundle = this.mData;
        if (bundle == null) {
            str = "null";
        } else {
            str = bundle.toString();
        }
        return vdo.a(sb, str, "}");
    }

    public /* synthetic */ BundleResponse(Bundle bundle, int i) {
        this(bundle);
    }

    @Override // com.oplus.dmp.sdk.connector.api.IResponse
    public Bundle getBody() {
        return this.mData;
    }

    private BundleResponse(@NonNull Bundle bundle) {
        this.mCode = bundle.getInt("code", 0);
        this.mMessage = bundle.getString("message", "success");
        this.mData = bundle.getBundle("data");
    }

    private BundleResponse(int i, String str) {
        this.mMessage = str;
        this.mCode = i;
        this.mData = null;
    }
}
