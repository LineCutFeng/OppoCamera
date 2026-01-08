package com.oplus.gallery.videoeditorpage.video.business.caption;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.IntentFilter;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.button.COUIButton;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.oplus.aiunit.vision.apk;
import com.oplus.aiunit.vision.b41;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.f13;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.i13;
import com.oplus.aiunit.vision.j13;
import com.oplus.aiunit.vision.k13;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l13;
import com.oplus.aiunit.vision.mv1;
import com.oplus.aiunit.vision.o4;
import com.oplus.aiunit.vision.omn;
import com.oplus.aiunit.vision.rgj;
import com.oplus.aiunit.vision.yfj;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.R$style;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.MeicamCaption;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.caption.CaptionInputDialogFragment;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.ViewPagerAdapter;
import java.util.LinkedHashMap;
import java.util.function.BiConsumer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CaptionInputDialogFragment.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/CaptionInputDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Landroid/view/View$OnClickListener;", "Lcom/oplus/gallery/foundation/uikit/responsiveui/c;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCaptionInputDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionInputDialogFragment.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/CaptionInputDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,814:1\n1#2:815\n*E\n"})
/* loaded from: classes11.dex */
public final class CaptionInputDialogFragment extends DialogFragment implements View.OnClickListener, com.oplus.gallery.foundation.uikit.responsiveui.c {
    public static final /* synthetic */ int B = 0;
    public boolean A;
    public final Lazy d;
    public final Context e;
    public final l13 f;
    public final boolean g;
    public MeicamCaption h;
    public final InputMethodManager i;
    public COUIButton j;
    public EditText k;
    public TabLayout l;
    public ViewPager2 m;
    public ViewPagerAdapter n;
    public LinearLayout o;
    public LinearLayout p;
    public a q;
    public int r;
    public f13 s;
    public boolean t;
    public boolean u;
    public int v;
    public ValueAnimator w;
    public boolean x;
    public boolean y;
    public CaptionInputDialogFragment$registerScreenReceiver$1 z;

    /* compiled from: CaptionInputDialogFragment.kt */
    /* loaded from: classes11.dex */
    public final class a implements TextWatcher {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            Editable editable2;
            l13 l13;
            Intrinsics.checkNotNullParameter(editable, "s");
            CaptionInputDialogFragment captionInputDialogFragment = CaptionInputDialogFragment.this;
            EditText editText = captionInputDialogFragment.k;
            if (editText != null) {
                editable2 = editText.getText();
            } else {
                editable2 = null;
            }
            String valueOf = String.valueOf(editable2);
            MeicamCaption meicamCaption = captionInputDialogFragment.h;
            if (meicamCaption != null) {
                if (TextUtils.isEmpty(valueOf)) {
                    valueOf = captionInputDialogFragment.M1();
                } else if (Intrinsics.areEqual(valueOf, captionInputDialogFragment.M1())) {
                    valueOf = captionInputDialogFragment.M1();
                }
                meicamCaption.setText(valueOf);
                meicamCaption.setIsDefaultCaption(Intrinsics.areEqual(valueOf, captionInputDialogFragment.M1()));
                if (!meicamCaption.getIsDefaultCaption() && (l13 = captionInputDialogFragment.f) != null) {
                    l13.z(meicamCaption);
                }
            }
            l13 l132 = captionInputDialogFragment.f;
            if (l132 != null) {
                l132.K();
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }
    }

    /* compiled from: CaptionInputDialogFragment.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ CaptionInputDialogFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CaptionInputDialogFragment captionInputDialogFragment) {
            super(0);
            this.this$0 = captionInputDialogFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String string = this.this$0.getString(R$string.videoeditor_caption_edit_input_text_hide);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: CaptionInputDialogFragment.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Bundle $savedInstanceState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Bundle bundle) {
            super(0);
            this.$savedInstanceState = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCreate savedInstanceState:" + this.$savedInstanceState;
        }
    }

    /* compiled from: CaptionInputDialogFragment.kt */
    /* loaded from: classes11.dex */
    public static final class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CaptionInputDialogFragment f15716a;
        public final /* synthetic */ WindowManager.LayoutParams b;
        public final /* synthetic */ int c;
        public final /* synthetic */ Window d;

        public d(CaptionInputDialogFragment captionInputDialogFragment, WindowManager.LayoutParams layoutParams, int i, Window window) {
            this.f15716a = captionInputDialogFragment;
            this.b = layoutParams;
            this.c = i;
            this.d = window;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationCancel(animator);
            CaptionInputDialogFragment captionInputDialogFragment = this.f15716a;
            ValueAnimator valueAnimator = captionInputDialogFragment.w;
            if (animator == valueAnimator) {
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                }
                captionInputDialogFragment.w = null;
            }
            int i = this.c;
            WindowManager.LayoutParams layoutParams = this.b;
            layoutParams.height = i;
            this.d.setAttributes(layoutParams);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationEnd(animator);
            CaptionInputDialogFragment captionInputDialogFragment = this.f15716a;
            ValueAnimator valueAnimator = captionInputDialogFragment.w;
            if (animator == valueAnimator) {
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                }
                captionInputDialogFragment.w = null;
            }
        }
    }

    public CaptionInputDialogFragment() {
        this.d = LazyKt.lazy(new b(this));
        this.y = true;
    }

    public final String M1() {
        return (String) this.d.getValue();
    }

    public final void N1() {
        boolean z;
        Dialog dialog = getDialog();
        if (dialog != null) {
            z = dialog.isShowing();
        } else {
            z = false;
        }
        if (z) {
            EditText editText = this.k;
            if (editText != null) {
                editText.clearFocus();
            }
            EditText editText2 = this.k;
            if (editText2 != null) {
                editText2.clearFocus();
                InputMethodManager inputMethodManager = this.i;
                if (inputMethodManager != null && inputMethodManager.isActive(editText2)) {
                    inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
                }
            }
        }
    }

    public final boolean O1() {
        Editable editable;
        boolean z;
        MeicamCaption meicamCaption = this.h;
        if (meicamCaption == null) {
            return false;
        }
        EditText editText = this.k;
        if (editText != null) {
            editable = editText.getText();
        } else {
            editable = null;
        }
        String valueOf = String.valueOf(editable);
        if (meicamCaption.getIsDefaultCaption()) {
            return false;
        }
        if (valueOf.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || Intrinsics.areEqual(valueOf, M1())) {
            return false;
        }
        return true;
    }

    public final void P1(int i, boolean z) {
        boolean z2;
        boolean b2 = csd.b(30);
        if (!z || !this.y || !b2) {
            z2 = false;
        } else {
            z2 = true;
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.g13
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                    int i3 = CaptionInputDialogFragment.B;
                    CaptionInputDialogFragment captionInputDialogFragment = CaptionInputDialogFragment.this;
                    Intrinsics.checkNotNullParameter(captionInputDialogFragment, "this$0");
                    if (i2 != 4 || keyEvent.getAction() != 1) {
                        return false;
                    }
                    COUIButton cOUIButton = captionInputDialogFragment.j;
                    if (cOUIButton == null) {
                        return true;
                    }
                    cOUIButton.performClick();
                    return true;
                }
            });
            dialog.setCanceledOnTouchOutside(false);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setFlags(32, 32);
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.setWindowAnimations(R$style.AnimationColorSupportDropDownUp);
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.width = -1;
                    attributes.dimAmount = 0.0f;
                    attributes.gravity = 80;
                    int i2 = attributes.height;
                    if (i2 != i) {
                        ValueAnimator valueAnimator = this.w;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        if (z2) {
                            ValueAnimator ofInt = ValueAnimator.ofInt(i2, i);
                            ofInt.setDuration(300L);
                            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(attributes, window) { // from class: com.oplus.aiunit.vision.h13

                                /* renamed from: a  reason: collision with root package name */
                                public final /* synthetic */ WindowManager.LayoutParams f4885a;
                                public final /* synthetic */ Window b;

                                {
                                    this.f4885a = r1;
                                    this.b = r2;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    int i3 = CaptionInputDialogFragment.B;
                                    WindowManager.LayoutParams layoutParams = this.f4885a;
                                    Intrinsics.checkNotNullParameter(layoutParams, "$layoutParams");
                                    Window window2 = this.b;
                                    Intrinsics.checkNotNullParameter(window2, "$window");
                                    Intrinsics.checkNotNullParameter(valueAnimator2, "animator");
                                    Object animatedValue = valueAnimator2.getAnimatedValue();
                                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                                    layoutParams.height = ((Integer) animatedValue).intValue();
                                    window2.setAttributes(layoutParams);
                                }
                            });
                            ofInt.addListener(new d(this, attributes, i, window));
                            ofInt.start();
                            this.w = ofInt;
                            return;
                        }
                        attributes.height = i;
                        window.setAttributes(attributes);
                    }
                }
            }
        }
    }

    public final void Q1(boolean z) {
        long j;
        EditText editText;
        InputMethodManager inputMethodManager = this.i;
        if (inputMethodManager != null) {
            if (!inputMethodManager.isActive(this.k) && (editText = this.k) != null) {
                editText.requestFocus();
            }
            EditText editText2 = this.k;
            if (editText2 != null) {
                o4 o4Var = new o4(2, inputMethodManager, this);
                if (z) {
                    j = 400;
                } else {
                    j = 0;
                }
                editText2.postDelayed(o4Var, j);
            }
        }
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        ViewPagerAdapter viewPagerAdapter = this.n;
        if (viewPagerAdapter != null) {
            Intrinsics.checkNotNullParameter(bVar, "uiConfig");
            viewPagerAdapter.g.forEach(new BiConsumer(new omn(viewPagerAdapter, bVar)) { // from class: com.oplus.aiunit.vision.nmn

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Function2 f7660a;

                {
                    this.f7660a = r1;
                }

                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    Function2 function2 = this.f7660a;
                    Intrinsics.checkNotNullParameter(function2, "$tmp0");
                    function2.invoke(obj, obj2);
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
        EditText editText;
        EditText editText2;
        ViewTreeObserver viewTreeObserver;
        super.dismiss();
        f13 f13 = this.s;
        if (!(f13 == null || (editText2 = this.k) == null || (viewTreeObserver = editText2.getViewTreeObserver()) == null)) {
            viewTreeObserver.removeOnGlobalLayoutListener(f13);
        }
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.w = null;
        View view = getView();
        if (view != null) {
            ViewCompat.setOnApplyWindowInsetsListener(view, null);
        }
        N1();
        a aVar = this.q;
        if (!(aVar == null || (editText = this.k) == null)) {
            editText.removeTextChangedListener(aVar);
        }
        this.q = null;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "v");
        if (view.getId() == R$id.input_done_button && !hel.b()) {
            this.t = true;
            l13 l13 = this.f;
            if (l13 != null) {
                CaptionDialogState captionDialogState = CaptionDialogState.FINISHED;
                O1();
                l13.i(captionDialogState);
            }
            dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        kg8.c("CaptionInputDialogFragment", 3, new c(bundle));
        boolean z2 = false;
        setStyle(0, R$style.VideoEditorCaptionDialog);
        if (bundle != null) {
            if (getActivity() != null) {
                FragmentActivity activity = getActivity();
                if (activity == null || !activity.isFinishing()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    FragmentActivity activity2 = getActivity();
                    if (activity2 != null && activity2.isDestroyed()) {
                        z2 = true;
                    }
                    if (!z2) {
                        dismissAllowingStateLoss();
                        return;
                    }
                }
            }
            kg8.c("CaptionInputDialogFragment", 3, j13.INSTANCE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R$layout.videoeditor_caption_input_layout, viewGroup, false);
        LinearLayout linearLayout = (LinearLayout) inflate;
        int i = R$id.caption_input_layout;
        if (((LinearLayout) ViewBindings.findChildViewById(inflate, i)) != null) {
            i = R$id.caption_style_tab_layout;
            if (((TabLayout) ViewBindings.findChildViewById(inflate, i)) != null) {
                i = R$id.caption_view_pager;
                if (((ViewPager2) ViewBindings.findChildViewById(inflate, i)) != null) {
                    i = R$id.input_done_button;
                    if (((COUIButton) ViewBindings.findChildViewById(inflate, i)) != null) {
                        i = R$id.input_edit_text;
                        if (((EditText) ViewBindings.findChildViewById(inflate, i)) != null) {
                            this.o = linearLayout;
                            return linearLayout;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        l13 l13;
        CaptionInputDialogFragment$registerScreenReceiver$1 captionInputDialogFragment$registerScreenReceiver$1 = this.z;
        com.oplus.gallery.foundation.uikit.responsiveui.d dVar = null;
        if (captionInputDialogFragment$registerScreenReceiver$1 != null) {
            Context context = this.e;
            if (context != null) {
                context.unregisterReceiver(captionInputDialogFragment$registerScreenReceiver$1);
            }
            this.z = null;
        }
        if (!this.t && (l13 = this.f) != null) {
            CaptionDialogState captionDialogState = CaptionDialogState.DISMISSED;
            O1();
            l13.i(captionDialogState);
        }
        ViewPagerAdapter viewPagerAdapter = this.n;
        if (viewPagerAdapter != null) {
            viewPagerAdapter.c.clear();
            LinkedHashMap linkedHashMap = viewPagerAdapter.g;
            for (mv1 mv1 : linkedHashMap.values()) {
                mv1.e();
            }
            linkedHashMap.clear();
            viewPagerAdapter.i.destroy();
        }
        this.n = null;
        FragmentActivity activity = getActivity();
        if (activity instanceof com.oplus.gallery.foundation.uikit.responsiveui.d) {
            dVar = (com.oplus.gallery.foundation.uikit.responsiveui.d) activity;
        }
        if (dVar != null) {
            dVar.l(this);
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.g) {
            Q1(true);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        com.oplus.gallery.foundation.uikit.responsiveui.d dVar;
        super.onStart();
        FragmentActivity activity = getActivity();
        if (activity instanceof com.oplus.gallery.foundation.uikit.responsiveui.d) {
            dVar = (com.oplus.gallery.foundation.uikit.responsiveui.d) activity;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            dVar.w(this, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        EditorActivity editorActivity;
        COUIButton cOUIButton;
        EditText editText;
        LinearLayout linearLayout;
        EditorActivity editorActivity2;
        String str;
        String str2;
        EditText editText2;
        ViewTreeObserver viewTreeObserver;
        boolean z;
        int i;
        ViewPager2 viewPager2;
        TabLayout tabLayout;
        TabLayout.TabView tabView;
        ViewPagerAdapter viewPagerAdapter;
        View findViewById;
        boolean z2;
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        CaptionInputDialogFragment$registerScreenReceiver$1 captionInputDialogFragment$registerScreenReceiver$1 = new CaptionInputDialogFragment$registerScreenReceiver$1(this);
        this.z = captionInputDialogFragment$registerScreenReceiver$1;
        Context context = this.e;
        if (context != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            Unit unit = Unit.INSTANCE;
            context.registerReceiver(captionInputDialogFragment$registerScreenReceiver$1, intentFilter);
        }
        P1(getResources().getDimensionPixelOffset(R$dimen.videoeditor_caption_layout_height), false);
        FragmentActivity activity = getActivity();
        Window window = null;
        if (activity instanceof EditorActivity) {
            editorActivity = (EditorActivity) activity;
        } else {
            editorActivity = null;
        }
        if (editorActivity != null) {
            Integer valueOf = Integer.valueOf(editorActivity.i1(true));
            if (valueOf.intValue() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                valueOf = null;
            }
            if (valueOf != null) {
                i2 = valueOf.intValue();
            } else {
                i2 = 50;
            }
            this.v = i2;
            this.x = editorActivity.W();
        }
        LinearLayout linearLayout2 = this.o;
        if (linearLayout2 != null) {
            cOUIButton = (COUIButton) linearLayout2.findViewById(R$id.input_done_button);
        } else {
            cOUIButton = null;
        }
        this.j = cOUIButton;
        if (cOUIButton != null) {
            Context context2 = cOUIButton.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int i3 = R$dimen.videoeditor_caption_input_done_max_width;
            int i4 = R$dimen.videoeditor_caption_input_done_middle_and_large_max_width;
            if (yfj.v(context2)) {
                i3 = i4;
            }
            cOUIButton.setMaxWidth(context2.getResources().getDimensionPixelSize(i3));
            cOUIButton.setOnClickListener(this);
        }
        LinearLayout linearLayout3 = this.o;
        if (linearLayout3 != null) {
            editText = (EditText) linearLayout3.findViewById(R$id.input_edit_text);
        } else {
            editText = null;
        }
        this.k = editText;
        LinearLayout linearLayout4 = this.o;
        if (linearLayout4 != null) {
            linearLayout = (LinearLayout) linearLayout4.findViewById(R$id.caption_input_layout);
        } else {
            linearLayout = null;
        }
        this.p = linearLayout;
        FragmentActivity activity2 = getActivity();
        if (activity2 instanceof EditorActivity) {
            editorActivity2 = (EditorActivity) activity2;
        } else {
            editorActivity2 = null;
        }
        if (editorActivity2 != null) {
            AppUiResponder.b k = editorActivity2.k();
            if (k.i.f14056a.booleanValue() || k.h.f14056a.booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            LinearLayout linearLayout5 = this.o;
            if (linearLayout5 != null && (findViewById = linearLayout5.findViewById(R$id.caption_content_view)) != null && csd.b(34) && this.x && !z) {
                findViewById.setPadding(findViewById.getPaddingLeft(), findViewById.getPaddingTop(), findViewById.getPaddingRight(), this.v);
            }
            if (this.x) {
                i = 0;
            } else {
                i = this.v;
            }
            LinearLayout linearLayout6 = this.o;
            if (linearLayout6 != null) {
                viewPager2 = (ViewPager2) linearLayout6.findViewById(R$id.caption_view_pager);
            } else {
                viewPager2 = null;
            }
            this.m = viewPager2;
            LinearLayout linearLayout7 = this.o;
            if (linearLayout7 != null) {
                tabLayout = (TabLayout) linearLayout7.findViewById(R$id.caption_style_tab_layout);
            } else {
                tabLayout = null;
            }
            this.l = tabLayout;
            ViewPager2 viewPager22 = this.m;
            if (viewPager22 != null) {
                viewPager22.setUserInputEnabled(false);
                l13 l13 = this.f;
                if (l13 != null) {
                    Context context3 = viewPager22.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    viewPagerAdapter = new ViewPagerAdapter(context3, z, i, CollectionsKt.mutableListOf(PageType.PAGE_TYPE_STYLE, PageType.PAGE_TYPE_FONT, PageType.PAGE_TYPE_TEXT, PageType.PAGE_TYPE_STROKE, PageType.PAGE_TYPE_SHADOW, PageType.PAGE_TYPE_BACKGROUND), LifecycleOwnerKt.getLifecycleScope(this), l13);
                    viewPagerAdapter.f = this.h;
                } else {
                    viewPagerAdapter = null;
                }
                this.n = viewPagerAdapter;
                if (viewPagerAdapter != null) {
                    viewPager22.setAdapter(viewPagerAdapter);
                    TabLayout tabLayout2 = this.l;
                    if (tabLayout2 != null) {
                        new TabLayoutMediator(tabLayout2, viewPager22, new apk(this)).attach();
                        TabLayout tabLayout3 = this.l;
                        if (tabLayout3 != null) {
                            tabLayout3.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new k13(this, viewPager22));
                        }
                    }
                }
            }
            ViewPager2 viewPager23 = this.m;
            if (viewPager23 != null) {
                viewPager23.setVisibility(0);
            }
            TabLayout tabLayout4 = this.l;
            if (tabLayout4 != null) {
                int tabCount = tabLayout4.getTabCount();
                for (int i5 = 0; i5 < tabCount; i5++) {
                    TabLayout.Tab tabAt = tabLayout4.getTabAt(i5);
                    if (!(tabAt == null || (tabView = tabAt.view) == null)) {
                        Intrinsics.checkNotNull(tabView);
                        tabView.setBackground(null);
                        tabView.setLongClickable(false);
                        tabView.setOnLongClickListener(new i13());
                    }
                }
            }
        }
        Ref.IntRef intRef = new Ref.IntRef();
        View view2 = getView();
        if (view2 != null) {
            ViewCompat.setOnApplyWindowInsetsListener(view2, new OnApplyWindowInsetsListener(intRef) { // from class: com.oplus.aiunit.vision.e13
                public final /* synthetic */ Ref.IntRef b;

                {
                    this.b = r2;
                }

                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view3, WindowInsetsCompat windowInsetsCompat) {
                    boolean z3;
                    int i6;
                    int i7;
                    int i8 = CaptionInputDialogFragment.B;
                    CaptionInputDialogFragment captionInputDialogFragment = CaptionInputDialogFragment.this;
                    Intrinsics.checkNotNullParameter(captionInputDialogFragment, "this$0");
                    Ref.IntRef intRef2 = this.b;
                    Intrinsics.checkNotNullParameter(intRef2, "$softInputHeight");
                    Intrinsics.checkNotNullParameter(view3, "v");
                    Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
                    Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime());
                    Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
                    int i9 = insets.bottom;
                    int i10 = 0;
                    if (i9 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (captionInputDialogFragment.u != z3) {
                        captionInputDialogFragment.u = z3;
                        if (z3) {
                            intRef2.element = i9;
                            if (csd.c(33)) {
                                intRef2.element += captionInputDialogFragment.v;
                            }
                            int i11 = intRef2.element;
                            TabLayout tabLayout5 = captionInputDialogFragment.l;
                            if (tabLayout5 != null) {
                                i7 = tabLayout5.getHeight();
                            } else {
                                i7 = 0;
                            }
                            LinearLayout linearLayout8 = captionInputDialogFragment.p;
                            if (linearLayout8 != null) {
                                i10 = linearLayout8.getHeight();
                            }
                            captionInputDialogFragment.P1(i7 + i10 + i11, true);
                        } else {
                            int dimensionPixelOffset = captionInputDialogFragment.getResources().getDimensionPixelOffset(R$dimen.videoeditor_caption_layout_height);
                            EditText editText3 = captionInputDialogFragment.k;
                            if (editText3 != null) {
                                i6 = editText3.getHeight();
                            } else {
                                i6 = 0;
                            }
                            int dimensionPixelOffset2 = captionInputDialogFragment.getResources().getDimensionPixelOffset(R$dimen.videoeditor_caption_input_edit_text_height);
                            if (i6 > dimensionPixelOffset2) {
                                i10 = i6 - dimensionPixelOffset2;
                            }
                            int i12 = i10 + dimensionPixelOffset;
                            if (captionInputDialogFragment.isAdded()) {
                                captionInputDialogFragment.P1(i12, true);
                            }
                        }
                    }
                    return windowInsetsCompat;
                }
            });
        }
        if (this.q == null) {
            this.q = new a();
        }
        EditText editText3 = this.k;
        if (editText3 != null) {
            editText3.addTextChangedListener(this.q);
        }
        this.s = new f13(this, intRef);
        EditText editText4 = this.k;
        if (!(editText4 == null || (viewTreeObserver = editText4.getViewTreeObserver()) == null)) {
            viewTreeObserver.addOnGlobalLayoutListener(this.s);
        }
        MeicamCaption meicamCaption = this.h;
        if (meicamCaption != null) {
            str = meicamCaption.getText();
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, M1())) {
            MeicamCaption meicamCaption2 = this.h;
            if (meicamCaption2 != null) {
                str2 = meicamCaption2.getText();
            } else {
                str2 = null;
            }
            if (str2 != null) {
                EditText editText5 = this.k;
                if (editText5 != null) {
                    editText5.setText(str2);
                }
                EditText editText6 = this.k;
                if (editText6 != null) {
                    editText6.setSelection(str2.length());
                }
            }
            if (!this.u && (editText2 = this.k) != null) {
                editText2.post(new b41(this, 8));
            }
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        }
        rgj.d(window);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public CaptionInputDialogFragment(Context context, l13 l13, boolean z) {
        this();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(l13, "onOperationListener");
        this.e = context;
        this.f = l13;
        Object systemService = context.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.i = (InputMethodManager) systemService;
        this.g = z;
    }
}
