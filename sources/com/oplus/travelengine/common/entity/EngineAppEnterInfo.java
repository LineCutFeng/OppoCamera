package com.oplus.travelengine.common.entity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.kjd;
import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;

/* compiled from: EngineAppEnterInfo.kt */
@Parcelize
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003JM\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001J\u0013\u0010*\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020)HÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001J\u0019\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020)HÖ\u0001R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001c¨\u00064"}, d2 = {"Lcom/oplus/travelengine/common/entity/EngineAppEnterInfo;", "Landroid/os/Parcelable;", Constants.MessagerConstants.INTENT_KEY, "Landroid/content/Intent;", "targetName", "", "multiApp", "", "firstStart", "launchedFromPackage", "extension", "Landroid/os/Bundle;", "(Landroid/content/Intent;Ljava/lang/String;ZZLjava/lang/String;Landroid/os/Bundle;)V", "getExtension", "()Landroid/os/Bundle;", "setExtension", "(Landroid/os/Bundle;)V", "getFirstStart", "()Z", "setFirstStart", "(Z)V", "getIntent", "()Landroid/content/Intent;", "setIntent", "(Landroid/content/Intent;)V", "getLaunchedFromPackage", "()Ljava/lang/String;", "setLaunchedFromPackage", "(Ljava/lang/String;)V", "getMultiApp", "setMultiApp", "getTargetName", "setTargetName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", Downloads.Impl.COLUMN_FLAGS, "common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class EngineAppEnterInfo implements Parcelable {
    public static final Parcelable.Creator<EngineAppEnterInfo> CREATOR = new a();
    private Bundle extension;
    private boolean firstStart;
    private Intent intent;
    private String launchedFromPackage;
    private boolean multiApp;
    private String targetName;

    /* compiled from: EngineAppEnterInfo.kt */
    /* loaded from: classes4.dex */
    public static final class a implements Parcelable.Creator<EngineAppEnterInfo> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final EngineAppEnterInfo createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Intent intent = (Intent) parcel.readParcelable(EngineAppEnterInfo.class.getClassLoader());
            String readString = parcel.readString();
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            return new EngineAppEnterInfo(intent, readString, z, z2, parcel.readString(), parcel.readBundle(EngineAppEnterInfo.class.getClassLoader()));
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final EngineAppEnterInfo[] newArray(int i) {
            return new EngineAppEnterInfo[i];
        }
    }

    public EngineAppEnterInfo() {
        this(null, null, false, false, null, null, 63, null);
    }

    public static /* synthetic */ EngineAppEnterInfo copy$default(EngineAppEnterInfo engineAppEnterInfo, Intent intent, String str, boolean z, boolean z2, String str2, Bundle bundle, int i, Object obj) {
        if ((i & 1) != 0) {
            intent = engineAppEnterInfo.intent;
        }
        if ((i & 2) != 0) {
            str = engineAppEnterInfo.targetName;
        }
        if ((i & 4) != 0) {
            z = engineAppEnterInfo.multiApp;
        }
        if ((i & 8) != 0) {
            z2 = engineAppEnterInfo.firstStart;
        }
        if ((i & 16) != 0) {
            str2 = engineAppEnterInfo.launchedFromPackage;
        }
        if ((i & 32) != 0) {
            bundle = engineAppEnterInfo.extension;
        }
        return engineAppEnterInfo.copy(intent, str, z, z2, str2, bundle);
    }

    public final Intent component1() {
        return this.intent;
    }

    public final String component2() {
        return this.targetName;
    }

    public final boolean component3() {
        return this.multiApp;
    }

    public final boolean component4() {
        return this.firstStart;
    }

    public final String component5() {
        return this.launchedFromPackage;
    }

    public final Bundle component6() {
        return this.extension;
    }

    public final EngineAppEnterInfo copy(Intent intent, String str, boolean z, boolean z2, String str2, Bundle bundle) {
        return new EngineAppEnterInfo(intent, str, z, z2, str2, bundle);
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
        if (!(obj instanceof EngineAppEnterInfo)) {
            return false;
        }
        EngineAppEnterInfo engineAppEnterInfo = (EngineAppEnterInfo) obj;
        if (Intrinsics.areEqual(this.intent, engineAppEnterInfo.intent) && Intrinsics.areEqual(this.targetName, engineAppEnterInfo.targetName) && this.multiApp == engineAppEnterInfo.multiApp && this.firstStart == engineAppEnterInfo.firstStart && Intrinsics.areEqual(this.launchedFromPackage, engineAppEnterInfo.launchedFromPackage) && Intrinsics.areEqual(this.extension, engineAppEnterInfo.extension)) {
            return true;
        }
        return false;
    }

    public final Bundle getExtension() {
        return this.extension;
    }

    public final boolean getFirstStart() {
        return this.firstStart;
    }

    public final Intent getIntent() {
        return this.intent;
    }

    public final String getLaunchedFromPackage() {
        return this.launchedFromPackage;
    }

    public final boolean getMultiApp() {
        return this.multiApp;
    }

    public final String getTargetName() {
        return this.targetName;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int i3;
        Intent intent = this.intent;
        int i4 = 0;
        if (intent == null) {
            i = 0;
        } else {
            i = intent.hashCode();
        }
        int i5 = i * 31;
        String str = this.targetName;
        if (str == null) {
            i2 = 0;
        } else {
            i2 = str.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        boolean z = this.multiApp;
        int i7 = 1;
        if (z) {
            z = true;
        }
        int i8 = z ? 1 : 0;
        int i9 = z ? 1 : 0;
        int i10 = z ? 1 : 0;
        int i11 = (i6 + i8) * 31;
        boolean z2 = this.firstStart;
        if (!z2) {
            i7 = z2 ? 1 : 0;
        }
        int i12 = (i11 + i7) * 31;
        String str2 = this.launchedFromPackage;
        if (str2 == null) {
            i3 = 0;
        } else {
            i3 = str2.hashCode();
        }
        int i13 = (i12 + i3) * 31;
        Bundle bundle = this.extension;
        if (bundle != null) {
            i4 = bundle.hashCode();
        }
        return i13 + i4;
    }

    public final void setExtension(Bundle bundle) {
        this.extension = bundle;
    }

    public final void setFirstStart(boolean z) {
        this.firstStart = z;
    }

    public final void setIntent(Intent intent) {
        this.intent = intent;
    }

    public final void setLaunchedFromPackage(String str) {
        this.launchedFromPackage = str;
    }

    public final void setMultiApp(boolean z) {
        this.multiApp = z;
    }

    public final void setTargetName(String str) {
        this.targetName = str;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("EngineAppEnterInfo(intent=");
        sb.append(this.intent);
        sb.append(", targetName=");
        sb.append(this.targetName);
        sb.append(", multiApp=");
        sb.append(this.multiApp);
        sb.append(", firstStart=");
        sb.append(this.firstStart);
        sb.append(", launchedFromPackage=");
        sb.append(this.launchedFromPackage);
        sb.append(", extension=");
        return kjd.a(sb, this.extension, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeParcelable(this.intent, i);
        parcel.writeString(this.targetName);
        parcel.writeInt(this.multiApp ? 1 : 0);
        parcel.writeInt(this.firstStart ? 1 : 0);
        parcel.writeString(this.launchedFromPackage);
        parcel.writeBundle(this.extension);
    }

    public EngineAppEnterInfo(Intent intent, String str, boolean z, boolean z2, String str2, Bundle bundle) {
        this.intent = intent;
        this.targetName = str;
        this.multiApp = z;
        this.firstStart = z2;
        this.launchedFromPackage = str2;
        this.extension = bundle;
    }

    public /* synthetic */ EngineAppEnterInfo(Intent intent, String str, boolean z, boolean z2, String str2, Bundle bundle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : intent, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : bundle);
    }
}
