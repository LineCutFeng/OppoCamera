package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AllCacheAlbumSet.kt */
/* loaded from: classes8.dex */
public final class lp0 extends Lambda implements Function1<StringBuilder, Unit> {
    final /* synthetic */ int $mediaType;

    /* compiled from: AllCacheAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<StringBuilder, Unit> {
        final /* synthetic */ int $mediaType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(1);
            this.$mediaType = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StringBuilder sb) {
            invoke(sb);
            return Unit.INSTANCE;
        }

        public final void invoke(StringBuilder sb) {
            Intrinsics.checkNotNullParameter(sb, "$this$bracket");
            if ((this.$mediaType & 8192) == 8192) {
                sb.append("album.flags & 1 = 1");
            } else {
                sb.append("album.flags & 1 = 1 or album.flags & 2 = 2");
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lp0(int i) {
        super(1);
        this.$mediaType = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(StringBuilder sb) {
        invoke(sb);
        return Unit.INSTANCE;
    }

    public final void invoke(StringBuilder sb) {
        Intrinsics.checkNotNullParameter(sb, "$this$bracket");
        sb.append("total_count");
        sb.append(" > 0 ");
        sb.append(" AND ");
        sb.append("album.flags & 32 != 32 AND album.flags & 256 != 256");
        sb.append(" AND ");
        sb.append(w07.e(new a(this.$mediaType)));
    }
}
