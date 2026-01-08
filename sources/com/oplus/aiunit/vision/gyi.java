package com.oplus.aiunit.vision;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ResourcesCaches.kt */
@SourceDebugExtension({"SMAP\nResourcesCaches.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourcesCaches.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/ResourcesCaches\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
/* loaded from: classes9.dex */
public final class gyi<KEY, VALUE> {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<KEY, VALUE> f4849a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super KEY, ? extends VALUE> */
    /* JADX WARN: Multi-variable type inference failed */
    public gyi(Function1<? super KEY, ? extends VALUE> function1) {
        Intrinsics.checkNotNullParameter(function1, "resourcesMaker");
        this.f4849a = function1;
    }

    public final Object a(Integer num, Integer num2) {
        ConcurrentHashMap concurrentHashMap = this.b;
        Object obj = concurrentHashMap.get(num);
        if (obj != null) {
            return obj;
        }
        VALUE invoke = this.f4849a.invoke(num);
        if (invoke != null) {
            concurrentHashMap.put(num, invoke);
        } else {
            invoke = null;
        }
        if (invoke == null) {
            return num2;
        }
        return invoke;
    }
}
