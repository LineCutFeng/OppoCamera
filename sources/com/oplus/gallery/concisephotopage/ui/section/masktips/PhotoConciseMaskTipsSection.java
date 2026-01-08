package com.oplus.gallery.concisephotopage.ui.section.masktips;

import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.view.Display;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.aef;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.bef;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pdf;
import com.oplus.aiunit.vision.qdf;
import com.oplus.aiunit.vision.qef;
import com.oplus.aiunit.vision.rdf;
import com.oplus.aiunit.vision.sdf;
import com.oplus.aiunit.vision.tdf;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import java.util.Locale;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;

/* compiled from: PhotoConciseMaskTipsSection.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/concisephotopage/ui/section/masktips/PhotoConciseMaskTipsSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "TipsStyle", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoConciseMaskTipsSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoConciseMaskTipsSection.kt\ncom/oplus/gallery/concisephotopage/ui/section/masktips/PhotoConciseMaskTipsSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,423:1\n127#2:424\n1#3:425\n*S KotlinDebug\n*F\n+ 1 PhotoConciseMaskTipsSection.kt\ncom/oplus/gallery/concisephotopage/ui/section/masktips/PhotoConciseMaskTipsSection\n*L\n75#1:424\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoConciseMaskTipsSection extends AbstractPhotoSection {
    public TipsStyle d;
    public Messenger h;
    public boolean i;
    public boolean j;
    public final String k;
    public final Lazy e = LazyKt.lazy(a.INSTANCE);
    public final PhotoReactiveFoldViewModel f = D().W();
    public final Handler g = new Handler(Looper.getMainLooper(), new pdf(this, 0));
    public final b l = new b(this);

    /* compiled from: PhotoConciseMaskTipsSection.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/concisephotopage/ui/section/masktips/PhotoConciseMaskTipsSection$TipsStyle;", "", "(Ljava/lang/String;I)V", "Default", "NoPermission", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class TipsStyle extends Enum<TipsStyle> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TipsStyle[] $VALUES;
        public static final TipsStyle Default = new TipsStyle("Default", 0);
        public static final TipsStyle NoPermission = new TipsStyle("NoPermission", 1);

        private static final /* synthetic */ TipsStyle[] $values() {
            return new TipsStyle[]{Default, NoPermission};
        }

        static {
            TipsStyle[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private TipsStyle(String str, int i) {
        }

        public static EnumEntries<TipsStyle> getEntries() {
            return $ENTRIES;
        }

        public static TipsStyle valueOf(String str) {
            return (TipsStyle) Enum.valueOf(TipsStyle.class, str);
        }

        public static TipsStyle[] values() {
            return (TipsStyle[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoConciseMaskTipsSection.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13892a;

        static {
            int[] iArr = new int[TipsStyle.values().length];
            try {
                iArr[TipsStyle.NoPermission.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f13892a = iArr;
        }
    }

    /* compiled from: PhotoConciseMaskTipsSection.kt */
    /* loaded from: classes8.dex */
    public static final class b implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13893a;

        public b(qef qef) {
            Intrinsics.checkNotNullParameter(qef, "function");
            this.f13893a = qef;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13893a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13893a;
        }

        public final int hashCode() {
            return this.f13893a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13893a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoConciseMaskTipsSection(aoj aoj, TipsStyle tipsStyle) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
        Intrinsics.checkNotNullParameter(tipsStyle, "tipsStyle");
        this.d = tipsStyle;
        StringBuilder sb = new StringBuilder("PhotoConciseMaskTipsSection(0x");
        String num = Integer.toString(hashCode(), CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(num, "toString(...)");
        String upperCase = num.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        sb.append(upperCase);
        sb.append(')');
        this.k = sb.toString();
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void H() {
        if (((Boolean) this.e.getValue()).booleanValue()) {
            Handler handler = CTAHelper.f13463a;
            CTAHelper.l(this.l);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        if (((Boolean) this.e.getValue()).booleanValue()) {
            Handler handler = CTAHelper.f13463a;
            CTAHelper.p(this.l);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void R() {
        rdf rdf = new rdf("onStop");
        String str = this.k;
        kg8.i(str, rdf, 2);
        Messenger messenger = this.h;
        if (messenger == null) {
            kg8.i(str, aef.INSTANCE, 2);
        } else {
            Message obtain = Message.obtain();
            obtain.what = 4;
            obtain.obj = null;
            messenger.send(obtain);
        }
        kg8.i(str, qdf.INSTANCE, 2);
        this.i = false;
        this.h = null;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Unit unit;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        cla<PageArch, PageViewModel> cla = this.f13946a;
        FragmentActivity activity = ((PhotoFragment) cla.w1()).getActivity();
        PhotoReactiveFoldViewModel photoReactiveFoldViewModel = this.f;
        if (activity != null) {
            photoReactiveFoldViewModel.getClass();
            Intrinsics.checkNotNullParameter(activity, "context");
            Intrinsics.checkNotNullParameter(activity, "<this>");
            PhotoReactiveFoldViewModel.a aVar = new PhotoReactiveFoldViewModel.a(activity.getDisplay(), (Display) photoReactiveFoldViewModel.i.getValue(), (Display) photoReactiveFoldViewModel.j.getValue());
            kg8.i("PhotoReactiveFoldViewModel", new com.oplus.gallery.photo_page.viewmodel.reactivefold.a(aVar), 2);
            bd2.f(photoReactiveFoldViewModel.e, aVar);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.P("PhotoConciseMaskTipsSection", null, new sdf(this), 2);
        }
        if (this.d == TipsStyle.NoPermission) {
            FragmentActivity activity2 = ((PhotoFragment) cla.w1()).getActivity();
            if (activity2 == null) {
                kg8.P("PhotoConciseMaskTipsSection", null, new bef(this), 2);
            } else {
                activity2.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                activity2.setTranslucent(true);
            }
        }
        photoReactiveFoldViewModel.e.observe(this, new b(new qef(this)));
    }

    public final void a0() {
        int i;
        FragmentActivity activity = ((PhotoFragment) this.f13946a.w1()).getActivity();
        if (activity == null) {
            kg8.u("PhotoConciseMaskTipsSection", null, tdf.INSTANCE, 2);
            return;
        }
        if (a.f13892a[this.d.ordinal()] == 1) {
            i = R$string.photopage_concisephoto_swipe_up_to_authorized;
        } else {
            i = R$string.concisephoto_mask_tips_swipe_up_to_view;
        }
        CharSequence text = activity.getText(i);
        Intrinsics.checkNotNullExpressionValue(text, "let(...)");
        Messenger messenger = this.h;
        if (messenger == null) {
            kg8.i(this.k, aef.INSTANCE, 2);
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = 3;
        obtain.obj = text;
        messenger.send(obtain);
    }
}
