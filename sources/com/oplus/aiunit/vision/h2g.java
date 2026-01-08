package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class h2g extends Lambda implements Function0<Unit> {
    final /* synthetic */ long $startTime;
    final /* synthetic */ b this$0;

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[saveLnsResult] cancelContentLoadingShow costTime=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h2g(b bVar, long j) {
        super(0);
        this.this$0 = bVar;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.c("PhotoLnSViewModel", 3, new a(this.$startTime));
        Job job = this.this$0.h;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.this$0.l.postValue(Boolean.FALSE);
    }
}
