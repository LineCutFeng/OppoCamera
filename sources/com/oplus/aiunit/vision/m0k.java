package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SessionProxy.kt */
@SourceDebugExtension({"SMAP\nSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$modifyEffect$3$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1211:1\n215#2,2:1212\n*S KotlinDebug\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$modifyEffect$3$1\n*L\n759#1:1212,2\n*E\n"})
/* loaded from: classes10.dex */
public final class m0k extends Lambda implements Function1<e4a, Unit> {
    final /* synthetic */ yde $newRecord;
    final /* synthetic */ a0k this$0;

    /* compiled from: SessionProxy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $key;
        final /* synthetic */ Object $value;
        final /* synthetic */ a0k this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(a0k a0k, String str, Object obj) {
            super(0);
            this.this$0 = a0k;
            this.$key = str;
            this.$value = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "modifyEffect: " + a0k.a(this.this$0, this.$key, this.$value);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m0k(yde yde, a0k a0k) {
        super(1);
        this.$newRecord = yde;
        this.this$0 = a0k;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(e4a e4a) {
        invoke(e4a);
        return Unit.INSTANCE;
    }

    public final void invoke(e4a e4a) {
        Intrinsics.checkNotNullParameter(e4a, "$this$modifyEffect");
        yde yde = this.$newRecord;
        Map<String, Object> a2 = yde.a(this.this$0.p(yde.e()));
        a0k a0k = this.this$0;
        for (Map.Entry<String, Object> entry : a2.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            kg8.c("SessionProxy", 3, new a(a0k, key, value));
            e4a.a(value, key);
        }
    }
}
