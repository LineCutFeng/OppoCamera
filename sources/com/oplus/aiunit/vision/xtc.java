package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.text.TextUtils;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.AppUseTimeEvent;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: MemoriesInfo.java */
/* loaded from: classes11.dex */
public final class xtc {

    /* renamed from: a  reason: collision with root package name */
    public int f12261a;
    public int b;
    public int c;
    public long d;
    public long e;
    public long f;
    public long g;
    public String h;
    public String i;
    public String j;
    public String k;
    public MediaInfo l;
    public final ArrayList m = new ArrayList();

    public static ArrayList a(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int columnIndex = cursor.getColumnIndex("_id");
        int columnIndex2 = cursor.getColumnIndex("name");
        int columnIndex3 = cursor.getColumnIndex("type");
        int columnIndex4 = cursor.getColumnIndex("taken");
        int columnIndex5 = cursor.getColumnIndex(AppUseTimeEvent.BUNDLE_KEY_START_TIME);
        int columnIndex6 = cursor.getColumnIndex(AppUseTimeEvent.BUNDLE_KEY_END_TIME);
        int columnIndex7 = cursor.getColumnIndex("theme");
        int columnIndex8 = cursor.getColumnIndex("music");
        int columnIndex9 = cursor.getColumnIndex("num_of_meta");
        while (cursor.moveToNext()) {
            xtc xtc = new xtc();
            xtc.f12261a = cursor.getInt(columnIndex);
            xtc.h = cursor.getString(columnIndex2);
            xtc.b = cursor.getInt(columnIndex3);
            xtc.d = cursor.getLong(columnIndex4);
            xtc.e = cursor.getLong(columnIndex5);
            xtc.f = cursor.getLong(columnIndex6);
            xtc.j = cursor.getString(columnIndex7);
            xtc.k = cursor.getString(columnIndex8);
            xtc.c = cursor.getInt(columnIndex9);
            arrayList.add(xtc);
            kg8.e("MemoriesInfo", "buildMemoriesInfoList size = " + arrayList.size() + ", info = " + xtc, null);
        }
        return arrayList;
    }

    public static MediaInfo c(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MediaInfo mediaInfo = (MediaInfo) it.next();
            if (mediaInfo != null && mediaInfo.mIsBigCover) {
                kg8.c("MemoriesInfo", 3, new Function0(arrayList, mediaInfo) { // from class: com.oplus.aiunit.vision.wtc

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ List f11853a;
                    public final /* synthetic */ MediaInfo b;

                    {
                        this.f11853a = r1;
                        this.b = r2;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return "getCover size = " + this.f11853a.size() + ", info = " + this.b;
                    }
                });
                return mediaInfo;
            }
        }
        return null;
    }

    public static MediaInfo e(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            MediaInfo mediaInfo = (MediaInfo) arrayList.get(i);
            if (mediaInfo != null && mediaInfo.mIsCover) {
                mediaInfo.mIsBigCover = true;
                kg8.c("MemoriesInfo", 3, new Function0() { // from class: com.oplus.aiunit.vision.vtc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return "getNextCover mIsCover = true, info = " + MediaInfo.this;
                    }
                });
                return mediaInfo;
            } else if (mediaInfo != null && mediaInfo.mInVideo) {
                mediaInfo.mIsBigCover = true;
                kg8.c("MemoriesInfo", 3, new gll(mediaInfo, 2));
                return mediaInfo;
            }
        }
        return null;
    }

    public final void b(PrintWriter printWriter) {
        printWriter.println("----------------------- Dump MemoriesInfo start -----------------------");
        printWriter.println("setId = " + this.f12261a);
        printWriter.println("name = " + this.h);
        printWriter.println("subName = " + this.i);
        printWriter.println("type = " + this.b);
        printWriter.println("count = " + this.c);
        printWriter.println("createTime = " + rdn.c(this.d));
        printWriter.println("startTime = " + rdn.c(this.e));
        printWriter.println("endTime = " + rdn.c(this.f));
        StringBuilder sb = new StringBuilder("imgSize = ");
        ArrayList arrayList = this.m;
        sb.append(arrayList.size());
        printWriter.println(sb.toString());
        printWriter.println("inVideoSize = " + d());
        printWriter.println("----------------------------------------");
        printWriter.println("theme = " + this.j);
        printWriter.println("music = " + this.k);
        printWriter.println("cover = " + this.l);
        if (arrayList.size() > 0) {
            printWriter.println("-------- dump mMediaInfos --------");
            printWriter.println("dump mMediaInfos.size = " + arrayList.size());
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    StringBuilder a2 = be8.a("dump mMediaInfos i ", i, ", info = ");
                    a2.append(arrayList.get(i));
                    printWriter.println(a2.toString());
                }
            }
        }
        printWriter.println("----------------------- Dump MemoriesInfo end -----------------------");
        printWriter.println("");
    }

    public final int d() {
        Iterator it = this.m.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((MediaInfo) it.next()).mInVideo) {
                i++;
            }
        }
        return i;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (obj instanceof xtc) {
            xtc xtc = (xtc) obj;
            if (xtc.f12261a == this.f12261a && xtc.b == this.b && xtc.c == this.c && xtc.d == this.d && xtc.e == this.e && xtc.f == this.f && xtc.g == this.g && TextUtils.equals(xtc.h, this.h) && TextUtils.equals(xtc.i, this.i) && TextUtils.equals(xtc.j, this.j)) {
                MediaInfo mediaInfo = xtc.l;
                MediaInfo mediaInfo2 = this.l;
                kg8.e("MemoriesInfo", "isSameCover prevCover = " + mediaInfo2 + ", curCover = " + mediaInfo, null);
                if (!(mediaInfo2 == null && mediaInfo == null) && (mediaInfo2 == null || !mediaInfo2.equals(mediaInfo))) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    String str = xtc.k;
                    String str2 = this.k;
                    boolean equals = TextUtils.equals(str2, str);
                    StringBuilder sb = new StringBuilder("isSameMusic result = ");
                    sb.append(equals);
                    sb.append(", prevMusic = ");
                    sb.append(str2);
                    sb.append(", curMusic = ");
                    zr2.e(sb, str, "MemoriesInfo", null);
                    if (equals && xtc.m.equals(this.m)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final xtc f() {
        ArrayList arrayList;
        MediaInfo mediaInfo;
        xtc xtc = new xtc();
        xtc.f12261a = this.f12261a;
        xtc.b = this.b;
        xtc.c = this.c;
        xtc.d = this.d;
        xtc.e = this.e;
        xtc.f = this.f;
        xtc.g = this.g;
        xtc.h = this.h;
        xtc.i = this.i;
        xtc.j = this.j;
        xtc.k = this.k;
        Iterator it = this.m.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            arrayList = xtc.m;
            if (!hasNext) {
                break;
            }
            arrayList.add(((MediaInfo) it.next()).obtain());
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            mediaInfo = null;
            if (it2.hasNext()) {
                MediaInfo mediaInfo2 = (MediaInfo) it2.next();
                if (mediaInfo2 != null && mediaInfo2.mIsBigCover) {
                    kg8.e("MemoriesInfo", "getCover size = " + arrayList.size() + ", info = " + mediaInfo2, null);
                    mediaInfo = mediaInfo2;
                    break;
                }
            } else {
                break;
            }
        }
        xtc.l = mediaInfo;
        return xtc;
    }

    public final int hashCode() {
        int i;
        if (TextUtils.isEmpty(this.h)) {
            i = 0;
        } else {
            i = this.h.hashCode();
        }
        return i + this.f12261a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Id:");
        sb.append(this.f12261a);
        sb.append(", title:");
        sb.append(this.h);
        sb.append(", subTitle:");
        sb.append(this.i);
        sb.append(", type:");
        sb.append(this.b);
        sb.append(", count:");
        sb.append(this.c);
        sb.append(", createTime:");
        sb.append(rdn.c(this.d));
        sb.append(", startTime:");
        sb.append(rdn.c(this.e));
        sb.append(", endTime:");
        sb.append(rdn.c(this.f));
        sb.append(", theme:");
        sb.append(this.j);
        sb.append(", music:");
        sb.append(this.k);
        sb.append(", cover:");
        sb.append(this.l);
        sb.append(", imgSize:");
        ArrayList arrayList = this.m;
        sb.append(arrayList.size());
        sb.append(", inVideoSize:");
        sb.append(d());
        sb.append(", mediaInfos:");
        sb.append(arrayList);
        return sb.toString();
    }
}
