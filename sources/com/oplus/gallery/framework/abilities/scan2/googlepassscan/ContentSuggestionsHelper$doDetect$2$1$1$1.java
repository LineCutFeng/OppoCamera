package com.oplus.gallery.framework.abilities.scan2.googlepassscan;

import android.app.PendingIntent;
import com.oplus.aiunit.vision.c89;
import com.oplus.aiunit.vision.kg8;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* compiled from: ContentSuggestionsHelper.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/c89;", "detectResult", "", "invoke", "(Lcom/oplus/aiunit/vision/c89;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class ContentSuggestionsHelper$doDetect$2$1$1$1 extends Lambda implements Function1<c89, Unit> {
    final /* synthetic */ AtomicBoolean $isDone;
    final /* synthetic */ Ref.ObjectRef<c89> $result;
    final /* synthetic */ CoroutineScope $this_runCatching;
    final /* synthetic */ Job $waitingJob;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ContentSuggestionsHelper$doDetect$2$1$1$1(AtomicBoolean atomicBoolean, Ref.ObjectRef<c89> objectRef, Job job, CoroutineScope coroutineScope) {
        super(1);
        this.$isDone = atomicBoolean;
        this.$result = objectRef;
        this.$waitingJob = job;
        this.$this_runCatching = coroutineScope;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(c89 c89) {
        invoke(c89);
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(final c89 c89) {
        final boolean andSet = this.$isDone.getAndSet(true);
        final CoroutineScope coroutineScope = this.$this_runCatching;
        kg8.c("ContentSuggestionsHelper", 3, new Function0<String>() { // from class: com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper$doDetect$2$1$1$1.1
            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[doDetect] async on detectResult:" + c89 + ",isActive:" + CoroutineScopeKt.isActive(coroutineScope) + ", alreadyDone=" + andSet;
            }
        });
        if (!andSet) {
            Ref.ObjectRef<c89> objectRef = this.$result;
            T t = c89;
            if (c89 == null) {
                t = new c89((PendingIntent) null, 3);
            }
            objectRef.element = t;
        }
        Job.DefaultImpls.cancel$default(this.$waitingJob, (CancellationException) null, 1, (Object) null);
    }
}
