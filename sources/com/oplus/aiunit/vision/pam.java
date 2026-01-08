package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TimeReloadTask.kt */
@SourceDebugExtension({"SMAP\nTimeReloadTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeReloadTask.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimeReloadTask$onReloading$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,218:1\n17#2,6:219\n*S KotlinDebug\n*F\n+ 1 TimeReloadTask.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimeReloadTask$onReloading$1\n*L\n118#1:219,6\n*E\n"})
/* loaded from: classes8.dex */
public final class pam extends Lambda implements Function0<Unit> {
    final /* synthetic */ g this$0;

    /* compiled from: TimeReloadTask.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $loadingTime;
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, g gVar) {
            super(0);
            this.$loadingTime = j;
            this.this$0 = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onReloading. consume:" + this.$loadingTime + ", " + this.this$0;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pam(g gVar) {
        super(0);
        this.this$0 = gVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:48:0x0138  */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke() {
        /*
        // Method dump skipped, instructions count: 345
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pam.invoke():void");
    }
}
