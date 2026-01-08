package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AvTrack.kt */
@SourceDebugExtension({"SMAP\nAvTrack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvTrack.kt\ncom/oplus/gallery/framework/editingability/track/AvTrack\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
/* loaded from: classes9.dex */
public final class di1 implements IAvTrack {

    /* renamed from: a  reason: collision with root package name */
    public final String f3285a;
    public final IAvTrack.AvTrackType b;
    public final String c;
    public final CopyOnWriteArrayList<wg1> d = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<vi1> e = new CopyOnWriteArrayList<>();

    public di1(String str, IAvTrack.AvTrackType avTrackType) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(avTrackType, "type");
        this.f3285a = str;
        this.b = avTrackType;
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.c = uuid;
        new CopyOnWriteArrayList();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || di1.class != obj.getClass() || !Intrinsics.areEqual(this.c, ((di1) obj).c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }
}
