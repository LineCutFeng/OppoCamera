package com.oplus.aiunit.vision;

import android.media.ExifInterface;
import android.text.TextUtils;
import com.oplus.aiunit.vision.jwb;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.foundation.exif.R$array;
import com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever;

/* compiled from: MediaExpandParser.java */
/* loaded from: classes9.dex */
public class ekc {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f3727a = zt4.f13129a.getResources().getStringArray(R$array.base_tagflags_prefixes);

    public static void a(jwb.a aVar, akc akc, ExifInterface exifInterface) {
        hte hte = new hte(2, (long) aVar.f6074a);
        long j = aVar.h;
        hte.g = j;
        long g = man.g(j, aVar.b);
        hte.f = g;
        akc.h = g;
        akc.g = man.h(aVar.b, aVar.c, g, exifInterface, hte);
        goc.b(hte);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x00d0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00e7, code lost:
        if (r9 != null) goto L_0x00e9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(com.oplus.aiunit.vision.jwb.a r9, com.oplus.aiunit.vision.akc r10, com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever r11) {
        /*
        // Method dump skipped, instructions count: 269
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ekc.b(com.oplus.aiunit.vision.jwb$a, com.oplus.aiunit.vision.akc, com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever):void");
    }

    public static int c(String str) {
        int length;
        char charAt;
        if (TextUtils.isEmpty(str) || (length = str.length()) == 0 || (charAt = str.charAt(0)) < '0' || charAt > '9') {
            return 0;
        }
        int i = charAt - '0';
        int i2 = 1;
        while (i2 < length) {
            int i3 = i2 + 1;
            char charAt2 = str.charAt(i2);
            if (charAt2 < '0' || charAt2 > '9') {
                break;
            }
            i = (i * 10) + (charAt2 - '0');
            i2 = i3;
        }
        return i;
    }

    public static void d(jwb.a aVar, akc akc, IMediaMetadataRetriever iMediaMetadataRetriever) {
        String extractMetadata = iMediaMetadataRetriever.extractMetadata(7);
        String k = jkn.k(iMediaMetadataRetriever, aVar.b);
        String extractMetadata2 = iMediaMetadataRetriever.extractMetadata(40);
        long c = ae7.c(k, f3727a);
        if (c != -1 && !t0d.g(extractMetadata2)) {
            akc.e = c;
        }
        if (y11.i.a() && nw7.a(aVar.b) && extractMetadata == null && !TextUtils.isEmpty(k)) {
            akc.m = k;
        }
    }

    public static void e(jwb.a aVar, akc akc, IMediaMetadataRetriever iMediaMetadataRetriever) {
        long j = aVar.s;
        if (jkn.i(aVar.b)) {
            if (j == -1) {
                j = 64;
            } else {
                j |= 64;
            }
        }
        if (String.valueOf(7).equals(iMediaMetadataRetriever.extractMetadata(36))) {
            if (j == -1) {
                j = 512;
            } else {
                j |= 512;
            }
        }
        akc.f = j;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x015a  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x014e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void f(com.oplus.aiunit.vision.jwb.a r17, com.oplus.aiunit.vision.akc r18, android.media.ExifInterface r19, java.util.ArrayList r20) {
        /*
        // Method dump skipped, instructions count: 369
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ekc.f(com.oplus.aiunit.vision.jwb$a, com.oplus.aiunit.vision.akc, android.media.ExifInterface, java.util.ArrayList):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0069, code lost:
        if (r6.getExtensionData(com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant.KEY_PORTRAIT_BLUR_CAMERA_REAR_CONFIG) != null) goto L_0x006b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00d6, code lost:
        if (r13.getExtensionData("watermark.params") != null) goto L_0x00d8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00f2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long g(long r17, android.media.ExifInterface r19, java.lang.String r20, int r21) {
        /*
        // Method dump skipped, instructions count: 376
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ekc.g(long, android.media.ExifInterface, java.lang.String, int):long");
    }
}
