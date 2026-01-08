package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.UiThread;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.tt4;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CShotContentLoadingViewModel.kt */
@SuppressLint({"VisibleForTests"})
/* loaded from: classes8.dex */
public final class mn2 extends nr2 {
    public static final Lazy<Integer> l = LazyKt.lazy(a.INSTANCE);
    public final CShotViewModel c;
    public final Function1<Integer, qlc> d;
    public boolean e;
    public final Lazy f;
    public final Lazy i;
    public final int g = 1024;
    public final int h = 128;
    public final jsi j = new jsi();
    public final rn2 k = new rn2(this);

    /* compiled from: CShotContentLoadingViewModel.kt */
    @SourceDebugExtension({"SMAP\nCShotContentLoadingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotContentLoadingViewModel.kt\ncom/oplus/gallery/cshot_page/viewmodel/contentloading/CShotContentLoadingViewModel$Companion$photoTilePadding$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,362:1\n1#2:363\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Integer valueOf = Integer.valueOf(bi8.f2380a ? ((Number) ci8.f0.getValue()).intValue() : -1);
            int i = 0;
            if (!(valueOf.intValue() >= 0)) {
                valueOf = null;
            }
            if (valueOf != null) {
                i = valueOf.intValue();
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: CShotContentLoadingViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b {
        public static final int a() {
            Lazy<Integer> lazy = mn2.l;
            return mn2.l.getValue().intValue();
        }
    }

    /* compiled from: CShotContentLoadingViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ vbb $this_covertToPhotoItemViewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(vbb vbb) {
            super(0);
            this.$this_covertToPhotoItemViewData = vbb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[covertToPhotoItemViewData] covert failed , cause mediaItem is null , itemViewData : " + this.$this_covertToPhotoItemViewData;
        }
    }

    /* compiled from: CShotContentLoadingViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ tt4 $contentType;
        final /* synthetic */ etk $sizeType;
        final /* synthetic */ vbb $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(etk etk, tt4 tt4, vbb vbb) {
            super(0);
            this.$sizeType = etk;
            this.$contentType = tt4;
            this.$viewData = vbb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[releaseLoadedDrawable] sizeType=" + this.$sizeType + ", contentType=" + this.$contentType + ", viewData=" + this.$viewData;
        }
    }

    /* compiled from: CShotContentLoadingViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ vbb $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(vbb vbb) {
            super(0);
            this.$viewData = vbb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startLoadContent] skip load content , cause photoItemViewData is null , viewData : " + this.$viewData;
        }
    }

    /* compiled from: CShotContentLoadingViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f7239a;

        public f(rn2 rn2) {
            Intrinsics.checkNotNullParameter(rn2, "function");
            this.f7239a = rn2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f7239a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f7239a;
        }

        public final int hashCode() {
            return this.f7239a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f7239a.invoke(obj);
        }
    }

    static {
        new b();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mn2(CShotViewModel cShotViewModel, sr2 sr2, iwh iwh, CoroutineScope coroutineScope) {
        super(cShotViewModel);
        Intrinsics.checkNotNullParameter(cShotViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(sr2, "mediaItemGetter");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        this.c = cShotViewModel;
        this.d = sr2;
        this.f = LazyKt.lazy(new vn2(iwh));
        this.i = LazyKt.lazy(new on2(this, iwh, coroutineScope));
    }

    public static final f5m a(mn2 mn2, Bitmap bitmap, int i) {
        int i2;
        if (i == 1) {
            i2 = m6m.e(m6m.d(0));
        } else if (i == 3) {
            i2 = m6m.e(m6m.b());
        } else if (i != 5) {
            i2 = m6m.e(1);
        } else {
            i2 = m6m.e(5);
        }
        Bitmap w = w52.w(bitmap, i2, false);
        if (w != null) {
            return new f5m(w, 0);
        }
        return null;
    }

    public static void i(mn2 mn2, vbb vbb, etk etk, tv5 tv5) {
        mn2.getClass();
        Intrinsics.checkNotNullParameter(vbb, "viewData");
        Intrinsics.checkNotNullParameter(etk, "sizeType");
        Intrinsics.checkNotNullParameter(tv5, "drawableCallback");
        PhotoItemViewData e2 = mn2.e(vbb);
        if (e2 == null) {
            kg8.P("CShotContentLoadingViewModel", null, new tn2(vbb), 2);
            return;
        }
        tt4 g = mn2.g(e2);
        if (g != null) {
            kg8.i("CShotContentLoadingViewModel", new sn2(etk, g, vbb), 2);
            mn2.f().c(e2, etk, g, null, false, new tv5() { // from class: com.oplus.aiunit.vision.ln2
                @Override // com.oplus.aiunit.vision.tv5
                public final void a(Drawable drawable) {
                    tv5 tv52 = tv5.this;
                    Intrinsics.checkNotNullParameter(tv52, "$drawableCallback");
                    tv52.a(drawable);
                }
            });
            return;
        }
        kg8.K("CShotContentLoadingViewModel", "startLoadContent contentType is null for viewData=" + vbb, null);
        tv5.a(null);
    }

    @Override // com.oplus.aiunit.vision.nr2, com.oplus.aiunit.vision.gla
    public final void b() {
        this.c.W().f.observeForever(new f(this.k));
    }

    public final PhotoItemViewData e(vbb vbb) {
        qlc invoke = this.d.invoke(Integer.valueOf(vbb.getPosition()));
        if (invoke == null) {
            kg8.P("CShotContentLoadingViewModel", null, new c(vbb), 2);
            return null;
        }
        int position = vbb.getPosition();
        Intrinsics.checkNotNullParameter(invoke, "mediaItem");
        return new PhotoItemViewData(invoke, position);
    }

    public final ls4 f() {
        return (ls4) this.i.getValue();
    }

    public final tt4 g(PhotoItemViewData photoItemViewData) {
        boolean z;
        ExtraMap extraMap = photoItemViewData.k;
        String string = extraMap.getString("mimeType", "*/*");
        if (ExtraMap.getLong$default(photoItemViewData.k, "mediaIconType", 0, 2, null) == 10) {
            z = true;
        } else {
            z = false;
        }
        Bundle bundle = photoItemViewData.l;
        boolean z2 = bundle.getBoolean("result_key_is_fast_capture_temporary");
        boolean z3 = bundle.getBoolean("key_shared_file", false);
        tt4 tt4 = null;
        boolean d2 = xlc.d(ExtraMap.getInt$default(extraMap, "width", 0, 2, null), ExtraMap.getInt$default(extraMap, "height", 0, 2, null), ExtraMap.getLong$default(photoItemViewData.k, "fileSize", 0, 2, null));
        Intrinsics.checkNotNullParameter(string, "mimeType");
        if (z2) {
            tt4 = tt4.i.f10509a;
        } else if (t0d.j(string)) {
            if (!ps7.i() || !z) {
                tt4 = nt4.a(string);
            } else {
                tt4 = tt4.k.f10511a;
            }
        } else if (z3 && t0d.n(string)) {
            tt4 = tt4.j.f10510a;
        } else if (t0d.n(string)) {
            tt4 = nt4.a(string);
        }
        if (!d2) {
            return tt4;
        }
        if (Intrinsics.areEqual(tt4, tt4.l.f10512a)) {
            kg8.i("CShotContentLoadingViewModel", pn2.INSTANCE, 2);
            return tt4.g.f10507a;
        } else if (!Intrinsics.areEqual(tt4, tt4.e.f10505a)) {
            return tt4;
        } else {
            kg8.i("CShotContentLoadingViewModel", qn2.INSTANCE, 2);
            return tt4.c.f10503a;
        }
    }

    @UiThread
    public final void h(vbb vbb, etk etk) {
        Intrinsics.checkNotNullParameter(vbb, "viewData");
        Intrinsics.checkNotNullParameter(etk, "sizeType");
        PhotoItemViewData e2 = e(vbb);
        if (e2 == null) {
            kg8.P("CShotContentLoadingViewModel", null, new e(vbb), 2);
            return;
        }
        tt4 g = g(e2);
        if (g != null) {
            kg8.i("CShotContentLoadingViewModel", new d(etk, g, vbb), 2);
            f().a(e2, etk.b(), g);
        }
    }

    @Override // com.oplus.aiunit.vision.nr2, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        this.c.W().f.removeObserver(new f(this.k));
        f().release();
    }
}
