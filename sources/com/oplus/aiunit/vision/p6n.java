package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: UploadInfo.java */
/* loaded from: classes9.dex */
public final class p6n {
    public static final String[] i = {"cloud_size", "media_type", "_file_sync_count", "_file_sync_time", "_file_upload_status", "_file_download_status", "_operation", "_global_id", "_file_id", "_sync_percent", "_data", "local_file_status", "bucket_id"};
    public static final String[] j = {"count(*)", "media_type", "_file_upload_status from (select media_type, _file_upload_status"};

    /* renamed from: a  reason: collision with root package name */
    public boolean f8362a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public int e;
    public int f;
    public int g;
    public int h;

    public p6n() {
        this.f8362a = false;
        this.b = false;
        this.c = false;
        this.d = false;
    }

    public p6n(Context context, Cursor cursor, Cursor cursor2, boolean[] zArr, boolean z) {
        Cursor cursor3 = cursor2;
        this.f8362a = false;
        this.b = false;
        this.c = false;
        this.d = false;
        char c = 1;
        if (!(cursor == null && cursor3 == null)) {
            this.f8362a = z;
            this.b = false;
            if (cursor != null && cursor.getCount() > 0) {
                while (cursor.moveToNext()) {
                    int i2 = cursor.getInt(0);
                    int i3 = cursor.getInt(1);
                    int i4 = cursor.getInt(2);
                    boolean z2 = i3 == 1;
                    boolean z3 = i4 == 0;
                    if (bi8.f0()) {
                        kg8.e("UploadInfo", "initWaitContent, , mediaType=" + i3 + "isUpload:" + z3, null);
                    }
                    if (z2) {
                        if (z3) {
                            this.e += i2;
                        } else {
                            this.g += i2;
                        }
                    } else if (z3) {
                        this.f += i2;
                    } else {
                        this.h += i2;
                    }
                }
                if (bi8.f0()) {
                    kg8.K("UploadInfo", "initWaitContent, count progress:[cntUploading   image/video=" + this.e + "/" + this.f + "][cntDownloading image/video=" + this.g + "/" + this.h + "]", null);
                }
            }
            if (cursor3 != null && cursor2.getCount() > 0 && cursor2.getCount() > 0 && context != null) {
                if (bi8.f0()) {
                    StringBuilder sb = new StringBuilder("initContent, cursor count = ");
                    sb.append(cursor2.getCount());
                    sb.append(", isOrigin = ");
                    k3c.a(sb, this.f8362a, "UploadInfo", null);
                }
                int columnIndex = cursor3.getColumnIndex("media_type");
                int columnIndex2 = cursor3.getColumnIndex("_file_download_status");
                int columnIndex3 = cursor3.getColumnIndex("_global_id");
                int columnIndex4 = cursor3.getColumnIndex("_file_id");
                int columnIndex5 = cursor3.getColumnIndex("_data");
                int columnIndex6 = cursor3.getColumnIndex("local_file_status");
                int columnIndex7 = cursor3.getColumnIndex("bucket_id");
                int columnIndex8 = cursor3.getColumnIndex("_file_upload_status");
                while (cursor2.moveToNext() && (!this.b || (this.g <= 0 && this.h <= 0))) {
                    int i5 = cursor3.getInt(columnIndex);
                    int i6 = cursor3.getInt(columnIndex2);
                    int i7 = cursor3.getInt(columnIndex8);
                    String string = cursor3.getString(columnIndex3);
                    String string2 = cursor3.getString(columnIndex4);
                    String string3 = cursor3.getString(columnIndex5);
                    cursor3.getInt(columnIndex6);
                    long j2 = cursor3.getLong(columnIndex7);
                    if (!this.f8362a || i6 != 0 || (!TextUtils.isEmpty(string3) && d61.c(string3))) {
                        if (!TextUtils.isEmpty(string2) || (!TextUtils.isEmpty(string3) && d61.c(string3) && new tt7(string3).t() != 0)) {
                            boolean z4 = i5 == 1;
                            boolean z5 = i7 < 2;
                            String valueOf = String.valueOf(j2);
                            ArrayList h = nll.h(false);
                            boolean z6 = h != null && !h.isEmpty() && h.contains(Integer.valueOf(Integer.parseInt(valueOf)));
                            if ((!z5 || !z6) && (!z5 || TextUtils.isEmpty(string))) {
                                if (z4) {
                                    if (z5) {
                                        this.e++;
                                    } else {
                                        this.g++;
                                    }
                                } else if (z5) {
                                    this.f++;
                                } else {
                                    this.h++;
                                }
                            }
                        } else if (bi8.f0()) {
                            if3.b("initContent, continue. uplload originalData=", string3, "UploadInfo", null);
                        }
                    } else if (bi8.f0()) {
                        if3.b("initContent, continue. download originalData=", string3, "UploadInfo", null);
                    }
                    columnIndex = columnIndex;
                    cursor3 = cursor2;
                }
                if (bi8.f0()) {
                    kg8.K("UploadInfo", "initContent, count progress:\n[cntUploading   image/video=" + this.e + "/" + this.f + "]\n[cntDownloading image/video=" + this.g + "/" + this.h + "]", null);
                }
            }
            c = 1;
        }
        boolean z7 = zArr[c];
        this.c = z7;
        boolean z8 = zArr[2];
        this.d = z8;
        if (bi8.f0()) {
            StringBuilder sb2 = new StringBuilder("UploadInfo, fileSyncState=");
            cm0.b(sb2, zArr[0], ", mIsUploading=", z7, ", mIsDownloading=");
            sb2.append(z8);
            kg8.F("UploadInfo", sb2.toString());
        }
    }
}
