package com.oplus.aiunit.vision;

import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorFragmentMusicListBinding;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorMusicLibraryUnavailableBinding;
import com.oplus.gallery.videoeditorpage.resource.room.entity.BaseMusicItem;
import com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter;
import com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: LocalAudioFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment$observeMusicData$1", f = "LocalAudioFragment.kt", i = {}, l = {EventType.SCENE_MODE_DOWNLOAD}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class bvb extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LocalAudioFragment this$0;

    /* compiled from: LocalAudioFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment$observeMusicData$1$1", f = "LocalAudioFragment.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ LocalAudioFragment this$0;

        /* compiled from: LocalAudioFragment.kt */
        /* renamed from: com.oplus.aiunit.vision.bvb$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C0122a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ LocalAudioFragment f2543a;

            public C0122a(LocalAudioFragment localAudioFragment) {
                this.f2543a = localAudioFragment;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean z;
                LinearLayout linearLayout;
                RecyclerView recyclerView;
                List list = (List) obj;
                int i = LocalAudioFragment.z;
                LocalAudioFragment localAudioFragment = this.f2543a;
                localAudioFragment.getClass();
                List list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                String str = null;
                RecyclerView recyclerView2 = null;
                if (z) {
                    kg8.l("LocalAudioFragment", 3, "Received empty music list", null);
                    localAudioFragment.T1();
                    SongLibraryAdapter songLibraryAdapter = localAudioFragment.s;
                    if (songLibraryAdapter != null) {
                        songLibraryAdapter.d.clear();
                        songLibraryAdapter.notifyDataSetChanged();
                    }
                    VideoeditorFragmentMusicListBinding videoeditorFragmentMusicListBinding = localAudioFragment.x;
                    if (videoeditorFragmentMusicListBinding != null) {
                        recyclerView2 = videoeditorFragmentMusicListBinding.b;
                    }
                    if (recyclerView2 != null) {
                        recyclerView2.setVisibility(8);
                    }
                } else {
                    VideoeditorMusicLibraryUnavailableBinding videoeditorMusicLibraryUnavailableBinding = localAudioFragment.y;
                    if (videoeditorMusicLibraryUnavailableBinding != null) {
                        linearLayout = videoeditorMusicLibraryUnavailableBinding.d;
                    } else {
                        linearLayout = null;
                    }
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                    VideoeditorFragmentMusicListBinding videoeditorFragmentMusicListBinding2 = localAudioFragment.x;
                    if (videoeditorFragmentMusicListBinding2 != null) {
                        recyclerView = videoeditorFragmentMusicListBinding2.b;
                    } else {
                        recyclerView = null;
                    }
                    if (recyclerView != null) {
                        recyclerView.setVisibility(0);
                    }
                    SongLibraryAdapter songLibraryAdapter2 = localAudioFragment.s;
                    if (songLibraryAdapter2 != null) {
                        BaseMusicItem baseMusicItem = (BaseMusicItem) CollectionsKt.getOrNull(songLibraryAdapter2.d, songLibraryAdapter2.h);
                        if (baseMusicItem != null) {
                            str = baseMusicItem.getFilePath();
                        }
                        songLibraryAdapter2.A(str, list);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(LocalAudioFragment localAudioFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = localAudioFragment;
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
                LocalAudioFragment localAudioFragment = this.this$0;
                int i2 = LocalAudioFragment.z;
                StateFlow<List<BaseMusicItem>> stateFlow = localAudioFragment.V1().g;
                C0122a aVar = new C0122a(this.this$0);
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
    public bvb(LocalAudioFragment localAudioFragment, Continuation<? super bvb> continuation) {
        super(2, continuation);
        this.this$0 = localAudioFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bvb(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LocalAudioFragment localAudioFragment = this.this$0;
            Lifecycle.State state = Lifecycle.State.STARTED;
            a aVar = new a(localAudioFragment, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(localAudioFragment, state, aVar, this) == coroutine_suspended) {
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
        return ((bvb) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
