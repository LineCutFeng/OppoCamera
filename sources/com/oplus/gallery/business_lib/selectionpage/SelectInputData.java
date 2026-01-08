package com.oplus.gallery.business_lib.selectionpage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.IntRange;
import androidx.annotation.StringRes;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.u8b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectInputData.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b.\n\u0002\u0010\u0000\n\u0002\b1\b\b\u0018\u0000 x2\u00020\u0001:\u0001yB\u0002\b\u0007\u0012\b\b\u0002\u0010*\u001a\u00020\u0006\u0012\b\b\u0002\u0010+\u001a\u00020\f\u0012\b\b\u0002\u0010,\u001a\u00020\f\u0012\b\b\u0002\u0010-\u001a\u00020\u0006\u0012\b\b\u0003\u0010.\u001a\u00020\u0006\u0012\b\b\u0003\u0010/\u001a\u00020\u0006\u0012\b\b\u0003\u00100\u001a\u00020\u0006\u0012\b\b\u0003\u00101\u001a\u00020\u0006\u0012\b\b\u0003\u00102\u001a\u00020\u0006\u0012\b\b\u0002\u00103\u001a\u00020\u0006\u0012\b\b\u0003\u00104\u001a\u00020\u0016\u0012\b\b\u0003\u00105\u001a\u00020\u0016\u0012\b\b\u0003\u00106\u001a\u00020\u0016\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u00108\u001a\u00020\u0006\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010:\u001a\u00020\u001a\u0012\b\b\u0002\u0010;\u001a\u00020\u0002\u0012\b\b\u0002\u0010<\u001a\u00020\u001a\u0012\b\b\u0002\u0010=\u001a\u00020\u0002\u0012\b\b\u0002\u0010>\u001a\u00020\u001a\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010@\u001a\u00020\f\u0012\b\b\u0003\u0010A\u001a\u00020\u0016\u0012\b\b\u0003\u0010B\u001a\u00020\u0016\u0012\b\b\u0002\u0010C\u001a\u00020\f\u0012\b\b\u0002\u0010D\u001a\u00020\f¢\u0006\u0004\bu\u0010vB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\bu\u0010wJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\t\u0010\u000b\u001a\u00020\u0006HÆ\u0003J\t\u0010\r\u001a\u00020\fHÆ\u0003J\t\u0010\u000e\u001a\u00020\fHÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0016HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0016HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0016HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u001f\u001a\u00020\u001aHÆ\u0003J\t\u0010 \u001a\u00020\u0002HÆ\u0003J\t\u0010!\u001a\u00020\u001aHÆ\u0003J\t\u0010\"\u001a\u00020\u0002HÆ\u0003J\t\u0010#\u001a\u00020\u001aHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\t\u0010&\u001a\u00020\u0016HÆ\u0003J\t\u0010'\u001a\u00020\u0016HÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J¤\u0002\u0010E\u001a\u00020\u00002\b\b\u0002\u0010*\u001a\u00020\u00062\b\b\u0002\u0010+\u001a\u00020\f2\b\b\u0002\u0010,\u001a\u00020\f2\b\b\u0002\u0010-\u001a\u00020\u00062\b\b\u0003\u0010.\u001a\u00020\u00062\b\b\u0003\u0010/\u001a\u00020\u00062\b\b\u0003\u00100\u001a\u00020\u00062\b\b\u0003\u00101\u001a\u00020\u00062\b\b\u0003\u00102\u001a\u00020\u00062\b\b\u0002\u00103\u001a\u00020\u00062\b\b\u0003\u00104\u001a\u00020\u00162\b\b\u0003\u00105\u001a\u00020\u00162\b\b\u0003\u00106\u001a\u00020\u00162\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u00108\u001a\u00020\u00062\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010:\u001a\u00020\u001a2\b\b\u0002\u0010;\u001a\u00020\u00022\b\b\u0002\u0010<\u001a\u00020\u001a2\b\b\u0002\u0010=\u001a\u00020\u00022\b\b\u0002\u0010>\u001a\u00020\u001a2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010@\u001a\u00020\f2\b\b\u0003\u0010A\u001a\u00020\u00162\b\b\u0003\u0010B\u001a\u00020\u00162\b\b\u0002\u0010C\u001a\u00020\f2\b\b\u0002\u0010D\u001a\u00020\fHÆ\u0001¢\u0006\u0004\bE\u0010FJ\t\u0010G\u001a\u00020\u001aHÖ\u0001J\t\u0010H\u001a\u00020\u0006HÖ\u0001J\u0013\u0010K\u001a\u00020\f2\b\u0010J\u001a\u0004\u0018\u00010IHÖ\u0003R\u0017\u0010*\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010+\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b+\u0010O\u001a\u0004\bP\u0010QR\u0017\u0010,\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b,\u0010O\u001a\u0004\bR\u0010QR\u0017\u0010-\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010L\u001a\u0004\bS\u0010NR\u0017\u0010.\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010L\u001a\u0004\bT\u0010NR\u0017\u0010/\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u0010L\u001a\u0004\bU\u0010NR\u0017\u00100\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b0\u0010L\u001a\u0004\bV\u0010NR\u0017\u00101\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u0010L\u001a\u0004\bW\u0010NR\u0017\u00102\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b2\u0010L\u001a\u0004\bX\u0010NR\u0017\u00103\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b3\u0010L\u001a\u0004\bY\u0010NR\u0017\u00104\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b4\u0010Z\u001a\u0004\b[\u0010\\R\u0017\u00105\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b5\u0010Z\u001a\u0004\b]\u0010\\R\u0017\u00106\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b6\u0010Z\u001a\u0004\b^\u0010\\R\u0019\u00107\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b7\u0010_\u001a\u0004\b`\u0010aR\"\u00108\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b8\u0010L\u001a\u0004\bb\u0010N\"\u0004\bc\u0010dR\u0019\u00109\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b9\u0010e\u001a\u0004\bf\u0010\u001eR\u0017\u0010:\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b:\u0010_\u001a\u0004\bg\u0010aR\u0017\u0010;\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u0010h\u001a\u0004\bi\u0010jR\u0017\u0010<\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b<\u0010_\u001a\u0004\bk\u0010aR\"\u0010=\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b=\u0010h\u001a\u0004\bl\u0010j\"\u0004\bm\u0010nR\u0017\u0010>\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b>\u0010_\u001a\u0004\bo\u0010aR\u0019\u0010?\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b?\u0010_\u001a\u0004\bp\u0010aR\u0017\u0010@\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b@\u0010O\u001a\u0004\bq\u0010QR\u0017\u0010A\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bA\u0010Z\u001a\u0004\br\u0010\\R\u0017\u0010B\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bB\u0010Z\u001a\u0004\bs\u0010\\R\u0017\u0010C\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bC\u0010O\u001a\u0004\bC\u0010QR\u0017\u0010D\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bD\u0010O\u001a\u0004\bt\u0010Q¨\u0006z"}, d2 = {"Lcom/oplus/gallery/business_lib/selectionpage/SelectInputData;", "Landroid/os/Parcelable;", "Landroid/os/Bundle;", "createBundle", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "component1", "", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "", "component11", "component12", "component13", "", "component14", "component15", "component16", "()Ljava/lang/Integer;", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "selectMode", "selectMulti", "canShowChecked", "selectType", "countAtLeast", "countAtMost", "countAtLeastHintResId", "countAtMostHintResId", "minVideoDurationHintResId", "placeHolderResId", "maxSizeLimit", "imageMaxSizeLimit", "videoMaxSizeLimit", "title", "selectionDataId", "thumbnailType", "selectionModelType", "selectionModelBundle", "modelType", "modelBundle", "fromWhere", "pathStr", "filterLocalFile", "minVideoDuration", "maxOliveDuration", "isForceDarkTheme", "finishPreviewPageWhenDestroy", "copy", "(IZZIIIIIIIJJJLjava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;ZJJZZ)Lcom/oplus/gallery/business_lib/selectionpage/SelectInputData;", "toString", "hashCode", "", "other", "equals", "I", "getSelectMode", "()I", "Z", "getSelectMulti", "()Z", "getCanShowChecked", "getSelectType", "getCountAtLeast", "getCountAtMost", "getCountAtLeastHintResId", "getCountAtMostHintResId", "getMinVideoDurationHintResId", "getPlaceHolderResId", "J", "getMaxSizeLimit", "()J", "getImageMaxSizeLimit", "getVideoMaxSizeLimit", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSelectionDataId", "setSelectionDataId", "(I)V", "Ljava/lang/Integer;", "getThumbnailType", "getSelectionModelType", "Landroid/os/Bundle;", "getSelectionModelBundle", "()Landroid/os/Bundle;", "getModelType", "getModelBundle", "setModelBundle", "(Landroid/os/Bundle;)V", "getFromWhere", "getPathStr", "getFilterLocalFile", "getMinVideoDuration", "getMaxOliveDuration", "getFinishPreviewPageWhenDestroy", "<init>", "(IZZIIIIIIIJJJLjava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;ZJJZZ)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SelectInputData implements Parcelable {
    public static final a CREATOR = new a();
    private final boolean canShowChecked;
    private final int countAtLeast;
    private final int countAtLeastHintResId;
    private final int countAtMost;
    private final int countAtMostHintResId;
    private final boolean filterLocalFile;
    private final boolean finishPreviewPageWhenDestroy;
    private final String fromWhere;
    private final long imageMaxSizeLimit;
    private final boolean isForceDarkTheme;
    private final long maxOliveDuration;
    private final long maxSizeLimit;
    private final long minVideoDuration;
    private final int minVideoDurationHintResId;
    private Bundle modelBundle;
    private final String modelType;
    private final String pathStr;
    private final int placeHolderResId;
    private final int selectMode;
    private final boolean selectMulti;
    private final int selectType;
    private int selectionDataId;
    private final Bundle selectionModelBundle;
    private final String selectionModelType;
    private final Integer thumbnailType;
    private final String title;
    private final long videoMaxSizeLimit;

    /* compiled from: SelectInputData.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Parcelable.Creator<SelectInputData> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SelectInputData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SelectInputData(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final SelectInputData[] newArray(int i) {
            return new SelectInputData[i];
        }
    }

    @JvmOverloads
    public SelectInputData() {
        this(0, false, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134217727, null);
    }

    public final int component1() {
        return this.selectMode;
    }

    public final int component10() {
        return this.placeHolderResId;
    }

    public final long component11() {
        return this.maxSizeLimit;
    }

    public final long component12() {
        return this.imageMaxSizeLimit;
    }

    public final long component13() {
        return this.videoMaxSizeLimit;
    }

    public final String component14() {
        return this.title;
    }

    public final int component15() {
        return this.selectionDataId;
    }

    public final Integer component16() {
        return this.thumbnailType;
    }

    public final String component17() {
        return this.selectionModelType;
    }

    public final Bundle component18() {
        return this.selectionModelBundle;
    }

    public final String component19() {
        return this.modelType;
    }

    public final boolean component2() {
        return this.selectMulti;
    }

    public final Bundle component20() {
        return this.modelBundle;
    }

    public final String component21() {
        return this.fromWhere;
    }

    public final String component22() {
        return this.pathStr;
    }

    public final boolean component23() {
        return this.filterLocalFile;
    }

    public final long component24() {
        return this.minVideoDuration;
    }

    public final long component25() {
        return this.maxOliveDuration;
    }

    public final boolean component26() {
        return this.isForceDarkTheme;
    }

    public final boolean component27() {
        return this.finishPreviewPageWhenDestroy;
    }

    public final boolean component3() {
        return this.canShowChecked;
    }

    public final int component4() {
        return this.selectType;
    }

    public final int component5() {
        return this.countAtLeast;
    }

    public final int component6() {
        return this.countAtMost;
    }

    public final int component7() {
        return this.countAtLeastHintResId;
    }

    public final int component8() {
        return this.countAtMostHintResId;
    }

    public final int component9() {
        return this.minVideoDurationHintResId;
    }

    public final SelectInputData copy(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3, String str, int i9, Integer num, String str2, Bundle bundle, String str3, Bundle bundle2, String str4, String str5, boolean z3, @IntRange(from = 0) long j4, @IntRange(from = 0) long j5, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(str2, "selectionModelType");
        Intrinsics.checkNotNullParameter(bundle, "selectionModelBundle");
        Intrinsics.checkNotNullParameter(str3, "modelType");
        Intrinsics.checkNotNullParameter(bundle2, "modelBundle");
        Intrinsics.checkNotNullParameter(str4, "fromWhere");
        return new SelectInputData(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, j3, str, i9, num, str2, bundle, str3, bundle2, str4, str5, z3, j4, j5, z4, z5);
    }

    public final Bundle createBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("selectionData.key", this);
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
        if (!(obj instanceof SelectInputData)) {
            return false;
        }
        SelectInputData selectInputData = (SelectInputData) obj;
        if (this.selectMode == selectInputData.selectMode && this.selectMulti == selectInputData.selectMulti && this.canShowChecked == selectInputData.canShowChecked && this.selectType == selectInputData.selectType && this.countAtLeast == selectInputData.countAtLeast && this.countAtMost == selectInputData.countAtMost && this.countAtLeastHintResId == selectInputData.countAtLeastHintResId && this.countAtMostHintResId == selectInputData.countAtMostHintResId && this.minVideoDurationHintResId == selectInputData.minVideoDurationHintResId && this.placeHolderResId == selectInputData.placeHolderResId && this.maxSizeLimit == selectInputData.maxSizeLimit && this.imageMaxSizeLimit == selectInputData.imageMaxSizeLimit && this.videoMaxSizeLimit == selectInputData.videoMaxSizeLimit && Intrinsics.areEqual(this.title, selectInputData.title) && this.selectionDataId == selectInputData.selectionDataId && Intrinsics.areEqual(this.thumbnailType, selectInputData.thumbnailType) && Intrinsics.areEqual(this.selectionModelType, selectInputData.selectionModelType) && Intrinsics.areEqual(this.selectionModelBundle, selectInputData.selectionModelBundle) && Intrinsics.areEqual(this.modelType, selectInputData.modelType) && Intrinsics.areEqual(this.modelBundle, selectInputData.modelBundle) && Intrinsics.areEqual(this.fromWhere, selectInputData.fromWhere) && Intrinsics.areEqual(this.pathStr, selectInputData.pathStr) && this.filterLocalFile == selectInputData.filterLocalFile && this.minVideoDuration == selectInputData.minVideoDuration && this.maxOliveDuration == selectInputData.maxOliveDuration && this.isForceDarkTheme == selectInputData.isForceDarkTheme && this.finishPreviewPageWhenDestroy == selectInputData.finishPreviewPageWhenDestroy) {
            return true;
        }
        return false;
    }

    public final boolean getCanShowChecked() {
        return this.canShowChecked;
    }

    public final int getCountAtLeast() {
        return this.countAtLeast;
    }

    public final int getCountAtLeastHintResId() {
        return this.countAtLeastHintResId;
    }

    public final int getCountAtMost() {
        return this.countAtMost;
    }

    public final int getCountAtMostHintResId() {
        return this.countAtMostHintResId;
    }

    public final boolean getFilterLocalFile() {
        return this.filterLocalFile;
    }

    public final boolean getFinishPreviewPageWhenDestroy() {
        return this.finishPreviewPageWhenDestroy;
    }

    public final String getFromWhere() {
        return this.fromWhere;
    }

    public final long getImageMaxSizeLimit() {
        return this.imageMaxSizeLimit;
    }

    public final long getMaxOliveDuration() {
        return this.maxOliveDuration;
    }

    public final long getMaxSizeLimit() {
        return this.maxSizeLimit;
    }

    public final long getMinVideoDuration() {
        return this.minVideoDuration;
    }

    public final int getMinVideoDurationHintResId() {
        return this.minVideoDurationHintResId;
    }

    public final Bundle getModelBundle() {
        return this.modelBundle;
    }

    public final String getModelType() {
        return this.modelType;
    }

    public final String getPathStr() {
        return this.pathStr;
    }

    public final int getPlaceHolderResId() {
        return this.placeHolderResId;
    }

    public final int getSelectMode() {
        return this.selectMode;
    }

    public final boolean getSelectMulti() {
        return this.selectMulti;
    }

    public final int getSelectType() {
        return this.selectType;
    }

    public final int getSelectionDataId() {
        return this.selectionDataId;
    }

    public final Bundle getSelectionModelBundle() {
        return this.selectionModelBundle;
    }

    public final String getSelectionModelType() {
        return this.selectionModelType;
    }

    public final Integer getThumbnailType() {
        return this.thumbnailType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getVideoMaxSizeLimit() {
        return this.videoMaxSizeLimit;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int a2 = u8b.a(this.videoMaxSizeLimit, u8b.a(this.imageMaxSizeLimit, u8b.a(this.maxSizeLimit, l65.a(this.placeHolderResId, l65.a(this.minVideoDurationHintResId, l65.a(this.countAtMostHintResId, l65.a(this.countAtLeastHintResId, l65.a(this.countAtMost, l65.a(this.countAtLeast, l65.a(this.selectType, rd5.a(this.canShowChecked, rd5.a(this.selectMulti, Integer.hashCode(this.selectMode) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        String str = this.title;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a3 = l65.a(this.selectionDataId, (a2 + i) * 31, 31);
        Integer num = this.thumbnailType;
        if (num == null) {
            i2 = 0;
        } else {
            i2 = num.hashCode();
        }
        int b = nl.b(this.fromWhere, (this.modelBundle.hashCode() + nl.b(this.modelType, (this.selectionModelBundle.hashCode() + nl.b(this.selectionModelType, (a3 + i2) * 31, 31)) * 31, 31)) * 31, 31);
        String str2 = this.pathStr;
        if (str2 != null) {
            i3 = str2.hashCode();
        }
        return Boolean.hashCode(this.finishPreviewPageWhenDestroy) + rd5.a(this.isForceDarkTheme, u8b.a(this.maxOliveDuration, u8b.a(this.minVideoDuration, rd5.a(this.filterLocalFile, (b + i3) * 31, 31), 31), 31), 31);
    }

    public final boolean isForceDarkTheme() {
        return this.isForceDarkTheme;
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
        StringBuilder sb = new StringBuilder("SelectInputData(selectMode=");
        sb.append(this.selectMode);
        sb.append(", selectMulti=");
        sb.append(this.selectMulti);
        sb.append(", canShowChecked=");
        sb.append(this.canShowChecked);
        sb.append(", selectType=");
        sb.append(this.selectType);
        sb.append(", countAtLeast=");
        sb.append(this.countAtLeast);
        sb.append(", countAtMost=");
        sb.append(this.countAtMost);
        sb.append(", countAtLeastHintResId=");
        sb.append(this.countAtLeastHintResId);
        sb.append(", countAtMostHintResId=");
        sb.append(this.countAtMostHintResId);
        sb.append(", minVideoDurationHintResId=");
        sb.append(this.minVideoDurationHintResId);
        sb.append(", placeHolderResId=");
        sb.append(this.placeHolderResId);
        sb.append(", maxSizeLimit=");
        sb.append(this.maxSizeLimit);
        sb.append(", imageMaxSizeLimit=");
        sb.append(this.imageMaxSizeLimit);
        sb.append(", videoMaxSizeLimit=");
        sb.append(this.videoMaxSizeLimit);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", selectionDataId=");
        sb.append(this.selectionDataId);
        sb.append(", thumbnailType=");
        sb.append(this.thumbnailType);
        sb.append(", selectionModelType=");
        sb.append(this.selectionModelType);
        sb.append(", selectionModelBundle=");
        sb.append(this.selectionModelBundle);
        sb.append(", modelType=");
        sb.append(this.modelType);
        sb.append(", modelBundle=");
        sb.append(this.modelBundle);
        sb.append(", fromWhere=");
        sb.append(this.fromWhere);
        sb.append(", pathStr=");
        sb.append(this.pathStr);
        sb.append(", filterLocalFile=");
        sb.append(this.filterLocalFile);
        sb.append(", minVideoDuration=");
        sb.append(this.minVideoDuration);
        sb.append(", maxOliveDuration=");
        sb.append(this.maxOliveDuration);
        sb.append(", isForceDarkTheme=");
        sb.append(this.isForceDarkTheme);
        sb.append(", finishPreviewPageWhenDestroy=");
        return lg2.c(sb, this.finishPreviewPageWhenDestroy, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.selectMode);
        parcel.writeByte(this.selectMulti ? (byte) 1 : 0);
        parcel.writeByte(this.canShowChecked ? (byte) 1 : 0);
        parcel.writeInt(this.selectType);
        parcel.writeInt(this.countAtLeast);
        parcel.writeInt(this.countAtMost);
        parcel.writeInt(this.countAtLeastHintResId);
        parcel.writeInt(this.countAtMostHintResId);
        parcel.writeInt(this.placeHolderResId);
        parcel.writeInt(this.minVideoDurationHintResId);
        parcel.writeLong(this.maxSizeLimit);
        parcel.writeLong(this.imageMaxSizeLimit);
        parcel.writeLong(this.videoMaxSizeLimit);
        parcel.writeString(this.title);
        parcel.writeInt(this.selectionDataId);
        parcel.writeValue(this.thumbnailType);
        parcel.writeString(this.selectionModelType);
        parcel.writeBundle(this.selectionModelBundle);
        parcel.writeString(this.modelType);
        parcel.writeBundle(this.modelBundle);
        parcel.writeString(this.fromWhere);
        parcel.writeString(this.pathStr);
        parcel.writeByte(this.filterLocalFile ? (byte) 1 : 0);
        parcel.writeLong(this.minVideoDuration);
        parcel.writeLong(this.maxOliveDuration);
        parcel.writeByte(this.isForceDarkTheme ? (byte) 1 : 0);
        parcel.writeByte(this.finishPreviewPageWhenDestroy ? (byte) 1 : 0);
    }

    @JvmOverloads
    public SelectInputData(int i) {
        this(i, false, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134217726, null);
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z) {
        this(i, z, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134217724, null);
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2) {
        this(i, z, z2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134217720, null);
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2) {
        this(i, z, z2, i2, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134217712, null);
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3) {
        this(i, z, z2, i2, i3, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134217696, null);
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4) {
        this(i, z, z2, i2, i3, i4, 0, 0, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134217664, null);
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5) {
        this(i, z, z2, i2, i3, i4, i5, 0, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134217600, null);
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6) {
        this(i, z, z2, i2, i3, i4, i5, i6, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134217472, null);
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, 0, 0, 0, 0, null, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134217216, null);
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, 0, 0, 0, null, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134216704, null);
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, 0, 0, null, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134215680, null);
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, 0, null, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134213632, null);
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, j3, null, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134209536, null);
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3, String str) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, j3, str, 0, null, null, null, null, null, null, null, false, 0, 0, false, false, 134201344, null);
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3, String str, int i9) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, j3, str, i9, null, null, null, null, null, null, null, false, 0, 0, false, false, 134184960, null);
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3, String str, int i9, Integer num) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, j3, str, i9, num, null, null, null, null, null, null, false, 0, 0, false, false, 134152192, null);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3, String str, int i9, Integer num, String str2) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, j3, str, i9, num, str2, null, null, null, null, null, false, 0, 0, false, false, 134086656, null);
        Intrinsics.checkNotNullParameter(str2, "selectionModelType");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3, String str, int i9, Integer num, String str2, Bundle bundle) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, j3, str, i9, num, str2, bundle, null, null, null, null, false, 0, 0, false, false, 133955584, null);
        Intrinsics.checkNotNullParameter(str2, "selectionModelType");
        Intrinsics.checkNotNullParameter(bundle, "selectionModelBundle");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3, String str, int i9, Integer num, String str2, Bundle bundle, String str3) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, j3, str, i9, num, str2, bundle, str3, null, null, null, false, 0, 0, false, false, 133693440, null);
        Intrinsics.checkNotNullParameter(str2, "selectionModelType");
        Intrinsics.checkNotNullParameter(bundle, "selectionModelBundle");
        Intrinsics.checkNotNullParameter(str3, "modelType");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3, String str, int i9, Integer num, String str2, Bundle bundle, String str3, Bundle bundle2) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, j3, str, i9, num, str2, bundle, str3, bundle2, null, null, false, 0, 0, false, false, 133169152, null);
        Intrinsics.checkNotNullParameter(str2, "selectionModelType");
        Intrinsics.checkNotNullParameter(bundle, "selectionModelBundle");
        Intrinsics.checkNotNullParameter(str3, "modelType");
        Intrinsics.checkNotNullParameter(bundle2, "modelBundle");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3, String str, int i9, Integer num, String str2, Bundle bundle, String str3, Bundle bundle2, String str4) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, j3, str, i9, num, str2, bundle, str3, bundle2, str4, null, false, 0, 0, false, false, 132120576, null);
        Intrinsics.checkNotNullParameter(str2, "selectionModelType");
        Intrinsics.checkNotNullParameter(bundle, "selectionModelBundle");
        Intrinsics.checkNotNullParameter(str3, "modelType");
        Intrinsics.checkNotNullParameter(bundle2, "modelBundle");
        Intrinsics.checkNotNullParameter(str4, "fromWhere");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3, String str, int i9, Integer num, String str2, Bundle bundle, String str3, Bundle bundle2, String str4, String str5) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, j3, str, i9, num, str2, bundle, str3, bundle2, str4, str5, false, 0, 0, false, false, 130023424, null);
        Intrinsics.checkNotNullParameter(str2, "selectionModelType");
        Intrinsics.checkNotNullParameter(bundle, "selectionModelBundle");
        Intrinsics.checkNotNullParameter(str3, "modelType");
        Intrinsics.checkNotNullParameter(bundle2, "modelBundle");
        Intrinsics.checkNotNullParameter(str4, "fromWhere");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3, String str, int i9, Integer num, String str2, Bundle bundle, String str3, Bundle bundle2, String str4, String str5, boolean z3) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, j3, str, i9, num, str2, bundle, str3, bundle2, str4, str5, z3, 0, 0, false, false, 125829120, null);
        Intrinsics.checkNotNullParameter(str2, "selectionModelType");
        Intrinsics.checkNotNullParameter(bundle, "selectionModelBundle");
        Intrinsics.checkNotNullParameter(str3, "modelType");
        Intrinsics.checkNotNullParameter(bundle2, "modelBundle");
        Intrinsics.checkNotNullParameter(str4, "fromWhere");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3, String str, int i9, Integer num, String str2, Bundle bundle, String str3, Bundle bundle2, String str4, String str5, boolean z3, @IntRange(from = 0) long j4) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, j3, str, i9, num, str2, bundle, str3, bundle2, str4, str5, z3, j4, 0, false, false, 117440512, null);
        Intrinsics.checkNotNullParameter(str2, "selectionModelType");
        Intrinsics.checkNotNullParameter(bundle, "selectionModelBundle");
        Intrinsics.checkNotNullParameter(str3, "modelType");
        Intrinsics.checkNotNullParameter(bundle2, "modelBundle");
        Intrinsics.checkNotNullParameter(str4, "fromWhere");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3, String str, int i9, Integer num, String str2, Bundle bundle, String str3, Bundle bundle2, String str4, String str5, boolean z3, @IntRange(from = 0) long j4, @IntRange(from = 0) long j5) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, j3, str, i9, num, str2, bundle, str3, bundle2, str4, str5, z3, j4, j5, false, false, 100663296, null);
        Intrinsics.checkNotNullParameter(str2, "selectionModelType");
        Intrinsics.checkNotNullParameter(bundle, "selectionModelBundle");
        Intrinsics.checkNotNullParameter(str3, "modelType");
        Intrinsics.checkNotNullParameter(bundle2, "modelBundle");
        Intrinsics.checkNotNullParameter(str4, "fromWhere");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3, String str, int i9, Integer num, String str2, Bundle bundle, String str3, Bundle bundle2, String str4, String str5, boolean z3, @IntRange(from = 0) long j4, @IntRange(from = 0) long j5, boolean z4) {
        this(i, z, z2, i2, i3, i4, i5, i6, i7, i8, j, j2, j3, str, i9, num, str2, bundle, str3, bundle2, str4, str5, z3, j4, j5, z4, false, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL, null);
        Intrinsics.checkNotNullParameter(str2, "selectionModelType");
        Intrinsics.checkNotNullParameter(bundle, "selectionModelBundle");
        Intrinsics.checkNotNullParameter(str3, "modelType");
        Intrinsics.checkNotNullParameter(bundle2, "modelBundle");
        Intrinsics.checkNotNullParameter(str4, "fromWhere");
    }

    @JvmOverloads
    public SelectInputData(int i, boolean z, boolean z2, int i2, @IntRange(from = 1, to = 2147483647L) int i3, @IntRange(from = 1, to = 2147483647L) int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, @IntRange(from = 0, to = 1099511627776L) long j, @IntRange(from = 0, to = 1099511627776L) long j2, @IntRange(from = 0, to = 1099511627776L) long j3, String str, int i9, Integer num, String str2, Bundle bundle, String str3, Bundle bundle2, String str4, String str5, boolean z3, @IntRange(from = 0) long j4, @IntRange(from = 0) long j5, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(str2, "selectionModelType");
        Intrinsics.checkNotNullParameter(bundle, "selectionModelBundle");
        Intrinsics.checkNotNullParameter(str3, "modelType");
        Intrinsics.checkNotNullParameter(bundle2, "modelBundle");
        Intrinsics.checkNotNullParameter(str4, "fromWhere");
        this.selectMode = i;
        this.selectMulti = z;
        this.canShowChecked = z2;
        this.selectType = i2;
        this.countAtLeast = i3;
        this.countAtMost = i4;
        this.countAtLeastHintResId = i5;
        this.countAtMostHintResId = i6;
        this.minVideoDurationHintResId = i7;
        this.placeHolderResId = i8;
        this.maxSizeLimit = j;
        this.imageMaxSizeLimit = j2;
        this.videoMaxSizeLimit = j3;
        this.title = str;
        this.selectionDataId = i9;
        this.thumbnailType = num;
        this.selectionModelType = str2;
        this.selectionModelBundle = bundle;
        this.modelType = str3;
        this.modelBundle = bundle2;
        this.fromWhere = str4;
        this.pathStr = str5;
        this.filterLocalFile = z3;
        this.minVideoDuration = j4;
        this.maxOliveDuration = j5;
        this.isForceDarkTheme = z4;
        this.finishPreviewPageWhenDestroy = z5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ SelectInputData(int r34, boolean r35, boolean r36, int r37, int r38, int r39, int r40, int r41, int r42, int r43, long r44, long r46, long r48, java.lang.String r50, int r51, java.lang.Integer r52, java.lang.String r53, android.os.Bundle r54, java.lang.String r55, android.os.Bundle r56, java.lang.String r57, java.lang.String r58, boolean r59, long r60, long r62, boolean r64, boolean r65, int r66, kotlin.jvm.internal.DefaultConstructorMarker r67) {
        /*
        // Method dump skipped, instructions count: 328
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.selectionpage.SelectInputData.<init>(int, boolean, boolean, int, int, int, int, int, int, int, long, long, long, java.lang.String, int, java.lang.Integer, java.lang.String, android.os.Bundle, java.lang.String, android.os.Bundle, java.lang.String, java.lang.String, boolean, long, long, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SelectInputData(android.os.Parcel r37) {
        /*
            r36 = this;
            r0 = r37
            java.lang.String r1 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            int r3 = r37.readInt()
            byte r1 = r37.readByte()
            if (r1 == 0) goto L_0x0014
            r1 = 1
            goto L_0x0015
        L_0x0014:
            r1 = 0
        L_0x0015:
            byte r5 = r37.readByte()
            if (r5 == 0) goto L_0x001d
            r5 = 1
            goto L_0x001e
        L_0x001d:
            r5 = 0
        L_0x001e:
            int r6 = r37.readInt()
            int r7 = r37.readInt()
            int r8 = r37.readInt()
            int r9 = r37.readInt()
            int r10 = r37.readInt()
            int r11 = r37.readInt()
            int r12 = r37.readInt()
            long r13 = r37.readLong()
            long r15 = r37.readLong()
            long r17 = r37.readLong()
            java.lang.String r19 = r37.readString()
            int r20 = r37.readInt()
            java.lang.Class r21 = java.lang.Integer.TYPE
            java.lang.ClassLoader r2 = r21.getClassLoader()
            java.lang.Object r2 = r0.readValue(r2)
            boolean r4 = r2 instanceof java.lang.Integer
            if (r4 == 0) goto L_0x005f
            java.lang.Integer r2 = (java.lang.Integer) r2
            goto L_0x0060
        L_0x005f:
            r2 = 0
        L_0x0060:
            r23 = r2
            java.lang.String r2 = r37.readString()
            java.lang.String r4 = "/Local/LocalAlbum"
            if (r2 != 0) goto L_0x006d
            r24 = r4
            goto L_0x006f
        L_0x006d:
            r24 = r2
        L_0x006f:
            java.lang.Class<android.os.Bundle> r2 = android.os.Bundle.class
            r25 = r4
            java.lang.ClassLoader r4 = r2.getClassLoader()
            android.os.Bundle r4 = r0.readBundle(r4)
            if (r4 != 0) goto L_0x0081
            android.os.Bundle r4 = androidx.core.os.BundleKt.bundleOf()
        L_0x0081:
            r26 = r4
            kotlin.jvm.internal.Intrinsics.checkNotNull(r26)
            java.lang.String r4 = r37.readString()
            if (r4 != 0) goto L_0x008d
            goto L_0x008f
        L_0x008d:
            r25 = r4
        L_0x008f:
            java.lang.ClassLoader r2 = r2.getClassLoader()
            android.os.Bundle r2 = r0.readBundle(r2)
            if (r2 != 0) goto L_0x009d
            android.os.Bundle r2 = androidx.core.os.BundleKt.bundleOf()
        L_0x009d:
            r27 = r2
            kotlin.jvm.internal.Intrinsics.checkNotNull(r27)
            java.lang.String r2 = r37.readString()
            if (r2 != 0) goto L_0x00aa
            java.lang.String r2 = "from_gallery"
        L_0x00aa:
            r28 = r2
            java.lang.String r29 = r37.readString()
            byte r2 = r37.readByte()
            if (r2 == 0) goto L_0x00b9
            r30 = 1
            goto L_0x00bb
        L_0x00b9:
            r30 = 0
        L_0x00bb:
            long r31 = r37.readLong()
            long r33 = r37.readLong()
            byte r2 = r37.readByte()
            if (r2 == 0) goto L_0x00cc
            r35 = 1
            goto L_0x00ce
        L_0x00cc:
            r35 = 0
        L_0x00ce:
            byte r0 = r37.readByte()
            if (r0 == 0) goto L_0x00d6
            r0 = 1
            goto L_0x00d7
        L_0x00d6:
            r0 = 0
        L_0x00d7:
            r2 = r36
            r4 = r1
            r21 = r23
            r22 = r24
            r23 = r26
            r24 = r25
            r25 = r27
            r26 = r28
            r27 = r29
            r28 = r30
            r29 = r31
            r31 = r33
            r33 = r35
            r34 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r31, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.selectionpage.SelectInputData.<init>(android.os.Parcel):void");
    }
}
