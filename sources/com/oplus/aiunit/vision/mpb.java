package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LnSCacheManager.kt */
@SourceDebugExtension({"SMAP\nLnSCacheManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LnSCacheManager.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSCacheManager\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,283:1\n46#2,3:284\n50#3:287\n29#3:288\n50#3:292\n29#3:293\n50#3:295\n29#3:296\n81#4:289\n81#4:294\n81#4:297\n1855#5,2:290\n*S KotlinDebug\n*F\n+ 1 LnSCacheManager.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSCacheManager\n*L\n112#1:284,3\n136#1:287\n136#1:288\n230#1:292\n230#1:293\n257#1:295\n257#1:296\n136#1:289\n230#1:294\n257#1:297\n152#1:290,2\n*E\n"})
/* loaded from: classes8.dex */
public final class mpb {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f7271a;
    public final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: LnSCacheManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<upb> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final upb invoke() {
            return new upb();
        }
    }

    public mpb(PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        this.f7271a = photoViewModel;
    }

    public static Pair a(qlc qlc, Size size) {
        fue fue = qlc.b;
        Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
        long p = qlc.p();
        int K = qlc.K();
        Intrinsics.checkNotNullParameter(size, "baseSize");
        Intrinsics.checkNotNullParameter(fue, "filePath");
        return TuplesKt.to(new bpb(size, fue, p, K), new zu2(15, StorageType.DISK_ONLY, StorageQuality.NOT_CARE, 0, 0.0f, 24));
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable, java.util.ArrayList] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00a0 A[Catch: all -> 0x0102, TRY_LEAVE, TryCatch #0 {all -> 0x0102, blocks: (B:9:0x0064, B:11:0x007f, B:13:0x0085, B:15:0x008b, B:17:0x0095, B:22:0x00a0, B:24:0x00aa), top: B:40:0x0064 }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00aa A[Catch: all -> 0x0102, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0102, blocks: (B:9:0x0064, B:11:0x007f, B:13:0x0085, B:15:0x008b, B:17:0x0095, B:22:0x00a0, B:24:0x00aa), top: B:40:0x0064 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00f9  */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList b(com.oplus.aiunit.vision.qlc r24, android.util.Size r25) {
        /*
        // Method dump skipped, instructions count: 267
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mpb.b(com.oplus.aiunit.vision.qlc, android.util.Size):java.util.ArrayList");
    }
}
