package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedDayAlbum.kt */
/* loaded from: classes8.dex */
public final class m4h extends Lambda implements Function0<String> {
    final /* synthetic */ Cursor $it;
    final /* synthetic */ List<gam> $nodes;
    final /* synthetic */ long $queryTime;
    final /* synthetic */ long $time;
    final /* synthetic */ TimeNodeType $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m4h(TimeNodeType timeNodeType, Cursor cursor, List<gam> list, long j, long j2) {
        super(0);
        this.$type = timeNodeType;
        this.$it = cursor;
        this.$nodes = list;
        this.$queryTime = j;
        this.$time = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getTimeNodes. type:");
        sb.append(this.$type);
        sb.append(", count:");
        sb.append(this.$it.getCount());
        sb.append(", nodeSize:");
        nd5.a(this.$nodes, sb, ", queryTime:");
        sb.append(this.$queryTime);
        sb.append(", totalTime:");
        long j = this.$time;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
