package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.text.TextUtils;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: MetadataConflictStrategy.kt */
@SourceDebugExtension({"SMAP\nMetadataConflictStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetadataConflictStrategy.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/MetadataConflictStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,520:1\n1#2:521\n*E\n"})
/* loaded from: classes9.dex */
public final class gzc {

    /* compiled from: MetadataConflictStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f4866a;
        public final int b;
        public final int c;
        public final long d;
        public final int e;

        public a(int i, int i2, long j, int i3, String str) {
            Intrinsics.checkNotNullParameter(str, "originalData");
            this.f4866a = str;
            this.b = i;
            this.c = i2;
            this.d = j;
            this.e = i3;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if ((StringsKt__StringsJVMKt.equals(this.f4866a, aVar.f4866a, true)) && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return (((((((this.f4866a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LocalUserOperableData(originalData=");
            sb.append(this.f4866a);
            sb.append(", orientation=");
            sb.append(this.b);
            sb.append(", recycle=");
            sb.append(this.c);
            sb.append(", dateRecycle=");
            sb.append(this.d);
            sb.append(", isFavorite=");
            return kj1.a(sb, this.e, ')');
        }
    }

    /* compiled from: MetadataConflictStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a $localImageFile;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar) {
            super(0);
            this.$localImageFile = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isFileMatchMetadata], filePath:" + que.b.a(this.$localImageFile.F) + ", is not exist";
        }
    }

    /* compiled from: MetadataConflictStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $destData;
        final /* synthetic */ String $destOriginalData;
        final /* synthetic */ boolean $isLocalFile;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, String str, String str2) {
            super(0);
            this.$isLocalFile = z;
            this.$destData = str;
            this.$destOriginalData = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("rename, isLocalFile:");
            sb.append(this.$isLocalFile);
            sb.append(", destData:");
            que que = que.b;
            xr4.c(que, this.$destData, sb, ", destOriginalData:");
            return q62.a(que, this.$destOriginalData, sb);
        }
    }

    @JvmStatic
    public static final boolean a(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (TextUtils.isEmpty(aVar.F)) {
            kg8.e("MetadataConflictStrategy", "[allowDownload] invalid file path: empty.", null);
        } else if (com.oplus.gallery.standard_lib.file.utils.a.D(aVar.F)) {
            kg8.e("MetadataConflictStrategy", "[allowDownload] invalid file path: private dir.", null);
        } else {
            if (!w90.i(aVar.L, aVar.i(), aVar.K)) {
                return true;
            }
            kg8.e("MetadataConflictStrategy", "[allowDownload] the delayed download time is not up yet.", null);
        }
        return false;
    }

    public static Pair b(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        String str2 = aVar.d;
        int i = StringsKt__StringsKt.lastIndexOf$default(str2, ".", 0, false, 6, (Object) null);
        if (i > 0) {
            str = str2.substring(i);
            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
            str2 = str2.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(str2, "substring(...)");
        } else {
            str = "";
        }
        for (int i2 = 1; i2 < 5; i2++) {
            long j = (long) i2;
            if (i2 == 4) {
                j = System.currentTimeMillis();
            }
            String str3 = str2 + '_' + j + str;
            if (!d61.c(str3)) {
                ebi.a aVar2 = new ebi.a();
                aVar2.f6623a = 0;
                aVar2.b = 2;
                aVar2.f = new String[]{"count(*)"};
                aVar2.g = "_original_data = ? ";
                aVar2.h = new String[]{str3};
                aVar2.m = new gw4();
                Integer num = (Integer) qci.a(aVar2);
                Intrinsics.checkNotNull(num);
                if (num.intValue() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    return new Pair(str3, str3);
                }
            }
        }
        return new Pair("", "");
    }

    public static void c(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar2) {
        boolean z;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar2, "localImageFile");
        aVar.D = aVar2.D;
        aVar.F = aVar2.F;
        long j = aVar2.R;
        if (j <= 0 || j <= aVar.R) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            a d = d(aVar2);
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(d, "localUserOperableData");
            if (!Intrinsics.areEqual(d(aVar), d)) {
                aVar.H = 3;
            }
            a d2 = d(aVar2);
            long j2 = aVar2.R;
            aVar.d = d2.f4866a;
            aVar.b();
            aVar.v = d2.b;
            aVar.w = d2.c;
            aVar.B = d2.e;
            aVar.g = d2.d;
            aVar.R = j2;
        } else {
            aVar.H = 22;
        }
        aVar.c(aVar2);
    }

    public static a d(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return new a(aVar.v, aVar.w, aVar.g, aVar.B, aVar.d);
    }

    @JvmStatic
    public static final boolean e(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar2) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar2, "localImageFile");
        String str = aVar2.F;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !d61.c(str)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            kg8.H("MetadataConflictStrategy", 3, new b(aVar2));
            return false;
        } else if (f(aVar, aVar2) || g(aVar, aVar2)) {
            return true;
        } else {
            return false;
        }
    }

    @JvmStatic
    public static final boolean f(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar2) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar2, "localImageFile");
        tt7 tt7 = new tt7(aVar2.F);
        long t = tt7.t();
        long r = tt7.r();
        if (t >= aVar.i()) {
            z = true;
        } else {
            z = false;
        }
        if (t == aVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (r / ((long) 1000) == aVar.f) {
            z3 = true;
        } else {
            z3 = false;
        }
        String f = tt7.f();
        Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
        if (k(f, aVar)) {
            if (z || pf3.d(aVar2)) {
                return true;
            }
        } else if (z2 && z3) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(aVar2);
            SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
            CloudSyncTrackHelper.w("recovery_size_modify_error", arrayList, aVar);
            return true;
        }
        StringBuilder a2 = gq.a("[isFileMatchMetadataOriginalFile] fileLength=", t, " cloudSize=");
        a2.append(aVar.i());
        a2.append(" fileLastModified=");
        a2.append(r);
        a2.append(" mDateModify=");
        x63.b(a2, aVar.f, "MetadataConflictStrategy", null);
        return false;
    }

    public static boolean g(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar2) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar2, "localImageFile");
        tt7 tt7 = new tt7(aVar2.F);
        if (!tt7.e()) {
            return false;
        }
        if (tt7.r() / ((long) 1000) == aVar.f) {
            z = true;
        } else {
            z = false;
        }
        long t = tt7.t();
        String f = tt7.f();
        Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
        if (k(f, aVar) && z && t < aVar.i()) {
            return true;
        }
        if (aVar.l.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return false;
        }
        if (Intrinsics.areEqual(aVar.l, pf3.c(aVar2.E, tt7.f()))) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean h(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        String str = aVar.F;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !d61.c(str)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean i(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar2) {
        boolean z;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar2, "localImageFile");
        if (aVar.F.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        return f(aVar, aVar2);
    }

    @JvmStatic
    public static final boolean j(String str, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "filePath");
        if (!k(str, aVar)) {
            kg8.c("MetadataConflictStrategy", 3, new hzc(str, aVar));
            return false;
        }
        tt7 tt7 = new tt7(str);
        if (tt7.t() != aVar.i()) {
            kg8.c("MetadataConflictStrategy", 3, new izc(tt7, aVar, str));
            return false;
        }
        long r = tt7.r() / 1000;
        if (r == aVar.f) {
            return true;
        }
        kg8.c("MetadataConflictStrategy", 3, new jzc(r, aVar, str));
        return false;
    }

    public static boolean k(String str, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "imageFile");
        Intrinsics.checkNotNullParameter(str, "localFilePath");
        String str2 = aVar.F;
        Intrinsics.checkNotNullExpressionValue(".trashed-", "getRecyclerRelativePathR(...)");
        if (!(StringsKt__StringsKt.contains$default(str2, ".trashed-", false, 2, (Object) null))) {
            Intrinsics.checkNotNullExpressionValue(".trashed-", "getRecyclerRelativePathR(...)");
            if (!(StringsKt__StringsKt.contains$default(str, ".trashed-", false, 2, (Object) null))) {
                return StringsKt__StringsJVMKt.equals(aVar.F, str, true);
            }
        }
        String str3 = aVar.d;
        String H = com.oplus.gallery.standard_lib.file.utils.a.H(str);
        if (H != null) {
            str = H;
        }
        return StringsKt__StringsJVMKt.equals(str3, str, true);
    }

    @JvmStatic
    public static final boolean l(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar, Function2<? super String, ? super String, Unit> function2) {
        boolean z;
        String str;
        boolean z2;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Pair b2 = b(aVar);
        if (aVar.S >= 4) {
            z = true;
        } else {
            z = false;
        }
        String str2 = (String) b2.getFirst();
        String str3 = (String) b2.getSecond();
        kg8.H("MetadataConflictStrategy", 3, new c(z, str2, str3));
        if (StringsKt.isBlank(str2) || StringsKt.isBlank(str3)) {
            kg8.e("MetadataConflictStrategy", "rename, data is empty,return", null);
            return false;
        }
        if (z) {
            long currentTimeMillis = System.currentTimeMillis();
            bw7 e = nf3.e(new tt7(aVar.F), new tt7(str2), aVar.p(), aVar.q(), aVar.f, aVar.D);
            if (e == null || !e.f2552a) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                str = e.b();
            } else {
                str = null;
            }
            wy5.a(currentTimeMillis, new StringBuilder("renameLocalFile, cost time = "), "ms", "MetadataConflictStrategy", null);
        } else {
            long currentTimeMillis2 = System.currentTimeMillis();
            aVar.F = str2;
            aVar.d = str3;
            aVar.b();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_data", aVar.F);
            contentValues.put("_original_data", aVar.d);
            contentValues.put("title", aVar.z);
            contentValues.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, aVar.f14192a);
            contentValues.put("bucket_id", Long.valueOf(aVar.b));
            contentValues.put("relative_path", aVar.G);
            contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, aVar.i);
            contentValues.put("cshot_id", Long.valueOf(aVar.c));
            if (ixb.f5668a.r(aVar.D, contentValues) <= 0) {
                str2 = null;
            }
            wy5.a(currentTimeMillis2, new StringBuilder("renameCloudFile, cost time = "), "ms", "MetadataConflictStrategy", null);
            str = str2;
        }
        if (str == null) {
            return false;
        }
        function2.invoke(str3, str);
        return true;
    }
}
