package com.oplus.aiwidgets.sdk.data;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.ra3;
import com.oplus.aiunit.vision.xdo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIWidgetRequest.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0011\b\b\u0018\u0000 32\u00020\u0001:\u00014B1\u0012\u0006\u0010\u001d\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0005\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b1\u00102J\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\u0007\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u001c\u0010\u000b\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eJ\b\u0010\u0010\u001a\u00020\tH\u0016J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH\u0016J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÆ\u0003J9\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u00052\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001bHÆ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\t\u0010#\u001a\u00020\tHÖ\u0001J\u0013\u0010&\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003R\u0017\u0010\u001d\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u001e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010'\u001a\u0004\b*\u0010)R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\f\n\u0004\b\u001f\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010 \u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b \u0010.\u001a\u0004\b/\u00100¨\u00065"}, d2 = {"Lcom/oplus/aiwidgets/sdk/data/AIWidgetRequest;", "Landroid/os/Parcelable;", "", "isAllImageFile", "", "", "fileFormats", "isMatchFileFormats", "ruleTags", "", "mathFileNum", "isMatchFileTags", "Ljava/util/ArrayList;", "Landroid/net/Uri;", "Lkotlin/collections/ArrayList;", "getUriList", "describeContents", "Landroid/os/Parcel;", "out", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "component1", "component2", "", "Lcom/oplus/aiwidgets/sdk/data/AIWidgetDataBase;", "component3", "Landroid/os/Bundle;", "component4", "appName", "languageType", "dataBaseList", "extra", "copy", "toString", "hashCode", "", "other", "equals", "Ljava/lang/String;", "getAppName", "()Ljava/lang/String;", "getLanguageType", "Ljava/util/List;", "getDataBaseList", "()Ljava/util/List;", "Landroid/os/Bundle;", "getExtra", "()Landroid/os/Bundle;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class AIWidgetRequest implements Parcelable {
    public static final a CREATOR = new a();
    private final String appName;
    private final List<AIWidgetDataBase> dataBaseList;
    private final Bundle extra;
    private final String languageType;

    /* compiled from: AIWidgetRequest.kt */
    @SourceDebugExtension({"SMAP\nAIWidgetRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIWidgetRequest.kt\ncom/oplus/aiwidgets/sdk/data/AIWidgetRequest$CREATOR\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<AIWidgetRequest> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AIWidgetRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String readString = parcel.readString();
            String str = "";
            if (readString == null) {
                readString = str;
            }
            String readString2 = parcel.readString();
            if (readString2 != null) {
                str = readString2;
            }
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i = 0; i < readInt; i++) {
                AIWidgetDataBase aIWidgetDataBase = (AIWidgetDataBase) parcel.readParcelable(AIWidgetRequest.class.getClassLoader());
                if (aIWidgetDataBase != null) {
                    arrayList.add(aIWidgetDataBase);
                }
            }
            return new AIWidgetRequest(readString, str, arrayList, parcel.readBundle(AIWidgetRequest.class.getClassLoader()));
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AIWidgetRequest[] newArray(int i) {
            return new AIWidgetRequest[i];
        }
    }

    public AIWidgetRequest(String str, String str2, List<AIWidgetDataBase> list, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "appName");
        Intrinsics.checkNotNullParameter(str2, "languageType");
        Intrinsics.checkNotNullParameter(list, "dataBaseList");
        this.appName = str;
        this.languageType = str2;
        this.dataBaseList = list;
        this.extra = bundle;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiwidgets.sdk.data.AIWidgetRequest */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AIWidgetRequest copy$default(AIWidgetRequest aIWidgetRequest, String str, String str2, List list, Bundle bundle, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aIWidgetRequest.appName;
        }
        if ((i & 2) != 0) {
            str2 = aIWidgetRequest.languageType;
        }
        if ((i & 4) != 0) {
            list = aIWidgetRequest.dataBaseList;
        }
        if ((i & 8) != 0) {
            bundle = aIWidgetRequest.extra;
        }
        return aIWidgetRequest.copy(str, str2, list, bundle);
    }

    public final String component1() {
        return this.appName;
    }

    public final String component2() {
        return this.languageType;
    }

    public final List<AIWidgetDataBase> component3() {
        return this.dataBaseList;
    }

    public final Bundle component4() {
        return this.extra;
    }

    public final AIWidgetRequest copy(String str, String str2, List<AIWidgetDataBase> list, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "appName");
        Intrinsics.checkNotNullParameter(str2, "languageType");
        Intrinsics.checkNotNullParameter(list, "dataBaseList");
        return new AIWidgetRequest(str, str2, list, bundle);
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
        if (!(obj instanceof AIWidgetRequest)) {
            return false;
        }
        AIWidgetRequest aIWidgetRequest = (AIWidgetRequest) obj;
        if (Intrinsics.areEqual(this.appName, aIWidgetRequest.appName) && Intrinsics.areEqual(this.languageType, aIWidgetRequest.languageType) && Intrinsics.areEqual(this.dataBaseList, aIWidgetRequest.dataBaseList) && Intrinsics.areEqual(this.extra, aIWidgetRequest.extra)) {
            return true;
        }
        return false;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final List<AIWidgetDataBase> getDataBaseList() {
        return this.dataBaseList;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final String getLanguageType() {
        return this.languageType;
    }

    public final ArrayList<Uri> getUriList() {
        ArrayList<Uri> arrayList = new ArrayList<>();
        for (AIWidgetDataBase aIWidgetDataBase : this.dataBaseList) {
            arrayList.add(aIWidgetDataBase.getFileSourceUri());
        }
        return arrayList;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int a2 = ra3.a(this.dataBaseList, nl.b(this.languageType, this.appName.hashCode() * 31, 31), 31);
        Bundle bundle = this.extra;
        if (bundle == null) {
            i = 0;
        } else {
            i = bundle.hashCode();
        }
        return a2 + i;
    }

    public final boolean isAllImageFile() {
        for (AIWidgetDataBase aIWidgetDataBase : this.dataBaseList) {
            if (!aIWidgetDataBase.isImageFile()) {
                return false;
            }
        }
        return true;
    }

    public final boolean isMatchFileFormats(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "fileFormats");
        for (AIWidgetDataBase aIWidgetDataBase : this.dataBaseList) {
            if (!list.contains(aIWidgetDataBase.getMimeType())) {
                return false;
            }
        }
        return true;
    }

    public final boolean isMatchFileTags(List<String> list, int i) {
        Unit unit;
        Intrinsics.checkNotNullParameter(list, "ruleTags");
        for (AIWidgetDataBase aIWidgetDataBase : CollectionsKt.take(this.dataBaseList, i)) {
            List<String> fileTag = aIWidgetDataBase.getFileTag();
            if (fileTag == null) {
                unit = null;
                continue;
            } else if (!CollectionsKt.intersect(list, CollectionsKt.toSet(fileTag)).isEmpty()) {
                return true;
            } else {
                unit = Unit.INSTANCE;
                continue;
            }
            if (unit == null) {
                break;
            }
        }
        return false;
    }

    @Override // java.lang.Object
    public String toString() {
        String str = this.appName;
        String str2 = this.languageType;
        List<AIWidgetDataBase> list = this.dataBaseList;
        Bundle bundle = this.extra;
        StringBuilder a2 = xdo.a("AIWidgetRequest(appName=", str, ", languageType=", str2, ", dataBaseList=");
        a2.append(list);
        a2.append(", extra=");
        a2.append(bundle);
        a2.append(")");
        return a2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.appName);
        parcel.writeString(this.languageType);
        List<AIWidgetDataBase> list = this.dataBaseList;
        parcel.writeInt(list.size());
        for (AIWidgetDataBase aIWidgetDataBase : list) {
            parcel.writeParcelable(aIWidgetDataBase, i);
        }
        parcel.writeBundle(this.extra);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AIWidgetRequest(java.lang.String r1, java.lang.String r2, java.util.List r3, android.os.Bundle r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
        /*
            r0 = this;
            r5 = r5 & 2
            if (r5 == 0) goto L_0x0011
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.String r2 = r2.getLanguage()
            java.lang.String r5 = "getLanguage(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)
        L_0x0011:
            r0.<init>(r1, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiwidgets.sdk.data.AIWidgetRequest.<init>(java.lang.String, java.lang.String, java.util.List, android.os.Bundle, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
