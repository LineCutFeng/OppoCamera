package com.oplus.aiunit.vision;

import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.business_lib.api.IPushDM;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumPushProcessor.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumPushProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumPushProcessor.kt\ncom/oplus/gallery/sharedalbumpage/push/SharedAlbumPushProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,145:1\n1#2:146\n1855#3,2:147\n*S KotlinDebug\n*F\n+ 1 SharedAlbumPushProcessor.kt\ncom/oplus/gallery/sharedalbumpage/push/SharedAlbumPushProcessor\n*L\n107#1:147,2\n*E\n"})
/* loaded from: classes10.dex */
public final class xek implements IPushDM.a {

    /* renamed from: a  reason: collision with root package name */
    public static final xek f12082a = new xek();
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: SharedAlbumPushProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<CopyOnWriteArrayList<wae>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CopyOnWriteArrayList<wae> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    }

    public static void b(wae wae) {
        Intrinsics.checkNotNullParameter(wae, Constants.METHOD_CALLBACK);
        Lazy lazy = b;
        if (!((CopyOnWriteArrayList) lazy.getValue()).contains(wae)) {
            ((CopyOnWriteArrayList) lazy.getValue()).add(wae);
        }
        kg8.e("SharedAlbumPushProcessor", "registerPushProcessor: ".concat(wae.getClass().getSimpleName()), null);
    }

    public static void c(wae wae) {
        Intrinsics.checkNotNullParameter(wae, Constants.METHOD_CALLBACK);
        ((CopyOnWriteArrayList) b.getValue()).remove(wae);
        kg8.e("SharedAlbumPushProcessor", "unregisterPushProcessor: ".concat(wae.getClass().getSimpleName()), null);
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0100, code lost:
        if (r12.equals("0022") == false) goto L_0x015c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0123, code lost:
        if (r12.equals("0012") == false) goto L_0x015c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0126, code lost:
        r12 = r11.getAlbum();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x012a, code lost:
        if (r12 == null) goto L_0x014b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x012c, code lost:
        r12 = r12.getAlbumId();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0130, code lost:
        if (r12 == null) goto L_0x014b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0132, code lost:
        com.oplus.aiunit.vision.kg8.e("SharedAlbumPushProcessor", "onAlbumDelete: albumId = ".concat(r12), null);
        r0 = kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(r10, kotlinx.coroutines.Dispatchers.getIO(), null, new com.oplus.aiunit.vision.vek(r12, null), 2, null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x014b, code lost:
        r0 = kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(r10, kotlinx.coroutines.Dispatchers.getIO(), null, new com.oplus.aiunit.vision.wek(null), 2, null);
     */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0183 A[LOOP:0: B:51:0x017d->B:53:0x0183, LOOP_END] */
    @Override // com.oplus.gallery.business_lib.api.IPushDM.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(android.content.Context r12, com.oplus.gallery.business_lib.api.IPushDM.b r13) {
        /*
        // Method dump skipped, instructions count: 408
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xek.a(android.content.Context, com.oplus.gallery.business_lib.api.IPushDM$b):boolean");
    }
}
