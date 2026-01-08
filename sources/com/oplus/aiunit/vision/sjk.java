package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.webkit.ProxyConfig;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: ShortcutAlbumSceneSqlUtil.kt */
@SourceDebugExtension({"SMAP\nShortcutAlbumSceneSqlUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortcutAlbumSceneSqlUtil.kt\ncom/oplus/gallery/foundation/database/album/query/generator/scene/condition/shortcut/album/ShortcutAlbumSceneSqlUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,481:1\n1#2:482\n13374#3,3:483\n13374#3,3:486\n*S KotlinDebug\n*F\n+ 1 ShortcutAlbumSceneSqlUtil.kt\ncom/oplus/gallery/foundation/database/album/query/generator/scene/condition/shortcut/album/ShortcutAlbumSceneSqlUtil\n*L\n277#1:483,3\n436#1:486,3\n*E\n"})
/* loaded from: classes9.dex */
public final class sjk {
    @JvmStatic
    public static final String a(Bundle bundle) {
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        String str3;
        boolean z4;
        String str4;
        boolean z5;
        String str5;
        boolean z6;
        String str6;
        boolean z7;
        String str7;
        boolean z8;
        String str8;
        boolean z9 = false;
        int i = bundle.getInt("excludeAlbumFlag", 0);
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            if ((i & 16) == 16) {
                if (sb.length() > 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z8) {
                    str8 = "," + pr4.n();
                } else {
                    str8 = String.valueOf(pr4.n());
                }
                sb.append(str8);
            }
            if ((i & 32) == 32) {
                if (sb.length() > 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    str7 = "," + pr4.f();
                } else {
                    str7 = String.valueOf(pr4.f());
                }
                sb.append(str7);
            }
            if ((i & 64) == 64) {
                if (sb.length() > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    str6 = "," + pr4.u();
                } else {
                    str6 = String.valueOf(pr4.u());
                }
                sb.append(str6);
            }
            if ((i & 128) == 128) {
                if (sb.length() > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    str5 = "," + pr4.s();
                } else {
                    str5 = String.valueOf(pr4.s());
                }
                sb.append(str5);
            }
            if ((i & 256) == 256) {
                if (sb.length() > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    str4 = "," + pr4.o();
                } else {
                    str4 = String.valueOf(pr4.o());
                }
                sb.append(str4);
            }
            if ((i & 512) == 512) {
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
            if ((i & 1024) == 1024) {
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
            if ((i & 2048) == 2048) {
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
            z9 = true;
        }
        if (z9) {
            return null;
        }
        return "( shortcut_album_id NOT IN (" + ((Object) sb) + ") )";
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
            sb.append(" OR shortcut_album_id = " + pr4.e() + ' ');
        }
        if ((i & 16) == 16) {
            sb.append(" OR shortcut_album_id = " + pr4.n() + ' ');
        }
        if ((i & 32) == 32) {
            sb.append(" OR shortcut_album_id = " + pr4.f() + ' ');
        }
        if ((i & 64) == 64) {
            sb.append(" OR shortcut_album_id = " + pr4.u() + ' ');
        }
        if ((i & 128) == 128) {
            sb.append(" OR shortcut_album_id = " + pr4.s() + ' ');
        }
    }

    @JvmStatic
    public static final String d(Bundle bundle, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "conditionColumn");
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        boolean z = bundle.getBoolean("AlbumDistinct", false);
        bundle.putBoolean("AlbumDistinct", false);
        if (z) {
            str2 = "count(DISTINCT  shortcut_album_id )";
        } else {
            str2 = "count(*)";
        }
        return e(str, bundle, new String[]{str2}, false);
    }

    @JvmStatic
    public static final String e(String str, Bundle bundle, String[] strArr, boolean z) {
        String str2;
        boolean z2;
        String c = wka.c(str);
        StringBuilder a2 = wdo.a("(displayCount  > 0  ");
        String a3 = a(bundle);
        if (a3 != null) {
            a2.append(" AND ");
            a2.append(a3);
        }
        a2.append(")");
        c(bundle, a2);
        String sb = a2.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        t8j t8j = new t8j();
        t8j.i("album_shortcut.*,album.*");
        t8j.b("album_shortcut");
        t8j.e(FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        t8j.g("shortcut_album_id = album_id");
        String t8j2 = t8j.toString();
        t8j t8j3 = new t8j();
        int i = 0;
        if (!z) {
            str2 = null;
        } else {
            str2 = f(false, strArr);
        }
        String a4 = eq.a(c, ", shortcut_album_id");
        if (str2 == null || str2.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            t8j3.i(a4);
        } else {
            t8j3.i(str2);
            t8j3.a(",  " + a4);
        }
        t8j3.b(w07.d(t8j2));
        t8j3.k(sb);
        if (bundle.getBoolean("AlbumDistinct", false)) {
            t8j3.d("shortcut_album_id");
        }
        b(bundle, t8j3);
        t8j t8j4 = new t8j();
        if (strArr == null || h(strArr)) {
            strArr = (String[]) ArraysKt.plus((Object[]) kt1.f6458a, (Object[]) kt1.b);
        }
        StringBuilder sb2 = new StringBuilder();
        int length = strArr.length - 1;
        int length2 = strArr.length;
        int i2 = 0;
        while (i < length2) {
            String str3 = strArr[i];
            int i3 = i2 + 1;
            String obj = StringsKt.trim((CharSequence) str3).toString();
            if (Intrinsics.areEqual("total_count", obj)) {
                sb2.append("displayCount AS total_count");
            } else if (Intrinsics.areEqual("album_id", obj)) {
                sb2.append("shortcut_album_id AS album_id");
            } else {
                sb2.append(str3);
            }
            if (length != i2) {
                sb2.append(",");
            }
            i++;
            i2 = i3;
        }
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        t8j4.i(sb3);
        t8j4.b(w07.d(t8j3.toString()));
        return t8j4.toString();
    }

    @JvmStatic
    public static final String f(boolean z, String[] strArr) {
        if (strArr == null || h(strArr)) {
            strArr = (String[]) ArraysKt.plus((Object[]) kt1.b, (Object[]) kt1.f6458a);
        }
        StringBuilder sb = new StringBuilder();
        int length = strArr.length - 1;
        int length2 = strArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length2) {
            String str = strArr[i];
            int i3 = i2 + 1;
            if (!z || !Intrinsics.areEqual("album_id", StringsKt.trim((CharSequence) str).toString())) {
                sb.append(str);
            } else {
                sb.append("shortcut_album_id AS album_id");
            }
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
    public static final String g(Bundle bundle, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(str, "conditionColumn");
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        i(bundle);
        return e(str, bundle, strArr, true);
    }

    @JvmStatic
    public static final boolean h(String[] strArr) {
        if (strArr.length != 1) {
            return false;
        }
        String obj = StringsKt.trim((CharSequence) strArr[0]).toString();
        if (Intrinsics.areEqual(obj, ProxyConfig.MATCH_ALL_SCHEMES) || Intrinsics.areEqual(obj, "album_shortcut.*") || Intrinsics.areEqual(obj, "album.*")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void i(Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        String string = bundle.getString("android:query-arg-sql-order-by");
        if (string == null || string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            bundle.putString("android:query-arg-sql-order-by", "shortcut_sort");
        }
    }
}
