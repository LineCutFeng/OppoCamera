package com.oplus.aiunit.vision;

import com.heytap.addon.zoomwindow.IOplusZoomWindowObserver;
import com.heytap.addon.zoomwindow.OplusZoomWindowInfo;
import com.heytap.addon.zoomwindow.OplusZoomWindowManager;
import com.oplus.aiunit.vision.gao;
import com.oplus.aiunit.vision.qga;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OplusZoomWindowObserverAImp.kt */
/* loaded from: classes6.dex */
public final class oie extends qga {
    public final a c = new a();
    public final Lazy d = LazyKt.lazy(b.INSTANCE);

    /* compiled from: OplusZoomWindowObserverAImp.kt */
    /* loaded from: classes6.dex */
    public final class a extends IOplusZoomWindowObserver.Stub {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.heytap.addon.zoomwindow.IOplusZoomWindowObserver
        public final void onInputMethodChanged(boolean z) {
            qga.a aVar = oie.this.f8981a;
        }

        @Override // com.heytap.addon.zoomwindow.IOplusZoomWindowObserver
        public final void onZoomWindowDied(String str) {
            qga.a aVar = oie.this.f8981a;
        }

        @Override // com.heytap.addon.zoomwindow.IOplusZoomWindowObserver
        public final void onZoomWindowHide(OplusZoomWindowInfo oplusZoomWindowInfo) {
            Intrinsics.checkNotNullParameter(oplusZoomWindowInfo, "zoomWindowInfo");
            qga.a aVar = oie.this.f8981a;
            if (aVar != null) {
                Intrinsics.checkNotNullParameter(oplusZoomWindowInfo, "zoomWindowInfo");
                boolean z = oplusZoomWindowInfo.windowShown;
                gao gao = ((gao.a) aVar).f4499a.get();
                if (gao != null) {
                    gao.a(gao);
                }
            }
        }

        @Override // com.heytap.addon.zoomwindow.IOplusZoomWindowObserver
        public final void onZoomWindowShow(OplusZoomWindowInfo oplusZoomWindowInfo) {
            Intrinsics.checkNotNullParameter(oplusZoomWindowInfo, "zoomWindowInfo");
            qga.a aVar = oie.this.f8981a;
            if (aVar != null) {
                Intrinsics.checkNotNullParameter(oplusZoomWindowInfo, "zoomWindowInfo");
                boolean z = oplusZoomWindowInfo.windowShown;
                gao gao = ((gao.a) aVar).f4499a.get();
                if (gao != null) {
                    gao.a(gao);
                }
            }
        }
    }

    /* compiled from: OplusZoomWindowObserverAImp.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<OplusZoomWindowManager> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final OplusZoomWindowManager invoke() {
            return OplusZoomWindowManager.getInstance();
        }
    }

    public oie() {
        this.b = OplusZoomWindowManager.WINDOWING_MODE_ZOOM;
    }
}
