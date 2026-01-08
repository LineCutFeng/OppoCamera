package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Size;
import com.oplus.aiunit.vision.jwb;
import com.oplus.gallery.foundation.exif.R$array;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever;
import java.io.FileDescriptor;
import kotlin.Pair;

/* compiled from: ScopedStorageMediaExpandParser.java */
/* loaded from: classes9.dex */
public final class xfj extends ekc {
    public static final String[] f = zt4.f13129a.getResources().getStringArray(R$array.base_tagflags_prefixes);
    public static final Long g = -1L;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final ContentResolver e;

    public xfj(ContentResolver contentResolver) {
        if (contentResolver != null) {
            this.e = contentResolver;
            this.b = bq4.b("feature_is_support_ultra_hdr");
            this.c = bq4.b("feature_is_support_olive");
            this.d = bq4.b("feature_is_support_olive_hdr_video");
            return;
        }
        throw new NullPointerException("ContentResolver must not be null");
    }

    public static int h(ParcelFileDescriptor parcelFileDescriptor, long j, long j2) {
        int parseInt;
        int i = 0;
        try {
            IMediaMetadataRetriever create = IMediaMetadataRetriever.create(IMediaMetadataRetriever.MediaMetadataRetrieverVendor.DEFAULT);
            create.setDataSource(parcelFileDescriptor.getFileDescriptor(), j, j2);
            String extractMetadata = create.extractMetadata(9);
            if (!TextUtils.isEmpty(extractMetadata) && (parseInt = Integer.parseInt(extractMetadata)) > 0) {
                i = parseInt;
            }
            create.close();
        } catch (Exception e) {
            kg8.l("ScopedStorageMediaExpandParser", 3, "[extractOliveDuration] extract olive duration error, e:" + e, null);
        }
        return i;
    }

    public static Pair i(eqa eqa, Size size, Size size2) {
        boolean z;
        jsn f8 = eqa.f8(size);
        t90 G3 = eqa.G3();
        if (!f8.i() || G3 == null) {
            z = false;
        } else {
            z = true;
        }
        if (z && (G3.d() || G3.c())) {
            RectF rectF = G3.f;
            Size size3 = new Size((int) rectF.width(), (int) rectF.height());
            RectF rectF2 = G3.g;
            if (rectF2 != null) {
                size2 = new Size((int) rectF2.width(), (int) rectF2.height());
            }
            size = size3;
        }
        return new Pair(size, size2);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:7:0x0020 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.akc j(android.content.ContentResolver r7, com.oplus.aiunit.vision.jwb.a r8, com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever r9) {
        /*
            java.lang.String r0 = "getVideoMediaExpandByMediaId, e:"
            android.net.Uri r1 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI
            int r2 = r8.f6074a
            java.lang.String r2 = java.lang.String.valueOf(r2)
            android.net.Uri r1 = android.net.Uri.withAppendedPath(r1, r2)
            android.net.Uri r1 = android.provider.MediaStore.setRequireOriginal(r1)
            java.lang.String r2 = "ScopedStorageMediaExpandParser"
            r3 = 0
            if (r7 != 0) goto L_0x0023
            java.lang.String r7 = "getVideoMediaExpandByMediaId, contentResolver is null"
            com.oplus.aiunit.vision.kg8.K(r2, r7, r3)     // Catch: Exception -> 0x00c8, all -> 0x0020
            r9.release()
            return r3
        L_0x0020:
            r7 = move-exception
            goto L_0x00df
        L_0x0023:
            java.lang.String r4 = "r"
            android.os.ParcelFileDescriptor r7 = r7.openFileDescriptor(r1, r4)     // Catch: Exception -> 0x00c8, all -> 0x0020
            if (r7 != 0) goto L_0x0035
            java.lang.String r8 = "getVideoMediaExpandByMediaId, descriptor is null"
            com.oplus.aiunit.vision.kg8.K(r2, r8, r3)     // Catch: Exception -> 0x0032, all -> 0x00dc
            goto L_0x0040
        L_0x0032:
            r8 = move-exception
            goto L_0x00cb
        L_0x0035:
            java.io.FileDescriptor r1 = r7.getFileDescriptor()     // Catch: Exception -> 0x0032, all -> 0x00dc
            if (r1 != 0) goto L_0x0047
            java.lang.String r8 = "getVideoMediaExpandByMediaId, fileDescriptor is null"
            com.oplus.aiunit.vision.kg8.K(r2, r8, r3)     // Catch: Exception -> 0x0032, all -> 0x00dc
        L_0x0040:
            r9.release()
            com.oplus.aiunit.vision.yfa.a(r7)
            return r3
        L_0x0047:
            r9.setDataSource(r1)     // Catch: Exception -> 0x0032, all -> 0x00dc
            com.oplus.aiunit.vision.akc r1 = new com.oplus.aiunit.vision.akc     // Catch: Exception -> 0x0032, all -> 0x00dc
            r1.<init>()     // Catch: Exception -> 0x0032, all -> 0x00dc
            int r4 = r8.f6074a     // Catch: Exception -> 0x0032, all -> 0x00dc
            r1.f1965a = r4     // Catch: Exception -> 0x0032, all -> 0x00dc
            r4 = 23
            java.lang.String r4 = r9.extractMetadata(r4)     // Catch: Exception -> 0x0032, all -> 0x00dc
            float[] r4 = com.oplus.aiunit.vision.ikb.b(r4)     // Catch: Exception -> 0x0032, all -> 0x00dc
            r5 = 0
            r5 = r4[r5]     // Catch: Exception -> 0x0032, all -> 0x00dc
            double r5 = (double) r5     // Catch: Exception -> 0x0032, all -> 0x00dc
            r1.c = r5     // Catch: Exception -> 0x0032, all -> 0x00dc
            r5 = 1
            r4 = r4[r5]     // Catch: Exception -> 0x0032, all -> 0x00dc
            double r4 = (double) r4     // Catch: Exception -> 0x0032, all -> 0x00dc
            r1.d = r4     // Catch: Exception -> 0x0032, all -> 0x00dc
            com.oplus.aiunit.vision.ekc.d(r8, r1, r9)     // Catch: Exception -> 0x0032, all -> 0x00dc
            com.oplus.aiunit.vision.ekc.e(r8, r1, r9)     // Catch: Exception -> 0x0032, all -> 0x00dc
            r4 = 18
            java.lang.String r4 = r9.extractMetadata(r4)     // Catch: Exception -> 0x0032, all -> 0x00dc
            r5 = 19
            java.lang.String r5 = r9.extractMetadata(r5)     // Catch: Exception -> 0x0032, all -> 0x00dc
            int r4 = com.oplus.aiunit.vision.ekc.c(r4)     // Catch: Exception -> 0x0032, all -> 0x00dc
            int r5 = com.oplus.aiunit.vision.ekc.c(r5)     // Catch: Exception -> 0x0032, all -> 0x00dc
            if (r4 <= 0) goto L_0x009e
            if (r5 <= 0) goto L_0x009e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: Exception -> 0x0032, all -> 0x00dc
            r6.<init>()     // Catch: Exception -> 0x0032, all -> 0x00dc
            r6.append(r4)     // Catch: Exception -> 0x0032, all -> 0x00dc
            java.lang.String r4 = "x"
            r6.append(r4)     // Catch: Exception -> 0x0032, all -> 0x00dc
            r6.append(r5)     // Catch: Exception -> 0x0032, all -> 0x00dc
            java.lang.String r4 = r6.toString()     // Catch: Exception -> 0x0032, all -> 0x00dc
            r1.j = r4     // Catch: Exception -> 0x0032, all -> 0x00dc
        L_0x009e:
            r4 = 24
            java.lang.String r4 = r9.extractMetadata(r4)     // Catch: Exception -> 0x0032, all -> 0x00dc
            int r4 = com.oplus.aiunit.vision.ekc.c(r4)     // Catch: Exception -> 0x0032, all -> 0x00dc
            r1.i = r4     // Catch: Exception -> 0x0032, all -> 0x00dc
            r4 = 9
            java.lang.String r4 = r9.extractMetadata(r4)     // Catch: Exception -> 0x0032, all -> 0x00dc
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: Exception -> 0x0032, all -> 0x00dc
            if (r5 != 0) goto L_0x00be
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: Exception -> 0x0032, all -> 0x00dc
            if (r4 <= 0) goto L_0x00be
            r1.k = r4     // Catch: Exception -> 0x0032, all -> 0x00dc
        L_0x00be:
            com.oplus.aiunit.vision.ekc.b(r8, r1, r9)     // Catch: Exception -> 0x0032, all -> 0x00dc
            r9.release()
            com.oplus.aiunit.vision.yfa.a(r7)
            return r1
        L_0x00c8:
            r7 = move-exception
            r8 = r7
            r7 = r3
        L_0x00cb:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: all -> 0x00dc
            r1.<init>(r0)     // Catch: all -> 0x00dc
            r1.append(r8)     // Catch: all -> 0x00dc
            java.lang.String r8 = r1.toString()     // Catch: all -> 0x00dc
            com.oplus.aiunit.vision.kg8.K(r2, r8, r3)     // Catch: all -> 0x00dc
            goto L_0x0040
        L_0x00dc:
            r8 = move-exception
            r3 = r7
            r7 = r8
        L_0x00df:
            r9.release()
            com.oplus.aiunit.vision.yfa.a(r3)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xfj.j(android.content.ContentResolver, com.oplus.aiunit.vision.jwb$a, com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever):com.oplus.aiunit.vision.akc");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:19:0x0078 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x007a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x007c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:41:0x0018 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean k(int r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "thumb_globalid"
            java.lang.String r1 = "ScopedStorageMediaExpandParser"
            java.lang.String r2 = "isCloudCompressedFile, get gid failed. e="
            java.lang.String r3 = "isCloudCompressedFile, not found. e="
            boolean r4 = android.text.TextUtils.isEmpty(r9)
            r5 = 0
            if (r4 != 0) goto L_0x00bc
            boolean r4 = com.oplus.aiunit.vision.d61.c(r9)
            if (r4 != 0) goto L_0x0018
            goto L_0x00bc
        L_0x0018:
            r4 = 0
            r6 = 1
            com.oplus.aiunit.vision.yce$a r7 = new com.oplus.aiunit.vision.yce$a     // Catch: FileNotFoundException -> 0x009c, IOException | JSONException -> 0x0089, Exception -> 0x0080, all -> 0x007e
            r7.<init>()     // Catch: FileNotFoundException -> 0x009c, IOException | JSONException -> 0x0089, Exception -> 0x0080, all -> 0x007e
            r7.a(r9)     // Catch: FileNotFoundException -> 0x009c, IOException | JSONException -> 0x0089, Exception -> 0x0080, all -> 0x007e
            if (r8 <= 0) goto L_0x0029
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch: FileNotFoundException -> 0x009c, IOException | JSONException -> 0x0089, Exception -> 0x0080, all -> 0x007e
            goto L_0x002a
        L_0x0029:
            r8 = r4
        L_0x002a:
            r7.e = r8     // Catch: FileNotFoundException -> 0x009c, IOException | JSONException -> 0x0089, Exception -> 0x0080, all -> 0x007e
            java.lang.Boolean r8 = java.lang.Boolean.TRUE     // Catch: FileNotFoundException -> 0x009c, IOException | JSONException -> 0x0089, Exception -> 0x0080, all -> 0x007e
            r7.c = r8     // Catch: FileNotFoundException -> 0x009c, IOException | JSONException -> 0x0089, Exception -> 0x0080, all -> 0x007e
            com.oplus.aiunit.vision.yce r8 = new com.oplus.aiunit.vision.yce     // Catch: FileNotFoundException -> 0x009c, IOException | JSONException -> 0x0089, Exception -> 0x0080, all -> 0x007e
            r8.<init>(r7)     // Catch: FileNotFoundException -> 0x009c, IOException | JSONException -> 0x0089, Exception -> 0x0080, all -> 0x007e
            com.oplus.aiunit.vision.ut7 r9 = com.oplus.aiunit.vision.ut7.j()     // Catch: FileNotFoundException -> 0x009c, IOException | JSONException -> 0x0089, Exception -> 0x0080, all -> 0x007e
            android.content.Context r7 = com.oplus.aiunit.vision.zt4.f13129a     // Catch: FileNotFoundException -> 0x009c, IOException | JSONException -> 0x0089, Exception -> 0x0080, all -> 0x007e
            java.io.InputStream r8 = r9.a(r7, r8)     // Catch: FileNotFoundException -> 0x009c, IOException | JSONException -> 0x0089, Exception -> 0x0080, all -> 0x007e
            com.oplus.aiunit.vision.ahe r9 = new com.oplus.aiunit.vision.ahe     // Catch: FileNotFoundException -> 0x007c, IOException | JSONException -> 0x007a, Exception -> 0x0078, all -> 0x00b5
            r9.<init>()     // Catch: FileNotFoundException -> 0x007c, IOException | JSONException -> 0x007a, Exception -> 0x0078, all -> 0x00b5
            r9.k(r8)     // Catch: FileNotFoundException -> 0x007c, IOException | JSONException -> 0x007a, Exception -> 0x0078, all -> 0x00b5
            int r7 = com.oplus.aiunit.vision.ahe.g0     // Catch: FileNotFoundException -> 0x007c, IOException | JSONException -> 0x007a, Exception -> 0x0078, all -> 0x00b5
            com.oplus.aiunit.vision.ehe r9 = r9.i(r7)     // Catch: FileNotFoundException -> 0x007c, IOException | JSONException -> 0x007a, Exception -> 0x0078, all -> 0x00b5
            if (r9 == 0) goto L_0x00ae
            java.lang.String r9 = r9.f()     // Catch: FileNotFoundException -> 0x007c, IOException | JSONException -> 0x007a, Exception -> 0x0078, all -> 0x00b5
            boolean r7 = android.text.TextUtils.isEmpty(r9)     // Catch: FileNotFoundException -> 0x007c, IOException | JSONException -> 0x007a, Exception -> 0x0078, all -> 0x00b5
            if (r7 != 0) goto L_0x00ae
            boolean r7 = r9.contains(r0)     // Catch: FileNotFoundException -> 0x007c, IOException | JSONException -> 0x007a, Exception -> 0x0078, all -> 0x00b5
            if (r7 == 0) goto L_0x00ae
            java.lang.String r7 = "\u0000"
            int r7 = r9.indexOf(r7)     // Catch: FileNotFoundException -> 0x007c, IOException | JSONException -> 0x007a, Exception -> 0x0078, all -> 0x00b5
            int r7 = r7 + r6
            java.lang.String r9 = r9.substring(r7)     // Catch: FileNotFoundException -> 0x007c, IOException | JSONException -> 0x007a, Exception -> 0x0078, all -> 0x00b5
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: FileNotFoundException -> 0x007c, IOException | JSONException -> 0x007a, Exception -> 0x0078, all -> 0x00b5
            r7.<init>(r9)     // Catch: FileNotFoundException -> 0x007c, IOException | JSONException -> 0x007a, Exception -> 0x0078, all -> 0x00b5
            java.lang.Object r9 = r7.get(r0)     // Catch: FileNotFoundException -> 0x007c, IOException | JSONException -> 0x007a, Exception -> 0x0078, all -> 0x00b5
            java.lang.String r4 = r9.toString()     // Catch: FileNotFoundException -> 0x007c, IOException | JSONException -> 0x007a, Exception -> 0x0078, all -> 0x00b5
            goto L_0x00ae
        L_0x0078:
            r9 = move-exception
            goto L_0x0083
        L_0x007a:
            r9 = move-exception
            goto L_0x008c
        L_0x007c:
            r9 = move-exception
            goto L_0x009f
        L_0x007e:
            r8 = move-exception
            goto L_0x00b8
        L_0x0080:
            r8 = move-exception
            r9 = r8
            r8 = r4
        L_0x0083:
            java.lang.String r0 = "isCloudCompressedFile, err cannot set exif"
            com.oplus.aiunit.vision.kg8.o(r1, r0, r9)     // Catch: all -> 0x00b5
            goto L_0x00ae
        L_0x0089:
            r8 = move-exception
            r9 = r8
            r8 = r4
        L_0x008c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x00b5
            r0.<init>(r2)     // Catch: all -> 0x00b5
            r0.append(r9)     // Catch: all -> 0x00b5
            java.lang.String r9 = r0.toString()     // Catch: all -> 0x00b5
            com.oplus.aiunit.vision.kg8.o(r1, r9, r4)     // Catch: all -> 0x00b5
            goto L_0x00ae
        L_0x009c:
            r8 = move-exception
            r9 = r8
            r8 = r4
        L_0x009f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x00b5
            r0.<init>(r3)     // Catch: all -> 0x00b5
            r0.append(r9)     // Catch: all -> 0x00b5
            java.lang.String r9 = r0.toString()     // Catch: all -> 0x00b5
            com.oplus.aiunit.vision.kg8.o(r1, r9, r4)     // Catch: all -> 0x00b5
        L_0x00ae:
            com.oplus.aiunit.vision.yfa.a(r8)
            if (r4 == 0) goto L_0x00b4
            r5 = r6
        L_0x00b4:
            return r5
        L_0x00b5:
            r9 = move-exception
            r4 = r8
            r8 = r9
        L_0x00b8:
            com.oplus.aiunit.vision.yfa.a(r4)
            throw r8
        L_0x00bc:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xfj.k(int, java.lang.String):boolean");
    }

    public static void m(ExifInterface exifInterface, akc akc) {
        float[] a2 = ikb.a();
        exifInterface.getLatLong(a2);
        akc.c = (double) a2[0];
        akc.d = (double) a2[1];
        int attributeInt = exifInterface.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, -1);
        if (attributeInt != -1) {
            akc.i = b.m(attributeInt);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a2 A[Catch: Exception -> 0x00a6, TRY_ENTER, TRY_LEAVE, TryCatch #8 {Exception -> 0x00a6, blocks: (B:12:0x004c, B:41:0x00a2), top: B:55:0x004c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void o(android.os.ParcelFileDescriptor r6, android.media.ExifInterface r7, java.util.HashMap r8) {
        /*
        // Method dump skipped, instructions count: 232
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xfj.o(android.os.ParcelFileDescriptor, android.media.ExifInterface, java.util.HashMap):void");
    }

    public final long l(long j, jwb.a aVar, FileDescriptor fileDescriptor) {
        if (!this.b) {
            return j;
        }
        int i = (j > -1 ? 1 : (j == -1 ? 0 : -1));
        if (i != 0 && (j & 2097152) != 0) {
            return j;
        }
        boolean g2 = ihe.g(fileDescriptor);
        if (bi8.B()) {
            StringBuilder sb = new StringBuilder("[modifyTagFlagsForUHDRImage] tagFlags:");
            sb.append(j);
            sb.append(" ,isUHdrImage:");
            sb.append(g2);
            sb.append(" ,mMediaId:");
            d3c.a(sb, aVar.f6074a, "ScopedStorageMediaExpandParser", null);
        }
        if (!g2) {
            return j;
        }
        if (i == 0) {
            j = 0;
        }
        return j | 2097152;
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0113  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long n(long r20, com.oplus.aiunit.vision.jwb.a r22, android.os.ParcelFileDescriptor r23, java.util.ArrayList r24, com.oplus.aiunit.vision.akc r25, java.util.HashMap r26) {
        /*
        // Method dump skipped, instructions count: 676
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xfj.n(long, com.oplus.aiunit.vision.jwb$a, android.os.ParcelFileDescriptor, java.util.ArrayList, com.oplus.aiunit.vision.akc, java.util.HashMap):long");
    }
}
