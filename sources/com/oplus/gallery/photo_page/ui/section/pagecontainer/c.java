package com.oplus.gallery.photo_page.ui.section.pagecontainer;

import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class c extends Lambda implements Function0<a> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends ContentObserver {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoContainerSection f14424a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoContainerSection photoContainerSection, Handler handler) {
            super(handler);
            this.f14424a = photoContainerSection;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            FragmentActivity activity = ((PhotoFragment) this.f14424a.f13946a.w1()).getActivity();
            if (activity != null) {
                kg8.e("PhotoContainerSection", "[notifyAutoRotateModeChanged] auto rotate changed. requestedOrientation = -1", null);
                activity.setRequestedOrientation(-1);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(PhotoContainerSection photoContainerSection) {
        super(0);
        this.this$0 = photoContainerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final a invoke() {
        return new a(this.this$0, new Handler(Looper.getMainLooper()));
    }
}
