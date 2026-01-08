package com.oplus.aiwidgets.sdk.data;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

/* compiled from: AIWidgetResponse.kt */
@Parcelize
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiwidgets/sdk/data/AIWidgetResponse;", "Landroid/os/Parcelable;", "fileSourceUri", "Landroid/net/Uri;", "extra", "Landroid/os/Bundle;", "(Landroid/net/Uri;Landroid/os/Bundle;)V", "getExtra", "()Landroid/os/Bundle;", "getFileSourceUri", "()Landroid/net/Uri;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class AIWidgetResponse implements Parcelable {
    public static final Parcelable.Creator<AIWidgetResponse> CREATOR = new a();
    private final Bundle extra;
    private final Uri fileSourceUri;

    /* compiled from: AIWidgetResponse.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<AIWidgetResponse> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AIWidgetResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIWidgetResponse((Uri) parcel.readParcelable(AIWidgetResponse.class.getClassLoader()), parcel.readBundle(AIWidgetResponse.class.getClassLoader()));
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AIWidgetResponse[] newArray(int i) {
            return new AIWidgetResponse[i];
        }
    }

    public AIWidgetResponse(Uri uri, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uri, "fileSourceUri");
        this.fileSourceUri = uri;
        this.extra = bundle;
    }

    public static /* synthetic */ AIWidgetResponse copy$default(AIWidgetResponse aIWidgetResponse, Uri uri, Bundle bundle, int i, Object obj) {
        if ((i & 1) != 0) {
            uri = aIWidgetResponse.fileSourceUri;
        }
        if ((i & 2) != 0) {
            bundle = aIWidgetResponse.extra;
        }
        return aIWidgetResponse.copy(uri, bundle);
    }

    public final Uri component1() {
        return this.fileSourceUri;
    }

    public final Bundle component2() {
        return this.extra;
    }

    public final AIWidgetResponse copy(Uri uri, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uri, "fileSourceUri");
        return new AIWidgetResponse(uri, bundle);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIWidgetResponse)) {
            return false;
        }
        AIWidgetResponse aIWidgetResponse = (AIWidgetResponse) obj;
        if (Intrinsics.areEqual(this.fileSourceUri, aIWidgetResponse.fileSourceUri) && Intrinsics.areEqual(this.extra, aIWidgetResponse.extra)) {
            return true;
        }
        return false;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final Uri getFileSourceUri() {
        return this.fileSourceUri;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int hashCode = this.fileSourceUri.hashCode() * 31;
        Bundle bundle = this.extra;
        if (bundle == null) {
            i = 0;
        } else {
            i = bundle.hashCode();
        }
        return hashCode + i;
    }

    @Override // java.lang.Object
    public String toString() {
        Uri uri = this.fileSourceUri;
        Bundle bundle = this.extra;
        return "AIWidgetResponse(fileSourceUri=" + uri + ", extra=" + bundle + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeParcelable(this.fileSourceUri, i);
        parcel.writeBundle(this.extra);
    }
}
