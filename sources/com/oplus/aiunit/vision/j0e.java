package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.hvi;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveImageProcessingEngine.kt */
@SourceDebugExtension({"SMAP\nOliveImageProcessingEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveImageProcessingEngine.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/OliveImageProcessingEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
/* loaded from: classes10.dex */
public final class j0e {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f5710a;
    public final boolean b;
    public final Lazy c = LazyKt.lazy(i0e.INSTANCE);
    public final Lazy d;
    public final Lazy e;

    /* compiled from: OliveImageProcessingEngine.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ lui $request;
        final /* synthetic */ j0e this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(j0e j0e, lui lui) {
            super(1);
            this.this$0 = j0e;
            this.$request = lui;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            hvi b = this.this$0.b();
            lui lui = this.$request;
            b.getClass();
            Intrinsics.checkNotNullParameter(lui, SearchProtocol.ARG_REQUEST);
            hvi.b bVar = (hvi.b) b.b.getValue();
            synchronized (bVar.c) {
                if (bVar.b.size() >= bVar.f5242a) {
                    bVar.b.remove(0);
                }
                bVar.b.add(lui);
            }
            hvi.a aVar = b.f5241a;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    public j0e(boolean z, String str, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, RequestParamConstant.PARAM_KEY_IMAGE_URI);
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f5710a = uri;
        this.b = z;
        Lazy lazy = LazyKt.lazy(new k0e(this));
        this.d = lazy;
        Lazy lazy2 = LazyKt.lazy(new h0e(this));
        this.e = lazy2;
        b().f5241a = (xui) lazy2.getValue();
        ((SingleThreadBlockingPipeline) lazy.getValue()).f14872a = (xui) lazy2.getValue();
    }

    public final Uri a() {
        return this.f5710a;
    }

    public final hvi b() {
        return (hvi) this.c.getValue();
    }

    public final void c(lui lui) {
        Intrinsics.checkNotNullParameter(lui, SearchProtocol.ARG_REQUEST);
        a aVar = new a(this, lui);
        hvi.b bVar = (hvi.b) b().b.getValue();
        synchronized (bVar.c) {
            bVar.b.clear();
            Unit unit = Unit.INSTANCE;
        }
        aVar.invoke((a) Boolean.TRUE);
    }
}
