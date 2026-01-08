package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.apache.commons.codec.language.Soundex;

/* compiled from: AIBestTakeFaceCache.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeFaceCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeFaceCache.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeFaceCache\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n288#2,2:274\n288#2,2:277\n1549#2:279\n1620#2,3:280\n766#2:283\n857#2,2:284\n2634#2:286\n819#2:288\n847#2:289\n1747#2,3:290\n848#2:293\n2634#2:294\n1#3:276\n1#3:287\n1#3:295\n*S KotlinDebug\n*F\n+ 1 AIBestTakeFaceCache.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeFaceCache\n*L\n202#1:274,2\n216#1:277,2\n234#1:279\n234#1:280,3\n239#1:283\n239#1:284,2\n241#1:286\n251#1:288\n251#1:289\n251#1:290,3\n251#1:293\n251#1:294\n241#1:287\n251#1:295\n*E\n"})
/* loaded from: classes10.dex */
public final class p1 {

    /* renamed from: a  reason: collision with root package name */
    public static final cwc<Bitmap> f8306a = new cwc<>(PsExtractor.VIDEO_STREAM_MASK);
    public static final cwc<Rect> b = new cwc<>(PsExtractor.VIDEO_STREAM_MASK);
    public static final Object c = new Object();
    public static final LinkedHashSet d = new LinkedHashSet();

    public static String a(y15 y15) {
        Intrinsics.checkNotNullParameter(y15, "faceInfo");
        StringBuilder sb = new StringBuilder();
        sb.append(y15.f12357a);
        sb.append(Soundex.SILENT_MARKER);
        sb.append(y15.d);
        sb.append(Soundex.SILENT_MARKER);
        sb.append(y15.F);
        sb.append(Soundex.SILENT_MARKER);
        return tmc.a(sb, y15.G, "-optimized");
    }

    public static String b(y15 y15) {
        StringBuilder sb = new StringBuilder();
        sb.append(y15.f12357a);
        sb.append(Soundex.SILENT_MARKER);
        sb.append(y15.d);
        sb.append(Soundex.SILENT_MARKER);
        return tmc.a(sb, y15.F, "-.*-optimized");
    }

    @JvmStatic
    public static final String c(y15 y15) {
        Intrinsics.checkNotNullParameter(y15, "faceInfo");
        StringBuilder sb = new StringBuilder();
        sb.append(y15.f12357a);
        sb.append(Soundex.SILENT_MARKER);
        sb.append(y15.d);
        sb.append(Soundex.SILENT_MARKER);
        sb.append(y15.F);
        sb.append(Soundex.SILENT_MARKER);
        return tmc.a(sb, y15.G, "-optimized_rect");
    }

    public static String d(y15 y15) {
        Intrinsics.checkNotNullParameter(y15, "faceInfo");
        StringBuilder sb = new StringBuilder();
        sb.append(y15.f12357a);
        sb.append(Soundex.SILENT_MARKER);
        return cic.a(sb, y15.d, "-ref");
    }

    @JvmStatic
    public static final Bitmap e(y15 y15) {
        Bitmap a2;
        Intrinsics.checkNotNullParameter(y15, "faceInfo");
        String a3 = a(y15);
        synchronized (c) {
            a2 = f8306a.a(a3);
        }
        return a2;
    }

    @JvmStatic
    public static final synchronized Bitmap f(y15 y15) {
        Bitmap bitmap;
        Object obj;
        synchronized (p1.class) {
            Intrinsics.checkNotNullParameter(y15, "faceInfo");
            Regex regex = new Regex(b(y15));
            synchronized (c) {
                Set<String> keySet = f8306a.f3021a.keySet();
                Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
                Iterator<T> it = keySet.iterator();
                while (true) {
                    bitmap = null;
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (regex.matches((String) obj)) {
                        break;
                    }
                }
                String str = (String) obj;
                if (str != null) {
                    bitmap = f8306a.a(str);
                }
            }
        }
        return bitmap;
    }

    public static Bitmap g(y15 y15) {
        Bitmap a2;
        Intrinsics.checkNotNullParameter(y15, "faceInfo");
        String d2 = d(y15);
        synchronized (c) {
            a2 = f8306a.a(d2);
        }
        return a2;
    }

    @JvmStatic
    public static final void h(Bitmap bitmap, y15 y15) {
        Intrinsics.checkNotNullParameter(y15, "faceInfo");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String a2 = a(y15);
        synchronized (c) {
            f8306a.b(bitmap, a2);
            kg8.c("AIBestTakeFaceCache", 3, n1.INSTANCE);
            Unit unit = Unit.INSTANCE;
        }
    }

    @JvmStatic
    public static final void i(y15 y15, Rect rect) {
        Intrinsics.checkNotNullParameter(y15, "faceInfo");
        Intrinsics.checkNotNullParameter(rect, "rect");
        String c2 = c(y15);
        synchronized (c) {
            b.b(rect, c2);
            Unit unit = Unit.INSTANCE;
        }
    }

    public static void j(Bitmap bitmap, y15 y15) {
        Intrinsics.checkNotNullParameter(y15, "faceInfo");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String d2 = d(y15);
        synchronized (c) {
            f8306a.b(bitmap, d2);
            kg8.c("AIBestTakeFaceCache", 3, o1.INSTANCE);
            Unit unit = Unit.INSTANCE;
        }
    }
}
