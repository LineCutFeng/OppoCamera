package com.oplus.deepthinker.sdk.app.awareness.fence;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.u8b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AwarenessFence.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\b\u0018\u0000 <2\u00020\u0001:\u0002=>B?\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b9\u0010:B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b9\u0010;J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\r\u001a\u00020\fHÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003JA\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0013\u001a\u00020\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u0004HÆ\u0001J\t\u0010\u0017\u001a\u00020\tHÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003R$\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u00103\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u0010\u001d\u001a\u0004\b4\u0010\u001f\"\u0004\b5\u0010!R$\u00106\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b6\u0010\u001d\u001a\u0004\b7\u0010\u001f\"\u0004\b8\u0010!¨\u0006?"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/fence/AwarenessFence;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "", "component1", "component2", "", "component3", "Landroid/os/Bundle;", "component4", "component5", "fenceName", "fenceType", "fenceDuration", "fenceArgs", "fenceCategory", "copy", "toString", "hashCode", "", "other", "", "equals", "Ljava/lang/String;", "getFenceName", "()Ljava/lang/String;", "setFenceName", "(Ljava/lang/String;)V", "getFenceType", "setFenceType", "J", "getFenceDuration", "()J", "setFenceDuration", "(J)V", "Landroid/os/Bundle;", "getFenceArgs", "()Landroid/os/Bundle;", "setFenceArgs", "(Landroid/os/Bundle;)V", "I", "getFenceCategory", "()I", "setFenceCategory", "(I)V", "packageName", "getPackageName", "setPackageName", "fenceId", "getFenceId", "setFenceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLandroid/os/Bundle;I)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "b", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class AwarenessFence implements Parcelable {
    public static final b CREATOR = new b();
    private Bundle fenceArgs;
    private int fenceCategory;
    private long fenceDuration;
    private String fenceId;
    private String fenceName;
    private String fenceType;
    private String packageName;

    /* compiled from: AwarenessFence.kt */
    /* loaded from: classes7.dex */
    public static final class a {
    }

    /* compiled from: AwarenessFence.kt */
    /* loaded from: classes7.dex */
    public static final class b implements Parcelable.Creator<AwarenessFence> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AwarenessFence createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AwarenessFence(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AwarenessFence[] newArray(int i) {
            return new AwarenessFence[i];
        }
    }

    public AwarenessFence() {
        this(null, null, 0, null, 0, 31, null);
    }

    @JvmStatic
    public static final AwarenessFence build(Function1<? super a, Unit> function1) {
        CREATOR.getClass();
        Intrinsics.checkNotNullParameter(function1, "block");
        function1.invoke(new a());
        return new AwarenessFence(null, null, 0, null, 1);
    }

    public static /* synthetic */ AwarenessFence copy$default(AwarenessFence awarenessFence, String str, String str2, long j, Bundle bundle, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = awarenessFence.fenceName;
        }
        if ((i2 & 2) != 0) {
            str2 = awarenessFence.fenceType;
        }
        if ((i2 & 4) != 0) {
            j = awarenessFence.fenceDuration;
        }
        if ((i2 & 8) != 0) {
            bundle = awarenessFence.fenceArgs;
        }
        if ((i2 & 16) != 0) {
            i = awarenessFence.fenceCategory;
        }
        return awarenessFence.copy(str, str2, j, bundle, i);
    }

    public final String component1() {
        return this.fenceName;
    }

    public final String component2() {
        return this.fenceType;
    }

    public final long component3() {
        return this.fenceDuration;
    }

    public final Bundle component4() {
        return this.fenceArgs;
    }

    public final int component5() {
        return this.fenceCategory;
    }

    public final AwarenessFence copy(String str, String str2, long j, Bundle bundle, int i) {
        return new AwarenessFence(str, str2, j, bundle, i);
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
        if (!(obj instanceof AwarenessFence)) {
            return false;
        }
        AwarenessFence awarenessFence = (AwarenessFence) obj;
        if (Intrinsics.areEqual(this.fenceName, awarenessFence.fenceName) && Intrinsics.areEqual(this.fenceType, awarenessFence.fenceType) && this.fenceDuration == awarenessFence.fenceDuration && Intrinsics.areEqual(this.fenceArgs, awarenessFence.fenceArgs) && this.fenceCategory == awarenessFence.fenceCategory) {
            return true;
        }
        return false;
    }

    public final Bundle getFenceArgs() {
        return this.fenceArgs;
    }

    public final int getFenceCategory() {
        return this.fenceCategory;
    }

    public final long getFenceDuration() {
        return this.fenceDuration;
    }

    public final String getFenceId() {
        return this.fenceId;
    }

    public final String getFenceName() {
        return this.fenceName;
    }

    public final String getFenceType() {
        return this.fenceType;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        String str = this.fenceName;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = i * 31;
        String str2 = this.fenceType;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int a2 = u8b.a(this.fenceDuration, (i4 + i2) * 31, 31);
        Bundle bundle = this.fenceArgs;
        if (bundle != null) {
            i3 = bundle.hashCode();
        }
        return Integer.hashCode(this.fenceCategory) + ((a2 + i3) * 31);
    }

    public final void setFenceArgs(Bundle bundle) {
        this.fenceArgs = bundle;
    }

    public final void setFenceCategory(int i) {
        this.fenceCategory = i;
    }

    public final void setFenceDuration(long j) {
        this.fenceDuration = j;
    }

    public final void setFenceId(String str) {
        this.fenceId = str;
    }

    public final void setFenceName(String str) {
        this.fenceName = str;
    }

    public final void setFenceType(String str) {
        this.fenceType = str;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("AwarenessFence(fenceName=");
        sb.append((Object) this.fenceName);
        sb.append(", fenceType=");
        sb.append((Object) this.fenceType);
        sb.append(", fenceDuration=");
        sb.append(this.fenceDuration);
        sb.append(", fenceArgs=");
        sb.append(this.fenceArgs);
        sb.append(", fenceCategory=");
        return kj1.a(sb, this.fenceCategory, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.fenceName);
        parcel.writeString(this.fenceType);
        parcel.writeLong(this.fenceDuration);
        parcel.writeBundle(this.fenceArgs);
        parcel.writeInt(this.fenceCategory);
        parcel.writeString(this.packageName);
        parcel.writeString(this.fenceId);
    }

    public AwarenessFence(String str, String str2, long j, Bundle bundle, int i) {
        this.fenceName = str;
        this.fenceType = str2;
        this.fenceDuration = j;
        this.fenceArgs = bundle;
        this.fenceCategory = i;
    }

    public /* synthetic */ AwarenessFence(String str, String str2, long j, Bundle bundle, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? 0 : j, (i2 & 8) != 0 ? null : bundle, (i2 & 16) != 0 ? 1 : i);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public AwarenessFence(Parcel parcel) {
        this(null, null, 0, null, 0, 31, null);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.fenceName = parcel.readString();
        this.fenceType = parcel.readString();
        this.fenceDuration = parcel.readLong();
        this.fenceArgs = parcel.readBundle(AwarenessFence.class.getClassLoader());
        this.fenceCategory = parcel.readInt();
        this.packageName = parcel.readString();
        this.fenceId = parcel.readString();
    }
}
