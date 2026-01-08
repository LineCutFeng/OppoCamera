package com.oplus.gallery.albumsetpage.personpet.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MarginLayoutParamsCompat;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.aiunit.vision.bt7;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.albumsetpage.R$dimen;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetDetailAlbumHeaderView;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonPetDetailAlbumHeaderView.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105B\u001b\b\u0016\u0012\u0006\u00103\u001a\u000202\u0012\b\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b4\u00108B#\b\u0016\u0012\u0006\u00103\u001a\u000202\u0012\b\u00107\u001a\u0004\u0018\u000106\u0012\u0006\u00109\u001a\u00020\u0002¢\u0006\u0004\b4\u0010:J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0010\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\fR\u001b\u0010\u0016\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0019\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010!\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u001dR\u001b\u0010$\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u001dR\u001b\u0010)\u001a\u00020%8BX\u0002¢\u0006\f\n\u0004\b&\u0010\u0013\u001a\u0004\b'\u0010(R\u001b\u0010,\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b*\u0010\u0013\u001a\u0004\b+\u0010\u001dR\u001b\u00101\u001a\u00020-8BX\u0002¢\u0006\f\n\u0004\b.\u0010\u0013\u001a\u0004\b/\u00100¨\u0006;"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/view/PersonPetDetailAlbumHeaderView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "getWindowWidth", "getAlbumNameTextViewMaxWidth", "Lkotlin/Function0;", "", Constants.METHOD_CALLBACK, "setRenameClickCallback", "Landroid/graphics/drawable/Drawable;", "cover", "setAlbumCover", "", GalleryOpenProvider.COLUMN_COUNT, "setAlbumCount", "relation", "setAlbumRelation", "Landroid/view/ViewGroup;", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getRootView", "()Landroid/view/ViewGroup;", "rootView", "b", "getAlbumCover", "albumCover", "Landroid/widget/TextView;", "c", "getAlbumName", "()Landroid/widget/TextView;", SmartOpenProvider.COLUMN_ALBUM_NAME, "d", "getAlbumDefaultName", "albumDefaultName", "e", "getAlbumRelation", "albumRelation", "Landroid/view/View;", "f", "getAlbumSplitLine", "()Landroid/view/View;", "albumSplitLine", "g", "getAlbumCount", "albumCount", "Landroid/widget/Button;", "h", "getAlbumRenameBtn", "()Landroid/widget/Button;", "albumRenameBtn", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonPetDetailAlbumHeaderView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetDetailAlbumHeaderView.kt\ncom/oplus/gallery/albumsetpage/personpet/view/PersonPetDetailAlbumHeaderView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,124:1\n379#2,2:125\n392#2,2:127\n379#2,2:129\n392#2,2:131\n262#2,2:133\n262#2,2:135\n*S KotlinDebug\n*F\n+ 1 PersonPetDetailAlbumHeaderView.kt\ncom/oplus/gallery/albumsetpage/personpet/view/PersonPetDetailAlbumHeaderView\n*L\n75#1:125,2\n75#1:127,2\n78#1:129,2\n78#1:131,2\n112#1:133,2\n122#1:135,2\n*E\n"})
/* loaded from: classes8.dex */
public final class PersonPetDetailAlbumHeaderView extends ConstraintLayout {
    public static final /* synthetic */ int j = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13375a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public Function0<Unit> i;

    /* compiled from: PersonPetDetailAlbumHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<TextView> {
        final /* synthetic */ PersonPetDetailAlbumHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PersonPetDetailAlbumHeaderView personPetDetailAlbumHeaderView) {
            super(0);
            this.this$0 = personPetDetailAlbumHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.getRootView().findViewById(R$id.album_header_count);
        }
    }

    /* compiled from: PersonPetDetailAlbumHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<ViewGroup> {
        final /* synthetic */ PersonPetDetailAlbumHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PersonPetDetailAlbumHeaderView personPetDetailAlbumHeaderView) {
            super(0);
            this.this$0 = personPetDetailAlbumHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewGroup invoke() {
            return (ViewGroup) this.this$0.getRootView().findViewById(R$id.album_cover);
        }
    }

    /* compiled from: PersonPetDetailAlbumHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<TextView> {
        final /* synthetic */ PersonPetDetailAlbumHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PersonPetDetailAlbumHeaderView personPetDetailAlbumHeaderView) {
            super(0);
            this.this$0 = personPetDetailAlbumHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.getRootView().findViewById(R$id.album_header_default_name);
        }
    }

    /* compiled from: PersonPetDetailAlbumHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<TextView> {
        final /* synthetic */ PersonPetDetailAlbumHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PersonPetDetailAlbumHeaderView personPetDetailAlbumHeaderView) {
            super(0);
            this.this$0 = personPetDetailAlbumHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.getRootView().findViewById(R$id.album_header_name);
        }
    }

    /* compiled from: PersonPetDetailAlbumHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<TextView> {
        final /* synthetic */ PersonPetDetailAlbumHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PersonPetDetailAlbumHeaderView personPetDetailAlbumHeaderView) {
            super(0);
            this.this$0 = personPetDetailAlbumHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.getRootView().findViewById(R$id.album_header_relation);
        }
    }

    /* compiled from: PersonPetDetailAlbumHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Button> {
        final /* synthetic */ PersonPetDetailAlbumHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PersonPetDetailAlbumHeaderView personPetDetailAlbumHeaderView) {
            super(0);
            this.this$0 = personPetDetailAlbumHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Button invoke() {
            return (Button) this.this$0.getRootView().findViewById(R$id.album_header_rename_btn);
        }
    }

    /* compiled from: PersonPetDetailAlbumHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<View> {
        final /* synthetic */ PersonPetDetailAlbumHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(PersonPetDetailAlbumHeaderView personPetDetailAlbumHeaderView) {
            super(0);
            this.this$0 = personPetDetailAlbumHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.getRootView().findViewById(R$id.album_split_line);
        }
    }

    /* compiled from: PersonPetDetailAlbumHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<ViewGroup> {
        final /* synthetic */ PersonPetDetailAlbumHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(PersonPetDetailAlbumHeaderView personPetDetailAlbumHeaderView) {
            super(0);
            this.this$0 = personPetDetailAlbumHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewGroup invoke() {
            View inflate = LayoutInflater.from(this.this$0.getContext()).inflate(R$layout.album_person_pet_detail_header_view_layout, (ViewGroup) this.this$0, true);
            Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) inflate;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public PersonPetDetailAlbumHeaderView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final TextView getAlbumCount() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final ViewGroup getAlbumCover() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    private final TextView getAlbumDefaultName() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getAlbumName() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final int getAlbumNameTextViewMaxWidth() {
        int i;
        int i2;
        int i3;
        ViewGroup.LayoutParams layoutParams = getAlbumName().getLayoutParams();
        int i4 = 0;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            i = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams);
        } else {
            i = 0;
        }
        ViewGroup.LayoutParams layoutParams2 = getAlbumName().getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            i2 = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams2);
        } else {
            i2 = 0;
        }
        int i5 = i + i2;
        int paddingEnd = getAlbumName().getPaddingEnd() + getAlbumName().getPaddingStart();
        ViewGroup.LayoutParams layoutParams3 = getAlbumRenameBtn().getLayoutParams();
        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
            i3 = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams3);
        } else {
            i3 = 0;
        }
        ViewGroup.LayoutParams layoutParams4 = getAlbumRenameBtn().getLayoutParams();
        if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
            i4 = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams4);
        }
        int i6 = i3 + i4;
        return getWindowWidth() - ((int) (((float) (((i5 + paddingEnd) + i6) + (getAlbumRenameBtn().getPaddingEnd() + getAlbumRenameBtn().getPaddingStart()))) + getResources().getDimension(R$dimen.album_person_pet_detail_fragment_header_btn_size)));
    }

    private final TextView getAlbumRelation() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final Button getAlbumRenameBtn() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Button) value;
    }

    private final View getAlbumSplitLine() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    /* access modifiers changed from: private */
    public final ViewGroup getRootView() {
        return (ViewGroup) this.f13375a.getValue();
    }

    private final int getWindowWidth() {
        return getContext().getResources().getDisplayMetrics().widthPixels;
    }

    public final void b(String str, boolean z) {
        getAlbumName().setText(str);
        if (z) {
            getAlbumDefaultName().setText(str);
            getAlbumRenameBtn().setVisibility(0);
            getAlbumDefaultName().setVisibility(4);
            return;
        }
        getAlbumRenameBtn().setVisibility(8);
        getAlbumDefaultName().setVisibility(8);
    }

    public final void setAlbumCount(String str) {
        getAlbumCount().setVisibility(8);
    }

    public final void setAlbumCover(Drawable drawable) {
        getAlbumCover().setBackground(drawable);
    }

    public final void setAlbumRelation(String str) {
        boolean z;
        getAlbumRelation().setText(str);
        int i = 0;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 8;
        }
        getAlbumRelation().setVisibility(i);
        getAlbumSplitLine().setVisibility(8);
    }

    public final void setRenameClickCallback(Function0<Unit> function0) {
        this.i = function0;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public PersonPetDetailAlbumHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PersonPetDetailAlbumHeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13375a = LazyKt.lazy(new h(this));
        this.b = LazyKt.lazy(new b(this));
        this.c = LazyKt.lazy(new d(this));
        this.d = LazyKt.lazy(new c(this));
        this.e = LazyKt.lazy(new e(this));
        this.f = LazyKt.lazy(new g(this));
        this.g = LazyKt.lazy(new a(this));
        this.h = LazyKt.lazy(new f(this));
        Button button = (Button) getRootView().findViewById(R$id.album_header_rename_btn);
        bt7.a(null, button, new COUIPressFeedbackHelper(button, 0));
        button.setOnClickListener(new View.OnClickListener(button) { // from class: com.oplus.aiunit.vision.i0f
            public final /* synthetic */ Button b;

            {
                this.b = r2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                int i3 = PersonPetDetailAlbumHeaderView.j;
                PersonPetDetailAlbumHeaderView personPetDetailAlbumHeaderView = PersonPetDetailAlbumHeaderView.this;
                Intrinsics.checkNotNullParameter(personPetDetailAlbumHeaderView, "this$0");
                Function0<Unit> function0 = personPetDetailAlbumHeaderView.i;
                if (function0 != null) {
                    function0.invoke();
                }
                StringBuilder sb = new StringBuilder("clicked: ");
                Function0<Unit> function02 = personPetDetailAlbumHeaderView.i;
                if (function02 != null) {
                    i2 = function02.hashCode();
                } else {
                    i2 = 0;
                }
                sb.append(i2);
                sb.append(" + ");
                sb.append(this.b.hashCode());
                kg8.e("PersonPetDetailAlbumHeaderView", sb.toString(), null);
            }
        });
        getAlbumName().setMaxWidth(getAlbumNameTextViewMaxWidth());
    }
}
