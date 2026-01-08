package com.oplus.aiunit.vision;

import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.z84;
import com.oplus.gallery.cobox.workflow.ExportResultStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CollageExportViewModel.kt */
/* loaded from: classes8.dex */
public final class k94 extends Lambda implements Function1<zi7, Unit> {
    final /* synthetic */ long $currentExportSession;
    final /* synthetic */ bw7 $exportFileResponse;
    final /* synthetic */ xi7 $reply;
    final /* synthetic */ z84 this$0;

    /* compiled from: CollageExportViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ zi7 $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zi7 zi7) {
            super(0);
            this.$result = zi7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyExporting][exporting] onCompleted: " + this.$result;
        }
    }

    /* compiled from: CollageExportViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $currentExportSession;
        final /* synthetic */ long $newExportSession;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, long j2) {
            super(0);
            this.$currentExportSession = j;
            this.$newExportSession = j2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[notifyExporting] onCompleted: ");
            sb.append(this.$currentExportSession);
            sb.append(" != ");
            return tmc.a(sb, this.$newExportSession, ", this export action is cancelled, need to drop");
        }
    }

    /* compiled from: CollageExportViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6229a;

        static {
            int[] iArr = new int[ExportResultStatus.values().length];
            try {
                iArr[ExportResultStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportResultStatus.CANCEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportResultStatus.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6229a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k94(z84 z84, long j, bw7 bw7, xi7 xi7) {
        super(1);
        this.this$0 = z84;
        this.$currentExportSession = j;
        this.$exportFileResponse = bw7;
        this.$reply = xi7;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(zi7 zi7) {
        invoke(zi7);
        return Unit.INSTANCE;
    }

    public final void invoke(zi7 zi7) {
        Intrinsics.checkNotNullParameter(zi7, "result");
        kg8.c("CollageExportViewModel", 3, new a(zi7));
        long j = this.this$0.e;
        long j2 = this.$currentExportSession;
        if (j2 != j) {
            kg8.H("CollageExportViewModel", 3, new b(j2, j));
            this.this$0.c(this.$exportFileResponse);
            return;
        }
        z84 z84 = this.this$0;
        z84.b = null;
        k84 H = z84.f12881a.H();
        H.getClass();
        H.e = RangesKt.coerceAtLeast(System.currentTimeMillis() - H.d, 0L);
        int i = c.f6229a[zi7.f13011a.ordinal()];
        if (i == 1) {
            z84 z842 = this.this$0;
            xi7 xi7 = this.$reply;
            bw7 bw7 = this.$exportFileResponse;
            long j3 = this.$currentExportSession;
            z842.getClass();
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(z842.f12881a), Dispatchers.getIO(), null, new g94(z842, xi7.getOptions().c, bw7, j3, null), 2, null);
        } else if (i == 2) {
            this.this$0.c.setValue(z84.a.c.f12884a);
            this.this$0.c(this.$exportFileResponse);
        } else if (i == 3) {
            this.this$0.c(this.$exportFileResponse);
        }
    }
}
