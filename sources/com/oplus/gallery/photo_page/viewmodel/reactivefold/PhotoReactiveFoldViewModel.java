package com.oplus.gallery.photo_page.viewmodel.reactivefold;

import android.content.Context;
import android.view.Display;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lyg;
import com.oplus.aiunit.vision.pba;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.framework.abilities.hardware.IDisplay;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoReactiveFoldViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoReactiveFoldViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoReactiveFoldViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/reactivefold/PhotoReactiveFoldViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,300:1\n1#2:301\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoReactiveFoldViewModel extends lyg {
    public final PhotoViewModel c;
    public final MutableLiveData<b> d = new MutableLiveData<>();
    public final MutableLiveData<a> e = new MutableLiveData<>();
    public final Lazy f = LazyKt.lazy(f.INSTANCE);
    public final Lazy g = LazyKt.lazy(j.INSTANCE);
    public final Lazy h = LazyKt.lazy(new e(this));
    public final Lazy i = LazyKt.lazy(new c(this));
    public final Lazy j = LazyKt.lazy(new i(this));
    public final h k = new h(new d(this));

    /* compiled from: PhotoReactiveFoldViewModel.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0005j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/reactivefold/PhotoReactiveFoldViewModel$FoldStatus;", "", "(Ljava/lang/String;I)V", "isClosed", "", "()Z", "isOpened", IndexProtocol.INDEX_STATE_NOT_SUPPORTED, "OPENED", "CLOSED", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class FoldStatus extends Enum<FoldStatus> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FoldStatus[] $VALUES;
        public static final FoldStatus NOT_SUPPORTED = new FoldStatus(IndexProtocol.INDEX_STATE_NOT_SUPPORTED, 0);
        public static final FoldStatus OPENED = new FoldStatus("OPENED", 1);
        public static final FoldStatus CLOSED = new FoldStatus("CLOSED", 2);

        private static final /* synthetic */ FoldStatus[] $values() {
            return new FoldStatus[]{NOT_SUPPORTED, OPENED, CLOSED};
        }

        static {
            FoldStatus[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private FoldStatus(String str, int i) {
        }

        public static EnumEntries<FoldStatus> getEntries() {
            return $ENTRIES;
        }

        public static FoldStatus valueOf(String str) {
            return (FoldStatus) Enum.valueOf(FoldStatus.class, str);
        }

        public static FoldStatus[] values() {
            return (FoldStatus[]) $VALUES.clone();
        }

        public final boolean isClosed() {
            if (this == CLOSED) {
                return true;
            }
            return false;
        }

        public final boolean isOpened() {
            if (this == OPENED) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: PhotoReactiveFoldViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Display f14644a;
        public final Display b;
        public final Display c;
        public final Lazy d = LazyKt.lazy(new C0898a(this));

        /* compiled from: PhotoReactiveFoldViewModel.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0898a extends Lambda implements Function0<Boolean> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0898a(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                boolean z;
                Display display = this.this$0.f14644a;
                Integer num = null;
                String name = display != null ? display.getName() : null;
                Display display2 = this.this$0.b;
                if (Intrinsics.areEqual(name, display2 != null ? display2.getName() : null)) {
                    Display display3 = this.this$0.f14644a;
                    Integer valueOf = display3 != null ? Integer.valueOf(display3.getDisplayId()) : null;
                    Display display4 = this.this$0.b;
                    if (display4 != null) {
                        num = Integer.valueOf(display4.getDisplayId());
                    }
                    if (Intrinsics.areEqual(valueOf, num)) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            }
        }

        public a(Display display, Display display2, Display display3) {
            this.f14644a = display;
            this.b = display2;
            this.c = display3;
        }

        public final boolean a() {
            return ((Boolean) this.d.getValue()).booleanValue();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f14644a, aVar.f14644a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3 = 0;
            Display display = this.f14644a;
            if (display == null) {
                i = 0;
            } else {
                i = display.hashCode();
            }
            int i4 = i * 31;
            Display display2 = this.b;
            if (display2 == null) {
                i2 = 0;
            } else {
                i2 = display2.hashCode();
            }
            int i5 = (i4 + i2) * 31;
            Display display3 = this.c;
            if (display3 != null) {
                i3 = display3.hashCode();
            }
            return i5 + i3;
        }

        public final String toString() {
            return "DisplayInfo(hostDisplay=" + this.f14644a + ", defaultDisplay=" + this.b + ", secondaryDisplay=" + this.c + ')';
        }
    }

    /* compiled from: PhotoReactiveFoldViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final FoldStatus f14645a;
        public final FoldStatus b;
        public final boolean c;

        public b(FoldStatus foldStatus, FoldStatus foldStatus2) {
            boolean z;
            Intrinsics.checkNotNullParameter(foldStatus2, "newFoldStatus");
            this.f14645a = foldStatus;
            this.b = foldStatus2;
            if (foldStatus != foldStatus2) {
                z = true;
            } else {
                z = false;
            }
            this.c = z;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f14645a == (bVar = (b) obj).f14645a && this.b == bVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            FoldStatus foldStatus = this.f14645a;
            if (foldStatus == null) {
                i = 0;
            } else {
                i = foldStatus.hashCode();
            }
            return this.b.hashCode() + (i * 31);
        }

        public final String toString() {
            return "FoldStatusDiff(oldFoldStatus=" + this.f14645a + ", newFoldStatus=" + this.b + ')';
        }
    }

    /* compiled from: PhotoReactiveFoldViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Display> {
        final /* synthetic */ PhotoReactiveFoldViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoReactiveFoldViewModel photoReactiveFoldViewModel) {
            super(0);
            this.this$0 = photoReactiveFoldViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Display invoke() {
            IDisplay p0;
            pba h = this.this$0.h();
            if (h == null || (p0 = h.p0()) == null) {
                return null;
            }
            return p0.g();
        }
    }

    /* compiled from: PhotoReactiveFoldViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class d extends AdaptedFunctionReference implements Function1<IDisplay.a, Unit> {
        public d(Object obj) {
            super(1, obj, PhotoReactiveFoldViewModel.class, "notifyFoldModeChanged", "notifyFoldModeChanged(Lcom/oplus/gallery/framework/abilities/hardware/IDisplay$FoldMode;Z)V", 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IDisplay.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(IDisplay.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "p0");
            ((PhotoReactiveFoldViewModel) this.receiver).i(aVar, false);
        }
    }

    /* compiled from: PhotoReactiveFoldViewModel.kt */
    @SourceDebugExtension({"SMAP\nPhotoReactiveFoldViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoReactiveFoldViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/reactivefold/PhotoReactiveFoldViewModel$hardwareAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,300:1\n29#2:301\n81#3:302\n*S KotlinDebug\n*F\n+ 1 PhotoReactiveFoldViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/reactivefold/PhotoReactiveFoldViewModel$hardwareAbility$2\n*L\n78#1:301\n78#1:302\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<pba> {
        final /* synthetic */ PhotoReactiveFoldViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PhotoReactiveFoldViewModel photoReactiveFoldViewModel) {
            super(0);
            this.this$0 = photoReactiveFoldViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pba invoke() {
            AutoCloseable autoCloseable = null;
            if (!((Boolean) this.this$0.g.getValue()).booleanValue()) {
                return null;
            }
            Context applicationContext = this.this$0.c.f14556a.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(pba.class);
            }
            return (pba) autoCloseable;
        }
    }

    /* compiled from: PhotoReactiveFoldViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_fold_remap_display_enabled", false, 6));
        }
    }

    /* compiled from: PhotoReactiveFoldViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ b $foldStatusDiff;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(b bVar) {
            super(0);
            this.$foldStatusDiff = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyFoldModeChanged] foldStatusDiff=" + this.$foldStatusDiff;
        }
    }

    /* compiled from: PhotoReactiveFoldViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h implements IDisplay.b, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14646a;

        public h(d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "function");
            this.f14646a = dVar;
        }

        @Override // com.oplus.gallery.framework.abilities.hardware.IDisplay.b
        public final /* synthetic */ void a(IDisplay.a aVar) {
            this.f14646a.invoke(aVar);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof IDisplay.b) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14646a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14646a;
        }

        public final int hashCode() {
            return this.f14646a.hashCode();
        }
    }

    /* compiled from: PhotoReactiveFoldViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<Display> {
        final /* synthetic */ PhotoReactiveFoldViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(PhotoReactiveFoldViewModel photoReactiveFoldViewModel) {
            super(0);
            this.this$0 = photoReactiveFoldViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Display invoke() {
            IDisplay p0;
            pba h = this.this$0.h();
            if (h == null || (p0 = h.p0()) == null) {
                return null;
            }
            return p0.f();
        }
    }

    /* compiled from: PhotoReactiveFoldViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<Boolean> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_multi_display", false, 6));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoReactiveFoldViewModel(PhotoViewModel photoViewModel) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        this.c = photoViewModel;
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void d() {
        super.d();
        pba h2 = h();
        if (h2 != null) {
            h2.close();
        }
    }

    public final pba h() {
        return (pba) this.h.getValue();
    }

    public final void i(IDisplay.a aVar, boolean z) {
        FoldStatus foldStatus;
        FoldStatus foldStatus2;
        FoldStatus foldStatus3;
        if (Intrinsics.areEqual(aVar, IDisplay.a.C0788a.f14136a)) {
            foldStatus = FoldStatus.CLOSED;
        } else if (Intrinsics.areEqual(aVar, IDisplay.a.c.f14138a)) {
            foldStatus = FoldStatus.OPENED;
        } else if (Intrinsics.areEqual(aVar, IDisplay.a.b.f14137a)) {
            foldStatus = FoldStatus.NOT_SUPPORTED;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        MutableLiveData<b> mutableLiveData = this.d;
        FoldStatus foldStatus4 = null;
        if (z) {
            foldStatus2 = foldStatus;
        } else {
            b value = mutableLiveData.getValue();
            if (value != null) {
                foldStatus2 = value.b;
            } else {
                foldStatus2 = null;
            }
        }
        b bVar = new b(foldStatus2, foldStatus);
        b value2 = mutableLiveData.getValue();
        if (value2 != null) {
            foldStatus3 = value2.f14645a;
        } else {
            foldStatus3 = null;
        }
        if (foldStatus3 == foldStatus2) {
            b value3 = mutableLiveData.getValue();
            if (value3 != null) {
                foldStatus4 = value3.b;
            }
            if (foldStatus4 == foldStatus) {
                return;
            }
        }
        kg8.i("PhotoReactiveFoldViewModel", new g(bVar), 2);
        bd2.f(mutableLiveData, bVar);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        bd2.f(this.e, null);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStart() {
        IDisplay p0;
        IDisplay p02;
        IDisplay.a d2;
        pba h2 = h();
        if (!(h2 == null || (p02 = h2.p0()) == null || (d2 = p02.d()) == null)) {
            i(d2, true);
        }
        pba h3 = h();
        if (h3 != null && (p0 = h3.p0()) != null) {
            p0.c(this.k);
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStop() {
        IDisplay p0;
        pba h2 = h();
        if (!(h2 == null || (p0 = h2.p0()) == null)) {
            p0.a(this.k);
        }
        bd2.f(this.d, null);
    }
}
