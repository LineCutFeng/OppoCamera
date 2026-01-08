package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.webkit.ProxyConfig;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: MyAlbumSceneSqlUtil.kt */
@SourceDebugExtension({"SMAP\nMyAlbumSceneSqlUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyAlbumSceneSqlUtil.kt\ncom/oplus/gallery/foundation/database/album/query/generator/scene/condition/myalbums/MyAlbumSceneSqlUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,389:1\n1#2:390\n13374#3,3:391\n13374#3,3:394\n*S KotlinDebug\n*F\n+ 1 MyAlbumSceneSqlUtil.kt\ncom/oplus/gallery/foundation/database/album/query/generator/scene/condition/myalbums/MyAlbumSceneSqlUtil\n*L\n228#1:391,3\n352#1:394,3\n*E\n"})
/* loaded from: classes9.dex */
public final class hfd {
    @JvmStatic
    public static final String a(Bundle bundle) {
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3 = false;
        int i = bundle.getInt("excludeAlbumFlag", 0);
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            if ((i & 8) == 8) {
                sb.append(String.valueOf(pr4.c()));
            }
            if ((i & 2) == 2) {
                if (sb.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    str2 = "," + pr4.a();
                } else {
                    str2 = String.valueOf(pr4.a());
                }
                sb.append(str2);
            }
            if ((i & 4) == 4) {
                if (sb.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = "," + pr4.b();
                } else {
                    str = String.valueOf(pr4.b());
                }
                sb.append(str);
            }
        }
        if (sb.length() == 0) {
            z3 = true;
        }
        if (z3) {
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
    public static final void c(Bundle bundle, StringBuilder sb) {
        int i = bundle.getInt("includeAlbumFlag");
        if ((i & 1) == 1) {
            sb.append("OR album_id = " + pr4.e() + ' ');
        }
        if ((i & 16) == 16) {
            sb.append("OR album_id = " + pr4.n() + ' ');
        }
    }

    @JvmStatic
    public static final String d(Bundle bundle, String[] strArr, String str, int i) {
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        Intrinsics.checkNotNullParameter(str, "defaultProjection");
        StringBuilder sb = new StringBuilder();
        sb.append("( album_shortcut.shortcut_album_id  IS NULL ) AND ((album.total_count > 0  AND ");
        sb.append(w07.d(i(i)));
        String a2 = a(bundle);
        if (a2 != null) {
            sb.append(" AND ");
            sb.append(a2);
        }
        sb.append(")");
        c(bundle, sb);
        sb.append(")");
        t8j t8j = new t8j();
        t8j.i(g(str, strArr));
        t8j.b(FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        t8j.e("album_shortcut");
        t8j.g("album_shortcut.shortcut_album_id  =  album.album_id");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        t8j.k(sb2);
        if (bundle.getBoolean("AlbumDistinct", false)) {
            t8j.d("album.album_id");
        }
        b(bundle, t8j);
        return t8j.toString();
    }

    @JvmStatic
    public static final String e(Bundle bundle, String str) {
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
        return f(str, bundle, new String[]{str2}, "count(*)", false);
    }

    @JvmStatic
    public static final String f(String str, Bundle bundle, String[] strArr, String str2, boolean z) {
        String str3;
        String c = wka.c(str);
        StringBuilder a2 = wdo.a("( album_shortcut.shortcut_album_id  IS NULL ) AND ((displayCount  > 0   AND ");
        a2.append(w07.d(i(3)));
        String a3 = a(bundle);
        if (a3 != null) {
            a2.append(" AND ");
            a2.append(a3);
        }
        a2.append(")");
        c(bundle, a2);
        a2.append(")");
        t8j t8j = new t8j();
        if (!z) {
            str3 = "";
        } else {
            str3 = q15.a(new StringBuilder(), g(str2, strArr), FileHighlighter.PARAMS_DIVIDER);
        }
        t8j.i(str3);
        t8j.a(c + ", album_id");
        t8j.b(FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        t8j.e("album_shortcut");
        t8j.g("album_shortcut.shortcut_album_id  =  album.album_id");
        String sb = a2.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        t8j.k(sb);
        int i = 0;
        if (bundle.getBoolean("AlbumDistinct", false)) {
            t8j.d("album_id");
        }
        b(bundle, t8j);
        t8j t8j2 = new t8j();
        if (strArr != null) {
            if (j(strArr)) {
                strArr = kt1.f6458a;
            }
            StringBuilder sb2 = new StringBuilder();
            int length = strArr.length - 1;
            int length2 = strArr.length;
            int i2 = 0;
            while (i < length2) {
                String str4 = strArr[i];
                int i3 = i2 + 1;
                if (Intrinsics.areEqual("total_count", StringsKt.trim((CharSequence) str4).toString())) {
                    sb2.append("displayCount AS total_count");
                } else {
                    sb2.append(str4);
                }
                if (length != i2) {
                    sb2.append(",");
                }
                i++;
                i2 = i3;
            }
            str2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        }
        t8j2.i(str2);
        t8j2.b(w07.d(t8j.toString()));
        return t8j2.toString();
    }

    @JvmStatic
    public static final String g(String str, String[] strArr) {
        if (strArr == null) {
            return str;
        }
        if (j(strArr)) {
            strArr = kt1.f6458a;
        }
        StringBuilder sb = new StringBuilder();
        int length = strArr.length - 1;
        int length2 = strArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length2) {
            int i3 = i2 + 1;
            sb.append(strArr[i]);
            if (length != i2) {
                sb.append(",");
            }
            i++;
            i2 = i3;
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @JvmStatic
    public static final String h(Bundle bundle, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(str, "conditionColumn");
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        k(bundle);
        return f(str, bundle, strArr, ProxyConfig.MATCH_ALL_SCHEMES, true);
    }

    @JvmStatic
    public static final String i(int i) {
        boolean z;
        String str;
        StringBuilder sb = new StringBuilder("album.flags & 32 != 32");
        boolean z2 = true;
        if ((i & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 2) != 2) {
            z2 = false;
        }
        if (z && z2) {
            str = " AND  (album.flags & 1 == 1  OR  album.flags & 2 == 2)";
        } else if (z) {
            str = " AND  (album.flags & 1 == 1)";
        } else if (z2) {
            str = " AND  (album.flags & 2 == 2)";
        } else {
            str = "";
        }
        return uyj.a(sb, str, "toString(...)");
    }

    @JvmStatic
    public static final boolean j(String[] strArr) {
        if (strArr.length != 1) {
            return false;
        }
        if (Intrinsics.areEqual(StringsKt.trim((CharSequence) strArr[0]).toString(), ProxyConfig.MATCH_ALL_SCHEMES) || Intrinsics.areEqual(StringsKt.trim((CharSequence) strArr[0]).toString(), "album.*")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void k(Bundle bundle) {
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
