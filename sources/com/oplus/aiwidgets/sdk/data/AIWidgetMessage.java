package com.oplus.aiwidgets.sdk.data;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

/* compiled from: AIWidgetMessage.kt */
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0019\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiwidgets/sdk/data/AIWidgetMessage;", "Landroid/os/Parcelable;", "id", "", "code", "info", "", "extra", "Landroid/os/Bundle;", "(JJLjava/lang/String;Landroid/os/Bundle;)V", "getCode", "()J", "getExtra", "()Landroid/os/Bundle;", "getId", IndexProtocol.METHOD_GET_INFO, "()Ljava/lang/String;", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class AIWidgetMessage implements Parcelable {
    public static final Parcelable.Creator<AIWidgetMessage> CREATOR = new a();
    private final long code;
    private final Bundle extra;
    private final long id;
    private final String info;

    /* compiled from: AIWidgetMessage.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<AIWidgetMessage> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AIWidgetMessage createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIWidgetMessage(parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readBundle(AIWidgetMessage.class.getClassLoader()));
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AIWidgetMessage[] newArray(int i) {
            return new AIWidgetMessage[i];
        }
    }

    public AIWidgetMessage(long j, long j2, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "info");
        this.id = j;
        this.code = j2;
        this.info = str;
        this.extra = bundle;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final long getCode() {
        return this.code;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final long getId() {
        return this.id;
    }

    public final String getInfo() {
        return this.info;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeLong(this.id);
        parcel.writeLong(this.code);
        parcel.writeString(this.info);
        parcel.writeBundle(this.extra);
    }

    public /* synthetic */ AIWidgetMessage(long j, long j2, String str, Bundle bundle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, str, (i & 8) != 0 ? null : bundle);
    }
}
