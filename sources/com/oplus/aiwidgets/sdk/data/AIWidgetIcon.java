package com.oplus.aiwidgets.sdk.data;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.mi;
import com.oplus.aiunit.vision.xdo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

/* compiled from: AIWidgetIcon.kt */
@Parcelize
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u001aHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\u0019\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006&"}, d2 = {"Lcom/oplus/aiwidgets/sdk/data/AIWidgetIcon;", "Landroid/os/Parcelable;", "aiWidgetIconTitle", "", "aiWidgetIconMsg", "iconLanguageType", "aiWidgetIconImage", "Landroid/graphics/Bitmap;", "extra", "Landroid/os/Bundle;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Landroid/os/Bundle;)V", "getAiWidgetIconImage", "()Landroid/graphics/Bitmap;", "getAiWidgetIconMsg", "()Ljava/lang/String;", "getAiWidgetIconTitle", "getExtra", "()Landroid/os/Bundle;", "getIconLanguageType", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class AIWidgetIcon implements Parcelable {
    public static final Parcelable.Creator<AIWidgetIcon> CREATOR = new a();
    private final Bitmap aiWidgetIconImage;
    private final String aiWidgetIconMsg;
    private final String aiWidgetIconTitle;
    private final Bundle extra;
    private final String iconLanguageType;

    /* compiled from: AIWidgetIcon.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<AIWidgetIcon> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AIWidgetIcon createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIWidgetIcon(parcel.readString(), parcel.readString(), parcel.readString(), (Bitmap) parcel.readParcelable(AIWidgetIcon.class.getClassLoader()), parcel.readBundle(AIWidgetIcon.class.getClassLoader()));
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AIWidgetIcon[] newArray(int i) {
            return new AIWidgetIcon[i];
        }
    }

    public AIWidgetIcon(String str, String str2, String str3, Bitmap bitmap, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "aiWidgetIconTitle");
        Intrinsics.checkNotNullParameter(bitmap, "aiWidgetIconImage");
        this.aiWidgetIconTitle = str;
        this.aiWidgetIconMsg = str2;
        this.iconLanguageType = str3;
        this.aiWidgetIconImage = bitmap;
        this.extra = bundle;
    }

    public static /* synthetic */ AIWidgetIcon copy$default(AIWidgetIcon aIWidgetIcon, String str, String str2, String str3, Bitmap bitmap, Bundle bundle, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aIWidgetIcon.aiWidgetIconTitle;
        }
        if ((i & 2) != 0) {
            str2 = aIWidgetIcon.aiWidgetIconMsg;
        }
        if ((i & 4) != 0) {
            str3 = aIWidgetIcon.iconLanguageType;
        }
        if ((i & 8) != 0) {
            bitmap = aIWidgetIcon.aiWidgetIconImage;
        }
        if ((i & 16) != 0) {
            bundle = aIWidgetIcon.extra;
        }
        return aIWidgetIcon.copy(str, str2, str3, bitmap, bundle);
    }

    public final String component1() {
        return this.aiWidgetIconTitle;
    }

    public final String component2() {
        return this.aiWidgetIconMsg;
    }

    public final String component3() {
        return this.iconLanguageType;
    }

    public final Bitmap component4() {
        return this.aiWidgetIconImage;
    }

    public final Bundle component5() {
        return this.extra;
    }

    public final AIWidgetIcon copy(String str, String str2, String str3, Bitmap bitmap, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "aiWidgetIconTitle");
        Intrinsics.checkNotNullParameter(bitmap, "aiWidgetIconImage");
        return new AIWidgetIcon(str, str2, str3, bitmap, bundle);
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
        if (!(obj instanceof AIWidgetIcon)) {
            return false;
        }
        AIWidgetIcon aIWidgetIcon = (AIWidgetIcon) obj;
        if (Intrinsics.areEqual(this.aiWidgetIconTitle, aIWidgetIcon.aiWidgetIconTitle) && Intrinsics.areEqual(this.aiWidgetIconMsg, aIWidgetIcon.aiWidgetIconMsg) && Intrinsics.areEqual(this.iconLanguageType, aIWidgetIcon.iconLanguageType) && Intrinsics.areEqual(this.aiWidgetIconImage, aIWidgetIcon.aiWidgetIconImage) && Intrinsics.areEqual(this.extra, aIWidgetIcon.extra)) {
            return true;
        }
        return false;
    }

    public final Bitmap getAiWidgetIconImage() {
        return this.aiWidgetIconImage;
    }

    public final String getAiWidgetIconMsg() {
        return this.aiWidgetIconMsg;
    }

    public final String getAiWidgetIconTitle() {
        return this.aiWidgetIconTitle;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final String getIconLanguageType() {
        return this.iconLanguageType;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int hashCode = this.aiWidgetIconTitle.hashCode() * 31;
        String str = this.aiWidgetIconMsg;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = (hashCode + i) * 31;
        String str2 = this.iconLanguageType;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int a2 = mi.a(this.aiWidgetIconImage, (i4 + i2) * 31, 31);
        Bundle bundle = this.extra;
        if (bundle != null) {
            i3 = bundle.hashCode();
        }
        return a2 + i3;
    }

    @Override // java.lang.Object
    public String toString() {
        String str = this.aiWidgetIconTitle;
        String str2 = this.aiWidgetIconMsg;
        String str3 = this.iconLanguageType;
        Bitmap bitmap = this.aiWidgetIconImage;
        Bundle bundle = this.extra;
        StringBuilder a2 = xdo.a("AIWidgetIcon(aiWidgetIconTitle=", str, ", aiWidgetIconMsg=", str2, ", iconLanguageType=");
        a2.append(str3);
        a2.append(", aiWidgetIconImage=");
        a2.append(bitmap);
        a2.append(", extra=");
        a2.append(bundle);
        a2.append(")");
        return a2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.aiWidgetIconTitle);
        parcel.writeString(this.aiWidgetIconMsg);
        parcel.writeString(this.iconLanguageType);
        parcel.writeParcelable(this.aiWidgetIconImage, i);
        parcel.writeBundle(this.extra);
    }

    public /* synthetic */ AIWidgetIcon(String str, String str2, String str3, Bitmap bitmap, Bundle bundle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, bitmap, (i & 16) != 0 ? null : bundle);
    }
}
