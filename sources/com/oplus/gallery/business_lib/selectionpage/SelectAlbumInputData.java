package com.oplus.gallery.business_lib.selectionpage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.os.BundleKt;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.nl;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectAlbumInputData.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u001e\b\b\u0018\u0000 @2\u00020\u0001:\u0001ABa\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u001a\u001a\u00020\u000b\u0012\u0006\u0010\u001b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0015¢\u0006\u0004\b=\u0010>B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b=\u0010?J\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\u000b\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0010\u001a\u00020\u000bHÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u000bHÆ\u0003J\t\u0010\u0014\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0015HÆ\u0003Jn\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u0015HÆ\u0001¢\u0006\u0004\b \u0010!J\t\u0010\"\u001a\u00020\u000bHÖ\u0001J\t\u0010#\u001a\u00020\u0006HÖ\u0001J\u0013\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010'\u001a\u0004\b(\u0010)R\"\u0010\u0018\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010/\u001a\u0004\b0\u0010\u000fR\u0017\u0010\u001a\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010'\u001a\u0004\b1\u0010)R\u0017\u0010\u001b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010*\u001a\u0004\b2\u0010,R\u0017\u0010\u001c\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010*\u001a\u0004\b3\u0010,R\u0017\u0010\u001d\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010'\u001a\u0004\b4\u0010)R\"\u0010\u001e\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0017\u0010\u001f\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001f\u0010:\u001a\u0004\b;\u0010<¨\u0006B"}, d2 = {"Lcom/oplus/gallery/business_lib/selectionpage/SelectAlbumInputData;", "Landroid/os/Parcelable;", "Landroid/os/Bundle;", "createBundle", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "", "component1", "component2", "component3", "()Ljava/lang/Integer;", "component4", "component5", "component6", "component7", "component8", "", "component9", "title", "selectionDataId", "thumbnailType", "fromPath", "moveCount", "mediaType", "modelType", "modelBundle", "selectMulti", "copy", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;IILjava/lang/String;Landroid/os/Bundle;Z)Lcom/oplus/gallery/business_lib/selectionpage/SelectAlbumInputData;", "toString", "hashCode", "", "other", "equals", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "I", "getSelectionDataId", "()I", "setSelectionDataId", "(I)V", "Ljava/lang/Integer;", "getThumbnailType", "getFromPath", "getMoveCount", "getMediaType", "getModelType", "Landroid/os/Bundle;", "getModelBundle", "()Landroid/os/Bundle;", "setModelBundle", "(Landroid/os/Bundle;)V", "Z", "getSelectMulti", "()Z", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;IILjava/lang/String;Landroid/os/Bundle;Z)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SelectAlbumInputData implements Parcelable {
    public static final a CREATOR = new a();
    private final String fromPath;
    private final int mediaType;
    private Bundle modelBundle;
    private final String modelType;
    private final int moveCount;
    private final boolean selectMulti;
    private int selectionDataId;
    private final Integer thumbnailType;
    private final String title;

    /* compiled from: SelectAlbumInputData.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Parcelable.Creator<SelectAlbumInputData> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SelectAlbumInputData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SelectAlbumInputData(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SelectAlbumInputData[] newArray(int i) {
            return new SelectAlbumInputData[i];
        }
    }

    public SelectAlbumInputData(String str, int i, Integer num, String str2, int i2, int i3, String str3, Bundle bundle, boolean z) {
        Intrinsics.checkNotNullParameter(str2, "fromPath");
        Intrinsics.checkNotNullParameter(str3, "modelType");
        Intrinsics.checkNotNullParameter(bundle, "modelBundle");
        this.title = str;
        this.selectionDataId = i;
        this.thumbnailType = num;
        this.fromPath = str2;
        this.moveCount = i2;
        this.mediaType = i3;
        this.modelType = str3;
        this.modelBundle = bundle;
        this.selectMulti = z;
    }

    public static /* synthetic */ SelectAlbumInputData copy$default(SelectAlbumInputData selectAlbumInputData, String str, int i, Integer num, String str2, int i2, int i3, String str3, Bundle bundle, boolean z, int i4, Object obj) {
        String str4;
        int i5;
        Integer num2;
        String str5;
        int i6;
        int i7;
        String str6;
        Bundle bundle2;
        boolean z2;
        if ((i4 & 1) != 0) {
            str4 = selectAlbumInputData.title;
        } else {
            str4 = str;
        }
        if ((i4 & 2) != 0) {
            i5 = selectAlbumInputData.selectionDataId;
        } else {
            i5 = i;
        }
        if ((i4 & 4) != 0) {
            num2 = selectAlbumInputData.thumbnailType;
        } else {
            num2 = num;
        }
        if ((i4 & 8) != 0) {
            str5 = selectAlbumInputData.fromPath;
        } else {
            str5 = str2;
        }
        if ((i4 & 16) != 0) {
            i6 = selectAlbumInputData.moveCount;
        } else {
            i6 = i2;
        }
        if ((i4 & 32) != 0) {
            i7 = selectAlbumInputData.mediaType;
        } else {
            i7 = i3;
        }
        if ((i4 & 64) != 0) {
            str6 = selectAlbumInputData.modelType;
        } else {
            str6 = str3;
        }
        if ((i4 & 128) != 0) {
            bundle2 = selectAlbumInputData.modelBundle;
        } else {
            bundle2 = bundle;
        }
        if ((i4 & 256) != 0) {
            z2 = selectAlbumInputData.selectMulti;
        } else {
            z2 = z;
        }
        return selectAlbumInputData.copy(str4, i5, num2, str5, i6, i7, str6, bundle2, z2);
    }

    public final String component1() {
        return this.title;
    }

    public final int component2() {
        return this.selectionDataId;
    }

    public final Integer component3() {
        return this.thumbnailType;
    }

    public final String component4() {
        return this.fromPath;
    }

    public final int component5() {
        return this.moveCount;
    }

    public final int component6() {
        return this.mediaType;
    }

    public final String component7() {
        return this.modelType;
    }

    public final Bundle component8() {
        return this.modelBundle;
    }

    public final boolean component9() {
        return this.selectMulti;
    }

    public final SelectAlbumInputData copy(String str, int i, Integer num, String str2, int i2, int i3, String str3, Bundle bundle, boolean z) {
        Intrinsics.checkNotNullParameter(str2, "fromPath");
        Intrinsics.checkNotNullParameter(str3, "modelType");
        Intrinsics.checkNotNullParameter(bundle, "modelBundle");
        return new SelectAlbumInputData(str, i, num, str2, i2, i3, str3, bundle, z);
    }

    public final Bundle createBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("selectionAlbumData.key", this);
        return bundle;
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
        if (!(obj instanceof SelectAlbumInputData)) {
            return false;
        }
        SelectAlbumInputData selectAlbumInputData = (SelectAlbumInputData) obj;
        if (Intrinsics.areEqual(this.title, selectAlbumInputData.title) && this.selectionDataId == selectAlbumInputData.selectionDataId && Intrinsics.areEqual(this.thumbnailType, selectAlbumInputData.thumbnailType) && Intrinsics.areEqual(this.fromPath, selectAlbumInputData.fromPath) && this.moveCount == selectAlbumInputData.moveCount && this.mediaType == selectAlbumInputData.mediaType && Intrinsics.areEqual(this.modelType, selectAlbumInputData.modelType) && Intrinsics.areEqual(this.modelBundle, selectAlbumInputData.modelBundle) && this.selectMulti == selectAlbumInputData.selectMulti) {
            return true;
        }
        return false;
    }

    public final String getFromPath() {
        return this.fromPath;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final Bundle getModelBundle() {
        return this.modelBundle;
    }

    public final String getModelType() {
        return this.modelType;
    }

    public final int getMoveCount() {
        return this.moveCount;
    }

    public final boolean getSelectMulti() {
        return this.selectMulti;
    }

    public final int getSelectionDataId() {
        return this.selectionDataId;
    }

    public final Integer getThumbnailType() {
        return this.thumbnailType;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        String str = this.title;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a2 = l65.a(this.selectionDataId, i * 31, 31);
        Integer num = this.thumbnailType;
        if (num != null) {
            i2 = num.hashCode();
        }
        return Boolean.hashCode(this.selectMulti) + ((this.modelBundle.hashCode() + nl.b(this.modelType, l65.a(this.mediaType, l65.a(this.moveCount, nl.b(this.fromPath, (a2 + i2) * 31, 31), 31), 31), 31)) * 31);
    }

    public final void setModelBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        this.modelBundle = bundle;
    }

    public final void setSelectionDataId(int i) {
        this.selectionDataId = i;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("SelectAlbumInputData(title=");
        sb.append(this.title);
        sb.append(", selectionDataId=");
        sb.append(this.selectionDataId);
        sb.append(", thumbnailType=");
        sb.append(this.thumbnailType);
        sb.append(", fromPath=");
        sb.append(this.fromPath);
        sb.append(", moveCount=");
        sb.append(this.moveCount);
        sb.append(", mediaType=");
        sb.append(this.mediaType);
        sb.append(", modelType=");
        sb.append(this.modelType);
        sb.append(", modelBundle=");
        sb.append(this.modelBundle);
        sb.append(", selectMulti=");
        return lg2.c(sb, this.selectMulti, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.title);
        parcel.writeInt(this.selectionDataId);
        parcel.writeValue(this.thumbnailType);
        parcel.writeString(this.fromPath);
        parcel.writeInt(this.moveCount);
        parcel.writeInt(this.mediaType);
        parcel.writeString(this.modelType);
        parcel.writeBundle(this.modelBundle);
        parcel.writeBoolean(this.selectMulti);
    }

    public /* synthetic */ SelectAlbumInputData(String str, int i, Integer num, String str2, int i2, int i3, String str3, Bundle bundle, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : str, (i4 & 2) != 0 ? -1 : i, (i4 & 4) != 0 ? null : num, str2, i2, (i4 & 32) != 0 ? 0 : i3, (i4 & 64) != 0 ? "/Local/AllSelectableSet" : str3, (i4 & 128) != 0 ? BundleKt.bundleOf(TuplesKt.to(RequestParamConstant.RSP_KEY_MODE, 3)) : bundle, (i4 & 256) != 0 ? false : z);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SelectAlbumInputData(android.os.Parcel r12) {
        /*
            r11 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r2 = r12.readString()
            int r3 = r12.readInt()
            java.lang.Class r0 = java.lang.Integer.TYPE
            java.lang.ClassLoader r0 = r0.getClassLoader()
            java.lang.Object r0 = r12.readValue(r0)
            boolean r1 = r0 instanceof java.lang.Integer
            if (r1 == 0) goto L_0x001f
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L_0x0020
        L_0x001f:
            r0 = 0
        L_0x0020:
            r4 = r0
            java.lang.String r0 = r12.readString()
            if (r0 != 0) goto L_0x0029
            java.lang.String r0 = ""
        L_0x0029:
            r5 = r0
            int r6 = r12.readInt()
            int r7 = r12.readInt()
            java.lang.String r0 = r12.readString()
            if (r0 != 0) goto L_0x003a
            java.lang.String r0 = "/Local/AllSelectableSet"
        L_0x003a:
            r8 = r0
            java.lang.Class<android.os.Bundle> r0 = android.os.Bundle.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Bundle r0 = r12.readBundle(r0)
            if (r0 != 0) goto L_0x005a
            r0 = 3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "mode"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0}
            android.os.Bundle r0 = androidx.core.os.BundleKt.bundleOf(r0)
        L_0x005a:
            r9 = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            boolean r10 = r12.readBoolean()
            r1 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.selectionpage.SelectAlbumInputData.<init>(android.os.Parcel):void");
    }
}
