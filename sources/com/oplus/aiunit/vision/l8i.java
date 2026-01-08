package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlay;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class l8i implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6660a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l8i(Object obj, int i) {
        this.f6660a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f6660a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$observer");
                function1.invoke(obj);
                return;
            case 1:
                PhotoPlaybackOverlay photoPlaybackOverlay = (PhotoPlaybackOverlay) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                Intrinsics.checkNotNullParameter(photoPlaybackOverlay, "this$0");
                if (booleanValue) {
                    photoPlaybackOverlay.i(false);
                    return;
                }
                return;
            default:
                fo6 fo6 = (fo6) obj2;
                Intrinsics.checkNotNullParameter(fo6, "this$0");
                Intrinsics.checkNotNullParameter((List) obj, "stickerItems");
                fo6.getClass();
                Intrinsics.throwUninitializedPropertyAccessException("stickerListView");
                throw null;
        }
    }
}
