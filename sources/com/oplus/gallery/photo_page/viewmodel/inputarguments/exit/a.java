package com.oplus.gallery.photo_page.viewmodel.inputarguments.exit;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoExitLaunchArgments.kt */
/* loaded from: classes8.dex */
public final class a extends PhotoLaunchArguments {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy<a> f14613a = LazyKt.lazy(C0887a.INSTANCE);

    /* compiled from: PhotoExitLaunchArgments.kt */
    /* renamed from: com.oplus.gallery.photo_page.viewmodel.inputarguments.exit.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0887a extends Lambda implements Function0<a> {
        public static final C0887a INSTANCE = new C0887a();

        public C0887a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(0);
        }
    }

    public a() {
        this(0);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a(int r4) {
        /*
            r3 = this;
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            com.oplus.gallery.photo_page.viewmodel.inputarguments.exit.PhotoLaunchArguments$LaunchTime r0 = com.oplus.gallery.photo_page.viewmodel.inputarguments.exit.PhotoLaunchArguments.LaunchTime.JUST_NOW
            java.lang.String r1 = "bundle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.lang.String r1 = "launchTiming"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r1 = "tag"
            java.lang.String r2 = "default_tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            r1 = 0
            r3.<init>(r4, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.inputarguments.exit.a.<init>(int):void");
    }
}
