package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.SurfaceHolder;
import com.oplus.gallery.photoeditor.editingvvm.olive.e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveViewController.kt */
/* loaded from: classes10.dex */
public final class drd implements SurfaceHolder.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f3385a;

    /* compiled from: OLiveViewController.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ e this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(e eVar) {
            super(0);
            this.this$0 = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "surfaceCreated lastSurfaceDestroyed=" + this.this$0.h;
        }
    }

    /* compiled from: OLiveViewController.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "surfaceDestroyed";
        }
    }

    public drd(e eVar) {
        this.f3385a = eVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        e eVar = this.f3385a;
        kg8.i("OLiveViewController", new a(eVar), 2);
        if (eVar.h && eVar.f.a() && (bitmap = eVar.e) != null) {
            eVar.c(bitmap);
            eVar.a(true);
        }
        eVar.h = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        kg8.i("OLiveViewController", b.INSTANCE, 2);
        this.f3385a.h = true;
    }
}
