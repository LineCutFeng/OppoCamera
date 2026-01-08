package com.oplus.aiunit.vision;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RtTexPool.kt */
@SourceDebugExtension({"SMAP\nRtTexPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RtTexPool.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/helper/RtTexPool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1#2:94\n1747#3,3:95\n*S KotlinDebug\n*F\n+ 1 RtTexPool.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/helper/RtTexPool\n*L\n91#1:95,3\n*E\n"})
/* loaded from: classes9.dex */
public final class f7j implements mka {

    /* renamed from: a  reason: collision with root package name */
    public final eri f4023a;
    public final Set<seb> b;
    public final Set<ioa> c = Collections.synchronizedSet(new LinkedHashSet());

    /* compiled from: RtTexPool.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<ioa, Boolean> {
        final /* synthetic */ f7j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(f7j f7j) {
            super(1);
            this.this$0 = f7j;
        }

        public final Boolean invoke(ioa ioa) {
            f7j f7j = this.this$0;
            Intrinsics.checkNotNull(ioa);
            return Boolean.valueOf(f7j.b(ioa));
        }
    }

    public f7j(eri eri, Set<seb> set) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNullParameter(set, "whitelist");
        this.f4023a = eri;
        this.b = set;
    }

    @Override // com.oplus.aiunit.vision.mka
    public final void a() {
        Set<ioa> set = this.c;
        Intrinsics.checkNotNullExpressionValue(set, "realRtTexPool");
        synchronized (set) {
            Set<ioa> set2 = this.c;
            Intrinsics.checkNotNullExpressionValue(set2, "realRtTexPool");
            CollectionsKt.removeAll(set2, new a(this));
        }
    }

    public final boolean b(ioa ioa) {
        boolean z;
        Set<seb> set = this.b;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            for (seb seb : set) {
                if (Intrinsics.areEqual(ioa, this.f4023a.b(seb))) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (!(!z)) {
            return false;
        }
        ioa.a();
        if (!ioa.z()) {
            return true;
        }
        return false;
    }
}
