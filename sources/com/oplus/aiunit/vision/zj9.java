package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.o4k;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GxShaderWorkerImpl.kt */
@SourceDebugExtension({"SMAP\nGxShaderWorkerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxShaderWorkerImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxShaderWorkerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1194#2,2:80\n1222#2,4:82\n1#3:86\n*S KotlinDebug\n*F\n+ 1 GxShaderWorkerImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxShaderWorkerImpl\n*L\n36#1:80,2\n36#1:82,4\n*E\n"})
/* loaded from: classes8.dex */
public final class zj9 {

    /* compiled from: GxShaderWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public final class a extends bh9 implements o4k {
        public final o4k.a d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(o4k.a aVar) {
            super(0);
            Intrinsics.checkNotNullParameter(aVar, "type");
            this.d = aVar;
        }

        @Override // com.oplus.aiunit.vision.o4k
        public final o4k.a getType() {
            return this.d;
        }

        public final String toString() {
            int u = u();
            return "ShaderImpl(handle=" + u + ", type=" + this.d + ")";
        }
    }

    public zj9(fh9 fh9) {
        Intrinsics.checkNotNullParameter(fh9, "gxDispensers");
        List listOf = CollectionsKt.listOf((Object[]) new a[]{new a(o4k.a.b.b), new a(o4k.a.C0363a.b)});
        LinkedHashMap linkedHashMap = new LinkedHashMap(z53.a(listOf, 16));
        for (Object obj : listOf) {
            linkedHashMap.put(((o4k) obj).getType(), obj);
        }
    }
}
