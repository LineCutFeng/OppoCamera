package com.oplus.aiwidgets.sdk.data;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SharedMemory;
import android.webkit.MimeTypeMap;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.d7n;
import com.oplus.aiunit.vision.nl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.parcelize.Parcelize;

/* compiled from: AIWidgetDataBase.kt */
@Parcelize
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0017\u001a\u00020\u0004\u0012\u0006\u0010\u0018\u001a\u00020\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b=\u0010>B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010@\u001a\u00020?¢\u0006\u0004\b=\u0010AJ\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\u000f\u001a\u00020\u000eJ\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00132\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0015HÆ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\u001eHÖ\u0001J\u0013\u0010\"\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010#\u001a\u00020\u001eHÖ\u0001J\u0019\u0010'\u001a\u00020\f2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010(\u001a\u0004\b)\u0010*R\"\u0010\u0018\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u001b\u0010:\u001a\u0004\b;\u0010<¨\u0006B"}, d2 = {"Lcom/oplus/aiwidgets/sdk/data/AIWidgetDataBase;", "Landroid/os/Parcelable;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "fileUri", "", "getFileType", "getFileMimeType", "getFileExtension", "Landroid/os/SharedMemory;", "sharedMemory", "", "setFileSharedMemory", "", "isImageFile", "component1", "component2", "component3", "", "component4", "Landroid/os/Bundle;", "component5", "fileSourceUri", "mimeType", "fileAsShareMemData", "fileTag", "extra", "copy", "toString", "", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", Downloads.Impl.COLUMN_FLAGS, "writeToParcel", "Landroid/net/Uri;", "getFileSourceUri", "()Landroid/net/Uri;", "Ljava/lang/String;", "getMimeType", "()Ljava/lang/String;", "setMimeType", "(Ljava/lang/String;)V", "Landroid/os/SharedMemory;", "getFileAsShareMemData", "()Landroid/os/SharedMemory;", "setFileAsShareMemData", "(Landroid/os/SharedMemory;)V", "Ljava/util/List;", "getFileTag", "()Ljava/util/List;", "setFileTag", "(Ljava/util/List;)V", "Landroid/os/Bundle;", "getExtra", "()Landroid/os/Bundle;", "<init>", "(Landroid/net/Uri;Ljava/lang/String;Landroid/os/SharedMemory;Ljava/util/List;Landroid/os/Bundle;)V", "Lcom/oplus/aiunit/vision/d7n;", "uriData", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/d7n;)V", "sdk_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIWidgetDataBase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIWidgetDataBase.kt\ncom/oplus/aiwidgets/sdk/data/AIWidgetDataBase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
/* loaded from: classes7.dex */
public final class AIWidgetDataBase implements Parcelable {
    public static final Parcelable.Creator<AIWidgetDataBase> CREATOR = new a();
    private final Bundle extra;
    private SharedMemory fileAsShareMemData;
    private final Uri fileSourceUri;
    private List<String> fileTag;
    private String mimeType;

    /* compiled from: AIWidgetDataBase.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<AIWidgetDataBase> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AIWidgetDataBase createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIWidgetDataBase((Uri) parcel.readParcelable(AIWidgetDataBase.class.getClassLoader()), parcel.readString(), (SharedMemory) parcel.readParcelable(AIWidgetDataBase.class.getClassLoader()), parcel.createStringArrayList(), parcel.readBundle(AIWidgetDataBase.class.getClassLoader()));
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AIWidgetDataBase[] newArray(int i) {
            return new AIWidgetDataBase[i];
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public AIWidgetDataBase(Context context, d7n d7n) {
        this(d7n.f3148a, "", null, null, d7n.c);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(d7n, "uriData");
        String str = d7n.b;
        this.mimeType = str == null ? String.valueOf(getFileType(context, d7n.f3148a)) : str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.aiwidgets.sdk.data.AIWidgetDataBase */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AIWidgetDataBase copy$default(AIWidgetDataBase aIWidgetDataBase, Uri uri, String str, SharedMemory sharedMemory, List list, Bundle bundle, int i, Object obj) {
        if ((i & 1) != 0) {
            uri = aIWidgetDataBase.fileSourceUri;
        }
        if ((i & 2) != 0) {
            str = aIWidgetDataBase.mimeType;
        }
        if ((i & 4) != 0) {
            sharedMemory = aIWidgetDataBase.fileAsShareMemData;
        }
        if ((i & 8) != 0) {
            list = aIWidgetDataBase.fileTag;
        }
        if ((i & 16) != 0) {
            bundle = aIWidgetDataBase.extra;
        }
        return aIWidgetDataBase.copy(uri, str, sharedMemory, list, bundle);
    }

    private final String getFileExtension(Uri uri) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
        Intrinsics.checkNotNullExpressionValue(fileExtensionFromUrl, "getFileExtensionFromUrl(...)");
        return fileExtensionFromUrl;
    }

    private final String getFileMimeType(Uri uri) {
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(getFileExtension(uri));
    }

    private final String getFileType(Context context, Uri uri) {
        String type = context.getContentResolver().getType(uri);
        if (type != null) {
            return type;
        }
        return getFileMimeType(uri);
    }

    public final Uri component1() {
        return this.fileSourceUri;
    }

    public final String component2() {
        return this.mimeType;
    }

    public final SharedMemory component3() {
        return this.fileAsShareMemData;
    }

    public final List<String> component4() {
        return this.fileTag;
    }

    public final Bundle component5() {
        return this.extra;
    }

    public final AIWidgetDataBase copy(Uri uri, String str, SharedMemory sharedMemory, List<String> list, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uri, "fileSourceUri");
        Intrinsics.checkNotNullParameter(str, "mimeType");
        return new AIWidgetDataBase(uri, str, sharedMemory, list, bundle);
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
        if (!(obj instanceof AIWidgetDataBase)) {
            return false;
        }
        AIWidgetDataBase aIWidgetDataBase = (AIWidgetDataBase) obj;
        if (Intrinsics.areEqual(this.fileSourceUri, aIWidgetDataBase.fileSourceUri) && Intrinsics.areEqual(this.mimeType, aIWidgetDataBase.mimeType) && Intrinsics.areEqual(this.fileAsShareMemData, aIWidgetDataBase.fileAsShareMemData) && Intrinsics.areEqual(this.fileTag, aIWidgetDataBase.fileTag) && Intrinsics.areEqual(this.extra, aIWidgetDataBase.extra)) {
            return true;
        }
        return false;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final SharedMemory getFileAsShareMemData() {
        return this.fileAsShareMemData;
    }

    public final Uri getFileSourceUri() {
        return this.fileSourceUri;
    }

    public final List<String> getFileTag() {
        return this.fileTag;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int b = nl.b(this.mimeType, this.fileSourceUri.hashCode() * 31, 31);
        SharedMemory sharedMemory = this.fileAsShareMemData;
        int i3 = 0;
        if (sharedMemory == null) {
            i = 0;
        } else {
            i = sharedMemory.hashCode();
        }
        int i4 = (b + i) * 31;
        List<String> list = this.fileTag;
        if (list == null) {
            i2 = 0;
        } else {
            i2 = list.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        Bundle bundle = this.extra;
        if (bundle != null) {
            i3 = bundle.hashCode();
        }
        return i5 + i3;
    }

    public final boolean isImageFile() {
        return StringsKt__StringsJVMKt.startsWith$default(this.mimeType, "image/", false, 2, null);
    }

    public final void setFileAsShareMemData(SharedMemory sharedMemory) {
        this.fileAsShareMemData = sharedMemory;
    }

    public final void setFileSharedMemory(SharedMemory sharedMemory) {
        Intrinsics.checkNotNullParameter(sharedMemory, "sharedMemory");
        this.fileAsShareMemData = sharedMemory;
    }

    public final void setFileTag(List<String> list) {
        this.fileTag = list;
    }

    public final void setMimeType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mimeType = str;
    }

    @Override // java.lang.Object
    public String toString() {
        Uri uri = this.fileSourceUri;
        String str = this.mimeType;
        SharedMemory sharedMemory = this.fileAsShareMemData;
        List<String> list = this.fileTag;
        Bundle bundle = this.extra;
        return "AIWidgetDataBase(fileSourceUri=" + uri + ", mimeType=" + str + ", fileAsShareMemData=" + sharedMemory + ", fileTag=" + list + ", extra=" + bundle + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeParcelable(this.fileSourceUri, i);
        parcel.writeString(this.mimeType);
        parcel.writeParcelable(this.fileAsShareMemData, i);
        parcel.writeStringList(this.fileTag);
        parcel.writeBundle(this.extra);
    }

    public AIWidgetDataBase(Uri uri, String str, SharedMemory sharedMemory, List<String> list, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uri, "fileSourceUri");
        Intrinsics.checkNotNullParameter(str, "mimeType");
        this.fileSourceUri = uri;
        this.mimeType = str;
        this.fileAsShareMemData = sharedMemory;
        this.fileTag = list;
        this.extra = bundle;
    }
}
