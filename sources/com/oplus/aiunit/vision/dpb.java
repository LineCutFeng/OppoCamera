package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Size;
import com.oplus.aiunit.vision.g5a;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LnSCacheManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSCacheManager$asyncCacheResultToDisk$1", f = "LnSCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nLnSCacheManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LnSCacheManager.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSCacheManager$asyncCacheResultToDisk$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,283:1\n1855#2,2:284\n*S KotlinDebug\n*F\n+ 1 LnSCacheManager.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSCacheManager$asyncCacheResultToDisk$1\n*L\n179#1:284,2\n*E\n"})
/* loaded from: classes8.dex */
public final class dpb extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Size $baseResSize;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ List<prb> $resultData;
    int label;
    final /* synthetic */ mpb this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dpb(Size size, mpb mpb, qlc qlc, List<prb> list, Continuation<? super dpb> continuation) {
        super(2, continuation);
        this.$baseResSize = size;
        this.this$0 = mpb;
        this.$mediaItem = qlc;
        this.$resultData = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new dpb(this.$baseResSize, this.this$0, this.$mediaItem, this.$resultData, continuation);
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Throwable, java.lang.Object, kotlin.coroutines.CoroutineContext] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        byte[] bArr;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        g5a.a g6;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("LnSCacheManager.asyncCacheResultToDisk");
            Size size = this.$baseResSize;
            ArrayList arrayList = new ArrayList();
            List<prb> list = this.$resultData;
            qlc qlc = this.$mediaItem;
            for (prb prb : list) {
                int K = qlc.K();
                Intrinsics.checkNotNullParameter(prb, "<this>");
                Bitmap bitmap = prb.f8628a;
                Rect rect = new Rect();
                prb.b.roundOut(rect);
                arrayList.add(new zob(bitmap, rect, K, prb.c));
            }
            Unit unit = Unit.INSTANCE;
            tpb tpb = new tpb(0, size, arrayList);
            mpb mpb = this.this$0;
            Context context = mpb.f7271a.getContext();
            qlc qlc2 = this.$mediaItem;
            long currentTimeMillis = System.currentTimeMillis();
            upb upb = (upb) mpb.b.getValue();
            upb.getClass();
            Intrinsics.checkNotNullParameter(tpb, "drawable");
            int size2 = tpb.c.size();
            th = 0;
            if (size2 <= 0) {
                kg8.u("LnSDrawableDataCodec", th, vpb.INSTANCE, 2);
                bArr = th;
            } else {
                DataOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byteArrayOutputStream = new DataOutputStream(byteArrayOutputStream);
                    byteArrayOutputStream.writeInt(tpb.f10454a);
                    Size size3 = tpb.b;
                    byteArrayOutputStream.writeInt(size3.getWidth());
                    byteArrayOutputStream.writeInt(size3.getHeight());
                    byteArrayOutputStream.writeInt(size2);
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    Object unused = BuildersKt__BuildersKt.runBlocking$default(th, new wpb(tpb, upb, arrayList3, arrayList2, null), 1, th);
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        byteArrayOutputStream.writeInt(((Number) it.next()).intValue());
                    }
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        byteArrayOutputStream.write((byte[]) it2.next());
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            kg8.i("LnSCacheManager", new gpb(bArr, currentTimeMillis), 2);
            if (bArr == null) {
                kg8.u("LnSCacheManager", th, epb.INSTANCE, 2);
            } else {
                Size size4 = tpb.b;
                fue fue = qlc2.b;
                Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
                ksb ksb = new ksb(size4, fue, qlc2.p(), qlc2.K());
                zu2 zu2 = new zu2(15, StorageType.DISK_ONLY, null, 0, 0.0f, 28);
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(g5a.class);
                } else {
                    autoCloseable = th;
                }
                try {
                    g5a g5a = (g5a) autoCloseable;
                    if (!(g5a == null || (g6 = g5a.g6()) == null)) {
                        if (g6.b(ksb)) {
                            g6.d(ksb, zu2);
                        }
                        g6.c(ksb, bArr, zu2);
                    }
                    Unit unit2 = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(autoCloseable, th);
                    kg8.i("LnSCacheManager", new fpb(tpb, currentTimeMillis), 2);
                } finally {
                    try {
                        throw th;
                    } catch (Throwable th) {
                    }
                }
            }
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((dpb) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
