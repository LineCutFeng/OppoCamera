package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.uze;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetAlbumSet.kt */
/* loaded from: classes8.dex */
public final class aye extends Lambda implements Function0<String> {
    final /* synthetic */ List<wmc> $albums;
    final /* synthetic */ List<uze.a> $personPetEntryList;
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aye(List<uze.a> list, List<wmc> list2, long j) {
        super(0);
        this.$personPetEntryList = list;
        this.$albums = list2;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("run,load size:");
        nd5.a(this.$personPetEntryList, sb, "->");
        nd5.a(this.$albums, sb, " cost:");
        long j = this.$time;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
