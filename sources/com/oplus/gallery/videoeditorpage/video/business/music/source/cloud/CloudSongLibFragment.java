package com.oplus.gallery.videoeditorpage.video.business.music.source.cloud;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.a1l;
import com.oplus.aiunit.vision.du3;
import com.oplus.aiunit.vision.fr3;
import com.oplus.aiunit.vision.gr3;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kr3;
import com.oplus.aiunit.vision.mv3;
import com.oplus.aiunit.vision.v3o;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorFragmentChildMusicListBinding;
import com.oplus.gallery.videoeditorpage.resource.room.entity.BaseMusicItem;
import com.oplus.gallery.videoeditorpage.resource.room.entity.SongEntity;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import com.oplus.gallery.videoeditorpage.video.business.base.BaseResourceViewModel;
import com.oplus.gallery.videoeditorpage.video.business.music.BaseMusicFragment;
import com.oplus.gallery.videoeditorpage.video.business.music.source.SongLibraryDialog;
import com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter;
import com.oplus.gallery.videoeditorpage.video.business.music.viewmodel.EditorSongVM;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CloudSongLibFragment.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/music/source/cloud/CloudSongLibFragment;", "Lcom/oplus/gallery/videoeditorpage/video/business/music/BaseMusicFragment;", "Lcom/oplus/gallery/videoeditorpage/video/business/music/source/SongLibraryDialog$b;", "Lcom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/waveform/ui/AudioWaveView$b;", "<init>", "()V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCloudSongLibFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSongLibFragment.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/source/cloud/CloudSongLibFragment\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,446:1\n215#2,2:447\n162#3,8:449\n*S KotlinDebug\n*F\n+ 1 CloudSongLibFragment.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/source/cloud/CloudSongLibFragment\n*L\n311#1:447,2\n383#1:449,8\n*E\n"})
/* loaded from: classes11.dex */
public final class CloudSongLibFragment extends BaseMusicFragment implements SongLibraryDialog.b, AudioWaveView.b {
    public static final /* synthetic */ int t = 0;
    public a1l o;
    public SongLibraryAdapter p;
    public VideoeditorFragmentChildMusicListBinding r;
    public BaseMusicItem s;
    public final Lazy k = LazyKt.lazy(new b(this));
    public final Lazy l = LazyKt.lazy(new e(this));
    public final Lazy m = LazyKt.lazy(new c(this));
    public final Lazy n = LazyKt.lazy(new d(this));
    public int q = -1003;

    /* compiled from: CloudSongLibFragment.kt */
    /* loaded from: classes11.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15758a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[ErrorCode.values().length];
            try {
                iArr[ErrorCode.NO_NETWORK_WHEN_DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ErrorCode.NO_NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ErrorCode.NO_ALLOW_OPEN_NETWORK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ErrorCode.GENERATE_KEY_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f15758a = iArr;
            int[] iArr2 = new int[BaseResourceViewModel.ApplyResourceState.values().length];
            try {
                iArr2[BaseResourceViewModel.ApplyResourceState.LOAD_FILE_CANCEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[BaseResourceViewModel.ApplyResourceState.LOADING_FILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[BaseResourceViewModel.ApplyResourceState.LOAD_FILE_FINISH.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[BaseResourceViewModel.ApplyResourceState.LOAD_FILE_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
        }
    }

    /* compiled from: CloudSongLibFragment.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ CloudSongLibFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CloudSongLibFragment cloudSongLibFragment) {
            super(0);
            this.this$0 = cloudSongLibFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.videoeditor_base_bottom_padding));
        }
    }

    /* compiled from: CloudSongLibFragment.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<EditorSongVM> {
        final /* synthetic */ CloudSongLibFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(CloudSongLibFragment cloudSongLibFragment) {
            super(0);
            this.this$0 = cloudSongLibFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EditorSongVM invoke() {
            FragmentActivity requireActivity = this.this$0.requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            return (EditorSongVM) new ViewModelProvider(requireActivity).get(EditorSongVM.class);
        }
    }

    /* compiled from: CloudSongLibFragment.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<a> {
        final /* synthetic */ CloudSongLibFragment this$0;

        /* compiled from: CloudSongLibFragment.kt */
        /* loaded from: classes11.dex */
        public static final class a implements AVController.c {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CloudSongLibFragment f15759a;

            public a(CloudSongLibFragment cloudSongLibFragment) {
                this.f15759a = cloudSongLibFragment;
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
            public final void a(AVController aVController, int i, int i2, String str) {
                Intrinsics.checkNotNullParameter(aVController, "avController");
                Intrinsics.checkNotNullParameter(str, "details");
                CloudSongLibFragment.S1(this.f15759a, AVController.PlaybackState.ERROR);
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
            public final void b(AVController aVController, AVController.PlaybackState playbackState) {
                Intrinsics.checkNotNullParameter(aVController, "avController");
                Intrinsics.checkNotNullParameter(playbackState, "state");
                CloudSongLibFragment.S1(this.f15759a, playbackState);
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
            public final void c(AVController aVController, int i, int i2, String str) {
                Intrinsics.checkNotNullParameter(aVController, "avController");
                Intrinsics.checkNotNullParameter(str, "details");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(CloudSongLibFragment cloudSongLibFragment) {
            super(0);
            this.this$0 = cloudSongLibFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: CloudSongLibFragment.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ CloudSongLibFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(CloudSongLibFragment cloudSongLibFragment) {
            super(0);
            this.this$0 = cloudSongLibFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.videoeditor_songlist_bottom_padding));
        }
    }

    /* compiled from: CloudSongLibFragment.kt */
    /* loaded from: classes11.dex */
    public static final class f implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15760a;

        public f(gr3 gr3) {
            Intrinsics.checkNotNullParameter(gr3, "function");
            this.f15760a = gr3;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15760a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15760a;
        }

        public final int hashCode() {
            return this.f15760a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15760a.invoke(obj);
        }
    }

    public static final void S1(CloudSongLibFragment cloudSongLibFragment, AVController.PlaybackState playbackState) {
        BaseMusicItem baseMusicItem;
        RecyclerView recyclerView;
        cloudSongLibFragment.getClass();
        kg8.b("CloudSongLibFragment", 3, "[updatePlayState] playState=" + playbackState);
        SongLibraryAdapter songLibraryAdapter = cloudSongLibFragment.p;
        if (songLibraryAdapter != null && (baseMusicItem = (BaseMusicItem) CollectionsKt.getOrNull(songLibraryAdapter.d, songLibraryAdapter.h)) != null) {
            baseMusicItem.setPlayState(playbackState);
            VideoeditorFragmentChildMusicListBinding videoeditorFragmentChildMusicListBinding = cloudSongLibFragment.r;
            if (videoeditorFragmentChildMusicListBinding != null && (recyclerView = videoeditorFragmentChildMusicListBinding.b) != null) {
                recyclerView.post(new v3o(2, recyclerView, songLibraryAdapter));
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView.b
    public final void C1(float f2, long j) {
        a1l a1l = this.o;
        if (a1l != null) {
            long j2 = (long) (((float) j) * f2 * ((float) 1000));
            kg8.b("CloudSongLibFragment", 3, "[onSeekEnd], percent= " + f2 + ", " + j + FileHighlighter.PARAMS_DIVIDER + j2);
            a1l.e(j2);
        }
    }

    public final EditorSongVM T1() {
        return (EditorSongVM) this.m.getValue();
    }

    public final void U1(SongEntity songEntity, boolean z, Function0 function0) {
        Intrinsics.checkNotNullParameter(songEntity, "songItem");
        Intrinsics.checkNotNullParameter(function0, "onPlayerReady");
        a1l a1l = this.o;
        if (a1l != null) {
            a1l.g();
        }
        this.o = null;
        kg8.b("CloudSongLibFragment", 3, "[playSong], path=" + songEntity.getFilePath() + ", isUserAction= " + z);
        String filePath = songEntity.getFilePath();
        if (filePath != null) {
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            a1l a1l2 = new a1l(requireActivity);
            this.o = a1l2;
            d.a aVar = (d.a) this.n.getValue();
            Intrinsics.checkNotNullParameter(aVar, "listener");
            a1l2.d = aVar;
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), null, new kr3(function0, a1l2, filePath, null), 2, null);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.source.SongLibraryDialog.b
    public final void onChange() {
        kg8.l("CloudSongLibFragment", 3, "onPageChange", null);
        a1l a1l = this.o;
        if (a1l != null) {
            a1l.g();
        }
        this.o = null;
        SongLibraryAdapter songLibraryAdapter = this.p;
        if (songLibraryAdapter != null) {
            songLibraryAdapter.b.b.clear();
            songLibraryAdapter.notifyItemChanged(songLibraryAdapter.h);
            songLibraryAdapter.h = -1;
        }
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        RecyclerView recyclerView;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        VideoeditorFragmentChildMusicListBinding videoeditorFragmentChildMusicListBinding = this.r;
        if (videoeditorFragmentChildMusicListBinding != null && (recyclerView = videoeditorFragmentChildMusicListBinding.b) != null && (activity = getActivity()) != null) {
            recyclerView.post(new du3(this, activity, recyclerView));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R$layout.videoeditor_fragment_child_music_list, viewGroup, false);
        if (inflate != null) {
            RecyclerView recyclerView = (RecyclerView) inflate;
            this.r = new VideoeditorFragmentChildMusicListBinding(recyclerView, recyclerView);
            return recyclerView;
        }
        throw new NullPointerException("rootView");
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.BaseMusicFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EditorSongVM T1 = T1();
        T1.f15707a.setValue(new com.oplus.gallery.videoeditorpage.video.business.base.a(BaseResourceViewModel.ApplyResourceState.IDLE, null));
        T1.y();
        ((ArrayMap) T1.e.getValue()).clear();
        ((ArrayMap) T1.f.getValue()).clear();
        a1l a1l = this.o;
        if (a1l != null) {
            a1l.g();
        }
        this.o = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        a1l a1l = this.o;
        if (a1l != null) {
            a1l.c();
        }
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("category", -1003);
        } else {
            i = -1003;
        }
        this.q = i;
        view.post(new mv3(this, 6));
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new fr3(this, null), 3, null);
        T1().f15707a.observe(getViewLifecycleOwner(), new f(new gr3(this)));
        T1().B(-1003);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView.b
    public final float r1() {
        float f2;
        a1l a1l = this.o;
        if (a1l != null) {
            f2 = a1l.a();
        } else {
            f2 = 0.0f;
        }
        kg8.b("CloudSongLibFragment", 3, "[getPlayPercent], progress= " + f2);
        return f2;
    }
}
