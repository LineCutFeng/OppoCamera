package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.y11;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FileManagerProviderNotifier.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.notify.FileManagerProviderNotifier$notifyMediaChange$1", f = "FileManagerProviderNotifier.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nFileManagerProviderNotifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileManagerProviderNotifier.kt\ncom/oplus/gallery/framework/abilities/notify/FileManagerProviderNotifier$notifyMediaChange$1\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,88:1\n526#2:89\n511#2,6:90\n*S KotlinDebug\n*F\n+ 1 FileManagerProviderNotifier.kt\ncom/oplus/gallery/framework/abilities/notify/FileManagerProviderNotifier$notifyMediaChange$1\n*L\n51#1:89\n51#1:90,6\n*E\n"})
/* loaded from: classes9.dex */
public final class bv7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<Long, Long> $data;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bv7(Map<Long, Long> map, Continuation<? super bv7> continuation) {
        super(2, continuation);
        this.$data = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bv7(this.$data, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Map<Long, Long> map = this.$data;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Long, Long> entry : map.entrySet()) {
                if (cv7.f3003a.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (!linkedHashMap.isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putSerializable("key_uri_pair_list", new HashMap(linkedHashMap));
                context.getContentResolver().call(vdo.a(new StringBuilder(), (String) y11.f.q.getValue(), ".provider.shortcutprovider"), "update_short_cut", (String) null, bundle);
                Set<Long> mutableSet = CollectionsKt.toMutableSet(cv7.f3003a);
                mutableSet.removeAll(linkedHashMap.keySet());
                mutableSet.addAll(linkedHashMap.values());
                Set<Long> set = cv7.f3003a;
                cv7.f3003a = mutableSet;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((bv7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
