package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OCloudSyncApi.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.OCloudSyncApi$trackLocalDetails$1", f = "OCloudSyncApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nOCloudSyncApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OCloudSyncApi.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/OCloudSyncApi$trackLocalDetails$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,379:1\n1549#2:380\n1620#2,3:381\n1549#2:384\n1620#2,3:385\n*S KotlinDebug\n*F\n+ 1 OCloudSyncApi.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/OCloudSyncApi$trackLocalDetails$1\n*L\n274#1:380\n274#1:381,3\n284#1:384\n284#1:385,3\n*E\n"})
/* loaded from: classes9.dex */
public final class wnd extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $traceId;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wnd(String str, Continuation<? super wnd> continuation) {
        super(2, continuation);
        this.$traceId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wnd(this.$traceId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList o = ixb.o(0, -1, "_global_id IS NOT NULL", null, null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(o, 10));
            for (Iterator it = o.iterator(); it.hasNext(); it = it) {
                a aVar = (a) it.next();
                arrayList.add(new CloudSyncTrackHelper.MediaLocalEntry(aVar.l, Boxing.boxLong(aVar.i()), Boxing.boxInt(aVar.Y), aVar.k, aVar.h(), que.b.a(aVar.G), Boxing.boxLong(aVar.h), aVar.n(), Boxing.boxLong(aVar.R), AccountManager.f14172a.c().b(), Boxing.boxLong(aVar.P), Boxing.boxInt(aVar.T)));
            }
            ArrayList b = ro0.b();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            ArrayList<qub> a2 = oll.b(context).a(b, null);
            Intrinsics.checkNotNull(a2);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(a2, 10));
            Iterator<qub> it2 = a2.iterator();
            while (it2.hasNext()) {
                qub next = it2.next();
                String str = next.f;
                if (str == null) {
                    str = "";
                } else {
                    Intrinsics.checkNotNull(str);
                }
                arrayList2.add(new CloudSyncTrackHelper.a(Boxing.boxInt(next.e), Boxing.boxInt(next.g), str));
            }
            List mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.chunked(arrayList, 100));
            List mutableList2 = CollectionsKt.toMutableList((Collection) CollectionsKt.chunked(arrayList2, 100));
            int max = Math.max(mutableList.size(), mutableList2.size());
            for (int i = 0; i < max; i++) {
                CloudSyncTrackHelper.d dVar = new CloudSyncTrackHelper.d((List) CollectionsKt.removeFirstOrNull(mutableList), (List) CollectionsKt.removeFirstOrNull(mutableList2));
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                String str2 = this.$traceId;
                String h = ydb.h(dVar);
                Intrinsics.checkNotNullExpressionValue(h, "toJson(...)");
                Intrinsics.checkNotNullParameter(h, "result");
                do1.b("2006014037", new su3(str2, h));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wnd) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
