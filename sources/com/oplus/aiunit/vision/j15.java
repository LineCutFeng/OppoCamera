package com.oplus.aiunit.vision;

import com.oplus.gallery.widgetpage.ui.picturemanager.CustomPictureManagerFragment;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CustomPictureManagerFragment.kt */
/* loaded from: classes11.dex */
public final class j15 implements y18 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CustomPictureManagerFragment f5715a;
    public final /* synthetic */ List<fue> b;

    public j15(CustomPictureManagerFragment customPictureManagerFragment, ArrayList arrayList) {
        this.f5715a = customPictureManagerFragment;
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.y18
    public final void a(int i, String str, boolean z) {
        if (z) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new i15(this.f5715a, this.b, null), 2, null);
        } else {
            kg8.o("WidgetModeSelectionFragment", dl2.a("onFinished: failed, errCode=", i, ", errMsg=", str), null);
        }
    }
}
