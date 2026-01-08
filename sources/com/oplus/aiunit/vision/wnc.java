package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.heytap.addon.media.MediaFile;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.regex.Matcher;

/* compiled from: MediaStoreUriHelper.java */
/* loaded from: classes9.dex */
public final class wnc {
    public static Uri a(String str) {
        if (str == null) {
            return null;
        }
        return MediaStore.Files.getContentUri(a.w(str));
    }

    @Nullable
    public static String b(Uri uri) {
        try {
            Cursor query = zt4.f13129a.getContentResolver().query(uri, new String[]{"_data"}, null, null);
            if (query != null && query.moveToFirst()) {
                String string = query.getString(0);
                if (!TextUtils.isEmpty(string)) {
                    query.close();
                    return string;
                }
            }
            if (query != null) {
                query.close();
            }
        } catch (Exception e) {
            kg8.l("MediaStoreUriHelper, MediaStoreAccessImp", 3, "getFilePathByUri, error: ", e);
        }
        kg8.j(3, "MediaStoreUriHelper, MediaStoreAccessImp", "getFilePathByUri fail return null, uri is " + uri);
        return null;
    }

    public static Uri c(String str) {
        if (str == null) {
            return null;
        }
        return MediaStore.Images.Media.getContentUri(a.w(str));
    }

    public static Uri d(String str, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Uri uri = null;
        if (a.D(str)) {
            return null;
        }
        if (!z7j.c()) {
            String str2 = "";
            if (!TextUtils.isEmpty(str)) {
                Matcher matcher = a.h.matcher(str);
                if (matcher.matches()) {
                    str2 = matcher.group(1);
                }
            }
            boolean z6 = false;
            if (TextUtils.isEmpty(str2)) {
                z2 = false;
            } else {
                z2 = a.f15554a.equals(str2);
            }
            if (!z2) {
                if (TextUtils.isEmpty(str2)) {
                    z3 = false;
                } else {
                    z3 = a.b.equals(str2);
                }
                if (z3) {
                    return c(str);
                }
                if (TextUtils.isEmpty(str2)) {
                    z4 = false;
                } else {
                    z4 = a.c.equals(str2);
                }
                if (z4) {
                    return o(str);
                }
                if (TextUtils.isEmpty(str2)) {
                    z5 = false;
                } else {
                    z5 = a.d.equals(str2);
                }
                if (z5) {
                    return a(str);
                }
                if (!TextUtils.isEmpty(str2)) {
                    z6 = a.e.equals(str2);
                }
                if (!z6) {
                    return a(str);
                }
                if (str != null) {
                    uri = MediaStore.Downloads.getContentUri(a.w(str));
                }
                return uri;
            } else if (z) {
                return c(str);
            } else {
                return o(str);
            }
        } else if (z) {
            return c(str);
        } else {
            return o(str);
        }
    }

    public static Bundle e(String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("android:query-arg-match-trashed", 1);
        bundle.putString("android:query-arg-sql-selection", "_data = ?");
        bundle.putStringArray("android:query-arg-sql-selection-args", new String[]{str});
        bundle.putInt("android:query-arg-match-pending", 1);
        return bundle;
    }

    public static Uri f(int i, String str) {
        if (i == 1) {
            return c(str);
        }
        if (i != 2) {
            if (i != 3) {
                return a(str);
            }
            return o(str);
        } else if (str == null) {
            return null;
        } else {
            return MediaStore.Audio.Media.getContentUri(a.w(str));
        }
    }

    public static String g(Context context, int i, String str) {
        Cursor cursor;
        Exception e;
        Cursor cursor2;
        String b = tad.b(str);
        boolean contains = b.contains(".trashed-");
        String str2 = null;
        str2 = null;
        str2 = null;
        Cursor cursor3 = null;
        try {
            System.currentTimeMillis();
            Uri f = f(i, b);
            String[] strArr = {"_id"};
            if (contains) {
                cursor2 = context.getContentResolver().query(f, strArr, e(b), null);
            } else {
                cursor2 = context.getContentResolver().query(f, strArr, "_data = ? ", new String[]{b}, null);
            }
            if (cursor2 != null) {
                try {
                    if (cursor2.getCount() > 0) {
                        cursor2.moveToNext();
                        str2 = cursor2.getString(0);
                    }
                } catch (Exception e2) {
                    cursor = cursor2;
                    e = e2;
                    try {
                        kg8.l("MediaStoreUriHelper, MediaStoreAccessImp", 3, "getMediaId", e);
                        yfa.a(cursor);
                        return str2;
                    } catch (Throwable th) {
                        th = th;
                        cursor3 = cursor;
                        yfa.a(cursor3);
                        throw th;
                    }
                } catch (Throwable th2) {
                    cursor3 = cursor2;
                    th = th2;
                    yfa.a(cursor3);
                    throw th;
                }
            }
            yfa.a(cursor2);
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
        return str2;
    }

    public static Uri h(int i, String str, String str2) {
        Uri uri;
        Context context = zt4.f13129a;
        Uri f = f(i, str);
        if (TextUtils.isEmpty(str2)) {
            str2 = g(context, i, str);
        }
        if (!TextUtils.isEmpty(str2)) {
            uri = Uri.withAppendedPath(f, str2);
        } else {
            uri = null;
        }
        kg8.b("MediaStoreUriHelper, MediaStoreAccessImp", 3, "getUri getMediaUri uri = " + uri);
        return uri;
    }

    public static Uri i(Context context, String str, String str2, boolean z) {
        Uri uri;
        int i;
        if (z) {
            uri = c(str);
        } else {
            uri = o(str);
        }
        if (TextUtils.isEmpty(str2)) {
            if (z) {
                i = 1;
            } else {
                i = 3;
            }
            str2 = g(context, i, str);
        }
        if (TextUtils.isEmpty(str2) || uri == null) {
            return null;
        }
        return Uri.withAppendedPath(uri, str2);
    }

    public static Uri j(String str) {
        alc a2;
        if (TextUtils.isEmpty(str) || (a2 = blc.a(str)) == null) {
            return null;
        }
        int i = a2.b;
        if (MediaFile.isAudioFileType(i)) {
            return MediaStore.Audio.Media.getContentUri(a.w(str));
        }
        if (MediaFile.isImageFileType(i)) {
            return c(str);
        }
        if (MediaFile.isVideoFileType(i)) {
            return o(str);
        }
        return null;
    }

    public static Uri k(int i, String str, String str2) {
        if (!TextUtils.isEmpty(str2) && str2.startsWith("external_multi")) {
            str2 = "external_primary";
        }
        if (i == 1) {
            return Uri.withAppendedPath(MediaStore.Images.Media.getContentUri(str2), str);
        }
        if (i == 3) {
            return Uri.withAppendedPath(MediaStore.Video.Media.getContentUri(str2), str);
        }
        return Uri.withAppendedPath(MediaStore.Files.getContentUri(str2), str);
    }

    public static Uri l(Context context, yce yce) {
        Uri uri = yce.b;
        if (uri != null) {
            return uri;
        }
        String f = yce.f12496a.f();
        return i(context, f, yce.d, q(context, yce.c, f));
    }

    public static Uri m(Context context, bri bri) {
        String f = bri.f2484a.f();
        Uri i = i(context, f, bri.d, q(context, bri.c, f));
        kg8.b("MediaStoreUriHelper, MediaStoreAccessImp", 3, "getUri RenameToFileRequest uri = " + i);
        return i;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 4, insn: 0x0085: MOVE  (r10 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:27:0x0085
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    public static android.net.Uri n(
/*
[138] Method generation error in method: com.oplus.aiunit.vision.wnc.n(android.content.Context, com.oplus.aiunit.vision.tt7):android.net.Uri, file: classes9.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v0 ??
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:228)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:195)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:151)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:344)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
    
*/

    public static Uri o(String str) {
        if (str == null) {
            return null;
        }
        return MediaStore.Video.Media.getContentUri(a.w(str));
    }

    public static Uri p(String str, String str2) {
        return Uri.withAppendedPath(MediaStore.Video.Media.getContentUri(a.w(str)), str2);
    }

    public static boolean q(Context context, Boolean bool, String str) {
        if (bool == null) {
            return !r(context, str);
        }
        return bool.booleanValue();
    }

    public static boolean r(Context context, String str) {
        Cursor cursor;
        boolean z = false;
        try {
            try {
                alc a2 = blc.a(str);
                if (a2 == null) {
                    return false;
                }
                return MediaFile.isVideoFileType(a2.b);
            } catch (Exception unused) {
                cursor = null;
                int i = -1;
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    cursor = context.getContentResolver().query(a(str), new String[]{"media_type"}, "_data = ? ", new String[]{str}, null);
                    if (cursor != null && cursor.getCount() > 0) {
                        cursor.moveToNext();
                        i = cursor.getInt(0);
                        StringBuilder sb = new StringBuilder("getMediaType  mediaType = ");
                        sb.append(i);
                        sb.append(" , cost time = ");
                        kg8 kg8 = kg8.f6299a;
                        sb.append(System.currentTimeMillis() - currentTimeMillis);
                        kg8.b("MediaStoreUriHelper, MediaStoreAccessImp", 3, sb.toString());
                    }
                } catch (Exception e) {
                    kg8.l("MediaStoreUriHelper, MediaStoreAccessImp", 3, "getMediaType", e);
                }
                if (i == 3) {
                    z = true;
                }
                return z;
            }
        } finally {
            yfa.a(cursor);
        }
    }
}
