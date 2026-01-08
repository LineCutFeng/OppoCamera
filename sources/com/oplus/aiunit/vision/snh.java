package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.UiThread;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.tt4;
import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import com.oplus.gallery.cast_page.viewmodel.f;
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
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: PresentationContentLoadingViewModel.kt */
@SourceDebugExtension({"SMAP\nPresentationContentLoadingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationContentLoadingViewModel.kt\ncom/oplus/gallery/cast_page/viewmodel/contentloading/PresentationContentLoadingViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,297:1\n1#2:298\n*E\n"})
/* loaded from: classes8.dex */
public final class snh extends g83 {
    public final PresentationContentViewModel c;
    public final Function1<Integer, qlc> d;
    public final Function1<Integer, PresentationContentViewModel.h> e;
    public final iwh f;
    public final CoroutineScope g;
    public final int h;
    public final int i;
    public final d9m j;
    public final Lazy k;
    public final jsi l;
    public final MutableLiveData<Drawable> m;

    /* compiled from: PresentationContentLoadingViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ vbb $this_covertToPhotoItemViewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vbb vbb) {
            super(0);
            this.$this_covertToPhotoItemViewData = vbb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[covertToPhotoItemViewData] covert failed , cause mediaItem is null , itemViewData : " + this.$this_covertToPhotoItemViewData;
        }
    }

    /* compiled from: PresentationContentLoadingViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ PresentationContentViewModel.h $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PresentationContentViewModel.h hVar) {
            super(0);
            this.$viewData = hVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[releaseLoadedContent] skip release load content , cause photoItemViewData is null , itemViewData : " + this.$viewData;
        }
    }

    /* compiled from: PresentationContentLoadingViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ tt4 $contentType;
        final /* synthetic */ etk $sizeType;
        final /* synthetic */ PresentationContentViewModel.h $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(etk etk, tt4 tt4, PresentationContentViewModel.h hVar) {
            super(0);
            this.$sizeType = etk;
            this.$contentType = tt4;
            this.$viewData = hVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startLoadContent] sizeType=" + this.$sizeType + ", contentType=" + this.$contentType + ", viewData=" + this.$viewData;
        }
    }

    /* compiled from: PresentationContentLoadingViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ PresentationContentViewModel.h $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PresentationContentViewModel.h hVar) {
            super(0);
            this.$viewData = hVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startLoadContent] skip load content , cause photoItemViewData is null , itemViewData : " + this.$viewData;
        }
    }

    public snh() {
        throw null;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public snh(PresentationContentViewModel presentationContentViewModel, ooh ooh, f fVar, iwh iwh, CoroutineScope coroutineScope) {
        super(presentationContentViewModel);
        d9m d9m = new d9m(iwh);
        Intrinsics.checkNotNullParameter(presentationContentViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(ooh, "mediaItemGetter");
        Intrinsics.checkNotNullParameter(fVar, "viewDataGetter");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(d9m, "tileTaskDispatcher");
        this.c = presentationContentViewModel;
        this.d = ooh;
        this.e = fVar;
        this.f = iwh;
        this.g = coroutineScope;
        this.h = 1024;
        this.i = 128;
        this.j = d9m;
        this.k = LazyKt.lazy(new rnh(this));
        this.l = new jsi();
        this.m = new MutableLiveData<>();
    }

    public static tt4 e(PresentationContentViewModel.h hVar) {
        boolean z;
        String string = hVar.e.getString("mimeType", "*/*");
        boolean z2 = false;
        if (ExtraMap.getLong$default(hVar.e, "mediaIconType", 0, 2, null) == 10) {
            z = true;
        } else {
            z = false;
        }
        Bundle bundle = hVar.g;
        if (bundle != null) {
            z2 = bundle.getBoolean("result_key_is_fast_capture_temporary");
        }
        Intrinsics.checkNotNullParameter(string, "mimeType");
        if (z2) {
            return tt4.i.f10509a;
        }
        if (t0d.j(string)) {
            if (!ps7.i() || !z) {
                return nt4.a(string);
            }
            return tt4.k.f10511a;
        } else if (t0d.n(string)) {
            return nt4.a(string);
        } else {
            return null;
        }
    }

    public final PhotoItemViewData a(vbb vbb) {
        qlc invoke = this.d.invoke(Integer.valueOf(vbb.getPosition()));
        if (invoke == null) {
            kg8.P("PresentationContentLoadingViewModel", null, new a(vbb), 2);
            return null;
        }
        int position = vbb.getPosition();
        Intrinsics.checkNotNullParameter(invoke, "mediaItem");
        return new PhotoItemViewData(invoke, position);
    }

    @Override // com.oplus.aiunit.vision.gla
    public final void d() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
        ((ls4) this.k.getValue()).release();
        this.j.d();
    }

    @UiThread
    public final void f(PresentationContentViewModel.h hVar, etk etk) {
        Intrinsics.checkNotNullParameter(hVar, "viewData");
        Intrinsics.checkNotNullParameter(etk, "sizeType");
        tt4 e = e(hVar);
        if (e != null) {
            PhotoItemViewData a2 = a(hVar);
            if (a2 == null) {
                kg8.P("PresentationContentLoadingViewModel", null, new b(hVar), 2);
            } else {
                ((ls4) this.k.getValue()).a(a2, etk.b(), e);
            }
        }
    }

    @UiThread
    public final void g(PresentationContentViewModel.h hVar, etk etk, tv5 tv5) {
        Intrinsics.checkNotNullParameter(hVar, "viewData");
        Intrinsics.checkNotNullParameter(etk, "sizeType");
        Intrinsics.checkNotNullParameter(tv5, "drawableCallback");
        tt4 e = e(hVar);
        if (e != null) {
            kg8.i("PresentationContentLoadingViewModel", new c(etk, e, hVar), 2);
            PhotoItemViewData a2 = a(hVar);
            if (a2 == null) {
                kg8.P("PresentationContentLoadingViewModel", null, new d(hVar), 2);
            } else {
                ((ls4) this.k.getValue()).c(a2, etk, e, null, false, new tv5() { // from class: com.oplus.aiunit.vision.qnh
                    @Override // com.oplus.aiunit.vision.tv5
                    public final void a(Drawable drawable) {
                        tv5 tv52 = tv5.this;
                        Intrinsics.checkNotNullParameter(tv52, "$drawableCallback");
                        tv52.a(drawable);
                    }
                });
            }
        } else {
            kg8.K("PresentationContentLoadingViewModel", "[startLoadContent] contentType is null for viewData=" + hVar, null);
            tv5.a(null);
        }
    }

    @Override // com.oplus.aiunit.vision.g83, com.oplus.aiunit.vision.gla
    public final void onCreate() {
        this.c.z.c.observeForever(new Object(new unh(this)) { // from class: com.oplus.aiunit.vision.vnh

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function1 f11348a;

            {
                Intrinsics.checkNotNullParameter(r2, "function");
                this.f11348a = r2;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                    return false;
                }
                return Intrinsics.areEqual(this.f11348a, ((FunctionAdapter) obj).getFunctionDelegate());
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return this.f11348a;
            }

            public final int hashCode() {
                return this.f11348a.hashCode();
            }

            @Override // androidx.lifecycle.Observer
            public final /* synthetic */ void onChanged(Object obj) {
                this.f11348a.invoke(obj);
            }
        });
    }
}
