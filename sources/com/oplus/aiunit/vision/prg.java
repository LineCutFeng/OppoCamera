package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class prg implements y18 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f8637a;
    public final /* synthetic */ PhotoPlaybackViewModel b;

    public prg(Function0<Unit> function0, PhotoPlaybackViewModel photoPlaybackViewModel) {
        this.f8637a = function0;
        this.b = photoPlaybackViewModel;
    }

    @Override // com.oplus.aiunit.vision.y18
    public final void a(int i, String str, boolean z) {
        Function0<Unit> function0 = this.f8637a;
        if (function0 != null) {
            function0.invoke();
        }
        if (z) {
            PhotoPlaybackViewModel photoPlaybackViewModel = this.b;
            PhotoPageManagementViewModel.n(photoPlaybackViewModel.c.S(), true, null, 6);
            photoPlaybackViewModel.y();
            return;
        }
        kg8.K("PhotoPlaybackViewModel", dl2.a("downloadVideoFiles but fail, errCode:", i, " errMsg:", str), null);
    }
}
