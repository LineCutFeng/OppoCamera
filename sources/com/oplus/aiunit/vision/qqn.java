package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.aiunit.vision.d4a;
import com.oplus.aiunit.vision.syn;
import com.oplus.aiunit.vision.wp4;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPosition;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkTextSize;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.tbluniformeditor.plugins.watermark.data.Const;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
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

/* compiled from: WatermarkEditingVM.kt */
@SourceDebugExtension({"SMAP\nWatermarkEditingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkEditingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/WatermarkEditingVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,686:1\n766#2:687\n857#2,2:688\n766#2:690\n857#2,2:691\n1#3:693\n*S KotlinDebug\n*F\n+ 1 WatermarkEditingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/WatermarkEditingVM\n*L\n545#1:687\n545#1:688,2\n565#1:690\n565#1:691,2\n*E\n"})
/* loaded from: classes10.dex */
public final class qqn extends s96 {
    public dy6 f;
    public k8i<RectF> g;
    public k8i<String> h;
    public yde k;
    public k8i<cee> m;
    public final e i = new e(this);
    public final p j = new p(this);
    public final LinkedHashMap l = new LinkedHashMap();
    public final g n = new g(this);
    public final f o = new f(this);
    public final l p = new l(this);
    public final n q = new n(this);
    public final m r = new m(this);
    public final d s = new d(this);
    public final b t = new b(this);
    public final c u = new c(this);

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9120a;

        static {
            int[] iArr = new int[WatermarkPattern.values().length];
            try {
                iArr[WatermarkPattern.PATTERN_PRIVACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9120a = iArr;
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends n67<ko9> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qqn f9121a;

        public c(qqn qqn) {
            this.f9121a = qqn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final ko9 b() {
            jsn jsn;
            boolean z;
            z86 z86;
            qqn qqn = this.f9121a;
            xpa xpa = qqn.c;
            ko9 ko9 = null;
            if (xpa == null || (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) == null) {
                jsn = null;
            } else {
                jsn = z86.b;
            }
            if (jsn != null) {
                return new ko9(jsn.g(), jsn.l());
            }
            xpa xpa2 = qqn.c;
            if (xpa2 != null) {
                ko9 = (ko9) han.b(xpa2, "InputArgumentsVM/HasselWatermarkStatus");
            }
            boolean z2 = true;
            if (ko9 == null || !ko9.b) {
                z = false;
            } else {
                z = true;
            }
            if (ko9 == null || !ko9.f6403a) {
                z2 = false;
            }
            return new ko9(z2, z);
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<upn, RectF> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qqn f9122a;

        public d(qqn qqn) {
            this.f9122a = qqn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final RectF b(upn upn) {
            upn upn2 = upn;
            Intrinsics.checkNotNullParameter(upn2, BusinessConstants.PARAM_ARG);
            return (RectF) this.f9122a.l.get(upn2);
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qqn f9123a;

        public f(qqn qqn) {
            this.f9123a = qqn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            z86 z86;
            jsn jsn;
            boolean z;
            qlc qlc;
            w5f w5f;
            nwn nwn;
            qqn qqn = this.f9123a;
            xpa xpa = qqn.c;
            if (xpa != null) {
                xpa.h("Pipeline/EffectRequest", qqn.t);
            }
            if (xpa != null) {
                z86 = (z86) han.b(xpa, "OperatingVM/ImagePack");
            } else {
                z86 = null;
            }
            if (z86 != null) {
                jsn = z86.b;
            } else {
                jsn = null;
            }
            boolean z2 = true;
            if (jsn == null || !jsn.l()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (xpa == null || (w5f = (w5f) han.b(xpa, "InputArgumentsVM/PhoneInfo")) == null) {
                    w5f = new w5f((String) null, false, false, false, false, 0, 127);
                }
                kg8.H("WatermarkEditingVM", 3, new tqn(jsn));
                if (jsn.g()) {
                    EditingVM editingVM = qqn.f9810a;
                    if (editingVM.b.D(vqn.INSTANCE).component2() != null) {
                        qqn.d(new syn(Const.CMD_WATERMARK_ADD, jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8185), w5f, null, false, 40), OperatingType.RECORD_AND_EFFECT, null, new wqn(z86, jsn, qqn));
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        xqn xqn = xqn.INSTANCE;
                        a0k a0k = editingVM.b;
                        if (a0k.D(xqn).component1().intValue() < 0) {
                            cwc<Bitmap> cwc = syn.n;
                            a0k.f(a0k, syn.a.b(jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191), w5f, z86.f12888a), false, 6);
                            s96.g(qqn, new syn(Const.CMD_WATERMARK_ADD, jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8185), w5f, null, false, 40), OperatingType.ONLY_RECORD, false, null, 12);
                            z86.b = jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8185);
                            if (xpa != null) {
                                han.e(xpa, "MenuVM/UpdateMenuItem", new Object[0]);
                            }
                            qqn.p();
                        }
                    }
                } else {
                    nwn nwn2 = jsn.b;
                    if (nwn2 != null) {
                        nwn = nwn.a(nwn2, WatermarkPattern.PATTERN_FRAME, false, false, false, null, null, null, 0, 0.0d, 0.0d, 2046);
                    } else {
                        nwn = new nwn(WatermarkPattern.PATTERN_FRAME, false, false, false, (WatermarkTextSize) null, (WatermarkPosition) null, (RectF) null, 0, 0.0d, 0.0d, 2046);
                    }
                    jsn a2 = jsn.a(jsn, null, nwn, null, null, null, null, null, null, null, null, null, false, 8189);
                    cwc<Bitmap> cwc2 = syn.n;
                    qqn.d(syn.a.a(a2, w5f, false), OperatingType.RECORD_AND_EFFECT, null, new uqn(z86, a2, qqn));
                }
            } else {
                int i = R$string.picture_editor_text_watermark_hasselblad_limit_toast;
                if (!(xpa == null || (qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem")) == null)) {
                    if ((qlc.Q() & 4) == 4) {
                        z2 = false;
                    }
                    if (z2) {
                        String w = qlc.w();
                        Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                        if (e65.b(w, 0, 6).n()) {
                            i = R$string.picture_editor_text_watermark_super_text_limit_toast;
                        }
                    } else {
                        i = R$string.picture_editor_text_watermark_unknown_params_limit_toast;
                    }
                }
                if (xpa != null) {
                    han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Integer.valueOf(i), null, null, 6));
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends irk<jqi, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qqn f9124a;

        public g(qqn qqn) {
            this.f9124a = qqn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(jqi jqi) {
            int i;
            z86 z86;
            boolean z;
            boolean z2;
            jqi jqi2 = jqi;
            Intrinsics.checkNotNullParameter(jqi2, BusinessConstants.PARAM_ARG);
            qqn qqn = this.f9124a;
            e9a h = qqn.h();
            boolean z3 = false;
            if (h != null) {
                i = h.u();
            } else {
                i = 0;
            }
            Function0<Unit> function0 = jqi2.b;
            if (i > 0) {
                function0.invoke();
            } else {
                xpa xpa = qqn.c;
                if (!(xpa == null || (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) == null)) {
                    jsn jsn = z86.b;
                    if (jsn == null || !jsn.i()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        int i2 = R$id.strategy_watermark;
                        int i3 = jqi2.f6005a;
                        if (i3 == i2 || i3 == R$id.strategy_watermark_master) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            Job unused = BuildersKt__Builders_commonKt.launch$default(qqn, Dispatchers.getMain(), null, new yqn(qqn, xpa, jqi2, jqi2.f6005a, null), 2, null);
                            z3 = true;
                        }
                    }
                    if (!z3) {
                        function0.invoke();
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeWatermarkIfNeed: no watermark";
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function1<Map.Entry<? extends yde, ? extends d4a>, Boolean> {
        public static final i INSTANCE = new i();

        public i() {
            super(1);
        }

        public final Boolean invoke(Map.Entry<? extends yde, ? extends d4a> entry) {
            boolean z;
            Intrinsics.checkNotNullParameter(entry, "it");
            if (entry.getKey() instanceof syn) {
                Object key = entry.getKey();
                Intrinsics.checkNotNull(key, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkRecord");
                if (((syn) key).o()) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<Map.Entry<? extends yde, ? extends d4a>, Boolean> {
        public static final j INSTANCE = new j();

        public j() {
            super(1);
        }

        public final Boolean invoke(Map.Entry<? extends yde, ? extends d4a> entry) {
            boolean z;
            Intrinsics.checkNotNullParameter(entry, "it");
            if (entry.getKey() instanceof syn) {
                Object key = entry.getKey();
                Intrinsics.checkNotNull(key, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkRecord");
                if (!((syn) key).o()) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeWatermarkIfNeed: invalid index = " + this.$index;
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class l extends esk<Boolean, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qqn f9125a;

        public l(qqn qqn) {
            this.f9125a = qqn;
        }

        @Override // com.oplus.aiunit.vision.irk
        public final Object b(Object obj) {
            boolean z;
            Boolean bool = (Boolean) obj;
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = true;
            }
            return Boolean.valueOf(this.f9125a.o(z));
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    @SourceDebugExtension({"SMAP\nWatermarkEditingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkEditingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/WatermarkEditingVM$restoreWatermarkRep$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,686:1\n1#2:687\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class m implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qqn f9126a;

        public m(qqn qqn) {
            this.f9126a = qqn;
        }

        /* JADX WARNING: Removed duplicated region for block: B:54:0x00bf  */
        @Override // com.oplus.aiunit.vision.kui
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object a(java.lang.Object[] r25) {
            /*
            // Method dump skipped, instructions count: 362
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qqn.m.a(java.lang.Object[]):java.lang.Object");
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class n implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qqn f9127a;

        public n(qqn qqn) {
            this.f9127a = qqn;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            String str;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            Object firstOrNull = ArraysKt.firstOrNull(objArr);
            if (firstOrNull instanceof String) {
                str = (String) firstOrNull;
            } else {
                str = null;
            }
            k8i<String> k8i = this.f9127a.h;
            if (k8i != null) {
                k8i.a(str);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkEditingVM$subscribeEffectRequest$1", f = "WatermarkEditingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ qqn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(qqn qqn, Continuation<? super o> continuation) {
            super(2, continuation);
            this.this$0 = qqn;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                qqn qqn = this.this$0;
                xpa xpa = qqn.c;
                if (xpa != null) {
                    xpa.h("Pipeline/EffectRequest", qqn.t);
                }
                qqn qqn2 = this.this$0;
                xpa xpa2 = qqn2.c;
                if (xpa2 != null) {
                    han.l(xpa2, "Pipeline/EffectRequest", qqn2.t);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    @SourceDebugExtension({"SMAP\nWatermarkEditingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkEditingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/WatermarkEditingVM$watermarkRequestValueObserver$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,686:1\n1#2:687\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class p implements d4a.a {

        /* renamed from: a  reason: collision with root package name */
        public final LinkedHashMap f9128a = new LinkedHashMap();
        public final /* synthetic */ qqn b;

        public p(qqn qqn) {
            this.b = qqn;
        }

        /* JADX WARNING: Removed duplicated region for block: B:39:0x00b9  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x00c7  */
        @Override // com.oplus.aiunit.vision.d4a.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void a(java.lang.Object r7, java.lang.String r8) {
            /*
            // Method dump skipped, instructions count: 322
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qqn.p.a(java.lang.Object, java.lang.String):void");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qqn(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
    }

    public final boolean o(boolean z) {
        z86 z86;
        boolean z2;
        this.k = null;
        xpa xpa = this.c;
        if (!(xpa == null || (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) == null)) {
            jsn jsn = z86.b;
            if (jsn == null || !jsn.i()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                kg8.H("WatermarkEditingVM", 3, h.INSTANCE);
                return false;
            }
            EditingVM editingVM = this.f9810a;
            yde component2 = editingVM.b.D(i.INSTANCE).component2();
            a0k a0k = editingVM.b;
            if (component2 != null) {
                if (z) {
                    a0k.H(a0k, component2, false, false, 14);
                } else {
                    ArrayList arrayListOf = CollectionsKt.arrayListOf(component2);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : arrayListOf) {
                        if (!((yde) obj).d) {
                            arrayList.add(obj);
                        }
                    }
                    int i2 = wp4.b.d;
                    a0k.l(a0k, arrayList, b77.a(new wh1(i2, i2)), false, 10);
                }
                this.k = component2;
                k8i<cee> k8i = this.m;
                if (k8i != null) {
                    k8i.a(new cee(component2, "enterSubpage"));
                }
            } else {
                int intValue = a0k.D(j.INSTANCE).component1().intValue();
                if (intValue < 0) {
                    w5f w5f = (w5f) han.b(xpa, "InputArgumentsVM/PhoneInfo");
                    if (w5f == null) {
                        w5f = new w5f((String) null, false, false, false, false, 0, 127);
                    }
                    cwc<Bitmap> cwc = syn.n;
                    syn b2 = syn.a.b(jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191), w5f, z86.f12888a);
                    if (z) {
                        a0k.j(b2, true);
                    } else {
                        ArrayList arrayListOf2 = CollectionsKt.arrayListOf(b2);
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : arrayListOf2) {
                            if (!((syn) obj2).d) {
                                arrayList2.add(obj2);
                            }
                        }
                        int i3 = wp4.b.d;
                        a0k.k(arrayList2, b77.a(new wh1(i3, i3)), true);
                    }
                    k8i<cee> k8i2 = this.m;
                    if (k8i2 != null) {
                        k8i2.a(new cee(b2, "enterSubpage"));
                    }
                } else {
                    kg8.H("WatermarkEditingVM", 3, new k(intValue));
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("WatermarkEditingVM/GetWatermarkDisplayRect", this.s);
            xpa.o("WatermarkEditingVM/RemoveWatermarkIfNeed", this.p);
            xpa.o("WatermarkEditingVM/RestoreWatermarkIfNeed", this.r);
            xpa.o("WatermarkEditingVM/RemoveWatermarkBeforeEnterSubpage", this.n);
            xpa.o("WatermarkEditingVM/OperateHasselWatermark", this.o);
            xpa.o("WatermarkEditingVM/GetCurrentHasselWatermarkStatus", this.u);
            this.h = xpa.k("WatermarkEditingVM/RestrictWatermarkCornerId", this.q);
            this.g = xpa.j(null, "WatermarkEditingVM/PrimaryContentRect");
            han.l(xpa, "Pipeline/EffectRequest", this.i);
            this.m = xpa.j(null, "WatermarkEditingVM/WatermarkRecordForSubpage");
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        syn.n.f3021a.clear();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("WatermarkEditingVM/GetWatermarkDisplayRect", this.s);
            xpa.b("WatermarkEditingVM/RemoveWatermarkIfNeed", this.p);
            xpa.b("WatermarkEditingVM/RestoreWatermarkIfNeed", this.r);
            xpa.b("WatermarkEditingVM/RemoveWatermarkBeforeEnterSubpage", this.n);
            xpa.b("WatermarkEditingVM/OperateHasselWatermark", this.o);
            xpa.b("WatermarkEditingVM/GetCurrentHasselWatermarkStatus", this.u);
            han.n(xpa, "WatermarkEditingVM/RestrictWatermarkCornerId", this.q, this.h);
            han.p(xpa, "WatermarkEditingVM/PrimaryContentRect", this.g);
            han.p(xpa, "WatermarkEditingVM/WatermarkRecordForSubpage", this.m);
            xpa.h("Pipeline/EffectRequest", this.t);
            xpa.h("Pipeline/EffectRequest", this.i);
        }
    }

    public final void p() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new o(this, null), 2, null);
    }

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<dy6, Unit> {
        final /* synthetic */ qqn this$0;

        /* compiled from: WatermarkEditingVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkEditingVM$effectRequestObserver$1$1", f = "WatermarkEditingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ qqn this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(qqn qqn, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = qqn;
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
                    xpa xpa = this.this$0.c;
                    if (xpa != null) {
                        han.e(xpa, "MenuVM/UpdateMenuItem", new Object[0]);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qqn qqn) {
            super(1);
            this.this$0 = qqn;
        }

        public final void invoke(dy6 dy6) {
            Intrinsics.checkNotNullParameter(dy6, "it");
            String e = dy6.b.e();
            AvEffect.k0.f14113a.getClass();
            if (Intrinsics.areEqual(e, AvEffect.k0.b)) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, Dispatchers.getMain(), null, new a(this.this$0, null), 2, null);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(dy6 dy6) {
            invoke(dy6);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkEditingVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<dy6, Unit> {
        final /* synthetic */ qqn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(qqn qqn) {
            super(1);
            this.this$0 = qqn;
        }

        public final void invoke(dy6 dy6) {
            nwn nwn;
            nwn nwn2;
            Intrinsics.checkNotNullParameter(dy6, "it");
            String e = dy6.b.e();
            AvEffect.k0.f14113a.getClass();
            WatermarkPattern watermarkPattern = null;
            if (Intrinsics.areEqual(e, AvEffect.k0.b)) {
                qqn qqn = this.this$0;
                qqn.getClass();
                yde yde = dy6.b;
                syn syn = yde instanceof syn ? (syn) yde : null;
                if (syn != null) {
                    jsn jsn = syn.k;
                    WatermarkPattern watermarkPattern2 = (jsn == null || (nwn2 = jsn.b) == null) ? null : nwn2.f7819a;
                    int i = watermarkPattern2 == null ? -1 : a.f9120a[watermarkPattern2.ordinal()];
                    if (i != 1 && i != 2) {
                        if (!(jsn == null || (nwn = jsn.b) == null)) {
                            watermarkPattern = nwn.f7819a;
                        }
                        boolean b = ssn.b(watermarkPattern);
                        p pVar = qqn.j;
                        d4a d4a = dy6.f3473a;
                        if (b) {
                            d4a.e(Const.KEY_WATERMARK_PRIMARY_RECT, pVar);
                        }
                        if (syn.o()) {
                            d4a.e(Const.KEY_DEST_PRIMARY_SIZE, pVar);
                            d4a.e(Const.KEY_WATERMARK_DISPLAY_RECT, pVar);
                            d4a.e(Const.KEY_WATERMARK_AI_MASTER_IMAGE_DISPLAY_RECT, pVar);
                            d4a.e(Const.KEY_WATERMARK_AI_MASTER_OVERLAY_DISPLAY_RECT, pVar);
                        }
                        qqn.f = dy6;
                        return;
                    }
                    return;
                }
                return;
            }
            k8i<RectF> k8i = this.this$0.g;
            if (k8i != null) {
                k8i.a(null);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(dy6 dy6) {
            invoke(dy6);
            return Unit.INSTANCE;
        }
    }
}
