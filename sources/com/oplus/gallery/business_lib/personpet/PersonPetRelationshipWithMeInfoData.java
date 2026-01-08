package com.oplus.gallery.business_lib.personpet;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.kj1;
import com.oplus.gallery.business_lib.model.data.pet.RelationShipType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonPetRelationshipWithMeInfoData.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\b\u0018\u0000 &2\u00020\u0001:\u0001'B'\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b#\u0010%J\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\t\u0010\f\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0006HÆ\u0001J\t\u0010\u0014\u001a\u00020\rHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010 \u001a\u0004\b!\u0010\"¨\u0006("}, d2 = {"Lcom/oplus/gallery/business_lib/personpet/PersonPetRelationshipWithMeInfoData;", "Landroid/os/Parcelable;", "Landroid/os/Bundle;", "createBundle", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "", "component1", "", "component2", "component3", "personPetId", "relationshipName", "relationShipType", "copy", "toString", "hashCode", "", "other", "", "equals", "J", "getPersonPetId", "()J", "Ljava/lang/String;", "getRelationshipName", "()Ljava/lang/String;", "I", "getRelationShipType", "()I", "<init>", "(JLjava/lang/String;I)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PersonPetRelationshipWithMeInfoData implements Parcelable {
    public static final a CREATOR = new a();
    private final long personPetId;
    private final int relationShipType;
    private final String relationshipName;

    /* compiled from: PersonPetRelationshipWithMeInfoData.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Parcelable.Creator<PersonPetRelationshipWithMeInfoData> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final PersonPetRelationshipWithMeInfoData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PersonPetRelationshipWithMeInfoData(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final PersonPetRelationshipWithMeInfoData[] newArray(int i) {
            return new PersonPetRelationshipWithMeInfoData[i];
        }
    }

    public PersonPetRelationshipWithMeInfoData() {
        this(0, null, 0, 7, null);
    }

    public static /* synthetic */ PersonPetRelationshipWithMeInfoData copy$default(PersonPetRelationshipWithMeInfoData personPetRelationshipWithMeInfoData, long j, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = personPetRelationshipWithMeInfoData.personPetId;
        }
        if ((i2 & 2) != 0) {
            str = personPetRelationshipWithMeInfoData.relationshipName;
        }
        if ((i2 & 4) != 0) {
            i = personPetRelationshipWithMeInfoData.relationShipType;
        }
        return personPetRelationshipWithMeInfoData.copy(j, str, i);
    }

    public final long component1() {
        return this.personPetId;
    }

    public final String component2() {
        return this.relationshipName;
    }

    public final int component3() {
        return this.relationShipType;
    }

    public final PersonPetRelationshipWithMeInfoData copy(long j, String str, int i) {
        return new PersonPetRelationshipWithMeInfoData(j, str, i);
    }

    public final Bundle createBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("RelationshipWithMeInfoData.key", this);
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
        if (!(obj instanceof PersonPetRelationshipWithMeInfoData)) {
            return false;
        }
        PersonPetRelationshipWithMeInfoData personPetRelationshipWithMeInfoData = (PersonPetRelationshipWithMeInfoData) obj;
        if (this.personPetId == personPetRelationshipWithMeInfoData.personPetId && Intrinsics.areEqual(this.relationshipName, personPetRelationshipWithMeInfoData.relationshipName) && this.relationShipType == personPetRelationshipWithMeInfoData.relationShipType) {
            return true;
        }
        return false;
    }

    public final long getPersonPetId() {
        return this.personPetId;
    }

    public final int getRelationShipType() {
        return this.relationShipType;
    }

    public final String getRelationshipName() {
        return this.relationshipName;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int hashCode = Long.hashCode(this.personPetId) * 31;
        String str = this.relationshipName;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Integer.hashCode(this.relationShipType) + ((hashCode + i) * 31);
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("PersonPetRelationshipWithMeInfoData(personPetId=");
        sb.append(this.personPetId);
        sb.append(", relationshipName=");
        sb.append(this.relationshipName);
        sb.append(", relationShipType=");
        return kj1.a(sb, this.relationShipType, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeLong(this.personPetId);
        parcel.writeString(this.relationshipName);
        parcel.writeInt(this.relationShipType);
    }

    public PersonPetRelationshipWithMeInfoData(long j, String str, int i) {
        this.personPetId = j;
        this.relationshipName = str;
        this.relationShipType = i;
    }

    public /* synthetic */ PersonPetRelationshipWithMeInfoData(long j, String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : j, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? RelationShipType.NONE.ordinal() : i);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PersonPetRelationshipWithMeInfoData(android.os.Parcel r4) {
        /*
            r3 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            long r0 = r4.readLong()
            java.lang.String r2 = r4.readString()
            if (r2 != 0) goto L_0x0012
            java.lang.String r2 = ""
        L_0x0012:
            int r4 = r4.readInt()
            r3.<init>(r0, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.personpet.PersonPetRelationshipWithMeInfoData.<init>(android.os.Parcel):void");
    }
}
