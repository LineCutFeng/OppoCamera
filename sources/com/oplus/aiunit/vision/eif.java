package com.oplus.aiunit.vision;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.graphics.drawable.ColorDrawable;
import android.provider.Settings;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class eif extends Lambda implements Function1<PhotoInputArgumentsViewModel.c, Unit> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $expectedScreenOrientation;
        final /* synthetic */ Integer $requestedScreenOrientation;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Integer num, Integer num2) {
            super(0);
            this.$requestedScreenOrientation = num;
            this.$expectedScreenOrientation = num2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setupScreenOrientationIfNeeded] requestedOrientation = " + this.$requestedScreenOrientation + " , expectedScreenOrientation = " + this.$expectedScreenOrientation;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eif(PhotoContainerSection photoContainerSection) {
        super(1);
        this.this$0 = photoContainerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoInputArgumentsViewModel.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoInputArgumentsViewModel.c cVar) {
        FragmentActivity activity;
        ContentResolver contentResolver;
        this.this$0.y0();
        if (cVar.o) {
            this.this$0.E0(new ColorDrawable(0), Boolean.TRUE);
        }
        if (cVar.G) {
            PhotoContainerSection photoContainerSection = this.this$0;
            photoContainerSection.getClass();
            if (h01.c()) {
                ActivityManager.TaskDescription.Builder builder = new ActivityManager.TaskDescription.Builder();
                builder.setBackgroundColor((int) ViewCompat.MEASURED_STATE_MASK);
                ActivityManager.TaskDescription build = builder.build();
                Intrinsics.checkNotNullExpressionValue(build, "build(...)");
                FragmentActivity activity2 = ((PhotoFragment) photoContainerSection.f13946a.w1()).getActivity();
                if (activity2 != null) {
                    activity2.setTaskDescription(build);
                }
            }
        }
        if (PhotoContainerSection.c0(this.this$0).J().o().getBoolean("from-external")) {
            Integer num = null;
            Integer num2 = cVar.s;
            Integer valueOf = num2 != null ? Integer.valueOf(ft.a(num2.intValue())) : null;
            FragmentActivity activity3 = ((PhotoFragment) this.this$0.f13946a.w1()).getActivity();
            if (activity3 != null) {
                num = Integer.valueOf(activity3.getRequestedOrientation());
            }
            kg8.i("PhotoContainerSection", new a(num, valueOf), 2);
            if (!Intrinsics.areEqual(num, valueOf) && valueOf != null) {
                PhotoContainerSection photoContainerSection2 = this.this$0;
                int intValue = valueOf.intValue();
                FragmentActivity activity4 = ((PhotoFragment) photoContainerSection2.f13946a.w1()).getActivity();
                if (activity4 != null) {
                    activity4.setRequestedOrientation(intValue);
                }
            }
        }
        if (Intrinsics.areEqual(cVar.C, "camera") && !cVar.l && (activity = ((PhotoFragment) this.this$0.f13946a.w1()).getActivity()) != null && (contentResolver = activity.getContentResolver()) != null) {
            contentResolver.registerContentObserver(Settings.System.getUriFor("accelerometer_rotation"), false, (ContentObserver) this.this$0.Q.getValue());
        }
    }
}
