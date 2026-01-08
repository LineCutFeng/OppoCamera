package com.oplus.aiunit.vision;

import android.graphics.RectF;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.sf4;
import com.oplus.gallery.collagepage.R$string;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CollageNotificationViewModel.kt */
/* loaded from: classes8.dex */
public final class qc4 {

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f8910a;
    public final Channel<NotificationAction> d;
    public final Flow<NotificationAction> e;
    public final MutableSharedFlow<d> h;
    public final MutableSharedFlow<c> i;
    public final MutableStateFlow<a> b = StateFlowKt.MutableStateFlow(a.e.f8915a);
    public final MutableStateFlow<RectF> c = StateFlowKt.MutableStateFlow(null);
    public final MutableStateFlow<b> f = StateFlowKt.MutableStateFlow(b.a.f8916a);
    public final MutableStateFlow<Boolean> g = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    /* compiled from: CollageNotificationViewModel.kt */
    /* loaded from: classes8.dex */
    public static abstract class a {

        /* compiled from: CollageNotificationViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.qc4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0410a extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final C0410a f8911a = new C0410a();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0410a)) {
                    return false;
                }
                C0410a aVar = (C0410a) obj;
                return true;
            }

            public final int hashCode() {
                return 1410344585;
            }

            public final String toString() {
                return "Forbidden";
            }
        }

        /* compiled from: CollageNotificationViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final b f8912a = new b();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return true;
            }

            public final int hashCode() {
                return -121491595;
            }

            public final String toString() {
                return "Loaded";
            }
        }

        /* compiled from: CollageNotificationViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class c extends a {

            /* renamed from: a  reason: collision with root package name */
            public final m84 f8913a;

            public c(m84 m84) {
                Intrinsics.checkNotNullParameter(m84, "error");
                this.f8913a = m84;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof c) && Intrinsics.areEqual(this.f8913a, ((c) obj).f8913a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f8913a.hashCode();
            }

            public final String toString() {
                return "LoadedFailure(error=" + this.f8913a + ')';
            }
        }

        /* compiled from: CollageNotificationViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class d extends a {

            /* renamed from: a  reason: collision with root package name */
            public final long f8914a;
            public final boolean b;

            public d(long j, boolean z) {
                this.f8914a = j;
                this.b = z;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                if (this.f8914a == dVar.f8914a && this.b == dVar.b) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.b) + (Long.hashCode(this.f8914a) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Loading(showTime=");
                sb.append(this.f8914a);
                sb.append(", isImporting=");
                return lg2.c(sb, this.b, ')');
            }
        }

        /* compiled from: CollageNotificationViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class e extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final e f8915a = new e();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                return true;
            }

            public final int hashCode() {
                return 135585391;
            }

            public final String toString() {
                return "Unload";
            }
        }
    }

    /* compiled from: CollageNotificationViewModel.kt */
    /* loaded from: classes8.dex */
    public static abstract class b {

        /* compiled from: CollageNotificationViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends b {

            /* renamed from: a  reason: collision with root package name */
            public static final a f8916a = new a();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return true;
            }

            public final int hashCode() {
                return -539786907;
            }

            public final String toString() {
                return "NoSignal";
            }
        }

        /* compiled from: CollageNotificationViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.qc4$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0411b extends b {

            /* renamed from: a  reason: collision with root package name */
            public final Function1<Boolean, Unit> f8917a;

            public C0411b(rc4 rc4) {
                Intrinsics.checkNotNullParameter(rc4, "reply");
                this.f8917a = rc4;
            }
        }
    }

    /* compiled from: CollageNotificationViewModel.kt */
    /* loaded from: classes8.dex */
    public static abstract class c {

        /* compiled from: CollageNotificationViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends c {

            /* renamed from: a  reason: collision with root package name */
            public static final a f8918a = new a();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return true;
            }

            public final int hashCode() {
                return 216853198;
            }

            public final String toString() {
                return "NoSignal";
            }
        }

        /* compiled from: CollageNotificationViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends c {

            /* renamed from: a  reason: collision with root package name */
            public static final b f8919a = new b();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return true;
            }

            public final int hashCode() {
                return -481893842;
            }

            public final String toString() {
                return "RequestExternalStorageSignal";
            }
        }
    }

    /* compiled from: CollageNotificationViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final String f8920a;
        public final int b;

        public d() {
            this(null, 0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Intrinsics.areEqual(this.f8920a, dVar.f8920a) && this.b == dVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            String str = this.f8920a;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            return Integer.hashCode(this.b) + (i * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ToastData(msg=");
            sb.append(this.f8920a);
            sb.append(", duration=");
            return kj1.a(sb, this.b, ')');
        }

        public d(String str, int i) {
            this.f8920a = str;
            this.b = i;
        }
    }

    public qc4(CollageViewModel collageViewModel) {
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        this.f8910a = collageViewModel;
        Channel<NotificationAction> Channel$default = ChannelKt.Channel$default(-2, null, null, 6, null);
        this.d = Channel$default;
        this.e = FlowKt.receiveAsFlow(Channel$default);
        BufferOverflow bufferOverflow = BufferOverflow.DROP_OLDEST;
        this.h = SharedFlowKt.MutableSharedFlow(0, 1, bufferOverflow);
        this.i = SharedFlowKt.MutableSharedFlow(0, 1, bufferOverflow);
    }

    public final void a(m84 m84) {
        Intrinsics.checkNotNullParameter(m84, "error");
        MutableStateFlow<a> mutableStateFlow = this.b;
        if (!Intrinsics.areEqual(mutableStateFlow.getValue(), a.C0410a.f8911a)) {
            mutableStateFlow.setValue(new a.c(m84));
        }
    }

    public final void b(m84 m84) {
        Intrinsics.checkNotNullParameter(m84, "error");
        boolean z = m84 instanceof sf4.e;
        CollageViewModel collageViewModel = this.f8910a;
        if (z) {
            String string = collageViewModel.getApplication().getString(R$string.collage_replace_failure_please_pause_video_application);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c(string);
            return;
        }
        String string2 = collageViewModel.getApplication().getString(R$string.collage_replace_failure);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        c(string2);
    }

    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        this.h.tryEmit(new d(str, 0));
    }
}
