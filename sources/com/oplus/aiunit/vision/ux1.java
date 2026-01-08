package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseTimelineModel.kt */
/* loaded from: classes9.dex */
public class ux1 extends dh0 {

    /* compiled from: BaseTimelineModel.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<List<? extends gam>> {
        final /* synthetic */ TimeNodeType $type;
        final /* synthetic */ ux1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ux1 ux1, TimeNodeType timeNodeType) {
            super(0);
            this.this$0 = ux1;
            this.$type = timeNodeType;
        }

        /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.gam>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends gam> invoke() {
            shc mediaSet = this.this$0.getMediaSet();
            Intrinsics.checkNotNull(mediaSet, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.set.MediaAlbum");
            List<gam> q0 = mediaSet.q0(this.$type);
            return q0 == null ? CollectionsKt.emptyList() : q0;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ux1(fue fue, String str, boolean z) {
        super(fue, str, z);
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(fue, "path");
    }

    public final List<gam> h(TimeNodeType timeNodeType) {
        Intrinsics.checkNotNullParameter(timeNodeType, "type");
        return (List) qi8.b("timeNode[" + timeNodeType + ']', new a(this, timeNodeType));
    }
}
