package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.OriginThumbnailParseState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InputArgumentsVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.inputarguments.InputArgumentsVM$collectForThumbnailFromOriginFile$1", f = "InputArgumentsVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nInputArgumentsVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputArgumentsVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/inputarguments/InputArgumentsVM$collectForThumbnailFromOriginFile$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1530:1\n29#2:1531\n81#3:1532\n*S KotlinDebug\n*F\n+ 1 InputArgumentsVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/inputarguments/InputArgumentsVM$collectForThumbnailFromOriginFile$1\n*L\n1041#1:1531\n1041#1:1532\n*E\n"})
/* loaded from: classes10.dex */
public final class n2b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ f2b this$0;

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "collectForThumbnailFromOriginFile: create session for thumbnail decode";
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<pzj, Unit> {
        final /* synthetic */ f2b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(f2b f2b) {
            super(1);
            this.this$0 = f2b;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(pzj pzj) {
            invoke(pzj);
            return Unit.INSTANCE;
        }

        public final void invoke(pzj pzj) {
            Intrinsics.checkNotNullParameter(pzj, "$this$createSession");
            pzj.f("collect_origin_thumbnail_session");
            pzj.e();
            pzj.b((PipelineEditMode) this.this$0.f9810a.t.getValue());
            pzj.d();
            pzj.g(wp4.d.a());
        }
    }

    /* compiled from: InputArgumentsVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<b4a, Unit> {
        final /* synthetic */ IAvAsset $asset;
        final /* synthetic */ com.oplus.gallery.framework.abilities.editing.sink.b $it;
        final /* synthetic */ c9a $this_apply;
        final /* synthetic */ IAvTrack $track;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(c9a c9a, com.oplus.gallery.framework.abilities.editing.sink.b bVar, IAvTrack iAvTrack, IAvAsset iAvAsset) {
            super(1);
            this.$this_apply = c9a;
            this.$it = bVar;
            this.$track = iAvTrack;
            this.$asset = iAvAsset;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(b4a b4a) {
            invoke(b4a);
            return Unit.INSTANCE;
        }

        public final void invoke(b4a b4a) {
            Intrinsics.checkNotNullParameter(b4a, "$this$withRenderingOnce");
            this.$this_apply.X().f12982a.b(IAvSink.AvSinkType.BITMAP, this.$it);
            b4a.c(this.$track, this.$asset, fhm.d, "");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n2b(f2b f2b, Continuation<? super n2b> continuation) {
        super(2, continuation);
        this.this$0 = f2b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        n2b n2b = new n2b(this.this$0, continuation);
        n2b.L$0 = obj;
        return n2b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.aiunit.vision.c9a] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0076  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
        // Method dump skipped, instructions count: 263
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n2b.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((n2b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: InputArgumentsVM.kt */
    @SourceDebugExtension({"SMAP\nInputArgumentsVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputArgumentsVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/inputarguments/InputArgumentsVM$collectForThumbnailFromOriginFile$1$3$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1530:1\n1#2:1531\n29#3:1532\n81#4:1533\n*S KotlinDebug\n*F\n+ 1 InputArgumentsVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/inputarguments/InputArgumentsVM$collectForThumbnailFromOriginFile$1$3$1\n*L\n1069#1:1532\n1069#1:1533\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function2<Bitmap, rba, Unit> {
        final /* synthetic */ IAvAsset $asset;
        final /* synthetic */ f2b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(f2b f2b, IAvAsset iAvAsset) {
            super(2);
            this.this$0 = f2b;
            this.$asset = iAvAsset;
        }

        public final void invoke(Bitmap bitmap, rba rba) {
            zg1 X;
            ai1 ai1;
            k8i<rba> k8i;
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            if (this.this$0.P) {
                jsn jsn = (jsn) new pyn(this.this$0.d).d(this.$asset.b(), null).component1();
                k8i<jsn> k8i2 = this.this$0.z;
                if (k8i2 != null) {
                    k8i2.a(jsn);
                }
                jsn.n();
            }
            if (!(rba == null || (k8i = this.this$0.n) == null)) {
                k8i.a(rba);
            }
            k8i<Bitmap> k8i3 = this.this$0.l;
            if (k8i3 != null) {
                k8i3.a(bitmap);
            }
            k8i<OriginThumbnailParseState> k8i4 = this.this$0.C;
            if (k8i4 != null) {
                k8i4.a(OriginThumbnailParseState.HAS_PARSE);
            }
            f2b f2b = this.this$0;
            com.oplus.gallery.framework.abilities.editing.sink.b bVar = f2b.H;
            if (bVar != null) {
                c9a c9a = f2b.G;
                if (!(c9a == null || (X = c9a.X()) == null || (ai1 = X.f12982a) == null)) {
                    ai1.d(IAvSink.AvSinkType.OUTPUT, bVar);
                }
                f2b.H = null;
            }
            c9a c9a2 = this.this$0.G;
            if (c9a2 != null) {
                Integer valueOf = Integer.valueOf(c9a2.m());
                f2b f2b2 = this.this$0;
                int intValue = valueOf.intValue();
                Context applicationContext = f2b2.d.getApplicationContext();
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
                z8a z8a = (z8a) (galleryApplication != null ? galleryApplication.a(z8a.class) : null);
                if (z8a != null) {
                    z8a.r2(intValue);
                }
                f2b2.G = null;
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba) {
            invoke(bitmap, rba);
            return Unit.INSTANCE;
        }
    }
}
