package com.oplus.gallery.photo_page.ui;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.jia;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.xrf;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoExitExecutor.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/PhotoExitExecutor;", "Landroidx/lifecycle/LifecycleEventObserver;", com.baidu.mapauto.auth.net.a.b, "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoExitExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoExitExecutor.kt\ncom/oplus/gallery/photo_page/ui/PhotoExitExecutor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoExitExecutor implements LifecycleEventObserver {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoFragment f14309a;
    public final PhotoViewModel b;
    public a c = new a(0);

    /* compiled from: PhotoExitExecutor.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f14310a;
        public final Lifecycle.Event b;
        public final Function0<Unit> c;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f14310a == aVar.f14310a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return this.c.hashCode() + ((hashCode + (Boolean.hashCode(this.f14310a) * 31)) * 31);
        }

        public final String toString() {
            return "LaunchEventWithLifeCycle(isInvalid=" + this.f14310a + ", launchTime=" + this.b + ", launchBlock=" + this.c + ')';
        }

        public a(boolean z, Lifecycle.Event event, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(event, "launchTime");
            Intrinsics.checkNotNullParameter(function0, "launchBlock");
            this.f14310a = z;
            this.b = event;
            this.c = function0;
        }

        public /* synthetic */ a(int i) {
            this(true, Lifecycle.Event.ON_ANY, a.INSTANCE);
        }
    }

    /* compiled from: PhotoExitExecutor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[normalExit]";
        }
    }

    public PhotoExitExecutor(PhotoFragment photoFragment, PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoFragment, "fragment");
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        this.f14309a = photoFragment;
        this.b = photoViewModel;
        photoFragment.getLifecycle().addObserver(this);
    }

    public static void b(PhotoExitExecutor photoExitExecutor) {
        Unit unit;
        Bundle bundle = new Bundle();
        photoExitExecutor.getClass();
        Intrinsics.checkNotNullParameter(bundle, "extra");
        PhotoViewModel photoViewModel = photoExitExecutor.b;
        PhotoInputArgumentsViewModel.b value = photoViewModel.J().m.getValue();
        if (value != null) {
            jia jia = value.b;
            jia.a(photoViewModel);
            jia.b(photoViewModel);
            boolean z = value.f14605a;
            if (z) {
                kg8.i("PhotoExitExecutor", xrf.INSTANCE, 2);
                FragmentActivity activity = photoExitExecutor.f14309a.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
            if (!z) {
                photoExitExecutor.c();
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.e("PhotoExitExecutor", "[exit] photoExit is null ", null);
            photoExitExecutor.c();
        }
    }

    public final void c() {
        kg8.i("PhotoExitExecutor", b.INSTANCE, 2);
        this.f14309a.E3();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        a aVar = this.c;
        if (!aVar.f14310a && event.compareTo(aVar.b) >= 0) {
            this.c.c.invoke();
            this.c.f14310a = true;
        }
    }
}
