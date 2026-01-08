package com.oplus.gallery.videoeditorpage.video.business.music.source.local;

import android.content.Context;
import android.content.DialogInterface;
import android.database.SQLException;
import android.os.Bundle;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.viewbinding.ViewBindings;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.oplus.aiunit.vision.a1l;
import com.oplus.aiunit.vision.avb;
import com.oplus.aiunit.vision.bvb;
import com.oplus.aiunit.vision.cvb;
import com.oplus.aiunit.vision.dh6;
import com.oplus.aiunit.vision.di5;
import com.oplus.aiunit.vision.e0m;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.h6i;
import com.oplus.aiunit.vision.k53;
import com.oplus.aiunit.vision.kaa;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kqc;
import com.oplus.aiunit.vision.laa;
import com.oplus.aiunit.vision.mq;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.xb1;
import com.oplus.aiunit.vision.yub;
import com.oplus.aiunit.vision.zb2;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView;
import com.oplus.gallery.videoeditorpage.common.ui.SuitableSizeG2TextView;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorFragmentMusicListBinding;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorMusicLibraryUnavailableBinding;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.resource.data.File;
import com.oplus.gallery.videoeditorpage.resource.room.entity.BaseMusicItem;
import com.oplus.gallery.videoeditorpage.resource.room.entity.VideoAudioItem;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.music.BaseMusicFragment;
import com.oplus.gallery.videoeditorpage.video.business.music.source.SongLibraryDialog;
import com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter;
import com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.util.SpaceItemDecoration;
import com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment;
import com.oplus.gallery.videoeditorpage.video.business.music.viewmodel.EditorSongVM;
import com.support.appcompat.R$color;
import com.support.dialog.R$id;
import com.support.dialog.R$style;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: LocalAudioFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/music/source/local/LocalAudioFragment;", "Lcom/oplus/gallery/videoeditorpage/video/business/music/BaseMusicFragment;", "Landroid/view/View$OnClickListener;", "Landroid/widget/AdapterView$OnItemClickListener;", "Lcom/oplus/gallery/videoeditorpage/video/business/music/source/SongLibraryDialog$b;", "Lcom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/waveform/ui/AudioWaveView$b;", "Lcom/oplus/aiunit/vision/kaa;", "<init>", "()V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nLocalAudioFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalAudioFragment.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/source/local/LocalAudioFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 4 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,838:1\n56#2,3:839\n65#3,16:842\n93#3,3:858\n46#4,3:861\n46#4,3:864\n46#4,3:877\n766#5:867\n857#5,2:868\n1549#5:870\n1620#5,3:871\n1747#5,3:874\n1#6:880\n*S KotlinDebug\n*F\n+ 1 LocalAudioFragment.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/source/local/LocalAudioFragment\n*L\n112#1:839,3\n544#1:842,16\n544#1:858,3\n583#1:861,3\n585#1:864,3\n632#1:877,3\n586#1:867\n586#1:868,2\n587#1:870\n587#1:871,3\n591#1:874,3\n*E\n"})
/* loaded from: classes11.dex */
public class LocalAudioFragment extends BaseMusicFragment implements View.OnClickListener, AdapterView.OnItemClickListener, SongLibraryDialog.b, AudioWaveView.b, kaa {
    public static final /* synthetic */ int z = 0;
    public di5 o;
    public BaseMusicItem p;
    public a1l q;
    public SongLibraryAdapter s;
    public AlertDialog t;
    public AlertDialog u;
    public COUIPopupListWindow v;
    public int w;
    public VideoeditorFragmentMusicListBinding x;
    public VideoeditorMusicLibraryUnavailableBinding y;
    public final Lazy k = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(EditorSongVM.class), new Function0<ViewModelStore>(new Function0<Fragment>(this) { // from class: com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment$special$$inlined$viewModels$default$1
        final /* synthetic */ Fragment $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }) { // from class: com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment$special$$inlined$viewModels$default$2
        final /* synthetic */ Function0 $ownerProducer;

        {
            this.$ownerProducer = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = ((ViewModelStoreOwner) this.$ownerProducer.invoke()).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }, null);
    public final Lazy l = LazyKt.lazy(b.INSTANCE);
    public final Lazy m = LazyKt.lazy(a.INSTANCE);
    public final Lazy n = LazyKt.lazy(new c(this));
    public int r = -1;

    /* compiled from: LocalAudioFragment.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<xb1> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final xb1 invoke() {
            return new xb1();
        }
    }

    /* compiled from: LocalAudioFragment.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<laa> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final laa invoke() {
            dh6.b().getClass();
            return new kqc();
        }
    }

    /* compiled from: LocalAudioFragment.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<a> {
        final /* synthetic */ LocalAudioFragment this$0;

        /* compiled from: LocalAudioFragment.kt */
        /* loaded from: classes11.dex */
        public static final class a implements AVController.c {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ LocalAudioFragment f15763a;

            public a(LocalAudioFragment localAudioFragment) {
                this.f15763a = localAudioFragment;
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
            public final void a(AVController aVController, int i, int i2, String str) {
                Intrinsics.checkNotNullParameter(aVController, "avController");
                Intrinsics.checkNotNullParameter(str, "details");
                LocalAudioFragment.S1(this.f15763a, AVController.PlaybackState.ERROR);
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
            public final void b(AVController aVController, AVController.PlaybackState playbackState) {
                Intrinsics.checkNotNullParameter(aVController, "avController");
                Intrinsics.checkNotNullParameter(playbackState, "state");
                LocalAudioFragment.S1(this.f15763a, playbackState);
            }

            @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
            public final void c(AVController aVController, int i, int i2, String str) {
                Intrinsics.checkNotNullParameter(aVController, "avController");
                Intrinsics.checkNotNullParameter(str, "details");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(LocalAudioFragment localAudioFragment) {
            super(0);
            this.this$0 = localAudioFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: LocalAudioFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment$onTimeout$1", f = "LocalAudioFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ LocalAudioFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(LocalAudioFragment localAudioFragment, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = localAudioFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                di5 di5 = this.this$0.o;
                if (di5 != null) {
                    di5.b();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void S1(LocalAudioFragment localAudioFragment, AVController.PlaybackState playbackState) {
        BaseMusicItem baseMusicItem;
        RecyclerView recyclerView;
        localAudioFragment.getClass();
        kg8.b("LocalAudioFragment", 3, "[updatePlayState] playState=" + playbackState);
        SongLibraryAdapter songLibraryAdapter = localAudioFragment.s;
        if (songLibraryAdapter != null && (baseMusicItem = (BaseMusicItem) CollectionsKt.getOrNull(songLibraryAdapter.d, songLibraryAdapter.h)) != null) {
            baseMusicItem.setPlayState(playbackState);
            VideoeditorFragmentMusicListBinding videoeditorFragmentMusicListBinding = localAudioFragment.x;
            if (videoeditorFragmentMusicListBinding != null && (recyclerView = videoeditorFragmentMusicListBinding.b) != null) {
                recyclerView.post(new zb2(2, recyclerView, songLibraryAdapter));
            }
        }
    }

    public static void X1(LocalAudioFragment localAudioFragment, AlertDialog alertDialog) {
        int i = R$color.coui_textview_title_text_color;
        localAudioFragment.getClass();
        View findViewById = alertDialog.findViewById(R$id.rootView);
        if (findViewById != null) {
            findViewById.setBackgroundColor(ContextCompat.getColor(localAudioFragment.j, i));
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView.b
    public final void C1(float f, long j) {
        a1l a1l = this.q;
        if (a1l != null) {
            kg8.b("LocalAudioFragment", 3, "[onSeekEnd], percent= " + f + ", " + j);
            a1l.e((long) (((float) j) * f * ((float) 1000)));
        }
    }

    @Override // com.oplus.aiunit.vision.kaa
    public final void K1(int i, String str) {
        boolean z2;
        kg8.b("LocalAudioFragment", 3, "[onComplete]:" + str + ", " + i);
        if (i != 2) {
            if (str == null || str.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new cvb(this, str, i, null), 2, null);
            }
        }
    }

    public final void T1() {
        RecyclerView recyclerView;
        int i = R$drawable.videoeditor_ic_music_empty_svg;
        Integer valueOf = Integer.valueOf(R$string.videoeditor_video_music_no_music);
        VideoeditorFragmentMusicListBinding videoeditorFragmentMusicListBinding = this.x;
        if (videoeditorFragmentMusicListBinding != null) {
            recyclerView = videoeditorFragmentMusicListBinding.b;
        } else {
            recyclerView = null;
        }
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        VideoeditorMusicLibraryUnavailableBinding videoeditorMusicLibraryUnavailableBinding = this.y;
        if (videoeditorMusicLibraryUnavailableBinding != null) {
            videoeditorMusicLibraryUnavailableBinding.d.setVisibility(0);
            videoeditorMusicLibraryUnavailableBinding.b.setImageResource(i);
            SuitableSizeG2TextView suitableSizeG2TextView = videoeditorMusicLibraryUnavailableBinding.c;
            if (valueOf != null) {
                suitableSizeG2TextView.setText(valueOf.intValue());
                suitableSizeG2TextView.setVisibility(0);
                return;
            }
            suitableSizeG2TextView.setVisibility(8);
        }
    }

    public final void U1(@StringRes int i, boolean z2) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AlertDialog alertDialog = this.t;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            this.t = null;
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(activity, e0m.c(), R$style.COUIAlertDialog_BottomWarning);
            cOUIAlertDialogBuilder.mo84setTitle(i);
            cOUIAlertDialogBuilder.setPositiveButton(R$string.videoeditor_delete, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(z2) { // from class: com.oplus.aiunit.vision.wub
                public final /* synthetic */ boolean b;

                {
                    this.b = r2;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    BaseMusicItem baseMusicItem;
                    boolean z3;
                    u3a audioTrack;
                    ArrayList<t3a> arrayList;
                    ArrayList arrayList2;
                    boolean z4;
                    ArrayList arrayList3;
                    int i3 = LocalAudioFragment.z;
                    LocalAudioFragment localAudioFragment = LocalAudioFragment.this;
                    Intrinsics.checkNotNullParameter(localAudioFragment, "this$0");
                    Intrinsics.checkNotNullParameter(dialogInterface, "<anonymous parameter 0>");
                    String str = null;
                    kg8.l("LocalAudioFragment", 3, "createMultiMessageDialog, delete", null);
                    SongLibraryAdapter songLibraryAdapter = localAudioFragment.s;
                    if (songLibraryAdapter == null || (arrayList3 = songLibraryAdapter.d) == null) {
                        baseMusicItem = null;
                    } else {
                        baseMusicItem = (BaseMusicItem) CollectionsKt.getOrNull(arrayList3, localAudioFragment.w);
                    }
                    if (baseMusicItem != null) {
                        String filePath = baseMusicItem.getFilePath();
                        if (localAudioFragment.f != null && !TextUtils.isEmpty(filePath)) {
                            MeicamTimeline t = localAudioFragment.f.t();
                            if (t == null || t.getAudioTrackCount() <= 0 || t.getAudioTrack(0) == null || t.getAudioTrack(0).s() == null) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            if (z4) {
                                loop0: for (u3a u3a : t.getAudioTrackList()) {
                                    if (!(u3a == null || u3a.s() == null)) {
                                        for (t3a t3a : u3a.s()) {
                                            if (t3a != null && t3a.getFilePath().equals(filePath)) {
                                                z3 = true;
                                                break loop0;
                                            }
                                        }
                                        continue;
                                    }
                                }
                            }
                        }
                        z3 = false;
                        if (z3 && !this.b) {
                            localAudioFragment.U1(R$string.videoeditor_isusing_audio, true);
                        } else if (baseMusicItem instanceof VideoAudioItem) {
                            ybn ybn = (ybn) localAudioFragment.V1().h.getValue();
                            VideoAudioItem videoAudioItem = (VideoAudioItem) baseMusicItem;
                            String filePath2 = videoAudioItem.getFilePath();
                            ybn.getClass();
                            try {
                                ybn.f12488a.k(filePath2);
                            } catch (SQLException e) {
                                kg8.l("VideoAudioStorage", 3, "getEntityByDateTaken e: " + e, null);
                            }
                            s6o.d(new File(videoAudioItem.getFilePath()));
                            s6o.d(new File(videoAudioItem.getIconUrl()));
                            SongLibraryAdapter songLibraryAdapter2 = localAudioFragment.s;
                            if (songLibraryAdapter2 != null) {
                                ArrayList arrayList4 = songLibraryAdapter2.d;
                                BaseMusicItem baseMusicItem2 = (BaseMusicItem) CollectionsKt.getOrNull(arrayList4, localAudioFragment.w);
                                if (baseMusicItem2 != null) {
                                    int i4 = songLibraryAdapter2.h;
                                    String filePath3 = baseMusicItem2.getFilePath();
                                    MeicamTimeline t2 = localAudioFragment.f.t();
                                    if (t2 == null) {
                                        kg8.K("LocalAudioFragment", "getOrLog: [removeAudioClipByPath],currentTimeline is null is null.", null);
                                        t2 = null;
                                    }
                                    if (!(t2 == null || (audioTrack = t2.getAudioTrack(0)) == null)) {
                                        List<t3a> s = audioTrack.s();
                                        if (s != null) {
                                            Intrinsics.checkNotNull(s);
                                            arrayList = new ArrayList();
                                            for (Object obj : s) {
                                                if (Intrinsics.areEqual(((t3a) obj).getFilePath(), filePath3)) {
                                                    arrayList.add(obj);
                                                }
                                            }
                                        } else {
                                            arrayList = null;
                                        }
                                        if (arrayList != null) {
                                            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                            for (t3a t3a2 : arrayList) {
                                                arrayList2.add(Boolean.valueOf(audioTrack.i7(t3a2.getInPoint(), t3a2.getOutPoint())));
                                            }
                                        } else {
                                            arrayList2 = null;
                                        }
                                        kg8.b("LocalAudioFragment", 3, "[removeAudioClipByPath],results: " + arrayList2);
                                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                                            Iterator it = arrayList2.iterator();
                                            while (it.hasNext() && !((Boolean) it.next()).booleanValue()) {
                                            }
                                        }
                                        localAudioFragment.g.o0(filePath3);
                                    }
                                    BaseMusicItem baseMusicItem3 = (BaseMusicItem) CollectionsKt.getOrNull(arrayList4, i4);
                                    arrayList4.remove(localAudioFragment.w);
                                    if (localAudioFragment.w == i4) {
                                        songLibraryAdapter2.b.b.clear();
                                        songLibraryAdapter2.h = -1;
                                        a1l a1l = localAudioFragment.q;
                                        if (a1l != null) {
                                            a1l.g();
                                        }
                                        localAudioFragment.q = null;
                                    } else {
                                        if (baseMusicItem3 != null) {
                                            str = baseMusicItem3.getFilePath();
                                        }
                                        songLibraryAdapter2.B(str);
                                    }
                                    songLibraryAdapter2.notifyDataSetChanged();
                                }
                                if (arrayList4.isEmpty()) {
                                    localAudioFragment.T1();
                                }
                                ij8.b(new StringBuilder("onItemDelete position:"), localAudioFragment.w, "LocalAudioFragment", 3);
                            }
                        }
                    }
                }
            });
            cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.basebiz.R$string.common_cancel, (DialogInterface.OnClickListener) null);
            AlertDialog show = cOUIAlertDialogBuilder.show();
            this.t = show;
            if (show != null) {
                int color = ContextCompat.getColor(activity, com.oplus.gallery.videoeditorpage.R$color.color_FF6C61);
                Button button = show.getButton(-1);
                if (button != null) {
                    button.setTextColor(color);
                }
                int a2 = e0m.a(activity);
                Button button2 = show.getButton(-2);
                if (button2 != null) {
                    button2.setTextColor(a2);
                }
                X1(this, show);
            }
        }
    }

    public final EditorSongVM V1() {
        return (EditorSongVM) this.k.getValue();
    }

    public final laa W1() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (laa) value;
    }

    @Override // com.oplus.aiunit.vision.kaa
    public final void X0(String str) {
        kg8.b("LocalAudioFragment", 3, "[onTimeout]:" + str);
        VideoEditorTrackerHelper.a("1", "1");
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new d(this, null), 3, null);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.source.SongLibraryDialog.b
    public final void onChange() {
        kg8.l("LocalAudioFragment", 3, "onChange", null);
        SongLibraryAdapter songLibraryAdapter = this.s;
        if (songLibraryAdapter != null) {
            a1l a1l = this.q;
            if (a1l != null) {
                a1l.g();
            }
            this.q = null;
            songLibraryAdapter.b.b.clear();
            songLibraryAdapter.notifyItemChanged(songLibraryAdapter.h);
            songLibraryAdapter.h = -1;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EditorActivity editorActivity;
        String str;
        Intrinsics.checkNotNullParameter(view, "v");
        int id = view.getId();
        if (id == com.oplus.gallery.videoeditorpage.R$id.videoeditor_music_unavailable_layout) {
            V1().B(this.r);
        } else if (id != com.oplus.gallery.videoeditorpage.R$id.pick_up_music_button) {
        } else {
            if (e8k.g()) {
                kg8.l("LocalAudioFragment", 3, "onClick isFastDoubleClick", null);
                return;
            }
            a1l a1l = this.q;
            if (a1l != null) {
                a1l.c();
            }
            FragmentActivity activity = getActivity();
            if (activity instanceof EditorActivity) {
                editorActivity = (EditorActivity) activity;
            } else {
                editorActivity = null;
            }
            if (editorActivity == null) {
                StringBuilder sb = new StringBuilder("[gotoGallerySelection] context is not EditorActivity. context = ");
                if (activity != null) {
                    str = activity.getClass().getName();
                } else {
                    str = null;
                }
                sb.append(str);
                kg8.l("LocalAudioFragment", 3, sb.toString(), null);
                return;
            }
            W1().a(this);
            FragmentManager supportFragmentManager = editorActivity.getSupportFragmentManager();
            Bundle createBundle = new SelectInputData(0, false, false, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, "from_video_editor", null, false, 0, 0, false, false, 133169141, null).createBundle();
            createBundle.putString("request_key", "videoEditorPicker.requestKey");
            PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
            if (panelDialog != null) {
                panelDialog.R1("videoEditorPicker.requestKey", new FragmentResultListener(this) { // from class: com.oplus.aiunit.vision.vub
                    public final /* synthetic */ LocalAudioFragment b;

                    {
                        this.b = r2;
                    }

                    @Override // androidx.fragment.app.FragmentResultListener
                    public final void onFragmentResult(String str2, Bundle bundle) {
                        EditorActivity editorActivity2;
                        di5 di5;
                        String str3;
                        int i = LocalAudioFragment.z;
                        PanelDialog panelDialog2 = PanelDialog.this;
                        Intrinsics.checkNotNullParameter(panelDialog2, "$this_apply");
                        LocalAudioFragment localAudioFragment = this.b;
                        Intrinsics.checkNotNullParameter(localAudioFragment, "this$0");
                        Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 0>");
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        kg8.b("LocalAudioFragment", 3, "[gotoGallerySelection] result = " + bundle);
                        if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) != -1) {
                            kg8.l("LocalAudioFragment", 3, "[gotoGallerySelection] result is not ok: code = " + bundle.getInt(FontsContractCompat.Columns.RESULT_CODE), null);
                            return;
                        }
                        String string = bundle.getString("result_data");
                        if (string == null) {
                            kg8.l("LocalAudioFragment", 3, "[gotoGallerySelection] result path is null", null);
                            return;
                        }
                        qlc i2 = fwb.i(fue.b(string), false, false);
                        if (i2 != null) {
                            Context context = localAudioFragment.getContext();
                            if (context instanceof EditorActivity) {
                                editorActivity2 = (EditorActivity) context;
                            } else {
                                editorActivity2 = null;
                            }
                            if (editorActivity2 == null) {
                                StringBuilder sb2 = new StringBuilder("[createLoadingDialog] context is not EditorActivity. context = ");
                                Context context2 = localAudioFragment.getContext();
                                if (context2 != null) {
                                    str3 = context2.getClass().getName();
                                } else {
                                    str3 = null;
                                }
                                sb2.append(str3);
                                kg8.l("LocalAudioFragment", 3, sb2.toString(), null);
                                di5 = null;
                            } else {
                                h6i.a aVar = new h6i.a(editorActivity2, true);
                                aVar.j(editorActivity2.getString(R$string.videoeditor_music_extract_loading));
                                aVar.e(false);
                                aVar.l(editorActivity2.getString(17039360), new j6i(localAudioFragment, 1));
                                di5 = new di5(editorActivity2, aVar);
                            }
                            localAudioFragment.o = di5;
                            kg8.b("LocalAudioFragment", 3, "[gotoGallerySelection] it = " + i2);
                            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(panelDialog2), Dispatchers.getIO(), null, new zub(localAudioFragment, i2, null), 2, null);
                        }
                    }
                });
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R$layout.videoeditor_fragment_music_list, viewGroup, false);
        int i = com.oplus.gallery.videoeditorpage.R$id.music_list;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(inflate, i);
        if (recyclerView != null) {
            i = com.oplus.gallery.videoeditorpage.R$id.pick_up_music_button;
            COUIButton cOUIButton = (COUIButton) ViewBindings.findChildViewById(inflate, i);
            if (cOUIButton != null) {
                this.x = new VideoeditorFragmentMusicListBinding((ConstraintLayout) inflate, recyclerView, cOUIButton);
                Bundle arguments = getArguments();
                if (arguments != null) {
                    this.r = arguments.getInt("category");
                    arguments.getString("categoryKey");
                }
                VideoeditorFragmentMusicListBinding videoeditorFragmentMusicListBinding = this.x;
                if (videoeditorFragmentMusicListBinding != null) {
                    return videoeditorFragmentMusicListBinding.f15638a;
                }
                return null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.BaseMusicFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a1l a1l = this.q;
        if (a1l != null) {
            a1l.g();
        }
        this.q = null;
        COUIPopupListWindow cOUIPopupListWindow = this.v;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.dismiss();
        }
        AlertDialog alertDialog = this.u;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        AlertDialog alertDialog2 = this.t;
        if (alertDialog2 != null) {
            alertDialog2.dismiss();
        }
        W1().release();
        this.v = null;
        this.u = null;
        this.t = null;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        BaseMusicItem baseMusicItem;
        ArrayList arrayList;
        COUIPopupListWindow cOUIPopupListWindow = this.v;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.dismiss();
        }
        if (i == 0) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                SongLibraryAdapter songLibraryAdapter = this.s;
                String str = null;
                if (songLibraryAdapter == null || (arrayList = songLibraryAdapter.d) == null) {
                    baseMusicItem = null;
                } else {
                    baseMusicItem = (BaseMusicItem) CollectionsKt.getOrNull(arrayList, this.w);
                }
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(activity, e0m.c(), R$style.COUIAlertDialog_SingleEdit);
                cOUIAlertDialogBuilder.mo84setTitle(com.oplus.gallery.basebiz.R$string.base_rename);
                cOUIAlertDialogBuilder.setPositiveButton(com.oplus.gallery.basebiz.R$string.common_confirm, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(baseMusicItem) { // from class: com.oplus.aiunit.vision.xub
                    public final /* synthetic */ BaseMusicItem b;

                    {
                        this.b = r2;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        View view2;
                        CharSequence charSequence;
                        boolean z2;
                        int i3 = LocalAudioFragment.z;
                        LocalAudioFragment localAudioFragment = LocalAudioFragment.this;
                        Intrinsics.checkNotNullParameter(localAudioFragment, "this$0");
                        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
                        AlertDialog alertDialog = localAudioFragment.u;
                        CharSequence charSequence2 = null;
                        if (alertDialog != null) {
                            view2 = alertDialog.findViewById(R$id.input_first);
                        } else {
                            view2 = null;
                        }
                        if (view2 instanceof COUIInputView) {
                            Editable text = ((COUIInputView) view2).getEditText().getText();
                            if (text != null) {
                                charSequence = StringsKt.trim(text);
                            } else {
                                charSequence = null;
                            }
                            dialogInterface.dismiss();
                            if (charSequence == null || charSequence.length() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (true ^ z2) {
                                charSequence2 = charSequence;
                            }
                            if (charSequence2 != null) {
                                BaseMusicItem baseMusicItem2 = this.b;
                                if (baseMusicItem2 instanceof VideoAudioItem) {
                                    VideoAudioItem videoAudioItem = (VideoAudioItem) baseMusicItem2;
                                    videoAudioItem.setTitle(charSequence2.toString());
                                    ((ybn) localAudioFragment.V1().h.getValue()).f(videoAudioItem);
                                    localAudioFragment.g.n0(baseMusicItem2);
                                }
                                localAudioFragment.V1().B(localAudioFragment.r);
                            }
                        }
                    }
                });
                cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.basebiz.R$string.common_cancel, (DialogInterface.OnClickListener) null);
                AlertDialog show = cOUIAlertDialogBuilder.show();
                this.u = show;
                if (show != null) {
                    int a2 = e0m.a(activity);
                    Button button = show.getButton(-1);
                    if (button != null) {
                        button.setTextColor(a2);
                    }
                    int a3 = e0m.a(activity);
                    Button button2 = show.getButton(-2);
                    if (button2 != null) {
                        button2.setTextColor(a3);
                    }
                    X1(this, show);
                    if (baseMusicItem != null) {
                        str = baseMusicItem.getChName();
                    }
                    Button button3 = show.getButton(-1);
                    View findViewById = show.findViewById(R$id.input_first);
                    if (findViewById instanceof COUIInputView) {
                        COUIInputView cOUIInputView = (COUIInputView) findViewById;
                        cOUIInputView.getEditText().setInputType(1);
                        cOUIInputView.getEditText().setText(str);
                        cOUIInputView.getEditText().setFocusable(true);
                        cOUIInputView.getEditText().requestFocus();
                        cOUIInputView.setEnablePassword(false);
                        cOUIInputView.setEnableInputCount(true);
                        cOUIInputView.getEditText().selectAll();
                        COUIEditText editText = cOUIInputView.getEditText();
                        Context context = show.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        editText.setHighlightColor(e0m.b(context));
                        cOUIInputView.setMaxCount(20);
                        COUIEditText editText2 = cOUIInputView.getEditText();
                        Intrinsics.checkNotNullExpressionValue(editText2, "getEditText(...)");
                        editText2.addTextChangedListener(new yub(button3));
                    }
                    Window window = show.getWindow();
                    if (window != null) {
                        window.setSoftInputMode(5);
                    }
                }
            }
        } else if (i == 1) {
            U1(R$string.videoeditor_music_delete_tip, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        a1l a1l = this.q;
        if (a1l != null) {
            a1l.c();
        }
    }

    @Override // com.oplus.aiunit.vision.kaa
    public final void onProgress(int i) {
        mq.b("[onProgress]:", i, "LocalAudioFragment", 3);
        di5 di5 = this.o;
        if (di5 != null) {
            Message obtain = Message.obtain();
            obtain.what = 2;
            obtain.arg1 = i;
            di5.sendMessage(obtain);
        }
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        SimpleItemAnimator simpleItemAnimator;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View findViewById = view.findViewById(com.oplus.gallery.videoeditorpage.R$id.videoeditor_music_unavailable_layout);
        int i = com.oplus.gallery.videoeditorpage.R$id.music_unavailable_img;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(findViewById, i);
        if (imageView != null) {
            i = com.oplus.gallery.videoeditorpage.R$id.music_unavailable_sub_text;
            SuitableSizeG2TextView suitableSizeG2TextView = (SuitableSizeG2TextView) ViewBindings.findChildViewById(findViewById, i);
            if (suitableSizeG2TextView != null) {
                LinearLayout linearLayout = (LinearLayout) findViewById;
                this.y = new VideoeditorMusicLibraryUnavailableBinding(linearLayout, imageView, suitableSizeG2TextView, linearLayout);
                if (linearLayout != null) {
                    linearLayout.setOnClickListener(this);
                }
                VideoeditorFragmentMusicListBinding videoeditorFragmentMusicListBinding = this.x;
                if (videoeditorFragmentMusicListBinding != null) {
                    if (this.r == -1002) {
                        COUIButton cOUIButton = videoeditorFragmentMusicListBinding.c;
                        cOUIButton.setOnClickListener(this);
                        cOUIButton.setVisibility(0);
                    }
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), 1, false);
                    RecyclerView recyclerView = videoeditorFragmentMusicListBinding.b;
                    recyclerView.setLayoutManager(linearLayoutManager);
                    recyclerView.setHasFixedSize(true);
                    recyclerView.setItemAnimator(null);
                    recyclerView.addItemDecoration(new SpaceItemDecoration(recyclerView.getResources().getDimensionPixelSize(R$dimen.videoeditor_music_list_item_space)));
                    RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
                    if (itemAnimator instanceof SimpleItemAnimator) {
                        simpleItemAnimator = (SimpleItemAnimator) itemAnimator;
                    } else {
                        simpleItemAnimator = null;
                    }
                    if (simpleItemAnimator != null) {
                        simpleItemAnimator.setSupportsChangeAnimations(false);
                    }
                    Intrinsics.checkNotNullExpressionValue(recyclerView, "musicList");
                    SongLibraryAdapter songLibraryAdapter = new SongLibraryAdapter(recyclerView);
                    getViewLifecycleOwner().getLifecycle().addObserver(songLibraryAdapter);
                    songLibraryAdapter.g = this.r;
                    songLibraryAdapter.f = this;
                    songLibraryAdapter.e = new avb(songLibraryAdapter, this);
                    this.s = songLibraryAdapter;
                    recyclerView.setAdapter(songLibraryAdapter);
                }
                V1().B(this.r);
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new bvb(this, null), 3, null);
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(findViewById.getResources().getResourceName(i)));
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView.b
    public final float r1() {
        a1l a1l = this.q;
        if (a1l != null) {
            return a1l.a();
        }
        return 0.0f;
    }
}
