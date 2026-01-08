package com.oplus.deepthinker.sdk.app.awareness.fence;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.m8j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FenceEvent.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 !*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0001:\u0001\"B'\b\u0016\u0012\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010\u0012\u0006\u0010\u0013\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010 J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000f\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016R\u001a\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00108\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00028\u00008\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006#"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/fence/FenceEvent;", "Landroid/os/Parcelable;", ExifInterface.GPS_DIRECTION_TRUE, "", "Landroid/os/Parcel;", "parcel", "", "readFromParcel", "getFenceEvent", "()Landroid/os/Parcelable;", "", "getFenceType", "", Downloads.Impl.COLUMN_FLAGS, "writeToParcel", "describeContents", "Ljava/lang/Class;", "classType", "Ljava/lang/Class;", NotificationCompat.CATEGORY_EVENT, "Landroid/os/Parcelable;", "eventType", "Ljava/lang/String;", "Landroid/os/Bundle;", "extra", "Landroid/os/Bundle;", "getExtra", "()Landroid/os/Bundle;", "setExtra", "(Landroid/os/Bundle;)V", "<init>", "(Ljava/lang/Class;Landroid/os/Parcelable;Ljava/lang/String;)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public class FenceEvent<T extends Parcelable> implements Parcelable {
    public static final a CREATOR = new a();
    private static final String TAG = "FenceEvent";
    private Class<?> classType;
    private T event;
    private String eventType;
    private Bundle extra;

    /* compiled from: FenceEvent.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<FenceEvent<?>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final FenceEvent<?> createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FenceEvent<>(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final FenceEvent<?>[] newArray(int i) {
            return new FenceEvent[i];
        }
    }

    public FenceEvent(Class<?> cls, T t, String str) {
        Intrinsics.checkNotNullParameter(cls, "classType");
        Intrinsics.checkNotNullParameter(t, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(str, "eventType");
        this.classType = cls;
        this.event = t;
        this.eventType = str;
    }

    private final void readFromParcel(Parcel parcel) {
        Object readValue = parcel.readValue(Class.class.getClassLoader());
        if (readValue != null) {
            Class<?> cls = (Class) readValue;
            this.classType = cls;
            Object readValue2 = parcel.readValue(cls.getClassLoader());
            if (readValue2 != null) {
                this.event = (T) ((Parcelable) readValue2);
                this.eventType = parcel.readString();
                try {
                    this.extra = parcel.readBundle(getClass().getClassLoader());
                } catch (IllegalStateException e) {
                    m8j.g(TAG, Intrinsics.stringPlus("readBundle warning: ", e));
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type T of com.oplus.deepthinker.sdk.app.awareness.fence.FenceEvent");
            }
        } else {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<*>");
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public String getFenceType() {
        String str = this.eventType;
        if (str == null) {
            return "unknown_fence";
        }
        return str;
    }

    public final void setExtra(Bundle bundle) {
        this.extra = bundle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Class<?> cls = this.classType;
        T t = null;
        if (cls == null) {
            Intrinsics.throwUninitializedPropertyAccessException("classType");
            cls = null;
        }
        parcel.writeValue(cls);
        T t2 = this.event;
        if (t2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(NotificationCompat.CATEGORY_EVENT);
        } else {
            t = t2;
        }
        parcel.writeValue(t);
        parcel.writeString(this.eventType);
        parcel.writeBundle(this.extra);
    }

    public T getFenceEvent() {
        T t = this.event;
        if (t != null) {
            return t;
        }
        Intrinsics.throwUninitializedPropertyAccessException(NotificationCompat.CATEGORY_EVENT);
        return null;
    }

    public /* synthetic */ FenceEvent(Class cls, Parcelable parcelable, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, parcelable, (i & 4) != 0 ? "unknown_fence" : str);
    }

    public FenceEvent(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.eventType = "unknown_fence";
        readFromParcel(parcel);
    }
}
