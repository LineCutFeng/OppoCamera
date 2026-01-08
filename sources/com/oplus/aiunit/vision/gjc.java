package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import com.oplus.andes.photos.kit.search.db.converter.StringListTypeConverter;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaDataEntry.kt */
@TypeConverters({StringListTypeConverter.class})
@Entity(indices = {@Index(unique = true, value = {"media_id"})}, tableName = "andes_index_status")
/* loaded from: classes7.dex */
public final class gjc {
    @ColumnInfo(name = "label_id")
    public List<String> A;
    @ColumnInfo(name = "label")
    public List<String> B;
    @ColumnInfo(name = "cshot_id")
    public int C;
    @ColumnInfo(name = "is_trashed")
    public int D;
    @ColumnInfo(name = "invalid")
    public int E;
    @ColumnInfo(name = "is_favorite")
    public int F;
    @ColumnInfo(name = "card_case_type")
    public int G;
    @ColumnInfo(name = "_md5")
    public String H;
    @ColumnInfo(name = "_original_data")
    public String I;
    @ColumnInfo(name = "sync_status")
    public int J;
    @ColumnInfo(name = "checksum")
    public final int K;
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")

    /* renamed from: a  reason: collision with root package name */
    public final Integer f4606a;
    @ColumnInfo(name = "gallery_id")
    public int b;
    @ColumnInfo(name = GalleryOpenProvider.COLUMN_MEDIA_ID)
    public int c;
    @ColumnInfo(name = "media_type")
    public int d;
    @ColumnInfo(name = "mime_type")
    public final String e;
    @ColumnInfo(name = "_data")
    public String f;
    @ColumnInfo(name = GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME)
    public final String g;
    @ColumnInfo(name = "year")
    public String h;
    @ColumnInfo(name = "month")
    public String i;
    @ColumnInfo(name = "day")
    public String j;
    @ColumnInfo(name = "date_taken")
    public Long k;
    @ColumnInfo(name = "festival")
    public List<String> l;
    @ColumnInfo(name = "bucket_id")
    public String m;
    @ColumnInfo(name = GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME)
    public String n;
    @ColumnInfo(name = "person_id")
    public List<String> o;
    @ColumnInfo(name = "person")
    public List<String> p;
    @ColumnInfo(name = "gps_key")
    public Long q;
    @ColumnInfo(name = "country")
    public String r;
    @ColumnInfo(name = NearFieldEvent.BUNDLE_KEY_PROVINCE)
    public String s;
    @ColumnInfo(name = NearFieldEvent.BUNDLE_KEY_CITY)
    public String t;
    @ColumnInfo(name = "district")
    public String u;
    @ColumnInfo(name = "street")
    public String v;
    @ColumnInfo(name = GalleryOpenProvider.COLUMN_ADDRESS)
    public String w;
    @ColumnInfo(name = "ocr")
    public List<String> x;
    @ColumnInfo(name = "memories_name")
    public List<String> y;
    @ColumnInfo(name = GalleryOpenProvider.COLUMN_MEMORIES_ID)
    public List<String> z;

    public gjc(Integer num, int i, int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, Long l, List<String> list, String str7, String str8, List<String> list2, List<String> list3, Long l2, String str9, String str10, String str11, String str12, String str13, String str14, List<String> list4, List<String> list5, List<String> list6, List<String> list7, List<String> list8, int i4, int i5, int i6, int i7, int i8, String str15, String str16, int i9, int i10) {
        Intrinsics.checkNotNullParameter(str2, "data");
        this.f4606a = num;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = str6;
        this.k = l;
        this.l = list;
        this.m = str7;
        this.n = str8;
        this.o = list2;
        this.p = list3;
        this.q = l2;
        this.r = str9;
        this.s = str10;
        this.t = str11;
        this.u = str12;
        this.v = str13;
        this.w = str14;
        this.x = list4;
        this.y = list5;
        this.z = list6;
        this.A = list7;
        this.B = list8;
        this.C = i4;
        this.D = i5;
        this.E = i6;
        this.F = i7;
        this.G = i8;
        this.H = str15;
        this.I = str16;
        this.J = i9;
        this.K = i10;
    }

    public final boolean a() {
        boolean z;
        Long l;
        if (this.b == -1 && this.c == -1 && TextUtils.isEmpty(this.f)) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (l = this.q) == null || (l != null && l.longValue() == 0)) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (!(obj instanceof gjc)) {
            return false;
        }
        gjc gjc = (gjc) obj;
        int i = this.b;
        if (i <= 0 || gjc.b != i) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            int i2 = this.c;
            if (i2 <= 0 || gjc.c != i2) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                if (gjc.f.length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3 || !Intrinsics.areEqual(gjc.f, this.f)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (!z4) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f.hashCode() + (this.c * 31);
    }

    public final String toString() {
        int i = this.b;
        int i2 = this.c;
        int i3 = this.d;
        String str = this.f;
        String str2 = this.h;
        String str3 = this.i;
        String str4 = this.j;
        Long l = this.k;
        List<String> list = this.l;
        String str5 = this.m;
        String str6 = this.n;
        List<String> list2 = this.o;
        List<String> list3 = this.p;
        Long l2 = this.q;
        String str7 = this.r;
        String str8 = this.s;
        String str9 = this.t;
        String str10 = this.u;
        String str11 = this.v;
        String str12 = this.w;
        List<String> list4 = this.x;
        List<String> list5 = this.y;
        List<String> list6 = this.z;
        List<String> list7 = this.A;
        List<String> list8 = this.B;
        int i4 = this.C;
        int i5 = this.D;
        int i6 = this.E;
        int i7 = this.F;
        int i8 = this.G;
        String str13 = this.H;
        String str14 = this.I;
        int i9 = this.J;
        StringBuilder sb = new StringBuilder("MediaDataEntry(id=");
        sb.append(this.f4606a);
        sb.append(", galleryId=");
        sb.append(i);
        sb.append(", mediaId=");
        u61.b(sb, i2, ", mediaType=", i3, ", mimeType=");
        ydo.a(sb, this.e, ", data=", str, ", displayName=");
        ydo.a(sb, this.g, ", year=", str2, ", month=");
        ydo.a(sb, str3, ", day=", str4, ", datetaken=");
        sb.append(l);
        sb.append(", festival=");
        sb.append(list);
        sb.append(", bucketId=");
        ydo.a(sb, str5, ", bucketDisplayName=", str6, ", personId=");
        sb.append(list2);
        sb.append(", person=");
        sb.append(list3);
        sb.append(", gpsKey=");
        sb.append(l2);
        sb.append(", country=");
        sb.append(str7);
        sb.append(", province=");
        ydo.a(sb, str8, ", city=", str9, ", district=");
        ydo.a(sb, str10, ", street=", str11, ", address=");
        sb.append(str12);
        sb.append(", ocr=");
        sb.append(list4);
        sb.append(", memoriesName=");
        sb.append(list5);
        sb.append(", memoriesId=");
        sb.append(list6);
        sb.append(", labelId=");
        sb.append(list7);
        sb.append(", label=");
        sb.append(list8);
        sb.append(", cShotId=");
        u61.b(sb, i4, ", isTrashed=", i5, ", invalid=");
        u61.b(sb, i6, ", isFavorite=", i7, ", cardCaseType=");
        y8b.a(sb, i8, ", md5=", str13, ", originalData=");
        q2o.a(sb, str14, ", syncStatus=", i9, ", checksum=");
        return cic.a(sb, this.K, ")");
    }
}
