package com.oplus.gallery.albumsetpage.personpet.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import com.oplus.aiunit.vision.bk3;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qye;
import com.oplus.aiunit.vision.rye;
import com.oplus.aiunit.vision.uj2;
import com.oplus.aiunit.vision.zlk;
import com.oplus.aiunit.vision.zln;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.albumsetpage.R$dimen;
import com.oplus.gallery.albumsetpage.R$drawable;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.R$string;
import com.oplus.gallery.albumsetpage.base.util.HeadAndTailPagerSnapHelper;
import com.oplus.gallery.albumsetpage.base.widget.LinearItemGapDecoration;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$color;
import com.support.tips.R$id;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonPetAlbumSetHeaderView.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AB\u001b\b\u0016\u0012\u0006\u0010?\u001a\u00020>\u0012\b\u0010C\u001a\u0004\u0018\u00010B¢\u0006\u0004\b@\u0010DB#\b\u0016\u0012\u0006\u0010?\u001a\u00020>\u0012\b\u0010C\u001a\u0004\u0018\u00010B\u0012\u0006\u0010F\u001a\u00020E¢\u0006\u0004\b@\u0010GJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\b\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006J\u0018\u0010\t\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006J\b\u0010\u000b\u001a\u00020\nH\u0002R\u001b\u0010\u0011\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0019\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u0015R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8FX\u0002¢\u0006\f\n\u0004\b \u0010\u000e\u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\b%\u0010\u000e\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b*\u0010\u000e\u001a\u0004\b+\u0010,R\u001b\u00100\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b.\u0010\u000e\u001a\u0004\b/\u0010,R\u001b\u00105\u001a\u0002018BX\u0002¢\u0006\f\n\u0004\b2\u0010\u000e\u001a\u0004\b3\u00104R\u001b\u00108\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b6\u0010\u000e\u001a\u0004\b7\u0010,R\u001b\u0010=\u001a\u0002098BX\u0002¢\u0006\f\n\u0004\b:\u0010\u000e\u001a\u0004\b;\u0010<¨\u0006H"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/view/PersonPetAlbumSetHeaderView;", "Landroid/widget/LinearLayout;", "", "title", "", "setFaceTitle", "Lkotlin/Function0;", Constants.METHOD_CALLBACK, "setOnGroupTitleClickListener", "setonCreateGroupClickCallback", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "getItemDecoration", "Landroid/graphics/drawable/ColorDrawable;", "d", "Lkotlin/Lazy;", "getAshingMask", "()Landroid/graphics/drawable/ColorDrawable;", "ashingMask", "Landroid/view/animation/Interpolator;", "e", "getInEaseInterpolator", "()Landroid/view/animation/Interpolator;", "inEaseInterpolator", "f", "getOutEaseInterpolator", "outEaseInterpolator", "Lcom/coui/appcompat/tips/def/COUIDefaultTopTips;", "h", "getEmptyView", "()Lcom/coui/appcompat/tips/def/COUIDefaultTopTips;", "emptyView", "Landroidx/recyclerview/widget/RecyclerView;", "i", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/widget/TextView;", "j", "getFaceTitle", "()Landroid/widget/TextView;", "faceTitle", "Landroid/view/View;", "k", "getGroupName", "()Landroid/view/View;", "groupName", "l", "getCreateBtn", "createBtn", "Landroid/widget/ImageView;", "m", "getGoToNextView", "()Landroid/widget/ImageView;", "goToNextView", "n", "getEnterGroupSetView", "enterGroupSetView", "Landroid/view/ViewGroup;", "o", "getRootView", "()Landroid/view/ViewGroup;", "rootView", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonPetAlbumSetHeaderView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSetHeaderView.kt\ncom/oplus/gallery/albumsetpage/personpet/view/PersonPetAlbumSetHeaderView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,370:1\n162#2,8:371\n260#2:379\n260#2:380\n350#2:381\n368#2:382\n350#2:383\n368#2:384\n168#2,2:385\n162#2,8:387\n1#3:395\n95#4,14:396\n95#4,14:410\n95#4,14:424\n*S KotlinDebug\n*F\n+ 1 PersonPetAlbumSetHeaderView.kt\ncom/oplus/gallery/albumsetpage/personpet/view/PersonPetAlbumSetHeaderView\n*L\n141#1:371,8\n147#1:379\n155#1:380\n174#1:381\n174#1:382\n175#1:383\n175#1:384\n176#1:385,2\n179#1:387,8\n213#1:396,14\n220#1:410,14\n230#1:424,14\n*E\n"})
/* loaded from: classes8.dex */
public final class PersonPetAlbumSetHeaderView extends LinearLayout {
    public static final /* synthetic */ int s = 0;

    /* renamed from: a  reason: collision with root package name */
    public final int f13369a;
    public boolean b;
    public boolean c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final rye g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;
    public final Lazy o;
    public Pair<Integer, Integer> p;
    public Function0<Unit> q;
    public Function0<Unit> r;

    /* compiled from: PersonPetAlbumSetHeaderView.kt */
    @SourceDebugExtension({"SMAP\nPersonPetAlbumSetHeaderView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSetHeaderView.kt\ncom/oplus/gallery/albumsetpage/personpet/view/PersonPetAlbumSetHeaderView$ashingMask$2\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,370:1\n28#2:371\n*S KotlinDebug\n*F\n+ 1 PersonPetAlbumSetHeaderView.kt\ncom/oplus/gallery/albumsetpage/personpet/view/PersonPetAlbumSetHeaderView$ashingMask$2\n*L\n83#1:371\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<ColorDrawable> {
        final /* synthetic */ PersonPetAlbumSetHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView) {
            super(0);
            this.this$0 = personPetAlbumSetHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorDrawable invoke() {
            return new ColorDrawable(this.this$0.f13369a);
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<View> {
        final /* synthetic */ PersonPetAlbumSetHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView) {
            super(0);
            this.this$0 = personPetAlbumSetHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.getRootView().findViewById(R$id.action);
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<COUIDefaultTopTips> {
        final /* synthetic */ PersonPetAlbumSetHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView) {
            super(0);
            this.this$0 = personPetAlbumSetHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIDefaultTopTips invoke() {
            return (COUIDefaultTopTips) this.this$0.getRootView().findViewById(com.oplus.gallery.albumsetpage.R$id.group_empty_tips);
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<View> {
        final /* synthetic */ PersonPetAlbumSetHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView) {
            super(0);
            this.this$0 = personPetAlbumSetHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.getRootView().findViewById(com.oplus.gallery.albumsetpage.R$id.enter_group_set);
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<TextView> {
        final /* synthetic */ PersonPetAlbumSetHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView) {
            super(0);
            this.this$0 = personPetAlbumSetHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.getRootView().findViewById(com.oplus.gallery.albumsetpage.R$id.person_pet_title);
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "forceRefreshHeadUI";
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<ImageView> {
        final /* synthetic */ PersonPetAlbumSetHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView) {
            super(0);
            this.this$0 = personPetAlbumSetHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.getRootView().findViewById(com.oplus.gallery.albumsetpage.R$id.goto_next);
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<View> {
        final /* synthetic */ PersonPetAlbumSetHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView) {
            super(0);
            this.this$0 = personPetAlbumSetHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.getRootView().findViewById(com.oplus.gallery.albumsetpage.R$id.group_name);
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<PathInterpolator> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PathInterpolator invoke() {
            return new PathInterpolator(0.3f, 0.1f, 0.0f, 1.0f);
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<PathInterpolator> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PathInterpolator invoke() {
            return new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<RecyclerView> {
        final /* synthetic */ PersonPetAlbumSetHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView) {
            super(0);
            this.this$0 = personPetAlbumSetHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final RecyclerView invoke() {
            return (RecyclerView) this.this$0.getRootView().findViewById(com.oplus.gallery.albumsetpage.R$id.group_recycler_view);
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<ViewGroup> {
        final /* synthetic */ PersonPetAlbumSetHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView) {
            super(0);
            this.this$0 = personPetAlbumSetHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewGroup invoke() {
            View inflate = LayoutInflater.from(this.this$0.getContext()).inflate(R$layout.album_person_pet_set_header_view_layout, (ViewGroup) this.this$0, true);
            Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) inflate;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public PersonPetAlbumSetHeaderView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ColorDrawable getAshingMask() {
        return (ColorDrawable) this.d.getValue();
    }

    private final View getCreateBtn() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    /* access modifiers changed from: private */
    public final COUIDefaultTopTips getEmptyView() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUIDefaultTopTips) value;
    }

    private final View getEnterGroupSetView() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final TextView getFaceTitle() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final ImageView getGoToNextView() {
        Object value = this.m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final View getGroupName() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final Interpolator getInEaseInterpolator() {
        return (Interpolator) this.e.getValue();
    }

    private final RecyclerView.ItemDecoration getItemDecoration() {
        return new LinearItemGapDecoration(getContext().getResources().getDimensionPixelSize(R$dimen.albumsetpage_person_pet_group_album_set_item_view_horizontal_gap), 0, ResourceUtils.e(getContext()));
    }

    private final Interpolator getOutEaseInterpolator() {
        return (Interpolator) this.f.getValue();
    }

    /* access modifiers changed from: private */
    public final ViewGroup getRootView() {
        return (ViewGroup) this.o.getValue();
    }

    public final AnimatorSet c(ViewGroup viewGroup) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(viewGroup, "scaleX", 1.0f, 0.8f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(viewGroup, "scaleY", 1.0f, 0.8f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(viewGroup, "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(167L);
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3);
        animatorSet.setInterpolator(getOutEaseInterpolator());
        return animatorSet;
    }

    public final void d(boolean z, boolean z2) {
        boolean z3;
        int i2;
        int i3;
        int i4;
        int i5;
        this.b = z;
        RecyclerView recyclerView = getRecyclerView();
        if (!z2 && z) {
            z3 = false;
        } else {
            z3 = true;
        }
        recyclerView.setClickable(z3);
        recyclerView.setOnTouchListener(new View.OnTouchListener(z2, z) { // from class: com.oplus.aiunit.vision.oye

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ boolean f8274a;
            public final /* synthetic */ boolean b;

            {
                this.f8274a = r1;
                this.b = r2;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i6 = PersonPetAlbumSetHeaderView.s;
                if (this.f8274a) {
                    return false;
                }
                return this.b;
            }
        });
        getGoToNextView().setOnTouchListener(new View.OnTouchListener(z) { // from class: com.oplus.aiunit.vision.pye

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ boolean f8742a;

            {
                this.f8742a = r1;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i6 = PersonPetAlbumSetHeaderView.s;
                return this.f8742a;
            }
        });
        int i6 = R$color.coui_color_label_primary;
        int i7 = R$color.coui_color_label_tertiary;
        TextView faceTitle = getFaceTitle();
        Context context = faceTitle.getContext();
        if (!z || !z2) {
            i2 = i6;
        } else {
            i2 = i7;
        }
        faceTitle.setTextColor(COUIContextUtil.getColor(context, i2));
        TextView textView = (TextView) getRootView().findViewById(com.oplus.gallery.albumsetpage.R$id.group_name);
        Context context2 = textView.getContext();
        if (z && !z2) {
            i6 = i7;
        }
        textView.setTextColor(COUIContextUtil.getColor(context2, i6));
        ImageView goToNextView = getGoToNextView();
        if (getEmptyView().getVisibility() == 0) {
            goToNextView.setVisibility(8);
            getEnterGroupSetView().setEnabled(false);
        } else {
            goToNextView.setVisibility(0);
            getEnterGroupSetView().setEnabled(true);
        }
        if (z) {
            goToNextView.setColorFilter(getAshingMask().getColor());
        } else {
            goToNextView.clearColorFilter();
        }
        COUIDefaultTopTips emptyView = getEmptyView();
        if (z) {
            i3 = R$drawable.album_person_pet_group_disable_icon;
        } else {
            i3 = R$drawable.album_person_pet_group_icon;
        }
        emptyView.setStartIcon(ResourcesCompat.getDrawable(emptyView.getResources(), i3, emptyView.getContext().getTheme()));
        Context context3 = emptyView.getContext();
        if (z) {
            i4 = R$attr.couiColorLabelTertiary;
        } else {
            i4 = R$attr.couiColorLabelSecondary;
        }
        emptyView.setTipsTextColor(COUIContextUtil.getAttrColor(context3, i4));
        Context context4 = emptyView.getContext();
        if (z) {
            i5 = R$attr.couiColorDisable;
        } else {
            i5 = R$attr.couiColorLabelTheme;
        }
        emptyView.setPositiveButtonColor(COUIContextUtil.getAttrColor(context4, i5));
        getCreateBtn().setEnabled(!z);
        emptyView.setNegativeButton(null);
    }

    public final void e() {
        COUIDefaultTopTips emptyView = getEmptyView();
        kg8.c("PersonPetAlbumSetHeaderView", 3, f.INSTANCE);
        emptyView.setTipsText(emptyView.getContext().getString(R$string.create_person_pet_group_view_desc));
        emptyView.requestLayout();
    }

    public final void f() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int i3;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int i4;
        int i5;
        Resources resources = getResources();
        int i6 = com.oplus.gallery.basebiz.R$dimen.base_person_pet_group_title_padding_h;
        int dimensionPixelSize = resources.getDimensionPixelSize(i6);
        View groupName = getGroupName();
        ViewGroup.LayoutParams layoutParams = getGroupName().getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = null;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            i2 = marginLayoutParams.topMargin;
        } else {
            i2 = 0;
        }
        ViewGroup.LayoutParams layoutParams2 = getGroupName().getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        } else {
            marginLayoutParams2 = null;
        }
        if (marginLayoutParams2 != null) {
            i3 = marginLayoutParams2.bottomMargin;
        } else {
            i3 = 0;
        }
        zln.o(groupName, dimensionPixelSize, i2, dimensionPixelSize, i3);
        TextView faceTitle = getFaceTitle();
        ViewGroup.LayoutParams layoutParams3 = getFaceTitle().getLayoutParams();
        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
        } else {
            marginLayoutParams3 = null;
        }
        if (marginLayoutParams3 != null) {
            i4 = marginLayoutParams3.topMargin;
        } else {
            i4 = 0;
        }
        ViewGroup.LayoutParams layoutParams4 = getFaceTitle().getLayoutParams();
        if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
        }
        if (marginLayoutParams4 != null) {
            i5 = marginLayoutParams4.bottomMargin;
        } else {
            i5 = 0;
        }
        zln.o(faceTitle, dimensionPixelSize, i4, dimensionPixelSize, i5);
        getEnterGroupSetView().setPadding(dimensionPixelSize, getEnterGroupSetView().getPaddingTop(), dimensionPixelSize, getEnterGroupSetView().getPaddingBottom());
        RecyclerView recyclerView = getRecyclerView();
        int dimensionPixelSize2 = recyclerView.getContext().getResources().getDimensionPixelSize(i6);
        recyclerView.setPadding(dimensionPixelSize2, recyclerView.getPaddingTop(), dimensionPixelSize2, recyclerView.getPaddingBottom());
        if (recyclerView.getItemDecorationCount() > 0 && !recyclerView.isComputingLayout()) {
            for (int itemDecorationCount = recyclerView.getItemDecorationCount() - 1; -1 < itemDecorationCount; itemDecorationCount--) {
                recyclerView.removeItemDecoration(recyclerView.getItemDecorationAt(itemDecorationCount));
            }
        }
        recyclerView.addItemDecoration(getItemDecoration());
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeChanged(0, adapter.getItemCount());
        }
        getRecyclerView().post(new bk3(this, 3));
        e();
    }

    public final void g() {
        boolean z;
        if (getEmptyView().getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i();
            getEmptyView().addOnLayoutChangeListener(this.g);
        }
    }

    public final RecyclerView getRecyclerView() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final void h(boolean z) {
        if (z) {
            if (this.c) {
                getEmptyView().setVisibility(0);
            } else {
                RecyclerView recyclerView = getRecyclerView();
                int intValue = this.p.getFirst().intValue();
                int intValue2 = this.p.getSecond().intValue();
                ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
                layoutParams.width = intValue;
                layoutParams.height = intValue2;
                recyclerView.setLayoutParams(layoutParams);
                ObjectAnimator ofInt = ObjectAnimator.ofInt(recyclerView, "height", recyclerView.getHeight(), 0);
                ofInt.setDuration(400L);
                ofInt.addUpdateListener(new qye(recyclerView, 0));
                Intrinsics.checkNotNullExpressionValue(ofInt, "apply(...)");
                ofInt.addListener(new m(this, recyclerView));
                ofInt.start();
                COUIDefaultTopTips emptyView = getEmptyView();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(emptyView, "scaleX", 0.8f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(emptyView, "scaleY", 0.8f, 1.0f);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(emptyView, "alpha", 0.0f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(400L);
                animatorSet.setInterpolator(getInEaseInterpolator());
                animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3);
                animatorSet.addListener(new n(this));
                animatorSet.start();
            }
            getGoToNextView().setVisibility(8);
            getEnterGroupSetView().setEnabled(false);
        } else {
            if (this.c) {
                getEmptyView().setVisibility(8);
            } else {
                AnimatorSet c2 = c(getEmptyView());
                c2.addListener(new o(this));
                c2.start();
            }
            getRecyclerView().post(new bk3(this, 3));
            getGoToNextView().setVisibility(0);
            getEnterGroupSetView().setEnabled(true);
        }
        this.c = false;
    }

    public final void i() {
        boolean z;
        if (getEmptyView().getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            getEmptyView().removeOnLayoutChangeListener(this.g);
        }
    }

    public final void setFaceTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "title");
        getFaceTitle().setText(str);
    }

    public final void setOnGroupTitleClickListener(Function0<Unit> function0) {
        this.q = function0;
    }

    public final void setonCreateGroupClickCallback(Function0<Unit> function0) {
        this.r = function0;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public PersonPetAlbumSetHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PersonPetAlbumSetHeaderView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13369a = getContext().getColor(com.oplus.gallery.framework.abilities.draganddrop.R$color.common_drag_item_selected_mask);
        this.c = true;
        this.d = LazyKt.lazy(new a(this));
        this.e = LazyKt.lazy(i.INSTANCE);
        this.f = LazyKt.lazy(j.INSTANCE);
        this.g = new rye(this, 0);
        this.h = LazyKt.lazy(new c(this));
        this.i = LazyKt.lazy(new k(this));
        this.j = LazyKt.lazy(new e(this));
        this.k = LazyKt.lazy(new h(this));
        this.l = LazyKt.lazy(new b(this));
        this.m = LazyKt.lazy(new g(this));
        this.n = LazyKt.lazy(new d(this));
        this.o = LazyKt.lazy(new l(this));
        this.p = new Pair<>(-1, -2);
        View enterGroupSetView = getEnterGroupSetView();
        bt7.a(null, enterGroupSetView, new COUIPressFeedbackHelper(enterGroupSetView, 0));
        enterGroupSetView.setOnClickListener(new uj2(this, 1));
        COUIDefaultTopTips emptyView = getEmptyView();
        emptyView.setCardBackgroundColor(context.getColor(com.oplus.gallery.basebiz.R$color.common_card_background_color));
        emptyView.setTipsText(context.getString(R$string.create_person_pet_group_view_desc));
        emptyView.setPositiveButton(context.getResources().getString(com.oplus.gallery.basebiz.R$string.create_group_photo));
        emptyView.setPositiveButtonListener(new zlk(this, 3));
        d(false, false);
        RecyclerView recyclerView = getRecyclerView();
        recyclerView.addItemDecoration(getItemDecoration());
        recyclerView.setClipToPadding(false);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.base_person_pet_group_title_padding_h);
        recyclerView.setPadding(dimensionPixelSize, recyclerView.getPaddingTop(), dimensionPixelSize, recyclerView.getPaddingBottom());
        new HeadAndTailPagerSnapHelper().attachToRecyclerView(recyclerView);
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 PersonPetAlbumSetHeaderView.kt\ncom/oplus/gallery/albumsetpage/personpet/view/PersonPetAlbumSetHeaderView\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n*L\n1#1,137:1\n99#2:138\n215#3:139\n214#3:141\n98#4:140\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class m implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PersonPetAlbumSetHeaderView f13370a;
        public final /* synthetic */ RecyclerView b;

        public m(PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView, RecyclerView recyclerView) {
            this.f13370a = personPetAlbumSetHeaderView;
            this.b = recyclerView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i = PersonPetAlbumSetHeaderView.s;
            PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView = this.f13370a;
            personPetAlbumSetHeaderView.getRecyclerView().setAlpha(1.0f);
            personPetAlbumSetHeaderView.getRecyclerView().setScaleX(1.0f);
            personPetAlbumSetHeaderView.getRecyclerView().setScaleY(1.0f);
            RecyclerView recyclerView = personPetAlbumSetHeaderView.getRecyclerView();
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            recyclerView.setLayoutParams(layoutParams);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            int i = PersonPetAlbumSetHeaderView.s;
            this.f13370a.c(this.b).start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 PersonPetAlbumSetHeaderView.kt\ncom/oplus/gallery/albumsetpage/personpet/view/PersonPetAlbumSetHeaderView\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n220#5:141\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class n implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PersonPetAlbumSetHeaderView f13371a;

        public n(PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView) {
            this.f13371a = personPetAlbumSetHeaderView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.f13371a.getEmptyView().setVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 PersonPetAlbumSetHeaderView.kt\ncom/oplus/gallery/albumsetpage/personpet/view/PersonPetAlbumSetHeaderView\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n230#5:141\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class o implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PersonPetAlbumSetHeaderView f13372a;

        public o(PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView) {
            this.f13372a = personPetAlbumSetHeaderView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.f13372a.getEmptyView().setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }
}
