package com.oplus.gallery.photoeditor.editingvvm.operating;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.aob;
import com.oplus.aiunit.vision.bge;
import com.oplus.aiunit.vision.ce7;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.eee;
import com.oplus.aiunit.vision.fee;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.la7;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.qde;
import com.oplus.aiunit.vision.rde;
import com.oplus.aiunit.vision.vpa;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.photoeditor.widget.EditorCompareButton;
import com.oplus.gallery.photoeditor.widget.layout.InterceptableLinearLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/OperatingSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class OperatingSection extends BaseEditingSection {
    public static final doj x = new doj(OperatingSection.class);
    public EditorBottomActionBar q;
    public EditorCompareButton r;
    public ObjectAnimator s;
    public ObjectAnimator t;
    public final b u = new b(this);
    public final a v = new a(this);
    public final c w = new c(this);

    /* compiled from: OperatingSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<rde, Unit> {
        final /* synthetic */ OperatingSection this$0;

        /* compiled from: OperatingSection.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.operating.OperatingSection$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public /* synthetic */ class C0949a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14922a;

            static {
                int[] iArr = new int[AnimatorUpdateType.values().length];
                try {
                    iArr[AnimatorUpdateType.ENTERING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AnimatorUpdateType.EXITING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AnimatorUpdateType.RESET.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f14922a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(OperatingSection operatingSection) {
            super(1);
            this.this$0 = operatingSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(rde rde) {
            invoke(rde);
            return Unit.INSTANCE;
        }

        public final void invoke(rde rde) {
            Intrinsics.checkNotNullParameter(rde, "it");
            int i = C0949a.f14922a[rde.f9384a.ordinal()];
            int i2 = rde.d;
            Interpolator interpolator = rde.c;
            int i3 = rde.b;
            if (i == 1) {
                OperatingSection operatingSection = this.this$0;
                doj doj = OperatingSection.x;
                operatingSection.l.clear();
                OperatingSection operatingSection2 = this.this$0;
                ObjectAnimator a2 = nd6.a(operatingSection2.q, true, i3, interpolator, i2);
                Intrinsics.checkNotNullExpressionValue(a2, "createAlphaAnimator(...)");
                operatingSection2.e0(a2);
            } else if (i == 2) {
                OperatingSection operatingSection3 = this.this$0;
                doj doj2 = OperatingSection.x;
                operatingSection3.m.clear();
                OperatingSection operatingSection4 = this.this$0;
                ObjectAnimator a3 = nd6.a(operatingSection4.q, false, i3, interpolator, i2);
                Intrinsics.checkNotNullExpressionValue(a3, "createAlphaAnimator(...)");
                Intrinsics.checkNotNullParameter(a3, "animator");
                operatingSection4.m.add(a3);
            } else if (i == 3) {
                OperatingSection operatingSection5 = this.this$0;
                doj doj3 = OperatingSection.x;
                operatingSection5.l.clear();
                this.this$0.m.clear();
                OperatingSection operatingSection6 = this.this$0;
                ObjectAnimator objectAnimator = operatingSection6.s;
                if (objectAnimator != null) {
                    operatingSection6.e0(objectAnimator);
                }
                ObjectAnimator objectAnimator2 = operatingSection6.t;
                if (objectAnimator2 != null) {
                    Intrinsics.checkNotNullParameter(objectAnimator2, "animator");
                    operatingSection6.m.add(objectAnimator2);
                }
            }
        }
    }

    /* compiled from: OperatingSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<bge, Unit> {
        final /* synthetic */ OperatingSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(OperatingSection operatingSection) {
            super(1);
            this.this$0 = operatingSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(bge bge) {
            invoke(bge);
            return Unit.INSTANCE;
        }

        public final void invoke(bge bge) {
            Intrinsics.checkNotNullParameter(bge, "it");
            EditorCompareButton editorCompareButton = this.this$0.r;
            if (editorCompareButton != null) {
                boolean e = l22.e(bge.f2357a);
                ViewGroup viewGroup = editorCompareButton.f15152a;
                if (viewGroup != null) {
                    if (e) {
                        if (viewGroup.getVisibility() != 0) {
                            viewGroup.setVisibility(0);
                            if (bge.b == 1) {
                                viewGroup.setAlpha(0.0f);
                                viewGroup.animate().alpha(1.0f).setDuration(200).setInterpolator(new COUIEaseInterpolator()).start();
                            }
                        }
                    } else if (viewGroup.getVisibility() != 8) {
                        viewGroup.setVisibility(8);
                    }
                }
            }
            EditorBottomActionBar editorBottomActionBar = this.this$0.q;
            if (editorBottomActionBar != null) {
                editorBottomActionBar.setActionType(bge.m);
                int i = bge.p;
                if (i != 0) {
                    editorBottomActionBar.setTextViewMaxWidth(editorBottomActionBar.getContext().getResources().getDimensionPixelSize(i));
                } else {
                    editorBottomActionBar.setTextViewMaxWidth(0);
                }
                editorBottomActionBar.setTitleVisible(l22.e(bge.o));
                int i2 = bge.c;
                boolean e2 = l22.e(i2);
                int i3 = bge.d;
                boolean z = e2 || l22.e(i3);
                int i4 = bge.k;
                boolean e3 = l22.e(i4);
                boolean c = l22.c(i4);
                int i5 = bge.j;
                kg8.c("OperatingSection", 3, new fee(z, e3, c, i5));
                if (!z) {
                    if (i5 == 1) {
                        editorBottomActionBar.c(e3);
                    } else {
                        boolean z2 = !e3;
                        editorBottomActionBar.r = z2;
                        TextView textView = editorBottomActionBar.f15149a;
                        ImageView imageView = editorBottomActionBar.g;
                        if (z2) {
                            if (editorBottomActionBar.t != 1) {
                                if (textView.getVisibility() == 8) {
                                    textView.setVisibility(0);
                                }
                                if (imageView.getVisibility() == 0) {
                                    imageView.setVisibility(8);
                                }
                                editorBottomActionBar.t = 1;
                            }
                        } else if (editorBottomActionBar.t != 2) {
                            if (imageView.getVisibility() == 8) {
                                imageView.setVisibility(0);
                            }
                            if (textView.getVisibility() == 0) {
                                textView.setVisibility(8);
                            }
                            editorBottomActionBar.t = 2;
                        }
                        if (e3) {
                            InterceptableLinearLayout interceptableLinearLayout = editorBottomActionBar.k;
                            if (interceptableLinearLayout.getVisibility() == 0) {
                                interceptableLinearLayout.setVisibility(8);
                            }
                        }
                    }
                }
                if (!e3) {
                    kg8.e("OperatingSection", "[updateOperatingBar] undoEnable: " + l22.c(i2) + ", redoEnable: " + l22.c(i3), null);
                    editorBottomActionBar.setUndoViewEnable(l22.c(i2));
                    editorBottomActionBar.setRedoViewEnable(l22.c(i3));
                    editorBottomActionBar.setUndoRedoBarVisible(z);
                }
                if (!z && !e3) {
                    int i6 = bge.n;
                    if (i6 != 0) {
                        editorBottomActionBar.setTitle(editorBottomActionBar.getContext().getResources().getString(i6));
                    } else {
                        editorBottomActionBar.setTitle("");
                    }
                }
                int i7 = bge.f;
                if (i7 != 0) {
                    editorBottomActionBar.setDoneText(editorBottomActionBar.getContext().getResources().getString(i7));
                }
                int i8 = bge.i;
                if (i8 != 0) {
                    editorBottomActionBar.setSaveText(editorBottomActionBar.getContext().getResources().getString(i8));
                }
                int i9 = bge.g;
                editorBottomActionBar.setDoneTextEnable(l22.c(i9));
                editorBottomActionBar.setDoneTextClickable(!l22.b(i9, 16));
                int i10 = bge.e;
                editorBottomActionBar.setCancelTextEnable(l22.c(i10));
                editorBottomActionBar.setCancelTextClickable(!l22.b(i10, 16));
                editorBottomActionBar.setCancelTextBackgroundEnable(!l22.b(i10, 64));
                int i11 = bge.h;
                editorBottomActionBar.setSaveTextEnable(l22.c(i11));
                editorBottomActionBar.setSaveTextBackgroundEnable(!l22.b(i11, 64));
                int i12 = bge.l;
                editorBottomActionBar.setRecoverTextEnable(l22.c(i12));
                editorBottomActionBar.setRecoverTextVisible(l22.e(i12));
                editorBottomActionBar.setRecoverTextBackgroundEnable(!l22.b(i12, 64));
                editorBottomActionBar.setRestoreViewEnable(c);
            }
        }
    }

    /* compiled from: OperatingSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<SaveStatus, Unit> {
        final /* synthetic */ OperatingSection this$0;

        /* compiled from: OperatingSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14923a;

            static {
                int[] iArr = new int[SaveStatus.values().length];
                try {
                    iArr[SaveStatus.SAVE_BEGIN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SaveStatus.SAVE_COMPLETE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14923a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(OperatingSection operatingSection) {
            super(1);
            this.this$0 = operatingSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SaveStatus saveStatus) {
            invoke(saveStatus);
            return Unit.INSTANCE;
        }

        public final void invoke(SaveStatus saveStatus) {
            Intrinsics.checkNotNullParameter(saveStatus, "it");
            int i = a.f14923a[saveStatus.ordinal()];
            if (i == 1) {
                OperatingSection operatingSection = this.this$0;
                doj doj = OperatingSection.x;
                operatingSection.v0(300);
            } else if (i == 2) {
                OperatingSection operatingSection2 = this.this$0;
                doj doj2 = OperatingSection.x;
                operatingSection2.q0(0);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OperatingSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return R$layout.picture3d_editor_preview_bottom_action_bar_layout;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        boolean z = !kw6.t(baseActivity.k());
        EditorBottomActionBar editorBottomActionBar = this.q;
        if (editorBottomActionBar != null) {
            editorBottomActionBar.setTextViewStyle(z);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.title_bar_container;
    }

    @Override // com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.wna
    public final boolean o(boolean z) {
        if (e8k.g()) {
            return true;
        }
        kg8.e("OperatingSection", "onBackPressed: isBackHandled = " + z, null);
        han.e(this.j, "OperatingVM/Action", new qde(R$id.operation_back_key));
        return true;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        EditorBottomActionBar editorBottomActionBar;
        super.onCreate();
        View view = this.d;
        EditorCompareButton editorCompareButton = null;
        if (view instanceof EditorBottomActionBar) {
            editorBottomActionBar = (EditorBottomActionBar) view;
        } else {
            editorBottomActionBar = null;
        }
        if (editorBottomActionBar != null) {
            editorBottomActionBar.setOnActionItemClickListener(new aob(this));
        } else {
            editorBottomActionBar = null;
        }
        this.q = editorBottomActionBar;
        EditorCompareButton editorCompareButton2 = (EditorCompareButton) this.c.e().findViewById(R$id.compare_button);
        if (editorCompareButton2 != null) {
            editorCompareButton2.setCompareButtonTouchEventListener(new eee(this));
            editorCompareButton = editorCompareButton2;
        }
        this.r = editorCompareButton;
        ObjectAnimator a2 = nd6.a(this.q, true, 180, la7.f6680a, 180);
        this.s = a2;
        if (a2 != null) {
            e0(a2);
        }
        ObjectAnimator a3 = nd6.a(this.q, false, 180, ce7.f2755a, 0);
        this.t = a3;
        if (a3 != null) {
            Intrinsics.checkNotNullParameter(a3, "animator");
            this.m.add(a3);
        }
        vpa vpa = this.j;
        han.l(vpa, "OperatingVM/OperatingViewState", this.u);
        han.l(vpa, "OperatingAction/SaveStatus", this.w);
        han.l(vpa, "OperatingVM/OperatingAnimatorUpdate", this.v);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        vpa vpa = this.j;
        vpa.h("OperatingVM/OperatingViewState", this.u);
        vpa.h("OperatingAction/SaveStatus", this.w);
        vpa.h("OperatingVM/OperatingAnimatorUpdate", this.v);
    }
}
