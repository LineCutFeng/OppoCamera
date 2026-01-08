package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.RecordType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SessionProxy.kt */
@SourceDebugExtension({"SMAP\nSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$recoverEffect$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,1211:1\n766#2:1212\n857#2,2:1213\n1864#2,2:1215\n1866#2:1224\n526#3:1217\n511#3,6:1218\n*S KotlinDebug\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$recoverEffect$1\n*L\n832#1:1212\n832#1:1213,2\n833#1:1215,2\n833#1:1224\n838#1:1217\n838#1:1218,6\n*E\n"})
/* loaded from: classes10.dex */
public final class n0k extends Lambda implements Function1<b4a, Unit> {
    final /* synthetic */ a4a $clip;
    final /* synthetic */ b4a $editor;
    final /* synthetic */ Function1<mp6, Unit> $listener;
    final /* synthetic */ List<yde> $recordList;
    final /* synthetic */ a0k this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.yde> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.mp6, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n0k(List<? extends yde> list, a0k a0k, b4a b4a, a4a a4a, Function1<? super mp6, Unit> function1) {
        super(1);
        this.$recordList = list;
        this.this$0 = a0k;
        this.$editor = b4a;
        this.$clip = a4a;
        this.$listener = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b4a b4a) {
        invoke(b4a);
        return Unit.INSTANCE;
    }

    public final void invoke(b4a b4a) {
        Object obj;
        int i;
        Map.Entry entry;
        d4a d4a;
        Intrinsics.checkNotNullParameter(b4a, "$this$withRenderingOnce");
        List<yde> list = this.$recordList;
        a0k a0k = this.this$0;
        b4a b4a2 = this.$editor;
        a4a a4a = this.$clip;
        Function1<mp6, Unit> function1 = this.$listener;
        try {
            Result.Companion companion = Result.Companion;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (true) {
                i = 1;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((yde) next).g() != RecordType.IMAGE) {
                    i = 0;
                }
                if (i != 0) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                Object next2 = it2.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                yde yde = (yde) next2;
                boolean z = i2 == arrayList.size() - i ? i : false;
                if (!yde.j() || !yde.i()) {
                    entry = null;
                } else {
                    LinkedHashMap<yde, d4a> linkedHashMap = a0k.g;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<yde, d4a> entry2 : linkedHashMap.entrySet()) {
                        if (Intrinsics.areEqual(entry2.getKey().e(), yde.e()) && entry2.getKey().i()) {
                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    entry = (Map.Entry) CollectionsKt.firstOrNull(linkedHashMap2.entrySet());
                }
                if (entry != null) {
                    a0k.C(a0k, (yde) entry.getKey(), yde, z, 8);
                    d4a = (d4a) entry.getValue();
                } else {
                    d4a = a0k.i(yde, b4a2, a4a, -1, z);
                }
                if (!(!z || function1 == null || d4a == null)) {
                    d4a.g(function1);
                }
                i = 1;
                i2 = i3;
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r14 = Result.m102exceptionOrNullimpl(obj);
        if (r14 != null) {
            v83.f("recoverEffect, error = ", r14, "SessionProxy", 3, null);
        }
    }
}
