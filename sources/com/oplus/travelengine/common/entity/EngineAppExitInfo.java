package com.oplus.travelengine.common.entity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.kjd;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

/* compiled from: EngineAppExitInfo.kt */
@Parcelize
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003JW\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001J\u0013\u0010)\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020(HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001J\u0019\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020(HÖ\u0001R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0012\"\u0004\b\u0015\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001a¨\u00063"}, d2 = {"Lcom/oplus/travelengine/common/entity/EngineAppExitInfo;", "Landroid/os/Parcelable;", "hasResumingActivity", "", "targetName", "", "resumingPackageName", "resumingActivityName", "isResumingMultiApp", "isResumingFirstStart", "extension", "Landroid/os/Bundle;", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLandroid/os/Bundle;)V", "getExtension", "()Landroid/os/Bundle;", "setExtension", "(Landroid/os/Bundle;)V", "getHasResumingActivity", "()Z", "setHasResumingActivity", "(Z)V", "setResumingFirstStart", "setResumingMultiApp", "getResumingActivityName", "()Ljava/lang/String;", "setResumingActivityName", "(Ljava/lang/String;)V", "getResumingPackageName", "setResumingPackageName", "getTargetName", "setTargetName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class EngineAppExitInfo implements Parcelable {
    public static final Parcelable.Creator<EngineAppExitInfo> CREATOR = new a();
    private Bundle extension;
    private boolean hasResumingActivity;
    private boolean isResumingFirstStart;
    private boolean isResumingMultiApp;
    private String resumingActivityName;
    private String resumingPackageName;
    private String targetName;

    /* compiled from: EngineAppExitInfo.kt */
    /* loaded from: classes4.dex */
    public static final class a implements Parcelable.Creator<EngineAppExitInfo> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final EngineAppExitInfo createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            return new EngineAppExitInfo(z, readString, readString2, readString3, z2, z3, parcel.readBundle(EngineAppExitInfo.class.getClassLoader()));
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final EngineAppExitInfo[] newArray(int i) {
            return new EngineAppExitInfo[i];
        }
    }

    public EngineAppExitInfo() {
        this(false, null, null, null, false, false, null, 127, null);
    }

    public static /* synthetic */ EngineAppExitInfo copy$default(EngineAppExitInfo engineAppExitInfo, boolean z, String str, String str2, String str3, boolean z2, boolean z3, Bundle bundle, int i, Object obj) {
        if ((i & 1) != 0) {
            z = engineAppExitInfo.hasResumingActivity;
        }
        if ((i & 2) != 0) {
            str = engineAppExitInfo.targetName;
        }
        if ((i & 4) != 0) {
            str2 = engineAppExitInfo.resumingPackageName;
        }
        if ((i & 8) != 0) {
            str3 = engineAppExitInfo.resumingActivityName;
        }
        if ((i & 16) != 0) {
            z2 = engineAppExitInfo.isResumingMultiApp;
        }
        if ((i & 32) != 0) {
            z3 = engineAppExitInfo.isResumingFirstStart;
        }
        if ((i & 64) != 0) {
            bundle = engineAppExitInfo.extension;
        }
        return engineAppExitInfo.copy(z, str, str2, str3, z2, z3, bundle);
    }

    public final boolean component1() {
        return this.hasResumingActivity;
    }

    public final String component2() {
        return this.targetName;
    }

    public final String component3() {
        return this.resumingPackageName;
    }

    public final String component4() {
        return this.resumingActivityName;
    }

    public final boolean component5() {
        return this.isResumingMultiApp;
    }

    public final boolean component6() {
        return this.isResumingFirstStart;
    }

    public final Bundle component7() {
        return this.extension;
    }

    public final EngineAppExitInfo copy(boolean z, String str, String str2, String str3, boolean z2, boolean z3, Bundle bundle) {
        return new EngineAppExitInfo(z, str, str2, str3, z2, z3, bundle);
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
        if (!(obj instanceof EngineAppExitInfo)) {
            return false;
        }
        EngineAppExitInfo engineAppExitInfo = (EngineAppExitInfo) obj;
        if (this.hasResumingActivity == engineAppExitInfo.hasResumingActivity && Intrinsics.areEqual(this.targetName, engineAppExitInfo.targetName) && Intrinsics.areEqual(this.resumingPackageName, engineAppExitInfo.resumingPackageName) && Intrinsics.areEqual(this.resumingActivityName, engineAppExitInfo.resumingActivityName) && this.isResumingMultiApp == engineAppExitInfo.isResumingMultiApp && this.isResumingFirstStart == engineAppExitInfo.isResumingFirstStart && Intrinsics.areEqual(this.extension, engineAppExitInfo.extension)) {
            return true;
        }
        return false;
    }

    public final Bundle getExtension() {
        return this.extension;
    }

    public final boolean getHasResumingActivity() {
        return this.hasResumingActivity;
    }

    public final String getResumingActivityName() {
        return this.resumingActivityName;
    }

    public final String getResumingPackageName() {
        return this.resumingPackageName;
    }

    public final String getTargetName() {
        return this.targetName;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int i3;
        boolean z = this.hasResumingActivity;
        int i4 = 1;
        if (z) {
            z = true;
        }
        int i5 = z ? 1 : 0;
        int i6 = z ? 1 : 0;
        int i7 = z ? 1 : 0;
        int i8 = i5 * 31;
        String str = this.targetName;
        int i9 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i10 = (i8 + i) * 31;
        String str2 = this.resumingPackageName;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i11 = (i10 + i2) * 31;
        String str3 = this.resumingActivityName;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i12 = (i11 + i3) * 31;
        boolean z2 = this.isResumingMultiApp;
        if (z2) {
            z2 = true;
        }
        int i13 = z2 ? 1 : 0;
        int i14 = z2 ? 1 : 0;
        int i15 = z2 ? 1 : 0;
        int i16 = (i12 + i13) * 31;
        boolean z3 = this.isResumingFirstStart;
        if (!z3) {
            i4 = z3 ? 1 : 0;
        }
        int i17 = (i16 + i4) * 31;
        Bundle bundle = this.extension;
        if (bundle != null) {
            i9 = bundle.hashCode();
        }
        return i17 + i9;
    }

    public final boolean isResumingFirstStart() {
        return this.isResumingFirstStart;
    }

    public final boolean isResumingMultiApp() {
        return this.isResumingMultiApp;
    }

    public final void setExtension(Bundle bundle) {
        this.extension = bundle;
    }

    public final void setHasResumingActivity(boolean z) {
        this.hasResumingActivity = z;
    }

    public final void setResumingActivityName(String str) {
        this.resumingActivityName = str;
    }

    public final void setResumingFirstStart(boolean z) {
        this.isResumingFirstStart = z;
    }

    public final void setResumingMultiApp(boolean z) {
        this.isResumingMultiApp = z;
    }

    public final void setResumingPackageName(String str) {
        this.resumingPackageName = str;
    }

    public final void setTargetName(String str) {
        this.targetName = str;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("EngineAppExitInfo(hasResumingActivity=");
        sb.append(this.hasResumingActivity);
        sb.append(", targetName=");
        sb.append(this.targetName);
        sb.append(", resumingPackageName=");
        sb.append(this.resumingPackageName);
        sb.append(", resumingActivityName=");
        sb.append(this.resumingActivityName);
        sb.append(", isResumingMultiApp=");
        sb.append(this.isResumingMultiApp);
        sb.append(", isResumingFirstStart=");
        sb.append(this.isResumingFirstStart);
        sb.append(", extension=");
        return kjd.a(sb, this.extension, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeInt(this.hasResumingActivity ? 1 : 0);
        parcel.writeString(this.targetName);
        parcel.writeString(this.resumingPackageName);
        parcel.writeString(this.resumingActivityName);
        parcel.writeInt(this.isResumingMultiApp ? 1 : 0);
        parcel.writeInt(this.isResumingFirstStart ? 1 : 0);
        parcel.writeBundle(this.extension);
    }

    public EngineAppExitInfo(boolean z, String str, String str2, String str3, boolean z2, boolean z3, Bundle bundle) {
        this.hasResumingActivity = z;
        this.targetName = str;
        this.resumingPackageName = str2;
        this.resumingActivityName = str3;
        this.isResumingMultiApp = z2;
        this.isResumingFirstStart = z3;
        this.extension = bundle;
    }

    public /* synthetic */ EngineAppExitInfo(boolean z, String str, String str2, String str3, boolean z2, boolean z3, Bundle bundle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? null : bundle);
    }
}
