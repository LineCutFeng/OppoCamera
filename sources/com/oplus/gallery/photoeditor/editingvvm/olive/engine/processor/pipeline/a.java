package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.ca7;
import com.oplus.aiunit.vision.gca;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lui;
import com.oplus.aiunit.vision.ry1;
import com.oplus.aiunit.vision.v5n;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: Worker.kt */
/* loaded from: classes10.dex */
public final class a extends ry1<com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.a> {
    public final boolean b;
    public final Lazy c = LazyKt.lazy(new b(this));
    public final Lazy d;

    /* compiled from: Worker.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public /* synthetic */ class C0943a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14874a;

        static {
            int[] iArr = new int[IProcessor.ProcessorType.values().length];
            try {
                iArr[IProcessor.ProcessorType.UP_SCALE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f14874a = iArr;
        }
    }

    /* compiled from: Worker.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ a this$0;

        /* compiled from: Worker.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public /* synthetic */ class C0944a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14875a;

            static {
                int[] iArr = new int[IProcessor.ProcessorType.values().length];
                try {
                    iArr[IProcessor.ProcessorType.UP_SCALE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f14875a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = true;
            if (C0944a.f14875a[((com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.a) this.this$0.d.getValue()).getType().ordinal()] == 1) {
                z = false;
            }
            return Boolean.valueOf(z);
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
            return "[process] processorState is not INITED";
        }
    }

    /* compiled from: Worker.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function3<Long, Bitmap, Bundle, Unit> {
        final /* synthetic */ c $workChain;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(c cVar) {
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
            SingleThreadBlockingPipeline.a aVar = this.$workChain.f;
            aVar.f14873a = bitmap;
            aVar.d++;
        }
    }

    /* compiled from: Worker.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[process] inputParams is null";
        }
    }

    /* compiled from: Worker.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.a> {
        final /* synthetic */ Uri $imageUri;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Uri uri, a aVar) {
            super(0);
            this.$imageUri = uri;
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.a invoke() {
            return new com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.a(this.$imageUri, this.this$0.b);
        }
    }

    public a(Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(uri, RequestParamConstant.PARAM_KEY_IMAGE_URI);
        this.b = z;
        this.d = LazyKt.lazy(new f(uri, this));
    }

    @Override // com.oplus.aiunit.vision.kqa
    public final boolean a() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.kqa
    public final void b(lui lui, c cVar) {
        gca gca;
        Intrinsics.checkNotNullParameter(lui, SearchProtocol.ARG_REQUEST);
        Intrinsics.checkNotNullParameter(cVar, "workChain");
        d();
        if (this.f9688a != IProcessor.ProcessorState.INITED) {
            kg8.c("BitmapQualityWorker", 3, c.INSTANCE);
            cVar.b(cVar.f);
            return;
        }
        if (C0943a.f14874a[((com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.a) this.d.getValue()).getType().ordinal()] == 1) {
            gca = new v5n();
        } else {
            gca = new ca7();
        }
        IProcessor.a convert = gca.convert(lui.c);
        if (convert == null) {
            kg8.c("BitmapQualityWorker", 3, e.INSTANCE);
            cVar.b(cVar.f);
            return;
        }
        ((com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.a) this.d.getValue()).z6(convert, new d(cVar));
        cVar.b(cVar.f);
    }

    /* Return type fixed from 'com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor' to match base method */
    @Override // com.oplus.aiunit.vision.ry1
    public final com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.a c() {
        return (com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.a) this.d.getValue();
    }
}
