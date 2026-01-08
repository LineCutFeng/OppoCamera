package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.task.TaskManager;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBox.kt */
/* loaded from: classes8.dex */
public final class bx3 extends Lambda implements Function1<t6l, Unit> {
    final /* synthetic */ cx3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bx3(cx3 cx3) {
        super(1);
        this.this$0 = cx3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(t6l t6l) {
        invoke(t6l);
        return Unit.INSTANCE;
    }

    public final void invoke(t6l t6l) {
        Intrinsics.checkNotNullParameter(t6l, "$this$$receiver");
        t6l.b(new a(this.this$0));
        t6l.a(new b(this.this$0));
        t6l.c(new c(this.this$0));
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class a implements g6l {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ cx3 f2568a;

        public a(cx3 cx3) {
            this.f2568a = cx3;
        }

        @Override // com.oplus.aiunit.vision.g6l
        public final boolean a(Function0 function0, boolean z) {
            Intrinsics.checkNotNullParameter(function0, TrackHelper.KEY_ACTION_NAME);
            if (this.f2568a.d.G0(TaskManager.Pipe.Main, z, function0) != null) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.g6l
        public final void b() {
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class b implements g6l {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ cx3 f2569a;

        public b(cx3 cx3) {
            this.f2569a = cx3;
        }

        @Override // com.oplus.aiunit.vision.g6l
        public final boolean a(Function0 function0, boolean z) {
            Intrinsics.checkNotNullParameter(function0, TrackHelper.KEY_ACTION_NAME);
            if (this.f2569a.d.G0(TaskManager.Pipe.Rendering, z, function0) != null) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.g6l
        public final void b() {
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class c implements g6l {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ cx3 f2570a;

        public c(cx3 cx3) {
            this.f2570a = cx3;
        }

        @Override // com.oplus.aiunit.vision.g6l
        public final boolean a(Function0 function0, boolean z) {
            Intrinsics.checkNotNullParameter(function0, TrackHelper.KEY_ACTION_NAME);
            if (this.f2570a.d.G0(TaskManager.Pipe.Output, z, function0) != null) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.g6l
        public final void b() {
        }
    }
}
