package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systems.spawn.SpawnSystem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SpawnSystem.kt */
@SourceDebugExtension({"SMAP\nSpawnSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem$resetExposeEventRecord$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,816:1\n1855#2,2:817\n*S KotlinDebug\n*F\n+ 1 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem$resetExposeEventRecord$1\n*L\n178#1:817,2\n*E\n"})
/* loaded from: classes8.dex */
public final class b3l extends Lambda implements Function1<qb7, Unit> {
    final /* synthetic */ SpawnSystem this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b3l(SpawnSystem spawnSystem) {
        super(1);
        this.this$0 = spawnSystem;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(qb7 qb7) {
        invoke(qb7);
        return Unit.INSTANCE;
    }

    public final void invoke(qb7 qb7) {
        Intrinsics.checkNotNullParameter(qb7, "$this$scene");
        for (hlb hlb : this.this$0.d().b().a(hlb.g)) {
            hlb.e = false;
        }
    }
}
