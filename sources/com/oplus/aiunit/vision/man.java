package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* compiled from: ValueCheckUtils.java */
/* loaded from: classes9.dex */
public final class man {

    /* renamed from: a  reason: collision with root package name */
    public static final String f7100a = oj5.i.c();
    public static final String b = oj5.m.c();
    public static final SimpleDateFormat c;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd'T'HHmmss");
        c = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    public static void a(hte hte) {
        String str;
        tt7 tt7 = new tt7(hte.h);
        String str2 = hte.c;
        StringBuilder sb = new StringBuilder("exists=");
        sb.append(tt7.e());
        sb.append(", lastModified=");
        sb.append(tt7.r());
        sb.append(", size=");
        sb.append(tt7.t());
        sb.append(",");
        try {
            BasicFileAttributes readAttributes = ((BasicFileAttributeView) Files.getFileAttributeView(Paths.get(hte.h, new String[0]), BasicFileAttributeView.class, LinkOption.NOFOLLOW_LINKS)).readAttributes();
            str = "creationTime=" + readAttributes.creationTime().toMillis() + ", lastAccessTime=" + readAttributes.lastAccessTime().toMillis() + ", lastModifiedTime=" + readAttributes.lastModifiedTime().toMillis();
        } catch (Exception e) {
            kg8.o("ValueCheckUtils", "createOtherTimeInfo, error: " + e, null);
            str = "getOtherTimeFail=" + e;
        }
        sb.append(str);
        hte.b(str2, sb.toString());
        hte.c = "EXCEPTION";
    }

    public static boolean b(String str, String str2) {
        boolean z = false;
        if (str2 == null) {
            return false;
        }
        String g = OplusEnvironment.g();
        String e = OplusEnvironment.e();
        if ((g != null && str.equalsIgnoreCase(g.concat(str2))) || ((e != null && str.equalsIgnoreCase(e.concat(str2))) || (ps7.m() && str.equalsIgnoreCase("/storage/emulated/999".concat(str2))))) {
            z = true;
        }
        if (bi8.f2380a && z) {
            kg8.d("ValueCheckUtils", "checkNeedComputeTaken relativeDir=".concat(str2));
        }
        return z;
    }

    public static long c(String str, boolean z, @NonNull hte hte) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int lastIndexOf = str.lastIndexOf(tt7.d);
        int lastIndexOf2 = str.lastIndexOf(46);
        if (lastIndexOf <= 0 || lastIndexOf2 <= 0 || lastIndexOf >= lastIndexOf2) {
            return 0;
        }
        String substring = str.substring(0, lastIndexOf);
        String substring2 = str.substring(lastIndexOf + 1, lastIndexOf2);
        String str2 = f7100a;
        if (z) {
            if (b(substring, str2)) {
                hte.c = "NAME_CAMERA_DIR_VIDEO";
                return d(substring2, "'VID'yyyyMMddHHmmss");
            }
        } else if (b(substring, str2)) {
            hte.c = "NAME_CAMERA_DIR_IMAGE";
            return d(substring2, "'IMG'yyyyMMddHHmmss");
        } else if (b(substring, b)) {
            hte.c = "NAME_SCREENSHOT_DIR_IMAGE";
            return d(substring2, "'Screenshot_'yyyy-MM-dd-HH-mm-ss-SS");
        } else if (b(substring, "/tencent/micromsg")) {
            hte.c = "NAME_MICROMSG_DIR_IMAGE";
            return e(substring2);
        } else if (b(substring, "/tencent/micromsg/weixin") || b(substring, "/Tencent/MicroMsg/WeChat")) {
            hte.c = "NAME_WECHAT_DIR_IMAGE";
            return f(substring2);
        } else if (b(substring, "/QQ_Screenshot")) {
            hte.c = "NAME_QQ_SCREENSHOT_DIR_IMAGE";
            if (!TextUtils.isEmpty(substring2)) {
                try {
                } catch (Exception unused) {
                    return 0;
                }
            }
            return Long.parseLong(substring2);
        } else if (b(substring, (String) y11.g.f12353a.getValue())) {
            hte.c = "NAME_SHARE_SCREENSHOT_DIR_IMAGE";
            long d = d(substring2, "'Screenshot_'yyyy-MM-dd-HH-mm-ss-SS");
            if (d == 0) {
                hte.c = "NAME_SHARE_CAMERA_DIR_IMAGE";
                d = d(substring2, "'IMG'yyyyMMddHHmmss");
            }
            if (d == 0) {
                hte.c = "NAME_SHARE_MICROMSG_DIR_IMAGE";
                d = e(substring2);
            }
            if (d != 0) {
                return d;
            }
            hte.c = "NAME_SHARE_WECHAT_DIR_IMAGE";
            return f(substring2);
        }
        return 0;
    }

    public static long d(String str, String str2) {
        try {
            return (new SimpleDateFormat(str2).parse(str).getTime() / 1000) * 1000;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static long e(String str) {
        int indexOf;
        if (TextUtils.isEmpty(str) || (indexOf = str.indexOf("_")) <= 0 || indexOf >= str.length() - 1 || indexOf != str.lastIndexOf("_")) {
            return 0;
        }
        try {
            return Long.parseLong(str.substring(0, indexOf));
        } catch (Exception unused) {
            return 0;
        }
    }

    public static long f(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            if (str.startsWith("mmexport")) {
                return Long.parseLong(str.substring(8));
            }
            if (str.startsWith("wx_camera_")) {
                return Long.parseLong(str.substring(10));
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static long g(long j, String str) {
        if (l(j)) {
            return j;
        }
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return new tt7(str).r() / 1000;
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x016e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long h(java.lang.String r24, long r25, long r27, android.media.ExifInterface r29, @androidx.annotation.NonNull com.oplus.aiunit.vision.hte r30) {
        /*
        // Method dump skipped, instructions count: 519
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.man.h(java.lang.String, long, long, android.media.ExifInterface, com.oplus.aiunit.vision.hte):long");
    }

    public static boolean i(hte hte, long j, long j2, boolean z) {
        if (hte.b != 2 || !l(j2)) {
            return false;
        }
        long c2 = c(hte.h, z, hte);
        if (k(c2)) {
            hte.d = c2;
            return true;
        }
        long j3 = j2 * 1000;
        if (j3 >= j) {
            return false;
        }
        hte.c = "DATE_MODIFIED";
        hte.d = j3;
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x004e A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x000e, B:6:0x0018, B:7:0x001c, B:9:0x0029, B:11:0x002f, B:13:0x0048, B:15:0x004e, B:18:0x0052, B:19:0x006a, B:21:0x0074, B:23:0x0080, B:26:0x0084, B:30:0x0089, B:32:0x0093, B:35:0x0097, B:37:0x00b2, B:40:0x00ba, B:42:0x00bf), top: B:49:0x000e, inners: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0052 A[Catch: all -> 0x00c4, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x000e, B:6:0x0018, B:7:0x001c, B:9:0x0029, B:11:0x002f, B:13:0x0048, B:15:0x004e, B:18:0x0052, B:19:0x006a, B:21:0x0074, B:23:0x0080, B:26:0x0084, B:30:0x0089, B:32:0x0093, B:35:0x0097, B:37:0x00b2, B:40:0x00ba, B:42:0x00bf), top: B:49:0x000e, inners: #0 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized long j(java.lang.String r13, long r14, long r16, com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever r18, @androidx.annotation.NonNull com.oplus.aiunit.vision.hte r19) {
        /*
            r1 = r13
            r7 = r14
            r0 = r18
            r9 = r19
            java.lang.String r2 = "error="
            java.lang.String r3 = "resultFromName="
            java.lang.Class<com.oplus.aiunit.vision.man> r10 = com.oplus.aiunit.vision.man.class
            monitor-enter(r10)
            r9.h = r1     // Catch: all -> 0x00c4
            r9.e = r7     // Catch: all -> 0x00c4
            r4 = 0
            r9.d = r4     // Catch: all -> 0x00c4
            if (r0 == 0) goto L_0x006a
            java.lang.String r6 = "VIDEO_FILE"
            r9.c = r6     // Catch: all -> 0x00c4
            java.text.SimpleDateFormat r6 = com.oplus.aiunit.vision.man.c     // Catch: Exception -> 0x002e, all -> 0x00c4
            r11 = 5
            java.lang.String r0 = r0.extractMetadata(r11)     // Catch: Exception -> 0x002e, all -> 0x00c4
            java.util.Date r0 = r6.parse(r0)     // Catch: Exception -> 0x002e, all -> 0x00c4
            if (r0 == 0) goto L_0x0047
            long r11 = r0.getTime()     // Catch: Exception -> 0x002e, all -> 0x00c4
            goto L_0x0048
        L_0x002e:
            r0 = move-exception
            java.lang.String r6 = "ValueCheckUtils"
            java.lang.String r11 = "parseVideoDateTaken error:"
            com.oplus.aiunit.vision.kg8.o(r6, r11, r0)     // Catch: all -> 0x00c4
            java.lang.String r6 = r9.c     // Catch: all -> 0x00c4
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: all -> 0x00c4
            r11.<init>(r2)     // Catch: all -> 0x00c4
            r11.append(r0)     // Catch: all -> 0x00c4
            java.lang.String r0 = r11.toString()     // Catch: all -> 0x00c4
            r9.b(r6, r0)     // Catch: all -> 0x00c4
        L_0x0047:
            r11 = r4
        L_0x0048:
            boolean r0 = com.oplus.aiunit.vision.uam.D(r11)     // Catch: all -> 0x00c4
            if (r0 == 0) goto L_0x0052
            r9.d = r11     // Catch: all -> 0x00c4
            monitor-exit(r10)
            return r11
        L_0x0052:
            java.lang.String r0 = r9.c     // Catch: all -> 0x00c4
            java.lang.Long r2 = java.lang.Long.valueOf(r11)     // Catch: all -> 0x00c4
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x00c4
            java.lang.String r11 = "result="
            r6.<init>(r11)     // Catch: all -> 0x00c4
            r6.append(r2)     // Catch: all -> 0x00c4
            java.lang.String r2 = r6.toString()     // Catch: all -> 0x00c4
            r9.b(r0, r2)     // Catch: all -> 0x00c4
        L_0x006a:
            java.lang.String r0 = "OLD_DATE_TAKEN"
            r9.c = r0     // Catch: all -> 0x00c4
            boolean r0 = com.oplus.aiunit.vision.uam.D(r14)     // Catch: all -> 0x00c4
            if (r0 == 0) goto L_0x0088
            r6 = 1
            r1 = r19
            r2 = r14
            r4 = r16
            boolean r0 = i(r1, r2, r4, r6)     // Catch: all -> 0x00c4
            if (r0 == 0) goto L_0x0084
            long r0 = r9.d     // Catch: all -> 0x00c4
            monitor-exit(r10)
            return r0
        L_0x0084:
            r9.d = r7     // Catch: all -> 0x00c4
            monitor-exit(r10)
            return r7
        L_0x0088:
            r0 = 1
            long r0 = c(r13, r0, r9)     // Catch: all -> 0x00c4
            boolean r2 = k(r0)     // Catch: all -> 0x00c4
            if (r2 == 0) goto L_0x0097
            r9.d = r0     // Catch: all -> 0x00c4
            monitor-exit(r10)
            return r0
        L_0x0097:
            java.lang.String r2 = r9.c     // Catch: all -> 0x00c4
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x00c4
            r6.<init>(r3)     // Catch: all -> 0x00c4
            r6.append(r0)     // Catch: all -> 0x00c4
            java.lang.String r0 = r6.toString()     // Catch: all -> 0x00c4
            r9.b(r2, r0)     // Catch: all -> 0x00c4
            java.lang.String r0 = "DATE_MODIFIED"
            r9.c = r0     // Catch: all -> 0x00c4
            boolean r0 = l(r16)     // Catch: all -> 0x00c4
            if (r0 == 0) goto L_0x00ba
            r0 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r16
            r9.d = r0     // Catch: all -> 0x00c4
            monitor-exit(r10)
            return r0
        L_0x00ba:
            int r0 = r9.b     // Catch: all -> 0x00c4
            r1 = 2
            if (r0 != r1) goto L_0x00c2
            a(r19)     // Catch: all -> 0x00c4
        L_0x00c2:
            monitor-exit(r10)
            return r4
        L_0x00c4:
            r0 = move-exception
            monitor-exit(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.man.j(java.lang.String, long, long, com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever, com.oplus.aiunit.vision.hte):long");
    }

    public static boolean k(long j) {
        if (j <= 631123200000L || j >= 2522880000000L) {
            return false;
        }
        return true;
    }

    public static boolean l(long j) {
        uam.k kVar = uam.f10726a;
        if (j <= 0 || j >= 2522880000L) {
            return false;
        }
        return true;
    }
}
