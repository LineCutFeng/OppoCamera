package com.oplus.gallery.business_lib.timeline.viewmodel;

import com.oplus.aiunit.vision.edo;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.kg8;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineViewModel.kt */
/* loaded from: classes8.dex */
public final class i extends Lambda implements Function0<String> {
    final /* synthetic */ List<String> $list;
    final /* synthetic */ gam $this_apply;
    final /* synthetic */ long $time;
    final /* synthetic */ String $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, long j, gam gam, List<String> list) {
        super(0);
        this.$type = str;
        this.$time = j;
        this.$this_apply = gam;
        this.$list = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("loadLocation callback,type:");
        sb.append(this.$type);
        sb.append(",cost=");
        long j = this.$time;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ",size:");
        List<String> list = this.$this_apply.g;
        Integer num = null;
        sb.append(list != null ? Integer.valueOf(list.size()) : null);
        sb.append("->");
        List<String> list2 = this.$list;
        if (list2 != null) {
            num = Integer.valueOf(list2.size());
        }
        sb.append(num);
        sb.append(",node:[");
        sb.append(this.$this_apply);
        sb.append(']');
        return sb.toString();
    }
}
