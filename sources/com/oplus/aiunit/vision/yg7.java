package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Size;
import com.oplus.gallery.videoeditorpage.video.cache.CacheType;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ExportBaseTask.kt */
@SourceDebugExtension({"SMAP\nExportBaseTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportBaseTask.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/task/ExportBaseTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,161:1\n1#2:162\n1855#3:163\n1856#3:165\n29#4:164\n*S KotlinDebug\n*F\n+ 1 ExportBaseTask.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/task/ExportBaseTask\n*L\n105#1:163\n105#1:165\n108#1:164\n*E\n"})
/* loaded from: classes11.dex */
public abstract class yg7 {

    /* renamed from: a  reason: collision with root package name */
    public final ch6 f12548a;
    public long b;
    public final String c = CacheType.VIDEO.getCacheTypeDir() + "video_tmp.mp4";
    public final String d = CacheType.COVER.getCacheTypeDir() + "cover_tmp.jpg";

    /* compiled from: ExportBaseTask.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[scaleCoverBitmap] cover bitmap is invalid";
        }
    }

    public yg7(ch6 ch6) {
        Intrinsics.checkNotNullParameter(ch6, "videoEngine");
        this.f12548a = ch6;
    }

    public static Pair b(List list) {
        char c;
        Intrinsics.checkNotNullParameter(list, "itemInfoList");
        Pair pair = new Pair(Uri.EMPTY, 0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            o7h o7h = (o7h) it.next();
            int i = o7h.m;
            int intValue = ((Number) pair.getSecond()).intValue();
            int c2 = vd0.c(i);
            int c3 = vd0.c(intValue);
            if (c2 == c3) {
                c = 0;
            } else if (c2 > c3) {
                c = 1;
            } else {
                c = 65535;
            }
            if (c >= 0) {
                String str = o7h.f9582a;
                Intrinsics.checkNotNullExpressionValue(str, "srcUri");
                pair = new Pair(Uri.parse(str), Integer.valueOf(i));
            }
        }
        return pair;
    }

    public static Bitmap d(Bitmap bitmap, Size size) {
        Bitmap bitmap2;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(size, "videoSize");
        if (!bitmap.isRecycled()) {
            bitmap2 = bitmap;
        } else {
            bitmap2 = null;
        }
        if (bitmap2 == null) {
            kg8.H("ExportBaseTask", 3, a.INSTANCE);
            return bitmap;
        }
        long currentTimeMillis = System.currentTimeMillis();
        float height = ((float) size.getHeight()) / ((float) bitmap.getHeight());
        double ceil = Math.ceil((double) (((float) bitmap.getWidth()) * height));
        double ceil2 = Math.ceil((double) (((float) bitmap.getHeight()) * height));
        if (bitmap.isRecycled()) {
            kg8.b("ExportBaseTask", 3, "[centerCropBitmap]: srcBitmap is isRecycled.");
            return null;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) ceil, (int) ceil2, true);
        Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
        d61.b(currentTimeMillis, new StringBuilder("[scaleCoverBitmap]: Bitmap cost time"), "ExportBaseTask", 3);
        return createScaledBitmap;
    }

    public final String a() {
        return this.d;
    }

    public abstract boolean c();

    public abstract void e(boolean z);

    public final boolean f(Function0 function0, boolean z) {
        if (!c() && !z) {
            return false;
        }
        kg8.b("ExportBaseTask", 3, "stopTaskRunning isStopTask: " + c() + "; force: " + z);
        if (function0 != null) {
            function0.invoke();
        }
        e(false);
        return true;
    }
}
