package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.oplus.aiunit.vision.ebi;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.AppUseTimeEvent;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: MemoriesProviderHelper.java */
/* loaded from: classes11.dex */
public final class lvc {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f6934a = {"set_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", "media_type", "media_score", "in_video", "is_big_cover", "is_cover", "is_single_face", "tag_id"};
    public static final String[] b = {"_data", "max(media_score)"};
    public static final String[] c = {"_data", "thumb_width", "thumb_height", "min(rect_left) AS rect_left", "min(rect_top) AS rect_top", "max(rect_right) AS rect_right", "max(rect_bottom) AS rect_bottom"};
    public static final String[] d = {"_id", "name", "type", "taken", AppUseTimeEvent.BUNDLE_KEY_START_TIME, AppUseTimeEvent.BUNDLE_KEY_END_TIME, "theme", "music", "num_of_meta"};

    /* JADX WARNING: Removed duplicated region for block: B:59:0x0146  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0181  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0193  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList a(android.content.Context r19, android.database.Cursor r20) {
        /*
        // Method dump skipped, instructions count: 482
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lvc.a(android.content.Context, android.database.Cursor):java.util.ArrayList");
    }

    public static MediaInfo b(String str, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MediaInfo mediaInfo = (MediaInfo) it.next();
            if (mediaInfo != null && (TextUtils.equals(mediaInfo.mPath, str) || TextUtils.equals(mediaInfo.mUri, str))) {
                return mediaInfo;
            }
        }
        return null;
    }

    public static void c(int i, ArrayList arrayList) {
        Throwable th;
        Cursor cursor;
        Exception e;
        Cursor cursor2 = null;
        try {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                String str = "set_id = " + i + ") GROUP BY (tag_id";
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 5;
                aVar.f = b;
                aVar.g = str;
                aVar.k = "tag_id ASC, media_score DESC";
                aVar.m = new e93();
                cursor = (Cursor) j35.b.c(new ebi(aVar));
                if (cursor != null) {
                    try {
                        if (cursor.getCount() > 0) {
                            int columnIndex = cursor.getColumnIndex("_data");
                            while (cursor.moveToNext()) {
                                MediaInfo b2 = b(cursor.getString(columnIndex), arrayList);
                                kg8.e("MemoriesProviderHelper", "findTopMediaInfoList info = " + b2, null);
                                if (b2 != null) {
                                    b2.mOptimal = true;
                                }
                            }
                            kg8.e("MemoriesProviderHelper", "findTopMediaInfoList cost time = " + (System.currentTimeMillis() - currentTimeMillis) + ", getCount = " + cursor.getCount(), null);
                            yfa.a(cursor);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursor2 = cursor;
                        kg8.K("MemoriesProviderHelper", "findTopMediaInfoList error:", e);
                        yfa.a(cursor2);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        yfa.a(cursor);
                        throw th;
                    }
                }
                kg8.K("MemoriesProviderHelper", "findTopMediaInfoList cursor is null or empty. whereClause = " + str, null);
                yfa.a(cursor);
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 2, insn: 0x0093: MOVE  (r8 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:24:0x0093
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    public static java.util.ArrayList d(
/*
[152] Method generation error in method: com.oplus.aiunit.vision.lvc.d(int, android.content.Context):java.util.ArrayList, file: classes11.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r8v0 ??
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

    public static String e(int i) {
        return "SELECT " + ((Object) m65.P("memories_setmap_view", f6934a)) + ",local_media._id FROM memories_setmap_view INNER JOIN local_media ON local_media._data = memories_setmap_view._data WHERE set_id = " + i + " ORDER BY local_media.datetaken DESC, local_media.media_id DESC";
    }

    public static xtc f(int i, Context context) {
        Throwable th;
        Cursor cursor;
        Cursor cursor2;
        Exception e;
        try {
            xtc xtc = new xtc();
            cursor2 = null;
            try {
                long currentTimeMillis = System.currentTimeMillis();
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 3;
                aVar.f = d;
                aVar.g = "_id = " + i;
                aVar.k = null;
                aVar.m = new e93();
                cursor = (Cursor) j35.b.c(new ebi(aVar));
                if (cursor != null) {
                    try {
                        try {
                            if (cursor.getCount() != 0) {
                                ArrayList a2 = xtc.a(cursor);
                                if (a2.isEmpty()) {
                                    kg8.K("MemoriesProviderHelper", "getMemoriesInfo list is empty.", null);
                                    yfa.a(cursor);
                                    return xtc;
                                }
                                xtc xtc2 = (xtc) a2.get(0);
                                try {
                                    kg8.e("MemoriesProviderHelper", "getMemoriesInfo cost time = " + (System.currentTimeMillis() - currentTimeMillis) + ", getCount = " + cursor.getCount() + ", memoriesInfo = " + xtc2, null);
                                    ArrayList d2 = d(i, context);
                                    if (!d2.isEmpty()) {
                                        xtc2.l = xtc.c(d2);
                                        kg8.e("MemoriesProviderHelper", "getMemoriesInfo.getCover cover = " + xtc2.l + ", memoriesInfo = " + xtc2, null);
                                        if (xtc2.l == null) {
                                            xtc2.l = xtc.e(d2);
                                            kg8.e("MemoriesProviderHelper", "getMemoriesInfo new cover = " + xtc2.l, null);
                                        }
                                        xtc2.m.addAll(d2);
                                        c(i, d2);
                                    }
                                    yfa.a(cursor);
                                    return xtc2;
                                } catch (Exception e2) {
                                    e = e2;
                                    xtc = xtc2;
                                    cursor2 = cursor;
                                    kg8.K("MemoriesProviderHelper", "getMemoriesInfo error:", e);
                                    yfa.a(cursor2);
                                    return xtc;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            yfa.a(cursor);
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                }
                kg8.K("MemoriesProviderHelper", "getMemoriesInfo cursor is null or empty.", null);
                yfa.a(cursor);
                return xtc;
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
        }
    }

    public static String g(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        StringBuilder a2 = wdo.a(" _data IN (");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a2.append("\"");
            a2.append(((MediaInfo) it.next()).mPath);
            a2.append("\",");
        }
        a2.deleteCharAt(a2.length() - 1);
        a2.append(") AND ");
        a2.append("no_face != 1");
        a2.append(") GROUP BY (_data");
        return a2.toString();
    }

    public static void h(ArrayList arrayList) {
        Cursor cursor;
        Throwable th;
        Cursor cursor2;
        Exception e;
        int i;
        int i2;
        try {
            cursor2 = null;
            try {
                long currentTimeMillis = System.currentTimeMillis();
                String g = g(arrayList);
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 6;
                aVar.f = c;
                aVar.g = g;
                aVar.k = null;
                aVar.m = new e93();
                cursor = (Cursor) j35.b.c(new ebi(aVar));
                if (cursor != null) {
                    try {
                        if (cursor.getCount() > 0) {
                            int columnIndex = cursor.getColumnIndex("_data");
                            int columnIndex2 = cursor.getColumnIndex("thumb_width");
                            int columnIndex3 = cursor.getColumnIndex("thumb_width");
                            int columnIndex4 = cursor.getColumnIndex("rect_left");
                            int columnIndex5 = cursor.getColumnIndex("rect_top");
                            int columnIndex6 = cursor.getColumnIndex("rect_right");
                            int columnIndex7 = cursor.getColumnIndex("rect_bottom");
                            while (cursor.moveToNext()) {
                                MediaInfo b2 = b(cursor.getString(columnIndex), arrayList);
                                if (b2 != null) {
                                    i2 = columnIndex;
                                    i = columnIndex4;
                                    b2.mFace.set((float) cursor.getInt(columnIndex4), (float) cursor.getInt(columnIndex5), (float) cursor.getInt(columnIndex6), (float) cursor.getInt(columnIndex7));
                                    int i3 = cursor.getInt(columnIndex2);
                                    cursor.getInt(columnIndex3);
                                    i(b2, i3);
                                } else {
                                    i2 = columnIndex;
                                    i = columnIndex4;
                                }
                                columnIndex = i2;
                                columnIndex4 = i;
                            }
                            kg8.e("MemoriesProviderHelper", "getMediaInfoFaceList cost time = " + (System.currentTimeMillis() - currentTimeMillis) + ", size = " + arrayList.size() + ", getCount = " + cursor.getCount(), null);
                            yfa.a(cursor);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursor2 = cursor;
                        kg8.K("MemoriesProviderHelper", "getMediaInfoFaceList error:", e);
                        yfa.a(cursor2);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        yfa.a(cursor);
                        throw th;
                    }
                }
                kg8.K("MemoriesProviderHelper", "getMediaInfoFaceList cursor is null or empty", null);
                yfa.a(cursor);
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
        }
    }

    public static void i(MediaInfo mediaInfo, int i) {
        Throwable th;
        int i2;
        Exception e;
        ParcelFileDescriptor parcelFileDescriptor = null;
        if (TextUtils.isEmpty(mediaInfo.mPath)) {
            kg8.K("MemoriesProviderHelper", "updateFace info is null or mPath is null. info = " + mediaInfo, null);
        } else if (mediaInfo.mFace.isEmpty()) {
            kg8.K("MemoriesProviderHelper", "updateFace face rect is empty. info = " + mediaInfo, null);
        } else {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            int i3 = 0;
            try {
                try {
                    if (z7j.c()) {
                        BitmapFactory.decodeFile(mediaInfo.mPath, options);
                    } else {
                        ParcelFileDescriptor e2 = ut7.j().e(zt4.f13129a, Uri.parse(mediaInfo.mUri));
                        try {
                            if (e2 == null) {
                                kg8.K("MemoriesProviderHelper", "updateFace failed to open file.", null);
                                yfa.a(e2);
                                return;
                            }
                            BitmapFactory.decodeFileDescriptor(e2.getFileDescriptor());
                            parcelFileDescriptor = e2;
                        } catch (Exception e3) {
                            e = e3;
                            parcelFileDescriptor = e2;
                            i2 = 0;
                            kg8.K("MemoriesProviderHelper", "updateFace e = ", e);
                            yfa.a(parcelFileDescriptor);
                            float f = ((float) i2) / ((float) i);
                            RectF rectF = mediaInfo.mFace;
                            rectF.left *= f;
                            rectF.top *= f;
                            rectF.right *= f;
                            rectF.bottom *= f;
                            mediaInfo.mWidth = i2;
                            mediaInfo.mHeight = i3;
                        } catch (Throwable th2) {
                            th = th2;
                            parcelFileDescriptor = e2;
                            yfa.a(parcelFileDescriptor);
                            throw th;
                        }
                    }
                    i2 = options.outWidth;
                } catch (Exception e4) {
                    e = e4;
                }
                try {
                    i3 = options.outHeight;
                } catch (Exception e5) {
                    e = e5;
                    kg8.K("MemoriesProviderHelper", "updateFace e = ", e);
                    yfa.a(parcelFileDescriptor);
                    float f = ((float) i2) / ((float) i);
                    RectF rectF = mediaInfo.mFace;
                    rectF.left *= f;
                    rectF.top *= f;
                    rectF.right *= f;
                    rectF.bottom *= f;
                    mediaInfo.mWidth = i2;
                    mediaInfo.mHeight = i3;
                }
                yfa.a(parcelFileDescriptor);
                float f = ((float) i2) / ((float) i);
                RectF rectF = mediaInfo.mFace;
                rectF.left *= f;
                rectF.top *= f;
                rectF.right *= f;
                rectF.bottom *= f;
                mediaInfo.mWidth = i2;
                mediaInfo.mHeight = i3;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }
}
