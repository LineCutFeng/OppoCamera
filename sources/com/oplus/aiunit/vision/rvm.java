package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Size;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.ui.transition.ITransitionBoundsProvider;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionState;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionTrigger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransitionVM.kt */
@SourceDebugExtension({"SMAP\nTransitionVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/TransitionVM\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,501:1\n344#2,3:502\n344#2,3:508\n344#2,3:511\n1#3:505\n29#4:506\n81#5:507\n*S KotlinDebug\n*F\n+ 1 TransitionVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/TransitionVM\n*L\n278#1:502,3\n334#1:508,3\n336#1:511,3\n329#1:506\n329#1:507\n*E\n"})
/* loaded from: classes10.dex */
public final class rvm extends s96 {
    public final k8i<TransitionTrigger> f;
    public final k8i<TransitionState> g;
    public final k8i<ea6> h;
    public final k8i<ea6> i;
    public final k8i<Rect> j;
    public final a k;
    public final i l;
    public final e m;
    public final f n;
    public final g o;
    public final h p;
    public final b q;
    public final c r;
    public final d s = new d(this);
    public ITransitionBoundsProvider t;
    public Size u;

    /* compiled from: TransitionVM.kt */
    /* loaded from: classes10.dex */
    public static final class a implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rvm f9656a;

        public a(rvm rvm) {
            this.f9656a = rvm;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            Rect rect;
            ITransitionBoundsProvider iTransitionBoundsProvider;
            Size size;
            Bitmap bitmap;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length >= 3) {
                boolean z = false;
                Object obj = objArr[0];
                if (obj instanceof Rect) {
                    rect = (Rect) obj;
                } else {
                    rect = null;
                }
                if (rect != null) {
                    Object obj2 = objArr[1];
                    if (obj2 instanceof ITransitionBoundsProvider) {
                        iTransitionBoundsProvider = (ITransitionBoundsProvider) obj2;
                    } else {
                        iTransitionBoundsProvider = null;
                    }
                    if (iTransitionBoundsProvider != null) {
                        Object obj3 = objArr[2];
                        if (obj3 instanceof Size) {
                            size = (Size) obj3;
                        } else {
                            size = null;
                        }
                        if (size != null) {
                            rvm rvm = this.f9656a;
                            rvm.t = iTransitionBoundsProvider;
                            rvm.u = size;
                            k8i<Rect> k8i = rvm.j;
                            if (k8i != null) {
                                k8i.a(rect);
                            }
                            xpa xpa = rvm.c;
                            if (xpa != null) {
                                bitmap = (Bitmap) han.b(xpa, "InputArgumentsVM/Thumbnail");
                            } else {
                                bitmap = null;
                            }
                            if (!(bitmap == null || han.b(xpa, "TransitionVM/VisibleRect") == null)) {
                                z = true;
                            }
                            if (!z) {
                                kg8.e("InputArgumentsVM", "[collectForEnterTransition] not support transition", null);
                            } else if (xpa != null) {
                                han.l(xpa, "PreviewVM/DisplayRectWrapper", rvm.s);
                            }
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TransitionVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends irk<Size, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rvm f9657a;

        public b(rvm rvm) {
            this.f9657a = rvm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r1v9, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r1v29, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r1v30, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r1v25 */
        /* JADX WARN: Type inference failed for: r1v26 */
        /* JADX WARN: Type inference failed for: r1v27 */
        /* JADX WARN: Type inference failed for: r1v28 */
        /* JADX WARNING: Code restructure failed: missing block: B:128:0x01bc, code lost:
            if (r12 != false) goto L_0x01be;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:166:0x0263, code lost:
            if (r1 == null) goto L_0x0265;
         */
        /* JADX WARNING: Removed duplicated region for block: B:148:0x022e  */
        /* JADX WARNING: Removed duplicated region for block: B:165:0x025b  */
        /* JADX WARNING: Removed duplicated region for block: B:75:0x010e  */
        /* JADX WARNING: Removed duplicated region for block: B:76:0x0117  */
        /* JADX WARNING: Removed duplicated region for block: B:79:0x011d  */
        /* JADX WARNING: Removed duplicated region for block: B:94:0x014f  */
        @Override // com.oplus.aiunit.vision.irk
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final kotlin.Unit b(android.util.Size r17) {
            /*
            // Method dump skipped, instructions count: 670
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rvm.b.b(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: TransitionVM.kt */
    /* loaded from: classes10.dex */
    public static final class c implements kui<Rect> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rvm f9658a;

        public c(rvm rvm) {
            this.f9658a = rvm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.kui
        public final Rect a(Object[] objArr) {
            Size size;
            Size size2;
            ITransitionBoundsProvider iTransitionBoundsProvider;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length < 2) {
                return null;
            }
            Object obj = objArr[0];
            if (obj instanceof Size) {
                size = (Size) obj;
            } else {
                size = null;
            }
            if (size == null) {
                return null;
            }
            Object obj2 = objArr[1];
            if (obj2 instanceof Size) {
                size2 = (Size) obj2;
            } else {
                size2 = null;
            }
            if (size2 == null || (iTransitionBoundsProvider = this.f9658a.t) == null) {
                return null;
            }
            return iTransitionBoundsProvider.getExitBounds(size2, size);
        }
    }

    /* compiled from: TransitionVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<hm5, Unit> {
        final /* synthetic */ rvm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(rvm rvm) {
            super(1);
            this.this$0 = rvm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(hm5 hm5) {
            invoke(hm5);
            return Unit.INSTANCE;
        }

        public final void invoke(hm5 hm5) {
            Rect rect;
            ioa ioa;
            Intrinsics.checkNotNullParameter(hm5, "it");
            xpa xpa = this.this$0.c;
            if (xpa == null || (rect = (Rect) han.b(xpa, "TransitionVM/VisibleRect")) == null) {
                rect = new Rect();
            }
            Rect a2 = tue.a(hm5.f5135a);
            if (xpa != null && (ioa = (ioa) han.b(xpa, "PreviewVM/PreviewScreenNail")) != null) {
                han.e(xpa, "TransitionVM/EnterAnimationParamsReady", new tvm(rect, a2, new Size(ioa.getWidth(), ioa.getHeight())));
                han.e(xpa, "TransitionVM/Transition", TransitionTrigger.ENTER_TRANSITION_ON);
            }
        }
    }

    /* compiled from: TransitionVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends irk<ea6, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rvm f9659a;

        public e(rvm rvm) {
            this.f9659a = rvm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ea6 ea6) {
            ea6 ea62 = ea6;
            Intrinsics.checkNotNullParameter(ea62, BusinessConstants.PARAM_ARG);
            rvm rvm = this.f9659a;
            rvm.getClass();
            Intrinsics.checkNotNullParameter(ea62, "params");
            k8i<ea6> k8i = rvm.h;
            if (k8i != null) {
                k8i.a(ea62);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TransitionVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends irk<ea6, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rvm f9660a;

        public f(rvm rvm) {
            this.f9660a = rvm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ea6 ea6) {
            ea6 ea62 = ea6;
            Intrinsics.checkNotNullParameter(ea62, BusinessConstants.PARAM_ARG);
            rvm rvm = this.f9660a;
            rvm.getClass();
            Intrinsics.checkNotNullParameter(ea62, "params");
            k8i<ea6> k8i = rvm.i;
            if (k8i != null) {
                k8i.a(ea62);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TransitionVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends n67<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rvm f9661a;

        public g(rvm rvm) {
            this.f9661a = rvm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Boolean b() {
            Bitmap bitmap;
            boolean z;
            xpa xpa = this.f9661a.c;
            if (xpa != null) {
                bitmap = (Bitmap) han.b(xpa, "InputArgumentsVM/Thumbnail");
            } else {
                bitmap = null;
            }
            if (bitmap == null || han.b(xpa, "TransitionVM/VisibleRect") == null) {
                z = false;
            } else {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: TransitionVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends irk<TransitionTrigger, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rvm f9662a;

        public h(rvm rvm) {
            this.f9662a = rvm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(TransitionTrigger transitionTrigger) {
            TransitionTrigger transitionTrigger2 = transitionTrigger;
            Intrinsics.checkNotNullParameter(transitionTrigger2, BusinessConstants.PARAM_ARG);
            rvm rvm = this.f9662a;
            rvm.getClass();
            Intrinsics.checkNotNullParameter(transitionTrigger2, "trigger");
            k8i<TransitionTrigger> k8i = rvm.f;
            if (k8i != null) {
                k8i.a(transitionTrigger2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TransitionVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends irk<TransitionState, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rvm f9663a;

        public i(rvm rvm) {
            this.f9663a = rvm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(TransitionState transitionState) {
            xpa xpa;
            TransitionState transitionState2 = transitionState;
            Intrinsics.checkNotNullParameter(transitionState2, BusinessConstants.PARAM_ARG);
            rvm rvm = this.f9663a;
            rvm.getClass();
            Intrinsics.checkNotNullParameter(transitionState2, "state");
            if (transitionState2 == TransitionState.ENTER_END && (xpa = rvm.c) != null) {
                xpa.h("PreviewVM/DisplayRectWrapper", rvm.s);
            }
            k8i<TransitionState> k8i = rvm.g;
            if (k8i != null) {
                k8i.a(transitionState2);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rvm(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        a aVar = new a(this);
        this.k = aVar;
        i iVar = new i(this);
        this.l = iVar;
        e eVar = new e(this);
        this.m = eVar;
        f fVar = new f(this);
        this.n = fVar;
        g gVar = new g(this);
        this.o = gVar;
        h hVar = new h(this);
        this.p = hVar;
        b bVar = new b(this);
        this.q = bVar;
        c cVar = new c(this);
        this.r = cVar;
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("TransitionVM/TransitionStateChanged", iVar);
            xpa.o("TransitionVM/EnterAnimationParamsReady", eVar);
            xpa.o("TransitionVM/ExitAnimationParamsReady", fVar);
            xpa.o("TransitionVM/Transition", hVar);
            xpa.o("TransitionVM/IsSupportTransition", gVar);
            xpa.o("TransitionVM/CollectExitAnimationParams", bVar);
            xpa.o("TransitionVM/CollectExitBounds", cVar);
            xpa.o("TransitionVM/EnterTransitionCollect", aVar);
            this.j = xpa.j(null, "TransitionVM/VisibleRect");
            this.f = xpa.j(null, "TransitionVM/TransitionTrigger");
            this.g = xpa.j(TransitionState.UNINITIALIZED, "TransitionVM/TransitionState");
            this.h = xpa.j(null, "TransitionVM/EnterAnimationParams");
            this.i = xpa.j(null, "TransitionVM/ExitAnimationParams");
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("TransitionVM/TransitionStateChanged", this.l);
            xpa.b("TransitionVM/EnterAnimationParamsReady", this.m);
            xpa.b("TransitionVM/ExitAnimationParamsReady", this.n);
            xpa.b("TransitionVM/Transition", this.p);
            xpa.b("TransitionVM/IsSupportTransition", this.o);
            xpa.b("TransitionVM/CollectExitAnimationParams", this.q);
            xpa.b("TransitionVM/CollectExitBounds", this.r);
            xpa.b("TransitionVM/EnterTransitionCollect", this.k);
            xpa.h("PreviewVM/DisplayRectWrapper", this.s);
            han.p(xpa, "TransitionVM/VisibleRect", this.j);
            han.p(xpa, "TransitionVM/TransitionTrigger", this.f);
            han.p(xpa, "TransitionVM/TransitionState", this.g);
            han.p(xpa, "TransitionVM/EnterAnimationParams", this.h);
            han.p(xpa, "TransitionVM/ExitAnimationParams", this.i);
        }
    }
}
