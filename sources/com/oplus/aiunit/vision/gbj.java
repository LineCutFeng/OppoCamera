package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.rc5;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.function.Supplier;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SaveFileTask.java */
/* loaded from: classes10.dex */
public class gbj implements na1.b<Bitmap> {
    public static final String[] z = {"datetaken", GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", "tagflags", "mime_type", "latitude", "longitude", "is_favorite", "sync_status", "cshot_id"};
    @VisibleForTesting(otherwise = 4)

    /* renamed from: a  reason: collision with root package name */
    public tt7 f4512a;
    @VisibleForTesting(otherwise = 4)
    public final WeakReference<Bitmap> b;
    public final Context c;
    public final Uri d;
    public final a e;
    public final int g;
    public fue h;
    public fue i;
    public final String j;
    public String l;
    public int m;
    public final Supplier<Bitmap> n;
    public int o;
    public String p;
    public final ColorSpace s;
    public String t;
    public Long u;
    public Bitmap v;
    public final boolean w;
    public final boolean x;
    public tt7 y;
    public final double[] q = new double[2];
    public long r = 0;
    public long k = System.currentTimeMillis();
    public final String f = new SimpleDateFormat("'IMG'_yyyyMMdd_HHmmss").format((Date) new java.sql.Date(this.k));

    /* compiled from: SaveFileTask.java */
    /* loaded from: classes10.dex */
    public interface a {
        void a(int i);

        void b(Uri uri, fue fue, fue fue2, String str, Bitmap bitmap);
    }

    public gbj(Context context, obj obj, Supplier<Bitmap> supplier, a aVar) {
        this.b = null;
        this.g = 100;
        this.w = false;
        this.x = false;
        this.c = context;
        p1l p1l = obj.f7972a;
        this.d = p1l.f8314a;
        this.s = p1l.b;
        boolean z2 = obj.b;
        this.w = z2;
        boolean z3 = obj.c;
        this.x = z3;
        this.g = obj.d;
        this.n = supplier;
        this.b = new WeakReference<>(obj.e);
        this.j = obj.f;
        this.e = aVar;
        kg8.e("SaveFileTask", x8b.a("SaveFileTask, mRecycleOriginPicture=", z2, " ,mDeleteOriginPictureAfterEdited=", z3), null);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:13:0x0073 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0150  */
    @Override // com.oplus.aiunit.vision.na1.b
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a() {
        /*
        // Method dump skipped, instructions count: 346
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gbj.a():boolean");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.na1.b
    public /* bridge */ /* synthetic */ Bitmap b(na1.d dVar) {
        return j();
    }

    public final void c(int i) {
        a aVar = this.e;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    public final ContentValues d() {
        long j = this.k / 1000;
        ContentValues contentValues = new ContentValues();
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(j));
        contentValues.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(j));
        contentValues.put("orientation", (Integer) 0);
        String str = "image/png";
        if (TextUtils.isEmpty(this.p)) {
            Uri uri = this.d;
            if (GalleryFileProvider.isGalleryUri(uri)) {
                MediaObject g = j45.g(j45.c(uri, null));
                if (g instanceof qlc) {
                    String H = ((qlc) g).H();
                    this.l = H;
                    if (!qf0.e(H)) {
                        str = "image/jpeg";
                    }
                    contentValues.put("mime_type", str);
                }
            } else {
                kg8.o("SaveFileTask", "parseUri unknown mSourceUri = " + que.b.a(uri.toString()), null);
            }
            return contentValues;
        }
        if (!qf0.e(this.l)) {
            str = "image/jpeg";
        }
        contentValues.put("mime_type", str);
        contentValues.put("datetaken", Long.valueOf(this.k));
        if (this.w) {
            contentValues.put("is_favorite", this.t);
        }
        return contentValues;
    }

    public final ParcelFileDescriptor e(Uri uri, String str) {
        try {
            return this.c.getContentResolver().openFileDescriptor(uri, str);
        } catch (FileNotFoundException e) {
            kg8.I("SaveFileTask", "getFileDescriptorSafely, open fd fail:" + e.getMessage());
            return null;
        }
    }

    public boolean g(@NonNull Bitmap bitmap) {
        int allocationByteCount = bitmap.getAllocationByteCount();
        boolean f = StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, (long) allocationByteCount);
        if (!f) {
            StringBuilder a2 = be8.a("isSpaceAvailable, bitmapSize=", allocationByteCount, ", bitmap.w=");
            a2.append(bitmap.getWidth());
            a2.append(", bitmap.h=");
            a2.append(bitmap.getHeight());
            kg8.d("SaveFileTask", a2.toString());
        }
        return f;
    }

    public final void h(fue fue) {
        pxa<Bitmap> I;
        long currentTimeMillis = System.currentTimeMillis();
        if (fue == null) {
            kg8.o("SaveFileTask", "loadThumbnail, can't save bitmap because item path is null", null);
            return;
        }
        MediaObject g = j45.g(fue);
        if (!(g instanceof qlc)) {
            kg8.o("SaveFileTask", "loadThumbnail, save thumbnail error because mediaItem is invalid", null);
            return;
        }
        qlc qlc = (qlc) g;
        if ((qlc instanceof qwb) && !qlc.W()) {
            qlc = fwb.i(qlc.b, false, false);
        }
        sxi b = txi.b(qlc);
        rxi rxi = new rxi();
        rxi.f9686a = m6m.b();
        yu2.f fVar = yu2.f.b;
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        rxi.g = fVar;
        dka dka = (dka) ((GalleryApplication) this.c.getApplicationContext()).a(dka.class);
        if (!(dka == null || (I = dka.I(b, rxi, null, null)) == null)) {
            Bitmap bitmap = I.f8733a;
            if (bitmap != null) {
                bitmap.recycle();
            }
            kg8.e("SaveFileTask", "loadThumbnail, savedBitmap is " + bitmap, null);
        }
        yfa.b(dka);
        wy5.a(currentTimeMillis, new StringBuilder("loadThumbnail, cost time:"), "ms", "SaveFileTask", null);
    }

    public final void i(Uri uri, String str, Uri uri2, int i, int i2) {
        ParcelFileDescriptor e = e(uri, OpenFileMode.MODE_READ.getMode());
        if (e != null) {
            b.c t = b.t(e.getFileDescriptor());
            yfa.a(e);
            qwb n = fwb.n(uri);
            if (n != null && qf0.c(n.b)) {
                t = b.q(t, str);
            } else if (t0d.m(zt4.f13129a.getContentResolver().getType(uri))) {
                t = b.p(t, uri);
            }
            if (t == null) {
                kg8.o("SaveFileTask", "migrateExifData, exifEntry is null.", null);
                return;
            }
            t.F = "Oplus_" + this.r;
            t.f13976a = String.valueOf(1);
            t.h = String.valueOf(i);
            t.g = String.valueOf(i2);
            ParcelFileDescriptor e2 = e(uri2, OpenFileMode.MODE_READ_AND_WRITE.getMode());
            if (e2 != null) {
                b.D(e2.getFileDescriptor(), t);
                yfa.a(e2);
                return;
            }
            return;
        }
        c(3);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v13, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r1v22, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r1v23, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x019b  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01eb  */
    /* JADX WARNING: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.graphics.Bitmap j() {
        /*
        // Method dump skipped, instructions count: 542
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gbj.j():android.graphics.Bitmap");
    }

    public final void k(Uri uri) {
        if (uri == null) {
            kg8.o("SaveFileTask", "preloadMediaItem, uri == null", null);
            return;
        }
        qwb n = fwb.n(uri);
        if (n != null) {
            this.h = n.b;
        }
        fue fue = this.h;
        if (fue != null) {
            this.i = j45.e(fue);
        }
        kg8.e("SaveFileTask", "preloadMediaItem, mItemPath = " + this.h + ", mAlbumPath = " + this.i, null);
    }

    public final void l() {
        if (this.y == null || TextUtils.isEmpty(this.p)) {
            kg8.A("SaveFileTask", "[processOriginalFile] No need to process original file");
        } else if (this.w) {
            fue k = fwb.k(this.p);
            if (k == null) {
                kg8.K("SaveFileTask", "[recycleOriginPicture] cannot get source path", null);
            } else {
                new xki().b(Collections.singletonList(k), true);
            }
        } else if (this.x) {
            tt7 tt7 = new tt7(this.p);
            if (!tt7.e()) {
                kg8.e("SaveFileTask", "deleteOriginPicAfterEdited, file doesn't exist", null);
                return;
            }
            ut7 j = ut7.j();
            Context context = zt4.f13129a;
            rc5.a aVar = new rc5.a();
            aVar.f9367a = tt7;
            aVar.b = Boolean.TRUE;
            aVar.d = String.valueOf(this.o);
            j.d(context, new rc5(aVar));
        }
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean onRelease() {
        return false;
    }

    public long f(long j) {
        return j;
    }

    public void m(Uri uri) {
    }
}
