package com.oplus.gallery.videoeditorpage.video.business.music.source.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.meicam.sdk.NvsWaveformDataGenerator;
import com.oplus.aiunit.vision.bbb;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.cl5;
import com.oplus.aiunit.vision.ef7;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l6j;
import com.oplus.aiunit.vision.qui;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.WaveformDataCacheManager;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorMusicListItemBinding;
import com.oplus.gallery.videoeditorpage.resource.room.entity.BaseMusicItem;
import com.oplus.gallery.videoeditorpage.resource.room.entity.SongEntity;
import com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.viewholder.MusicItemViewHolder;
import com.oplus.gallery.videoeditorpage.widget.RoundProgressView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SongLibraryAdapter.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005:\u0001\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/music/source/adapter/SongLibraryAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/videoeditorpage/video/business/music/source/adapter/viewholder/MusicItemViewHolder;", "Lcom/oplus/aiunit/vision/bbb;", "Lcom/oplus/gallery/videoeditorpage/resource/room/entity/BaseMusicItem;", "Landroidx/lifecycle/DefaultLifecycleObserver;", com.baidu.mapauto.auth.net.a.b, "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSongLibraryAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SongLibraryAdapter.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/source/adapter/SongLibraryAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,241:1\n350#2,7:242\n*S KotlinDebug\n*F\n+ 1 SongLibraryAdapter.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/source/adapter/SongLibraryAdapter\n*L\n141#1:242,7\n*E\n"})
/* loaded from: classes11.dex */
public class SongLibraryAdapter extends RecyclerView.Adapter<MusicItemViewHolder> implements bbb<BaseMusicItem>, DefaultLifecycleObserver {

    /* renamed from: a  reason: collision with root package name */
    public final RecyclerView f15755a;
    public final ef7 b;
    public a<BaseMusicItem> e;
    public AudioWaveView.b f;
    public final Lazy c = LazyKt.lazy(new b(this));
    public final ArrayList d = new ArrayList();
    public int g = -1;
    public int h = -1;

    /* compiled from: SongLibraryAdapter.kt */
    /* loaded from: classes11.dex */
    public interface a<T> {
        void a(View view, int i, BaseMusicItem baseMusicItem);

        void b(int i, BaseMusicItem baseMusicItem);

        void c(int i, BaseMusicItem baseMusicItem);
    }

    /* compiled from: SongLibraryAdapter.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<LayoutInflater> {
        final /* synthetic */ SongLibraryAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SongLibraryAdapter songLibraryAdapter) {
            super(0);
            this.this$0 = songLibraryAdapter;
        }

        @Override // kotlin.jvm.functions.Function0
        public final LayoutInflater invoke() {
            return LayoutInflater.from(this.this$0.f15755a.getContext()).cloneInContext(this.this$0.f15755a.getContext());
        }
    }

    public SongLibraryAdapter(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.f15755a = recyclerView;
        this.b = new ef7(recyclerView);
    }

    public final void A(String str, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        kg8.b("SongLibraryAdapter", 3, "[updateListData]");
        ArrayList arrayList = this.d;
        arrayList.clear();
        arrayList.addAll(list);
        B(str);
        notifyDataSetChanged();
    }

    public final void B(String str) {
        boolean z;
        String str2;
        int i = 0;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.l("SongLibraryAdapter", 3, "[updateSelectionIndex], filePath isNullOrEmpty", null);
            return;
        }
        int i2 = this.h;
        Iterator it = this.d.iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            BaseMusicItem baseMusicItem = (BaseMusicItem) it.next();
            if (baseMusicItem != null) {
                str2 = baseMusicItem.getFilePath();
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, str)) {
                break;
            }
            i++;
        }
        this.h = i;
        ef7 ef7 = this.b;
        ef7.b.clear();
        int i3 = this.h;
        if (i3 != -1) {
            ArrayList<Integer> arrayList = ef7.b;
            if (!arrayList.contains(Integer.valueOf(i3))) {
                arrayList.add(Integer.valueOf(i3));
            }
            ef7.d = this.h;
        }
        ij8.b(be8.a("[updateSelectionIndex], lastPosition= ", i2, ", "), this.h, "SongLibraryAdapter", 3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(MusicItemViewHolder musicItemViewHolder, int i) {
        String str;
        String str2;
        int i2;
        String filePath;
        MusicItemViewHolder musicItemViewHolder2 = musicItemViewHolder;
        Intrinsics.checkNotNullParameter(musicItemViewHolder2, "holder");
        BaseMusicItem baseMusicItem = (BaseMusicItem) this.d.get(i);
        musicItemViewHolder2.f = this;
        musicItemViewHolder2.k = this.f;
        int i3 = this.h;
        musicItemViewHolder2.j = baseMusicItem;
        musicItemViewHolder2.g = i;
        musicItemViewHolder2.h = i3;
        VideoeditorMusicListItemBinding videoeditorMusicListItemBinding = musicItemViewHolder2.d;
        int i4 = musicItemViewHolder2.b;
        if (-1002 != i4) {
            videoeditorMusicListItemBinding.g.setVisibility(8);
        } else {
            videoeditorMusicListItemBinding.j.setScaleType(ImageView.ScaleType.CENTER_CROP);
            videoeditorMusicListItemBinding.g.setVisibility(0);
        }
        TextView textView = videoeditorMusicListItemBinding.h;
        Context context = musicItemViewHolder2.f15756a;
        textView.setTextSize(0, (float) context.getResources().getDimensionPixelSize(musicItemViewHolder2.c));
        videoeditorMusicListItemBinding.f.setVisibility(0);
        boolean z = true;
        if (baseMusicItem.getBuiltin() == 1) {
            str = "file:///android_asset/" + baseMusicItem.getIconUrl();
        } else {
            str = baseMusicItem.getIconUrl();
        }
        qui<Drawable> k = com.bumptech.glide.a.b(context).b(context).k(str);
        int i5 = MusicItemViewHolder.m;
        ((qui) k.f(i5).g()).n(i5).w(new l6j(musicItemViewHolder2.l), true).e(cl5.c).D(videoeditorMusicListItemBinding.j);
        boolean equals = TextUtils.equals("zh_cn", "zh_cn");
        TextView textView2 = videoeditorMusicListItemBinding.h;
        if (equals) {
            textView2.setText(baseMusicItem.getZhName());
        } else if (TextUtils.equals("zh_cn", "zh_tw")) {
            textView2.setText(baseMusicItem.getChName());
        } else {
            textView2.setText(baseMusicItem.getEnName());
        }
        long timeSecondLength = (long) baseMusicItem.getTimeSecondLength();
        musicItemViewHolder2.i = timeSecondLength;
        uam.k kVar = uam.f10726a;
        int i6 = (int) (timeSecondLength / 3600);
        int i7 = (int) ((timeSecondLength % 3600) / 60);
        int i8 = (int) (timeSecondLength % 60);
        if (i6 > 0) {
            str2 = String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8));
        } else {
            str2 = String.format(Locale.getDefault(), "%02d:%02d", Integer.valueOf(i7), Integer.valueOf(i8));
        }
        videoeditorMusicListItemBinding.e.setText(str2);
        boolean isDownloaded = baseMusicItem.isDownloaded();
        if (-1003 == i4) {
            i2 = ((SongEntity) baseMusicItem).getProgress();
        } else {
            i2 = 0;
        }
        View view = videoeditorMusicListItemBinding.n;
        ImageView imageView = videoeditorMusicListItemBinding.c;
        RoundProgressView roundProgressView = videoeditorMusicListItemBinding.d;
        if (isDownloaded) {
            imageView.setVisibility(8);
            view.setVisibility(8);
            roundProgressView.setVisibility(8);
        } else {
            view.setVisibility(0);
            roundProgressView.setVisibility(8);
            imageView.setVisibility(0);
            if (i2 > 0 && i2 < 100) {
                imageView.setVisibility(8);
                roundProgressView.setProgress(i2);
                roundProgressView.setVisibility(0);
            } else if (i2 == 100) {
                imageView.setVisibility(8);
                view.setVisibility(8);
            }
        }
        int i9 = musicItemViewHolder2.h;
        AudioWaveView audioWaveView = videoeditorMusicListItemBinding.o;
        if (i == i9) {
            musicItemViewHolder2.I(true);
            musicItemViewHolder2.H(true);
            if (musicItemViewHolder2.i <= 0) {
                musicItemViewHolder2.i = (long) baseMusicItem.getTimeSecondLength();
            }
            audioWaveView.setDuration(musicItemViewHolder2.i);
            audioWaveView.setOnWaveScrollListener(musicItemViewHolder2.e);
            audioWaveView.c(musicItemViewHolder2.k.r1());
            String filePath2 = baseMusicItem.getFilePath();
            if (filePath2 == null || audioWaveView.c == null || !filePath2.equals(audioWaveView.j)) {
                z = false;
            }
            if (!z && (filePath = baseMusicItem.getFilePath()) != null) {
                if (!filePath.equals(audioWaveView.j) || audioWaveView.c == null) {
                    if (audioWaveView.u) {
                        audioWaveView.c(0.0f);
                    }
                    audioWaveView.c = null;
                    long j = audioWaveView.g;
                    if (j != 0) {
                        NvsWaveformDataGenerator nvsWaveformDataGenerator = audioWaveView.i;
                        if (nvsWaveformDataGenerator != null) {
                            nvsWaveformDataGenerator.cancelTask(j);
                        }
                        audioWaveView.g = 0;
                    }
                    audioWaveView.j = filePath;
                    if (audioWaveView.i == null) {
                        audioWaveView.i = new NvsWaveformDataGenerator();
                    }
                    kg8.b("AudioWaveView", 3, "updateAudioPath path:".concat(filePath));
                    audioWaveView.i.setWaveformDataCallback(new AudioWaveView.d(new WeakReference(audioWaveView)));
                    WaveformDataCacheManager.a b2 = WaveformDataCacheManager.b(filePath);
                    if (b2 != null) {
                        audioWaveView.c = b2.b;
                        long j2 = b2.d;
                        audioWaveView.h = j2;
                        audioWaveView.e = j2;
                        audioWaveView.f = b2.c;
                    } else {
                        audioWaveView.A = BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2(filePath) { // from class: com.oplus.aiunit.vision.md1
                            public final /* synthetic */ String b;

                            {
                                this.b = r2;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                CoroutineScope coroutineScope = (CoroutineScope) obj;
                                Continuation continuation = (Continuation) obj2;
                                AudioWaveView audioWaveView2 = AudioWaveView.this;
                                NvsWaveformDataGenerator nvsWaveformDataGenerator2 = audioWaveView2.i;
                                String str3 = this.b;
                                BuildersKt.launch(y41.f12395a, Dispatchers.getMain(), CoroutineStart.DEFAULT, 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x001b: INVOKE  
                                      (wrap: com.oplus.aiunit.vision.y41 : 0x000e: SGET  (r7v3 com.oplus.aiunit.vision.y41 A[REMOVE]) =  com.oplus.aiunit.vision.y41.a com.oplus.aiunit.vision.y41)
                                      (wrap: kotlinx.coroutines.MainCoroutineDispatcher : 0x0010: INVOKE  (r2v0 kotlinx.coroutines.MainCoroutineDispatcher A[REMOVE]) =  type: STATIC call: kotlinx.coroutines.Dispatchers.getMain():kotlinx.coroutines.MainCoroutineDispatcher)
                                      (wrap: kotlinx.coroutines.CoroutineStart : 0x0014: SGET  (r3v0 kotlinx.coroutines.CoroutineStart A[REMOVE]) =  kotlinx.coroutines.CoroutineStart.DEFAULT kotlinx.coroutines.CoroutineStart)
                                      (wrap: com.oplus.aiunit.vision.nd1 : 0x0018: CONSTRUCTOR  (r4v0 com.oplus.aiunit.vision.nd1 A[REMOVE]) = 
                                      (r6v2 'audioWaveView2' com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView)
                                      (r5v1 'str3' java.lang.String)
                                      (wrap: long : 0x000a: INVOKE  (r0v0 long A[REMOVE]) = (r7v2 'nvsWaveformDataGenerator2' com.meicam.sdk.NvsWaveformDataGenerator), (r5v1 'str3' java.lang.String) type: VIRTUAL call: com.meicam.sdk.NvsWaveformDataGenerator.getAudioFileSampleCount(java.lang.String):long)
                                     call: com.oplus.aiunit.vision.nd1.<init>(com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView, java.lang.String, long):void type: CONSTRUCTOR)
                                     type: STATIC call: kotlinx.coroutines.BuildersKt.launch(kotlinx.coroutines.CoroutineScope, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart, kotlin.jvm.functions.Function2):kotlinx.coroutines.Job in method: com.oplus.aiunit.vision.md1.invoke(java.lang.Object, java.lang.Object):java.lang.Object, file: classes11.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.nd1, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                                    	... 15 more
                                    */
                                /*
                                    this = this;
                                    kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
                                    kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                                    com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView r6 = com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.AudioWaveView.this
                                    com.meicam.sdk.NvsWaveformDataGenerator r7 = r6.i
                                    java.lang.String r5 = r5.b
                                    long r0 = r7.getAudioFileSampleCount(r5)
                                    com.oplus.aiunit.vision.y41 r7 = com.oplus.aiunit.vision.y41.f12395a
                                    kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
                                    kotlinx.coroutines.CoroutineStart r3 = kotlinx.coroutines.CoroutineStart.DEFAULT
                                    com.oplus.aiunit.vision.nd1 r4 = new com.oplus.aiunit.vision.nd1
                                    r4.<init>(r6, r5, r0)
                                    kotlinx.coroutines.BuildersKt.launch(r7, r2, r3, r4)
                                    r5 = 0
                                    return r5
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.md1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                            }
                        });
                    }
                } else {
                    kg8.b("AudioWaveView", 3, "updateAudioPath path not changed");
                }
            }
            AVController.PlaybackState playState = baseMusicItem.getPlayState();
            audioWaveView.setCurrentState(playState);
            if (playState == AVController.PlaybackState.STARTED) {
                videoeditorMusicListItemBinding.i.setImageResource(R$drawable.icon_music_pause);
                audioWaveView.d();
            } else {
                videoeditorMusicListItemBinding.i.setImageResource(R$drawable.videoeditor_icon_music_play);
                if (playState == AVController.PlaybackState.COMPLETED) {
                    audioWaveView.c(0.0f);
                }
            }
        } else {
            audioWaveView.setCurrentState(AVController.PlaybackState.IDLE);
            musicItemViewHolder2.I(false);
            musicItemViewHolder2.H(false);
            audioWaveView.c(0.0f);
            audioWaveView.b();
        }
        ef7 ef7 = ef7.this;
        boolean contains = ef7.b.contains(Integer.valueOf(i));
        RelativeLayout relativeLayout = videoeditorMusicListItemBinding.b;
        if (contains) {
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "<get-expandView>(...)");
            ef7.b(ef7, musicItemViewHolder2, relativeLayout, false);
            return;
        }
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "<get-expandView>(...)");
        ef7.a(ef7, musicItemViewHolder2, relativeLayout, false);
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final MusicItemViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        return new MusicItemViewHolder(((LayoutInflater) this.c.getValue()).inflate(R$layout.videoeditor_music_list_item, viewGroup, false), this.g);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(MusicItemViewHolder musicItemViewHolder) {
        MusicItemViewHolder musicItemViewHolder2 = musicItemViewHolder;
        Intrinsics.checkNotNullParameter(musicItemViewHolder2, "holder");
        super.onViewRecycled(musicItemViewHolder2);
        VideoeditorMusicListItemBinding videoeditorMusicListItemBinding = musicItemViewHolder2.d;
        videoeditorMusicListItemBinding.o.setOnRenderWaveListener(null);
        AudioWaveView audioWaveView = videoeditorMusicListItemBinding.o;
        audioWaveView.setOnWaveScrollListener(null);
        if (audioWaveView.s != null) {
            audioWaveView.b();
            audioWaveView.s.removeAllUpdateListeners();
            audioWaveView.s = null;
        }
        musicItemViewHolder2.f = null;
        musicItemViewHolder2.j = null;
    }

    @Override // com.oplus.aiunit.vision.bbb
    public final void x(View view, int i, BaseMusicItem baseMusicItem, int i2) {
        a<BaseMusicItem> aVar;
        Intrinsics.checkNotNullParameter(baseMusicItem, MapController.ITEM_LAYER_TAG);
        kg8.b("SongLibraryAdapter", 3, "onItemClick, position" + i + ",child:" + i2);
        if (i2 == 0 || i2 == 1) {
            a<BaseMusicItem> aVar2 = this.e;
            if (aVar2 != null) {
                aVar2.b(i, baseMusicItem);
            }
        } else if (i2 == 2) {
            a<BaseMusicItem> aVar3 = this.e;
            if (aVar3 != null) {
                aVar3.c(i, baseMusicItem);
            }
        } else if (i2 == 4 && (aVar = this.e) != null) {
            aVar.a(view, i, baseMusicItem);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x003c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z(int r12) {
        /*
        // Method dump skipped, instructions count: 267
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter.z(int):void");
    }
}
