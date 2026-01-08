package com.oplus.gallery.videoeditorpage.video.business.speeder;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.heytap.usercenter.accountsdk.tools.UCStatisticsHelper;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.cz0;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.e0m;
import com.oplus.aiunit.vision.enj;
import com.oplus.aiunit.vision.h3l;
import com.oplus.aiunit.vision.i9a;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.jch;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mr6;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.nr6;
import com.oplus.aiunit.vision.okn;
import com.oplus.aiunit.vision.or6;
import com.oplus.aiunit.vision.pr6;
import com.oplus.aiunit.vision.q89;
import com.oplus.aiunit.vision.qr6;
import com.oplus.aiunit.vision.rr6;
import com.oplus.aiunit.vision.spa;
import com.oplus.aiunit.vision.sr6;
import com.oplus.aiunit.vision.tr6;
import com.oplus.aiunit.vision.ur6;
import com.oplus.aiunit.vision.vr6;
import com.oplus.aiunit.vision.wr6;
import com.oplus.aiunit.vision.x3l;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.xr6;
import com.oplus.aiunit.vision.y3l;
import com.oplus.aiunit.vision.yr6;
import com.oplus.aiunit.vision.zj2;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.params.SpeederMode;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.oplus.gallery.videoeditorpage.widget.ruleview.RuleView;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorSpeederUIController.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/speeder/EditorSpeederUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorTrackBaseUIController;", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorSpeederUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSpeederUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/speeder/EditorSpeederUIController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,373:1\n1#2:374\n*E\n"})
/* loaded from: classes11.dex */
public final class EditorSpeederUIController extends EditorTrackBaseUIController<Object> {
    public final Lazy A;
    public final Lazy B = LazyKt.lazy(new xr6(this));
    public final Lazy C = LazyKt.lazy(new vr6(this));
    public final Lazy D = LazyKt.lazy(new ur6(this));
    public final Lazy E = LazyKt.lazy(new tr6(this));
    public final Lazy F = LazyKt.lazy(new qr6(this));
    public final Lazy G = LazyKt.lazy(new sr6(this));
    public final Lazy H = LazyKt.lazy(new or6(this));
    public final Lazy O = LazyKt.lazy(new pr6(this));
    public final Lazy P = LazyKt.lazy(new nr6(this));
    public ipa Q;
    public final wr6 R;
    public final List<i9a> z;

    /* compiled from: EditorSpeederUIController.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function1<Double, Unit> {
        final /* synthetic */ EditorSpeederUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorSpeederUIController editorSpeederUIController) {
            super(1);
            this.this$0 = editorSpeederUIController;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Double d) {
            invoke(d);
            return Unit.INSTANCE;
        }

        public final void invoke(Double d) {
            float doubleValue = (float) d.doubleValue();
            int i = RuleView.l;
            ((RuleView) this.this$0.B.getValue()).f(doubleValue, false);
        }
    }

    /* compiled from: EditorSpeederUIController.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function1<Double, Unit> {
        final /* synthetic */ EditorSpeederUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(EditorSpeederUIController editorSpeederUIController) {
            super(1);
            this.this$0 = editorSpeederUIController;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Double d) {
            invoke(d);
            return Unit.INSTANCE;
        }

        /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: float : 0x0013: CAST (r4v1 float A[REMOVE]) = (float) (wrap: double : 0x000f: INVOKE  (r1v0 double A[REMOVE]) = (r4v0 java.lang.Double) type: VIRTUAL call: java.lang.Double.doubleValue():double)), ('x' char)] */
        public final void invoke(Double d) {
            StringBuilder sb = new StringBuilder();
            sb.append((float) d.doubleValue());
            sb.append('x');
            ((TextView) this.this$0.C.getValue()).setText(sb.toString());
        }
    }

    /* compiled from: EditorSpeederUIController.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ EditorSpeederUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EditorSpeederUIController editorSpeederUIController) {
            super(1);
            this.this$0 = editorSpeederUIController;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                this.this$0.p0().setTextColor(this.this$0.c.getColor(R$color.videoeditor_speed_tv_unselect_color));
                TextView o0 = this.this$0.o0();
                Context context = this.this$0.c;
                Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p$s-1658275913(...)");
                o0.setTextColor(e0m.a(context));
                ((View) this.this$0.O.getValue()).setVisibility(0);
                ((View) this.this$0.G.getValue()).setVisibility(8);
                this.this$0.o0().setTypeface(Typeface.create(COUIChangeTextUtil.MEDIUM_FONT, 0));
                this.this$0.p0().setTypeface(Typeface.create("sans-serif-regular", 0));
                VideoEditorTrackerHelper.b("107", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
                return;
            }
            this.this$0.o0().setTextColor(this.this$0.c.getColor(R$color.videoeditor_speed_tv_unselect_color));
            TextView p0 = this.this$0.p0();
            Context context2 = this.this$0.c;
            Intrinsics.checkNotNullExpressionValue(context2, "access$getMContext$p$s-1658275913(...)");
            p0.setTextColor(e0m.a(context2));
            ((View) this.this$0.O.getValue()).setVisibility(8);
            ((View) this.this$0.G.getValue()).setVisibility(0);
            this.this$0.o0().setTypeface(Typeface.create("sans-serif-regular", 0));
            this.this$0.p0().setTypeface(Typeface.create(COUIChangeTextUtil.MEDIUM_FONT, 0));
            VideoEditorTrackerHelper.b(UCStatisticsHelper.LOG_TAG_106, VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
        }
    }

    /* compiled from: EditorSpeederUIController.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ EditorSpeederUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(EditorSpeederUIController editorSpeederUIController) {
            super(1);
            this.this$0 = editorSpeederUIController;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            CurveSpeedRecyclerViewAdapter curveSpeedRecyclerViewAdapter = (CurveSpeedRecyclerViewAdapter) this.this$0.H.getValue();
            EditorSpeederUIController editorSpeederUIController = this.this$0;
            int z = curveSpeedRecyclerViewAdapter.z();
            if (num == null || z != num.intValue()) {
                Intrinsics.checkNotNull(num);
                int intValue = num.intValue();
                int z2 = curveSpeedRecyclerViewAdapter.z();
                boolean z3 = true;
                if (z2 != intValue) {
                    List<x3l> list = curveSpeedRecyclerViewAdapter.b;
                    if (z2 >= 0 && z2 < list.size()) {
                        list.get(z2).f = false;
                    }
                    if (intValue >= 0 && intValue < list.size()) {
                        list.get(intValue).f = true;
                    }
                    curveSpeedRecyclerViewAdapter.notifyDataSetChanged();
                }
                int itemCount = curveSpeedRecyclerViewAdapter.getItemCount();
                int intValue2 = num.intValue();
                if (intValue2 < 0 || intValue2 >= itemCount) {
                    z3 = false;
                }
                if (!z3) {
                    num = 0;
                }
                ((RecyclerView) editorSpeederUIController.F.getValue()).scrollToPosition(num.intValue());
            }
        }
    }

    /* compiled from: EditorSpeederUIController.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ ImageView $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ImageView imageView) {
            super(1);
            this.$this_apply = imageView;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            ImageView imageView = this.$this_apply;
            Intrinsics.checkNotNull(bool);
            imageView.setEnabled(bool.booleanValue());
        }
    }

    /* compiled from: EditorSpeederUIController.kt */
    /* loaded from: classes11.dex */
    public static final class f implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15800a;

        public f(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15800a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15800a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15800a;
        }

        public final int hashCode() {
            return this.f15800a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15800a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorSpeederUIController(Context context, EditorControlView editorControlView, mr6 mr6, jge jge, igm igm, List list) {
        super(context, editorControlView, mr6, igm);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "rootView");
        Intrinsics.checkNotNullParameter(mr6, "editorSpeederState");
        Intrinsics.checkNotNullParameter(jge, "operationSaveHelper");
        Intrinsics.checkNotNullParameter(igm, "timelineViewModel");
        this.z = list;
        this.A = LazyKt.lazy(new yr6(this, jge, mr6));
        ch6 ch6 = mr6.f;
        ipa ipa = null;
        if (ch6 != null) {
            MeicamTimeline t = ch6.t();
            Intrinsics.checkNotNullExpressionValue(t, "getCurrentTimeline(...)");
            int i = 0;
            spa videoTrack = t.getVideoTrack(0);
            if (videoTrack != null) {
                long B = ch6.B();
                int size = videoTrack.s().size();
                long j = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    ipa ipa2 = videoTrack.s().get(i);
                    j += ipa2.getDuration();
                    if (B < j) {
                        ipa = ipa2;
                        break;
                    }
                    i++;
                }
            } else {
                kg8.l("EditorTrackBaseUIController", 3, "[getPlayingVideoClip] video track is null", null);
            }
        }
        this.Q = ipa;
        this.R = new wr6(this, igm);
    }

    public static final View n0(EditorSpeederUIController editorSpeederUIController, int i) {
        View findViewById = editorSpeederUIController.j.findViewById(i);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        return findViewById;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.ebe
    public final void A(int i, ScrollMode scrollMode, boolean z) {
        ClipViewWrapper o;
        d6a d6a;
        Intrinsics.checkNotNullParameter(scrollMode, RequestParamConstant.RSP_KEY_MODE);
        super.A(i, scrollMode, z);
        igm igm = this.w;
        if (igm != null && (o = igm.o(0, xmm.c((long) i))) != null) {
            Intrinsics.checkNotNull(o);
            nc3 relativeData = o.getRelativeData();
            ipa ipa = null;
            if (relativeData != null) {
                d6a = relativeData.i;
            } else {
                d6a = null;
            }
            if (d6a instanceof ipa) {
                ipa = (ipa) d6a;
            }
            if (ipa != null && !Intrinsics.areEqual(ipa, this.Q)) {
                r0(ipa);
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
        return R$layout.videoeditor_speeder_menu_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void L() {
        ImageView imageView = this.n;
        if (imageView != null) {
            cz0.c(imageView, false, true);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        igm igm;
        super.O();
        Lazy lazy = this.B;
        ((RuleView) lazy.getValue()).setSpecialGradations(CollectionsKt.listOf((Object[]) new h3l[]{new h3l(0.1f), new h3l(0.5f)}));
        ((RuleView) lazy.getValue()).setRuleChangedListener(this.R);
        Context context = this.c;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        Intrinsics.checkNotNullParameter(context, "context");
        ((RuleView) lazy.getValue()).setGradationGapRules(CollectionsKt.listOf((Object[]) new q89[]{new q89(0.1f, 1.0f, okn.a(context, 12.0f)), new q89(1.0f, 4.0f, okn.a(context, 8.0f))}));
        o0().setOnClickListener(new jch(this, 1));
        p0().setOnClickListener(new enj(this, 4));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.c, 0, false);
        Lazy lazy2 = this.F;
        ((RecyclerView) lazy2.getValue()).setLayoutManager(linearLayoutManager);
        Lazy lazy3 = this.H;
        ((RecyclerView) lazy2.getValue()).setAdapter((CurveSpeedRecyclerViewAdapter) lazy3.getValue());
        ((RecyclerView) lazy2.getValue()).setOverScrollMode(2);
        ((CurveSpeedRecyclerViewAdapter) lazy3.getValue()).c = new rr6(this);
        q0().j.observe(this, new f(new a(this)));
        q0().k.observe(this, new f(new b(this)));
        q0().l.observe(this, new f(new c(this)));
        q0().m.observe(this, new f(new d(this)));
        ImageView imageView = this.n;
        if (imageView != null) {
            q0().i.observe(this, new f(new e(imageView)));
            imageView.setOnClickListener(new zj2(this, 3));
        }
        ImageView imageView2 = this.n;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        ch6 ch6 = this.e.f;
        if (ch6 != null && (igm = this.w) != null) {
            igm.I(ch6.B(), ClipSelectType.WEAK, false);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void P() {
        ((CurveSpeedRecyclerViewAdapter) this.H.getValue()).c = null;
        ((RuleView) this.B.getValue()).setRuleChangedListener(null);
        super.P();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int Q() {
        return R$id.menu_container;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int T() {
        return R$string.videoeditor_change_speed;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final boolean U() {
        return true;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final boolean c0() {
        if (q0().f.size() > 1) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void e0() {
        super.e0();
        ipa ipa = this.Q;
        if (ipa != null) {
            EditorSpeederVM q0 = q0();
            y3l F = ipa.F();
            Intrinsics.checkNotNullExpressionValue(F, "getSpeederParams(...)");
            q0.A(ipa, F, true);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.aiunit.vision.e6a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l(com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper r5, com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType r6) {
        /*
            r4 = this;
            java.lang.String r0 = "selectType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r0 = 0
            if (r5 == 0) goto L_0x000d
            com.oplus.aiunit.vision.nc3 r5 = r5.getRelativeData()
            goto L_0x000e
        L_0x000d:
            r5 = r0
        L_0x000e:
            com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType r1 = com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType.STRONG
            r2 = 1
            r3 = 0
            if (r6 != r1) goto L_0x0016
            r6 = r2
            goto L_0x0017
        L_0x0016:
            r6 = r3
        L_0x0017:
            if (r5 == 0) goto L_0x002e
            if (r6 == 0) goto L_0x0024
            com.oplus.aiunit.vision.ipa r6 = r4.Q
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r6 != 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r2 = r3
        L_0x0025:
            if (r2 == 0) goto L_0x0028
            goto L_0x0029
        L_0x0028:
            r5 = r0
        L_0x0029:
            if (r5 == 0) goto L_0x002e
            com.oplus.aiunit.vision.d6a r5 = r5.i
            goto L_0x002f
        L_0x002e:
            r5 = r0
        L_0x002f:
            boolean r6 = r5 instanceof com.oplus.aiunit.vision.ipa
            if (r6 == 0) goto L_0x0036
            r0 = r5
            com.oplus.aiunit.vision.ipa r0 = (com.oplus.aiunit.vision.ipa) r0
        L_0x0036:
            if (r0 == 0) goto L_0x003b
            r4.r0(r0)
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederUIController.l(com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper, com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType):void");
    }

    public final TextView o0() {
        return (TextView) this.E.getValue();
    }

    public final TextView p0() {
        return (TextView) this.D.getValue();
    }

    public final EditorSpeederVM q0() {
        return (EditorSpeederVM) this.A.getValue();
    }

    public final void r0(ipa ipa) {
        boolean z;
        this.Q = ipa;
        EditorSpeederVM q0 = q0();
        double speed = ipa.getSpeed();
        MutableLiveData<Double> mutableLiveData = q0.j;
        if (!Intrinsics.areEqual(mutableLiveData.getValue(), speed)) {
            mutableLiveData.setValue(Double.valueOf(speed));
        }
        q0().H(ipa.getSpeed());
        y3l F = ipa.F();
        Intrinsics.checkNotNullExpressionValue(F, "getSpeederParams(...)");
        if (SpeederMode.SPEEDER_CURVE == F.e) {
            z = true;
        } else {
            z = false;
        }
        int B = q0().B(ipa.F().b);
        MutableLiveData<Integer> mutableLiveData2 = q0().m;
        Integer value = mutableLiveData2.getValue();
        if (value == null || value.intValue() != B) {
            mutableLiveData2.setValue(Integer.valueOf(B));
        }
        q0().I(z);
    }
}
