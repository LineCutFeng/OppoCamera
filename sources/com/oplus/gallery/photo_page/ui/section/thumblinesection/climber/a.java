package com.oplus.gallery.photo_page.ui.section.thumblinesection.climber;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.a.C0858a;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.a.b;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StateMachine.kt */
/* loaded from: classes9.dex */
public abstract class a<S extends b, E extends C0858a> {

    /* compiled from: StateMachine.kt */
    /* renamed from: com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static class C0858a {
    }

    /* compiled from: StateMachine.kt */
    /* loaded from: classes9.dex */
    public static abstract class b {
    }

    /* compiled from: StateMachine.kt */
    /* JADX WARN: Incorrect field signature: TS; */
    /* JADX WARN: Incorrect field signature: TE; */
    /* loaded from: classes9.dex */
    public final class c {

        /* renamed from: a  reason: collision with root package name */
        public final b f14527a;
        public final b b;
        public final C0858a c;

        public c(ClimberStateMachine.b bVar, ClimberStateMachine.b bVar2, ClimberStateMachine.a aVar) {
            Intrinsics.checkNotNullParameter(bVar, "current");
            Intrinsics.checkNotNullParameter(bVar2, TypedValues.AttributesType.S_TARGET);
            Intrinsics.checkNotNullParameter(aVar, NotificationCompat.CATEGORY_EVENT);
            this.f14527a = bVar;
            this.b = bVar2;
            this.c = aVar;
        }
    }

    public abstract void a(S s);
}
