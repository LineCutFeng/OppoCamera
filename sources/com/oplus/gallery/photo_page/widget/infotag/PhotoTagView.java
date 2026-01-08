package com.oplus.gallery.photo_page.widget.infotag;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.oplus.aiunit.vision.czg;
import com.oplus.aiunit.vision.dzg;
import com.oplus.aiunit.vision.gof;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mo0;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.qi8;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$style;
import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoTagView.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0019B'\b\u0007\u0012\u0006\u0010/\u001a\u00020.\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\b\b\u0002\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0014\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0014\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fR*\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!R\u001b\u0010%\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010!R\u0014\u0010)\u001a\u00020&8BX\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0013\u0010-\u001a\u0004\u0018\u00010*8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u00066"}, d2 = {"Lcom/oplus/gallery/photo_page/widget/infotag/PhotoTagView;", "Landroid/widget/LinearLayout;", "Lcom/oplus/aiunit/vision/dzg;", "drawableRes", "", "setStartDrawable", "setEndDrawable", "", "getTag", "", "alpha", "setAlpha", "Lcom/oplus/gallery/photo_page/widget/infotag/PhotoTagView$b;", "content", "setContent", "Lcom/oplus/aiunit/vision/czg;", "value", com.baidu.mapauto.auth.net.a.b, "Lcom/oplus/aiunit/vision/czg;", "getTheme", "()Lcom/oplus/aiunit/vision/czg;", "setTheme", "(Lcom/oplus/aiunit/vision/czg;)V", "theme", "Landroidx/appcompat/widget/AppCompatTextView;", "b", "Lkotlin/Lazy;", "getTextView", "()Landroidx/appcompat/widget/AppCompatTextView;", "textView", "Landroidx/appcompat/widget/AppCompatImageView;", "c", "getStartImageView", "()Landroidx/appcompat/widget/AppCompatImageView;", "startImageView", "d", "getEndImageView", "endImageView", "", "getHasDrawable", "()Z", "hasDrawable", "", "getText", "()Ljava/lang/CharSequence;", "text", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoTagView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTagView.kt\ncom/oplus/gallery/photo_page/widget/infotag/PhotoTagView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,323:1\n260#2:324\n262#2,2:325\n147#2,8:328\n147#2,8:336\n147#2,8:344\n1#3:327\n*S KotlinDebug\n*F\n+ 1 PhotoTagView.kt\ncom/oplus/gallery/photo_page/widget/infotag/PhotoTagView\n*L\n64#1:324\n170#1:325,2\n180#1:328,8\n184#1:336,8\n188#1:344,8\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoTagView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public czg f14659a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public b e;
    public dzg f;
    public dzg g;

    /* compiled from: PhotoTagView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends ViewOutlineProvider {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoTagView f14660a;

        public a(PhotoTagView photoTagView) {
            this.f14660a = photoTagView;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(outline, "outline");
            PhotoTagView photoTagView = this.f14660a;
            Rect rect = new Rect(0, 0, photoTagView.getWidth(), photoTagView.getHeight());
            Rect rect2 = ogj.f8043a;
            outline.setRoundRect(rect, ogj.i * 4.0f);
        }
    }

    /* compiled from: PhotoTagView.kt */
    /* loaded from: classes8.dex */
    public interface b {

        /* compiled from: PhotoTagView.kt */
        /* loaded from: classes8.dex */
        public static final class a implements b {

            /* renamed from: a  reason: collision with root package name */
            public final gof f14661a;
            public final dzg b;
            public final dzg c;
            public final dzg d;
            public final String e;
            public final Pair<Integer, Integer> f;
            public final Function0<Unit> g;

            public a() {
                throw null;
            }

            public a(gof gof, dzg dzg, Pair pair, int i) {
                pair = (i & 32) != 0 ? null : pair;
                Intrinsics.checkNotNullParameter(gof, "tagType");
                Intrinsics.checkNotNullParameter(dzg, "res");
                this.f14661a = gof;
                this.b = dzg;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = pair;
                this.g = null;
            }

            @Override // com.oplus.gallery.photo_page.widget.infotag.PhotoTagView.b
            public final CharSequence a(Context context, czg czg) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(czg, "theme");
                int b = this.b.b(Intrinsics.areEqual(czg, czg.d));
                if (context == null) {
                    kg8.K("TextUtil", "generateImageSpan, can't generate image span because context is null", null);
                    return "";
                }
                mo0 mo0 = new mo0(context, b);
                SpannableString spannableString = new SpannableString("​spannable_str");
                spannableString.setSpan(mo0, 1, 14, 18);
                return spannableString;
            }

            @Override // com.oplus.gallery.photo_page.widget.infotag.PhotoTagView.b
            public final Function0<Unit> b() {
                return this.g;
            }

            @Override // com.oplus.gallery.photo_page.widget.infotag.PhotoTagView.b
            public final dzg c() {
                return this.d;
            }

            @Override // com.oplus.gallery.photo_page.widget.infotag.PhotoTagView.b
            public final gof d() {
                return this.f14661a;
            }

            @Override // com.oplus.gallery.photo_page.widget.infotag.PhotoTagView.b
            public final Pair<Integer, Integer> e() {
                return this.f;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                if (Intrinsics.areEqual(this.f14661a, aVar.f14661a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f) && Intrinsics.areEqual(this.g, aVar.g)) {
                    return true;
                }
                return false;
            }

            @Override // com.oplus.gallery.photo_page.widget.infotag.PhotoTagView.b
            public final dzg f() {
                return this.c;
            }

            @Override // com.oplus.gallery.photo_page.widget.infotag.PhotoTagView.b
            public final String getContentDescription() {
                return this.e;
            }

            public final int hashCode() {
                int i;
                int i2;
                int i3;
                int i4;
                int hashCode = (this.b.hashCode() + (this.f14661a.hashCode() * 31)) * 31;
                int i5 = 0;
                dzg dzg = this.c;
                if (dzg == null) {
                    i = 0;
                } else {
                    i = dzg.hashCode();
                }
                int i6 = (hashCode + i) * 31;
                dzg dzg2 = this.d;
                if (dzg2 == null) {
                    i2 = 0;
                } else {
                    i2 = dzg2.hashCode();
                }
                int i7 = (i6 + i2) * 31;
                String str = this.e;
                if (str == null) {
                    i3 = 0;
                } else {
                    i3 = str.hashCode();
                }
                int i8 = (i7 + i3) * 31;
                Pair<Integer, Integer> pair = this.f;
                if (pair == null) {
                    i4 = 0;
                } else {
                    i4 = pair.hashCode();
                }
                int i9 = (i8 + i4) * 31;
                Function0<Unit> function0 = this.g;
                if (function0 != null) {
                    i5 = function0.hashCode();
                }
                return i9 + i5;
            }

            public final String toString() {
                return "Image(tagType=" + this.f14661a + ", res=" + this.b + ", startDrawableRes=" + this.c + ", endDrawableRes=" + this.d + ", contentDescription=" + this.e + ", horizontalPadding=" + this.f + ", clickFunction=" + this.g + ')';
            }
        }

        /* compiled from: PhotoTagView.kt */
        /* renamed from: com.oplus.gallery.photo_page.widget.infotag.PhotoTagView$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0900b implements b {

            /* renamed from: a  reason: collision with root package name */
            public final gof f14662a;
            public final String b;
            public final dzg c;
            public final dzg d;
            public final String e;
            public final Pair<Integer, Integer> f;
            public final Function0<Unit> g;

            public C0900b() {
                throw null;
            }

            public C0900b(gof.a aVar, String str, dzg dzg, dzg dzg2, String str2, PhotoDetailsInfoSection.a aVar2, int i) {
                dzg = (i & 4) != 0 ? null : dzg;
                dzg2 = (i & 8) != 0 ? null : dzg2;
                str2 = (i & 16) != 0 ? str : str2;
                aVar2 = (i & 64) != 0 ? null : aVar2;
                Intrinsics.checkNotNullParameter(aVar, "tagType");
                Intrinsics.checkNotNullParameter(str, "text");
                this.f14662a = aVar;
                this.b = str;
                this.c = dzg;
                this.d = dzg2;
                this.e = str2;
                this.f = null;
                this.g = aVar2;
            }

            @Override // com.oplus.gallery.photo_page.widget.infotag.PhotoTagView.b
            public final CharSequence a(Context context, czg czg) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(czg, "theme");
                return this.b;
            }

            @Override // com.oplus.gallery.photo_page.widget.infotag.PhotoTagView.b
            public final Function0<Unit> b() {
                return this.g;
            }

            @Override // com.oplus.gallery.photo_page.widget.infotag.PhotoTagView.b
            public final dzg c() {
                return this.d;
            }

            @Override // com.oplus.gallery.photo_page.widget.infotag.PhotoTagView.b
            public final gof d() {
                return this.f14662a;
            }

            @Override // com.oplus.gallery.photo_page.widget.infotag.PhotoTagView.b
            public final Pair<Integer, Integer> e() {
                return this.f;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0900b)) {
                    return false;
                }
                C0900b bVar = (C0900b) obj;
                if (Intrinsics.areEqual(this.f14662a, bVar.f14662a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d) && Intrinsics.areEqual(this.e, bVar.e) && Intrinsics.areEqual(this.f, bVar.f) && Intrinsics.areEqual(this.g, bVar.g)) {
                    return true;
                }
                return false;
            }

            @Override // com.oplus.gallery.photo_page.widget.infotag.PhotoTagView.b
            public final dzg f() {
                return this.c;
            }

            @Override // com.oplus.gallery.photo_page.widget.infotag.PhotoTagView.b
            public final String getContentDescription() {
                return this.e;
            }

            public final int hashCode() {
                int i;
                int i2;
                int i3;
                int i4;
                int b = nl.b(this.b, this.f14662a.hashCode() * 31, 31);
                int i5 = 0;
                dzg dzg = this.c;
                if (dzg == null) {
                    i = 0;
                } else {
                    i = dzg.hashCode();
                }
                int i6 = (b + i) * 31;
                dzg dzg2 = this.d;
                if (dzg2 == null) {
                    i2 = 0;
                } else {
                    i2 = dzg2.hashCode();
                }
                int i7 = (i6 + i2) * 31;
                String str = this.e;
                if (str == null) {
                    i3 = 0;
                } else {
                    i3 = str.hashCode();
                }
                int i8 = (i7 + i3) * 31;
                Pair<Integer, Integer> pair = this.f;
                if (pair == null) {
                    i4 = 0;
                } else {
                    i4 = pair.hashCode();
                }
                int i9 = (i8 + i4) * 31;
                Function0<Unit> function0 = this.g;
                if (function0 != null) {
                    i5 = function0.hashCode();
                }
                return i9 + i5;
            }

            public final String toString() {
                return "Text(tagType=" + this.f14662a + ", text=" + this.b + ", startDrawableRes=" + this.c + ", endDrawableRes=" + this.d + ", contentDescription=" + this.e + ", horizontalPadding=" + this.f + ", clickFunction=" + this.g + ')';
            }
        }

        CharSequence a(Context context, czg czg);

        Function0<Unit> b();

        dzg c();

        gof d();

        Pair<Integer, Integer> e();

        dzg f();

        String getContentDescription();
    }

    /* compiled from: PhotoTagView.kt */
    @SourceDebugExtension({"SMAP\nPhotoTagView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTagView.kt\ncom/oplus/gallery/photo_page/widget/infotag/PhotoTagView$endImageView$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,323:1\n147#2,8:324\n262#2,2:332\n*S KotlinDebug\n*F\n+ 1 PhotoTagView.kt\ncom/oplus/gallery/photo_page/widget/infotag/PhotoTagView$endImageView$2\n*L\n81#1:324,8\n82#1:332,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<AppCompatImageView> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.$context);
            Rect rect = ogj.f8043a;
            appCompatImageView.setPaddingRelative(ogj.a(2), appCompatImageView.getPaddingTop(), appCompatImageView.getPaddingEnd(), appCompatImageView.getPaddingBottom());
            appCompatImageView.setVisibility(8);
            return appCompatImageView;
        }
    }

    /* compiled from: PhotoTagView.kt */
    @SourceDebugExtension({"SMAP\nPhotoTagView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTagView.kt\ncom/oplus/gallery/photo_page/widget/infotag/PhotoTagView$startImageView$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,323:1\n147#2,8:324\n262#2,2:332\n*S KotlinDebug\n*F\n+ 1 PhotoTagView.kt\ncom/oplus/gallery/photo_page/widget/infotag/PhotoTagView$startImageView$2\n*L\n74#1:324,8\n75#1:332,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<AppCompatImageView> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.$context);
            Rect rect = ogj.f8043a;
            appCompatImageView.setPaddingRelative(appCompatImageView.getPaddingStart(), appCompatImageView.getPaddingTop(), ogj.a(2), appCompatImageView.getPaddingBottom());
            appCompatImageView.setVisibility(8);
            return appCompatImageView;
        }
    }

    /* compiled from: PhotoTagView.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<AppCompatTextView> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.$context);
            appCompatTextView.setTextAppearance(R$style.Photo_PhotoTagView_Appearance);
            return appCompatTextView;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoTagView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final AppCompatImageView getEndImageView() {
        return (AppCompatImageView) this.d.getValue();
    }

    private final boolean getHasDrawable() {
        boolean z;
        boolean z2;
        if (getStartImageView().getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        if (getEndImageView().getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    private final AppCompatImageView getStartImageView() {
        return (AppCompatImageView) this.c.getValue();
    }

    /* access modifiers changed from: private */
    public final AppCompatTextView getTextView() {
        return (AppCompatTextView) this.b.getValue();
    }

    /* access modifiers changed from: private */
    public final void setEndDrawable(dzg dzg) {
        Integer num;
        this.g = dzg;
        AppCompatImageView endImageView = getEndImageView();
        if (dzg != null) {
            num = Integer.valueOf(dzg.b(Intrinsics.areEqual(this.f14659a, czg.d)));
        } else {
            num = null;
        }
        d(endImageView, num);
    }

    /* access modifiers changed from: private */
    public final void setStartDrawable(dzg dzg) {
        Integer num;
        this.f = dzg;
        AppCompatImageView startImageView = getStartImageView();
        if (dzg != null) {
            num = Integer.valueOf(dzg.b(Intrinsics.areEqual(this.f14659a, czg.d)));
        } else {
            num = null;
        }
        d(startImageView, num);
    }

    public final void d(AppCompatImageView appCompatImageView, @DrawableRes Integer num) {
        int i;
        boolean z;
        Pair<Integer, Integer> pair;
        Pair<Integer, Integer> e2;
        int i2 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        appCompatImageView.setImageResource(i);
        if (num != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            i2 = 8;
        }
        appCompatImageView.setVisibility(i2);
        b bVar = this.e;
        if (bVar != null) {
            pair = bVar.e();
        } else {
            pair = null;
        }
        if (pair != null) {
            b bVar2 = this.e;
            if (bVar2 != null && (e2 = bVar2.e()) != null) {
                setPaddingRelative(e2.getFirst().intValue(), getPaddingTop(), e2.getSecond().intValue(), getPaddingBottom());
            }
        } else if (getHasDrawable()) {
            setPaddingRelative(ogj.a(4), getPaddingTop(), ogj.a(6), getPaddingBottom());
        } else {
            setPaddingRelative(ogj.a(6), getPaddingTop(), ogj.a(6), getPaddingBottom());
        }
    }

    @Override // android.view.View
    public Object getTag() {
        return this.e;
    }

    public final CharSequence getText() {
        return getTextView().getText();
    }

    public final czg getTheme() {
        return this.f14659a;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public final void setContent(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "content");
        this.e = bVar;
        AppCompatTextView textView = getTextView();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(bVar.a(context, this.f14659a));
        setStartDrawable(bVar.f());
        setEndDrawable(bVar.c());
        setContentDescription(bVar.getContentDescription());
    }

    public final void setTheme(czg czg) {
        Intrinsics.checkNotNullParameter(czg, "value");
        if (!Intrinsics.areEqual(this.f14659a, czg)) {
            this.f14659a = czg;
            qi8.b("PhotoTagView-fun-applyTheme", new a(this));
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoTagView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PhotoTagView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoTagView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14659a = czg.e;
        this.b = LazyKt.lazy(new e(context));
        this.c = LazyKt.lazy(new d(context));
        this.d = LazyKt.lazy(new c(context));
        setLayoutParams(new ViewGroup.MarginLayoutParams(-2, context.getResources().getDimensionPixelSize(R$dimen.photopage_detail_tag_height)));
        setGravity(16);
        setOutlineProvider(new a(this));
        setClipToOutline(true);
        qi8.b("PhotoTagView-fun-applyTheme", new a(this));
        setPaddingRelative(ogj.a(6), getPaddingTop(), ogj.a(6), getPaddingBottom());
        addView(getStartImageView());
        addView(getTextView());
        addView(getEndImageView());
    }
}
