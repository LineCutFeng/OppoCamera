package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaTrashedAbnormalDataProcessor.kt */
/* loaded from: classes10.dex */
public final class qoc extends Lambda implements Function1<Pair<? extends Long, ? extends String>, Boolean> {
    final /* synthetic */ List<Long> $trashedMediaIdListFromMediaStore;
    final /* synthetic */ roc this$0;

    /* compiled from: MediaTrashedAbnormalDataProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Pair<Long, String> $mediaIdAndData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Pair<Long, String> pair) {
            super(0);
            this.$mediaIdAndData = pair;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[filterOutValidRecycleRecord] check if need filter out for: " + this.$mediaIdAndData.getFirst().longValue() + ", error: ";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qoc(roc roc, List<Long> list) {
        super(1);
        this.this$0 = roc;
        this.$trashedMediaIdListFromMediaStore = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends Long, ? extends String> pair) {
        return invoke((Pair<Long, String>) pair);
    }

    public final Boolean invoke(Pair<Long, String> pair) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(pair, "mediaIdAndData");
        List<Long> list = this.$trashedMediaIdListFromMediaStore;
        try {
            Result.Companion companion = Result.Companion;
            if (list.contains(pair.getFirst())) {
                z = true;
            } else {
                z = new tt7(pair.getSecond()).e();
            }
            obj = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.q("MediaTrashedAbnormalDataProcessor", r0, new a(pair));
        }
        obj = Boolean.FALSE;
        if (Result.m105isFailureimpl(obj)) {
        }
        return (Boolean) obj;
    }
}
