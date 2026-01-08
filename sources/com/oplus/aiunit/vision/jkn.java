package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.y11;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.business_lib.model.data.base.utils.OpVideoType;
import com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.io.IOException;
import java.util.Map;

/* compiled from: VideoTypeUtils.java */
/* loaded from: classes8.dex */
public final class jkn {
    @WorkerThread
    public static String a(qlc qlc) {
        if (qlc == null) {
            kg8.I("VideoTypeUtils", "getCodecType, return false because localVideo is null");
            return null;
        } else if (qlc.O(2097152) == 2097152) {
            return "video/dolby-vision";
        } else {
            String str = qlc.F;
            if (qlc.P() != 0 && str == null && qlc.G() == 3) {
                kg8.I("VideoTypeUtils", "getCodecType, parseCodecTypeFromRetriever!");
                str = j(zt4.f13129a, qlc.e());
                if (str == null) {
                    kg8.I("VideoTypeUtils", "getCodecType, parseCodecTypeFromRetriever return null");
                    str = "";
                } else {
                    qlc.F = str;
                }
                ContentValues a2 = xn.a("codec_type", str);
                h6n.a aVar = new h6n.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.g = "_id = ? ";
                aVar.h = new String[]{String.valueOf(qlc.z())};
                aVar.f = new yjn(0, a2);
                aVar.a().a();
            }
            return str;
        }
    }

    public static int b(MediaExtractor mediaExtractor) {
        int i;
        int i2 = 0;
        while (true) {
            i = -1;
            if (i2 >= mediaExtractor.getTrackCount()) {
                break;
            }
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i2);
            if ("video/hevc".equals(trackFormat.getString(IMediaFormat.KEY_MIME, "")) && ((i = trackFormat.getInteger(IMediaFormat.KEY_PROFILE, -1)) == 4096 || i == 8192)) {
                break;
            }
            i2++;
        }
        if (i == 4096) {
            return 3;
        }
        if (i == 8192) {
            return 4;
        }
        return 1;
    }

    /* JADX INFO: finally extract failed */
    public static int c(Context context, String str, qlc qlc) {
        if (d(qlc)) {
            return 5;
        }
        if (e(qlc)) {
            return 2;
        }
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            try {
                mediaExtractor.setDataSource(context, Uri.parse(str), (Map<String, String>) null);
                int b = b(mediaExtractor);
                mediaExtractor.release();
                return b;
            } catch (IOException e) {
                kg8.j(3, "VideoTypeUtils", "[getOriginVideoHdrType] Error while extracting HDR type: " + e.getMessage());
                mediaExtractor.release();
                return 0;
            }
        } catch (Throwable th) {
            mediaExtractor.release();
            throw th;
        }
    }

    public static boolean d(qlc qlc) {
        return t0d.g(a(qlc));
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:39:0x003f */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r10v9, resolved type: java.lang.StringBuilder */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v3, types: [long] */
    public static boolean e(qlc qlc) {
        String str;
        long currentTimeMillis;
        MediaMetadataRetriever mediaMetadataRetriever;
        StringBuilder sb;
        if (qlc instanceof co7) {
            qlc = ((co7) qlc).l0();
        }
        boolean z = false;
        if (!(qlc instanceof lxb)) {
            return false;
        }
        if (!qlc.Y()) {
            try {
                String w = qlc.w();
                String valueOf = String.valueOf(qlc.F());
                str = "isHlgVideo cost time = ";
                currentTimeMillis = System.currentTimeMillis();
                mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(zt4.f13129a, wnc.p(w, valueOf));
                    z = String.valueOf(7).equals(mediaMetadataRetriever.extractMetadata(36));
                    try {
                        mediaMetadataRetriever.release();
                    } catch (IOException e) {
                        kg8.o("VideoTypeUtils", "isHlgVideo", e);
                    }
                    sb = new StringBuilder((String) str);
                } catch (Exception e2) {
                    kg8.n("VideoTypeUtils", "isHlgVideo error e:" + e2);
                    try {
                        mediaMetadataRetriever.release();
                    } catch (IOException e3) {
                        kg8.o("VideoTypeUtils", "isHlgVideo", e3);
                    }
                    sb = new StringBuilder((String) str);
                }
                str = System.currentTimeMillis() - currentTimeMillis;
                sb.append((long) str);
                kg8.d("VideoTypeUtils", sb.toString());
                return z;
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException e4) {
                    kg8.o("VideoTypeUtils", "isHlgVideo", e4);
                }
                kg8.d("VideoTypeUtils", str + (System.currentTimeMillis() - currentTimeMillis));
                throw th;
            }
        } else if (qlc.O(131072) == 131072) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean f(String str) {
        if (!TextUtils.isEmpty(str) && (str.contains("0slow_motion_hsr_120") || str.contains("0slow_motion_hsr_240"))) {
            String[] split = str.split(EventType.EventAssociationExtra.JOINT);
            if (split.length == 2 && !TextUtils.isEmpty(split[1]) && split[1].split(",").length == 4) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.contains("0slow_motion_");
        }
        return false;
    }

    public static boolean h(qlc qlc) {
        if (!(qlc instanceof lxb)) {
            return false;
        }
        if (!qlc.Y()) {
            return i(qlc.w());
        }
        if (qlc.O(268435456) == 268435456) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x0015 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: android.media.MediaExtractor */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.media.MediaExtractor] */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x003c, code lost:
        r11 = r8.getInteger(com.oplus.tblplayer.misc.IMediaFormat.KEY_CHANNEL_COUNT, 0);
     */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean i(java.lang.String r11) {
        /*
            java.lang.String r0 = "ms"
            java.lang.String r1 = "[getAudioChannelCount] cost time : "
            boolean r2 = android.text.TextUtils.isEmpty(r11)
            r3 = 0
            java.lang.String r4 = "VideoTypeUtils"
            if (r2 == 0) goto L_0x0015
            java.lang.String r11 = "[getAudioChannelCount] filePath is null or empty! "
            com.oplus.aiunit.vision.kg8.I(r4, r11)
            r11 = r3
            goto L_0x0086
        L_0x0015:
            long r5 = java.lang.System.currentTimeMillis()
            android.media.MediaExtractor r2 = new android.media.MediaExtractor
            r2.<init>()
            r2.setDataSource(r11)     // Catch: Exception -> 0x0052, all -> 0x0050
            int r11 = r2.getTrackCount()     // Catch: Exception -> 0x0052, all -> 0x0050
            r7 = r3
        L_0x0026:
            if (r7 >= r11) goto L_0x0046
            android.media.MediaFormat r8 = r2.getTrackFormat(r7)     // Catch: Exception -> 0x0052, all -> 0x0050
            java.lang.String r9 = "mime"
            java.lang.String r9 = r8.getString(r9)     // Catch: Exception -> 0x0052, all -> 0x0050
            if (r9 == 0) goto L_0x0043
            java.lang.String r10 = "audio/"
            boolean r9 = r9.startsWith(r10)     // Catch: Exception -> 0x0052, all -> 0x0050
            if (r9 == 0) goto L_0x0043
            java.lang.String r11 = "channel-count"
            int r11 = r8.getInteger(r11, r3)     // Catch: Exception -> 0x0052, all -> 0x0050
            goto L_0x0047
        L_0x0043:
            int r7 = r7 + 1
            goto L_0x0026
        L_0x0046:
            r11 = r3
        L_0x0047:
            r2.release()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            goto L_0x0074
        L_0x0050:
            r11 = move-exception
            goto L_0x008b
        L_0x0052:
            r11 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: all -> 0x0050
            r7.<init>()     // Catch: all -> 0x0050
            java.lang.String r8 = "[getAudioChannelCount] error : "
            r7.append(r8)     // Catch: all -> 0x0050
            java.lang.String r11 = r11.getMessage()     // Catch: all -> 0x0050
            r7.append(r11)     // Catch: all -> 0x0050
            java.lang.String r11 = r7.toString()     // Catch: all -> 0x0050
            com.oplus.aiunit.vision.kg8.n(r4, r11)     // Catch: all -> 0x0050
            r2.release()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r11 = r3
        L_0x0074:
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r7 - r5
            r2.append(r7)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.oplus.aiunit.vision.kg8.d(r4, r0)
        L_0x0086:
            r0 = 6
            if (r11 != r0) goto L_0x008a
            r3 = 1
        L_0x008a:
            return r3
        L_0x008b:
            r2.release()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r7 - r5
            r2.append(r7)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.oplus.aiunit.vision.kg8.d(r4, r0)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jkn.i(java.lang.String):boolean");
    }

    @Nullable
    public static String j(Context context, Uri uri) {
        String str = null;
        if (!(context == null || uri == null)) {
            long currentTimeMillis = System.currentTimeMillis();
            qi8.d("parseCodecTypeFromRetriever");
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(context, uri);
                str = mediaMetadataRetriever.extractMetadata(40);
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                kg8.d("VideoTypeUtils", "parseCodecTypeFromRetriever, parse code type cost time:" + currentTimeMillis2 + "ms");
                mediaMetadataRetriever.close();
            } catch (Exception e) {
                kg8.n("VideoTypeUtils", "parseCodecTypeFromRetriever error, because " + e.getMessage());
            }
            qi8.g();
        }
        return str;
    }

    public static String k(IMediaMetadataRetriever iMediaMetadataRetriever, String str) {
        if (!TextUtils.isEmpty(str) && iMediaMetadataRetriever != null) {
            String extractMetadata = iMediaMetadataRetriever.extractMetadata(7);
            if (extractMetadata != null) {
                return extractMetadata;
            }
            if (y11.i.a() && nw7.a(str)) {
                return OpVideoType.from(iMediaMetadataRetriever).getExifTag();
            }
        }
        return null;
    }
}
