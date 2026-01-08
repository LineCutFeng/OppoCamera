package com.oplus.gallery.foundation.database.album.entry;

import android.database.Cursor;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.dm0;
import com.oplus.aiunit.vision.h01;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.ydb;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;

/* compiled from: CoverItem.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\b\u0018\u0000 +2\u00020\u0001:\u0001,B\u0019\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b(\u0010)B5\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0007\u0012\u0006\u0010 \u001a\u00020\u0007\u0012\b\b\u0002\u0010#\u001a\u00020\u0011¢\u0006\u0004\b(\u0010*J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u0005J\t\u0010\t\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\u000e\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003R\u001a\u0010\u000b\u001a\u00020\u00058\u0006X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00078\u0006@BX\u000e¢\u0006\u0012\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\"\u0010#\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'¨\u0006-"}, d2 = {"Lcom/oplus/gallery/foundation/database/album/entry/CoverItem;", "Ljava/io/Serializable;", "", "toString", "buildCoverJsonArr", "", "albumId", "", "getCoverTime", "component1", "component2", "id", "filePath", "copy", "hashCode", "", "other", "", "equals", "I", "getId", "()I", "Ljava/lang/String;", "getFilePath", "()Ljava/lang/String;", "dateModifiedInSec", "J", "getDateModifiedInSec", "()J", "setDateModifiedInSec", "(J)V", "value", "dateTakenInMs", "getDateTakenInMs", "setDateTakenInMs", "isCustom", "Z", "()Z", "setCustom", "(Z)V", "<init>", "(ILjava/lang/String;)V", "(ILjava/lang/String;JJZ)V", "Companion", com.baidu.mapauto.auth.net.a.b, "libdbaccess_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class CoverItem implements Serializable {
    public static final a Companion = new a();
    private static final String TAG = "CoverItem";
    private static final long serialVersionUID = 1;
    @SerializedName("dateModifiedInSec")
    private long dateModifiedInSec;
    @SerializedName("dateTakenInMs")
    private long dateTakenInMs;
    @SerializedName("filePath")
    private final String filePath;
    @SerializedName("id")
    private final int id;
    @SerializedName("isCustom")
    private boolean isCustom;

    /* compiled from: CoverItem.kt */
    @SourceDebugExtension({"SMAP\nCoverItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoverItem.kt\ncom/oplus/gallery/foundation/database/album/entry/CoverItem$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Cursor.kt\nandroidx/core/database/CursorKt\n*L\n1#1,158:1\n1#2:159\n112#3:160\n*S KotlinDebug\n*F\n+ 1 CoverItem.kt\ncom/oplus/gallery/foundation/database/album/entry/CoverItem$Companion\n*L\n125#1:160\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {

        /* compiled from: CoverItem.kt */
        @SourceDebugExtension({"SMAP\nCoverItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoverItem.kt\ncom/oplus/gallery/foundation/database/album/entry/CoverItem$Companion$fromCursor$2$1\n+ 2 Cursor.kt\nandroidx/core/database/CursorKt\n*L\n1#1,158:1\n112#2:159\n*S KotlinDebug\n*F\n+ 1 CoverItem.kt\ncom/oplus/gallery/foundation/database/album/entry/CoverItem$Companion$fromCursor$2$1\n*L\n117#1:159\n*E\n"})
        /* renamed from: com.oplus.gallery.foundation.database.album.entry.CoverItem$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0763a extends Lambda implements Function0<String> {
            final /* synthetic */ Cursor $cursor;
            final /* synthetic */ int $dataIndex;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0763a(Cursor cursor, int i) {
                super(0);
                this.$cursor = cursor;
                this.$dataIndex = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("fromCursor: trashed ");
                Cursor cursor = this.$cursor;
                int i = this.$dataIndex;
                sb.append(hma.l(cursor.isNull(i) ? null : cursor.getString(i)));
                return sb.toString();
            }
        }

        /* compiled from: CoverItem.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ String $coverJsonInfo;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(0);
                this.$coverJsonInfo = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "getCoverItem: " + this.$coverJsonInfo;
            }
        }

        @JvmStatic
        public static CoverItem a(Cursor cursor, Map map) {
            Intrinsics.checkNotNullParameter(cursor, "cursor");
            Intrinsics.checkNotNullParameter(map, "columnIndexMap");
            Integer c = c("_data", map);
            String str = null;
            if (c != null) {
                int intValue = c.intValue();
                Integer c2 = c("is_trashed", map);
                if (c2 != null) {
                    c2.intValue();
                    boolean z = true;
                    if (cursor.getInt(c2.intValue()) != 1) {
                        z = false;
                    }
                    if (!z) {
                        c2 = null;
                    }
                    if (c2 != null) {
                        c2.intValue();
                        kg8.i(CoverItem.TAG, new C0763a(cursor, intValue), 2);
                        return null;
                    }
                }
                Integer c3 = c("_id", map);
                if (c3 != null) {
                    int intValue2 = c3.intValue();
                    Integer c4 = c(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, map);
                    if (c4 != null) {
                        int intValue3 = c4.intValue();
                        Integer c5 = c("datetaken", map);
                        if (c5 != null) {
                            int intValue4 = c5.intValue();
                            int i = cursor.getInt(intValue2);
                            if (!cursor.isNull(intValue)) {
                                str = cursor.getString(intValue);
                            }
                            return new CoverItem(i, str, cursor.getLong(intValue3), cursor.getLong(intValue4), false, 16, null);
                        }
                    }
                }
            }
            return null;
        }

        public static CoverItem b(String str) {
            boolean z;
            Intrinsics.checkNotNullParameter(str, "coverJsonInfo");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                Result.Companion companion = Result.Companion;
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    jSONArray = null;
                }
                if (jSONArray != null) {
                    return (CoverItem) ydb.c(jSONArray.getString(0), CoverItem.class);
                }
                return null;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Throwable c = vp1.c(th);
                if (c != null) {
                    kg8.q(CoverItem.TAG, c, new b(str));
                }
                return null;
            }
        }

        public static Integer c(String str, Map map) {
            Integer num = (Integer) map.get(str);
            if (num != null) {
                if (!m65.J(Integer.valueOf(num.intValue()))) {
                    num = null;
                }
                if (num != null) {
                    return num;
                }
            }
            kg8.i(CoverItem.TAG, new c(str), 2);
            return null;
        }
    }

    /* compiled from: CoverItem.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ CoverItem this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CoverItem coverItem) {
            super(0);
            this.this$0 = coverItem;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildCoverJsonArr: invalid dateTakenInMs=" + this.this$0.getDateTakenInMs();
        }
    }

    /* compiled from: CoverItem.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ CoverItem this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(CoverItem coverItem) {
            super(0);
            this.this$0 = coverItem;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setDateTakenInMs: invalid dateTakenInMs=" + this.this$0.getDateTakenInMs();
        }
    }

    public CoverItem(int i, String str) {
        this.id = i;
        this.filePath = str;
    }

    public static /* synthetic */ CoverItem copy$default(CoverItem coverItem, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = coverItem.id;
        }
        if ((i2 & 2) != 0) {
            str = coverItem.filePath;
        }
        return coverItem.copy(i, str);
    }

    @JvmStatic
    public static final CoverItem fromCursor(Cursor cursor, Map<String, Integer> map) {
        Companion.getClass();
        return a.a(cursor, map);
    }

    public static /* synthetic */ long getCoverTime$default(CoverItem coverItem, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return coverItem.getCoverTime(i);
    }

    private final void setDateTakenInMs(long j) {
        if (j <= 0) {
            kg8.P(TAG, null, new c(this), 2);
            this.dateTakenInMs = this.dateModifiedInSec * ((long) 1000);
        }
        this.dateTakenInMs = j;
    }

    public final String buildCoverJsonArr() {
        if (this.dateTakenInMs > 0) {
            return ydb.h(CollectionsKt.mutableListOf(this));
        }
        kg8.P(TAG, null, new b(this), 2);
        int i = this.id;
        String str = this.filePath;
        long j = this.dateModifiedInSec;
        return ydb.h(CollectionsKt.mutableListOf(new CoverItem(i, str, j, j * ((long) 1000), false, 16, null)));
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.filePath;
    }

    public final CoverItem copy(int i, String str) {
        return new CoverItem(i, str);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoverItem)) {
            return false;
        }
        CoverItem coverItem = (CoverItem) obj;
        if (this.id == coverItem.id && Intrinsics.areEqual(this.filePath, coverItem.filePath)) {
            return true;
        }
        return false;
    }

    public final long getCoverTime(int i) {
        boolean z;
        long j;
        long j2;
        if (i == pr4.a()) {
            return this.dateModifiedInSec;
        }
        if (i == pr4.c() || i == pr4.k()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            j2 = this.dateTakenInMs;
            if (j2 <= 0) {
                j = this.dateModifiedInSec;
                return j * ((long) 1000);
            }
            return j2;
        }
        Lazy lazy = dm0.f3326a;
        if (!h01.f()) {
            return this.dateModifiedInSec;
        }
        j2 = this.dateTakenInMs;
        if (j2 <= 0) {
            j = this.dateModifiedInSec;
            return j * ((long) 1000);
        }
        return j2;
    }

    public final long getDateModifiedInSec() {
        return this.dateModifiedInSec;
    }

    public final long getDateTakenInMs() {
        return this.dateTakenInMs;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final int getId() {
        return this.id;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.id) * 31;
        String str = this.filePath;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public final boolean isCustom() {
        return this.isCustom;
    }

    public final void setCustom(boolean z) {
        this.isCustom = z;
    }

    public final void setDateModifiedInSec(long j) {
        this.dateModifiedInSec = j;
    }

    @Override // java.lang.Object
    public String toString() {
        return "id=" + this.id + ",name='" + com.oplus.gallery.standard_lib.file.utils.a.z(this.filePath) + ",dModified=" + this.dateModifiedInSec + ",dTaken=" + this.dateTakenInMs + ",custom=" + this.isCustom;
    }

    public CoverItem(int i, String str, long j, long j2, boolean z) {
        this(i, str);
        this.dateModifiedInSec = j;
        setDateTakenInMs(j2);
        this.isCustom = z;
    }

    public /* synthetic */ CoverItem(int i, String str, long j, long j2, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, j, j2, (i2 & 16) != 0 ? false : z);
    }
}
