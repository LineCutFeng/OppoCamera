package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.m99;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExplorePersonAlbumSet.kt */
/* loaded from: classes8.dex */
public final class if7 extends hxe {
    public int u;

    /* compiled from: ExplorePersonAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;
        final /* synthetic */ if7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(if7 if7, long j) {
            super(0);
            this.this$0 = if7;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("loadGroupEntries, allCount = ");
            sb.append(this.this$0.u);
            sb.append(", cost = ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, "ms");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public if7(fue fue) {
        super(fue);
        Intrinsics.checkNotNullParameter(fue, "path");
    }

    @Override // com.oplus.aiunit.vision.hxe, com.oplus.aiunit.vision.wmc
    public final String E() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.hxe, com.oplus.aiunit.vision.wmc
    public final int P() {
        return this.u;
    }

    @Override // com.oplus.aiunit.vision.hxe, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "ExplorePersonAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.hxe
    public final ArrayList<m99.a> j0() {
        long currentTimeMillis = System.currentTimeMillis();
        String str = m99.f7089a;
        ebi.a aVar = new ebi.a();
        int i = 0;
        aVar.f6623a = 0;
        aVar.b = 9;
        aVar.f = new String[]{"count(*)"};
        aVar.g = "((num_big_faces > 0 OR has_big_face = 1) AND (group_visible = 1 OR (group_visible = 0 AND num_all_faces >= 8))) OR ((num_big_faces > 0 OR has_big_face = 1) AND (num_all_faces < 8 AND num_all_faces >= 2 AND (group_visible IS NULL OR group_visible != 1) OR group_visible = 2))";
        aVar.m = new gw4();
        Integer num = (Integer) aVar.b().a();
        if (num != null) {
            i = num.intValue();
        }
        this.u = i;
        kg8.c("ExplorePersonAlbumSet", 3, new a(this, currentTimeMillis));
        ArrayList<m99.a> k = m99.k("((num_big_faces > 0 OR has_big_face = 1) AND (group_visible = 1 OR (group_visible = 0 AND num_all_faces >= 8))) OR ((num_big_faces > 0 OR has_big_face = 1) AND (num_all_faces < 8 AND num_all_faces >= 2 AND (group_visible IS NULL OR group_visible != 1) OR group_visible = 2))", "CASE WHEN (num_big_faces > 0 OR has_big_face = 1) AND (group_visible = 1 OR (group_visible = 0 AND num_all_faces >= 8)) THEN 100 WHEN (num_big_faces > 0 OR has_big_face = 1) AND (num_all_faces < 8 AND num_all_faces >= 2 AND (group_visible IS NULL OR group_visible != 1) OR group_visible = 2) THEN 10 ELSE 0 END DESC, group_name IS NOT NULL AND group_name != '' DESC, num_all_faces DESC, group_id ASC", "4");
        Intrinsics.checkNotNullExpressionValue(k, "loadExplorePersonGroupEntries(...)");
        return k;
    }
}
