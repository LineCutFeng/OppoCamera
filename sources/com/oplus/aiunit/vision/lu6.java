package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.RectF;
import android.util.SizeF;
import com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformUIController;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformVM;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorTransformUIController.kt */
/* loaded from: classes11.dex */
public final class lu6 extends Lambda implements Function0<RotateClipFrameView> {
    final /* synthetic */ EditorTransformUIController this$0;

    /* compiled from: EditorTransformUIController.kt */
    /* loaded from: classes11.dex */
    public static final class c implements RotateClipFrameView.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorTransformUIController f6922a;

        public c(EditorTransformUIController editorTransformUIController) {
            this.f6922a = editorTransformUIController;
        }

        @Override // com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView.a
        public final void a(RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "clipFrame");
            ((rsh) this.f6922a.s.getAnimController()).i.set(true);
        }

        @Override // com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView.a
        public final void b(RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "clipFrame");
        }

        @Override // com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView.a
        public final void c() {
            ((rsh) this.f6922a.s.getAnimController()).i.set(false);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lu6(EditorTransformUIController editorTransformUIController) {
        super(0);
        this.this$0 = editorTransformUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final RotateClipFrameView invoke() {
        Lazy lazy = v3n.f11090a;
        k5j k5j = new k5j(((SizeF) lazy.getValue()).getHeight(), ((SizeF) lazy.getValue()).getWidth(), 0, new Function0<Boolean>(this.this$0) { // from class: com.oplus.aiunit.vision.lu6.d
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(kw6.t(((EditorTransformUIController) this.receiver).R()));
            }
        });
        Context context = this.this$0.c;
        Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p$s686946095(...)");
        RotateClipFrameView rotateClipFrameView = new RotateClipFrameView(context, k5j);
        EditorTransformUIController editorTransformUIController = this.this$0;
        rotateClipFrameView.setAnimationProperties((mth) ((rsh) editorTransformUIController.s.getAnimController()).g.getValue());
        rotateClipFrameView.setForceDarkAllowed(false);
        rotateClipFrameView.setOnZoomToCenter(new Function0<Unit>(editorTransformUIController.m0()) { // from class: com.oplus.aiunit.vision.lu6.a
            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                EditorTransformVM editorTransformVM = (EditorTransformVM) this.receiver;
                if (!editorTransformVM.E()) {
                    kg8.H("EditorTransformVM", 3, new jv6(editorTransformVM));
                    return;
                }
                ((rsh) editorTransformVM.c).b(new kv6(editorTransformVM));
            }
        });
        rotateClipFrameView.setOnClip(new Function2<RectF, Boolean, Unit>(editorTransformUIController.m0()) { // from class: com.oplus.aiunit.vision.lu6.b
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(RectF rectF, Boolean bool) {
                invoke(rectF, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(RectF rectF, boolean z) {
                Intrinsics.checkNotNullParameter(rectF, "p0");
                EditorTransformVM editorTransformVM = (EditorTransformVM) this.receiver;
                editorTransformVM.getClass();
                Intrinsics.checkNotNullParameter(rectF, "clipRect");
                if (!editorTransformVM.E()) {
                    kg8.H("EditorTransformVM", 3, new gv6(editorTransformVM));
                    return;
                }
                boolean isNaN = Float.isNaN(rectF.left);
                ksh ksh = editorTransformVM.c;
                if (isNaN || Float.isNaN(rectF.top) || Float.isNaN(rectF.right) || Float.isNaN(rectF.bottom)) {
                    rsh rsh = (rsh) ksh;
                    rsh.getClass();
                    kg8.c("PreviewAnimControllerImpl", 3, new hth(z));
                    mx0 mx0 = rsh.d;
                    mx0.v();
                    if (!z) {
                        mx0.e();
                    }
                    kg8.H("EditorTransformVM", 3, new hv6(rectF));
                    return;
                }
                kg8.c("EditorTransformVM", 3, new iv6(rectF, z));
                rsh rsh2 = (rsh) ksh;
                rsh2.getClass();
                Intrinsics.checkNotNullParameter(rectF, "clipRect");
                kg8.c("PreviewAnimControllerImpl", 3, new ush(rectF, z));
                mx0 mx02 = rsh2.d;
                mx02.x(rectF);
                if (!z) {
                    mx02.e();
                }
                kg8.c("PreviewAnimControllerImpl", 3, new hth(z));
                mx0 mx03 = rsh2.d;
                mx03.v();
                if (!z) {
                    mx03.e();
                }
            }
        });
        rotateClipFrameView.setClipOperationListener(new c(editorTransformUIController));
        return rotateClipFrameView;
    }
}
