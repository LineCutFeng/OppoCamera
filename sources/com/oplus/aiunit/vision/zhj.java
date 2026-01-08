package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.aiunit.vision.mtl;
import com.oplus.gallery.foundation.gstartup.a;
import com.oplus.gallery.foundation.gstartup.task.ExecutePriority;
import com.oplus.gallery.foundation.gstartup.task.ThreadPriority;
import com.oplus.gallery.framework.abilities.search.SearchAbilityImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SearchAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class zhj extends Lambda implements Function0<Unit> {
    final /* synthetic */ SearchAbilityImpl this$0;

    /* compiled from: SearchAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $entrance;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$entrance = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "doOnLaunchActivityCreated, entrance:" + this.$entrance;
        }
    }

    /* compiled from: SearchAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $entrance;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$entrance = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "doOnCPUIdle, entrance:" + this.$entrance;
        }
    }

    /* compiled from: SearchAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "doOnCPUIdle, entrance is CAMERA_INTO_VIEW, no need to init kit. return";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zhj(SearchAbilityImpl searchAbilityImpl) {
        super(0);
        this.this$0 = searchAbilityImpl;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(SearchAbilityImpl searchAbilityImpl, Activity activity, wsl wsl, int i) {
        Intrinsics.checkNotNullParameter(searchAbilityImpl, "this$0");
        Intrinsics.checkNotNullParameter(wsl, "taskCollector");
        kg8.c("Search.SearchAbilityImpl", 3, new a(i));
        if (i == 3) {
            searchAbilityImpl.getClass();
            wsl.a(new uhj(searchAbilityImpl, 0, ThreadPriority.LOW, ExecutePriority.LOW));
        }
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1(SearchAbilityImpl searchAbilityImpl, wsl wsl, int i) {
        Intrinsics.checkNotNullParameter(searchAbilityImpl, "this$0");
        Intrinsics.checkNotNullParameter(wsl, "taskCollector");
        kg8.c("Search.SearchAbilityImpl", 3, new b(i));
        if (i == 4) {
            kg8.c("Search.SearchAbilityImpl", 3, c.INSTANCE);
        } else if (i != 3) {
            searchAbilityImpl.getClass();
            wsl.a(new uhj(searchAbilityImpl, 500, ThreadPriority.LOW, ExecutePriority.LOW));
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        com.oplus.gallery.foundation.gstartup.a.c(new a.b() { // from class: com.oplus.aiunit.vision.xhj
            @Override // com.oplus.gallery.foundation.gstartup.a.b
            public final void a(Activity activity, mtl.b bVar, int i) {
                zhj.invoke$lambda$0(SearchAbilityImpl.this, activity, bVar, i);
            }
        });
        com.oplus.gallery.foundation.gstartup.a.b(new a.c() { // from class: com.oplus.aiunit.vision.yhj
            @Override // com.oplus.gallery.foundation.gstartup.a.c
            public final void a(mtl.b bVar, int i) {
                zhj.invoke$lambda$1(SearchAbilityImpl.this, bVar, i);
            }
        });
    }
}
