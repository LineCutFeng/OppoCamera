package com.oplus.gallery.framework.abilities.hardware.hdr;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.v4a;
import com.oplus.aiunit.vision.xe2;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiBrightenAreaScheduler.kt */
/* loaded from: classes9.dex */
public final class h extends Lambda implements Function0<Unit> {
    final /* synthetic */ v4a $callback;
    final /* synthetic */ xe2 $session;
    final /* synthetic */ g this$0;

    /* compiled from: MultiBrightenAreaScheduler.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ xe2 $session;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(xe2 xe2) {
            super(0);
            this.$session = xe2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Session " + this.$session + " opened.";
        }
    }

    /* compiled from: MultiBrightenAreaScheduler.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14159a;

        static {
            int[] iArr = new int[IScreen.BrightenScene.values().length];
            try {
                iArr[IScreen.BrightenScene.PHOTO_PAGE_PREVIEW_ENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IScreen.BrightenScene.PHOTO_PAGE_PREVIEW_EXIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IScreen.BrightenScene.PHOTO_PAGE_HDR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IScreen.BrightenScene.PHOTO_PAGE_HDR_THUMBNAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14159a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(xe2 xe2, g gVar, v4a v4a) {
        super(0);
        this.$session = xe2;
        this.this$0 = gVar;
        this.$callback = v4a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Unit unit;
        Unit unit2;
        Unit unit3;
        Unit unit4;
        int i = b.f14159a[this.$session.f12072a.ordinal()];
        if (i == 1) {
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine = (MultiBrightenAreaStateMachine) CollectionsKt.firstOrNull((List<? extends Object>) this.this$0.c(this.$session, true));
            if (multiBrightenAreaStateMachine != null) {
                multiBrightenAreaStateMachine.f(MultiBrightenAreaStateMachine.BrightenMessage.PREVIEW_ENTER_SESSION_OPEN.getWhat(), this.$session);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.o("MultiBrightenAreaScheduler", "No StateMachine instance when session " + this.$session + " opened.", null);
            }
            kg8.e("MultiBrightenAreaScheduler", "Session opened " + this.$session, null);
        } else if (i == 2) {
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine2 = (MultiBrightenAreaStateMachine) CollectionsKt.firstOrNull((List<? extends Object>) this.this$0.c(this.$session, false));
            if (multiBrightenAreaStateMachine2 != null) {
                multiBrightenAreaStateMachine2.f(MultiBrightenAreaStateMachine.BrightenMessage.PREVIEW_EXIT_SESSION_OPEN.getWhat(), this.$session);
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                kg8.o("MultiBrightenAreaScheduler", "No StateMachine instance when session " + this.$session + " opened.", null);
            }
        } else if (i == 3) {
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine3 = (MultiBrightenAreaStateMachine) CollectionsKt.firstOrNull((List<? extends Object>) this.this$0.c(this.$session, true));
            if (multiBrightenAreaStateMachine3 != null) {
                multiBrightenAreaStateMachine3.f(MultiBrightenAreaStateMachine.BrightenMessage.PHOTO_SESSION_OPEN.getWhat(), this.$session);
                unit3 = Unit.INSTANCE;
            } else {
                unit3 = null;
            }
            if (unit3 == null) {
                kg8.o("MultiBrightenAreaScheduler", "No StateMachine instance when session " + this.$session + " opened.", null);
            }
        } else if (i == 4) {
            MultiBrightenAreaStateMachine multiBrightenAreaStateMachine4 = (MultiBrightenAreaStateMachine) CollectionsKt.firstOrNull((List<? extends Object>) this.this$0.c(this.$session, false));
            if (multiBrightenAreaStateMachine4 != null) {
                multiBrightenAreaStateMachine4.f(MultiBrightenAreaStateMachine.BrightenMessage.PHOTO_THUMBNAIL_SESSION_OPEN.getWhat(), this.$session);
                unit4 = Unit.INSTANCE;
            } else {
                unit4 = null;
            }
            if (unit4 == null) {
                kg8.o("MultiBrightenAreaScheduler", "No StateMachine instance when session " + this.$session + " opened.", null);
            }
        }
        kg8.i("MultiBrightenAreaScheduler", new a(this.$session), 2);
        v4a v4a = this.$callback;
        if (v4a != null) {
            v4a.a(true);
        }
    }
}
