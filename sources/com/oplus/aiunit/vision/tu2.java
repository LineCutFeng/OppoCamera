package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CacheManager.kt */
@SourceDebugExtension({"SMAP\nCacheManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheManager.kt\ncom/oplus/gallery/pictureeditorpage/frame/CacheManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,247:1\n201#1,2:248\n203#1:252\n201#1,2:253\n203#1:257\n201#1,2:264\n203#1:268\n215#2,2:250\n215#2,2:255\n215#2,2:258\n215#2,2:260\n215#2,2:262\n215#2,2:266\n*S KotlinDebug\n*F\n+ 1 CacheManager.kt\ncom/oplus/gallery/pictureeditorpage/frame/CacheManager\n*L\n71#1:248,2\n71#1:252\n80#1:253,2\n80#1:257\n214#1:264,2\n214#1:268\n71#1:250,2\n80#1:255,2\n181#1:258,2\n192#1:260,2\n202#1:262,2\n214#1:266,2\n*E\n"})
/* loaded from: classes10.dex */
public final class tu2 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10522a;
    public final pzl b;
    public final EnumMap c = new EnumMap(EditCacheType.class);
    public Bitmap d;
    public g4j e;

    public tu2(Context context, int i, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10522a = context;
        this.b = new pzl(context, String.valueOf(i), z);
    }

    public final void a() {
        this.b.clear();
        for (Map.Entry entry : this.c.entrySet()) {
            ((eia) entry.getValue()).clear();
        }
        Context context = this.f10522a;
        synchronized (ex7.d) {
            ex7.b(context, ex7.e);
        }
        this.d = null;
        this.e = null;
    }

    public final void b(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            kg8.K("CacheManager", "createThumbnail, srcBitmap is null!", null);
        } else {
            this.d = w52.w(bitmap, 960, false);
        }
    }

    public final void c(g4j g4j, Function1 function1) {
        for (Map.Entry entry : this.c.entrySet()) {
            h16 h16 = (h16) function1.invoke(entry.getValue());
            if (h16 != null) {
                g4j.g.put(entry.getKey(), h16);
            }
        }
    }

    @JvmOverloads
    public final g4j d() {
        boolean z;
        g4j g4j = this.e;
        boolean z2 = false;
        if (g4j != null) {
            Bitmap bitmap = g4j.c;
            if (bitmap == null || bitmap.isRecycled()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                z2 = true;
            }
        }
        if (z2) {
            return this.e;
        }
        g4j j = this.b.peek();
        if (j != null) {
            return j;
        }
        return null;
    }

    @JvmOverloads
    public final boolean e(Bitmap bitmap, HashMap hashMap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        g4j k = this.b.k(-1, bitmap);
        if (k == null) {
            return false;
        }
        b(bitmap);
        if (hashMap != null) {
            EditCacheType editCacheType = EditCacheType.HDR_IMAGE;
            boolean containsKey = hashMap.containsKey(editCacheType);
            EnumMap enumMap = this.c;
            Context context = this.f10522a;
            if (containsKey && !enumMap.containsKey(editCacheType)) {
                kg8.e("CacheManager", "[ensureExtendStack] add HDR stack", null);
                enumMap.put((EnumMap) editCacheType, (EditCacheType) new as9(context));
            }
            EditCacheType editCacheType2 = EditCacheType.OLIVE_PHOTO;
            if (hashMap.containsKey(editCacheType2) && !enumMap.containsKey(editCacheType2)) {
                kg8.e("CacheManager", "[ensureExtendStack] add LIVE stack", null);
                enumMap.put((EnumMap) editCacheType2, (EditCacheType) new a1e(context));
            }
            ou2 ou2 = new ou2(hashMap);
            for (Map.Entry entry : enumMap.entrySet()) {
                h16 invoke = ou2.invoke((ou2) entry.getKey(), entry.getValue());
                if (invoke != null) {
                    k.g.put(entry.getKey(), invoke);
                }
            }
        }
        this.e = k;
        if (k.b == 0) {
            return true;
        }
        return false;
    }
}
