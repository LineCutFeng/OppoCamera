package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OrigDownloadTaskCreator.kt */
/* loaded from: classes8.dex */
public final class cke implements doa {

    /* compiled from: OrigDownloadTaskCreator.kt */
    /* loaded from: classes8.dex */
    public static final class a implements y18 {

        /* renamed from: a  reason: collision with root package name */
        public y18 f2830a;
        public final czk b;

        public a(y18 y18, czk czk) {
            this.f2830a = y18;
            this.b = czk;
        }

        @Override // com.oplus.aiunit.vision.y18
        public final void a(int i, String str, boolean z) {
            nl.f("onFinished, success = ", z, "OrigDownloadTaskCreator", null);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new bke(this, z, i, str, null), 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.doa
    public final qje a(Activity activity, List list, y18 y18, FileProcessScene fileProcessScene, czk czk, by2 by2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(list, "paths");
        Intrinsics.checkNotNullParameter(fileProcessScene, "scene");
        qje qje = new qje(activity, list, new a(y18, czk), fileProcessScene, czk);
        qje.f = by2;
        return qje;
    }
}
