package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ObservableDataOperationProcessor.kt */
/* loaded from: classes9.dex */
public class ksd extends s45 {
    public static final /* synthetic */ int l = 0;
    public final String i;
    public final Lazy j;
    public final Lazy k;

    /* compiled from: ObservableDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<v95> {
        final /* synthetic */ ksd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ksd ksd) {
            super(0);
            this.this$0 = ksd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final v95 invoke() {
            return new v95(this.this$0.e());
        }
    }

    /* compiled from: ObservableDataOperationProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<v95> {
        final /* synthetic */ ksd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ksd ksd) {
            super(0);
            this.this$0 = ksd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final v95 invoke() {
            ksd ksd = this.this$0;
            int i = ksd.l;
            return (v95) ksd.j.getValue();
        }
    }

    public ksd() {
        this("ObservableOperationProcessor");
    }

    @Override // com.oplus.aiunit.vision.s45
    public void c(Map<OperationType, List<Pair<ContentValues, ContentValues>>> map) {
        Intrinsics.checkNotNullParameter(map, "batchMap");
        ((v95) this.j.getValue()).e(map, false);
    }

    @Override // com.oplus.aiunit.vision.s45
    public String e() {
        return this.i;
    }

    public ksd(String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.i = str;
        this.j = LazyKt.lazy(new a(this));
        this.k = LazyKt.lazy(new b(this));
    }
}
