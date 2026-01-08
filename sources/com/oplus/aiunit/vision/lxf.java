package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class lxf implements tkk {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoLnSSection f6956a;
    public final /* synthetic */ tkk b;

    public /* synthetic */ lxf(PhotoLnSSection photoLnSSection, tkk tkk) {
        this.f6956a = photoLnSSection;
        this.b = tkk;
    }

    public final void a(boolean z) {
        int i = PhotoLnSSection.F;
        PhotoLnSSection photoLnSSection = this.f6956a;
        Intrinsics.checkNotNullParameter(photoLnSSection, "this$0");
        bd2.g(photoLnSSection.D().K().o, Boolean.valueOf(z));
        if (!z) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(photoLnSSection), tfj.i(Dispatchers.INSTANCE), null, new nzf(photoLnSSection, null), 2, null);
        }
        tkk tkk = this.b;
        if (tkk != null) {
            ((lxf) tkk).a(z);
        }
    }
}
