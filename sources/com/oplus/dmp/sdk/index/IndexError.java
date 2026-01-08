package com.oplus.dmp.sdk.index;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.pfc;
import com.oplus.aiunit.vision.rfc;
import com.oplus.aiunit.vision.vdo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/* loaded from: classes5.dex */
public class IndexError<T> {
    private final List<Error<T>> mErrors = new ArrayList();

    /* loaded from: classes5.dex */
    public static class Error<T> {
        private final int mErrorCode;
        private final List<T> mErrorData;
        private final String mErrorMessage;

        public Error(int i, String str, List<T> list) {
            this.mErrorCode = i;
            this.mErrorMessage = str;
            this.mErrorData = list;
        }

        public int getErrorCode() {
            return this.mErrorCode;
        }

        public List<T> getErrorData() {
            return this.mErrorData;
        }

        public String getErrorMessage() {
            return this.mErrorMessage;
        }

        @NonNull
        public String toString() {
            StringBuilder sb = new StringBuilder("Error{mErrorCode=");
            sb.append(this.mErrorCode);
            sb.append(", mErrorMessage=");
            return vdo.a(sb, this.mErrorMessage, "}");
        }
    }

    public IndexError() {
    }

    public void addError(int i, String str, List<T> list) {
        addError(new Error<>(i, str, list));
    }

    public String errorToString() {
        return Arrays.toString(this.mErrors.toArray());
    }

    public List<Error<T>> getErrors() {
        return this.mErrors;
    }

    public List<T> getFailedData() {
        return (List) this.mErrors.stream().map(new pfc(3)).flatMap(new rfc(3)).collect(Collectors.toList());
    }

    public boolean isSuccess() {
        return this.mErrors.isEmpty();
    }

    public void addError(Error<T> error) {
        this.mErrors.add(error);
    }

    public IndexError(int i, String str, List<T> list) {
        addError(new Error<>(i, str, list));
    }
}
