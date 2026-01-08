package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.IOUtils;

/* compiled from: OperationEndActionsHandler.kt */
@SourceDebugExtension({"SMAP\nOperationEndActionsHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperationEndActionsHandler.kt\ncom/oplus/gallery/videoeditorpage/video/business/preview/OperationEndActionsHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1864#2,3:125\n*S KotlinDebug\n*F\n+ 1 OperationEndActionsHandler.kt\ncom/oplus/gallery/videoeditorpage/video/business/preview/OperationEndActionsHandler\n*L\n74#1:125,3\n*E\n"})
/* loaded from: classes11.dex */
public final class hge {

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArrayList<Function0<Unit>> f5057a = new CopyOnWriteArrayList<>();
    public final AtomicBoolean b = new AtomicBoolean(false);

    /* compiled from: OperationEndActionsHandler.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[executeActions] already executing, skip";
        }
    }

    /* compiled from: OperationEndActionsHandler.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $actionCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$actionCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[executeActions] start executing "), this.$actionCount, " actions");
        }
    }

    /* compiled from: OperationEndActionsHandler.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $actionCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$actionCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[executeActions] copied "), this.$actionCount, " actions, now clearing original list");
        }
    }

    /* compiled from: OperationEndActionsHandler.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $actionCount;
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, int i2) {
            super(0);
            this.$index = i;
            this.$actionCount = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[executeActions] executing action " + (this.$index + 1) + IOUtils.DIR_SEPARATOR_UNIX + this.$actionCount;
        }
    }

    /* compiled from: OperationEndActionsHandler.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $actionCount;
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, int i2) {
            super(0);
            this.$index = i;
            this.$actionCount = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[executeActions] action ");
            sb.append(this.$index + 1);
            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
            return cic.a(sb, this.$actionCount, " executed successfully");
        }
    }

    /* compiled from: OperationEndActionsHandler.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $actionCount;
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i, int i2) {
            super(0);
            this.$index = i;
            this.$actionCount = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[executeActions] execute action ");
            sb.append(this.$index + 1);
            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
            return cic.a(sb, this.$actionCount, " failed");
        }
    }

    /* compiled from: OperationEndActionsHandler.kt */
    /* loaded from: classes11.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $actionCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i) {
            super(0);
            this.$actionCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[executeActions] all "), this.$actionCount, " actions executed");
        }
    }

    /* compiled from: OperationEndActionsHandler.kt */
    /* loaded from: classes11.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $newActionCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i) {
            super(0);
            this.$newActionCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[executeActions] found "), this.$newActionCount, " new actions, continue executing");
        }
    }

    /* compiled from: OperationEndActionsHandler.kt */
    /* loaded from: classes11.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[executeActions] no new actions, execution complete";
        }
    }

    public final void a() {
        CopyOnWriteArrayList<Function0<Unit>> copyOnWriteArrayList = this.f5057a;
        AtomicBoolean atomicBoolean = this.b;
        if (!atomicBoolean.compareAndSet(false, true)) {
            kg8.c("OperationEndActionsHandler", 3, a.INSTANCE);
            return;
        }
        try {
            int size = copyOnWriteArrayList.size();
            kg8.c("OperationEndActionsHandler", 3, new b(size));
            ArrayList arrayList = new ArrayList(copyOnWriteArrayList);
            kg8.c("OperationEndActionsHandler", 3, new c(size));
            copyOnWriteArrayList.clear();
            int i2 = 0;
            for (Object obj : arrayList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Function0 function0 = (Function0) obj;
                kg8.c("OperationEndActionsHandler", 3, new d(i2, size));
                try {
                    function0.invoke();
                    kg8.c("OperationEndActionsHandler", 3, new e(i2, size));
                } catch (Exception e2) {
                    kg8.m("OperationEndActionsHandler", 3, e2, new f(i2, size));
                }
                i2 = i3;
            }
            kg8.c("OperationEndActionsHandler", 3, new g(size));
            atomicBoolean.set(false);
            int size2 = copyOnWriteArrayList.size();
            if (size2 > 0) {
                kg8.c("OperationEndActionsHandler", 3, new h(size2));
                a();
                return;
            }
            kg8.c("OperationEndActionsHandler", 3, i.INSTANCE);
        } catch (Throwable th) {
            atomicBoolean.set(false);
            int size3 = copyOnWriteArrayList.size();
            if (size3 > 0) {
                kg8.c("OperationEndActionsHandler", 3, new h(size3));
                a();
            } else {
                kg8.c("OperationEndActionsHandler", 3, i.INSTANCE);
            }
            throw th;
        }
    }
}
