package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.aiunit.vision.b4a;
import com.oplus.aiunit.vision.d4a;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SessionProxy.kt */
@SourceDebugExtension({"SMAP\nSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$addObservableEffect$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1211:1\n1#2:1212\n*E\n"})
/* loaded from: classes10.dex */
public final class e0k extends Lambda implements Function1<b4a, Unit> {
    final /* synthetic */ AvEffect $avEffect;
    final /* synthetic */ Function1<Object, Unit> $callback;
    final /* synthetic */ a4a $clip;
    final /* synthetic */ b4a $editor;
    final /* synthetic */ String $key;
    final /* synthetic */ ArrayMap<String, Object> $params;
    final /* synthetic */ IAvSink $sink;
    final /* synthetic */ a0k this$0;

    /* compiled from: SessionProxy.kt */
    @SourceDebugExtension({"SMAP\nSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$addObservableEffect$1$1$effect$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1211:1\n215#2,2:1212\n*S KotlinDebug\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$addObservableEffect$1$1$effect$1\n*L\n371#1:1212,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<e4a, Unit> {
        final /* synthetic */ ArrayMap<String, Object> $params;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayMap<String, Object> arrayMap) {
            super(1);
            this.$params = arrayMap;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(e4a e4a) {
            invoke(e4a);
            return Unit.INSTANCE;
        }

        public final void invoke(e4a e4a) {
            Intrinsics.checkNotNullParameter(e4a, "$this$addEffect");
            for (Map.Entry<String, Object> entry : this.$params.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                Intrinsics.checkNotNull(key);
                e4a.a(value, key);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e0k(a0k a0k, IAvSink iAvSink, b4a b4a, a4a a4a, AvEffect avEffect, String str, ArrayMap<String, Object> arrayMap, Function1<Object, Unit> function1) {
        super(1);
        this.this$0 = a0k;
        this.$sink = iAvSink;
        this.$editor = b4a;
        this.$clip = a4a;
        this.$avEffect = avEffect;
        this.$key = str;
        this.$params = arrayMap;
        this.$callback = function1;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1(b4a b4a, a4a a4a, d4a d4a, Function1 function1, IAvSink iAvSink, a0k a0k, String str, Object obj) {
        zg1 X;
        ai1 ai1;
        Intrinsics.checkNotNullParameter(b4a, "$editor");
        Intrinsics.checkNotNullParameter(a4a, "$clip");
        Intrinsics.checkNotNullParameter(d4a, "$effect");
        Intrinsics.checkNotNullParameter(function1, "$callback");
        Intrinsics.checkNotNullParameter(iAvSink, "$sink");
        Intrinsics.checkNotNullParameter(a0k, "this$0");
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        b4a.a.e(b4a, a4a, d4a, true, false, 8);
        function1.invoke(obj);
        c9a c9a = a0k.b;
        if (c9a != null && (X = c9a.X()) != null && (ai1 = X.f12982a) != null) {
            ai1.d(iAvSink.c(), iAvSink);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b4a b4a) {
        invoke(b4a);
        return Unit.INSTANCE;
    }

    public final void invoke(b4a b4a) {
        zg1 X;
        ai1 ai1;
        Intrinsics.checkNotNullParameter(b4a, "$this$withRenderingOnce");
        c9a c9a = this.this$0.b;
        if (!(c9a == null || (X = c9a.X()) == null || (ai1 = X.f12982a) == null)) {
            ai1.b(this.$sink.c(), this.$sink);
        }
        d4a c = b4a.a.c(this.$editor, this.$clip, this.$avEffect, false, new a(this.$params), 12);
        ((fh1) c).e(this.$key, new d4a.a(this.$clip, c, this.$callback, this.$sink, this.this$0) { // from class: com.oplus.aiunit.vision.d0k
            public final /* synthetic */ a4a b;
            public final /* synthetic */ d4a c;
            public final /* synthetic */ Function1 d;
            public final /* synthetic */ IAvSink e;
            public final /* synthetic */ a0k f;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
            }

            @Override // com.oplus.aiunit.vision.d4a.a
            public final void a(Object obj, String str) {
                e0k.invoke$lambda$1(b4a.this, this.b, this.c, this.d, this.e, this.f, str, obj);
            }
        });
    }
}
