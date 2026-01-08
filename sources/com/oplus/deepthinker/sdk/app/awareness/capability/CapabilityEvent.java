package com.oplus.deepthinker.sdk.app.awareness.capability;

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

/* compiled from: CapabilityEvent.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000  *\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0001:\u0001!B'\b\u0016\u0012\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000f\u0012\u0006\u0010\u0012\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001fJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000f\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\nH\u0016R\u001a\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000f8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00028\u00008\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/capability/CapabilityEvent;", "Landroid/os/Parcelable;", ExifInterface.GPS_DIRECTION_TRUE, "", "Landroid/os/Parcel;", "parcel", "", "readFromParcel", "getCapabilityEvent", "()Landroid/os/Parcelable;", "", "getCapabilityEventId", "describeContents", Downloads.Impl.COLUMN_FLAGS, "writeToParcel", "Ljava/lang/Class;", "classType", "Ljava/lang/Class;", NotificationCompat.CATEGORY_EVENT, "Landroid/os/Parcelable;", "eventId", "I", "Landroid/os/Bundle;", "extra", "Landroid/os/Bundle;", "getExtra", "()Landroid/os/Bundle;", "setExtra", "(Landroid/os/Bundle;)V", "<init>", "(Ljava/lang/Class;Landroid/os/Parcelable;I)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public class CapabilityEvent<T extends Parcelable> implements Parcelable {
    public static final String BUNDLE_KEY_CAPABILITY_EVENT = "capability_event";
    public static final a CREATOR = new a();
    private static final String TAG = "CapabilityEvent";
    private Class<?> classType;
    private T event;
    private int eventId;
    private Bundle extra;

    /* compiled from: CapabilityEvent.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<CapabilityEvent<?>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final CapabilityEvent<?> createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CapabilityEvent<>(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final CapabilityEvent<?>[] newArray(int i) {
            return new CapabilityEvent[i];
        }
    }

    public CapabilityEvent(Class<?> cls, T t, int i) {
        Intrinsics.checkNotNullParameter(cls, "classType");
        Intrinsics.checkNotNullParameter(t, NotificationCompat.CATEGORY_EVENT);
        this.classType = cls;
        this.event = t;
        this.eventId = i;
    }

    private final void readFromParcel(Parcel parcel) {
        Object readValue = parcel.readValue(getClass().getClassLoader());
        if (readValue != null) {
            Class<?> cls = (Class) readValue;
            this.classType = cls;
            Object readValue2 = parcel.readValue(cls.getClassLoader());
            if (readValue2 != null) {
                this.event = (T) ((Parcelable) readValue2);
                this.eventId = parcel.readInt();
                try {
                    this.extra = parcel.readBundle(getClass().getClassLoader());
                } catch (IllegalStateException e) {
                    m8j.g(TAG, Intrinsics.stringPlus("readBundle warning: ", e));
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type T of com.oplus.deepthinker.sdk.app.awareness.capability.CapabilityEvent");
            }
        } else {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<*>");
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCapabilityEventId() {
        return this.eventId;
    }

    public final Bundle getExtra() {
        return this.extra;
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
        parcel.writeInt(this.eventId);
        parcel.writeBundle(this.extra);
    }

    public T getCapabilityEvent() {
        T t = this.event;
        if (t != null) {
            return t;
        }
        Intrinsics.throwUninitializedPropertyAccessException(NotificationCompat.CATEGORY_EVENT);
        return null;
    }

    public /* synthetic */ CapabilityEvent(Class cls, Parcelable parcelable, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, parcelable, (i2 & 4) != 0 ? -1 : i);
    }

    public CapabilityEvent(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.eventId = -1;
        readFromParcel(parcel);
    }
}
