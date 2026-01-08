package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.unitconversionutil.COUIUnitConversionUtils;
import com.oplus.aiunit.vision.ewi;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.olive.util.OliveSaveSpec;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.R$style;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.common.ui.SuitableSizeG2TextView;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.video.business.output.task.SaveType;
import com.oplus.gallery.videoeditorpage.widget.ResolutionTitleLayout;
import com.oplus.gallery.videoeditorpage.widget.SectionSeekBarTextLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;

/* compiled from: TopActionbarSection.kt */
@SourceDebugExtension({"SMAP\nTopActionbarSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopActionbarSection.kt\ncom/oplus/gallery/videoeditorpage/video/section/TopActionbarSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,598:1\n1#2:599\n1549#3:600\n1620#3,3:601\n1864#3,3:604\n1549#3:607\n1620#3,3:608\n1864#3,3:611\n*S KotlinDebug\n*F\n+ 1 TopActionbarSection.kt\ncom/oplus/gallery/videoeditorpage/video/section/TopActionbarSection\n*L\n427#1:600\n427#1:601,3\n430#1:604,3\n453#1:607\n453#1:608,3\n476#1:611,3\n*E\n"})
/* loaded from: classes11.dex */
public final class ojm extends lv1 implements View.OnClickListener {
    public final Lazy e;
    public View.OnClickListener h;
    public boolean j;
    public boolean k;
    public final SaveType l;
    public final String m;
    public final float n;
    public final brj p;
    public final Lazy t;
    public final Lazy f = LazyKt.lazy(new mjm(this));
    public final Lazy g = LazyKt.lazy(new njm(this));
    public String i = "";
    public final Lazy o = LazyKt.lazy(new akm(this));
    public String q = "";
    public final Lazy r = LazyKt.lazy(qjm.INSTANCE);
    public final Lazy s = LazyKt.lazy(new zjm(this));
    public final Lazy u = LazyKt.lazy(new rjm(this));
    public final List<ewi.a> v = CollectionsKt.emptyList();

    /* compiled from: TopActionbarSection.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isResolutionDialogChanged, saveType changed";
        }
    }

    /* compiled from: TopActionbarSection.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isResolutionDialogChanged, resolution changed";
        }
    }

    /* compiled from: TopActionbarSection.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isResolutionDialogChanged, fps changed";
        }
    }

    /* compiled from: TopActionbarSection.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ ojm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ojm ojm) {
            super(0);
            this.this$0 = ojm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.h().setVisibility(8);
        }
    }

    /* compiled from: TopActionbarSection.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $containerThemeColor;
        final /* synthetic */ ojm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, ojm ojm) {
            super(0);
            this.$containerThemeColor = i;
            this.this$0 = ojm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateDoneStatus], " + this.$containerThemeColor + ", drawableColor= " + this.this$0.j().getDrawableColor();
        }
    }

    /* compiled from: TopActionbarSection.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Pair<Integer, ewi.a> $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Pair<Integer, ewi.a> pair) {
            super(0);
            this.$it = pair;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[updateFpsLayout] defaultProgress: ");
            x63.a(this.$it.getFirst(), sb, ", defaultFpsInfo: ");
            sb.append(this.$it.getSecond());
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ojm(Context context, ViewGroup viewGroup, ch6 ch6, String str) {
        super(context, viewGroup, ch6, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        this.e = LazyKt.lazy(new ljm(viewGroup));
        SaveType saveType = ch6.k;
        Intrinsics.checkNotNullExpressionValue(saveType, "getSaveType(...)");
        this.l = saveType;
        this.m = ch6.t().getNodeResolution();
        this.n = ch6.t().getNodeFps();
        kjm kjm = new Object(ch6, this, context) { // from class: com.oplus.aiunit.vision.kjm

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Object f6352a;
            public final /* synthetic */ Object b;
            public final /* synthetic */ Object c;

            {
                this.f6352a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.vision.bkl
            public final Object get() {
                StringBuilder a2 = xdo.a("getInt key=", (String) this.f6352a, ", value=", (String) this.b, ", exception=");
                a2.append(((NumberFormatException) this.c).toString());
                return a2.toString();
            }

            @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.OnSelectedSegmentChangeListener
            public final void onSelectedSegmentChange(int i, int i2, float f2) {
                SaveType saveType2;
                SaveType saveType3;
                ch6 ch62 = (ch6) this.f6352a;
                ojm ojm = (ojm) this.b;
                Context context2 = (Context) this.c;
                Intrinsics.checkNotNullParameter(ch62, "$editorEngine");
                Intrinsics.checkNotNullParameter(ojm, "this$0");
                Intrinsics.checkNotNullParameter(context2, "$context");
                if (i2 == 0 && ch62.k != (saveType3 = SaveType.VIDEO)) {
                    ch62.k = saveType3;
                    ojm.t();
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    ojm.p.e(gg8.b(new Object[]{ojm.q}, 1, ojm.n(R$string.videoeditor_video_description), "format(...)"));
                    ojm.s();
                    ojm.r();
                } else if (i2 == 1 && ch62.k != (saveType2 = SaveType.OLIVE)) {
                    ch62.k = saveType2;
                    ojm.t();
                    int f3 = bq4.f("video_editor_olive_save_max_duration", 0);
                    String quantityString = context2.getResources().getQuantityString(R$plurals.common_second_count_short, f3, Integer.valueOf(f3));
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    ojm.p.e(gg8.b(new Object[]{quantityString}, 1, ojm.n(R$string.videoeditor_olive_description), "format(...)"));
                    ojm.s();
                    ojm.r();
                }
            }
        };
        tjm tjm = new tjm(ch6, this);
        sjm sjm = new sjm(ch6, this);
        brj brj = new brj(context, m());
        brj.c = kjm;
        brj.d = tjm;
        brj.e = sjm;
        this.p = brj;
        this.t = LazyKt.lazy(new ckm(ch6, this));
    }

    @Override // com.oplus.aiunit.vision.lv1
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (bVar.b()) {
            this.p.f();
        }
    }

    @Override // com.oplus.aiunit.vision.lv1
    public final void b() {
        boolean z;
        boolean z2;
        Integer num;
        ewi.a second;
        n7h.f7473a.getClass();
        int size = n7h.b().size();
        Integer num2 = null;
        int i = 0;
        ch6 ch6 = this.c;
        boolean z3 = true;
        if (size > 1) {
            this.j = true;
        } else if (n7h.b().size() == 1) {
            MeicamTimeline t = ch6.t();
            o7h o7h = (o7h) CollectionsKt.first((List<? extends Object>) n7h.b());
            if (o7h.d == 1) {
                this.j = true;
                kg8.s("TopActionbarSection", 3, null, ujm.INSTANCE, 4);
            } else {
                String str = o7h.f9582a;
                if (str == null || str.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    this.j = true;
                    kg8.s("TopActionbarSection", 3, null, vjm.INSTANCE, 4);
                } else {
                    tgn a2 = tgn.e.a();
                    Intrinsics.checkNotNull(str);
                    egn e2 = a2.e(str);
                    if (e2 == null) {
                        this.j = true;
                        kg8.s("TopActionbarSection", 3, null, new wjm(str), 4);
                    } else {
                        int x = tgc.x(e2.g);
                        Pair<Integer, ewi.a> k = k(t.getSrcFileFps());
                        if (k == null || (second = k.getSecond()) == null) {
                            num = null;
                        } else {
                            num = Integer.valueOf(second.c);
                        }
                        if (num != null && x == num.intValue()) {
                            Size z4 = ch6.z();
                            dfi ratioOption = t.getRatioOption();
                            String nodeResolution = t.getNodeResolution();
                            Intrinsics.checkNotNullExpressionValue(nodeResolution, "getNodeResolution(...)");
                            Size d2 = ewi.d(z4, ratioOption, nodeResolution);
                            if (!(e2.h == d2.getWidth() && e2.i == d2.getHeight())) {
                                this.j = true;
                                kg8.c("TopActionbarSection", 3, new yjm(e2, d2));
                            }
                        } else {
                            this.j = true;
                            kg8.s("TopActionbarSection", 3, null, new xjm(x, num), 4);
                        }
                    }
                }
            }
            String str2 = this.d;
            if (str2 != null && Intrinsics.areEqual("gallery_export_olive", str2)) {
                this.j = true;
            }
        }
        int dimensionPixelOffset = this.f6931a.getResources().getDimensionPixelOffset(R$dimen.editor_button_icon_click_padding);
        COUIButton j = j();
        j.post(new vri(4, j, new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset)));
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((COUIButton) value).setOnClickListener(this);
        j().setOnClickListener(this);
        m().setOnClickListener(this);
        SaveType saveType = ch6.k;
        SaveType saveType2 = SaveType.OLIVE;
        brj brj = this.p;
        if (saveType == saveType2) {
            kg8.c("TopActionbarSection", 3, pjm.INSTANCE);
            brj.d().selectSegmentAt(1);
        }
        String nodeResolution2 = ch6.t().getNodeResolution();
        if (nodeResolution2 == null) {
            nodeResolution2 = "1080p";
        }
        if (!l().isEmpty()) {
            String str3 = ((ewi.b) CollectionsKt.last((List<? extends Object>) l())).c;
            String[] strArr = ewi.f3872a;
            Intrinsics.checkNotNullParameter(nodeResolution2, "currentResolution");
            Intrinsics.checkNotNullParameter(str3, "maxResolution");
            String[] strArr2 = ewi.f3872a;
            Integer valueOf = Integer.valueOf(ArraysKt___ArraysKt.indexOf((String[]) ((Serializable[]) strArr2), nodeResolution2));
            if (valueOf.intValue() >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                valueOf = null;
            }
            if (valueOf != null) {
                int intValue = valueOf.intValue();
                Integer valueOf2 = Integer.valueOf(ArraysKt___ArraysKt.indexOf((String[]) ((Serializable[]) strArr2), str3));
                if (valueOf2.intValue() < 0) {
                    z3 = false;
                }
                if (z3) {
                    num2 = valueOf2;
                }
                if (num2 != null) {
                    if (intValue > num2.intValue()) {
                        nodeResolution2 = str3;
                    }
                    str3 = nodeResolution2;
                } else {
                    kg8.H("ResolutionUtil", 3, gwi.INSTANCE);
                }
            } else {
                kg8.H("ResolutionUtil", 3, fwi.INSTANCE);
            }
            List<ewi.b> l = l();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(l, 10));
            for (ewi.b bVar : l) {
                arrayList.add(bVar.b);
            }
            int size2 = l().size();
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = size2 / 2;
            for (Object obj : l()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((ewi.b) obj).b, str3)) {
                    intRef.element = i;
                }
                i = i2;
            }
            ewi.b bVar2 = l().get(intRef.element);
            kg8.c("TopActionbarSection", 3, new bkm(size2, intRef));
            brj.c().setMax(size2 - 1);
            Intrinsics.checkNotNullParameter(arrayList, "textList");
            Object value2 = brj.l.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((SectionSeekBarTextLayout) value2).setTextList(arrayList);
            brj.c().setProgress(intRef.element);
            String n = n(bVar2.d);
            Intrinsics.checkNotNullParameter(n, "description");
            Object value3 = brj.j.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ((SuitableSizeG2TextView) value3).setText(n);
            String str4 = bVar2.b;
            this.i = str4;
            ch6.t().setNodeResolution(str4);
        }
        s();
        t();
        q();
        r();
    }

    public final RelativeLayout h() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RelativeLayout) value;
    }

    public final List<ewi.a> i() {
        if (this.c.k == SaveType.OLIVE) {
            return (List) this.u.getValue();
        }
        return (List) this.t.getValue();
    }

    public final COUIButton j() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUIButton) value;
    }

    public final Pair<Integer, ewi.a> k(int i) {
        if (i().isEmpty()) {
            return null;
        }
        int lastIndex = CollectionsKt.getLastIndex(i());
        Iterator<T> it = i().iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int i4 = ((ewi.a) next).c;
            if (i > i4) {
                i2 = i3;
            } else if (i2 == 0) {
                lastIndex = 0;
            } else {
                int i5 = i2 - 1;
                if (i4 - i > i - i().get(i5).c) {
                    lastIndex = i5;
                } else {
                    lastIndex = i2;
                }
            }
        }
        return new Pair<>(Integer.valueOf(lastIndex), i().get(lastIndex));
    }

    public final List<ewi.b> l() {
        return (List) this.s.getValue();
    }

    public final ResolutionTitleLayout m() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ResolutionTitleLayout) value;
    }

    public final String n(int i) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(this.f6931a.getResources().getString(i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = "";
        }
        return (String) obj;
    }

    public final boolean o() {
        int i;
        ewi.a second;
        ch6 ch6 = this.c;
        if (this.l != ch6.k) {
            kg8.c("TopActionbarSection", 3, a.INSTANCE);
            return true;
        } else if (!Intrinsics.areEqual(this.m, ch6.t().getNodeResolution())) {
            kg8.c("TopActionbarSection", 3, b.INSTANCE);
            return true;
        } else {
            Pair<Integer, ewi.a> k = k((int) this.n);
            if (k == null || (second = k.getSecond()) == null) {
                i = 0;
            } else {
                i = second.c;
            }
            if (Math.abs(i - ((int) ch6.t().getNodeFps())) <= 1) {
                return false;
            }
            kg8.c("TopActionbarSection", 3, c.INSTANCE);
            return true;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        View findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        View.OnClickListener onClickListener = this.h;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        if (view.getId() == R$id.ll_action_bar_adjust && !hel.c("resolution_title")) {
            q();
            brj brj = this.p;
            if (brj.r <= 0 || System.currentTimeMillis() - brj.r >= 500) {
                AlertDialog alertDialog = brj.f;
                if (alertDialog == null || !alertDialog.isShowing()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    kg8.c("SelectResolutionDialog", 3, irj.INSTANCE);
                } else {
                    kg8.c("SelectResolutionDialog", 3, jrj.INSTANCE);
                    brj.b.setTitleSelected(true);
                    if (brj.f == null || brj.g == null) {
                        kg8.c("SelectResolutionDialog", 3, crj.INSTANCE);
                        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(brj.f2486a, R$style.ResolutionTypeDialogStyle);
                        cOUIAlertDialogBuilder.setView(brj.a());
                        cOUIAlertDialogBuilder.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.arj
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                brj brj2 = brj.this;
                                Intrinsics.checkNotNullParameter(brj2, "this$0");
                                brj2.b.setTitleSelected(false);
                                brj2.r = System.currentTimeMillis();
                            }
                        });
                        cOUIAlertDialogBuilder.setWindowAnimStyle(com.support.dialog.R$style.Animation_COUI_Dialog_Alpha);
                        AlertDialog create = cOUIAlertDialogBuilder.create();
                        Window window = create.getWindow();
                        if (window != null) {
                            window.getDecorView().setSystemUiVisibility(5892);
                            window.addFlags(32);
                            window.addFlags(262144);
                        }
                        brj.f = create;
                        brj.f();
                        brj.g = cOUIAlertDialogBuilder;
                    }
                    AlertDialog alertDialog2 = brj.f;
                    if (alertDialog2 != null) {
                        alertDialog2.show();
                    }
                    COUIAlertDialogBuilder cOUIAlertDialogBuilder2 = brj.g;
                    if (cOUIAlertDialogBuilder2 != null) {
                        cOUIAlertDialogBuilder2.updateViewAfterShown();
                    }
                    AlertDialog alertDialog3 = brj.f;
                    if (!(alertDialog3 == null || (findViewById = alertDialog3.findViewById(com.support.dialog.R$id.custom)) == null)) {
                        findViewById.setPadding(0, 0, 0, 0);
                    }
                }
            } else {
                kg8.c("SelectResolutionDialog", 3, hrj.INSTANCE);
            }
            VideoEditorTrackerHelper.b("7", VideoEditorTrackerHelper.MenuLevelType.FIRST_LEVEL);
        }
    }

    public final void p(boolean z) {
        if (!z) {
            h().setAlpha(0.0f);
            h().setVisibility(0);
            HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> hashMap = cz0.f3051a;
            cz0.c(h(), z, false);
            return;
        }
        HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> hashMap2 = cz0.f3051a;
        cz0.d(h(), z, false);
        cz0.a(new d(this));
    }

    public final void q() {
        boolean z;
        float f2;
        Object obj;
        ch6 ch6 = this.c;
        MeicamTimeline t = ch6.t();
        String nodeResolution = t.getNodeResolution();
        if (nodeResolution == null) {
            nodeResolution = "1080p";
        }
        Size d2 = ewi.d(ch6.z(), t.getRatioOption(), nodeResolution);
        Float valueOf = Float.valueOf(t.getNodeFps());
        if (valueOf.floatValue() > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            valueOf = null;
        }
        if (valueOf != null) {
            f2 = valueOf.floatValue();
        } else {
            f2 = 30.0f;
        }
        long C = ch6.C();
        OliveSaveSpec.MeicamBitrateLevel meicamBitrateLevel = OliveSaveSpec.MeicamBitrateLevel.HIGH;
        Intrinsics.checkNotNullParameter(d2, "resolution");
        Intrinsics.checkNotNullParameter(meicamBitrateLevel, "bitrateLevel");
        double d3 = ((double) C) / ((double) 1000000);
        double a2 = OliveSaveSpec.a((double) d2.getWidth(), (double) d2.getHeight(), f2, meicamBitrateLevel) * d3;
        kg8.c("OliveSaveSpec", 3, new com.oplus.gallery.basebiz.olive.util.a(C, d2, f2, d3, a2));
        long j = (long) (a2 / ((double) 8));
        Context context = this.f6931a;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(new COUIUnitConversionUtils(context).getUnitValue(j));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.s("SaveUtils", 3, null, new vcj(r5), 4);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = "";
        }
        this.q = (String) obj;
        SaveType saveType = ch6.k;
        SaveType saveType2 = SaveType.OLIVE;
        brj brj = this.p;
        if (saveType == saveType2) {
            int f3 = bq4.f("video_editor_olive_save_max_duration", 0);
            String quantityString = context.getResources().getQuantityString(R$plurals.common_second_count_short, f3, Integer.valueOf(f3));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(n(R$string.videoeditor_olive_description), Arrays.copyOf(new Object[]{quantityString}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            brj.e(format);
            return;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String format2 = String.format(n(R$string.videoeditor_video_description), Arrays.copyOf(new Object[]{this.q}, 1));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        brj.e(format2);
    }

    public final void r() {
        float f2;
        COUIButton j = j();
        if (this.j || this.k || o()) {
            f2 = 1.0f;
        } else {
            f2 = 0.3f;
        }
        j.setAlpha(f2);
        int a2 = e0m.a(this.f6931a);
        kg8.c("TopActionbarSection", 3, new e(a2, this));
        j().setDrawableColor(a2);
    }

    public final void s() {
        boolean z;
        int i;
        ch6 ch6 = this.c;
        Float valueOf = Float.valueOf(ch6.t().getNodeFps());
        if (valueOf.floatValue() > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            valueOf = null;
        }
        if (valueOf != null) {
            i = (int) valueOf.floatValue();
        } else {
            i = 30;
        }
        if (!i().isEmpty()) {
            int coerceAtMost = RangesKt.coerceAtMost(i, ((ewi.a) CollectionsKt.last((List<? extends Object>) i())).c);
            List<ewi.a> i2 = i();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(i2, 10));
            for (ewi.a aVar : i2) {
                arrayList.add(aVar.b);
            }
            Pair<Integer, ewi.a> k = k(coerceAtMost);
            if (k != null) {
                kg8.c("TopActionbarSection", 3, new f(k));
                int lastIndex = CollectionsKt.getLastIndex(i());
                brj brj = this.p;
                brj.b().setMax(lastIndex);
                Intrinsics.checkNotNullParameter(arrayList, "textList");
                Object value = brj.p.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((SectionSeekBarTextLayout) value).setTextList(arrayList);
                brj.b().setProgress(k.getFirst().intValue());
                String n = n(k.getSecond().d);
                Intrinsics.checkNotNullParameter(n, "description");
                Object value2 = brj.n.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                ((SuitableSizeG2TextView) value2).setText(n);
                ch6.t().setNodeFps((float) k.getSecond().c);
            }
        }
    }

    public final void t() {
        if (this.c.k == SaveType.OLIVE) {
            m().setTitle(n(R$string.videoeditor_text_olive));
        } else {
            m().setTitle(this.i);
        }
    }
}
