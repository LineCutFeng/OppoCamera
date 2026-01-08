package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.business_lib.template.editor.data.CornerTipType;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.menu.DataStatus;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MenuVM.kt */
@SourceDebugExtension({"SMAP\nMenuVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/menu/MenuVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,803:1\n1#2:804\n1#2:809\n1747#3,3:805\n2634#3:808\n1855#3:810\n350#3,7:811\n1856#3:818\n1855#3:819\n1855#3,2:820\n1856#3:822\n1747#3,3:823\n1855#3:826\n1855#3,2:827\n1856#3:829\n1855#3,2:830\n*S KotlinDebug\n*F\n+ 1 MenuVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/menu/MenuVM\n*L\n409#1:809\n358#1:805,3\n409#1:808\n447#1:810\n448#1:811,7\n447#1:818\n458#1:819\n459#1:820,2\n458#1:822\n475#1:823,3\n500#1:826\n507#1:827,2\n500#1:829\n521#1:830,2\n*E\n"})
/* loaded from: classes10.dex */
public final class rxc extends s96 {
    public final j g;
    public final o h;
    public final a i;
    public final k8i<Integer> j;
    public final k8i<qbd> k;
    public final k8i<Boolean> l;
    public final k8i<DataStatus> m;
    public final k8i<Drawable> n;
    public final k8i<List<com.oplus.gallery.framework.abilities.editing.effect.a>> o;
    public final k8i<Integer> p;
    public Pair<String, ? extends Drawable> u;
    public int f = -1;
    public final Lazy q = LazyKt.lazy(i.INSTANCE);
    public final h r = new h(this);
    public final m s = new m(this);
    public final n t = new n(this);

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends irk<List<? extends com.oplus.gallery.framework.abilities.editing.effect.a>, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rxc f9679a;

        public a(rxc rxc) {
            this.f9679a = rxc;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: com.oplus.aiunit.vision.k8i<java.util.List<com.oplus.gallery.framework.abilities.editing.effect.a>> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(List<? extends com.oplus.gallery.framework.abilities.editing.effect.a> list) {
            List<? extends com.oplus.gallery.framework.abilities.editing.effect.a> list2 = list;
            Intrinsics.checkNotNullParameter(list2, BusinessConstants.PARAM_ARG);
            k8i<List<com.oplus.gallery.framework.abilities.editing.effect.a>> k8i = this.f9679a.o;
            if (k8i != 0) {
                k8i.a(list2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $strategyID;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$strategyID = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("checkAlgoSupportability: Algo for "), this.$strategyID, " is not supported.");
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ rxc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(rxc rxc) {
            super(0);
            this.this$0 = rxc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[onImagePackChanged] pendingId="), this.this$0.f, "  ");
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ rxc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(rxc rxc) {
            super(0);
            this.this$0 = rxc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[onImagePackChanged] pendingId="), this.this$0.f, " or  subscribeIfDataNotReady not ready");
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkDataReadyOrNot] watermarkInfo is null, waiting";
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasRecoverEffects;
        final /* synthetic */ boolean $isSupportParametric;
        final /* synthetic */ Ref.BooleanRef $isWatermarkValid;
        final /* synthetic */ xde $operatingMemo;
        final /* synthetic */ rxc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(xde xde, boolean z, rxc rxc, boolean z2, Ref.BooleanRef booleanRef) {
            super(0);
            this.$operatingMemo = xde;
            this.$isSupportParametric = z;
            this.this$0 = rxc;
            this.$hasRecoverEffects = z2;
            this.$isWatermarkValid = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[checkDataReadyOrNot] operatingMemo:");
            sb.append(this.$operatingMemo);
            sb.append(",isSupportParametric:");
            sb.append(this.$isSupportParametric);
            sb.append(",isSupportIpuFilter:");
            sb.append(((Boolean) this.this$0.q.getValue()).booleanValue());
            sb.append(",hasRecoverEffects:");
            sb.append(this.$hasRecoverEffects);
            sb.append("operatingMemo?.hasRecoverEffects:");
            xde xde = this.$operatingMemo;
            sb.append(xde != null ? Boolean.valueOf(xde.b) : null);
            sb.append(",isWatermarkValid:");
            sb.append(this.$isWatermarkValid.element);
            return sb.toString();
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkDataReadyOrNot] hasRecoverEffects condition not met, waiting.";
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<z86, Unit> {
        final /* synthetic */ rxc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(rxc rxc) {
            super(1);
            this.this$0 = rxc;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(z86 z86) {
            invoke(z86);
            return Unit.INSTANCE;
        }

        public final void invoke(z86 z86) {
            Intrinsics.checkNotNullParameter(z86, "it");
            rxc rxc = this.this$0;
            rxc.getClass();
            if (z86.b != null) {
                xpa xpa = rxc.c;
                if (xpa != null) {
                    xpa.h("OperatingVM/ImagePack", rxc.r);
                }
                rxc.p();
                return;
            }
            kg8.c("MenuVM", 3, wxc.INSTANCE);
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ipu_filter", false, 4));
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends irk<Integer, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rxc f9680a;

        public j(rxc rxc) {
            this.f9680a = rxc;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Integer num) {
            int intValue = num.intValue();
            rxc rxc = this.f9680a;
            xpa xpa = rxc.c;
            if (xpa != null) {
                List<? extends com.oplus.gallery.framework.abilities.editing.effect.a> list = (List) han.b(xpa, "MenuVM/AvEffectInfoList");
                if (t65.b(list)) {
                    xpa.n("MenuVM/AvEffectInfoList", s95.f9809a, new vxc(rxc, intValue));
                } else if (list != null) {
                    rxc.o(intValue, list);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ int $strategyID;
        final /* synthetic */ String $strategyName;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, int i) {
            super(0);
            this.$strategyName = str;
            this.$strategyID = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifySelectMenu] strategyName=" + this.$strategyName + " strategyID=" + this.$strategyID;
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ String $strategyName;
        final /* synthetic */ rxc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, rxc rxc) {
            super(0);
            this.$strategyName = str;
            this.this$0 = rxc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifySelectMenu] strategyName=" + this.$strategyName + " pending strategyID=" + this.this$0.f;
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ rxc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(rxc rxc) {
            super(1);
            this.this$0 = rxc;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            this.this$0.u();
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function1<xde, Unit> {
        final /* synthetic */ rxc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(rxc rxc) {
            super(1);
            this.this$0 = rxc;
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
            rxc rxc = this.this$0;
            rxc.getClass();
            if (xde.b) {
                xpa xpa = rxc.c;
                if (xpa != null) {
                    xpa.h("OperatingVM/OperatingMemo", rxc.t);
                }
                rxc.p();
                return;
            }
            kg8.c("MenuVM", 3, xxc.INSTANCE);
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class o extends irk<Integer, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rxc f9681a;

        public o(rxc rxc) {
            this.f9681a = rxc;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Integer num) {
            this.f9681a.t(num.intValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class p implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rxc f9682a;

        public p(rxc rxc) {
            this.f9682a = rxc;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            this.f9682a.u();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MenuVM.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ rxc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(rxc rxc) {
            super(0);
            this.this$0 = rxc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateStrategyIdIfDataReady] pending strategyID=" + this.this$0.f;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rxc(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        j jVar = new j(this);
        this.g = jVar;
        o oVar = new o(this);
        this.h = oVar;
        a aVar = new a(this);
        this.i = aVar;
        p pVar = new p(this);
        xpa xpa = this.c;
        if (xpa != null) {
            this.j = xpa.j(null, "MenuVM/SelectedStrategyID");
            this.k = xpa.j(null, "MenuVM/MenuList");
            this.l = xpa.j(null, "MenuVM/isPartition");
            this.m = xpa.j(null, "MenuVM/DataStatus");
            this.o = xpa.k("MenuVM/AvEffectInfoList", aVar);
            xpa.o("MenuVM/LoadMenu", jVar);
            xpa.o("MenuVM/SelectMenu", oVar);
            this.p = xpa.k("MenuVM/UpdateMenuItem", pVar);
            this.n = xpa.j(null, "MenuVM/UpdateWatermarkCorner");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:114:0x01d4, code lost:
        if (com.oplus.aiunit.vision.bq4.e("feature_is_support_ai_dereflection", r3, 6) == false) goto L_0x020b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x03ba, code lost:
        if (r3 >= r2) goto L_0x03bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x016f, code lost:
        if (com.oplus.aiunit.vision.ps7.o() == false) goto L_0x020b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01a0, code lost:
        if (r3.B(com.meicam.sdk.NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS) == false) goto L_0x01d7;
     */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x01c9  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x020f  */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x03c1  */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x0414  */
    /* JADX WARNING: Removed duplicated region for block: B:241:0x0420  */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x0422  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x044d  */
    /* JADX WARNING: Removed duplicated region for block: B:253:0x045f  */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x024e A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:347:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o(int r20, java.util.List<? extends com.oplus.gallery.framework.abilities.editing.effect.a> r21) {
        /*
        // Method dump skipped, instructions count: 1244
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rxc.o(int, java.util.List):void");
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            han.l(xpa, "OperatingVM/ModifyState", this.s);
        }
        k8i<Boolean> k8i = this.l;
        if (k8i != null) {
            k8i.a(Boolean.valueOf(h96.b.getValue().booleanValue()));
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.f9810a, Dispatchers.getIO(), null, new txc(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            han.p(xpa, "MenuVM/SelectedStrategyID", this.j);
            han.p(xpa, "MenuVM/MenuList", this.k);
            han.p(xpa, "MenuVM/isPartition", this.l);
            han.p(xpa, "MenuVM/DataStatus", this.m);
            han.n(xpa, "MenuVM/AvEffectInfoList", this.i, this.o);
            xpa.b("MenuVM/LoadMenu", this.g);
            xpa.b("MenuVM/SelectMenu", this.h);
            han.p(xpa, "MenuVM/UpdateMenuItem", this.p);
            xpa.h("OperatingVM/ModifyState", this.s);
            han.p(xpa, "MenuVM/UpdateWatermarkCorner", this.n);
        }
    }

    public final void p() {
        kg8.c("MenuVM", 3, new c(this));
        if (this.f == -1 || !q()) {
            kg8.c("MenuVM", 3, new d(this));
        } else {
            v(this.f);
        }
    }

    public final boolean q() {
        jsn jsn;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        mse mse;
        z86 z86;
        xde xde = null;
        xpa xpa = this.c;
        if (xpa == null || (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) == null) {
            jsn = null;
        } else {
            jsn = z86.b;
        }
        if (xpa == null || (mse = (mse) han.b(xpa, "InputArgumentsVM/ParametricDataSource")) == null) {
            z = false;
        } else {
            z = mse.d;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        if (jsn == null) {
            booleanRef.element = false;
            kg8.c("MenuVM", 3, e.INSTANCE);
            if (xpa != null) {
                han.l(xpa, "OperatingVM/ImagePack", this.r);
            }
        }
        if (xpa != null) {
            xde = (xde) han.b(xpa, "OperatingVM/OperatingMemo");
        }
        if (z || ((Boolean) this.q.getValue()).booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (xde != null) {
                z4 = xde.b;
            } else {
                z4 = false;
            }
            if (!z4 || !booleanRef.element) {
                z3 = false;
            } else {
                z3 = true;
            }
        } else {
            z3 = booleanRef.element;
        }
        kg8.c("MenuVM", 3, new f(xde, z, this, z3, booleanRef));
        if (z3) {
            return true;
        }
        kg8.c("MenuVM", 3, g.INSTANCE);
        if (xpa != null) {
            han.l(xpa, "OperatingVM/OperatingMemo", this.t);
        }
        return false;
    }

    public final sl6 r(int i2) {
        qbd qbd;
        xpa xpa = this.c;
        if (!(xpa == null || (qbd = (qbd) han.b(xpa, "MenuVM/MenuList")) == null)) {
            Iterator<T> it = qbd.f8903a.iterator();
            while (it.hasNext()) {
                for (sl6 sl6 : (List) it.next()) {
                    if (sl6.getViewId() == i2) {
                        return sl6;
                    }
                }
            }
        }
        return null;
    }

    public final void t(int i2) {
        Object obj;
        Pair<String, ? extends Drawable> pair;
        String first;
        sl6 r;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(this.d.getResources().getResourceEntryName(i2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        kg8.c("MenuVM", 3, new k(str, i2));
        if (this.f != -1) {
            this.f = i2;
            kg8.H("MenuVM", 3, new l(str, this));
            return;
        }
        v(i2);
        if (i2 == R$id.strategy_watermark_master && (pair = this.u) != null && (first = pair.getFirst()) != null && (r = r(i2)) != null && r.getCornerTipType() == CornerTipType.RESTRICT_WATERMARK) {
            xpa xpa = this.c;
            if (xpa != null) {
                han.e(xpa, "WatermarkEditingVM/RestrictWatermarkCornerId", first);
            }
            r.setCornerTipType(CornerTipType.NONE);
            u();
            this.u = null;
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.f9810a, Dispatchers.getIO(), null, new sxc(null), 2, null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:84:0x0159 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x00fc A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u() {
        /*
        // Method dump skipped, instructions count: 362
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rxc.u():void");
    }

    public final void v(int i2) {
        boolean q2 = q();
        k8i<DataStatus> k8i = this.m;
        if (q2) {
            this.f = -1;
            if (i2 == R$id.strategy_hasselblad_watermark) {
                xpa xpa = this.c;
                if (xpa != null) {
                    han.e(xpa, "WatermarkEditingVM/OperateHasselWatermark", new Object[0]);
                }
            } else {
                k8i<Integer> k8i2 = this.j;
                if (k8i2 != null) {
                    k8i2.a(Integer.valueOf(i2));
                }
            }
            if (k8i != null) {
                k8i.a(DataStatus.READY);
                return;
            }
            return;
        }
        this.f = i2;
        kg8.H("MenuVM", 3, new q(this));
        if (k8i != null) {
            k8i.a(DataStatus.NOT_READY);
        }
    }
}
