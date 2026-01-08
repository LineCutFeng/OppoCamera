package com.oplus.gallery.photo_page.ui.section.thumblinesection.climber;

import android.graphics.drawable.Drawable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.a4m;
import com.oplus.aiunit.vision.b4m;
import com.oplus.aiunit.vision.c4m;
import com.oplus.aiunit.vision.d4m;
import com.oplus.aiunit.vision.e4m;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.g4m;
import com.oplus.aiunit.vision.i4m;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tv5;
import com.oplus.aiunit.vision.v2h;
import com.oplus.aiunit.vision.y3m;
import com.oplus.aiunit.vision.z3m;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.k0;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ThumbLineLoadingProxy.kt */
@SourceDebugExtension({"SMAP\nThumbLineLoadingProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbLineLoadingProxy.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/climber/ThumbLineLoadingProxy\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,316:1\n215#2,2:317\n*S KotlinDebug\n*F\n+ 1 ThumbLineLoadingProxy.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/climber/ThumbLineLoadingProxy\n*L\n212#1:317,2\n*E\n"})
/* loaded from: classes9.dex */
public final class f implements b.e {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f14540a;
    public final Function1<Integer, Boolean> b;
    public final ConcurrentHashMap<i4m, a> c = new ConcurrentHashMap<>();
    public boolean d = true;
    public boolean e = true;

    /* compiled from: ThumbLineLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final i4m f14541a;
        public final Function1<PhotoItemViewData, Unit> b;

        public a(i4m i4m, d4m d4m) {
            Intrinsics.checkNotNullParameter(i4m, "thumbLineSlot");
            Intrinsics.checkNotNullParameter(d4m, "dataBindCallback");
            this.f14541a = i4m;
            this.b = d4m;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f14541a, aVar.f14541a) && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f14541a.hashCode() * 31);
        }

        public final String toString() {
            return "DataRequester(thumbLineSlot=" + this.f14541a + ", dataBindCallback=" + this.b + ')';
        }
    }

    /* compiled from: ThumbLineLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class b implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14542a;

        public b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14542a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14542a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14542a;
        }

        public final int hashCode() {
            return this.f14542a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14542a.invoke(obj);
        }
    }

    /* compiled from: ThumbLineLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ b.k $stateReply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(b.k kVar) {
            super(0);
            this.$stateReply = kVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[unloadContent] viewData is null for position " + this.$stateReply.f14533a.f5348a;
        }
    }

    public f(PhotoThumbLineSection photoThumbLineSection, PhotoViewModel photoViewModel, k0 k0Var) {
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(k0Var, "isSlotVisibleToUser");
        this.f14540a = photoViewModel;
        this.b = k0Var;
        photoViewModel.H().g.observe(photoThumbLineSection, new b(new y3m(this)));
        photoViewModel.S().C.observe(photoThumbLineSection, new b(new z3m(this)));
        photoViewModel.S().A.observe(photoThumbLineSection, new b(new a4m(this)));
        photoViewModel.S().O.observe(photoThumbLineSection, new b(new b4m(this)));
        photoViewModel.J().n.observe(photoThumbLineSection, new b(new c4m(this)));
    }

    public static final void e(f fVar) {
        if (fVar.f()) {
            ConcurrentHashMap<i4m, a> concurrentHashMap = fVar.c;
            for (Map.Entry<i4m, a> entry : concurrentHashMap.entrySet()) {
                i4m key = entry.getKey();
                a value = entry.getValue();
                int i = value.f14541a.f5348a;
                if (!fVar.g(i)) {
                    concurrentHashMap.remove(key);
                    Job unused = BuildersKt__Builders_commonKt.launch$default(fVar.f14540a, tfj.i(Dispatchers.INSTANCE), null, new g(i, fVar, value, key, null), 2, null);
                }
            }
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b.e
    public final void a(b.k kVar) {
        boolean z;
        v2h i;
        IntRange intRange;
        boolean z2;
        PhotoItemViewData photoItemViewData;
        String str;
        String str2;
        PhotoItemViewData a2;
        Lifecycle.State currentState;
        Intrinsics.checkNotNullParameter(kVar, "stateReply");
        i4m i4m = kVar.f14533a;
        PhotoItemViewData photoItemViewData2 = i4m.b;
        Unit unit = null;
        if (photoItemViewData2 != null) {
            PhotoViewModel photoViewModel = this.f14540a;
            boolean z3 = true;
            if (!kVar.b) {
                Lifecycle lifecycle = photoViewModel.b;
                if (lifecycle == null || (currentState = lifecycle.getCurrentState()) == null || !currentState.isAtLeast(Lifecycle.State.CREATED)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && (i = e7j.i(photoViewModel.H())) != null && (intRange = i.f11076a.c) != null && !intRange.isEmpty()) {
                    int first = intRange.getFirst();
                    int last = intRange.getLast();
                    int i2 = i4m.f5348a;
                    if (first > i2 || i2 > last) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!(!z2 || (photoItemViewData = i4m.b) == null || (str = photoItemViewData.c) == null)) {
                        v2h i3 = e7j.i(photoViewModel.H());
                        if (i3 == null || (a2 = i3.a(i4m.f5348a)) == null) {
                            str2 = null;
                        } else {
                            str2 = a2.c;
                        }
                        if (Intrinsics.areEqual(str, str2)) {
                            z3 = false;
                        }
                    }
                }
            }
            if (z3) {
                photoViewModel.E().q(photoItemViewData2, new etk.c(6));
                i4m.c = null;
            } else {
                kg8.b("ThumbLineLoadingProxy", 3, "[unloadContent], position:" + i4m.f5348a + ", data:" + i4m.b + " should not be release.");
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.H("ThumbLineLoadingProxy", 3, new c(kVar));
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b.e
    public final void b(i4m i4m) {
        Intrinsics.checkNotNullParameter(i4m, "thumbLineSlot");
        i4m.b = null;
        this.c.remove(i4m);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b.e
    public final void c(i4m i4m, b.c.a aVar) {
        boolean z;
        PhotoItemViewData a2;
        Intrinsics.checkNotNullParameter(i4m, "thumbLineSlot");
        Intrinsics.checkNotNullParameter(aVar, "bindDataReply");
        int i = i4m.f5348a;
        PhotoViewModel photoViewModel = this.f14540a;
        if (i < 0 || i >= e7j.j(photoViewModel.H())) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            kg8.s("ThumbLineLoadingProxy", 3, null, new e4m(i, this), 4);
            aVar.invoke((b.c.a) Boolean.FALSE);
            return;
        }
        boolean g = g(i);
        ConcurrentHashMap<i4m, a> concurrentHashMap = this.c;
        if (g || !f()) {
            concurrentHashMap.put(i4m, new a(i4m, new d4m(i4m, aVar)));
            return;
        }
        v2h i2 = e7j.i(photoViewModel.H());
        if (i2 == null || (a2 = i2.a(i)) == null) {
            concurrentHashMap.put(i4m, new a(i4m, new d4m(i4m, aVar)));
            return;
        }
        i4m.b = a2;
        aVar.invoke((b.c.a) Boolean.TRUE);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b.e
    public final void d(i4m i4m, b.C0859b.a aVar) {
        Unit unit;
        boolean z;
        Intrinsics.checkNotNullParameter(i4m, "thumbLineSlot");
        Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
        PhotoItemViewData photoItemViewData = i4m.b;
        if (photoItemViewData != null) {
            PhotoViewModel photoViewModel = this.f14540a;
            int g = e7j.g(photoViewModel.H());
            if (!this.e || Math.abs(i4m.f5348a - g) > 1) {
                z = false;
            } else {
                z = true;
            }
            photoViewModel.E().r(photoItemViewData, new etk.c(6), null, null, z, new tv5(photoItemViewData, aVar) { // from class: com.oplus.aiunit.vision.x3m
                public final /* synthetic */ PhotoItemViewData b;
                public final /* synthetic */ Function1 c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.oplus.aiunit.vision.tv5
                public final void a(Drawable drawable) {
                    String str;
                    i4m i4m2 = i4m.this;
                    Intrinsics.checkNotNullParameter(i4m2, "$thumbLineSlot");
                    PhotoItemViewData photoItemViewData2 = this.b;
                    Intrinsics.checkNotNullParameter(photoItemViewData2, "$viewData");
                    Function1 function1 = this.c;
                    Intrinsics.checkNotNullParameter(function1, "$callback");
                    String str2 = photoItemViewData2.c;
                    PhotoItemViewData photoItemViewData3 = i4m2.b;
                    if (photoItemViewData3 != null) {
                        str = photoItemViewData3.c;
                    } else {
                        str = null;
                    }
                    if (!Intrinsics.areEqual(str2, str)) {
                        kg8.c("ThumbLineLoadingProxy", 3, new f4m(drawable, photoItemViewData2, i4m2));
                        drawable = null;
                    }
                    i4m2.c = drawable;
                    function1.invoke(drawable);
                }
            });
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.H("ThumbLineLoadingProxy", 3, new g4m(i4m));
        }
    }

    public final boolean f() {
        boolean z;
        PhotoViewModel photoViewModel = this.f14540a;
        PhotoPageManagementViewModel.FirstFrameRenderingStatus value = photoViewModel.S().O.getValue();
        if (value == null) {
            return false;
        }
        if (value.isContentReady() || value.isThumbnailReady()) {
            z = true;
        } else {
            z = false;
        }
        if (!Intrinsics.areEqual(photoViewModel.S().A.getValue(), Boolean.TRUE) || z) {
            return true;
        }
        return false;
    }

    public final boolean g(int i) {
        if (!this.d) {
            return false;
        }
        if (i != -1 && this.b.invoke(Integer.valueOf(i)).booleanValue()) {
            return false;
        }
        return true;
    }
}
