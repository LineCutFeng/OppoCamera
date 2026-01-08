package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.webkit.ProxyConfig;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: MediaTypeSceneSqlUtil.kt */
@SourceDebugExtension({"SMAP\nMediaTypeSceneSqlUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaTypeSceneSqlUtil.kt\ncom/oplus/gallery/foundation/database/album/query/generator/scene/condition/mediatype/MediaTypeSceneSqlUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,320:1\n1#2:321\n13374#3,3:322\n13374#3,3:325\n*S KotlinDebug\n*F\n+ 1 MediaTypeSceneSqlUtil.kt\ncom/oplus/gallery/foundation/database/album/query/generator/scene/condition/mediatype/MediaTypeSceneSqlUtil\n*L\n211#1:322,3\n283#1:325,3\n*E\n"})
/* loaded from: classes9.dex */
public final class epc {

    /* renamed from: a  reason: collision with root package name */
    public static int f3792a = 0;
    public static int b = 0;
    public static String c = "";
    public static String d = "";
    public static String e = "";
    public static long f;
    public static long g;
    public static int h;
    public static int i;
    public static int j;

    @JvmStatic
    public static final String a(Bundle bundle) {
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        String str3;
        boolean z4 = false;
        int i2 = bundle.getInt("excludeAlbumFlag", 0);
        StringBuilder sb = new StringBuilder();
        if (i2 > 0) {
            if ((i2 & 256) == 256) {
                sb.append(String.valueOf(pr4.o()));
            }
            if ((i2 & 512) == 512) {
                if (sb.length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    str3 = "," + pr4.q();
                } else {
                    str3 = String.valueOf(pr4.q());
                }
                sb.append(str3);
            }
            if ((i2 & 1024) == 1024) {
                if (sb.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    str2 = "," + pr4.h();
                } else {
                    str2 = String.valueOf(pr4.h());
                }
                sb.append(str2);
            }
            if ((i2 & 2048) == 2048) {
                if (sb.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = "," + pr4.m();
                } else {
                    str = String.valueOf(pr4.m());
                }
                sb.append(str);
            }
        }
        if (sb.length() == 0) {
            z4 = true;
        }
        if (z4) {
            return null;
        }
        return "( album_id NOT IN (" + ((Object) sb) + ") )";
    }

    @JvmStatic
    public static final void b(Bundle bundle, t8j t8j) {
        boolean z;
        String string = bundle.getString("android:query-arg-sql-order-by");
        String str = null;
        boolean z2 = true;
        if (string != null) {
            if (StringsKt.trim((CharSequence) string).toString().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                string = null;
            }
            if (string != null) {
                t8j.h(string);
            }
        }
        String string2 = bundle.getString("android:query-arg-sql-limit");
        if (string2 != null) {
            if (StringsKt.trim((CharSequence) string2).toString().length() <= 0) {
                z2 = false;
            }
            if (z2) {
                str = string2;
            }
            if (str != null) {
                t8j.f(str);
            }
        }
    }

    @JvmStatic
    public static final String c(Bundle bundle, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "conditionColumn");
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        boolean z = bundle.getBoolean("AlbumDistinct", false);
        bundle.putBoolean("AlbumDistinct", false);
        if (z) {
            str2 = "count(DISTINCT  album_id )";
        } else {
            str2 = "count(*)";
        }
        return d(str, bundle, new String[]{str2}, "count(*)", false);
    }

    @JvmStatic
    public static final String d(String str, Bundle bundle, String[] strArr, String str2, boolean z) {
        String str3;
        String c2 = wka.c(str);
        StringBuilder sb = new StringBuilder("(displayCount  > 0   AND ");
        sb.append(w07.d("album.flags & 32 = 32"));
        String a2 = a(bundle);
        if (a2 != null) {
            sb.append(" AND ");
            sb.append(a2);
        }
        sb.append(")");
        t8j t8j = new t8j();
        if (!z) {
            str3 = "";
        } else {
            str3 = q15.a(new StringBuilder(), e(str2, strArr), FileHighlighter.PARAMS_DIVIDER);
        }
        t8j.i(str3);
        t8j.a(c2 + ", album_id");
        t8j.b(FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        t8j.k(sb2);
        int i2 = 0;
        if (bundle.getBoolean("AlbumDistinct", false)) {
            t8j.d("album_id");
        }
        b(bundle, t8j);
        t8j t8j2 = new t8j();
        if (strArr != null) {
            if (g(strArr)) {
                strArr = kt1.f6458a;
            }
            StringBuilder sb3 = new StringBuilder();
            int length = strArr.length - 1;
            int length2 = strArr.length;
            int i3 = 0;
            while (i2 < length2) {
                String str4 = strArr[i2];
                int i4 = i3 + 1;
                if (Intrinsics.areEqual("total_count", StringsKt.trim((CharSequence) str4).toString())) {
                    sb3.append("displayCount AS total_count");
                } else {
                    sb3.append(str4);
                }
                if (length != i3) {
                    sb3.append(",");
                }
                i2++;
                i3 = i4;
            }
            str2 = sb3.toString();
            Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        }
        t8j2.i(str2);
        t8j2.b(w07.d(t8j.toString()));
        return t8j2.toString();
    }

    @JvmStatic
    public static final String e(String str, String[] strArr) {
        if (strArr == null) {
            return str;
        }
        if (g(strArr)) {
            strArr = kt1.f6458a;
        }
        StringBuilder sb = new StringBuilder();
        int length = strArr.length - 1;
        int length2 = strArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length2) {
            int i4 = i3 + 1;
            sb.append(strArr[i2]);
            if (length != i3) {
                sb.append(",");
            }
            i2++;
            i3 = i4;
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @JvmStatic
    public static final String f(Bundle bundle, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(str, "conditionColumn");
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        h(bundle);
        return d(str, bundle, strArr, ProxyConfig.MATCH_ALL_SCHEMES, true);
    }

    @JvmStatic
    public static final boolean g(String[] strArr) {
        if (strArr.length != 1) {
            return false;
        }
        if (Intrinsics.areEqual(StringsKt.trim((CharSequence) strArr[0]).toString(), ProxyConfig.MATCH_ALL_SCHEMES) || Intrinsics.areEqual(StringsKt.trim((CharSequence) strArr[0]).toString(), "album.*")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void h(Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        String string = bundle.getString("android:query-arg-sql-order-by");
        if (string == null || string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            bundle.putString("android:query-arg-sql-order-by", "album.ordered_position,album.ordered_sub_position");
        }
    }
}
