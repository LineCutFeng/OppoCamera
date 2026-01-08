package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.cache.CacheType;
import com.oplus.gallery.videoeditorpage.video.cache.CleanModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CacheManager.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.cache.CacheManager$release$1", f = "CacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCacheManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheManager.kt\ncom/oplus/gallery/videoeditorpage/video/cache/CacheManager$release$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,189:1\n766#2:190\n857#2,2:191\n1855#2,2:193\n766#2:195\n857#2,2:196\n1855#2,2:198\n*S KotlinDebug\n*F\n+ 1 CacheManager.kt\ncom/oplus/gallery/videoeditorpage/video/cache/CacheManager$release$1\n*L\n68#1:190\n68#1:191,2\n69#1:193,2\n71#1:195\n71#1:196,2\n72#1:198,2\n*E\n"})
/* loaded from: classes11.dex */
public final class qu2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public qu2(Continuation<? super qu2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new qu2(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EnumEntries<CacheType> entries = CacheType.getEntries();
            ArrayList arrayList = new ArrayList();
            Iterator<E> it = entries.iterator();
            while (true) {
                boolean z2 = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((CacheType) next).getCleanModel() == CleanModel.AUTO_TMP) {
                    z2 = true;
                }
                if (z2) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                tt7 tt7 = new tt7(((CacheType) it2.next()).getCacheTypeDir());
                if (tt7.e() && tt7.p()) {
                    su2.b(tt7);
                }
            }
            EnumEntries<CacheType> entries2 = CacheType.getEntries();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : entries2) {
                if (((CacheType) obj2).getCleanModel() == CleanModel.AUTO_ALL) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                pv7.p(((CacheType) it3.next()).getCacheTypeDir());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((qu2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
