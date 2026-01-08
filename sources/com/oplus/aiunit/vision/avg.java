package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotContract.kt */
/* loaded from: classes9.dex */
public final class avg extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ yug this$0;

    /* compiled from: PhotoSlotContract.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isChangedDone;
        final /* synthetic */ yug this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yug yug, boolean z) {
            super(0);
            this.this$0 = yug;
            this.$isChangedDone = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[onDisplayConstraintChangedCallback] slot=");
            d p = this.this$0.p();
            sb.append(p != null ? Integer.valueOf(p.b) : null);
            sb.append(" isChangedDone=");
            sb.append(this.$isChangedDone);
            sb.append(" isTransitionExpand=");
            sb.append(this.this$0.s());
            return sb.toString();
        }
    }

    /* compiled from: PhotoSlotContract.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDisplayConstraintChangedCallback] cannot transform PhotoSlot cause panel is not idle! transform quest will be pending until panel idled.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public avg(yug yug) {
        super(1);
        this.this$0 = yug;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(yug yug) {
        Intrinsics.checkNotNullParameter(yug, "this$0");
        yug.x(yug.r());
        yug.z(yug.r());
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        kg8.c("PhotoSlotContract", 3, new a(this.this$0, z));
        if (z) {
            yug yug = this.this$0;
            if (!yug.l) {
                kg8.H("PhotoSlotContract", 3, b.INSTANCE);
                yug yug2 = this.this$0;
                yug2.m = new tji(yug2, 4);
            } else if (yug.s()) {
                yug yug3 = this.this$0;
                yug3.x(yug3.r());
                yug yug4 = this.this$0;
                yug4.z(yug4.r());
            }
        }
    }
}
