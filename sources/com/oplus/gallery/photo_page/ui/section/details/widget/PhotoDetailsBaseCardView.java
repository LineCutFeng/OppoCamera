package com.oplus.gallery.photo_page.ui.section.details.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.c95;
import com.oplus.aiunit.vision.d4i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.xmf;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.photo_page.R$color;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: PhotoDetailsBaseCardView.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001:\u0001\tJ\b\u0010\u0003\u001a\u00020\u0002H$J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0004R\"\u0010\u000f\u001a\u00020\b8\u0004@\u0004X.¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\"\u0010)\u001a\u00020&8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00103\u001a\u00020\u00028\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00107\u001a\u00020\u00028\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b4\u0010.\u001a\u0004\b5\u00100\"\u0004\b6\u00102R\"\u0010;\u001a\u00020\u00028\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b8\u0010.\u001a\u0004\b9\u00100\"\u0004\b:\u00102R\u0014\u0010?\u001a\u00020<8BX\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsBaseCardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "getLayoutId", "Landroid/widget/TextView;", "textView", "", "setTextMaxLineObserver", "Landroid/view/View;", com.baidu.mapauto.auth.net.a.b, "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "view", "Lcom/oplus/aiunit/vision/xmf;", "b", "Lcom/oplus/aiunit/vision/xmf;", "getPhotoDetails", "()Lcom/oplus/aiunit/vision/xmf;", "setPhotoDetails", "(Lcom/oplus/aiunit/vision/xmf;)V", "photoDetails", "Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsBaseCardView$a;", "c", "Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsBaseCardView$a;", "getOnCardListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease", "()Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsBaseCardView$a;", "setOnCardListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease", "(Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsBaseCardView$a;)V", "onCardListener", "Landroidx/asynclayoutinflater/view/AsyncLayoutInflater;", "d", "Lkotlin/Lazy;", "getAsyncLayoutInflater", "()Landroidx/asynclayoutinflater/view/AsyncLayoutInflater;", "asyncLayoutInflater", "", "e", "Z", "isDarkTheme", "()Z", "setDarkTheme", "(Z)V", "f", "I", "getMarkerTextColor", "()I", "setMarkerTextColor", "(I)V", "markerTextColor", "g", "getNormalTextColor", "setNormalTextColor", "normalTextColor", "h", "getLineColor", "setLineColor", "lineColor", "", "getTag", "()Ljava/lang/String;", TriggerEvent.NOTIFICATION_TAG, "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoDetailsBaseCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsBaseCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsBaseCardView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,263:1\n68#2,4:264\n40#2:268\n56#2:269\n75#2:270\n*S KotlinDebug\n*F\n+ 1 PhotoDetailsBaseCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsBaseCardView\n*L\n181#1:264,4\n181#1:268\n181#1:269\n181#1:270\n*E\n"})
/* loaded from: classes9.dex */
public abstract class PhotoDetailsBaseCardView extends ConstraintLayout {
    public static final /* synthetic */ int i = 0;

    /* renamed from: a  reason: collision with root package name */
    public View f14368a;
    public xmf b;
    public a c;
    public final Lazy d;
    public boolean e;
    public int f;
    public int g;
    public int h;

    /* compiled from: PhotoDetailsBaseCardView.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void onClick();
    }

    /* compiled from: PhotoDetailsBaseCardView.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<AsyncLayoutInflater> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AsyncLayoutInflater invoke() {
            return new AsyncLayoutInflater(c95.i(this.$context));
        }
    }

    /* compiled from: PhotoDetailsBaseCardView.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onFinishInflate] layout has been infalated！！！";
        }
    }

    /* compiled from: PhotoDetailsBaseCardView.kt */
    @SourceDebugExtension({"SMAP\nPhotoDetailsBaseCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsBaseCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsBaseCardView$onFinishInflate$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,263:1\n1#2:264\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoDetailsBaseCardView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PhotoDetailsBaseCardView photoDetailsBaseCardView) {
            super(0);
            this.this$0 = photoDetailsBaseCardView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.b();
            this.this$0.a();
            xmf photoDetails = this.this$0.getPhotoDetails();
            if (photoDetails != null) {
                this.this$0.f(photoDetails);
            }
            PhotoDetailsBaseCardView photoDetailsBaseCardView = this.this$0;
            photoDetailsBaseCardView.d(photoDetailsBaseCardView.e);
        }
    }

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 PhotoDetailsBaseCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsBaseCardView\n*L\n1#1,432:1\n72#2:433\n73#2:447\n182#3,13:434\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class e implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TextView f14369a;

        public e(TextView textView) {
            this.f14369a = textView;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            view.removeOnLayoutChangeListener(this);
            TextView textView = this.f14369a;
            if (textView.getLineCount() >= 2) {
                CharSequence text = textView.getText();
                if (text == null) {
                    text = "";
                }
                String obj = text.toString();
                if (StringsKt__StringsKt.contains$default(obj, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, false, 2, (Object) null)) {
                    String unused = StringsKt__StringsJVMKt.replace$default(obj, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, "\n", false, 4, (Object) null);
                    textView.setText(obj);
                }
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsBaseCardView(Context context) {
        this(context, null, 0, 14, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final AsyncLayoutInflater getAsyncLayoutInflater() {
        return (AsyncLayoutInflater) this.d.getValue();
    }

    private final String getTag() {
        String obj = toString();
        Intrinsics.checkNotNullExpressionValue(obj, "toString(...)");
        return obj;
    }

    public final boolean c() {
        if (this.f14368a != null) {
            return true;
        }
        return false;
    }

    public void d(boolean z) {
        this.e = z;
        if (c()) {
            if (z) {
                this.f = ContextCompat.getColor(getContext(), R$color.photopage_details_card_small_text_night);
                this.g = ContextCompat.getColor(getContext(), R$color.photopage_details_card_big_text_night);
                this.h = ContextCompat.getColor(getContext(), R$color.photopage_details_parameter_card_line_black_night);
                return;
            }
            this.f = ContextCompat.getColor(getContext(), R$color.photopage_details_card_small_text);
            this.g = ContextCompat.getColor(getContext(), R$color.photopage_details_card_big_text);
            this.h = ContextCompat.getColor(getContext(), R$color.photopage_details_parameter_card_line_black);
        }
    }

    public final void e(TextView textView, int i2, int i3) {
        boolean z;
        CharSequence charSequence;
        CharSequence text;
        CharSequence text2;
        if (c()) {
            if (textView != null) {
                textView.setTextColor(this.g);
            }
            int i4 = 0;
            if (textView == null || (text2 = textView.getText()) == null || text2.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z && i2 >= 0) {
                if (!(textView == null || (text = textView.getText()) == null)) {
                    i4 = text.length();
                }
                if (i3 <= i4) {
                    if (textView != null) {
                        charSequence = textView.getText();
                    } else {
                        charSequence = null;
                    }
                    if (charSequence == null) {
                        charSequence = "";
                    }
                    SpannableString spannableString = new SpannableString(charSequence);
                    spannableString.setSpan(new ForegroundColorSpan(this.f), i2, i3, 33);
                    if (textView != null) {
                        textView.setText(spannableString);
                    }
                }
            }
        }
    }

    public abstract void f(xmf xmf);

    public abstract int getLayoutId();

    public final int getLineColor() {
        return this.h;
    }

    public final int getMarkerTextColor() {
        return this.f;
    }

    public final int getNormalTextColor() {
        return this.g;
    }

    public final a getOnCardListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease() {
        return this.c;
    }

    public final xmf getPhotoDetails() {
        return this.b;
    }

    public final View getView() {
        View view = this.f14368a;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        ViewGroup viewGroup;
        super.onFinishInflate();
        if (c()) {
            View view = getView();
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
            kg8.H(getTag(), 3, c.INSTANCE);
        }
        getAsyncLayoutInflater().inflate(getLayoutId(), null, new Object(this, new d(this)) { // from class: com.oplus.aiunit.vision.znf

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Object f13072a;
            public final /* synthetic */ Object b;

            {
                this.f13072a = r1;
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.ljk.d
            public final void a(boolean z, Bitmap bitmap, yyl yyl) {
                d4i.b.invoke$lambda$1((pqn) this.f13072a, (d4i) this.b, z, bitmap, yyl);
            }

            @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
            public final void onInflateFinished(View view2, int i2, ViewGroup viewGroup2) {
                PhotoDetailsBaseCardView photoDetailsBaseCardView = (PhotoDetailsBaseCardView) this.f13072a;
                Function0 function0 = (Function0) this.b;
                int i3 = PhotoDetailsBaseCardView.i;
                Intrinsics.checkNotNullParameter(photoDetailsBaseCardView, "this$0");
                Intrinsics.checkNotNullParameter(function0, "$callback");
                Intrinsics.checkNotNullParameter(view2, "layout");
                view2.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
                photoDetailsBaseCardView.addView(view2);
                photoDetailsBaseCardView.setView(view2);
                function0.invoke();
            }
        });
    }

    public final void setDarkTheme(boolean z) {
        this.e = z;
    }

    public final void setLineColor(int i2) {
        this.h = i2;
    }

    public final void setMarkerTextColor(int i2) {
        this.f = i2;
    }

    public final void setNormalTextColor(int i2) {
        this.g = i2;
    }

    public final void setOnCardListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease(a aVar) {
        this.c = aVar;
    }

    public final void setPhotoDetails(xmf xmf) {
        this.b = xmf;
    }

    public final void setTextMaxLineObserver(TextView textView) {
        if (textView == null) {
            return;
        }
        if (!ViewCompat.isLaidOut(textView) || textView.isLayoutRequested()) {
            textView.addOnLayoutChangeListener(new e(textView));
        } else if (textView.getLineCount() >= 2) {
            CharSequence text = textView.getText();
            if (text == null) {
                text = "";
            }
            String obj = text.toString();
            if (StringsKt__StringsKt.contains$default(obj, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, false, 2, (Object) null)) {
                String unused = StringsKt__StringsJVMKt.replace$default(obj, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, "\n", false, 4, (Object) null);
                textView.setText(obj);
            }
        }
    }

    public final void setView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.f14368a = view;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsBaseCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsBaseCardView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 8, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PhotoDetailsBaseCardView(Context context, AttributeSet attributeSet, int i2, int i3, int i4) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsBaseCardView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        int i4;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt.lazy(new b(context));
        boolean z = false;
        z = (bq4.e("feature_is_support_local_hdr_only", false, 6) || COUIDarkModeUtil.isNightMode(context)) ? true : z;
        this.e = z;
        if (z) {
            i4 = R$color.photopage_details_card_small_text_night;
        } else {
            i4 = R$color.photopage_details_card_small_text;
        }
        this.f = ContextCompat.getColor(context, i4);
        if (this.e) {
            i5 = R$color.photopage_details_card_big_text_night;
        } else {
            i5 = R$color.photopage_details_card_big_text;
        }
        this.g = ContextCompat.getColor(context, i5);
        if (this.e) {
            i6 = R$color.photopage_details_parameter_card_line_black_night;
        } else {
            i6 = R$color.photopage_details_parameter_card_line_black;
        }
        this.h = ContextCompat.getColor(context, i6);
    }

    public void a() {
    }

    public void b() {
    }
}
