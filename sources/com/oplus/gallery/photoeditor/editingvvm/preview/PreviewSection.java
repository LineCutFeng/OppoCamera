package com.oplus.gallery.photoeditor.editingvvm.preview;

import android.app.Application;
import android.graphics.ColorSpace;
import android.graphics.PointF;
import android.graphics.RectF;
import android.opengl.EGLContext;
import android.util.ArrayMap;
import android.util.SizeF;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.graphics.opengl.GLFrameBufferRenderer;
import androidx.graphics.opengl.GLRenderer;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.ax0;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cik;
import com.oplus.aiunit.vision.czl;
import com.oplus.aiunit.vision.d0f;
import com.oplus.aiunit.vision.dma;
import com.oplus.aiunit.vision.dni;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.dy8;
import com.oplus.aiunit.vision.e9a;
import com.oplus.aiunit.vision.eni;
import com.oplus.aiunit.vision.ey8;
import com.oplus.aiunit.vision.fni;
import com.oplus.aiunit.vision.gs4;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hm5;
import com.oplus.aiunit.vision.hok;
import com.oplus.aiunit.vision.hq0;
import com.oplus.aiunit.vision.ioa;
import com.oplus.aiunit.vision.is4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.muh;
import com.oplus.aiunit.vision.mx0;
import com.oplus.aiunit.vision.nuh;
import com.oplus.aiunit.vision.oc3;
import com.oplus.aiunit.vision.ouh;
import com.oplus.aiunit.vision.ox0;
import com.oplus.aiunit.vision.oya;
import com.oplus.aiunit.vision.pj2;
import com.oplus.aiunit.vision.pkd;
import com.oplus.aiunit.vision.pth;
import com.oplus.aiunit.vision.puh;
import com.oplus.aiunit.vision.px0;
import com.oplus.aiunit.vision.qpm;
import com.oplus.aiunit.vision.quh;
import com.oplus.aiunit.vision.rba;
import com.oplus.aiunit.vision.ruh;
import com.oplus.aiunit.vision.seb;
import com.oplus.aiunit.vision.suh;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tja;
import com.oplus.aiunit.vision.tt0;
import com.oplus.aiunit.vision.tuh;
import com.oplus.aiunit.vision.u96;
import com.oplus.aiunit.vision.uuh;
import com.oplus.aiunit.vision.v96;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.vpm;
import com.oplus.aiunit.vision.w96;
import com.oplus.aiunit.vision.wi8;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.x96;
import com.oplus.aiunit.vision.xs9;
import com.oplus.aiunit.vision.yk4;
import com.oplus.aiunit.vision.zw0;
import com.oplus.aiunit.vision.zx0;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import com.oplus.gallery.foundation.codec.extend.HdrTransformDataStruct;
import com.oplus.gallery.foundation.opengl.transform.AABBBox;
import com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.TiltTransform;
import com.oplus.gallery.foundation.opengl2.spec.EditingEglSpec;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.preview.a;
import com.oplus.gallery.photoeditor.editingvvm.preview.b;
import com.oplus.gallery.photoeditor.editingvvm.preview.c;
import com.oplus.gallery.photoeditor.editingvvm.preview.d;
import com.oplus.gallery.photoeditor.editingvvm.preview.e;
import com.oplus.gallery.photoeditor.editingvvm.preview.h;
import com.oplus.gallery.photoeditor.renderer.RendererAdapter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PreviewSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/preview/PreviewSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPreviewSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/preview/PreviewSection\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/GlProgramKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 6 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,927:1\n337#2:928\n337#2:930\n1#3:929\n520#4:931\n29#5:932\n81#6:933\n*S KotlinDebug\n*F\n+ 1 PreviewSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/preview/PreviewSection\n*L\n247#1:928\n253#1:930\n886#1:931\n890#1:932\n890#1:933\n*E\n"})
/* loaded from: classes10.dex */
public final class PreviewSection extends BaseEditingSection {
    public static final doj e0 = new doj(PreviewSection.class);
    public View q;
    public EditingSurfaceView r;
    public mx0 s;
    public dy8 t;
    public final muh u = new muh(this);
    public final r v = new r(this);
    public final t w = new t(this);
    public final nuh x = new nuh(this);
    public final ouh y = new ouh(this);
    public final Lazy z = LazyKt.lazy(m.INSTANCE);
    public final Lazy A = LazyKt.lazy(new i(this));
    public final puh B = new puh(this);
    public final quh C = new quh(this);
    public final g D = new g(this);
    public final u E = new u(this);
    public final p F = new p(this);
    public final b G = new b(this);
    public final s H = new s(this);
    public final x O = new x(this);
    public final c P = new c(this);
    public final n Q = new n(this);
    public final k R = new k(this);
    public final l S = new l(this);
    public final j T = new j(this);
    public final f U = new f(this);
    public final q V = new q(this);
    public final w W = new w(this);
    public final y X = new y(this);
    public final v Y = new v(this);
    public final h Z = new h(this);
    public final d a0 = new d(this);
    public final ruh b0 = new ruh(this);
    public final suh c0 = new suh(this);
    public final PreviewSection$onEGLContextCallback$1 d0 = new PreviewSection$onEGLContextCallback$1(this);

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class a implements EditingEglSpec.b {

        /* renamed from: a  reason: collision with root package name */
        public final dma f14974a;

        public a(cik cik) {
            Intrinsics.checkNotNullParameter(cik, "sharedEglContextCreator");
            this.f14974a = cik;
        }

        @Override // com.oplus.gallery.foundation.opengl2.spec.EditingEglSpec.b
        public final EGLContext a() {
            return this.f14974a.a();
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<c, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(c cVar) {
            invoke(cVar);
            return Unit.INSTANCE;
        }

        public final void invoke(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "command");
            mx0 mx0 = this.this$0.s;
            if (mx0 == null) {
                return;
            }
            if (Intrinsics.areEqual(cVar, c.n.f14997a)) {
                mx0.z();
            } else if (Intrinsics.areEqual(cVar, c.e.f14988a)) {
                mx0.e();
            } else if (Intrinsics.areEqual(cVar, c.h.f14991a)) {
                mx0.v();
            } else if (Intrinsics.areEqual(cVar, c.f.f14989a)) {
                mx0.h();
            } else if (Intrinsics.areEqual(cVar, c.a.f14984a)) {
                mx0.b();
            } else if (Intrinsics.areEqual(cVar, c.d.f14987a)) {
                mx0.d();
            } else if (cVar instanceof c.b) {
                c.b bVar = (c.b) cVar;
                mx0.m(bVar.f14985a, bVar.b, bVar.c);
            } else {
                boolean z = cVar instanceof c.C0956c;
                ax0 ax0 = mx0.g;
                if (z) {
                    c.C0956c cVar2 = (c.C0956c) cVar;
                    float f = cVar2.f14986a;
                    ax0.getClass();
                    ax0.b(zw0.c.h);
                    mx0.n(f, cVar2.b);
                } else if (cVar instanceof c.j) {
                    mx0.x(((c.j) cVar).f14993a);
                } else if (cVar instanceof c.m) {
                    mx0.t(((c.m) cVar).f14996a);
                } else if (cVar instanceof c.g) {
                    c.g gVar = (c.g) cVar;
                    mx0.j(gVar.f14990a, gVar.b);
                } else if (cVar instanceof c.i) {
                    c.i iVar = (c.i) cVar;
                    float f2 = iVar.f14992a;
                    float f3 = iVar.b;
                    float f4 = iVar.c;
                    ax0.getClass();
                    ax0.b(zw0.d.h);
                    is4 is4 = mx0.b;
                    float scale = f4 / is4.g.getScale();
                    kg8.c("AnimationControl", 3, new px0(f2, f3, f4, mx0, scale));
                    if (!(scale == 0.0f)) {
                        oc3 oc3 = mx0.f7361a;
                        mx0.k(scale, oc3.C.centerX(), oc3.C.centerY());
                    }
                    if (!ax0.h) {
                        vpm vpm = is4.f5173a;
                        TiltTransform tiltTransform = new TiltTransform(f2, f3, (float) vpm.getContentSize().getWidth(), (float) vpm.getContentSize().getHeight(), false, 16, null);
                        CompoundMatrixProxy compoundMatrixProxy = is4.b;
                        compoundMatrixProxy.reset();
                        compoundMatrixProxy.setTiltTransform(tiltTransform);
                        is4.d.applyTiltTransform(compoundMatrixProxy);
                        is4.j();
                    }
                    mx0.v();
                } else if (cVar instanceof c.k) {
                    mx0.y(((c.k) cVar).f14994a);
                } else if (cVar instanceof c.l) {
                    mx0.s(((c.l) cVar).f14995a);
                }
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<ioa, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ioa ioa) {
            invoke(ioa);
            return Unit.INSTANCE;
        }

        public final void invoke(ioa ioa) {
            ioa ioa2;
            if (ioa == null) {
                PreviewSection previewSection = this.this$0;
                doj doj = PreviewSection.e0;
                ioa2 = (ioa) han.b(previewSection.j, "PreviewVM/CurrentTexture");
            } else {
                ioa2 = ioa;
            }
            if (ioa2 != null) {
                PreviewSection previewSection2 = this.this$0;
                int width = ioa2.getWidth();
                int height = ioa2.getHeight();
                doj doj2 = PreviewSection.e0;
                previewSection2.y0(width, height, false);
            }
            EditingSurfaceView editingSurfaceView = this.this$0.r;
            if (editingSurfaceView != null) {
                seb.a aVar = seb.d;
                ArrayMap<String, pkd> arrayMap = pkd.c;
                editingSurfaceView.c(aVar.a(pkd.d, "compareImageTexture"), ioa);
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class d implements gs4 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PreviewSection f14975a;

        public d(PreviewSection previewSection) {
            this.f14975a = previewSection;
        }

        @Override // com.oplus.aiunit.vision.gs4
        public final void a() {
            mx0 mx0;
            doj doj = PreviewSection.e0;
            PreviewSection previewSection = this.f14975a;
            han.e(previewSection.j, "PreviewVM/PreviewAnimationState", d.b.f14999a);
            PreviewContentClipMode previewContentClipMode = (PreviewContentClipMode) han.b(previewSection.j, "PreviewVM/ContentClipMode");
            if (previewContentClipMode == null) {
                previewContentClipMode = PreviewContentClipMode.NONE;
            }
            if (previewContentClipMode == PreviewContentClipMode.ONCE_ANIMATION && (mx0 = previewSection.s) != null) {
                kg8.b("AnimationControl", 5, "[clipCurrentRegion]");
                mx0.i();
                Matrix matrix = mx0.s;
                eni eni = mx0.e;
                eni.r(matrix);
                eni.d();
            }
        }

        @Override // com.oplus.aiunit.vision.gs4
        public final void b() {
            doj doj = PreviewSection.e0;
            PreviewSection previewSection = this.f14975a;
            han.e(previewSection.j, "PreviewVM/PreviewAnimationState", d.a.f14998a);
            vpa vpa = previewSection.j;
            PreviewContentClipMode previewContentClipMode = (PreviewContentClipMode) han.b(vpa, "PreviewVM/ContentClipMode");
            if (previewContentClipMode == null) {
                previewContentClipMode = PreviewContentClipMode.NONE;
            }
            if (previewContentClipMode == PreviewContentClipMode.ONCE_ANIMATION) {
                han.e(vpa, "PreviewVM/ContentClipMode", PreviewContentClipMode.NONE);
                mx0 mx0 = previewSection.s;
                if (mx0 != null) {
                    mx0.i();
                }
                EditingSurfaceView editingSurfaceView = previewSection.r;
                if (editingSurfaceView != null) {
                    editingSurfaceView.c(seb.d.a(pkd.d, "regionClipPoint"), null);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.gs4
        public final void c(Matrix matrix) {
            Intrinsics.checkNotNullParameter(matrix, "matrix");
            doj doj = PreviewSection.e0;
            han.e(this.f14975a.j, "PreviewVM/PreviewAnimationState", d.c.f15000a);
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<Map<seb, Object>, Unit> {
        final /* synthetic */ Matrix $it;
        final /* synthetic */ mth $this_apply;
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Matrix matrix, mth mth, PreviewSection previewSection) {
            super(1);
            this.$it = matrix;
            this.$this_apply = mth;
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<seb, Object> map) {
            invoke(map);
            return Unit.INSTANCE;
        }

        public final void invoke(Map<seb, Object> map) {
            Intrinsics.checkNotNullParameter(map, "$this$setDatasAndRender");
            seb.a aVar = seb.d;
            pkd pkd = pkd.d;
            map.put(aVar.a(pkd, "contentMatrix"), this.$it.getMatrix());
            map.put(aVar.a(pkd, "fullVisibleRect"), this.$this_apply.j);
            seb a2 = aVar.a(pkd, "contentSize");
            mx0 mx0 = this.this$0.s;
            Float f = null;
            map.put(a2, mx0 != null ? mx0.w : null);
            map.put(aVar.a(pkd, "displayRect"), this.$this_apply.i);
            seb a3 = aVar.a(pkd, "matrixMaxZ");
            mx0 mx02 = this.this$0.s;
            if (mx02 != null) {
                is4 is4 = mx02.b;
                float f2 = 1.0f;
                if (!is4.f.equalsAxisAngleTransform(is4.g)) {
                    vpm vpm = is4.f5173a;
                    float width = (float) vpm.getContentSize().getWidth();
                    float height = (float) vpm.getContentSize().getHeight();
                    f2 = Math.max(1.0f, ((float) Math.sqrt((double) ((height * height) + (width * width)))) + ((float) 1));
                }
                f = Float.valueOf(f2);
            }
            map.put(a3, f);
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<rba, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* compiled from: PreviewSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ rba $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(rba rba) {
                super(0);
                this.$it = rba;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "pipelineHdrObserver: " + this.$it;
            }
        }

        /* compiled from: PreviewSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<Map<seb, Object>, Unit> {
            final /* synthetic */ rba $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(rba rba) {
                super(1);
                this.$it = rba;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<seb, Object> map) {
                invoke(map);
                return Unit.INSTANCE;
            }

            public final void invoke(Map<seb, Object> map) {
                wi8 wi8;
                Intrinsics.checkNotNullParameter(map, "$this$setDatasAndRender");
                seb.a aVar = seb.d;
                pkd pkd = pkd.d;
                map.put(aVar.a(pkd, "hdrDrawable"), this.$it);
                seb a2 = aVar.a(pkd, "imageGainmapTexture");
                rba rba = this.$it;
                if (rba != null) {
                    Intrinsics.checkNotNullParameter(rba, "<this>");
                    wi8 = new wi8(rba.f(), rba.getMetadata(), false);
                } else {
                    wi8 = null;
                }
                map.put(a2, wi8);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(rba rba) {
            invoke(rba);
            return Unit.INSTANCE;
        }

        public final void invoke(rba rba) {
            kg8.c("PreviewSection", 3, new a(rba));
            EditingSurfaceView editingSurfaceView = this.this$0.r;
            if (editingSurfaceView != null) {
                editingSurfaceView.setDatasAndRender(new b(rba));
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<pth, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(pth pth) {
            invoke(pth);
            return Unit.INSTANCE;
        }

        public final void invoke(pth pth) {
            mx0 mx0;
            Intrinsics.checkNotNullParameter(pth, "it");
            if (pth instanceof pth.a) {
                mx0 mx02 = this.this$0.s;
                if (mx02 != null) {
                    qpm qpm = pth.f8686a;
                    Intrinsics.checkNotNullParameter(qpm, "listener");
                    zx0.a(mx02.l, qpm);
                }
            } else if ((pth instanceof pth.b) && (mx0 = this.this$0.s) != null) {
                qpm qpm2 = pth.f8686a;
                Intrinsics.checkNotNullParameter(qpm2, "listener");
                zx0.c(mx0.l, qpm2);
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class h implements ey8 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PreviewSection f14976a;

        public h(PreviewSection previewSection) {
            this.f14976a = previewSection;
        }

        @Override // com.oplus.aiunit.vision.ey8
        public final void a(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            PreviewSection previewSection = this.f14976a;
            mx0 mx0 = previewSection.s;
            if (mx0 != null) {
                mx0.v();
            }
            vpa vpa = previewSection.j;
            han.e(vpa, "PreviewVM/PreviewGesture", PreviewGesture.OnUpOrCancel);
            if (motionEvent.getAction() == 3) {
                han.e(vpa, "PreviewVM/PreviewGesture", PreviewGesture.OnCancel);
            }
            han.e(vpa, "PreviewVM/OnUpState", new PointF(motionEvent.getX(), motionEvent.getY()));
        }

        @Override // com.oplus.aiunit.vision.ey8
        public final boolean b(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            doj doj = PreviewSection.e0;
            han.e(this.f14976a.j, "PreviewVM/OnMoveState", new PointF(motionEvent.getX(), motionEvent.getY()));
            return true;
        }

        @Override // com.oplus.aiunit.vision.ey8
        public final void c(float f, float f2) {
            PreviewSection previewSection = this.f14976a;
            mx0 mx0 = previewSection.s;
            if (mx0 != null) {
                ax0 ax0 = mx0.g;
                ax0.getClass();
                ax0.b(zw0.c.h);
                mx0.n(f, f2);
            }
            mx0 mx02 = previewSection.s;
            if (mx02 != null) {
                mx02.e();
            }
            han.e(previewSection.j, "PreviewVM/PreviewGesture", PreviewGesture.OnScroll);
        }

        @Override // com.oplus.aiunit.vision.ey8
        public final boolean d(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            doj doj = PreviewSection.e0;
            han.e(this.f14976a.j, "PreviewVM/LongPressState", new b.a(new PointF(motionEvent.getX(), motionEvent.getY())));
            return true;
        }

        @Override // com.oplus.aiunit.vision.ey8
        public final void e() {
            doj doj = PreviewSection.e0;
            han.e(this.f14976a.j, "PreviewVM/LongPressState", b.C0955b.f14983a);
        }

        @Override // com.oplus.aiunit.vision.ey8
        public final boolean f() {
            doj doj = PreviewSection.e0;
            han.e(this.f14976a.j, "PreviewVM/PreviewGesture", PreviewGesture.ScaleRotateEnd);
            return true;
        }

        @Override // com.oplus.aiunit.vision.ey8
        public final boolean g() {
            doj doj = PreviewSection.e0;
            han.e(this.f14976a.j, "PreviewVM/PreviewGesture", PreviewGesture.ScaleRotateStart);
            return true;
        }

        @Override // com.oplus.aiunit.vision.ey8
        public final void h(float f, float f2, float f3) {
            PreviewSection previewSection = this.f14976a;
            mx0 mx0 = previewSection.s;
            if (mx0 != null) {
                mx0.m(f3, f, f2);
            }
            mx0 mx02 = previewSection.s;
            if (mx02 != null) {
                mx02.e();
            }
            han.e(previewSection.j, "PreviewVM/PreviewGesture", PreviewGesture.ScaleRotate);
        }

        @Override // com.oplus.aiunit.vision.ey8
        public final void onDoubleTap() {
            PreviewSection previewSection = this.f14976a;
            mx0 mx0 = previewSection.s;
            if (mx0 != null) {
                mx0.h();
            }
            han.e(previewSection.j, "PreviewVM/onDoubleTap", a.C0954a.f14981a);
        }

        @Override // com.oplus.aiunit.vision.ey8
        public final boolean onDown(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            doj doj = PreviewSection.e0;
            han.e(this.f14976a.j, "PreviewVM/OnDownState", new PointF(motionEvent.getX(), motionEvent.getY()));
            return true;
        }

        @Override // com.oplus.aiunit.vision.ey8
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            doj doj = PreviewSection.e0;
            han.e(this.f14976a.j, "PreviewVM/SingleTapState", new h.a(new PointF(motionEvent.getX(), motionEvent.getY())));
            return true;
        }

        @Override // com.oplus.aiunit.vision.ey8
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            doj doj = PreviewSection.e0;
            han.e(this.f14976a.j, "PreviewVM/SingleTapState", new h.b(new PointF(motionEvent.getX(), motionEvent.getY())));
            return true;
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<xs9> {
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(PreviewSection previewSection) {
            super(0);
            this.this$0 = previewSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final xs9 invoke() {
            PreviewSection previewSection = this.this$0;
            doj doj = PreviewSection.e0;
            return new xs9(((Boolean) this.this$0.z.getValue()).booleanValue(), previewSection.f.getDisplay());
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            EditingSurfaceView editingSurfaceView = this.this$0.r;
            if (editingSurfaceView != null) {
                editingSurfaceView.b();
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            dy8 dy8 = this.this$0.t;
            if (dy8 != null) {
                dy8.h = z;
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            dy8 dy8 = this.this$0.t;
            if (dy8 != null) {
                dy8.f = z;
            }
            if (dy8 != null) {
                dy8.e = z;
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<Boolean> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_edr_listener", false, 6));
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            dy8 dy8 = this.this$0.t;
            if (dy8 != null) {
                dy8.d = z;
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection$onCreate$3", f = "PreviewSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPreviewSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/preview/PreviewSection$onCreate$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,927:1\n1#2:928\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(PreviewSection previewSection, Continuation<? super o> continuation) {
            super(2, continuation);
            this.this$0 = previewSection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte[] bArr;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object t = this.this$0.c.X().b.t(MetadataType.EXTENDED, "hdr.transform.data");
                HdrTransformDataStruct hdrTransformDataStruct = null;
                if (t instanceof byte[]) {
                    bArr = (byte[]) t;
                } else {
                    bArr = null;
                }
                if (bArr != null) {
                    hdrTransformDataStruct = new HdrTransformDataStruct(bArr);
                }
                HdrTransformData copy$default = HdrTransformData.copy$default(com.oplus.gallery.foundation.codec.extend.a.a(hdrTransformDataStruct), 0.0f, 0, 0, 0, 0.0f, 0, 0.0f, false, null, null, false, 0, 0.0f, false, null, false, null, 98301, null);
                EditingSurfaceView editingSurfaceView = this.this$0.r;
                if (editingSurfaceView != null) {
                    editingSurfaceView.c(seb.d.a(pkd.d, "hdrTransformData"), copy$default);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function1<ioa, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* compiled from: PreviewSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<Map<seb, Object>, Unit> {
            final /* synthetic */ ioa $it;
            final /* synthetic */ PreviewSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ioa ioa, PreviewSection previewSection) {
                super(1);
                this.$it = ioa;
                this.this$0 = previewSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<seb, Object> map) {
                invoke(map);
                return Unit.INSTANCE;
            }

            public final void invoke(Map<seb, Object> map) {
                Intrinsics.checkNotNullParameter(map, "$this$setDatasAndRender");
                seb.a aVar = seb.d;
                ArrayMap<String, pkd> arrayMap = pkd.c;
                pkd pkd = pkd.d;
                seb a2 = aVar.a(pkd, "overlapTexture");
                ioa ioa = this.$it;
                RectF rectF = null;
                map.put(a2, ioa != null ? ioa.O() : null);
                map.put(aVar.a(pkd, "overlapTextureAlpha"), Float.valueOf(1.0f));
                seb a3 = aVar.a(pkd, "overlapPosition");
                PreviewSection previewSection = this.this$0;
                doj doj = PreviewSection.e0;
                ioa ioa2 = (ioa) han.b(previewSection.j, "PreviewVM/CurrentTexture");
                if (ioa2 != null) {
                    rectF = new RectF(0.0f, 0.0f, (float) ioa2.getWidth(), (float) ioa2.getHeight());
                }
                map.put(a3, rectF);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ioa ioa) {
            invoke(ioa);
            return Unit.INSTANCE;
        }

        public final void invoke(ioa ioa) {
            PreviewSection previewSection = this.this$0;
            EditingSurfaceView editingSurfaceView = previewSection.r;
            if (editingSurfaceView != null) {
                editingSurfaceView.setDatasAndRender(new a(ioa, previewSection));
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    @SourceDebugExtension({"SMAP\nPreviewSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/preview/PreviewSection$previewAreaChangeAnimationObserver$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,927:1\n1#2:928\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function1<hm5, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* compiled from: PreviewSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14979a;

            static {
                int[] iArr = new int[LayoutChaneAnimationType.values().length];
                try {
                    iArr[LayoutChaneAnimationType.REVERT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LayoutChaneAnimationType.EVOLUTION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14979a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(hm5 hm5) {
            invoke(hm5);
            return Unit.INSTANCE;
        }

        public final void invoke(hm5 hm5) {
            RectF rectF;
            Intrinsics.checkNotNullParameter(hm5, "wrapper");
            mx0 mx0 = this.this$0.s;
            boolean isEmpty = (mx0 == null || (rectF = mx0.u) == null) ? true : rectF.isEmpty();
            LayoutChaneAnimationType layoutChaneAnimationType = (LayoutChaneAnimationType) han.b(this.this$0.j, "PreviewVM/LayoutExecuteType");
            if (layoutChaneAnimationType == null) {
                layoutChaneAnimationType = LayoutChaneAnimationType.REVERT;
            }
            mx0 mx02 = this.this$0.s;
            if (mx02 != null) {
                if (!mx02.t(hm5.f5135a)) {
                    mx02 = null;
                }
                if (mx02 != null) {
                    int i = a.f14979a[layoutChaneAnimationType.ordinal()];
                    if (i == 1) {
                        mx02.h();
                        mx02.a(new ox0(333));
                    } else if (i == 2) {
                        mx02.z();
                        mx02.v();
                        mx02.e();
                    }
                    if (!hm5.b || isEmpty) {
                        mx02.e();
                    }
                }
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function1<ioa, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ioa ioa) {
            invoke(ioa);
            return Unit.INSTANCE;
        }

        public final void invoke(ioa ioa) {
            mx0 mx0;
            Intrinsics.checkNotNullParameter(ioa, "it");
            kg8.b("PreviewSection", 5, "[onPreviewScreenNailChanged] texture=" + ioa);
            PreviewSection previewSection = this.this$0;
            doj doj = PreviewSection.e0;
            if (han.b(previewSection.j, "Pipeline/MainTexture") == null && (mx0 = this.this$0.s) != null) {
                mx0.r(ioa.getWidth(), ioa.getHeight(), true);
                mx0.h();
                mx0.e();
            }
            EditingSurfaceView editingSurfaceView = this.this$0.r;
            if (editingSurfaceView != null) {
                editingSurfaceView.c(seb.d.a(pkd.d, "thumbnail"), ioa);
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function1<Pair<? extends Boolean, ? extends qpm>, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Boolean, ? extends qpm> pair) {
            invoke((Pair<Boolean, ? extends qpm>) pair);
            return Unit.INSTANCE;
        }

        public final void invoke(Pair<Boolean, ? extends qpm> pair) {
            Intrinsics.checkNotNullParameter(pair, "it");
            qpm qpm = (qpm) pair.getSecond();
            if (qpm != null) {
                PreviewSection previewSection = this.this$0;
                if (pair.getFirst().booleanValue()) {
                    mx0 mx0 = previewSection.s;
                    if (mx0 != null) {
                        Intrinsics.checkNotNullParameter(qpm, "listener");
                        zx0.a(mx0.k, qpm);
                        return;
                    }
                    return;
                }
                mx0 mx02 = previewSection.s;
                if (mx02 != null) {
                    Intrinsics.checkNotNullParameter(qpm, "listener");
                    zx0.c(mx02.k, qpm);
                }
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class v extends Lambda implements Function1<e, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(e eVar) {
            invoke(eVar);
            return Unit.INSTANCE;
        }

        public final void invoke(e eVar) {
            tja tja;
            Intrinsics.checkNotNullParameter(eVar, "it");
            if ((eVar instanceof e.a) && (tja = eVar.f15001a) != null) {
                PreviewSection previewSection = this.this$0;
                EditingSurfaceView editingSurfaceView = previewSection.r;
                if (editingSurfaceView != null) {
                    Intrinsics.checkNotNullParameter(tja, Constants.METHOD_CALLBACK);
                    RendererAdapter rendererAdapter = editingSurfaceView.d;
                    if (rendererAdapter != null) {
                        Intrinsics.checkNotNullParameter(tja, Constants.METHOD_CALLBACK);
                        rendererAdapter.f.remove(tja);
                    }
                }
                han.e(previewSection.j, "PreviewVM/RenderListenerRegister", new e.a());
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class w extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            EditingSurfaceView editingSurfaceView = this.this$0.r;
            if (editingSurfaceView != null) {
                seb.a aVar = seb.d;
                ArrayMap<String, pkd> arrayMap = pkd.c;
                editingSurfaceView.c(aVar.a(pkd.d, "mixRatio"), Float.valueOf(z ? 0.0f : 1.0f));
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class x extends Lambda implements Function1<czl, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(czl czl) {
            invoke(czl);
            return Unit.INSTANCE;
        }

        public final void invoke(czl czl) {
            Intrinsics.checkNotNullParameter(czl, "diff");
            kg8.b("PreviewSection", 3, "[textureDiffObserver] " + czl);
            PreviewSection previewSection = this.this$0;
            doj doj = PreviewSection.e0;
            dni dni = (dni) han.b(previewSection.j, "PreviewVM/regionClipAnimationType");
            Boolean bool = (Boolean) han.b(this.this$0.j, "PreviewVM/UpdateTextureWithAlpha");
            boolean booleanValue = bool != null ? bool.booleanValue() : false;
            if (dni != null) {
                boolean z = dni.b;
                if (z) {
                    EditingSurfaceView editingSurfaceView = this.this$0.r;
                    if (editingSurfaceView != null) {
                        editingSurfaceView.c(seb.d.a(pkd.d, "imageTexture"), czl.b);
                    }
                    this.this$0.y0(czl.b.getWidth(), czl.b.getHeight(), czl.f3063a != null);
                }
                mx0 mx0 = this.this$0.s;
                if (mx0 != null) {
                    RectF rectF = dni.f3344a;
                    Intrinsics.checkNotNullParameter(rectF, "region");
                    if (!mx0.j.isEmpty()) {
                        RectF rectF2 = mx0.u;
                        if (!rectF2.isEmpty() && !mx0.v.isEmpty()) {
                            if (Intrinsics.areEqual(rectF, mx0.y)) {
                                kg8.b("AnimationControl", 3, "[updateContentRegion] unnecessary update because region is full image");
                                return;
                            }
                            ax0 ax0 = mx0.g;
                            ax0.getClass();
                            ax0.b(zw0.h.h);
                            mx0.i();
                            float width = ((float) mx0.w.getWidth()) / ((float) mx0.x.getWidth());
                            RectF rectF3 = new RectF(rectF);
                            rectF3.top *= width;
                            rectF3.left *= width;
                            rectF3.right *= width;
                            rectF3.bottom *= width;
                            AABBBox aABBBox = new AABBBox();
                            aABBBox.set(rectF3);
                            eni eni = mx0.e;
                            eni.getClass();
                            Matrix matrix = new Matrix();
                            eni.e.affine(matrix);
                            aABBBox.mapByMatrix(matrix);
                            RectF rectF4 = new RectF(aABBBox.getOutBound());
                            oc3 oc3 = mx0.f7361a;
                            float width2 = oc3.C.width() / rectF4.width();
                            RectF rectF5 = oc3.C;
                            float height = rectF5.height() / rectF4.height();
                            float centerX = rectF5.centerX() - rectF4.centerX();
                            float centerY = rectF5.centerY() - rectF4.centerY();
                            eni.s(centerX, centerY, 0.0f);
                            eni.q(width2, height, 1.0f, rectF5.centerX(), rectF5.centerY());
                            if (z) {
                                eni.d();
                                eni.n();
                            }
                            if (z) {
                                if (!(oya.j(rectF3.width(), rectF3.height(), rectF2.width(), rectF2.height(), 2) == mx0.b.e.getScale())) {
                                    mx0.p(rectF3);
                                    mx0.e();
                                    mx0.p(null);
                                    mx0.h();
                                    StringBuilder a2 = d0f.a("[updateContentRegion] scaleX:", width2, ", scaleY:", height, ", tx:");
                                    a2.append(centerX);
                                    a2.append(", ty:");
                                    a2.append(centerY);
                                    kg8.b("AnimationControl", 3, a2.toString());
                                    return;
                                }
                            }
                            if (!z) {
                                mx0.p(rectF3);
                            }
                            StringBuilder a2 = d0f.a("[updateContentRegion] scaleX:", width2, ", scaleY:", height, ", tx:");
                            a2.append(centerX);
                            a2.append(", ty:");
                            a2.append(centerY);
                            kg8.b("AnimationControl", 3, a2.toString());
                            return;
                        }
                    }
                    kg8.b("AnimationControl", 3, "[updateContentRegion] unnecessary update because constraint is invalid");
                }
            } else if (booleanValue) {
                EditingSurfaceView editingSurfaceView2 = this.this$0.r;
                if (editingSurfaceView2 != null) {
                    editingSurfaceView2.c(seb.d.a(pkd.d, "overlapTexture"), czl.b.O());
                }
                EditingSurfaceView editingSurfaceView3 = this.this$0.r;
                if (editingSurfaceView3 != null) {
                    editingSurfaceView3.c(seb.d.a(pkd.d, "overlapPosition"), null);
                }
                mx0 mx02 = this.this$0.s;
                if (mx02 != null) {
                    mx02.u();
                }
            } else {
                EditingSurfaceView editingSurfaceView4 = this.this$0.r;
                if (editingSurfaceView4 != null) {
                    editingSurfaceView4.c(seb.d.a(pkd.d, "imageTexture"), czl.b);
                }
                this.this$0.y0(czl.b.getWidth(), czl.b.getHeight(), false);
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class y extends Lambda implements Function1<ioa, Unit> {
        final /* synthetic */ PreviewSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(PreviewSection previewSection) {
            super(1);
            this.this$0 = previewSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ioa ioa) {
            invoke(ioa);
            return Unit.INSTANCE;
        }

        public final void invoke(ioa ioa) {
            Intrinsics.checkNotNullParameter(ioa, "it");
            EditingSurfaceView editingSurfaceView = this.this$0.r;
            if (editingSurfaceView != null) {
                seb.a aVar = seb.d;
                ArrayMap<String, pkd> arrayMap = pkd.c;
                editingSurfaceView.c(aVar.a(pkd.d, "videoTexture"), ioa);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    public static final void x0(ioa ioa, PreviewSection previewSection) {
        EditingSurfaceView editingSurfaceView = previewSection.r;
        if (editingSurfaceView != null) {
            editingSurfaceView.c(seb.d.a(pkd.d, "imageTexture"), ioa);
        }
        previewSection.y0(ioa.getWidth(), ioa.getHeight(), false);
        han.e(previewSection.j, "PreviewVM/regionClipEnd", new Object[0]);
        mx0 mx0 = previewSection.s;
        if (mx0 != null) {
            mx0.i();
        }
        mx0 mx02 = previewSection.s;
        if (mx02 != null) {
            mx02.e();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        ColorSpace colorSpace;
        ala<EditingFragment, EditingVM> ala = this.c;
        EditingSurfaceView editingSurfaceView = (EditingSurfaceView) ala.e().findViewById(R$id.picture_gl_root_view);
        EditingEglSpec editingEglSpec = new EditingEglSpec(new a(ala.X().b.f));
        tuh tuh = tuh.INSTANCE;
        editingSurfaceView.getClass();
        Intrinsics.checkNotNullParameter(editingEglSpec, "eglSpec");
        Intrinsics.checkNotNullParameter(tuh, "eglConfigFactory");
        if (editingSurfaceView.b != null) {
            kg8.c("EditingSurfaceView", 3, u96.INSTANCE);
        } else {
            GLRenderer gLRenderer = new GLRenderer(new w96(editingEglSpec), tuh);
            editingSurfaceView.b = gLRenderer;
            gLRenderer.start("EditingGLThread");
            RendererAdapter rendererAdapter = new RendererAdapter(editingSurfaceView, gLRenderer);
            editingSurfaceView.getHolder().addCallback(rendererAdapter);
            x96 x96 = new x96(editingSurfaceView);
            Intrinsics.checkNotNullParameter(x96, "<set-?>");
            rendererAdapter.i = x96;
            editingSurfaceView.d = rendererAdapter;
            Intrinsics.checkNotNullParameter(rendererAdapter, Constants.METHOD_CALLBACK);
            GLRenderer gLRenderer2 = editingSurfaceView.b;
            if (gLRenderer2 != null) {
                gLRenderer2.registerEGLContextCallback(rendererAdapter);
            }
            editingSurfaceView.c = new GLFrameBufferRenderer.Builder(editingSurfaceView, rendererAdapter).setMaxBuffers(4).setGLRenderer(gLRenderer).build();
            kg8.i("EditingSurfaceView", new v96(gLRenderer, rendererAdapter), 2);
        }
        editingSurfaceView.setGLClearColor(wp4.d.b);
        seb a2 = seb.d.a(pkd.d, "colorspace");
        BaseActivity baseActivity = this.f;
        if (baseActivity.getWindow().isWideColorGamut()) {
            colorSpace = yk4.c();
        } else {
            colorSpace = yk4.j();
        }
        Intrinsics.checkNotNullParameter(a2, "keyName");
        RendererAdapter rendererAdapter2 = editingSurfaceView.d;
        if (rendererAdapter2 != null) {
            rendererAdapter2.c(a2, colorSpace);
        }
        uuh uuh = uuh.INSTANCE;
        Intrinsics.checkNotNullParameter(uuh, "func");
        RendererAdapter rendererAdapter3 = editingSurfaceView.d;
        if (rendererAdapter3 != null) {
            Intrinsics.checkNotNullParameter(uuh, "func");
            rendererAdapter3.b.execute(new pj2(2, uuh, rendererAdapter3));
        }
        muh muh = this.u;
        Intrinsics.checkNotNullParameter(muh, Constants.METHOD_CALLBACK);
        RendererAdapter rendererAdapter4 = editingSurfaceView.d;
        if (rendererAdapter4 != null) {
            Intrinsics.checkNotNullParameter(muh, Constants.METHOD_CALLBACK);
            rendererAdapter4.f.add(muh);
        }
        editingSurfaceView.addOnLayoutChangeListener(this.y);
        PreviewSection$onEGLContextCallback$1 previewSection$onEGLContextCallback$1 = this.d0;
        Intrinsics.checkNotNullParameter(previewSection$onEGLContextCallback$1, Constants.METHOD_CALLBACK);
        GLRenderer gLRenderer3 = editingSurfaceView.b;
        if (gLRenderer3 != null) {
            gLRenderer3.registerEGLContextCallback(previewSection$onEGLContextCallback$1);
        }
        this.r = editingSurfaceView;
        Application application = baseActivity.getApplication();
        EditingSurfaceView editingSurfaceView2 = this.r;
        vpa vpa = this.j;
        if (editingSurfaceView2 != null) {
            Intrinsics.checkNotNull(application);
            dy8 dy8 = new dy8(application);
            mx0 mx0 = new mx0(new SizeF(wp4.d.d, wp4.d.e));
            editingSurfaceView2.setOnTouchListener(dy8);
            dy8.i = this.Z;
            han.e(vpa, "PreviewVM/PreviewAnimationProperties", tt0.b(mx0));
            this.s = mx0;
            this.t = dy8;
            quh quh = this.C;
            Intrinsics.checkNotNullParameter(quh, "listener");
            zx0.a(mx0.k, quh);
            d dVar = this.a0;
            Intrinsics.checkNotNullParameter(dVar, "listener");
            zx0.a(mx0.m, dVar);
            ruh ruh = this.b0;
            Intrinsics.checkNotNullParameter(ruh, "listener");
            zx0.a(mx0.n, ruh);
            suh suh = this.c0;
            Intrinsics.checkNotNullParameter(suh, "listener");
            zx0.a(mx0.o, suh);
            u uVar = this.E;
            Intrinsics.checkNotNullParameter(uVar, "listener");
            zx0.a(mx0.p, uVar);
            p pVar = this.F;
            Intrinsics.checkNotNullParameter(pVar, "listener");
            zx0.a(mx0.q, pVar);
        }
        ((xs9) this.A.getValue()).c(this.B);
        han.l(vpa, "PreviewVM/PreviewScreenNail", this.H);
        han.l(vpa, "PreviewVM/TextureDiff", this.O);
        han.l(vpa, "PreviewVM/CompareTexture", this.P);
        han.l(vpa, "PreviewVM/IsScrollable", this.S);
        han.l(vpa, "PreviewVM/IsTouchable", this.Q);
        han.l(vpa, "PreviewVM/isDoubleTapEnable", this.R);
        han.l(vpa, "PreviewVM/Invalidate", this.T);
        han.l(vpa, "PreviewVM/DisplayRectWrapper", this.v);
        han.l(vpa, "PreviewVM/RenderListenerRegister", this.Y);
        han.l(vpa, "PreviewVMFinalContentTransformRegister", this.D);
        han.l(vpa, "HdrVM/CurrentHdrDrawable", this.U);
        han.l(vpa, "PreviewVM/HighlightTexture", this.V);
        han.l(vpa, "Preview/AnimationCommand", this.G);
        han.l(vpa, "PreviewVM/ShowOliveVideoPreview", this.W);
        han.l(vpa, "VideoEditVM/OliveVideoTexture", this.X);
        han.l(vpa, "PreviewVM/PreviewAddOrRemoveTransformChangeListener", this.w);
        View findViewById = ala.e().findViewById(R$id.default_preview_area);
        if (findViewById != null) {
            findViewById.addOnLayoutChangeListener(this.x);
        } else {
            findViewById = null;
        }
        this.q = findViewById;
        ala.X().q = new hok(this, 4);
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.b(Dispatchers.INSTANCE), null, new o(this, null), 2, null);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        EditingSurfaceView editingSurfaceView = this.r;
        if (editingSurfaceView != null) {
            editingSurfaceView.e.removeFrameCallback(editingSurfaceView.f14973a);
            muh muh = this.u;
            Intrinsics.checkNotNullParameter(muh, Constants.METHOD_CALLBACK);
            RendererAdapter rendererAdapter = editingSurfaceView.d;
            if (rendererAdapter != null) {
                Intrinsics.checkNotNullParameter(muh, Constants.METHOD_CALLBACK);
                rendererAdapter.f.remove(muh);
            }
            editingSurfaceView.removeOnLayoutChangeListener(this.y);
            PreviewSection$onEGLContextCallback$1 previewSection$onEGLContextCallback$1 = this.d0;
            Intrinsics.checkNotNullParameter(previewSection$onEGLContextCallback$1, Constants.METHOD_CALLBACK);
            GLRenderer gLRenderer = editingSurfaceView.b;
            if (gLRenderer != null) {
                gLRenderer.unregisterEGLContextCallback(previewSection$onEGLContextCallback$1);
            }
            this.r = null;
        }
        vpa vpa = this.j;
        vpa.h("PreviewVM/PreviewScreenNail", this.H);
        vpa.h("PreviewVM/TextureDiff", this.O);
        vpa.h("PreviewVM/isDoubleTapEnable", this.R);
        vpa.h("PreviewVM/IsScrollable", this.S);
        vpa.h("PreviewVM/IsTouchable", this.Q);
        vpa.h("PreviewVM/Invalidate", this.T);
        vpa.h("PreviewVM/DisplayRectWrapper", this.v);
        vpa.h("PreviewVM/RenderListenerRegister", this.Y);
        vpa.h("PreviewVMFinalContentTransformRegister", this.D);
        vpa.h("HdrVM/CurrentHdrDrawable", this.U);
        vpa.h("PreviewVM/HighlightTexture", this.V);
        vpa.h("PreviewVM/ShowOliveVideoPreview", this.W);
        vpa.h("VideoEditVM/OliveVideoTexture", this.X);
        vpa.h("Preview/AnimationCommand", this.G);
        vpa.h("PreviewVM/PreviewAddOrRemoveTransformChangeListener", this.w);
        mx0 mx0 = this.s;
        if (mx0 != null) {
            quh quh = this.C;
            Intrinsics.checkNotNullParameter(quh, "listener");
            zx0.c(mx0.k, quh);
            d dVar = this.a0;
            Intrinsics.checkNotNullParameter(dVar, "listener");
            zx0.c(mx0.m, dVar);
            ruh ruh = this.b0;
            Intrinsics.checkNotNullParameter(ruh, "listener");
            zx0.c(mx0.n, ruh);
            suh suh = this.c0;
            Intrinsics.checkNotNullParameter(suh, "listener");
            zx0.c(mx0.o, suh);
            u uVar = this.E;
            Intrinsics.checkNotNullParameter(uVar, "listener");
            zx0.c(mx0.p, uVar);
            p pVar = this.F;
            Intrinsics.checkNotNullParameter(pVar, "listener");
            zx0.c(mx0.q, pVar);
        }
        ((xs9) this.A.getValue()).b(this.B);
        this.c.X().q = null;
    }

    public final void y0(int i2, int i3, boolean z) {
        boolean z2;
        mx0 mx0;
        e9a m0 = m0();
        boolean z3 = true;
        if (m0 == null || m0.e() != R$id.strategy_specific_transform) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean z4 = !z2;
        mx0 mx02 = this.s;
        if (mx02 == null || !mx02.r(i2, i3, z4)) {
            z3 = false;
        }
        if (z3) {
            mx0 mx03 = this.s;
            if (mx03 != null) {
                mx03.h();
            }
            if (!z && (mx0 = this.s) != null) {
                mx0.e();
            }
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class p implements hq0 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PreviewSection f14978a;

        public p(PreviewSection previewSection) {
            this.f14978a = previewSection;
        }

        @Override // com.oplus.aiunit.vision.hq0
        public final void a(float f) {
            EditingSurfaceView editingSurfaceView = this.f14978a.r;
            if (editingSurfaceView != null) {
                editingSurfaceView.c(seb.d.a(pkd.d, "overlapTextureAlpha"), Float.valueOf(f));
            }
        }

        @Override // com.oplus.aiunit.vision.hq0
        public final void b() {
            ioa ioa;
            doj doj = PreviewSection.e0;
            PreviewSection previewSection = this.f14978a;
            czl czl = (czl) han.b(previewSection.j, "PreviewVM/TextureDiff");
            if (czl != null) {
                ioa = czl.b;
            } else {
                ioa = null;
            }
            EditingSurfaceView editingSurfaceView = previewSection.r;
            if (editingSurfaceView != null) {
                editingSurfaceView.setDatasAndRender(new g(ioa));
            }
            if (ioa != null) {
                PreviewSection.x0(ioa, previewSection);
            }
        }

        @Override // com.oplus.aiunit.vision.hq0
        public final void c() {
        }
    }

    /* compiled from: PreviewSection.kt */
    /* loaded from: classes10.dex */
    public static final class u implements fni {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PreviewSection f14980a;

        public u(PreviewSection previewSection) {
            this.f14980a = previewSection;
        }

        @Override // com.oplus.aiunit.vision.fni
        public final void a() {
            boolean z;
            czl czl;
            ioa ioa;
            doj doj = PreviewSection.e0;
            PreviewSection previewSection = this.f14980a;
            Boolean bool = (Boolean) han.b(previewSection.j, "PreviewVM/UpdateTextureWithAlpha");
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            dni dni = (dni) han.b(previewSection.j, "PreviewVM/regionClipAnimationType");
            if (dni != null && (czl = (czl) han.b(previewSection.j, "PreviewVM/TextureDiff")) != null && (ioa = czl.b) != null) {
                if (!z || dni.b) {
                    PreviewSection.x0(ioa, previewSection);
                    EditingSurfaceView editingSurfaceView = previewSection.r;
                    if (editingSurfaceView != null) {
                        seb.a aVar = seb.d;
                        ArrayMap<String, pkd> arrayMap = pkd.c;
                        editingSurfaceView.c(aVar.a(pkd.d, "regionClipPoint"), null);
                        return;
                    }
                    return;
                }
                EditingSurfaceView editingSurfaceView2 = previewSection.r;
                if (editingSurfaceView2 != null) {
                    seb.a aVar2 = seb.d;
                    ArrayMap<String, pkd> arrayMap2 = pkd.c;
                    editingSurfaceView2.c(aVar2.a(pkd.d, "overlapTexture"), ioa.O());
                }
                EditingSurfaceView editingSurfaceView3 = previewSection.r;
                if (editingSurfaceView3 != null) {
                    seb.a aVar3 = seb.d;
                    ArrayMap<String, pkd> arrayMap3 = pkd.c;
                    editingSurfaceView3.c(aVar3.a(pkd.d, "overlapPosition"), dni.f3344a);
                }
                mx0 mx0 = previewSection.s;
                if (mx0 != null) {
                    mx0.u();
                }
            }
        }

        @Override // com.oplus.aiunit.vision.fni
        public final void b(float[] fArr) {
            EditingSurfaceView editingSurfaceView = this.f14980a.r;
            if (editingSurfaceView != null) {
                seb.a aVar = seb.d;
                ArrayMap<String, pkd> arrayMap = pkd.c;
                editingSurfaceView.c(aVar.a(pkd.d, "regionClipPoint"), fArr);
            }
        }

        @Override // com.oplus.aiunit.vision.fni
        public final void c() {
        }
    }
}
