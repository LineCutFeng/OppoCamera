package com.oplus.aiunit.vision;

import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AvClip.kt */
@SourceDebugExtension({"SMAP\nAvClip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvClip.kt\ncom/oplus/gallery/framework/editingability/track/AvClip\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n1#2:159\n1864#3,3:160\n*S KotlinDebug\n*F\n+ 1 AvClip.kt\ncom/oplus/gallery/framework/editingability/track/AvClip\n*L\n112#1:160,3\n*E\n"})
/* loaded from: classes9.dex */
public final class wg1 implements a4a {

    /* renamed from: a  reason: collision with root package name */
    public final String f11679a;
    public final v71 b;
    public final fhm c;
    public final CopyOnWriteArrayList<fh1> d = new CopyOnWriteArrayList<>();

    public wg1(sg1 sg1, fhm fhm, fhm fhm2, fhm fhm3) {
        Intrinsics.checkNotNullParameter(sg1, "asset");
        Intrinsics.checkNotNullParameter(fhm, "assetStart");
        Intrinsics.checkNotNullParameter(fhm2, "assetEnd");
        Intrinsics.checkNotNullParameter(fhm3, "trackPosition");
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.f11679a = uuid;
        this.b = new v71(sg1, new fhm(fhm), new fhm(fhm2));
        this.c = new fhm(fhm3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wg1.class != obj.getClass() || !Intrinsics.areEqual(this.f11679a, ((wg1) obj).f11679a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f11679a.hashCode();
    }
}
