package com.oplus.aiunit.vision;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import com.oplus.gallery.cast_page.viewmodel.PresentationOwner;
import com.oplus.gallery.framework.abilities.cast.action.PlayerOperation;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PresentationContentView.kt */
@SourceDebugExtension({"SMAP\nPresentationContentView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationContentView.kt\ncom/oplus/gallery/cast_page/ui/PresentationContentView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,430:1\n310#1,9:431\n1#2:440\n*S KotlinDebug\n*F\n+ 1 PresentationContentView.kt\ncom/oplus/gallery/cast_page/ui/PresentationContentView\n*L\n89#1:431,9\n*E\n"})
/* loaded from: classes8.dex */
public final class ynh {

    /* renamed from: a  reason: collision with root package name */
    public final PresentationOwner f12632a;
    public final PresentationContentViewModel b;
    public final View c;
    public TextView d;
    public boolean e;
    public PhotoPager f;
    public oph g;
    public ViewPager h;
    public final a i = new a();

    /* compiled from: PresentationContentView.kt */
    @SourceDebugExtension({"SMAP\nPresentationContentView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationContentView.kt\ncom/oplus/gallery/cast_page/ui/PresentationContentView$DiffCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,430:1\n1#2:431\n*E\n"})
    /* loaded from: classes8.dex */
    public final class a implements c6n {

        /* compiled from: PresentationContentView.kt */
        /* renamed from: com.oplus.aiunit.vision.ynh$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0587a extends Lambda implements Function0<String> {
            final /* synthetic */ int $count;
            final /* synthetic */ int $position;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0587a(int i, int i2) {
                super(0);
                this.$position = i;
                this.$count = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[DiffCallback.onChanged] position=" + this.$position + ", count=" + this.$count;
            }
        }

        /* compiled from: PresentationContentView.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ int $count;
            final /* synthetic */ int $position;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i, int i2) {
                super(0);
                this.$position = i;
                this.$count = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[DiffCallback.onInserted] position=" + this.$position + ", count=" + this.$count;
            }
        }

        /* compiled from: PresentationContentView.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ int $fromPosition;
            final /* synthetic */ int $toPosition;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i, int i2) {
                super(0);
                this.$fromPosition = i;
                this.$toPosition = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[DiffCallback.onMoved] fromPosition=" + this.$fromPosition + ", toPosition=" + this.$toPosition;
            }
        }

        /* compiled from: PresentationContentView.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ int $count;
            final /* synthetic */ int $position;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(int i, int i2) {
                super(0);
                this.$position = i;
                this.$count = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[DiffCallback.onRemoved] position=" + this.$position + ", count=" + this.$count;
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.aiunit.vision.c6n
        public final void a(int i, int i2) {
            kg8.i("PresentationContentView", new C0587a(i, i2), 2);
            for (int i3 = 0; i3 < i2; i3++) {
                oph oph = ynh.this.g;
                if (oph != null) {
                    oph.e(i + i3);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.c6n
        public final void onInserted(int i, int i2) {
            kg8.i("PresentationContentView", new b(i, i2), 2);
            oph oph = ynh.this.g;
            if (oph != null) {
                oph.f13059a.a(new wmg(i, i2));
            }
        }

        @Override // com.oplus.aiunit.vision.c6n
        public final void onMoved(int i, int i2) {
            kg8.i("PresentationContentView", new c(i, i2), 2);
            oph oph = ynh.this.g;
            if (oph != null) {
                oph.f13059a.a(new bng(i, i2));
            }
        }

        @Override // com.oplus.aiunit.vision.c6n
        public final void onRemoved(int i, int i2) {
            kg8.i("PresentationContentView", new d(i, i2), 2);
            oph oph = ynh.this.g;
            if (oph != null) {
                oph.f13059a.a(new xmg(i, i2));
            }
        }
    }

    /* compiled from: PresentationContentView.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12634a;

        static {
            int[] iArr = new int[PlayerOperation.values().length];
            try {
                iArr[PlayerOperation.PLAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerOperation.PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayerOperation.SEEK_TO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlayerOperation.SET_START_POSITION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12634a = iArr;
        }
    }

    /* compiled from: PresentationContentView.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isFromUser;
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, boolean z) {
            super(0);
            this.$slot = i;
            this.$isFromUser = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyPhotoSlotFocusChanged] ignore, focusHint not ready, slot=" + this.$slot + ", isFromUser=" + this.$isFromUser;
        }
    }

    /* compiled from: PresentationContentView.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isFromUser;
        final /* synthetic */ int $slot;
        final /* synthetic */ int $viewDataCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, int i2, boolean z) {
            super(0);
            this.$viewDataCount = i;
            this.$slot = i2;
            this.$isFromUser = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyPhotoSlotFocusChanged] ignore, invalid data range, total=" + this.$viewDataCount + ", slot=" + this.$slot + ", isFromUser=" + this.$isFromUser;
        }
    }

    /* compiled from: PresentationContentView.kt */
    /* loaded from: classes8.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f12635a;

        public e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f12635a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f12635a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f12635a;
        }

        public final int hashCode() {
            return this.f12635a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f12635a.invoke(obj);
        }
    }

    /* compiled from: PresentationContentView.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $pendingSlot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i) {
            super(0);
            this.$pendingSlot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[updateSelection] delaying, pendingSlot="), this.$pendingSlot, ", hasPendingAdapterUpdates=true");
        }
    }

    /* compiled from: PresentationContentView.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $pagerSelection;
        final /* synthetic */ int $pendingSlot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i, Integer num) {
            super(0);
            this.$pendingSlot = i;
            this.$pagerSelection = num;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateSelection] updating, pendingSlot=" + this.$pendingSlot + ", pagerSelection=" + this.$pagerSelection;
        }
    }

    public ynh(PresentationOwner presentationOwner, PresentationContentViewModel presentationContentViewModel, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(presentationOwner, "presentationOwner");
        Intrinsics.checkNotNullParameter(presentationContentViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        this.f12632a = presentationOwner;
        this.b = presentationContentViewModel;
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.cast_presentation_layout, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.c = inflate;
    }

    public final int a() {
        Integer value = this.b.z.f13742a.getValue();
        if (value == null) {
            return -1;
        }
        return value.intValue();
    }

    public final void b(int i, boolean z) {
        boolean z2;
        if (!this.e) {
            kg8.i("PresentationContentView", new c(i, z), 2);
            return;
        }
        int i2 = PresentationContentViewModel.X;
        PresentationContentViewModel presentationContentViewModel = this.b;
        int c2 = PresentationContentViewModel.Companion.c(presentationContentViewModel.u);
        if (i < 0 || i >= PresentationContentViewModel.Companion.c(presentationContentViewModel.u)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            kg8.i("PresentationContentView", new d(c2, i, z), 2);
            return;
        }
        kg8.e("PresentationContentView", "[notifyPhotoSlotFocusChanged] slot: " + i + " isFromUser: " + z, null);
        presentationContentViewModel.X(i);
    }

    public final void c(PresentationContentViewModel.f fVar) {
        Unit unit;
        PresentationContentViewModel.e eVar = fVar.b;
        if (eVar != null) {
            PhotoPager photoPager = this.f;
            Integer num = null;
            int i = eVar.b;
            if (photoPager == null) {
                unit = null;
            } else if (photoPager.getHasPendingAdapterUpdates()) {
                kg8.i("PresentationContentView", new f(i), 2);
                photoPager.post(new ozl(this, 1));
                return;
            } else {
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                this.e = true;
                PhotoPager photoPager2 = this.f;
                if (photoPager2 != null) {
                    num = Integer.valueOf(photoPager2.getCurrentSelection());
                }
                kg8.i("PresentationContentView", new g(i, num), 2);
                if (num != null && i == num.intValue()) {
                    b(i, false);
                    return;
                }
                PhotoPager photoPager3 = this.f;
                if (photoPager3 != null) {
                    photoPager3.post(new Runnable(i, photoPager3) { // from class: com.oplus.aiunit.vision.wnh

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ PhotoPager f11787a;
                        public final /* synthetic */ int b;

                        {
                            this.f11787a = r2;
                            this.b = r1;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            PhotoPager photoPager4 = this.f11787a;
                            Intrinsics.checkNotNullParameter(photoPager4, "$it");
                            photoPager4.o(this.b, false);
                        }
                    });
                }
            }
        }
    }
}
