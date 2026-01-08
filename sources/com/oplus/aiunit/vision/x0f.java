package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.u1f;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetGroupAlbumSet.kt */
/* loaded from: classes8.dex */
public final class x0f extends Lambda implements Function0<String> {
    final /* synthetic */ List<wmc> $albums;
    final /* synthetic */ List<u1f.b> $personPetGroupEntryList;
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x0f(List<u1f.b> list, List<wmc> list2, long j) {
        super(0);
        this.$personPetGroupEntryList = list;
        this.$albums = list2;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("run,end size:");
        nd5.a(this.$personPetGroupEntryList, sb, "->");
        nd5.a(this.$albums, sb, ",cost:");
        long j = this.$time;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
