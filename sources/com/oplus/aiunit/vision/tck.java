package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.core.provider.FontsContractCompat;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumFileResponse;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumUserResponse;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumEntity.kt */
/* loaded from: classes8.dex */
public final class tck {

    /* renamed from: a  reason: collision with root package name */
    public final String f10291a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final int l;
    public final int m;
    public final long n;
    public final long o;
    public final int p;
    public final String q;
    public final String r;

    /* compiled from: SharedAlbumEntity.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        /* JADX INFO: finally extract failed */
        public static List a(Cursor cursor) {
            int i;
            String str = "getString(...)";
            try {
                if (cursor != null) {
                    try {
                        if (cursor.getCount() > 0) {
                            ArrayList arrayList = new ArrayList();
                            int columnIndex = cursor.getColumnIndex("media_type");
                            int columnIndex2 = cursor.getColumnIndex("_id");
                            int columnIndex3 = cursor.getColumnIndex("global_id");
                            int columnIndex4 = cursor.getColumnIndex("album_id");
                            int columnIndex5 = cursor.getColumnIndex("user_id");
                            int columnIndex6 = cursor.getColumnIndex("md5");
                            int columnIndex7 = cursor.getColumnIndex(FontsContractCompat.Columns.FILE_ID);
                            int columnIndex8 = cursor.getColumnIndex(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
                            int columnIndex9 = cursor.getColumnIndex("duration");
                            int columnIndex10 = cursor.getColumnIndex("height");
                            int columnIndex11 = cursor.getColumnIndex("width");
                            int columnIndex12 = cursor.getColumnIndex("file_size");
                            int columnIndex13 = cursor.getColumnIndex("file_check");
                            ArrayList arrayList2 = arrayList;
                            int columnIndex14 = cursor.getColumnIndex(AppIds.CREATE_TIME);
                            int columnIndex15 = cursor.getColumnIndex("upload_time");
                            int columnIndex16 = cursor.getColumnIndex("orientation");
                            int columnIndex17 = cursor.getColumnIndex("album_user_id");
                            int columnIndex18 = cursor.getColumnIndex("check_payload");
                            while (cursor.moveToNext()) {
                                String string = cursor.getString(columnIndex2);
                                Intrinsics.checkNotNullExpressionValue(string, str);
                                String string2 = cursor.getString(columnIndex3);
                                String string3 = cursor.getString(columnIndex4);
                                Intrinsics.checkNotNullExpressionValue(string3, str);
                                String string4 = cursor.getString(columnIndex5);
                                Intrinsics.checkNotNullExpressionValue(string4, str);
                                String string5 = cursor.getString(columnIndex6);
                                Intrinsics.checkNotNullExpressionValue(string5, str);
                                String string6 = cursor.getString(columnIndex7);
                                String string7 = cursor.getString(columnIndex8);
                                Intrinsics.checkNotNullExpressionValue(string7, str);
                                if (cursor.getInt(columnIndex) == 3) {
                                    i = 103;
                                } else {
                                    i = 101;
                                }
                                long j = cursor.getLong(columnIndex9);
                                long j2 = cursor.getLong(columnIndex10);
                                long j3 = cursor.getLong(columnIndex11);
                                int i2 = cursor.getInt(columnIndex12);
                                int i3 = cursor.getInt(columnIndex13);
                                long j4 = cursor.getLong(columnIndex14);
                                long j5 = cursor.getLong(columnIndex15);
                                columnIndex14 = columnIndex14;
                                int i4 = cursor.getInt(columnIndex16);
                                columnIndex16 = columnIndex16;
                                String string8 = cursor.getString(columnIndex17);
                                columnIndex17 = columnIndex17;
                                arrayList2.add(new tck(string, string2, string3, string4, string5, string6, string7, i, j, j2, j3, i2, i3, j4, j5, i4, string8, cursor.getString(columnIndex18)));
                                arrayList2 = arrayList2;
                                columnIndex15 = columnIndex15;
                                columnIndex2 = columnIndex2;
                                columnIndex3 = columnIndex3;
                                columnIndex4 = columnIndex4;
                                columnIndex5 = columnIndex5;
                                columnIndex = columnIndex;
                                columnIndex18 = columnIndex18;
                                str = str;
                            }
                            yfa.a(cursor);
                            return arrayList2;
                        }
                    } catch (UnsupportedOperationException e) {
                        kg8.o("SharedAlbumEntity", "getShareMediaByCursor", e);
                        yfa.a(cursor);
                        return CollectionsKt.emptyList();
                    }
                }
                List emptyList = CollectionsKt.emptyList();
                yfa.a(cursor);
                return emptyList;
            } catch (Throwable th) {
                yfa.a(cursor);
                throw th;
            }
        }

        public static tck b(SharedAlbumResponse sharedAlbumResponse) {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            int i;
            String str6;
            int i2;
            String str7;
            String filePath;
            String fileId;
            String userId;
            String globalId;
            Intrinsics.checkNotNullParameter(sharedAlbumResponse, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
            String albumId = sharedAlbumResponse.getAlbumId();
            if (albumId == null) {
                str = "";
            } else {
                str = albumId;
            }
            SharedAlbumFileResponse coverFile = sharedAlbumResponse.getCoverFile();
            if (coverFile == null || (globalId = coverFile.getGlobalId()) == null) {
                str2 = "";
            } else {
                str2 = globalId;
            }
            String albumId2 = sharedAlbumResponse.getAlbumId();
            if (albumId2 == null) {
                str3 = "";
            } else {
                str3 = albumId2;
            }
            SharedAlbumFileResponse coverFile2 = sharedAlbumResponse.getCoverFile();
            if (coverFile2 == null || (userId = coverFile2.getUserId()) == null) {
                str4 = "";
            } else {
                str4 = userId;
            }
            SharedAlbumFileResponse coverFile3 = sharedAlbumResponse.getCoverFile();
            if (coverFile3 == null || (fileId = coverFile3.getFileId()) == null) {
                str5 = "";
            } else {
                str5 = fileId;
            }
            SharedAlbumFileResponse coverFile4 = sharedAlbumResponse.getCoverFile();
            if (coverFile4 != null) {
                i = coverFile4.getType();
            } else {
                i = 101;
            }
            SharedAlbumFileResponse coverFile5 = sharedAlbumResponse.getCoverFile();
            if (coverFile5 == null || (filePath = coverFile5.getFilePath()) == null) {
                str6 = "";
            } else {
                str6 = filePath;
            }
            SharedAlbumFileResponse coverFile6 = sharedAlbumResponse.getCoverFile();
            if (coverFile6 != null) {
                i2 = coverFile6.getOrientation();
            } else {
                i2 = 0;
            }
            SharedAlbumUserResponse owner = sharedAlbumResponse.getOwner();
            if (owner != null) {
                str7 = owner.getUserId();
            } else {
                str7 = null;
            }
            return new tck(str, str2, str3, str4, "", str5, str6, i, 0, 400, 300, 0, 0, 0, 0, i2, str7, null);
        }
    }

    public tck(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, long j, long j2, long j3, int i2, int i3, long j4, long j5, int i4, String str8, String str9) {
        Intrinsics.checkNotNullParameter(str, "itemId");
        Intrinsics.checkNotNullParameter(str3, "albumId");
        Intrinsics.checkNotNullParameter(str4, "userId");
        Intrinsics.checkNotNullParameter(str5, "md5");
        Intrinsics.checkNotNullParameter(str7, "filePath");
        this.f10291a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = i;
        this.i = j;
        this.j = j2;
        this.k = j3;
        this.l = i2;
        this.m = i3;
        this.n = j4;
        this.o = j5;
        this.p = i4;
        this.q = str8;
        this.r = str9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tck)) {
            return false;
        }
        tck tck = (tck) obj;
        if (Intrinsics.areEqual(this.f10291a, tck.f10291a) && Intrinsics.areEqual(this.b, tck.b) && Intrinsics.areEqual(this.c, tck.c) && Intrinsics.areEqual(this.d, tck.d) && Intrinsics.areEqual(this.e, tck.e) && Intrinsics.areEqual(this.f, tck.f) && Intrinsics.areEqual(this.g, tck.g) && this.h == tck.h && this.i == tck.i && this.j == tck.j && this.k == tck.k && this.l == tck.l && this.m == tck.m && this.n == tck.n && this.o == tck.o && this.p == tck.p && Intrinsics.areEqual(this.q, tck.q) && Intrinsics.areEqual(this.r, tck.r)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int hashCode = this.f10291a.hashCode() * 31;
        int i4 = 0;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int b = nl.b(this.e, nl.b(this.d, nl.b(this.c, (hashCode + i) * 31, 31), 31), 31);
        String str2 = this.f;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int a2 = l65.a(this.p, u8b.a(this.o, u8b.a(this.n, l65.a(this.m, l65.a(this.l, u8b.a(this.k, u8b.a(this.j, u8b.a(this.i, l65.a(this.h, nl.b(this.g, (b + i2) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        String str3 = this.q;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i5 = (a2 + i3) * 31;
        String str4 = this.r;
        if (str4 != null) {
            i4 = str4.hashCode();
        }
        return i5 + i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SharedAlbumEntity(itemId=");
        sb.append(this.f10291a);
        sb.append(", globalId=");
        sb.append(this.b);
        sb.append(", albumId=");
        sb.append(this.c);
        sb.append(", userId=");
        sb.append(this.d);
        sb.append(", md5=");
        sb.append(this.e);
        sb.append(", fileId=");
        sb.append(this.f);
        sb.append(", filePath=");
        sb.append(this.g);
        sb.append(", type=");
        sb.append(this.h);
        sb.append(", duration=");
        sb.append(this.i);
        sb.append(", height=");
        sb.append(this.j);
        sb.append(", width=");
        sb.append(this.k);
        sb.append(", size=");
        sb.append(this.l);
        sb.append(", check=");
        sb.append(this.m);
        sb.append(", createTime=");
        sb.append(this.n);
        sb.append(", uploadTime=");
        sb.append(this.o);
        sb.append(", orientation=");
        sb.append(this.p);
        sb.append(", albumOwnerUserId=");
        sb.append(this.q);
        sb.append(", checkPayload=");
        return q15.a(sb, this.r, ')');
    }
}
