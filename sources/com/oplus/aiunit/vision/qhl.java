package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.g5a;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* compiled from: SuperTextCacheAbility.kt */
@SourceDebugExtension({"SMAP\nSuperTextCacheAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextCacheAbility.kt\ncom/oplus/gallery/business_lib/supertext/SuperTextCacheAbility\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,237:1\n1855#2,2:238\n1549#2:240\n1620#2,3:241\n1855#2,2:244\n1549#2:246\n1620#2,3:247\n1855#2,2:250\n*S KotlinDebug\n*F\n+ 1 SuperTextCacheAbility.kt\ncom/oplus/gallery/business_lib/supertext/SuperTextCacheAbility\n*L\n70#1:238,2\n87#1:240\n87#1:241,3\n100#1:244,2\n177#1:246\n177#1:247,3\n178#1:250,2\n*E\n"})
/* loaded from: classes8.dex */
public final class qhl {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8997a;
    public final Lazy b = LazyKt.lazy(new a(this));

    /* compiled from: SuperTextCacheAbility.kt */
    @SourceDebugExtension({"SMAP\nSuperTextCacheAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextCacheAbility.kt\ncom/oplus/gallery/business_lib/supertext/SuperTextCacheAbility$diskLruCache$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,237:1\n29#2:238\n81#3:239\n*S KotlinDebug\n*F\n+ 1 SuperTextCacheAbility.kt\ncom/oplus/gallery/business_lib/supertext/SuperTextCacheAbility$diskLruCache$2\n*L\n53#1:238\n53#1:239\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<g5a.c> {
        final /* synthetic */ qhl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qhl qhl) {
            super(0);
            this.this$0 = qhl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final g5a.c invoke() {
            Context applicationContext = this.this$0.f8997a.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            g5a g5a = (g5a) (galleryApplication != null ? galleryApplication.a(g5a.class) : null);
            if (g5a != null) {
                return g5a.k1();
            }
            return null;
        }
    }

    public qhl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f8997a = context;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007f A[Catch: all -> 0x00df, TRY_LEAVE, TryCatch #2 {all -> 0x00df, blocks: (B:6:0x001e, B:8:0x0029, B:13:0x0034, B:18:0x003e, B:22:0x004a, B:24:0x007f, B:29:0x00a1, B:30:0x00ac, B:25:0x0084, B:27:0x008d, B:28:0x009f), top: B:40:0x001e }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00f0 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x000f A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void e(java.util.List r14, boolean r15) {
        /*
        // Method dump skipped, instructions count: 263
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qhl.e(java.util.List, boolean):void");
    }

    public final g5a.c a() {
        return (g5a.c) this.b.getValue();
    }

    public final o90 b(lu2 lu2) {
        byte[] c;
        Intrinsics.checkNotNullParameter(lu2, "key");
        s6o.b();
        g5a.c a2 = a();
        if (!(a2 == null || (c = a2.c(lu2)) == null)) {
            try {
                Result.Companion companion = Result.Companion;
                inb inb = (inb) ydb.c(new String(c, Charsets.UTF_8), inb.class);
                o90 o90 = new o90(new xud(inb.c().a(), 0));
                o90.c = inb.b();
                return o90;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Object r4 = Result.m99constructorimpl(ResultKt.createFailure(th));
                Throwable r5 = Result.m102exceptionOrNullimpl(r4);
                if (r5 != null) {
                    kg8.K("SuperTextCacheAbility", "getOcrResult, json error: " + r5 + ' ', null);
                }
                Result.m98boximpl(r4);
            }
        }
        return null;
    }

    public final void c(List<? extends cq1> list) {
        Intrinsics.checkNotNullParameter(list, "imageList");
        List<? extends cq1> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (cq1 cq1 : list2) {
            arrayList.add(cq1.f);
        }
        sud.b(arrayList);
        for (cq1 cq12 : list2) {
            String str = cq12.f;
            Intrinsics.checkNotNullExpressionValue(str, "mFilePath");
            cwb e = mu2.e(cq12.d, cq12.k, cq12.j, str);
            g5a.c a2 = a();
            if (a2 != null) {
                a2.b(e);
            }
        }
    }

    public final void d(List<oil> list) {
        boolean z;
        Intrinsics.checkNotNullParameter(list, "superTextImageInfoList");
        for (oil oil : list) {
            inb inb = oil.d;
            if (inb != null) {
                hnb[] a2 = inb.a();
                boolean z2 = true;
                if (a2 != null) {
                    if (a2.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        z2 = false;
                    }
                }
                if (!z2) {
                    cwb e = mu2.e(oil.h, oil.g, oil.i, oil.f8074a);
                    g5a.c a3 = a();
                    if (a3 != null) {
                        String h = ydb.h(inb);
                        Intrinsics.checkNotNullExpressionValue(h, "toJson(...)");
                        byte[] bytes = h.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        a3.a(e, bytes);
                    }
                }
            }
        }
    }
}
