package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ConfigEventPort.kt */
/* loaded from: classes8.dex */
public final class r1 {

    /* renamed from: a  reason: collision with root package name */
    public final a f13810a = a.INSTANCE;

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<Configs.WorkflowMode, Configs.WorkflowMode, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(2);
        }

        public final void invoke(Configs.WorkflowMode workflowMode, Configs.WorkflowMode workflowMode2) {
            Intrinsics.checkNotNullParameter(workflowMode, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(workflowMode2, "<anonymous parameter 1>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Configs.WorkflowMode workflowMode, Configs.WorkflowMode workflowMode2) {
            invoke(workflowMode, workflowMode2);
            return Unit.INSTANCE;
        }
    }
}
