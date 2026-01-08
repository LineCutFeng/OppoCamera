package com.oplus.gallery.basebiz.viewgallery.viewaction;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import com.oplus.aiunit.vision.IntentSenderNotifier;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kki;
import com.oplus.aiunit.vision.lki;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecycleBinViewAction.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/basebiz/viewgallery/viewaction/RecycleBinViewAction$startRecyclerAlbum$resultCallback$1", "Landroidx/activity/result/ActivityResultCallback;", "Landroidx/activity/result/ActivityResult;", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class RecycleBinViewAction$startRecyclerAlbum$resultCallback$1 implements ActivityResultCallback<ActivityResult> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ lki f13500a;

    public RecycleBinViewAction$startRecyclerAlbum$resultCallback$1(lki lki) {
        this.f13500a = lki;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // androidx.activity.result.ActivityResultCallback
    public final void onActivityResult(ActivityResult activityResult) {
        ActivityResult activityResult2 = activityResult;
        Intrinsics.checkNotNullParameter(activityResult2, "result");
        kg8.c("RecycleBinViewAction", 3, new kki(activityResult2));
        if (activityResult2.getResultCode() == -1) {
            lki.i(this.f13500a);
        } else {
            this.f13500a.f4198a.finish();
        }
        IntentSenderNotifier intentSenderNotifier = this.f13500a.f4198a.n;
        if (intentSenderNotifier != null) {
            Intrinsics.checkNotNullParameter(this, "listener");
            synchronized (intentSenderNotifier.a()) {
                intentSenderNotifier.a().remove(this);
            }
        }
    }
}
