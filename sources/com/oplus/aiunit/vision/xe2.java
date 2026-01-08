package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.provider.Settings;
import android.view.AttachedSurfaceControl;
import android.view.SurfaceControl;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: BrightenSession.kt */
/* loaded from: classes9.dex */
public class xe2 implements IBrightenSession {

    /* renamed from: a  reason: collision with root package name */
    public final IScreen.BrightenScene f12072a;
    public com.oplus.gallery.framework.abilities.hardware.screen.hdr.a b;
    public SurfaceControl c;
    public AttachedSurfaceControl d;
    public boolean g;
    public int h;
    public xla k;
    public boolean l;
    public int e = -1;
    public final Object f = new Object();
    public final Lazy i = LazyKt.lazy(c.INSTANCE);
    public boolean j = true;

    /* compiled from: BrightenSession.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12073a;

        static {
            int[] iArr = new int[IBrightenSession.BacklightMode.values().length];
            try {
                iArr[IBrightenSession.BacklightMode.CLOSE_CAMERA_DOLBY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f12073a = iArr;
        }
    }

    /* compiled from: BrightenSession.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ xe2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(xe2 xe2) {
            super(0);
            this.this$0 = xe2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "applyTransaction scene -> " + this.this$0.f12072a;
        }
    }

    /* compiled from: BrightenSession.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<SurfaceControl.Transaction> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SurfaceControl.Transaction invoke() {
            return new SurfaceControl.Transaction();
        }
    }

    public xe2(IScreen.BrightenScene brightenScene, xla xla) {
        Intrinsics.checkNotNullParameter(brightenScene, "scene");
        this.f12072a = brightenScene;
        this.k = xla;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public final void D3(IBrightenSession.SessionEvent sessionEvent) {
        Unit unit;
        Intrinsics.checkNotNullParameter(sessionEvent, NotificationCompat.CATEGORY_EVENT);
        xla xla = this.k;
        if (xla != null) {
            xla.c(this, sessionEvent);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("BrightenSession", "Session executor is null when notify session event " + sessionEvent + FilenameUtils.EXTENSION_SEPARATOR, null);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public final SurfaceControl.Transaction E0() {
        return (SurfaceControl.Transaction) this.i.getValue();
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public final void F1(AttachedSurfaceControl attachedSurfaceControl) {
        this.d = attachedSurfaceControl;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public boolean H3(SurfaceControl.Transaction transaction, IHdrMetadataPack iHdrMetadataPack, px6 px6) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, "metaDataPack");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        xla xla = this.k;
        if (xla != null) {
            return xla.l(this, transaction, iHdrMetadataPack, px6);
        }
        kg8.o("BrightenSession", "Session executor is null when set meta data.", null);
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public final void K2(EdrFlags edrFlags) {
        Intrinsics.checkNotNullParameter(edrFlags, "edrFlags");
        kg8.c("BrightenSession", 3, new ye2(this, edrFlags));
        xla xla = this.k;
        if (xla != null) {
            xla.f(this, edrFlags);
            return;
        }
        kg8.o("BrightenSession", "Can't set edr flags for executor is null with session " + this, null);
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public boolean O7(SurfaceControl.Transaction transaction, Bitmap bitmap, px6 px6) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        xla xla = this.k;
        if (xla != null) {
            return xla.b(this, transaction, bitmap, px6);
        }
        kg8.o("BrightenSession", "Executor is null when setMaskImage by session " + this, null);
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public final IBrightenSession.ChannelState U2() {
        IBrightenSession.ChannelState m;
        xla xla = this.k;
        if (xla != null && (m = xla.m(this)) != null) {
            return m;
        }
        kg8.o("BrightenSession", "Session executor is null when get channel state", null);
        return IBrightenSession.ChannelState.INITIAL;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public void Y6(SurfaceControl surfaceControl, v4a v4a) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        this.c = surfaceControl;
        if (surfaceControl != null) {
            this.h = xzb.e(surfaceControl);
        }
        if (!this.l) {
            this.l = true;
            xla xla = this.k;
            if (xla != null) {
                xla.h(this, v4a);
                return;
            }
            kg8.o("BrightenSession", "sessionExecutor instance is null when session " + this + " opened.", null);
            v4a.a(false);
            return;
        }
        v4a.a(true);
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public final boolean Z() {
        Unit unit;
        kg8.c("BrightenSession", 3, new b(this));
        xla xla = this.k;
        if (xla != null) {
            xla.d(this);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit != null) {
            return true;
        }
        kg8.o("BrightenSession", "Can't apply transaction for executor is null with session " + this, null);
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public boolean Z3(ux6 ux6, SurfaceControl.Transaction transaction, px6 px6) {
        boolean z;
        Intrinsics.checkNotNullParameter(ux6, "parameters");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        float[] fArr = ux6.e.b;
        int length = fArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = true;
                break;
            } else if (!Float.isFinite(fArr[i])) {
                z = false;
                break;
            } else {
                i++;
            }
        }
        if (!z) {
            Rect rect = new Rect(0, 0, 0, 0);
            Intrinsics.checkNotNullParameter(rect, "<set-?>");
            ux6.d = rect;
            xgc c2 = xgc.c();
            Intrinsics.checkNotNullExpressionValue(c2, "obtain(...)");
            Intrinsics.checkNotNullParameter(c2, "<set-?>");
            ux6.e = c2;
            kg8.o("BrightenSession", "setEdrParameters， containerMatrix is NAN, session:" + this, null);
        }
        xla xla = this.k;
        if (xla != null) {
            if (transaction == null) {
                transaction = new SurfaceControl.Transaction();
            }
            return xla.e(this, ux6, transaction, px6);
        }
        kg8.o("BrightenSession", "Session executor is null when set posture.", null);
        return false;
    }

    public xe2 a() {
        xe2 xe2 = new xe2(this.f12072a, this.k);
        xe2.c(this);
        return xe2;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public final boolean a5(IHdrMetadataPack iHdrMetadataPack) {
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, "metaDataPack");
        xla xla = this.k;
        if (xla != null) {
            return xla.i(this, iHdrMetadataPack);
        }
        kg8.o("BrightenSession", "Session executor is null when check rus info.", null);
        return false;
    }

    public boolean c(xe2 xe2) {
        int i;
        Intrinsics.checkNotNullParameter(xe2, "session");
        synchronized (this.f) {
            if (!xe2.g && (i = xe2.e) != -1) {
                this.e = i;
                xe2.g = true;
                return true;
            }
            kg8.A("BrightenSession", "Error, the session can't be inherited. Inherit state " + xe2.g + ", index " + xe2.e + FilenameUtils.EXTENSION_SEPARATOR);
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.l) {
            xla xla = this.k;
            if (xla != null) {
                xla.a(this);
            }
            this.c = null;
            this.d = null;
            this.b = null;
            this.k = null;
            this.l = false;
        }
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public final IScreen.BrightenScene i() {
        return this.f12072a;
    }

    public boolean k() {
        return this.j;
    }

    public void m() {
        this.j = false;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public final boolean s1(SurfaceControl.Transaction transaction, v9c v9c, px6 px6) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(v9c, "animationData");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        xla xla = this.k;
        if (xla != null) {
            return xla.j(this, transaction, v9c, px6);
        }
        kg8.o("BrightenSession", "Executor is null when setMaskImageAnimated by session " + this, null);
        return false;
    }

    @Override // java.lang.Object
    public final String toString() {
        return "instance " + hashCode() + " scene " + this.f12072a + ", surfaceKey " + this.h + ", index " + this.e + ", active:" + k();
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public final boolean x8(IBrightenSession.BacklightMode backlightMode) {
        Object obj;
        Intrinsics.checkNotNullParameter(backlightMode, RequestParamConstant.RSP_KEY_MODE);
        kg8.K("BrightenSession", "setBacklightMode. " + backlightMode, null);
        if (a.f12073a[backlightMode.ordinal()] == 1) {
            try {
                Result.Companion companion = Result.Companion;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                obj = Result.m99constructorimpl(Boolean.valueOf(Settings.Secure.putInt(context.getContentResolver(), "oplus_camera_record_dolby", 0)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 == null) {
                return true;
            }
            n4c.b(r2, new StringBuilder("setBacklightMode. call Settings.Secure.putInt failed! oplus_camera_record_dolby, "), "BrightenSession", null);
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public void reset() {
    }
}
