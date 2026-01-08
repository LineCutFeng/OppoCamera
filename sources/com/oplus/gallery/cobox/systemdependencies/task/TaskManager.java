package com.oplus.gallery.cobox.systemdependencies.task;

import com.oplus.aiunit.vision.rd8;
import com.oplus.aiunit.vision.xj9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: TaskManager.kt */
/* loaded from: classes8.dex */
public interface TaskManager {

    /* compiled from: TaskManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/task/TaskManager$Pipe;", "", "(Ljava/lang/String;I)V", "Main", "Rendering", "Output", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class Pipe extends Enum<Pipe> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Pipe[] $VALUES;
        public static final Pipe Main = new Pipe("Main", 0);
        public static final Pipe Rendering = new Pipe("Rendering", 1);
        public static final Pipe Output = new Pipe("Output", 2);

        private static final /* synthetic */ Pipe[] $values() {
            return new Pipe[]{Main, Rendering, Output};
        }

        static {
            Pipe[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Pipe(String str, int i) {
        }

        public static EnumEntries<Pipe> getEntries() {
            return $ENTRIES;
        }

        public static Pipe valueOf(String str) {
            return (Pipe) Enum.valueOf(Pipe.class, str);
        }

        public static Pipe[] values() {
            return (Pipe[]) $VALUES.clone();
        }
    }

    /* compiled from: TaskManager.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    MainCoroutineDispatcher B();

    Job D0(CoroutineDispatcher coroutineDispatcher, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2);

    <R> rd8<R> G0(Pipe pipe, boolean z, Function0<? extends R> function0);

    CoroutineDispatcher O0();

    ExecutorCoroutineDispatcher R0();

    xj9 p();

    xj9 r();

    <T> Deferred<T> s0(CoroutineDispatcher coroutineDispatcher, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2);
}
