package com.oplus.gallery.pictureeditorpage.app.preview.section;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.a15;
import com.oplus.aiunit.vision.ewn;
import com.oplus.aiunit.vision.fwb;
import com.oplus.aiunit.vision.g4j;
import com.oplus.aiunit.vision.i0o;
import com.oplus.aiunit.vision.isn;
import com.oplus.aiunit.vision.jsn;
import com.oplus.aiunit.vision.k4l;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.myn;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.nd8;
import com.oplus.aiunit.vision.nwn;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qpn;
import com.oplus.aiunit.vision.rtl;
import com.oplus.aiunit.vision.sua;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tyn;
import com.oplus.aiunit.vision.v6n;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.wpn;
import com.oplus.aiunit.vision.yyl;
import com.oplus.aiunit.vision.zd6;
import com.oplus.aiunit.vision.zw6;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkCode;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewWatermarkSection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PreviewWatermarkSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/preview/section/PreviewWatermarkSection;", "Lcom/oplus/gallery/pictureeditorpage/app/preview/section/BasePreviewSheetSection;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PreviewWatermarkSection extends BasePreviewSheetSection {
    public final vn6 b;
    public final PhotoEditorView c;
    public final myn d;
    public qlc e;
    public Function0<Unit> f;
    public Function2<? super Boolean, ? super Boolean, Unit> g;

    /* compiled from: PreviewWatermarkSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewWatermarkSection$onCreate$1", f = "PreviewWatermarkSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PreviewWatermarkSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PreviewWatermarkSection previewWatermarkSection, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = previewWatermarkSection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PreviewWatermarkSection previewWatermarkSection = this.this$0;
                previewWatermarkSection.e = fwb.g(previewWatermarkSection.b.d);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PreviewWatermarkSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewWatermarkSection$runOnUIThread$1", f = "PreviewWatermarkSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $block;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$block.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewWatermarkSection(BaseActivity baseActivity, vn6 vn6, PhotoEditorView photoEditorView) {
        super(baseActivity);
        Intrinsics.checkNotNullParameter(baseActivity, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(vn6, "adapter");
        Intrinsics.checkNotNullParameter(photoEditorView, "photoEditorView");
        this.b = vn6;
        this.c = photoEditorView;
        Context context = photoEditorView.e;
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        rtl rtl = vn6.h;
        Intrinsics.checkNotNullExpressionValue(rtl, "getLoader(...)");
        this.d = new myn(context, rtl);
    }

    public static final void k(Bitmap bitmap, PreviewWatermarkSection previewWatermarkSection, Function3 function3) {
        previewWatermarkSection.getClass();
        if (bitmap == null) {
            kg8.o("PreviewWatermarkSection", "[uploadTexture] bitmap is null.", null);
            function3.invoke(Boolean.FALSE, null, null);
            return;
        }
        previewWatermarkSection.b.h.b(new v6n(new yyl(bitmap)), new na1.c(bitmap, previewWatermarkSection, function3) { // from class: com.oplus.aiunit.vision.qvh

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ PreviewWatermarkSection f9187a;
            public final /* synthetic */ Function3 b;
            public final /* synthetic */ Bitmap c;

            {
                this.f9187a = r2;
                this.b = r3;
                this.c = r1;
            }

            @Override // com.oplus.aiunit.vision.na1.c
            public final void a(Object obj) {
                yyl yyl = (yyl) obj;
                PreviewWatermarkSection previewWatermarkSection2 = this.f9187a;
                Intrinsics.checkNotNullParameter(previewWatermarkSection2, "this$0");
                Function3 function32 = this.b;
                Intrinsics.checkNotNullParameter(function32, "$textureUpdateCallback");
                if (yyl != null) {
                    previewWatermarkSection2.c.d0(yyl);
                    function32.invoke(Boolean.TRUE, this.c, yyl);
                    return;
                }
                kg8.o("PreviewWatermarkSection", "[uploadTexture] uploadedTexture is null", null);
                function32.invoke(Boolean.FALSE, null, null);
            }
        });
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final <T extends zd6> void a(Class<T> cls) {
        boolean z;
        Intrinsics.checkNotNullParameter(cls, "nextState");
        Intrinsics.checkNotNullParameter(cls, "nextState");
        if (!Intrinsics.areEqual(cls, zw6.class)) {
            isn n = n();
            if (n == null || !n.j()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                kg8.e("PreviewWatermarkSection", "[removeWatermark] has watermark, so remove watermark", null);
                vn6 vn6 = this.b;
                Bitmap bitmap = vn6.f11337a.c;
                if (bitmap == null || bitmap.isRecycled()) {
                    kg8.o("PreviewWatermarkSection", "[removeWatermark] bitmap of without watermark is null or recycled", null);
                    return;
                }
                yyl yyl = new yyl(w52.f(bitmap, null));
                PhotoEditorView photoEditorView = this.c;
                photoEditorView.d0(yyl);
                photoEditorView.U(true);
                vn6.g gVar = vn6.b;
                yyl yyl2 = gVar.e;
                if (yyl2 != null) {
                    yyl2.i();
                }
                gVar.e = yyl;
            }
        }
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void b() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new a(this, null), 2, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: com.oplus.aiunit.vision.ewn */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, android.graphics.Bitmap] */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000d, code lost:
        if (r1.j() == true) goto L_0x0011;
     */
    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d() {
        /*
        // Method dump skipped, instructions count: 225
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewWatermarkSection.d():void");
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void e(g4j g4j) {
        isn n;
        ewn ewn = this.b.f11337a;
        synchronized (ewn) {
            if (ewn.f < ewn.e.size() - 1) {
                ewn.f++;
                ewn.f();
            } else {
                kg8.K("WatermarkOperationRecord", "[redoOperation] can't redo because ptr large than (size -1), ptr is " + ewn.f, null);
            }
        }
        tyn a2 = this.b.f11337a.a();
        if (!(a2 == null || (n = n()) == null)) {
            n.e = a2.b;
        }
        q();
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void f() {
        q();
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void g() {
        k4l k4l;
        String str;
        qpn qpn;
        String str2;
        qpn qpn2;
        jsn jsn;
        qpn qpn3;
        Size size;
        isn n;
        jsn jsn2;
        isn n2 = n();
        if (n2 != null && n2.j()) {
            vn6 vn6 = this.b;
            Bitmap bitmap = vn6.f11337a.c;
            jsn jsn3 = null;
            k4l k4l2 = null;
            if (!(bitmap == null || (n = n()) == null)) {
                Size size2 = new Size(bitmap.getWidth(), bitmap.getHeight());
                Intrinsics.checkNotNullParameter(size2, "size");
                jsn jsn4 = n.e;
                if (jsn4 != null) {
                    jsn2 = jsn.a(jsn4, null, null, null, size2, null, null, null, null, null, null, null, false, 8183);
                } else {
                    jsn2 = null;
                }
                n.e = jsn2;
            }
            nwn o = o();
            if (o != null && o.f7819a == WatermarkPattern.PATTERN_NORMAL) {
                jsn jsn5 = n2.e;
                if (jsn5 == null || (size = jsn5.d) == null) {
                    kg8.K("PreviewWatermarkSection", "[updateDisplayRect] fail, because photoSize is null", null);
                } else {
                    int i = o.h;
                    if (i % 180 != 0) {
                        size = new Size(size.getHeight(), size.getWidth());
                    }
                    n2.l(wpn.c(size, o.g, i));
                }
            }
            nwn o2 = o();
            if (o2 != null && o2.f7819a == WatermarkPattern.PATTERN_NORMAL) {
                RectF rectF = o2.g;
                n2.d = w52.l(vn6.f11337a.c, new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
            }
            jsn jsn6 = n2.e;
            if (!(jsn6 == null || (qpn = jsn6.c) == null || (str2 = qpn.f9105a) == null)) {
                String b2 = a15.b(str2);
                jsn jsn7 = n2.e;
                if (jsn7 != null) {
                    qpn2 = jsn7.c;
                } else {
                    qpn2 = null;
                }
                if (qpn2 != null) {
                    if (jsn7 != null) {
                        if (jsn7.c != null) {
                            qpn3 = new qpn(b2);
                        } else {
                            qpn3 = null;
                        }
                        jsn = jsn.a(jsn7, null, null, qpn3, null, null, null, null, null, null, null, null, false, 8187);
                        n2.e = jsn;
                    }
                    jsn = null;
                    n2.e = jsn;
                } else {
                    if (jsn7 != null) {
                        jsn = jsn.a(jsn7, null, null, new qpn(b2), null, null, null, null, null, null, null, null, false, 8187);
                        n2.e = jsn;
                    }
                    jsn = null;
                    n2.e = jsn;
                }
            }
            jsn jsn8 = n2.e;
            if (jsn8 != null && (k4l = jsn8.h) != null && (str = k4l.c) != null) {
                String b3 = a15.b(str);
                jsn jsn9 = n2.e;
                if (jsn9 != null) {
                    k4l k4l3 = jsn9.h;
                    if (k4l3 != null) {
                        k4l2 = new k4l(k4l3.f6150a, k4l3.b, b3);
                    }
                    jsn3 = jsn.a(jsn9, null, null, null, null, null, null, null, k4l2, null, null, null, false, 8063);
                }
                n2.e = jsn3;
            }
        }
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void i(g4j g4j) {
        isn n;
        ewn ewn = this.b.f11337a;
        synchronized (ewn) {
            int i = ewn.f;
            if (i > 0) {
                ewn.f = i - 1;
                ewn.f();
            } else {
                kg8.K("WatermarkOperationRecord", "[undoOperation] can't redo because ptr less than 1, ptr is " + ewn.f, null);
            }
        }
        tyn a2 = this.b.f11337a.a();
        if (!(a2 == null || (n = n()) == null)) {
            n.e = a2.b;
        }
        q();
    }

    public final jsn l() {
        isn n = n();
        if (n != null) {
            return n.c();
        }
        return new jsn(null, null, null, null, null, null, null, null, null, false, 8191);
    }

    public final Bitmap m() {
        Bitmap bitmap;
        g4j k = this.b.k();
        if (k != null && (bitmap = k.c) != null) {
            return bitmap;
        }
        isn n = n();
        if (n != null) {
            return n.f10082a;
        }
        return null;
    }

    public final isn n() {
        sua sua = this.b.b.f11340a;
        if (sua instanceof isn) {
            return (isn) sua;
        }
        return null;
    }

    public final nwn o() {
        isn n = n();
        if (n != null) {
            return n.i();
        }
        return null;
    }

    public final boolean p(String str, yyl yyl, Bitmap bitmap) {
        vn6 vn6 = this.b;
        if (yyl == null) {
            nd8.a("[isWatermarkConditionValid]", str, "preEffectTexture is null.", "PreviewWatermarkSection", null);
            int ordinal = WatermarkCode.DRAW_BACKGROUND.ordinal();
            String concat = str.concat("preEffectTexture is null.");
            vn6.b.getClass();
            nwn o = o();
            if (o != null) {
                i0o.d(ordinal, concat, o.f7819a);
            }
            return false;
        } else if (bitmap != null) {
            return true;
        } else {
            nd8.a("[isWatermarkConditionValid]", str, "originBitmap is null.", "PreviewWatermarkSection", null);
            int ordinal2 = WatermarkCode.DRAW_BACKGROUND.ordinal();
            String concat2 = str.concat("originBitmap is null.");
            vn6.b.getClass();
            nwn o2 = o();
            if (o2 != null) {
                i0o.d(ordinal2, concat2, o2.f7819a);
            }
            return false;
        }
    }

    public final void q() {
        Function2<? super Boolean, ? super Boolean, Unit> function2;
        boolean z;
        isn n = n();
        if (n != null && (function2 = this.g) != null) {
            jsn jsn = n.e;
            if (jsn != null) {
                z = jsn.g();
            } else {
                z = false;
            }
            function2.invoke(Boolean.valueOf(z), Boolean.valueOf(n.k()));
        }
    }

    public final void r(Function0<Unit> function0) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.i(Dispatchers.INSTANCE), null, new b(function0, null), 2, null);
    }
}
