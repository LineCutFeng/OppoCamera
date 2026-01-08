package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.videoeditorpage.resource.room.entity.BaseMusicItem;
import com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter;
import com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.CloudSongLibFragment;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: CloudSongLibFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.CloudSongLibFragment$addObserve$1", f = "CloudSongLibFragment.kt", i = {}, l = {EventType.SCENE_MODE_HOLIDAY}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class fr3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CloudSongLibFragment this$0;

    /* compiled from: CloudSongLibFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.CloudSongLibFragment$addObserve$1$1", f = "CloudSongLibFragment.kt", i = {}, l = {EventType.SCENE_MODE_FILE_UPLOAD}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ CloudSongLibFragment this$0;

        /* compiled from: CloudSongLibFragment.kt */
        /* renamed from: com.oplus.aiunit.vision.fr3$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C0190a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CloudSongLibFragment f4248a;

            public C0190a(CloudSongLibFragment cloudSongLibFragment) {
                this.f4248a = cloudSongLibFragment;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Integer num;
                List list = (List) obj;
                int i = CloudSongLibFragment.t;
                CloudSongLibFragment cloudSongLibFragment = this.f4248a;
                cloudSongLibFragment.getClass();
                StringBuilder sb = new StringBuilder("[processData],size= ");
                if (list != null) {
                    num = Integer.valueOf(list.size());
                } else {
                    num = null;
                }
                sb.append(num);
                kg8.b("CloudSongLibFragment", 3, sb.toString());
                if (list != null) {
                    SongLibraryAdapter songLibraryAdapter = cloudSongLibFragment.p;
                    if (songLibraryAdapter != null) {
                        songLibraryAdapter.A(null, list);
                    }
                } else {
                    SongLibraryAdapter songLibraryAdapter2 = cloudSongLibFragment.p;
                    if (songLibraryAdapter2 != null) {
                        songLibraryAdapter2.d.clear();
                        songLibraryAdapter2.notifyDataSetChanged();
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CloudSongLibFragment cloudSongLibFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = cloudSongLibFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CloudSongLibFragment cloudSongLibFragment = this.this$0;
                int i2 = CloudSongLibFragment.t;
                StateFlow<List<BaseMusicItem>> stateFlow = cloudSongLibFragment.T1().g;
                C0190a aVar = new C0190a(this.this$0);
                this.label = 1;
                if (stateFlow.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fr3(CloudSongLibFragment cloudSongLibFragment, Continuation<? super fr3> continuation) {
        super(2, continuation);
        this.this$0 = cloudSongLibFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fr3(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CloudSongLibFragment cloudSongLibFragment = this.this$0;
            Lifecycle.State state = Lifecycle.State.STARTED;
            a aVar = new a(cloudSongLibFragment, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(cloudSongLibFragment, state, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fr3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
