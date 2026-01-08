package com.oplus.aiunit.vision;

import android.os.Bundle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RealInterceptorChain.kt */
@SourceDebugExtension({"SMAP\nRealInterceptorChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealInterceptorChain.kt\ncom/oplus/gallery/foundation/uiflowinterceptor/RealInterceptorChain\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1855#2,2:65\n*S KotlinDebug\n*F\n+ 1 RealInterceptorChain.kt\ncom/oplus/gallery/foundation/uiflowinterceptor/RealInterceptorChain\n*L\n62#1:65,2\n*E\n"})
/* loaded from: classes9.dex */
public final class zfi extends eq1<Bundle, Unit> {
    public final Function1<Bundle, Unit> d;
    public final Function1<Bundle, Unit> e;
    public final Function1<Bundle, Unit> f;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super android.os.Bundle, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super android.os.Bundle, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super android.os.Bundle, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public zfi(List<? extends hca<Bundle, Unit>> list, int i, Bundle bundle, Function1<? super Bundle, Unit> function1, Function1<? super Bundle, Unit> function12, Function1<? super Bundle, Unit> function13) {
        super(list, i, bundle);
        this.d = function1;
        this.e = function12;
        this.f = function13;
    }

    @Override // com.oplus.aiunit.vision.hca.a
    public final void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "param");
        this.d.invoke(bundle);
    }

    @Override // com.oplus.aiunit.vision.hca.a
    public final void b(Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "param");
        this.e.invoke(bundle);
    }

    @Override // com.oplus.aiunit.vision.hca.a
    public final void c(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        this.f.invoke(bundle);
    }

    public final void d() {
        for (hca hca : this.f3798a) {
            hca.destroy();
        }
    }

    public final void e(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        List<hca<Param, Result>> list = this.f3798a;
        int size = list.size();
        int i = this.b;
        if (i >= size) {
            Intrinsics.checkNotNullParameter(bundle, "param");
            this.d.invoke(bundle);
            return;
        }
        ((hca) list.get(i)).a(new zfi(this.f3798a, i + 1, bundle, this.d, this.e, this.f));
    }

    @Override // com.oplus.aiunit.vision.hca.a
    public final /* bridge */ /* synthetic */ Unit proceed(Object obj) {
        e((Bundle) obj);
        return Unit.INSTANCE;
    }

    public /* synthetic */ zfi(List list, Function1 function1, Function1 function12) {
        this(list, function1, function12, xfi.INSTANCE);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public zfi(List<? extends hca<Bundle, Unit>> list, Function1<? super Bundle, Unit> function1, Function1<? super Bundle, Unit> function12, Function1<? super Bundle, Unit> function13) {
        this(list, 0, new Bundle(), function1, function12, function13);
        Intrinsics.checkNotNullParameter(list, "interceptors");
        Intrinsics.checkNotNullParameter(function1, "onSuccessCallback");
        Intrinsics.checkNotNullParameter(function12, "onFailCallback");
        Intrinsics.checkNotNullParameter(function13, "onProgressCallback");
    }
}
