package com.oplus.gallery.framework.abilities.ocloudsync.metadatasync;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.ehe;
import com.oplus.aiunit.vision.gzc;
import com.oplus.aiunit.vision.jq;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.ns5;
import com.oplus.aiunit.vision.nw7;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.qka;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.s3d;
import com.oplus.aiunit.vision.sd5;
import com.oplus.aiunit.vision.t4m;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.u4m;
import com.oplus.aiunit.vision.ut7;
import com.oplus.aiunit.vision.vd3;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.wnc;
import com.oplus.aiunit.vision.xkc;
import com.oplus.aiunit.vision.xn;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.ydb;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.ImageFileMetaData;
import com.oplus.gallery.framework.datatmp.R$array;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: ImageFile.kt */
@SourceDebugExtension({"SMAP\nImageFile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageFile.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/ImageFile\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1339:1\n1#2:1340\n13309#3,2:1341\n*S KotlinDebug\n*F\n+ 1 ImageFile.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/ImageFile\n*L\n727#1:1341,2\n*E\n"})
/* loaded from: classes9.dex */
public final class a {
    @JvmField
    public static final String[] Z = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, GalleryOpenProvider.COLUMN_DATE_ADD, GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "datetaken", "mime_type", "title", GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, "orientation", "latitude", "longitude", "bucket_id", GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, "duration", "media_type", "width", "height", "relative_path", "cshot_id", "tagflags", "operation_time", "_global_id", "_file_id", "_md5", "_upload_data", "_file_download_status", "_file_upload_status", "_file_sync_count", "_file_sync_time", "_operation", "_sync_percent", "local_file_status", "_latest_file_usage_time", "_is_support_compressed", "_file_md5_changed", "_auto_download_origin", "_sys_version", "_cloud_data_status", "_file_check_payload", "_original_data", "date_recycled", "is_trashed", "invalid", "is_favorite", "sync_status", "bit_format"};
    @JvmField
    public static final String[] a0 = {"_upload_data", "_global_id", "_file_id", "_sys_version", "_file_check_payload", "_cloud_data_status", "_operation", "operation_time", "_id", "_file_download_status", "_file_upload_status", "local_file_status", "_file_sync_count", "_file_sync_time", "is_favorite"};
    public static final Lazy<String[]> b0 = LazyKt.lazy(C0802a.INSTANCE);
    @JvmField
    public int A;
    @JvmField
    public int B;
    @JvmField
    public String C;
    @JvmField
    public int D;
    @JvmField
    public int E;
    @JvmField
    public String F;
    @JvmField
    public String G;
    @JvmField
    public int H;
    @JvmField
    public int I;
    @JvmField
    public int J;
    @JvmField
    public int K;
    @JvmField
    public long L;
    @JvmField
    public double M;
    public long N;
    @JvmField
    public int O;
    @JvmField
    public long P;
    @JvmField
    public String Q;
    @JvmField
    public long R;
    @JvmField
    public int S;
    @JvmField
    public int T;
    @JvmField
    public boolean U;
    @JvmField
    public boolean V;
    public ImageFileMetaData W;
    public String X;
    @JvmField
    public int Y;
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public String f14192a;
    @JvmField
    public long b;
    @JvmField
    public long c;
    @JvmField
    public String d;
    @JvmField
    public long e;
    @JvmField
    public long f;
    @JvmField
    public long g;
    @JvmField
    public long h;
    @JvmField
    public String i;
    @JvmField
    public int j;
    @JvmField
    public String k;
    @JvmField
    public String l;
    @JvmField
    public String m;
    @JvmField
    public int n;
    @JvmField
    public boolean o;
    @JvmField
    public int p;
    @JvmField
    public double q;
    @JvmField
    public double r;
    @JvmField
    public String s;
    @JvmField
    public int t;
    @JvmField
    public String u;
    @JvmField
    public int v;
    @JvmField
    public int w;
    @JvmField
    public long x;
    public long y;
    @JvmField
    public String z;

    /* compiled from: ImageFile.kt */
    /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0802a extends Lambda implements Function0<String[]> {
        public static final C0802a INSTANCE = new C0802a();

        public C0802a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return context.getResources().getStringArray(R$array.base_tagflags_prefixes);
        }
    }

    public a() {
        this.f14192a = "";
        this.d = "";
        this.i = "";
        this.k = "";
        this.l = "";
        this.m = "";
        this.s = "";
        this.u = "";
        this.z = "";
        this.B = -1;
        this.C = "";
        this.F = "";
        this.G = "";
        this.Q = "";
        this.S = 1;
        this.X = "";
    }

    public static String w(String str) {
        String a2;
        if (str == null || (a2 = que.b.a(str)) == null) {
            return "";
        }
        return a2;
    }

    public final void a() {
        boolean z;
        boolean z2;
        b();
        boolean z3 = false;
        if (this.f > 0) {
            int i = s3d.f9749a;
            Intrinsics.checkNotNullParameter(this, "imageFile");
            long j = this.f;
            if (j > 0) {
                String valueOf = String.valueOf(j);
                if (valueOf.length() > 10) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    String substring = valueOf.substring(0, 10);
                    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                    this.f = Long.parseLong(substring);
                }
            }
        } else {
            if (this.F.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                tt7 tt7 = new tt7(this.F);
                if (tt7.e()) {
                    this.f = tt7.r() / 1000;
                }
            }
            if (this.f <= 0) {
                this.f = this.h / 1000;
            }
        }
        if (this.x <= 0) {
            if (this.F.length() == 0) {
                z3 = true;
            }
            if (!z3) {
                tt7 tt72 = new tt7(this.F);
                if (tt72.e()) {
                    this.x = tt72.t();
                }
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:112:0x00a1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v15, types: [com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r2v17, types: [com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x010b  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
        // Method dump skipped, instructions count: 425
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a.b():void");
    }

    public final boolean c(a aVar) {
        boolean z;
        DownloadSpec downloadSpec;
        boolean z2;
        boolean z3;
        int i;
        Intrinsics.checkNotNullParameter(aVar, "localImageFile");
        int i2 = this.S;
        if (gzc.e(this, aVar)) {
            this.I = 2;
            if (gzc.i(this, aVar)) {
                i = 8;
            } else {
                i = 4;
            }
            this.S = i;
        } else {
            if (this.t == 3) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Intrinsics.checkNotNullParameter(this, "<this>");
                DownloadSpec[] values = DownloadSpec.values();
                ArraysKt.reverse(values);
                int length = values.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        downloadSpec = null;
                        break;
                    }
                    downloadSpec = values[i3];
                    vd3.a aVar2 = vd3.f11196a;
                    String str = this.l;
                    aVar2.getClass();
                    String b = vd3.a.b(str, downloadSpec);
                    if (b == null || !ns5.a(downloadSpec) || !d61.c(b)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        break;
                    }
                    i3++;
                }
                if (downloadSpec != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    DownloadSpec[] values2 = DownloadSpec.values();
                    ArraysKt.reverse(values2);
                    for (DownloadSpec downloadSpec2 : values2) {
                        if (ns5.a(downloadSpec2)) {
                            vd3.a aVar3 = vd3.f11196a;
                            String str2 = this.l;
                            aVar3.getClass();
                            String b2 = vd3.a.b(str2, downloadSpec2);
                            if (b2 == null) {
                                break;
                            }
                            tt7 tt7 = new tt7(b2);
                            if (tt7.e()) {
                                this.S = downloadSpec2.getLocalFileStatus();
                                this.x = tt7.t();
                                t4m a2 = u4m.a(j(), g(), downloadSpec2);
                                this.A = a2.f10213a;
                                this.n = a2.b;
                            }
                        }
                    }
                }
            }
            this.I = 0;
            this.S = 1;
        }
        if (this.S != i2) {
            return true;
        }
        return false;
    }

    public final boolean d(boolean z) {
        boolean z2;
        Object obj;
        long currentTimeMillis = System.currentTimeMillis();
        boolean z3 = true;
        if (this.s.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && !z) {
            return false;
        }
        tt7 tt7 = new tt7(this.F);
        if (!tt7.e()) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            ut7 j = ut7.j();
            boolean p = p();
            j.getClass();
            String k = ut7.k(p, tt7);
            if (k == null) {
                k = "";
            } else {
                Intrinsics.checkNotNull(k);
            }
            this.s = k;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            jq.a("[checkAndFillFieldsRelatedToMd5] e=", r8, "ImageFile", null);
        }
        if (this.s.length() <= 0) {
            z3 = false;
        }
        StringBuilder sb = new StringBuilder("checkAndFillFieldsRelatedToMd5, cost = ");
        kg8 kg8 = kg8.f6299a;
        xn.c(currentTimeMillis, sb, "ImageFile", null);
        return z3;
    }

    public final void e() {
        boolean z;
        boolean z2 = false;
        if (this.d.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String t = com.oplus.gallery.standard_lib.file.utils.a.t(this.d, true);
            if (t == null || t.length() == 0) {
                z2 = true;
            }
            if (!z2) {
                Intrinsics.checkNotNull(t);
                this.G = t;
            }
        }
    }

    public final void f(ImageFileMetaData imageFileMetaData) {
        boolean z;
        long j;
        if (imageFileMetaData != null) {
            this.W = imageFileMetaData;
            this.f14192a = imageFileMetaData.getMBucketDisplayName();
            this.b = imageFileMetaData.getMBucketId();
            this.c = imageFileMetaData.getMCshotId();
            this.d = imageFileMetaData.getMOriginalData();
            this.e = imageFileMetaData.getMDateAdded();
            this.f = imageFileMetaData.getMDateModify();
            this.g = imageFileMetaData.getMDateRecycled();
            this.h = imageFileMetaData.getMDateTaken();
            this.i = imageFileMetaData.getMDisplayName();
            this.j = imageFileMetaData.getMDuration();
            this.k = imageFileMetaData.getMFileId();
            this.l = imageFileMetaData.getMGlobalId();
            int i = 0;
            if (imageFileMetaData.getFileMd5ChangedStatus() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.o = z;
            if (imageFileMetaData.getMIsOnlyOriginal() != 1) {
                i = 1;
            }
            this.p = i;
            this.q = imageFileMetaData.getMLatitude();
            this.r = imageFileMetaData.getMLongitude();
            this.s = imageFileMetaData.getMMd5();
            this.t = imageFileMetaData.getMMediaType();
            this.u = imageFileMetaData.getMMimeType();
            this.v = imageFileMetaData.getMOrientation();
            this.w = imageFileMetaData.getMRecycle();
            if (imageFileMetaData.getMTagFlags64() > 0) {
                j = imageFileMetaData.getMTagFlags64();
            } else {
                j = (long) imageFileMetaData.getMTagFlags();
            }
            this.y = j;
            this.z = imageFileMetaData.getMTitle();
            this.B = imageFileMetaData.getMIsFavorite();
            this.F = this.d;
        }
    }

    public final int g() {
        ImageFileMetaData l = l();
        if (l != null) {
            return l.getMHeight();
        }
        return this.n;
    }

    public final String h() {
        String mMd5;
        ImageFileMetaData l = l();
        if (l == null || (mMd5 = l.getMMd5()) == null) {
            return this.s;
        }
        return mMd5;
    }

    public final long i() {
        ImageFileMetaData l = l();
        if (l != null) {
            return l.getMSize();
        }
        return this.x;
    }

    public final int j() {
        ImageFileMetaData l = l();
        if (l != null) {
            return l.getMWidth();
        }
        return this.A;
    }

    public final Uri k(Context context) {
        int i = this.E;
        if (i > 0) {
            return wnc.i(context, this.F, String.valueOf(i), p());
        }
        if (context == null) {
            return null;
        }
        GalleryFileProvider.Companion.getClass();
        return GalleryFileProvider.a.e(context, new tt7(this.F), new String[0]);
    }

    public final ImageFileMetaData l() {
        ImageFileMetaData imageFileMetaData = this.W;
        if (imageFileMetaData != null) {
            return imageFileMetaData;
        }
        ImageFileMetaData.b bVar = ImageFileMetaData.Companion;
        String str = this.C;
        bVar.getClass();
        return ImageFileMetaData.b.a(str);
    }

    public final long m() {
        if (!y11.i.a()) {
            return this.y;
        }
        long j = this.y;
        Long l = ehe.j;
        if (l != null && j == l.longValue() && nw7.a(this.F)) {
            return 4;
        }
        return j;
    }

    public final String n() {
        ImageFileMetaData.b bVar = ImageFileMetaData.Companion;
        String str = this.C;
        bVar.getClass();
        ImageFileMetaData a2 = ImageFileMetaData.b.a(str);
        if (a2 == null) {
            return null;
        }
        a2.setMBucketDisplayName(w(a2.getMBucketDisplayName()));
        a2.setMDisplayName(w(a2.getMDisplayName()));
        a2.setMOriginalData(w(a2.getMOriginalData()));
        a2.setMTitle(w(a2.getMTitle()));
        return ydb.h(a2);
    }

    public final boolean o() {
        if (this.l.length() > 0) {
            return true;
        }
        return false;
    }

    public final boolean p() {
        if (this.t == 1) {
            return true;
        }
        return false;
    }

    public final boolean q() {
        if (this.w == 1) {
            return true;
        }
        return false;
    }

    public final boolean r(qka qka) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(qka, "info");
        if (qka.isMatched()) {
            return true;
        }
        String gid = qka.getGid();
        if (this.l.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !Intrinsics.areEqual(this.l, gid)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return true;
        }
        String md5 = qka.getMd5();
        if (!d(false) || !Intrinsics.areEqual(this.s, md5)) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            return true;
        }
        return false;
    }

    public final ContentValues s() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_global_id", this.l);
        contentValues.put("_sys_version", Long.valueOf(this.P));
        contentValues.put("sys_unique_id", this.m);
        contentValues.put("sys_protocol_version", (Integer) 0);
        contentValues.put("sys_record_type", "item_info");
        contentValues.put("sys_datatype", (Integer) 2);
        contentValues.put("operator_type", "deleteAndReplace");
        contentValues.put("_sys_status", Integer.valueOf(this.Y));
        xkc xkc = new xkc();
        xkc.k(this.d);
        xkc.i(this.s);
        xkc.h(this.k);
        xkc.j(Integer.valueOf(this.t));
        xkc.g(Long.valueOf(this.h));
        xkc.m(Long.valueOf(this.R));
        xkc.l(u(false));
        contentValues.put("fileds", ydb.h(xkc));
        return contentValues;
    }

    public final ContentValues t(boolean z) {
        ContentValues contentValues = new ContentValues();
        if (z || this.S < 4) {
            b();
            contentValues.put("_data", this.F);
            contentValues.put("title", this.z);
            contentValues.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, this.f14192a);
            contentValues.put("bucket_id", Long.valueOf(this.b));
            contentValues.put("relative_path", this.G);
            contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, this.i);
            contentValues.put("cshot_id", Long.valueOf(this.c));
            int i = this.E;
            if (i > 0) {
                contentValues.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Integer.valueOf(i));
            }
            contentValues.put("is_trashed", Integer.valueOf(this.w));
            contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(this.x));
            contentValues.put("width", Integer.valueOf(this.A));
            contentValues.put("height", Integer.valueOf(this.n));
            contentValues.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(this.e));
            contentValues.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(this.f));
            contentValues.put("datetaken", Long.valueOf(this.h));
            contentValues.put("media_type", Integer.valueOf(this.t));
            contentValues.put("mime_type", this.u);
            contentValues.put("latitude", Double.valueOf(this.q));
            contentValues.put("longitude", Double.valueOf(this.r));
            contentValues.put("duration", Integer.valueOf(this.j));
            contentValues.put("tagflags", Long.valueOf(m()));
        }
        contentValues.put("_original_data", this.d);
        contentValues.put("_md5", this.s);
        int i2 = this.B;
        if (i2 != -1) {
            contentValues.put("is_favorite", Integer.valueOf(i2));
        }
        contentValues.put("orientation", Integer.valueOf(this.v));
        contentValues.put("_file_upload_status", Integer.valueOf(this.J));
        contentValues.put("_file_download_status", Integer.valueOf(this.I));
        contentValues.put("_file_sync_count", Integer.valueOf(this.K));
        contentValues.put("_file_sync_time", Long.valueOf(this.L));
        contentValues.put("_sync_percent", Double.valueOf(this.M));
        contentValues.put("local_file_status", Integer.valueOf(this.S));
        long j = this.N;
        long j2 = 0;
        if (j == 0) {
            j = this.h;
        }
        contentValues.put("_latest_file_usage_time", Long.valueOf(j));
        contentValues.put("_is_support_compressed", Integer.valueOf(this.p));
        contentValues.put("_auto_download_origin", Integer.valueOf(this.O));
        contentValues.put("_file_md5_changed", Integer.valueOf(this.o ? 1 : 0));
        contentValues.put("invalid", Integer.valueOf(this.T));
        contentValues.put("_global_id", this.l);
        contentValues.put("_file_id", this.k);
        contentValues.put("cloud_size", Long.valueOf(i()));
        contentValues.put("cloud_width", Integer.valueOf(j()));
        contentValues.put("cloud_height", Integer.valueOf(g()));
        contentValues.put("_file_check_payload", this.Q);
        if (q()) {
            j2 = this.g;
        }
        contentValues.put("date_recycled", Long.valueOf(j2));
        contentValues.put("_operation", Integer.valueOf(this.H));
        contentValues.put("operation_time", Long.valueOf(this.R));
        contentValues.put("_sys_version", Long.valueOf(this.P));
        contentValues.put("_cloud_data_status", Integer.valueOf(this.Y));
        u(false);
        contentValues.put("_upload_data", this.C);
        return contentValues;
    }

    public final String toString() {
        String str = "ImageFile{mGlobalId=" + this.l + " mFileId=" + this.k + " mMediaId=" + this.E + " mSize=" + this.x + " mDateModify=" + this.f + " mDateTaken=" + this.h + " mRecycle=" + this.w + " mOperation=" + this.H + " mFileDownloadStatus=" + this.I + " mLocalFileStatus=" + this.S + " invalidState=" + this.T;
        if (bi8.o()) {
            StringBuilder sb = new StringBuilder("mData=");
            sb.append(this.F);
            sb.append(" mOriginalData=");
            str = sd5.a(sb, this.d, ' ', str);
        }
        return str + '}';
    }

    public final String u(boolean z) {
        int i;
        String str = "";
        if (z) {
            this.C = str;
            this.W = null;
        }
        ImageFileMetaData l = l();
        if (l == null) {
            l = new ImageFileMetaData();
        }
        l.setMBucketDisplayName(this.f14192a);
        l.setMBucketId(this.b);
        l.setMCshotId(this.c);
        if (q()) {
            str = this.d;
            long j = this.g;
            String str2 = y11.g.c;
            if (str.contains(str2)) {
                kg8.d("RecyclePathAdapter", "generateRecycleDataP, originalData is trashed path,return it ");
            } else {
                String m = com.oplus.gallery.standard_lib.file.utils.a.m(str);
                String b = lda.b("/storage/emulated/0", str2);
                if (j <= 0) {
                    j = System.currentTimeMillis();
                }
                StringBuilder a2 = wdo.a(b);
                ogc.b(a2, tt7.c, j, "_");
                a2.append(str.hashCode());
                a2.append("_");
                a2.append(m);
                str = a2.toString();
            }
            Intrinsics.checkNotNull(str);
        }
        l.setMRecycledDataP(str);
        l.setMOriginalData(this.d);
        l.setMDateAdded(this.e);
        l.setMDateModify(this.f);
        l.setMDateRecycled(this.g);
        l.setMDateTaken(this.h);
        l.setMDisplayName(this.i);
        l.setMDuration(this.j);
        l.setMFileId(this.k);
        l.setMGlobalId(this.l);
        l.setMHeight(g());
        l.setFileMd5ChangedStatus(this.o ? 1 : 0);
        boolean z2 = true;
        if (this.p == 0) {
            i = 1;
        } else {
            i = 0;
        }
        l.setMIsOnlyOriginal(i);
        l.setMLatitude(this.q);
        l.setMLongitude(this.r);
        if (h().length() != 0) {
            z2 = false;
        }
        if (z2) {
            l.setMMd5(this.s);
        } else {
            l.setMMd5(h());
        }
        l.setMMediaType(this.t);
        l.setMMimeType(this.u);
        l.setMOrientation(this.v);
        l.setMRecycle(this.w);
        l.setMSize(i());
        l.setMTagFlags64(m());
        l.setMTagFlags((int) m());
        l.setMTitle(this.z);
        l.setMWidth(j());
        l.setMIsFavorite(this.B);
        String h = ydb.h(l);
        Intrinsics.checkNotNullExpressionValue(h, "toJson(...)");
        this.C = h;
        this.W = l;
        return h;
    }

    public final ContentValues v(boolean z) {
        long j;
        boolean z2;
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", this.F);
        contentValues.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Integer.valueOf(this.E));
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(this.x));
        contentValues.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(this.e));
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(this.f));
        contentValues.put("title", this.z);
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, this.i);
        contentValues.put("orientation", Integer.valueOf(this.v));
        contentValues.put("latitude", Double.valueOf(this.q));
        contentValues.put("longitude", Double.valueOf(this.r));
        contentValues.put("bucket_id", Long.valueOf(this.b));
        contentValues.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, this.f14192a);
        contentValues.put("duration", Integer.valueOf(this.j));
        contentValues.put("media_type", Integer.valueOf(this.t));
        contentValues.put("width", Integer.valueOf(this.A));
        contentValues.put("height", Integer.valueOf(this.n));
        contentValues.put("relative_path", this.G);
        contentValues.put("cshot_id", Long.valueOf(this.c));
        contentValues.put("tagflags", Long.valueOf(m()));
        contentValues.put("operation_time", Long.valueOf(this.R));
        u(z);
        contentValues.put("_upload_data", this.C);
        contentValues.put("_operation", Integer.valueOf(this.H));
        contentValues.put("local_file_status", Integer.valueOf(this.S));
        long j2 = this.N;
        long j3 = 0;
        if (j2 == 0) {
            j = this.h;
        } else {
            j = j2;
        }
        if (j == 0) {
            j2 = this.h;
        } else if (j2 == 0) {
            j2 = this.h;
        }
        contentValues.put("_latest_file_usage_time", Long.valueOf(j2));
        contentValues.put("_is_support_compressed", Integer.valueOf(this.p));
        contentValues.put("_original_data", this.d);
        contentValues.put("is_trashed", Integer.valueOf(this.w));
        if (q()) {
            j3 = this.g;
        }
        contentValues.put("date_recycled", Long.valueOf(j3));
        contentValues.put("invalid", Integer.valueOf(this.T));
        contentValues.put("_md5", h());
        contentValues.put("cloud_size", Long.valueOf(i()));
        contentValues.put("cloud_height", Integer.valueOf(g()));
        contentValues.put("cloud_width", Integer.valueOf(j()));
        contentValues.put("is_favorite", Integer.valueOf(this.B));
        String str = this.l;
        boolean z3 = true;
        if (str.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str2 = null;
        if (z2) {
            str = null;
        }
        contentValues.put("_global_id", str);
        String str3 = this.k;
        if (str3.length() != 0) {
            z3 = false;
        }
        if (!z3) {
            str2 = str3;
        }
        contentValues.put("_file_id", str2);
        contentValues.put("_sys_version", Long.valueOf(this.P));
        contentValues.put("_file_check_payload", this.Q);
        contentValues.put("_file_download_status", Integer.valueOf(this.I));
        contentValues.put("_file_upload_status", Integer.valueOf(this.J));
        contentValues.put("_file_sync_count", Integer.valueOf(this.K));
        contentValues.put("_file_sync_time", Long.valueOf(this.L));
        contentValues.put("_md5", this.s);
        return contentValues;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void x(boolean r8) {
        /*
            r7 = this;
            java.lang.String r0 = r7.d
            java.lang.String r1 = "filePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0010
            goto L_0x0056
        L_0x0010:
            java.lang.String r1 = "replaceWithNewValue(...)"
            java.lang.String r4 = "/storage/emulated/0"
            if (r8 == 0) goto L_0x0044
            java.lang.String r8 = com.oplus.gallery.foundation.util.storage.OplusEnvironment.g()
            if (r0 != 0) goto L_0x0020
            java.lang.String r5 = com.oplus.gallery.standard_lib.file.utils.a.f15554a
            goto L_0x0037
        L_0x0020:
            java.util.regex.Pattern r5 = com.oplus.gallery.standard_lib.file.utils.a.f
            java.util.regex.Matcher r5 = r5.matcher(r0)
            boolean r6 = r5.find()
            if (r6 == 0) goto L_0x0037
            int r5 = r5.end()
            int r5 = r5 + -1
            java.lang.String r5 = r0.substring(r2, r5)
            goto L_0x0038
        L_0x0037:
            r5 = 0
        L_0x0038:
            if (r5 != 0) goto L_0x003b
            goto L_0x003c
        L_0x003b:
            r4 = r5
        L_0x003c:
            java.lang.String r0 = com.oplus.gallery.standard_lib.file.utils.a.I(r0, r4, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            goto L_0x0056
        L_0x0044:
            boolean r8 = kotlin.text.StringsKt.startsWith(r0, r4, r3)
            if (r8 == 0) goto L_0x004b
            goto L_0x0056
        L_0x004b:
            java.lang.String r8 = com.oplus.gallery.foundation.util.storage.OplusEnvironment.g()
            java.lang.String r0 = com.oplus.gallery.standard_lib.file.utils.a.I(r0, r8, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        L_0x0056:
            r7.d = r0
            boolean r8 = r7.q()
            if (r8 == 0) goto L_0x00a0
            java.lang.String r8 = r7.d
            long r0 = r7.g
            java.lang.String r4 = ".trashed-"
            boolean r5 = r8.contains(r4)
            if (r5 == 0) goto L_0x0072
            java.lang.String r0 = "RecyclePathAdapter"
            java.lang.String r1 = "generateRecycleDataR, originalData is trashed path,return it "
            com.oplus.aiunit.vision.kg8.d(r0, r1)
            goto L_0x009a
        L_0x0072:
            java.lang.String r5 = "/"
            int r5 = r8.lastIndexOf(r5)
            if (r5 > 0) goto L_0x007b
            goto L_0x009a
        L_0x007b:
            int r5 = r5 + r3
            java.lang.String r3 = r8.substring(r5)
            java.lang.String r8 = r8.substring(r2, r5)
            java.lang.StringBuilder r8 = com.oplus.aiunit.vision.zm7.b(r8, r4)
            r4 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 / r4
            r8.append(r0)
            java.lang.String r0 = "-"
            r8.append(r0)
            r8.append(r3)
            java.lang.String r8 = r8.toString()
        L_0x009a:
            java.lang.String r0 = "generateRecycleData(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            goto L_0x00a2
        L_0x00a0:
            java.lang.String r8 = r7.d
        L_0x00a2:
            r7.F = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a.x(boolean):void");
    }

    public a(Cursor cursor, boolean z) {
        Intrinsics.checkNotNullParameter(cursor, "c");
        this.f14192a = "";
        this.d = "";
        this.i = "";
        this.k = "";
        this.l = "";
        this.m = "";
        this.s = "";
        this.u = "";
        this.z = "";
        this.B = -1;
        this.C = "";
        this.F = "";
        this.G = "";
        this.Q = "";
        this.S = 1;
        this.X = "";
        if (z) {
            String string = cursor.getString(cursor.getColumnIndex("_upload_data"));
            if (string == null) {
                kg8.K("ImageFile", "[createByDbUploadData] metadata in db is null.", null);
            } else {
                this.C = string;
                ImageFileMetaData.Companion.getClass();
                ImageFileMetaData a2 = ImageFileMetaData.b.a(string);
                if (a2 != null) {
                    f(a2);
                    String string2 = cursor.getString(cursor.getColumnIndex("_global_id"));
                    if (string2 == null) {
                        string2 = "";
                    } else {
                        Intrinsics.checkNotNull(string2);
                    }
                    this.l = string2;
                    String string3 = cursor.getString(cursor.getColumnIndex("_file_id"));
                    if (string3 == null) {
                        string3 = "";
                    } else {
                        Intrinsics.checkNotNull(string3);
                    }
                    this.k = string3;
                    this.P = cursor.getLong(cursor.getColumnIndex("_sys_version"));
                    this.Y = cursor.getInt(cursor.getColumnIndex("_cloud_data_status"));
                    String string4 = cursor.getString(cursor.getColumnIndex("_file_check_payload"));
                    if (string4 == null) {
                        string4 = "";
                    } else {
                        Intrinsics.checkNotNull(string4);
                    }
                    this.Q = string4;
                    this.H = cursor.getInt(cursor.getColumnIndex("_operation"));
                    this.R = cursor.getLong(cursor.getColumnIndex("operation_time"));
                    this.D = cursor.getInt(cursor.getColumnIndex("_id"));
                    this.I = cursor.getInt(cursor.getColumnIndex("_file_download_status"));
                    this.J = cursor.getInt(cursor.getColumnIndex("_file_upload_status"));
                    this.S = cursor.getInt(cursor.getColumnIndex("local_file_status"));
                    this.K = cursor.getInt(cursor.getColumnIndex("_file_sync_count"));
                    this.L = cursor.getLong(cursor.getColumnIndex("_file_sync_time"));
                }
            }
        } else {
            this.D = cursor.getInt(cursor.getColumnIndex("_id"));
            this.E = cursor.getInt(cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID));
            String string5 = cursor.getString(cursor.getColumnIndex("_data"));
            this.F = string5 == null ? "" : string5;
            this.x = cursor.getLong(cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE));
            this.e = cursor.getLong(cursor.getColumnIndex(GalleryOpenProvider.COLUMN_DATE_ADD));
            this.f = cursor.getLong(cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_MODIFIED));
            this.h = cursor.getLong(cursor.getColumnIndex("datetaken"));
            String string6 = cursor.getString(cursor.getColumnIndex("mime_type"));
            this.u = string6 == null ? "" : string6;
            String string7 = cursor.getString(cursor.getColumnIndex("title"));
            this.z = string7 == null ? "" : string7;
            String string8 = cursor.getString(cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME));
            this.i = string8 == null ? "" : string8;
            this.v = cursor.getInt(cursor.getColumnIndex("orientation"));
            this.q = cursor.getDouble(cursor.getColumnIndex("latitude"));
            this.r = cursor.getDouble(cursor.getColumnIndex("longitude"));
            this.b = cursor.getLong(cursor.getColumnIndex("bucket_id"));
            String string9 = cursor.getString(cursor.getColumnIndex(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME));
            this.f14192a = string9 == null ? "" : string9;
            this.j = cursor.getInt(cursor.getColumnIndex("duration"));
            this.t = cursor.getInt(cursor.getColumnIndex("media_type"));
            this.A = cursor.getInt(cursor.getColumnIndex("width"));
            this.n = cursor.getInt(cursor.getColumnIndex("height"));
            String string10 = cursor.getString(cursor.getColumnIndex("relative_path"));
            this.G = string10 == null ? "" : string10;
            this.c = cursor.getLong(cursor.getColumnIndex("cshot_id"));
            this.y = cursor.getLong(cursor.getColumnIndex("tagflags"));
            this.R = cursor.getLong(cursor.getColumnIndex("operation_time"));
            String string11 = cursor.getString(cursor.getColumnIndex("_global_id"));
            this.l = string11 == null ? "" : string11;
            String string12 = cursor.getString(cursor.getColumnIndex("_file_id"));
            this.k = string12 == null ? "" : string12;
            String string13 = cursor.getString(cursor.getColumnIndex("_md5"));
            this.s = string13 == null ? "" : string13;
            String string14 = cursor.getString(cursor.getColumnIndex("_upload_data"));
            this.C = string14 == null ? "" : string14;
            this.I = cursor.getInt(cursor.getColumnIndex("_file_download_status"));
            this.J = cursor.getInt(cursor.getColumnIndex("_file_upload_status"));
            this.K = cursor.getInt(cursor.getColumnIndex("_file_sync_count"));
            this.L = cursor.getLong(cursor.getColumnIndex("_file_sync_time"));
            this.H = cursor.getInt(cursor.getColumnIndex("_operation"));
            this.M = cursor.getDouble(cursor.getColumnIndex("_sync_percent"));
            this.S = cursor.getInt(cursor.getColumnIndex("local_file_status"));
            this.N = cursor.getLong(cursor.getColumnIndex("_latest_file_usage_time"));
            this.p = cursor.getInt(cursor.getColumnIndex("_is_support_compressed"));
            boolean z2 = false;
            this.o = cursor.getInt(cursor.getColumnIndex("_file_md5_changed")) == 1;
            this.O = cursor.getInt(cursor.getColumnIndex("_auto_download_origin"));
            this.P = cursor.getLong(cursor.getColumnIndex("_sys_version"));
            this.Y = cursor.getInt(cursor.getColumnIndex("_cloud_data_status"));
            String string15 = cursor.getString(cursor.getColumnIndex("_file_check_payload"));
            this.Q = string15 == null ? "" : string15;
            int i = cursor.getInt(cursor.getColumnIndex("is_trashed"));
            this.w = i;
            this.g = i == 1 ? cursor.getLong(cursor.getColumnIndex("date_recycled")) : 0;
            String string16 = cursor.getString(cursor.getColumnIndex("_original_data"));
            if (string16 == null) {
                if (this.w != 1 || !(StringsKt__StringsKt.contains$default(this.F, ".trashed-", false, 2, (Object) null))) {
                    string16 = this.F;
                } else {
                    string16 = com.oplus.gallery.standard_lib.file.utils.a.H(this.F);
                    if (string16 == null) {
                        string16 = "";
                    }
                }
                Intrinsics.checkNotNull(string16);
            }
            this.d = string16;
            this.T = cursor.getInt(cursor.getColumnIndex("invalid"));
            this.B = cursor.getInt(cursor.getColumnIndex("is_favorite"));
            this.U = cursor.getInt(cursor.getColumnIndex("sync_status")) == 0;
            this.V = cursor.getInt(cursor.getColumnIndex("bit_format")) == 1 ? true : z2;
        }
        a();
    }

    public a(String str) {
        Object obj;
        this.f14192a = "";
        this.d = "";
        this.i = "";
        this.k = "";
        this.l = "";
        this.m = "";
        this.s = "";
        this.u = "";
        this.z = "";
        this.B = -1;
        this.C = "";
        this.F = "";
        this.G = "";
        this.Q = "";
        this.S = 1;
        this.X = "";
        if (str != null) {
            try {
                Result.Companion companion = Result.Companion;
                ImageFileMetaData.Companion.getClass();
                ImageFileMetaData a2 = ImageFileMetaData.b.a(str);
                this.C = str;
                f(a2);
                a();
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.e("ImageFile", "[ImageFile] create by metadata failed! " + r2, null);
            }
        }
    }
}
