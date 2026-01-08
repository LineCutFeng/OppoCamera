package com.platform.usercenter.basic.core.mvvm;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.hsd;

/* loaded from: classes4.dex */
public class Resource<T> {
    @Nullable
    public final int code;
    @Nullable
    public final T data;
    @Nullable
    public final String message;
    @NonNull
    public final Status status;

    public Resource(@NonNull Status status, @Nullable T t, int i, @Nullable String str) {
        this.status = status;
        this.data = t;
        this.code = i;
        this.message = str;
    }

    public static <T> Resource<T> cancel(@Nullable T t) {
        Status status = Status.CANCELED;
        return new Resource<>(status, t, status.ordinal(), status.name());
    }

    public static <T> Resource<T> error(int i, String str, @Nullable T t) {
        return new Resource<>(Status.ERROR, t, i, str);
    }

    public static boolean isCanceled(Status status) {
        if (status == Status.CANCELED) {
            return true;
        }
        return false;
    }

    public static boolean isError(Status status) {
        if (status == Status.ERROR) {
            return true;
        }
        return false;
    }

    public static boolean isLoading(Status status) {
        if (status == Status.LOADING) {
            return true;
        }
        return false;
    }

    public static boolean isSuccessed(Status status) {
        if (status == Status.SUCCESS) {
            return true;
        }
        return false;
    }

    public static <T> Resource<T> loading(@Nullable T t) {
        Status status = Status.LOADING;
        return new Resource<>(status, t, status.ordinal(), status.name());
    }

    public static <T> Resource<T> start(@Nullable T t) {
        Status status = Status.START;
        return new Resource<>(status, t, status.ordinal(), status.name());
    }

    public static <T> Resource<T> success(@Nullable T t) {
        Status status = Status.SUCCESS;
        return new Resource<>(status, t, status.ordinal(), status.name());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Resource resource = (Resource) obj;
        if (this.status != resource.status) {
            return false;
        }
        String str = this.message;
        if (str == null ? resource.message != null : !str.equals(resource.message)) {
            return false;
        }
        T t = this.data;
        if (t != null) {
            return t.equals(resource.data);
        }
        if (resource.data == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = this.status.hashCode() * 31;
        String str = this.message;
        int i2 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = (hashCode + i) * 31;
        T t = this.data;
        if (t != null) {
            i2 = t.hashCode();
        }
        return i3 + i2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Resource{status=");
        sb.append(this.status);
        sb.append(", message='");
        sb.append(this.message);
        sb.append("', data=");
        return hsd.a(sb, this.data, '}');
    }
}
