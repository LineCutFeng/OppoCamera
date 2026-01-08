package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.fme;
import com.oplus.aiunit.vision.hb5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kqa;
import com.oplus.aiunit.vision.lui;
import com.oplus.aiunit.vision.qsk;
import com.oplus.aiunit.vision.tui;
import com.oplus.aiunit.vision.z53;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: SingleThreadBlockingPipeline.kt */
/* loaded from: classes10.dex */
public final class k extends Lambda implements Function0<Unit> {
    final /* synthetic */ lui $request;
    final /* synthetic */ Ref.ObjectRef<Integer> $resultCode;
    final /* synthetic */ SingleThreadBlockingPipeline this$0;

    /* compiled from: SingleThreadBlockingPipeline.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<SingleThreadBlockingPipeline.a, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final void invoke(SingleThreadBlockingPipeline.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleThreadBlockingPipeline.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SingleThreadBlockingPipeline.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<SingleThreadBlockingPipeline.a, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final void invoke(SingleThreadBlockingPipeline.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleThreadBlockingPipeline.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SingleThreadBlockingPipeline.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("[runWorkThread] err = "));
        }
    }

    /* compiled from: SingleThreadBlockingPipeline.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ SingleThreadBlockingPipeline.a $pipelineData;
        final /* synthetic */ SingleThreadBlockingPipeline this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SingleThreadBlockingPipeline.a aVar, SingleThreadBlockingPipeline singleThreadBlockingPipeline) {
            super(0);
            this.$pipelineData = aVar;
            this.this$0 = singleThreadBlockingPipeline;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[runWorkThread]  pipelineWorkChain processing success percentage = ");
            sb.append(this.$pipelineData.d);
            sb.append(" / ");
            return z53.b(this.this$0.g, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k(SingleThreadBlockingPipeline singleThreadBlockingPipeline, lui lui, Ref.ObjectRef<Integer> objectRef) {
        super(0);
        this.this$0 = singleThreadBlockingPipeline;
        this.$request = lui;
        this.$resultCode = objectRef;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Object obj;
        SingleThreadBlockingPipeline.a aVar = new SingleThreadBlockingPipeline.a(0);
        SingleThreadBlockingPipeline singleThreadBlockingPipeline = this.this$0;
        lui lui = this.$request;
        try {
            Result.Companion companion = Result.Companion;
            ArrayList arrayList = singleThreadBlockingPipeline.g;
            a aVar2 = a.INSTANCE;
            b bVar = b.INSTANCE;
            Intrinsics.checkNotNullParameter(lui, SearchProtocol.ARG_REQUEST);
            Intrinsics.checkNotNullParameter(arrayList, "workers");
            Intrinsics.checkNotNullParameter(aVar2, "onSuccessCallback");
            Intrinsics.checkNotNullParameter(bVar, "onFailCallback");
            Intrinsics.checkNotNullParameter(aVar, "param");
            Intrinsics.checkNotNullParameter(aVar, "param");
            if (arrayList.size() <= 0) {
                Intrinsics.checkNotNullParameter(aVar, "param");
                aVar2.invoke((a) aVar);
            } else {
                ((kqa) arrayList.get(0)).b(lui, new c(lui, arrayList, 1, aVar2, bVar, aVar));
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Ref.ObjectRef<Integer> objectRef = this.$resultCode;
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        Bitmap bitmap = null;
        if (r0 != null) {
            kg8.s("ProcessorPipeline", 3, null, new c(r0), 4);
            objectRef.element = 5;
        }
        kg8.c("ProcessorPipeline", 3, new d(aVar, this.this$0));
        lui lui2 = this.$request;
        lui.a aVar3 = lui2.e;
        if (aVar3 != null) {
            Integer num = this.$resultCode.element;
            Object obj2 = lui2.c;
            Intrinsics.checkNotNullParameter(obj2, "srcData");
            Intrinsics.checkNotNullParameter(aVar, "data");
            Bitmap bitmap2 = aVar.f14873a;
            if (bitmap2 == null) {
                tui tui = obj2 instanceof tui ? (tui) obj2 : null;
                kg8.s("SingleThreadBlockingPipelineOutputDataConverter", 3, null, qsk.INSTANCE, 4);
                if (tui != null) {
                    bitmap = tui.e;
                }
            } else {
                bitmap = bitmap2;
            }
            aVar3.a(lui2.f6928a, new fme(bitmap, aVar.b, aVar.c, num));
        }
    }
}
