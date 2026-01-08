package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.tbluniformeditor.meicam.utils.NveEffectUtil;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.io.RandomAccessFile;
import java.util.Locale;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: MimeTypeUtils.kt */
/* loaded from: classes9.dex */
public final class t0d {
    @JvmStatic
    public static final byte[] a(RandomAccessFile randomAccessFile, int i) {
        Intrinsics.checkNotNullParameter(randomAccessFile, "randomAccessFile");
        try {
            Result.Companion companion = Result.Companion;
            byte[] bArr = new byte[4];
            randomAccessFile.seek((long) ((i - 4) - 4));
            if (randomAccessFile.read(bArr, 0, 4) < 4) {
                kg8.K("SuperTextImageUtils", "getMagicNumber,there may be a problem with the number of bytes read magicNumber.", null);
            }
            return bArr;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.o("SuperTextImageUtils", "getMagicNumber RandomAccessFile", c);
            }
            return new byte[0];
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String b(java.lang.String r4, java.lang.String r5) {
        /*
            r0 = 0
            r1 = 1
            if (r4 == 0) goto L_0x000d
            int r2 = r4.length()
            if (r2 != 0) goto L_0x000b
            goto L_0x000d
        L_0x000b:
            r2 = r0
            goto L_0x000e
        L_0x000d:
            r2 = r1
        L_0x000e:
            if (r2 != 0) goto L_0x003a
            java.lang.String r4 = com.oplus.gallery.standard_lib.file.utils.a.p(r4)
            if (r4 == 0) goto L_0x001f
            int r2 = r4.length()
            if (r2 != 0) goto L_0x001d
            goto L_0x001f
        L_0x001d:
            r2 = r0
            goto L_0x0020
        L_0x001f:
            r2 = r1
        L_0x0020:
            if (r2 != 0) goto L_0x003a
            android.webkit.MimeTypeMap r2 = android.webkit.MimeTypeMap.getSingleton()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r4 = r4.toLowerCase(r3)
            java.lang.String r3 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            java.lang.String r4 = r2.getMimeTypeFromExtension(r4)
            goto L_0x003b
        L_0x003a:
            r4 = 0
        L_0x003b:
            if (r4 == 0) goto L_0x0043
            int r2 = r4.length()
            if (r2 != 0) goto L_0x0044
        L_0x0043:
            r0 = r1
        L_0x0044:
            if (r0 == 0) goto L_0x0047
            goto L_0x0048
        L_0x0047:
            r5 = r4
        L_0x0048:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.t0d.b(java.lang.String, java.lang.String):java.lang.String");
    }

    public static String c(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (uri == null) {
            return null;
        }
        if (Intrinsics.areEqual(BusinessConstants.AI_RECALL_RESOURCE_FILE, uri.getScheme())) {
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            Intrinsics.checkNotNull(fileExtensionFromUrl);
            String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
            if (mimeTypeFromExtension != null) {
                return mimeTypeFromExtension;
            }
        }
        String type = context.getContentResolver().getType(uri);
        if (type == null) {
            return VideoUtils.IMAGE_UNSPECIFIED;
        }
        return type;
    }

    public static String d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("imei", "");
            jSONObject.put("mac", "");
            jSONObject.put("serialNum", "");
            jSONObject.put("hasPermission", "");
            jSONObject.put("wifissid", "");
            jSONObject.put("deviceName", "");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    @JvmStatic
    public static final String e(String str) {
        Intrinsics.checkNotNullParameter(str, "mimeType");
        if (k(str)) {
            return "jpg";
        }
        if (l(str)) {
            return NveEffectUtil.FILTER_PNG_SUFFIX;
        }
        if (o(str)) {
            return "webp";
        }
        if (h(str)) {
            return "gif";
        }
        if (StringsKt.k("image/heif", str)) {
            return "heif";
        }
        if (StringsKt.k("image/heic", str)) {
            return "heic";
        }
        if (f(str)) {
            return "bmp";
        }
        if (StringsKt.k("image/x-adobe-dng", str)) {
            return "dng";
        }
        if (StringsKt.k("video/mp4", str)) {
            return "mp4";
        }
        if (StringsKt.k("video/avi", str)) {
            return "avi";
        }
        if (StringsKt.k("video/quicktime", str)) {
            return "mov";
        }
        if (StringsKt.k("video/x-matroska", str)) {
            return "mkv";
        }
        if (StringsKt.k("video/mpeg", str)) {
            return "mpg";
        }
        if (StringsKt.k("video/3gpp", str)) {
            return "3gp";
        }
        if (StringsKt.k("video/x-flv", str)) {
            return "flv";
        }
        if (StringsKt.k("video/webm", str)) {
            return "webm";
        }
        return "";
    }

    @JvmStatic
    public static final boolean f(String str) {
        if (StringsKt.k("image/bmp", str) || StringsKt.k("image/x-ms-bmp", str)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean g(String str) {
        return Intrinsics.areEqual("video/dolby-vision", str);
    }

    @JvmStatic
    public static final boolean h(String str) {
        return StringsKt.k("image/gif", str);
    }

    @JvmStatic
    public static final boolean i(String str) {
        return StringsKt.k("image/heif", str) | StringsKt.k("image/heic", str);
    }

    @JvmStatic
    public static final boolean j(String str) {
        if (str != null) {
            return StringsKt.startsWith(str, "image/", true);
        }
        return false;
    }

    @JvmStatic
    public static final boolean k(String str) {
        return StringsKt.k("image/jpeg", str);
    }

    @JvmStatic
    public static final boolean l(String str) {
        return StringsKt.k("image/png", str);
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0028, code lost:
        if (r4.equals("image/x-nikon-nrw") == false) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0031, code lost:
        if (r4.equals("image/x-nikon-nef") == false) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003a, code lost:
        if (r4.equals("image/x-olympus-orf") == false) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0043, code lost:
        if (r4.equals("image/x-pentax-pef") == false) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004c, code lost:
        if (r4.equals("image/dng") == false) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0055, code lost:
        if (r4.equals("image/x-panasonic-rw2") == false) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005c, code lost:
        if (r4.equals("image/x-adobe-dng") != false) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0065, code lost:
        if (r4.equals("image/tiff") == false) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x006e, code lost:
        if (r4.equals("image/x-sony-arw") == false) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0077, code lost:
        if (r4.equals("image/x-samsung-srw") == false) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007a, code lost:
        r4 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001f, code lost:
        if (r4.equals("image/x-canon-cr2") == false) goto L_0x007c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean m(java.lang.String r4) {
        /*
            java.lang.String r0 = "image/x-adobe-dng"
            boolean r1 = kotlin.text.StringsKt.k(r0, r4)
            r2 = 1
            if (r1 != 0) goto L_0x0081
            java.lang.String r4 = android.content.Intent.normalizeMimeType(r4)
            r1 = 0
            if (r4 == 0) goto L_0x007c
            int r3 = r4.hashCode()
            switch(r3) {
                case -1635437028: goto L_0x0071;
                case -1594371159: goto L_0x0068;
                case -1487103447: goto L_0x005f;
                case -1423313290: goto L_0x0058;
                case -985160897: goto L_0x004f;
                case -879270295: goto L_0x0046;
                case -332763809: goto L_0x003d;
                case 1378106698: goto L_0x0034;
                case 2099152104: goto L_0x002b;
                case 2099152524: goto L_0x0022;
                case 2111234748: goto L_0x0019;
                default: goto L_0x0017;
            }
        L_0x0017:
            goto L_0x007c
        L_0x0019:
            java.lang.String r0 = "image/x-canon-cr2"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x007a
            goto L_0x007c
        L_0x0022:
            java.lang.String r0 = "image/x-nikon-nrw"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x007a
            goto L_0x007c
        L_0x002b:
            java.lang.String r0 = "image/x-nikon-nef"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x007a
            goto L_0x007c
        L_0x0034:
            java.lang.String r0 = "image/x-olympus-orf"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x007a
            goto L_0x007c
        L_0x003d:
            java.lang.String r0 = "image/x-pentax-pef"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x007a
            goto L_0x007c
        L_0x0046:
            java.lang.String r0 = "image/dng"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x007a
            goto L_0x007c
        L_0x004f:
            java.lang.String r0 = "image/x-panasonic-rw2"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x007a
            goto L_0x007c
        L_0x0058:
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x007c
            goto L_0x007a
        L_0x005f:
            java.lang.String r0 = "image/tiff"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x007a
            goto L_0x007c
        L_0x0068:
            java.lang.String r0 = "image/x-sony-arw"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x007a
            goto L_0x007c
        L_0x0071:
            java.lang.String r0 = "image/x-samsung-srw"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x007a
            goto L_0x007c
        L_0x007a:
            r4 = r2
            goto L_0x007d
        L_0x007c:
            r4 = r1
        L_0x007d:
            if (r4 == 0) goto L_0x0080
            goto L_0x0081
        L_0x0080:
            r2 = r1
        L_0x0081:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.t0d.m(java.lang.String):boolean");
    }

    @JvmStatic
    public static final boolean n(String str) {
        if (str != null) {
            return StringsKt.startsWith(str, "video/", true);
        }
        return false;
    }

    @JvmStatic
    public static final boolean o(String str) {
        return StringsKt.k("image/webp", str);
    }

    @JvmStatic
    public static final boolean p(Uri uri) {
        int i;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String uri2 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
        int q = StringsKt.q(uri2, "/");
        if (q < 0 || uri2.length() - 1 < (i = q + 1)) {
            kg8.o("MimeTypeUtils", "uriHasSuffix uri invalid", null);
            return false;
        }
        String substring = uri2.substring(i);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return StringsKt.e(substring, ".");
    }
}
