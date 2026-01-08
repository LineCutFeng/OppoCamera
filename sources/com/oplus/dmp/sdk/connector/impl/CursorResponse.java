package com.oplus.dmp.sdk.connector.impl;

import android.database.Cursor;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.vdo;
import com.oplus.dmp.sdk.connector.api.IResponse;

/* loaded from: classes5.dex */
public class CursorResponse implements IResponse<Cursor> {
    private final int mCode;
    @Nullable
    private final Cursor mData;
    private final String mMessage;

    /* loaded from: classes5.dex */
    public static class ResponseWrapper implements IResponse.IWrapper<Cursor> {
        /* Return type fixed from 'com.oplus.dmp.sdk.connector.impl.CursorResponse' to match base method */
        @Override // com.oplus.dmp.sdk.connector.api.IResponse.IWrapper
        public IResponse<Cursor> error(int i) {
            return new CursorResponse(i, "unknown", 0);
        }

        /* Return type fixed from 'com.oplus.dmp.sdk.connector.impl.CursorResponse' to match base method */
        @Override // com.oplus.dmp.sdk.connector.api.IResponse.IWrapper
        public IResponse<Cursor> exception(int i, Exception exc) {
            return new CursorResponse(i, exc.getMessage(), 0);
        }

        /* JADX WARN: Type inference failed for: r1v4, types: [com.oplus.dmp.sdk.connector.impl.CursorResponse] */
        public CursorResponse wrap(@NonNull Cursor cursor) {
            if (cursor.getExtras() == null) {
                return error(100);
            }
            if (cursor.getColumnCount() == 0) {
                return new CursorResponse(cursor.getExtras(), (Cursor) null);
            }
            return new CursorResponse(cursor.getExtras(), cursor);
        }
    }

    public /* synthetic */ CursorResponse(int i, String str, int i2) {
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
        Cursor cursor = this.mData;
        if (cursor == null) {
            str = "null";
        } else {
            str = cursor.toString();
        }
        return vdo.a(sb, str, "}");
    }

    public CursorResponse(@NonNull Bundle bundle, @Nullable Cursor cursor) {
        if (cursor == null) {
            this.mData = null;
            this.mCode = bundle.getInt("code", 100);
            this.mMessage = bundle.getString("message", "unknown");
            return;
        }
        this.mCode = bundle.getInt("code", 100);
        this.mMessage = bundle.getString("message", "unknown");
        this.mData = cursor;
        cursor.setExtras(bundle.getBundle("data"));
    }

    @Override // com.oplus.dmp.sdk.connector.api.IResponse
    public Cursor getBody() {
        return this.mData;
    }

    private CursorResponse(int i, String str) {
        this.mMessage = str;
        this.mCode = i;
        this.mData = null;
    }
}
