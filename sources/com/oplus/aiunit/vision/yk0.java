package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class yk0 extends Lambda implements Function1<Long, Unit> {
    final /* synthetic */ Ref.LongRef $maxModifiedTime;
    final /* synthetic */ Ref.LongRef $maxQueryTime;

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $currentMaxModifiedTime;
        final /* synthetic */ Ref.LongRef $maxModifiedTime;
        final /* synthetic */ Ref.LongRef $maxQueryTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.LongRef longRef, long j, Ref.LongRef longRef2) {
            super(0);
            this.$maxModifiedTime = longRef;
            this.$currentMaxModifiedTime = j;
            this.$maxQueryTime = longRef2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("migrateAlbumSetSync:max=");
            sb.append(this.$maxModifiedTime.element);
            sb.append("->min(");
            sb.append(this.$currentMaxModifiedTime);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            return mu7.a(sb, this.$maxQueryTime.element, ')');
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yk0(Ref.LongRef longRef, Ref.LongRef longRef2) {
        super(1);
        this.$maxQueryTime = longRef;
        this.$maxModifiedTime = longRef2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        this.$maxQueryTime.element = System.currentTimeMillis();
        kg8.c("AlbumSetSyncManager", 3, new a(this.$maxModifiedTime, j, this.$maxQueryTime));
        this.$maxModifiedTime.element = Math.min(this.$maxQueryTime.element, j);
    }
}
