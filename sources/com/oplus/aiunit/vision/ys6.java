package com.oplus.aiunit.vision;

import android.app.Dialog;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.pf6;
import com.oplus.aiunit.vision.rg6;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.MeicamCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.caption.CaptionDialogState;
import com.oplus.gallery.videoeditorpage.video.business.caption.CaptionInputDialogFragment;
import com.oplus.gallery.videoeditorpage.video.business.caption.EditorSubCaptionUIController;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.ViewPagerAdapter;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSubCaptionState.kt */
/* loaded from: classes11.dex */
public final class ys6 extends du6<EditorSubCaptionUIController> implements l13 {
    public final Function1<BaseCaption, Unit> A;
    public CaptionInputDialogFragment B;
    public BaseCaption w;
    public final int x;
    public final boolean y;
    public final pf6 z;

    /* compiled from: EditorSubCaptionState.kt */
    /* loaded from: classes11.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12693a;

        static {
            int[] iArr = new int[CaptionDialogState.values().length];
            try {
                iArr[CaptionDialogState.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CaptionDialogState.DISMISSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12693a = iArr;
        }
    }

    /* compiled from: EditorSubCaptionState.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "inputCaptionDialog is null, cannot dismiss";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ys6(Context context, EditorControlView editorControlView, WeakReference weakReference, BaseCaption baseCaption, int i, boolean z, pf6 pf6, pf6.a aVar) {
        super("EditorSubCaptionState", context, editorControlView, weakReference);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        Intrinsics.checkNotNullParameter(aVar, "captionChangedCallback");
        this.w = baseCaption;
        this.x = i;
        this.y = z;
        this.z = pf6;
        this.A = aVar;
    }

    @Override // com.oplus.aiunit.vision.l13
    public final void A() {
        BaseCaption baseCaption = this.w;
        if (baseCaption != null) {
            this.f.m0(baseCaption.getInTime(), baseCaption.getOutTime());
        }
    }

    @Override // com.oplus.aiunit.vision.du6
    public final int E0() {
        return 4;
    }

    @Override // com.oplus.aiunit.vision.l13
    public final void K() {
        b1();
    }

    @Override // com.oplus.aiunit.vision.du6
    public final rg6 M0() {
        return rg6.a.a(EditorTrackScene.CAPTION);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void P() {
        super.P();
        a1();
        MeicamCaption meicamCaption = null;
        this.B = null;
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        CaptionInputDialogFragment captionInputDialogFragment = new CaptionInputDialogFragment(context, this, this.y);
        BaseCaption baseCaption = this.w;
        if (baseCaption instanceof MeicamCaption) {
            meicamCaption = (MeicamCaption) baseCaption;
        }
        captionInputDialogFragment.h = meicamCaption;
        ViewPagerAdapter viewPagerAdapter = captionInputDialogFragment.n;
        if (viewPagerAdapter != null) {
            viewPagerAdapter.f = meicamCaption;
        }
        this.B = captionInputDialogFragment;
        CaptionInputDialogFragment.a aVar = captionInputDialogFragment.q;
        if (aVar == null) {
            aVar = new CaptionInputDialogFragment.a();
        }
        captionInputDialogFragment.q = aVar;
        Context context2 = captionInputDialogFragment.e;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        captionInputDialogFragment.show(((FragmentActivity) context2).getSupportFragmentManager(), "CaptionInputDialogFragment");
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorBaseUIController Q() {
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
        return new EditorSubCaptionUIController(context, editorControlView, this);
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final void R() {
        a1();
        super.R();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        return PageLevelEnum.PAGE_LEVEL_SECOND;
    }

    public final void a1() {
        Unit unit;
        boolean z;
        CaptionInputDialogFragment captionInputDialogFragment = this.B;
        if (captionInputDialogFragment != null) {
            Dialog dialog = captionInputDialogFragment.getDialog();
            if (dialog != null) {
                z = dialog.isShowing();
            } else {
                z = false;
            }
            if (z) {
                captionInputDialogFragment.dismiss();
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.c("EditorSubCaptionState", 3, b.INSTANCE);
        }
        this.B = null;
    }

    public final void b1() {
        ch6 ch6 = this.f;
        long B = ch6.B();
        BaseCaption baseCaption = this.w;
        if (baseCaption != null) {
            if (B <= baseCaption.getInTime()) {
                B = baseCaption.getInTime();
            } else if (B >= baseCaption.getOutTime()) {
                B = baseCaption.getOutTime() - ((long) 10000);
            }
        }
        ch6.a0(2, B);
        EditorControlView editorControlView = this.c;
        if (editorControlView != null) {
            com.oplus.gallery.videoeditorpage.video.business.menu.b bVar = editorControlView.getEditorStateManager().f5618a;
        }
        j0(B);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean c0() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.l13
    public final void i(CaptionDialogState captionDialogState) {
        OperationType operationType;
        spa spa;
        BaseCaption baseCaption;
        Intrinsics.checkNotNullParameter(captionDialogState, "state");
        ch6 ch6 = this.f;
        ch6.n0();
        int i = a.f12693a[captionDialogState.ordinal()];
        Function1<BaseCaption, Unit> function1 = this.A;
        boolean z = true;
        BaseCaption baseCaption2 = null;
        if (i == 1) {
            BaseCaption baseCaption3 = this.w;
            if (baseCaption3 != null) {
                if (baseCaption3.getIsDefaultCaption()) {
                    ch6.Q(baseCaption3);
                    this.w = null;
                    function1.invoke(null);
                } else {
                    BaseCaption baseCaption4 = this.w;
                    if (baseCaption4 != null) {
                        MeicamTimeline t = ch6.t();
                        if (t != null) {
                            spa = t.getVideoTrack(0);
                        } else {
                            spa = null;
                        }
                        baseCaption4.updateCaptionSpeedParams(spa);
                    }
                    if (baseCaption3.isOperationAdd()) {
                        operationType = OperationType.CAPTION_ADD;
                    } else {
                        operationType = OperationType.CAPTION_UPDATE;
                    }
                    baseCaption3.setOperationAdd(false);
                    jge jge = this.g;
                    if (jge != null) {
                        Intrinsics.checkNotNull(jge);
                        jge.d(operationType, null);
                    }
                }
            }
        } else if (i == 2 && (baseCaption = this.w) != null && baseCaption.getIsDefaultCaption()) {
            ch6.Q(baseCaption);
            this.w = null;
            function1.invoke(null);
        }
        xaa xaa = this.r;
        if (xaa != null) {
            BaseCaption baseCaption5 = this.w;
            if (baseCaption5 == null || !baseCaption5.getIsDefaultCaption()) {
                z = false;
            }
            if (!z) {
                baseCaption2 = this.w;
            }
            xaa.a(baseCaption2);
        }
        O();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void k0(boolean z) {
        pf6 pf6 = this.z;
        if (pf6 != null) {
            pf6.k0(z);
        }
    }

    @Override // com.oplus.aiunit.vision.l13
    public final MeicamCaption l(StyleViewData styleViewData, String str) {
        by6 by6;
        String str2;
        MeicamCaption meicamCaption;
        String resourceId;
        Long l;
        Long l2;
        Intrinsics.checkNotNullParameter(styleViewData, "captionStyle");
        Intrinsics.checkNotNullParameter(str, "assetPackageId");
        if (this.x != 0) {
            BaseCaption baseCaption = this.w;
            if (baseCaption instanceof MeicamCaption) {
                return (MeicamCaption) baseCaption;
            }
            return null;
        }
        ch6 ch6 = this.f;
        MeicamTimeline t = ch6.t();
        Intrinsics.checkNotNullExpressionValue(t, "getCurrentTimeline(...)");
        List<BaseCaption> captionList = ch6.t().getCaptionList();
        Intrinsics.checkNotNullExpressionValue(captionList, "getCaptionList(...)");
        Intrinsics.checkNotNullParameter(t, "timeline");
        Intrinsics.checkNotNullParameter(captionList, "effectLists");
        int i = du6.a.f3417a[M0().f9466a.ordinal()];
        if (i == 1) {
            ipa G0 = G0();
            if (G0 != null) {
                l = Long.valueOf(((brc) G0).getInPoint());
            } else {
                l = null;
            }
            ipa G02 = G0();
            if (G02 != null) {
                l2 = Long.valueOf(((brc) G02).getOutPoint());
            } else {
                l2 = null;
            }
            by6 = H0(l, l2, captionList);
        } else if (i == 2) {
            by6 = I0(ch6.B(), 3000000, captionList);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (by6 == null) {
            return null;
        }
        FontViewData fontViewData = styleViewData.getFontViewData();
        String str3 = "";
        if (fontViewData == null || (str2 = fontViewData.getLocalPath()) == null) {
            str2 = str3;
        }
        FontViewData fontViewData2 = styleViewData.getFontViewData();
        if (!(fontViewData2 == null || (resourceId = fontViewData2.getResourceId()) == null)) {
            str3 = resourceId;
        }
        m13 m13 = new m13(by6.f2583a, by6.b);
        m13.d = styleViewData.getCaptionType();
        m13.c = this.b.getString(R$string.videoeditor_caption_edit_input_text_hide);
        m13.e = 0;
        m13.f = str;
        m13.g = str2;
        BaseCaption d = ch6.d(m13);
        this.w = d;
        if (d != null) {
            d.setStyleId(styleViewData.getResourceId());
            d.setFontId(str3);
            this.A.invoke(d);
            CaptionInputDialogFragment captionInputDialogFragment = this.B;
            if (captionInputDialogFragment != null) {
                if (d instanceof MeicamCaption) {
                    meicamCaption = (MeicamCaption) d;
                } else {
                    meicamCaption = null;
                }
                captionInputDialogFragment.h = meicamCaption;
                ViewPagerAdapter viewPagerAdapter = captionInputDialogFragment.n;
                if (viewPagerAdapter != null) {
                    viewPagerAdapter.f = meicamCaption;
                }
            }
            b1();
        }
        BaseCaption baseCaption2 = this.w;
        if (baseCaption2 instanceof MeicamCaption) {
            return (MeicamCaption) baseCaption2;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void l0() {
        pf6 pf6 = this.z;
        if (pf6 != null) {
            pf6.l0();
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void m0(long j) {
        pf6 pf6 = this.z;
        if (pf6 != null) {
            pf6.m0(j);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.l13
    public final MeicamCaption y(int i, String str) {
        boolean z;
        MeicamCaption meicamCaption;
        BaseCaption baseCaption;
        Intrinsics.checkNotNullParameter(str, "assetPackageId");
        ch6 ch6 = this.f;
        ch6.n0();
        ITimeline L0 = L0();
        if (L0 == null) {
            return null;
        }
        BaseCaption baseCaption2 = this.w;
        if (baseCaption2 == null || baseCaption2.getCaptionType() != i) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        BaseCaption baseCaption3 = this.w;
        if (baseCaption3 instanceof MeicamCaption) {
            meicamCaption = (MeicamCaption) baseCaption3;
        } else {
            meicamCaption = null;
        }
        if (meicamCaption == null || (baseCaption = meicamCaption.copy(L0, i)) == null) {
            baseCaption = null;
        } else {
            baseCaption.setCaptionStyleId(str);
            ch6.Q(this.w);
            this.A.invoke(baseCaption);
            CaptionInputDialogFragment captionInputDialogFragment = this.B;
            if (captionInputDialogFragment != null) {
                MeicamCaption meicamCaption2 = (MeicamCaption) baseCaption;
                captionInputDialogFragment.h = meicamCaption2;
                ViewPagerAdapter viewPagerAdapter = captionInputDialogFragment.n;
                if (viewPagerAdapter != null) {
                    viewPagerAdapter.f = meicamCaption2;
                }
            }
            this.w = baseCaption;
        }
        if (baseCaption instanceof MeicamCaption) {
            return (MeicamCaption) baseCaption;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.l13
    public final void z(MeicamCaption meicamCaption) {
        Intrinsics.checkNotNullParameter(meicamCaption, "caption");
        this.A.invoke(meicamCaption);
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final void i0(long j) {
    }
}
