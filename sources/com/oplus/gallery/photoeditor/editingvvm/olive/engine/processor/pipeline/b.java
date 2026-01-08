package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.os.Bundle;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lui;
import com.oplus.aiunit.vision.ry1;
import com.oplus.aiunit.vision.xt9;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.c;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Worker.kt */
/* loaded from: classes10.dex */
public final class b extends ry1<com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.c> {
    public final Lazy b = LazyKt.lazy(d.INSTANCE);
    public final boolean c = true;

    /* compiled from: Worker.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[process] processorState is not INITED";
        }
    }

    /* compiled from: Worker.kt */
    @SourceDebugExtension({"SMAP\nWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Worker.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/pipeline/HdrVideoFrameTransformWorker$process$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,275:1\n1#2:276\n*E\n"})
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.b$b  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0945b extends Lambda implements Function3<Long, Bitmap, Bundle, Unit> {
        final /* synthetic */ c $workChain;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0945b(c cVar) {
            super(3);
            this.$workChain = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Long l, Bitmap bitmap, Bundle bundle) {
            invoke(l.longValue(), bitmap, bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(long j, Bitmap bitmap, Bundle bundle) {
            Gainmap gainmap;
            Gainmap gainmap2;
            this.$workChain.a().b(bitmap);
            UHdrMetadataPack uHdrMetadataPack = null;
            this.$workChain.a().c((bitmap == null || (gainmap2 = bitmap.getGainmap()) == null) ? null : gainmap2.getGainmapContents());
            SingleThreadBlockingPipeline.a a2 = this.$workChain.a();
            if (!(bitmap == null || (gainmap = bitmap.getGainmap()) == null)) {
                uHdrMetadataPack = new UHdrMetadataPack(com.oplus.gallery.addon.graphics.a.e(gainmap));
            }
            a2.e(uHdrMetadataPack);
            SingleThreadBlockingPipeline.a a3 = this.$workChain.a();
            a3.d(a3.a() + 1);
        }
    }

    /* compiled from: Worker.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[process] inputParams is null";
        }
    }

    /* compiled from: Worker.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.c> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.c invoke() {
            return new com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.c();
        }
    }

    @Override // com.oplus.aiunit.vision.kqa
    public final boolean a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.kqa
    @TargetApi(34)
    public final void b(lui lui, c cVar) {
        c.a aVar;
        Intrinsics.checkNotNullParameter(lui, SearchProtocol.ARG_REQUEST);
        Intrinsics.checkNotNullParameter(cVar, "workChain");
        d();
        if (this.f9688a != IProcessor.ProcessorState.INITED) {
            kg8.c("HdrVideoFrameTransformWorker", 3, a.INSTANCE);
            cVar.b(cVar.f);
            return;
        }
        IProcessor.a convert = new xt9(cVar.f.f14873a).convert(lui.c);
        if (convert instanceof c.a) {
            aVar = (c.a) convert;
        } else {
            aVar = null;
        }
        if (aVar == null) {
            kg8.c("HdrVideoFrameTransformWorker", 3, c.INSTANCE);
            cVar.b(cVar.f);
            return;
        }
        ((com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.c) this.b.getValue()).z6(aVar, new C0945b(cVar));
        cVar.b(cVar.f);
    }

    /* Return type fixed from 'com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor' to match base method */
    @Override // com.oplus.aiunit.vision.ry1
    public final com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.c c() {
        return (com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.c) this.b.getValue();
    }
}
