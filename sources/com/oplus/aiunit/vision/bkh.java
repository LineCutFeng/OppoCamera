package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.foundation.codec.extend.portraitblur.FrontDepthData;
import com.oplus.gallery.foundation.codec.extend.portraitblur.PortraitBlurDepthData;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.gallery.photoeditor.editingvvm.preview.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PortraitBlurVM.kt */
@SourceDebugExtension({"SMAP\nPortraitBlurVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PortraitBlurVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/portraitblur/PortraitBlurVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,448:1\n1#2:449\n1687#3,6:450\n13424#3,3:456\n*S KotlinDebug\n*F\n+ 1 PortraitBlurVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/portraitblur/PortraitBlurVM\n*L\n233#1:450,6\n256#1:456,3\n*E\n"})
/* loaded from: classes10.dex */
public final class bkh extends s96 {
    public PortraitBlurDepthData l;
    public float n;
    public k8i<Pair<Integer, Float>> o;
    public qjh p;
    public qjh q;
    public boolean r;
    public final zjh f = new zjh(this);
    public final b g = new b(this);
    public final a h = new a(this);
    public final f i = new f(this);
    public final akh j = new akh(this);
    public final Lazy k = LazyKt.lazy(new d(this));
    public float m = 1.4f;
    public final e s = new e(this);

    /* compiled from: PortraitBlurVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ bkh f2407a;

        public a(bkh bkh) {
            this.f2407a = bkh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            Unit unit;
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            bkh bkh = this.f2407a;
            boolean z = bkh.l instanceof FrontDepthData;
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, Dispatchers.getIO(), null, new yjh(false, Float.valueOf(bkh.m), z, ((Boolean) bkh.k.getValue()).booleanValue(), null), 2, null);
            if (Intrinsics.areEqual(bkh.p, bkh.q)) {
                ie72.a(false, true);
            } else {
                qjh qjh = bkh.p;
                if (qjh != null) {
                    bkh.p(new qjh(qjh.i, qjh.j, false, true, qjh.k), new dkh(ie72));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    ie72.a(false, true);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PortraitBlurVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ bkh f2408a;

        public b(bkh bkh) {
            this.f2408a = bkh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            bkh bkh = this.f2408a;
            boolean z = bkh.l instanceof FrontDepthData;
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, Dispatchers.getIO(), null, new yjh(true, Float.valueOf(bkh.m), z, ((Boolean) bkh.k.getValue()).booleanValue(), null), 2, null);
            if (Intrinsics.areEqual(bkh.p, bkh.q)) {
                ie72.a(true, true);
            } else {
                xpa xpa = bkh.c;
                if (xpa != null) {
                    han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.f(null, false, true, 300, 0, null, null, null, false, 4047));
                }
                bkh.d(new qjh(bkh.m, bkh.n, false, true, bkh.f9810a.b.A()), OperatingType.RECORD_AND_EFFECT, null, new fkh(bkh, ie72));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PortraitBlurVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<d4a, Unit> {
        final /* synthetic */ Function1<d4a, Unit> $callback;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.d4a, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function1<? super d4a, Unit> function1) {
            super(1);
            this.$callback = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
            invoke(d4a);
            return Unit.INSTANCE;
        }

        public final void invoke(d4a d4a) {
            Function1<d4a, Unit> function1 = this.$callback;
            if (function1 != null) {
                function1.invoke(d4a);
            }
        }
    }

    /* compiled from: PortraitBlurVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ bkh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(bkh bkh) {
            super(0);
            this.this$0 = bkh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String tag = PhotoEditorType.PORTRAIT_BLUR.getTag();
            xpa xpa = this.this$0.c;
            return Boolean.valueOf(Intrinsics.areEqual(tag, xpa != null ? (String) han.b(xpa, "InputArgumentsVM/EditType") : null));
        }
    }

    /* compiled from: PortraitBlurVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<xde, Unit> {
        final /* synthetic */ bkh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(bkh bkh) {
            super(1);
            this.this$0 = bkh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(xde xde) {
            invoke(xde);
            return Unit.INSTANCE;
        }

        public final void invoke(xde xde) {
            Intrinsics.checkNotNullParameter(xde, "it");
            bkh bkh = this.this$0;
            bkh.getClass();
            if (xde.b) {
                xpa xpa = bkh.c;
                if (xpa != null) {
                    xpa.h("OperatingVM/OperatingMemo", bkh.s);
                }
                bkh.r();
                bkh.t();
            }
        }
    }

    /* compiled from: PortraitBlurVM.kt */
    /* loaded from: classes10.dex */
    public static final class f implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ bkh f2409a;

        public f(bkh bkh) {
            this.f2409a = bkh;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            bkh bkh = this.f2409a;
            s96.g(bkh, new qjh(bkh.m, bkh.n, false, true, bkh.f9810a.b.A()), null, false, null, 14);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bkh(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
    }

    public final boolean o() {
        xde xde;
        xpa xpa = this.c;
        if (xpa == null || (xde = (xde) han.b(xpa, "OperatingVM/OperatingMemo")) == null || !xde.b) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            han.e(xpa, "Preview/AnimationCommand", c.f.f14989a);
            xpa.o("PortraitBlurVM/ChangeBlurValue", this.f);
            xpa.o("PortraitBlurVM/GetApertureByIndex", this.j);
            this.o = han.g(xpa, "PortraitBlurVM/SetDefaultValue", "PortraitBlurSection");
            han.l(xpa, "OperatingVM/OperatingMemo", this.s);
        }
        t();
        r();
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("PortraitBlurVM/ChangeBlurValue", this.f);
            xpa.b("PortraitBlurVM/GetApertureByIndex", this.j);
            han.o(xpa, "PortraitBlurVM/SetDefaultValue", "PortraitBlurSection", this.o);
            xpa.h("OperatingVM/OperatingMemo", this.s);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("OperatingAction/Confirm", this.g);
        }
        if (xpa != null) {
            xpa.b("OperatingAction/Cancel", this.h);
        }
        if (xpa != null) {
            xpa.b("OperatingVM/OnSave", this.i);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("OperatingAction/Confirm", this.g);
        }
        if (xpa != null) {
            xpa.o("OperatingAction/Cancel", this.h);
        }
        if (xpa != null) {
            xpa.o("OperatingVM/OnSave", this.i);
        }
    }

    public final void p(qjh qjh, Function1<? super d4a, Unit> function1) {
        bkh bkh;
        if (o()) {
            bkh = this;
        } else {
            bkh = null;
        }
        if (bkh != null) {
            s96.g(this, qjh, null, false, new c(function1), 6);
        } else if (function1 != null) {
            function1.invoke(null);
        }
    }

    public final float q(int i) {
        float[] fArr;
        boolean z;
        PortraitBlurDepthData portraitBlurDepthData = this.l;
        float[] fArr2 = null;
        if (portraitBlurDepthData != null) {
            fArr = portraitBlurDepthData.getBlurApertures();
        } else {
            fArr = null;
        }
        if (fArr != null) {
            if (fArr.length <= i || i < 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                fArr2 = fArr;
            }
            if (fArr2 != null) {
                return fArr2[i];
            }
        }
        return 1.4f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:110:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x016f  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x00fb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r() {
        /*
        // Method dump skipped, instructions count: 395
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bkh.r():void");
    }

    public final void t() {
        xpa xpa = this.c;
        if (xpa != null) {
            han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.f(null, false, !o(), 0, 0, null, null, null, false, 4077));
        }
    }
}
