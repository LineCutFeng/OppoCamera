package com.oplus.gallery.explorepage.person;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.AttrRes;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonDetailHeaderView.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002R.\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R?\u0010!\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00178\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R?\u0010%\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00178\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 ¨\u0006&"}, d2 = {"Lcom/oplus/gallery/explorepage/person/PersonDetailHeaderView;", "Landroid/widget/RelativeLayout;", "Landroid/graphics/drawable/Drawable;", "drawable", "", "setContentImageDrawable", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "value", com.baidu.mapauto.auth.net.a.b, "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "getAlbumViewData", "()Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "setAlbumViewData", "(Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;)V", "albumViewData", "Landroid/view/View;", "b", "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "view", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newAlbumViewData", "e", "Lkotlin/jvm/functions/Function1;", "getProfileClickCallback", "()Lkotlin/jvm/functions/Function1;", "setProfileClickCallback", "(Lkotlin/jvm/functions/Function1;)V", "profileClickCallback", "f", "getTitleClickCallback", "setTitleClickCallback", "titleClickCallback", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonDetailHeaderView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonDetailHeaderView.kt\ncom/oplus/gallery/explorepage/person/PersonDetailHeaderView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,108:1\n329#2,4:109\n*S KotlinDebug\n*F\n+ 1 PersonDetailHeaderView.kt\ncom/oplus/gallery/explorepage/person/PersonDetailHeaderView\n*L\n72#1:109,4\n*E\n"})
/* loaded from: classes8.dex */
public final class PersonDetailHeaderView extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public AlbumViewData f13941a;
    public View b;
    public CharacterProfileView c;
    public Drawable d;
    public Function1<? super AlbumViewData, Unit> e;
    public Function1<? super AlbumViewData, Unit> f;

    /* compiled from: PersonDetailHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ AlbumViewData $this_apply;
        final /* synthetic */ PersonDetailHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PersonDetailHeaderView personDetailHeaderView, AlbumViewData albumViewData) {
            super(0);
            this.this$0 = personDetailHeaderView;
            this.$this_apply = albumViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Function1<AlbumViewData, Unit> profileClickCallback = this.this$0.getProfileClickCallback();
            if (profileClickCallback != null) {
                profileClickCallback.invoke(this.$this_apply);
            }
        }
    }

    /* compiled from: PersonDetailHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ AlbumViewData $this_apply;
        final /* synthetic */ PersonDetailHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PersonDetailHeaderView personDetailHeaderView, AlbumViewData albumViewData) {
            super(0);
            this.this$0 = personDetailHeaderView;
            this.$this_apply = albumViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Function1<AlbumViewData, Unit> titleClickCallback = this.this$0.getTitleClickCallback();
            if (titleClickCallback != null) {
                titleClickCallback.invoke(this.$this_apply);
            }
        }
    }

    /* compiled from: PersonDetailHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<Drawable, Unit> {
        final /* synthetic */ PersonDetailHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PersonDetailHeaderView personDetailHeaderView) {
            super(1);
            this.this$0 = personDetailHeaderView;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            invoke(drawable);
            return Unit.INSTANCE;
        }

        public final void invoke(Drawable drawable) {
            this.this$0.setContentImageDrawable(drawable);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PersonDetailHeaderView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* access modifiers changed from: private */
    public final void setContentImageDrawable(Drawable drawable) {
        int i;
        CharacterProfileView characterProfileView = this.c;
        CharacterProfileView characterProfileView2 = null;
        Drawable drawable2 = null;
        if (characterProfileView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("characterProfileView");
            characterProfileView = null;
        }
        characterProfileView.setProfileDrawable(drawable);
        if (drawable != null) {
            i = drawable.getAlpha();
        } else {
            i = 0;
        }
        CharacterProfileView characterProfileView3 = this.c;
        if (characterProfileView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("characterProfileView");
            characterProfileView3 = null;
        }
        characterProfileView3.f13932a.invalidate();
        if (i < 255) {
            CharacterProfileView characterProfileView4 = this.c;
            if (characterProfileView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("characterProfileView");
                characterProfileView4 = null;
            }
            Drawable drawable3 = this.d;
            if (drawable3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("placeHolderDrawable");
            } else {
                drawable2 = drawable3;
            }
            characterProfileView4.setProfileBackground(drawable2);
            return;
        }
        CharacterProfileView characterProfileView5 = this.c;
        if (characterProfileView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("characterProfileView");
        } else {
            characterProfileView2 = characterProfileView5;
        }
        characterProfileView2.setProfileBackgroundColor(0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x008c, code lost:
        if (r8 == null) goto L_0x008e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00a4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(java.lang.Boolean r7, boolean r8) {
        /*
            r6 = this;
            com.oplus.gallery.basebiz.uikit.AlbumViewData r0 = r6.f13941a
            java.lang.String r1 = "characterProfileView"
            r2 = 0
            if (r8 == 0) goto L_0x0035
            com.oplus.gallery.explorepage.person.CharacterProfileView r8 = r6.c
            if (r8 != 0) goto L_0x000f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r8 = r2
        L_0x000f:
            android.view.ViewGroup$LayoutParams r3 = r8.getLayoutParams()
            if (r3 == 0) goto L_0x002c
            android.widget.RelativeLayout$LayoutParams r3 = (android.widget.RelativeLayout.LayoutParams) r3
            android.content.res.Resources r4 = r6.getResources()
            int r5 = com.oplus.gallery.basebiz.R$dimen.base_album_set_fragment_item_view_horizontal_page_margin
            float r4 = r4.getDimension(r5)
            int r4 = (int) r4
            r3.setMarginEnd(r4)
            r3.setMarginStart(r4)
            r8.setLayoutParams(r3)
            goto L_0x0035
        L_0x002c:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r7 = "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams"
            r6.<init>(r7)
            throw r6
        L_0x0035:
            android.view.View r8 = r6.getView()
            r8.setTag(r0)
            r3 = 0
            if (r0 == 0) goto L_0x0095
            java.lang.String r4 = r0.getTitle()
            if (r4 == 0) goto L_0x004e
            int r4 = r4.length()
            if (r4 != 0) goto L_0x004c
            goto L_0x004e
        L_0x004c:
            r4 = r3
            goto L_0x004f
        L_0x004e:
            r4 = 1
        L_0x004f:
            if (r4 != 0) goto L_0x0056
            java.lang.String r8 = r0.getTitle()
            goto L_0x0060
        L_0x0056:
            android.content.Context r8 = r8.getContext()
            int r4 = com.oplus.gallery.basebiz.R$string.base_back_title_with_no_name
            java.lang.String r8 = r8.getString(r4)
        L_0x0060:
            com.oplus.gallery.explorepage.person.CharacterProfileView r4 = r6.c
            if (r4 != 0) goto L_0x0068
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r4 = r2
        L_0x0068:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            r4.setTitle(r8)
            com.oplus.aiunit.vision.ax1 r8 = r0.getThumbnail()
            java.lang.String r0 = "placeHolderDrawable"
            if (r8 == 0) goto L_0x008e
            com.oplus.gallery.explorepage.person.PersonDetailHeaderView$c r4 = new com.oplus.gallery.explorepage.person.PersonDetailHeaderView$c
            r4.<init>(r6)
            r8.e = r4
            android.graphics.drawable.Drawable r8 = r8.d()
            if (r8 != 0) goto L_0x008c
            android.graphics.drawable.Drawable r8 = r6.d
            if (r8 != 0) goto L_0x008c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r8 = r2
        L_0x008c:
            if (r8 != 0) goto L_0x0096
        L_0x008e:
            android.graphics.drawable.Drawable r8 = r6.d
            if (r8 != 0) goto L_0x0096
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L_0x0095:
            r8 = r2
        L_0x0096:
            r6.setContentImageDrawable(r8)
            com.oplus.gallery.explorepage.person.CharacterProfileView r6 = r6.c
            if (r6 != 0) goto L_0x00a1
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            goto L_0x00a2
        L_0x00a1:
            r2 = r6
        L_0x00a2:
            if (r7 == 0) goto L_0x00a8
            boolean r3 = r7.booleanValue()
        L_0x00a8:
            r2.setEditMode(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.explorepage.person.PersonDetailHeaderView.b(java.lang.Boolean, boolean):void");
    }

    public final AlbumViewData getAlbumViewData() {
        return this.f13941a;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super com.oplus.gallery.basebiz.uikit.AlbumViewData, kotlin.Unit>, kotlin.jvm.functions.Function1<com.oplus.gallery.basebiz.uikit.AlbumViewData, kotlin.Unit> */
    public final Function1<AlbumViewData, Unit> getProfileClickCallback() {
        return this.e;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super com.oplus.gallery.basebiz.uikit.AlbumViewData, kotlin.Unit>, kotlin.jvm.functions.Function1<com.oplus.gallery.basebiz.uikit.AlbumViewData, kotlin.Unit> */
    public final Function1<AlbumViewData, Unit> getTitleClickCallback() {
        return this.f;
    }

    public final View getView() {
        View view = this.b;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }

    public final void setAlbumViewData(AlbumViewData albumViewData) {
        if (albumViewData != null) {
            this.f13941a = albumViewData;
            CharacterProfileView characterProfileView = this.c;
            CharacterProfileView characterProfileView2 = null;
            if (characterProfileView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("characterProfileView");
                characterProfileView = null;
            }
            characterProfileView.setProfileClickCallback(new a(this, albumViewData));
            CharacterProfileView characterProfileView3 = this.c;
            if (characterProfileView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("characterProfileView");
            } else {
                characterProfileView2 = characterProfileView3;
            }
            characterProfileView2.setTitleClickCallback(new b(this, albumViewData));
        }
    }

    public final void setProfileClickCallback(Function1<? super AlbumViewData, Unit> function1) {
        this.e = function1;
    }

    public final void setTitleClickCallback(Function1<? super AlbumViewData, Unit> function1) {
        this.f = function1;
    }

    public final void setView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.b = view;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PersonDetailHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PersonDetailHeaderView(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PersonDetailHeaderView(android.content.Context r3, android.util.AttributeSet r4, int r5, int r6) {
        /*
            r2 = this;
            r0 = r6 & 2
            r1 = 0
            if (r0 == 0) goto L_0x0006
            r4 = r1
        L_0x0006:
            r6 = r6 & 4
            r0 = 0
            if (r6 == 0) goto L_0x000c
            r5 = r0
        L_0x000c:
            java.lang.String r6 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r6)
            r2.<init>(r3, r4, r5, r0)
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.oplus.gallery.explorepage.R$layout.explore_person_detail_header
            r5 = 1
            android.view.View r3 = r3.inflate(r4, r2, r5)
            int r4 = com.oplus.gallery.explorepage.R$id.explore_person_detail_header_profile
            android.view.View r4 = r3.findViewById(r4)
            java.lang.String r5 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            com.oplus.gallery.explorepage.person.CharacterProfileView r4 = (com.oplus.gallery.explorepage.person.CharacterProfileView) r4
            r2.c = r4
            android.content.res.Resources r4 = r3.getResources()
            int r5 = com.oplus.gallery.basebiz.R$drawable.main_person_head_placeholder
            android.graphics.drawable.Drawable r4 = r4.getDrawable(r5, r1)
            java.lang.String r5 = "getDrawable(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            r2.d = r4
            if (r4 != 0) goto L_0x0048
            java.lang.String r4 = "placeHolderDrawable"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            goto L_0x0049
        L_0x0048:
            r1 = r4
        L_0x0049:
            r2.setContentImageDrawable(r1)
            java.lang.String r4 = "apply(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            r2.setView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.explorepage.person.PersonDetailHeaderView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
