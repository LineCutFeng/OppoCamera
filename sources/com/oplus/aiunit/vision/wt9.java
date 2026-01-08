package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.CompareTarget;
import com.oplus.gallery.standard_lib.codec.drawable.HdrImageType;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrVM.kt */
/* loaded from: classes10.dex */
public final class wt9 extends s96 {
    public k8i<Boolean> f;
    public oo9 g = new oo9(null, null);
    public final LinkedHashMap h = new LinkedHashMap();
    public final c i = new c();
    public final g j = new g(this);
    public final k k = new k(this);
    public final f l = new f(this);
    public final h m = new h(this);
    public final i n = new i(this);
    public final j o = new j(this);
    public final d p = new d(this);
    public final e q = new e(this);
    public k8i<up9> r;

    /* compiled from: HdrVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11849a;

        static {
            int[] iArr = new int[CompareTarget.values().length];
            try {
                iArr[CompareTarget.PreEffect.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CompareTarget.RecoverEffect.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f11849a = iArr;
        }
    }

    /* compiled from: HdrVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends irk<Integer, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ wt9 f11850a;

        public b(wt9 wt9) {
            this.f11850a = wt9;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Boolean b(Integer num) {
            return Boolean.valueOf(this.f11850a.o(num.intValue()));
        }
    }

    /* compiled from: HdrVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends irk<mo9, Unit> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(mo9 mo9) {
            mo9 mo92 = mo9;
            Intrinsics.checkNotNullParameter(mo92, BusinessConstants.PARAM_ARG);
            mo92.b.invoke(Boolean.TRUE);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: HdrVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<CompareTarget, Unit> {
        final /* synthetic */ wt9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(wt9 wt9) {
            super(1);
            this.this$0 = wt9;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CompareTarget compareTarget) {
            invoke(compareTarget);
            return Unit.INSTANCE;
        }

        public final void invoke(CompareTarget compareTarget) {
            up9 up9;
            Intrinsics.checkNotNullParameter(compareTarget, "it");
            wt9 wt9 = this.this$0;
            wt9.getClass();
            int i = a.f11849a[compareTarget.ordinal()];
            boolean z = true;
            Unit unit = null;
            up9 up92 = null;
            xpa xpa = wt9.c;
            if (i == 1) {
                e9a h = wt9.h();
                if (h == null || h.u() != 0) {
                    z = false;
                }
                if (z) {
                    if (!(xpa == null || ((Bitmap) han.b(xpa, "InputArgumentsVM/OriginThumbnail")) == null)) {
                        up9 up93 = (up9) han.b(xpa, "InputArgumentsVM/OriginHdrDrawable");
                        if (up93 != null) {
                            wt9.p("onCompareStateChanged.PreEffect.ORIGIN_THUMBNAIL", up93);
                            unit = Unit.INSTANCE;
                        }
                        if (unit != null) {
                            return;
                        }
                    }
                    if (xpa != null && (up9 = (up9) han.b(xpa, "InputArgumentsVM/HdrDrawable")) != null) {
                        wt9.p("onCompareStateChanged.PreEffect.INPUTS_HDR_DRAWABLE", up9);
                        Unit unit2 = Unit.INSTANCE;
                        return;
                    }
                    return;
                }
                e9a h2 = wt9.h();
                if (h2 != null) {
                    wt9.p("onCompareStateChanged.PreEffect.SECONDARY_PAGE_HDR_DRAWABLE", (up9) wt9.h.get(Integer.valueOf(h2.u())));
                }
            } else if (i == 2) {
                if (xpa != null) {
                    up92 = (up9) han.b(xpa, "Pipeline/HdrDrawable");
                }
                wt9.p("onCompareStateChanged.RecoverEffect", up92);
            }
        }
    }

    /* compiled from: HdrVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ wt9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(wt9 wt9) {
            super(1);
            this.this$0 = wt9;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            if (num != null) {
                wt9 wt9 = this.this$0;
                int intValue = num.intValue();
                e9a h = wt9.h();
                if (!(h != null && h.u() == 0)) {
                    LinkedHashMap linkedHashMap = wt9.h;
                    Integer valueOf = Integer.valueOf(intValue);
                    xpa xpa = wt9.c;
                    linkedHashMap.put(valueOf, xpa != null ? (up9) han.b(xpa, "HdrVM/CurrentHdrDrawable") : null);
                }
            }
        }
    }

    /* compiled from: HdrVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<up9, Unit> {
        final /* synthetic */ wt9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(wt9 wt9) {
            super(1);
            this.this$0 = wt9;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(up9 up9) {
            invoke(up9);
            return Unit.INSTANCE;
        }

        public final void invoke(up9 up9) {
            Intrinsics.checkNotNullParameter(up9, "it");
            this.this$0.p("inputHdrObserver", up9);
        }
    }

    /* compiled from: HdrVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ wt9 f11851a;

        public g(wt9 wt9) {
            this.f11851a = wt9;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            wt9 wt9 = this.f11851a;
            k8i<Boolean> k8i = wt9.f;
            if (k8i != null) {
                k8i.a(Boolean.valueOf(booleanValue));
            }
            wt9.p("isHdrEnableRep", null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: HdrVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<up9, Unit> {
        final /* synthetic */ wt9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(wt9 wt9) {
            super(1);
            this.this$0 = wt9;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(up9 up9) {
            invoke(up9);
            return Unit.INSTANCE;
        }

        public final void invoke(up9 up9) {
            wt9 wt9 = this.this$0;
            up9 up92 = wt9.g.b;
            oo9 oo9 = new oo9(up92, up9);
            wt9.g = oo9;
            xpa xpa = wt9.c;
            RectF rectF = null;
            boolean z = false;
            if ((xpa != null ? (CompareTarget) han.b(xpa, "OperatingVM/CompareTarget") : null) == CompareTarget.PreEffect) {
                kg8.b("HdrVM", 3, "[isPipelineHdrDrawableAllowed] don't allow update drawable because is comparing");
            } else {
                if (!(xpa != null ? Intrinsics.areEqual(han.b(xpa, "PreviewVM/PreviewLoaded"), Boolean.TRUE) : false)) {
                    kg8.b("HdrVM", 3, "[isPipelineHdrDrawableAllowed] don't allow update drawable because preview is not loaded");
                } else {
                    if ((xpa != null ? Intrinsics.areEqual(han.b(xpa, "PreviewVM/regionClipEnable"), Boolean.TRUE) : false) || gvh.W0.getValue().booleanValue()) {
                        if (xpa != null) {
                            rectF = (RectF) han.b(xpa, "WatermarkEditingVM/PrimaryContentRect");
                        }
                        if (!(up92 == null || rectF == null)) {
                            Bitmap bitmap = oo9.d;
                            Bitmap bitmap2 = oo9.c;
                            if ((bitmap2 == null || bitmap == null || Math.abs((bitmap2.getWidth() - bitmap2.getHeight()) - (bitmap.getWidth() - bitmap.getHeight())) <= 4) ? false : true) {
                                if (!(bitmap != null && bitmap2 != null && bitmap.getWidth() >= bitmap2.getWidth() && bitmap.getHeight() >= bitmap2.getHeight())) {
                                    kg8.b("HdrVM", 3, "[isPipelineHdrDrawableAllowed] don't allow, diff:" + oo9);
                                }
                            }
                        }
                    } else {
                        kg8.b("PreviewVM", 5, "[isPipelineHdrDrawableAllowed] regionClip animation switcher is closed");
                    }
                    z = true;
                }
            }
            if (z) {
                this.this$0.p("pipelineHdrObserver", up9);
            }
        }
    }

    /* compiled from: HdrVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ wt9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(wt9 wt9) {
            super(1);
            this.this$0 = wt9;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            this.this$0.p("previewLoadedObserver", null);
        }
    }

    /* compiled from: HdrVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<dni, Unit> {
        final /* synthetic */ wt9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(wt9 wt9) {
            super(1);
            this.this$0 = wt9;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(dni dni) {
            invoke(dni);
            return Unit.INSTANCE;
        }

        public final void invoke(dni dni) {
            if (dni == null) {
                this.this$0.p("regionClipAnimationObserver", null);
            }
        }
    }

    /* compiled from: HdrVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ wt9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(wt9 wt9) {
            super(1);
            this.this$0 = wt9;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            wt9 wt9 = this.this$0;
            wt9.getClass();
            boolean z = false;
            boolean z2 = true;
            if (((((i == R$id.strategy_ai_assistant || i == R$id.strategy_olive) || i == R$id.strategy_privacy_watermark) || i == R$id.strategy_privacy_watermark_master) || i == R$id.strategy_specific_transform) || i == R$id.strategy_editing_page) {
                z = true;
            } else {
                if (!((i == R$id.strategy_pm_sticker || i == R$id.strategy_sticker) || i == R$id.strategy_doodle) && i != R$id.strategy_text) {
                    z2 = false;
                }
                if (!z2) {
                    if (i != -1) {
                        z = wt9.o(i);
                    } else {
                        return;
                    }
                }
            }
            k8i<Boolean> k8i = wt9.f;
            if (k8i != null) {
                k8i.a(Boolean.valueOf(z));
            }
            wt9.p("checkStrategyHdrAbility", null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wt9(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        new b(this);
        bq4.d("local_hdr_switch_read", false, false);
    }

    public final boolean o(int i2) {
        boolean z;
        rba rba;
        String str;
        List<String> list;
        eh1 n0;
        if (i2 == R$id.strategy_ai_assistant || i2 == R$id.strategy_watermark_personalized_edit) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        xpa xpa = this.c;
        if (xpa == null || (rba = (rba) han.b(xpa, "InputArgumentsVM/HdrDrawable")) == null) {
            return false;
        }
        HdrImageType hdrType = rba.getMetadata().getHdrType();
        Intrinsics.checkNotNullParameter(hdrType, "hdrImageType");
        int i3 = vs9.f11397a[hdrType.ordinal()];
        if (i3 == 1) {
            str = IPluginMetaDelegate.HdrScheme.SCHEME_LOCAL_HDR;
        } else if (i3 == 2) {
            str = IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        AvEffect a2 = zxc.a(i2);
        if (a2 == null) {
            return false;
        }
        a0k a0k = this.f9810a.b;
        a0k.getClass();
        Intrinsics.checkNotNullParameter(a2, "effect");
        c9a c9a = a0k.b;
        Boolean bool = null;
        if (c9a == null || (n0 = c9a.n0()) == null) {
            list = null;
        } else {
            list = n0.b(a2);
        }
        if (list != null) {
            bool = Boolean.valueOf(list.contains(str));
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("HdrVM/SupportCheck", this.i);
            this.r = xpa.j(null, "HdrVM/CurrentHdrDrawable");
            han.l(xpa, "OperatingVM/CompareTarget", this.p);
            han.l(xpa, "PageManagementVM/StrategyID", this.k);
            han.l(xpa, "InputArgumentsVM/HdrDrawable", this.l);
            han.l(xpa, "Pipeline/HdrDrawable", this.m);
            han.l(xpa, "PreviewVM/regionClipAnimationType", this.o);
            han.l(xpa, "PreviewVM/CompareHdrDrawable", this.q);
            han.l(xpa, "PreviewVM/PreviewLoaded", this.n);
            this.f = xpa.k("HdrVM/RenderPipelineFrame", this.j);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("HdrVM/SupportCheck", this.i);
            han.p(xpa, "HdrVM/CurrentHdrDrawable", this.r);
            xpa.h("PageManagementVM/StrategyID", this.k);
            xpa.h("OperatingVM/CompareTarget", this.p);
            xpa.h("InputArgumentsVM/HdrDrawable", this.l);
            xpa.h("Pipeline/HdrDrawable", this.m);
            xpa.h("PreviewVM/regionClipAnimationType", this.o);
            xpa.h("PreviewVM/CompareHdrDrawable", this.q);
            xpa.h("PreviewVM/PreviewLoaded", this.n);
            han.n(xpa, "HdrVM/RenderPipelineFrame", this.j, this.f);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p(java.lang.String r4, com.oplus.aiunit.vision.up9 r5) {
        /*
            r3 = this;
            com.oplus.aiunit.vision.xpa r0 = r3.c
            if (r0 == 0) goto L_0x0013
            java.lang.String r1 = "HdrVM/RenderPipelineFrame"
            java.lang.Object r1 = com.oplus.aiunit.vision.han.b(r0, r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L_0x0013
            boolean r1 = r1.booleanValue()
            goto L_0x0014
        L_0x0013:
            r1 = 0
        L_0x0014:
            r2 = 0
            if (r1 == 0) goto L_0x0024
            if (r5 != 0) goto L_0x0025
            if (r0 == 0) goto L_0x0024
            java.lang.String r5 = "Pipeline/HdrDrawable"
            java.lang.Object r5 = com.oplus.aiunit.vision.han.b(r0, r5)
            com.oplus.aiunit.vision.up9 r5 = (com.oplus.aiunit.vision.up9) r5
            goto L_0x0025
        L_0x0024:
            r5 = r2
        L_0x0025:
            if (r0 == 0) goto L_0x002d
            java.lang.String r2 = "HdrVM/CurrentHdrDrawable"
            java.lang.Object r2 = com.oplus.aiunit.vision.han.b(r0, r2)
        L_0x002d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r0 != 0) goto L_0x005e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "[updateHdrDrawable] update from "
            r0.<init>(r2)
            r0.append(r4)
            java.lang.String r4 = ", isHdrEnable:"
            r0.append(r4)
            r0.append(r1)
            java.lang.String r4 = ", drawable:"
            r0.append(r4)
            r0.append(r5)
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "HdrVM"
            r1 = 3
            com.oplus.aiunit.vision.kg8.b(r0, r1, r4)
            com.oplus.aiunit.vision.k8i<com.oplus.aiunit.vision.up9> r3 = r3.r
            if (r3 == 0) goto L_0x005e
            r3.a(r5)
        L_0x005e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wt9.p(java.lang.String, com.oplus.aiunit.vision.up9):void");
    }
}
