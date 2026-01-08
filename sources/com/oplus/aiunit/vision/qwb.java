package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.icu.text.DateFormat;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.uam;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocalMediaItem.java */
/* loaded from: classes8.dex */
public abstract class qwb extends qlc {
    public static final String[] k0 = {"_id", "title", "mime_type", "datetaken", GalleryOpenProvider.COLUMN_DATE_ADD, GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "_data", "orientation", "bucket_id", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, "width", "height"};
    public static final String[] l0 = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, GalleryOpenProvider.COLUMN_DATE_ADD, GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "datetaken", "mime_type", "title", "orientation", "bucket_id", GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, "duration", "resolution", "media_type", "width", "height", "cshot_id", "tagflags", "sync_status", "bit_format", "is_favorite", "latitude", "longitude", "scan_error", "crop_rect", "crop_rect_version", "ext_tag_flags", "scan_state", "codec_type", "extra_msg", "_global_id", "_file_id", "_md5", "cloud_size", "cloud_width", "cloud_height", "_is_support_compressed", "local_file_status", "year", "month", "day"};
    public static String[] m0;
    public int W;
    public int X;
    public double Y;
    public double Z;
    public int a0;
    public String b0;
    public int c0;
    public int d0;
    public int e0;
    public int f0;
    public long g0;
    public boolean h0;
    public long V = -1;
    public int i0 = -1;
    public int j0 = -1;

    public qwb(long j) {
        super(j);
    }

    @NonNull
    public static String[] h0() {
        if (m0 == null) {
            m0 = (String[]) l0.clone();
        }
        return m0;
    }

    public static qwb j0(fue fue, Cursor cursor) {
        Uri uri = j45.f5743a;
        Intrinsics.checkNotNullParameter(fue, "path");
        qwb qwb = (qwb) fue.f();
        if (qwb == null) {
            qwb = (qwb) j45.g(fue);
        }
        if (qwb != null) {
            boolean z = true;
            if (qwb.j0 != 1) {
                z = false;
            }
            if (!z) {
                qwb.i0(cursor);
            } else if (qwb.k0(cursor)) {
                qwb.f13572a = MediaObject.k();
            }
        }
        return qwb;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public void B(double[] dArr) {
        dArr[0] = this.Y;
        dArr[1] = this.Z;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final double C() {
        return this.Y;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final double E() {
        return this.Z;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int I() {
        return this.e0;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int L() {
        return this.a0;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int M() {
        return this.E;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int P() {
        return this.W;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public long Q() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final boolean S() {
        return !TextUtils.isEmpty(this.G);
    }

    @Override // com.oplus.aiunit.vision.qlc
    public boolean U() {
        if (this.X == 1) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public boolean W() {
        return !TextUtils.isEmpty(this.j);
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final boolean X() {
        return this.h0;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final boolean Y() {
        if ((this.W & 1) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final void b0(long j) {
        this.i = j;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final void d0(int i) {
        this.a0 = i;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final void e0(long j) {
        this.h = j;
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public vjc f(Context context) {
        boolean z;
        String str;
        int i;
        long j;
        long j2;
        if (!e01.c().E0().booleanValue() || this.T == 8) {
            z = false;
        } else {
            z = true;
        }
        vjc vjc = new vjc();
        if (z) {
            vjc.b(12, Long.valueOf(this.P));
        } else {
            vjc.b(100, tad.b(this.j));
            int i2 = this.T;
            if (i2 != 1) {
                j = 0;
                if (i2 == 2) {
                    j2 = this.k;
                    if (j2 <= 0) {
                        kg8.K("LocalMediaItem", "getDetailFileSize, mFileSize < 0, mLocalFileStatus is LOCAL_FILE_STATUS_THUMB", null);
                    }
                } else if (i2 == 4 || i2 == 8) {
                    String str2 = this.j;
                    try {
                        if (!TextUtils.isEmpty(str2)) {
                            tt7 tt7 = new tt7(str2);
                            if (tt7.e() && tt7.q()) {
                                j2 = tt7.t();
                            }
                        }
                    } catch (Exception e) {
                        kg8.o("LocalMediaItem", "getFileLength Exception", e);
                    }
                } else {
                    kg8.K("LocalMediaItem", "getDetailFileSize, unKnow Status", null);
                }
                j = j2;
            } else {
                j = this.P;
            }
            vjc.b(12, Long.valueOf(j));
        }
        vjc.b(1, a.z(this.j));
        Date date = new Date(this.n);
        uam.k kVar = uam.f10726a;
        String format = DateFormat.getDateInstance(3).format(date);
        if (android.text.format.DateFormat.is24HourFormat(context)) {
            str = "Hms";
        } else {
            str = "hms";
        }
        vjc.b(3, format + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + DateFormat.getInstanceForSkeleton(str).format(date));
        double[] dArr = new double[2];
        B(dArr);
        if (!ai8.d(dArr) && !((Boolean) ps7.V.getValue()).booleanValue()) {
            vjc.b(4, dArr);
        }
        int i3 = this.x;
        int i4 = this.y;
        if (this.T < 2) {
            i3 = this.Q;
            i4 = this.R;
        }
        int i5 = this.q;
        if (i3 <= 0 || i4 <= 0) {
            kg8.K("MediaDetails", "setWidthAndHeight, width or height is less than zero", null);
        } else {
            if (i5 != -1) {
                int i6 = i5 % 180;
                if (i6 == 0) {
                    i = i3;
                } else {
                    i = i4;
                }
                if (i6 == 0) {
                    i3 = i4;
                }
                i4 = i3;
                i3 = i;
            }
            vjc.b(10, String.format("%d %s %d", Integer.valueOf(i3), vjc.c, Integer.valueOf(i4)));
        }
        return vjc;
    }

    public boolean g0() {
        if (this.w != G()) {
            kg8.n("LocalMediaItem", "checkMediaType error, item:" + this);
        }
        if (this.w == G()) {
            return true;
        }
        return false;
    }

    public abstract void i0(Cursor cursor);

    public abstract boolean k0(Cursor cursor);

    @Override // com.oplus.aiunit.vision.qlc
    public int l() {
        return this.i0;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public int m(int i) {
        return this.i0;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final long n() {
        return this.V;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final String o() {
        return this.b0;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int r() {
        return this.f0;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public long u() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final void A() {
    }
}
