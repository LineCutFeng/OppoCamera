package com.oplus.gallery.framework.abilities.search.entry;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: KeywordEntry.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0011\b\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aB3\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tR\u0016\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0016\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001e"}, d2 = {"Lcom/oplus/gallery/framework/abilities/search/entry/KeywordEntry;", "Landroid/os/Parcelable;", "", "describeContents", "Landroid/os/Parcel;", "dest", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "", "other", "", "equals", "hashCode", "contains", "type", "I", "", "name", "Ljava/lang/String;", "groupId", "albumType", "isMultiSearch", "Z", "inParcel", "<init>", "(Landroid/os/Parcel;)V", "(ILjava/lang/String;IIZ)V", "Companion", "b", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class KeywordEntry implements Parcelable {
    @JvmField
    public int albumType;
    @JvmField
    public int groupId;
    @JvmField
    public boolean isMultiSearch;
    @JvmField
    public String name;
    @JvmField
    public int type;
    public static final b Companion = new b();
    @JvmField
    public static final Parcelable.Creator<KeywordEntry> CREATOR = new a();

    /* compiled from: KeywordEntry.kt */
    /* loaded from: classes9.dex */
    public static final class a implements Parcelable.Creator<KeywordEntry> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final KeywordEntry createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "source");
            return new KeywordEntry(parcel, null);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final KeywordEntry[] newArray(int i) {
            return new KeywordEntry[i];
        }
    }

    /* compiled from: KeywordEntry.kt */
    /* loaded from: classes9.dex */
    public static final class b {
    }

    public /* synthetic */ KeywordEntry(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    public final boolean contains(Object obj) {
        String str;
        String str2;
        if ((obj instanceof KeywordEntry) && (str = this.name) != null) {
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                String str3 = ((KeywordEntry) obj).name;
                if (str3 != null) {
                    str2 = str3.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(str2, "toLowerCase(...)");
                } else {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "";
                }
                return StringsKt__StringsKt.contains$default(lowerCase, str2, false, 2, (Object) null);
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof KeywordEntry)) {
            return false;
        }
        int i = this.type;
        if (i == 2 || i == 1024) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.groupId != ((KeywordEntry) obj).groupId) {
            return false;
        }
        KeywordEntry keywordEntry = (KeywordEntry) obj;
        if ((StringsKt__StringsJVMKt.equals(this.name, keywordEntry.name, true)) && this.type == keywordEntry.type && this.albumType == keywordEntry.albumType) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2 = this.type * 31;
        String str = this.name;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return Boolean.hashCode(this.isMultiSearch) + ((((((i2 + i) * 31) + this.groupId) * 31) + this.albumType) * 31);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "dest");
        parcel.writeInt(this.type);
        parcel.writeString(this.name);
        parcel.writeInt(this.groupId);
        parcel.writeInt(this.albumType);
        parcel.writeByte(this.isMultiSearch ? (byte) 1 : 0);
    }

    private KeywordEntry(Parcel parcel) {
        this.type = parcel.readInt();
        this.name = parcel.readString();
        this.groupId = parcel.readInt();
        this.albumType = parcel.readInt();
        this.isMultiSearch = parcel.readByte() != 0;
    }

    public KeywordEntry(int i, String str, int i2, int i3, boolean z) {
        this.type = i;
        this.name = str;
        this.groupId = i2;
        this.albumType = i3;
        this.isMultiSearch = z;
    }
}
