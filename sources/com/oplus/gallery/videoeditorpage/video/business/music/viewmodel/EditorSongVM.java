package com.oplus.gallery.videoeditorpage.video.business.music.viewmodel;

import android.app.Application;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.provider.MediaStore;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import androidx.lifecycle.ViewModelKt;
import com.baidu.platform.comapi.map.MapController;
import com.meicam.sdk.NvsAVFileInfo;
import com.oplus.aiunit.vision.bv1;
import com.oplus.aiunit.vision.dh6;
import com.oplus.aiunit.vision.dr6;
import com.oplus.aiunit.vision.gbn;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nqk;
import com.oplus.aiunit.vision.oae;
import com.oplus.aiunit.vision.oqk;
import com.oplus.aiunit.vision.tr4;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.ybn;
import com.oplus.aiunit.vision.yxh;
import com.oplus.aiunit.vision.zt4;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.videoeditorpage.resource.data.SongByTagResponseBean;
import com.oplus.gallery.videoeditorpage.resource.manager.SongResourceManager;
import com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem;
import com.oplus.gallery.videoeditorpage.resource.room.entity.BaseMusicItem;
import com.oplus.gallery.videoeditorpage.resource.room.entity.SongEntity;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import com.oplus.gallery.videoeditorpage.video.business.base.BaseResourceViewModel;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: EditorSongVM.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/music/viewmodel/EditorSongVM;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/BaseResourceViewModel;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/SongItem;", "Lcom/oplus/gallery/videoeditorpage/resource/data/SongByTagResponseBean$SongListBean;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorSongVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSongVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/viewmodel/EditorSongVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,293:1\n350#2,7:294\n350#2,7:304\n46#3,3:301\n46#3,3:311\n*S KotlinDebug\n*F\n+ 1 EditorSongVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/viewmodel/EditorSongVM\n*L\n230#1:294,7\n246#1:304,7\n230#1:301,3\n246#1:311,3\n*E\n"})
/* loaded from: classes11.dex */
public final class EditorSongVM extends BaseResourceViewModel<SongItem, SongByTagResponseBean.SongListBean> {
    public final MutableStateFlow<List<BaseMusicItem>> d;
    public final StateFlow<List<BaseMusicItem>> g;
    public final SongResourceManager i;
    public final Lazy e = LazyKt.lazy(b.INSTANCE);
    public final Lazy f = LazyKt.lazy(c.INSTANCE);
    public final Lazy h = LazyKt.lazy(f.INSTANCE);
    public final Lazy j = LazyKt.lazy(new e(this));

    /* compiled from: EditorSongVM.kt */
    /* loaded from: classes11.dex */
    public static final class a extends oqk<SongItem> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ oae<SongItem> f15764a;
        public final /* synthetic */ EditorSongVM b;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.oae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(oae<? super SongItem> oae, EditorSongVM editorSongVM) {
            super(oae);
            this.f15764a = oae;
            this.b = editorSongVM;
        }

        @Override // com.oplus.aiunit.vision.oqk, com.oplus.aiunit.vision.oae
        public final void onFinish(Object obj) {
            SongItem songItem = (SongItem) obj;
            Intrinsics.checkNotNullParameter(songItem, MapController.ITEM_LAYER_TAG);
            EditorSongVM editorSongVM = this.b;
            editorSongVM.getClass();
            Intrinsics.checkNotNullParameter(songItem, "songItem");
            List<BaseMusicItem> value = editorSongVM.g.getValue();
            Iterator<BaseMusicItem> it = value.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(songItem.getSongId(), String.valueOf(it.next().getSongId()))) {
                    break;
                } else {
                    i++;
                }
            }
            BaseMusicItem baseMusicItem = value.get(i);
            ((ArrayMap) editorSongVM.e.getValue()).put(Integer.valueOf(baseMusicItem.getSongId()), Integer.valueOf(i));
            Intrinsics.checkNotNull(baseMusicItem, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.resource.room.entity.SongEntity");
            ((SongEntity) baseMusicItem).setProgress(songItem.getProgress());
            baseMusicItem.setDownloadState(songItem.getDownloadState());
            baseMusicItem.setFilePath(songItem.getResourcePath());
            if (baseMusicItem.getTimeSecondLength() <= 0) {
                baseMusicItem.setTimeSecondLength(EditorSongVM.C(baseMusicItem.getFilePath()));
            }
            kg8.b("EditorSongVM", 3, "[updateSongItem], " + songItem.getName() + ", progress = " + songItem.getProgress() + FileHighlighter.PARAMS_DIVIDER + i);
            oae<SongItem> oae = this.f15764a;
            if (oae != null) {
                oae.onFinish(songItem);
            }
        }

        @Override // com.oplus.aiunit.vision.oqk, com.oplus.aiunit.vision.oae
        public final void onProgress(int i, Object obj) {
            SongItem songItem = (SongItem) obj;
            Intrinsics.checkNotNullParameter(songItem, MapController.ITEM_LAYER_TAG);
            EditorSongVM editorSongVM = this.b;
            editorSongVM.getClass();
            Intrinsics.checkNotNullParameter(songItem, "songItem");
            List<BaseMusicItem> value = editorSongVM.g.getValue();
            Iterator<BaseMusicItem> it = value.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (Intrinsics.areEqual(songItem.getSongId(), String.valueOf(it.next().getSongId()))) {
                    break;
                } else {
                    i2++;
                }
            }
            BaseMusicItem baseMusicItem = value.get(i2);
            Intrinsics.checkNotNull(baseMusicItem, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.resource.room.entity.SongEntity");
            SongEntity songEntity = (SongEntity) baseMusicItem;
            ((ArrayMap) editorSongVM.f.getValue()).put(Integer.valueOf(songEntity.getSongId()), Integer.valueOf(i2));
            songEntity.setProgress(songItem.getProgress());
            kg8.b("EditorSongVM", 3, "[updateProgress], " + songItem.getName() + ", progress = " + songItem.getProgress() + FileHighlighter.PARAMS_DIVIDER + i2);
            oae<SongItem> oae = this.f15764a;
            if (oae != null) {
                oae.onProgress(i, songItem);
            }
        }
    }

    /* compiled from: EditorSongVM.kt */
    @SourceDebugExtension({"SMAP\nEditorSongVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSongVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/viewmodel/EditorSongVM$downloadedMap$2\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n*L\n1#1,293:1\n22#2:294\n*S KotlinDebug\n*F\n+ 1 EditorSongVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/viewmodel/EditorSongVM$downloadedMap$2\n*L\n70#1:294\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<ArrayMap<Integer, Integer>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayMap<Integer, Integer> invoke() {
            return new ArrayMap<>();
        }
    }

    /* compiled from: EditorSongVM.kt */
    @SourceDebugExtension({"SMAP\nEditorSongVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSongVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/viewmodel/EditorSongVM$downloadingMap$2\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n*L\n1#1,293:1\n22#2:294\n*S KotlinDebug\n*F\n+ 1 EditorSongVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/viewmodel/EditorSongVM$downloadingMap$2\n*L\n75#1:294\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<ArrayMap<Integer, Integer>> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayMap<Integer, Integer> invoke() {
            return new ArrayMap<>();
        }
    }

    /* compiled from: EditorSongVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.music.viewmodel.EditorSongVM$loadData$1", f = "EditorSongVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $categoryId;
        int label;
        final /* synthetic */ EditorSongVM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, EditorSongVM editorSongVM, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$categoryId = i;
            this.this$0 = editorSongVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.$categoryId, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList arrayList;
            int i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                switch (this.$categoryId) {
                    case -1004:
                        EditorSongVM editorSongVM = this.this$0;
                        editorSongVM.i.loadList(false, (e.a) editorSongVM.j.getValue());
                        break;
                    case -1003:
                        EditorSongVM editorSongVM2 = this.this$0;
                        editorSongVM2.i.loadList(true, (e.a) editorSongVM2.j.getValue());
                        break;
                    case -1002:
                        EditorSongVM editorSongVM3 = this.this$0;
                        MutableStateFlow<List<BaseMusicItem>> mutableStateFlow = editorSongVM3.d;
                        ybn ybn = (ybn) editorSongVM3.h.getValue();
                        ybn.getClass();
                        try {
                            arrayList = ybn.f12488a.getAll();
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                        } catch (SQLException e) {
                            kg8.l("VideoAudioStorage", 3, "getBuiltin e:" + e, null);
                            arrayList = new ArrayList();
                        }
                        mutableStateFlow.setValue(CollectionsKt.toMutableList((Collection) arrayList));
                        break;
                    case -1000:
                        MutableStateFlow<List<BaseMusicItem>> mutableStateFlow2 = this.this$0.d;
                        ArrayList arrayList2 = new ArrayList();
                        String[] strArr = {"_id", "title", GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, "duration", FFmpegMediaMetadataRetriever.METADATA_KEY_ARTIST, "_data", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE};
                        String a2 = vdo.a(new StringBuilder("mime_type IN ("), ArraysKt___ArraysKt.joinToString$default(tr4.f10480a, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, dr6.INSTANCE, 30, (Object) null), ") AND duration > 0");
                        Context context = zt4.f13129a;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        Cursor query = context.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, a2, null, "date_added DESC");
                        try {
                            Cursor cursor = query;
                            if (cursor != null && cursor.getCount() > 0) {
                                int columnIndexOrThrow = cursor.getColumnIndexOrThrow("title");
                                int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME);
                                int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("duration");
                                int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow(FFmpegMediaMetadataRetriever.METADATA_KEY_ARTIST);
                                cursor.getColumnIndexOrThrow("_data");
                                int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE);
                                int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow("_id");
                                while (cursor.moveToNext()) {
                                    SongEntity songEntity = new SongEntity();
                                    songEntity.setSongId(columnIndexOrThrow6);
                                    String string = cursor.getString(columnIndexOrThrow);
                                    String str = "";
                                    if (string == null) {
                                        string = str;
                                    }
                                    songEntity.setZhName(string);
                                    songEntity.setChName(songEntity.getZhName());
                                    songEntity.setEnName(songEntity.getZhName());
                                    int i2 = cursor.getInt(columnIndexOrThrow3);
                                    if (i2 >= 0) {
                                        i = i2 / 1000;
                                    } else {
                                        i = 0;
                                    }
                                    songEntity.setTimeSecondLength(i);
                                    songEntity.setFileSize(cursor.getLong(columnIndexOrThrow5));
                                    String string2 = cursor.getString(columnIndexOrThrow4);
                                    if (string2 == null) {
                                        string2 = str;
                                    }
                                    songEntity.setSinger(string2);
                                    Lazy lazy = gbn.f4514a;
                                    songEntity.setFilePath(ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, (long) cursor.getInt(columnIndexOrThrow6)).toString());
                                    String string3 = cursor.getString(columnIndexOrThrow2);
                                    if (string3 != null) {
                                        str = string3;
                                    }
                                    songEntity.setSystemFilePath(str);
                                    songEntity.setDownloadState(2);
                                    arrayList2.add(songEntity);
                                }
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(query, null);
                                mutableStateFlow2.setValue(arrayList2);
                                break;
                            }
                            th = null;
                            kg8.l("EditorSongVM", 3, "cursor is null or count is 0.", th);
                            mutableStateFlow2.setValue(arrayList2);
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EditorSongVM.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<a> {
        final /* synthetic */ EditorSongVM this$0;

        /* compiled from: EditorSongVM.kt */
        @SourceDebugExtension({"SMAP\nEditorSongVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSongVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/viewmodel/EditorSongVM$onLoadDataListener$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,293:1\n1549#2:294\n1620#2,3:295\n*S KotlinDebug\n*F\n+ 1 EditorSongVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/viewmodel/EditorSongVM$onLoadDataListener$2$1\n*L\n100#1:294\n100#1:295,3\n*E\n"})
        /* loaded from: classes11.dex */
        public static final class a extends nqk<SongItem> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ EditorSongVM f15765a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(EditorSongVM editorSongVM) {
                super(null, 1, null);
                this.f15765a = editorSongVM;
            }

            @Override // com.oplus.aiunit.vision.nqk, com.oplus.aiunit.vision.nae
            public final void onError(ErrorCode errorCode) {
                Intrinsics.checkNotNullParameter(errorCode, "errCode");
                kg8.l("EditorSongVM", 3, "onError, errCode=" + errorCode, null);
                this.f15765a.f15707a.postValue(new com.oplus.gallery.videoeditorpage.video.business.base.a(BaseResourceViewModel.ApplyResourceState.LOAD_FILE_ERROR, errorCode));
            }

            @Override // com.oplus.aiunit.vision.nqk, com.oplus.aiunit.vision.nae
            public final void onLoadRefresh(List<SongItem> list) {
                Intrinsics.checkNotNullParameter(list, "items");
                kg8.b("EditorSongVM", 3, "[onLoadRefresh], size=" + list.size());
                MutableStateFlow<List<BaseMusicItem>> mutableStateFlow = this.f15765a.d;
                List<SongItem> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (SongItem songItem : list2) {
                    arrayList.add(songItem.convertToSongEntity());
                }
                mutableStateFlow.setValue(CollectionsKt.toMutableList((Collection) arrayList));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(EditorSongVM editorSongVM) {
            super(0);
            this.this$0 = editorSongVM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: EditorSongVM.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<ybn> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ybn invoke() {
            return new ybn();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorSongVM(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableStateFlow<List<BaseMusicItem>> MutableStateFlow = StateFlowKt.MutableStateFlow(new ArrayList());
        this.d = MutableStateFlow;
        this.g = FlowKt.stateIn(MutableStateFlow, ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 5000, 0, 2, null), new ArrayList());
        this.i = new SongResourceManager(application);
    }

    @WorkerThread
    public static int C(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 0;
        }
        NvsAVFileInfo a2 = dh6.b().e.a(str);
        if (a2 == null) {
            kg8.l("EditorSongVM", 3, "[parseDuration] file info is null", null);
            return 0;
        }
        StringBuilder a3 = yxh.a("[parseDuration] ", str, ", ");
        a3.append(a2.getDuration());
        kg8.l("EditorSongVM", 3, a3.toString(), null);
        double d2 = (double) 1000;
        return (int) Math.round((((double) a2.getDuration()) / d2) / d2);
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.bv1' to match base method */
    @Override // com.oplus.gallery.videoeditorpage.video.business.base.BaseResourceViewModel
    public final bv1<SongItem> A() {
        return this.i;
    }

    @JvmOverloads
    public final void B(int i) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new d(i, this, null), 2, null);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.BaseResourceViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.i.release();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.BaseResourceViewModel
    public final void z(String str, oae<? super SongItem> oae) {
        Intrinsics.checkNotNullParameter(str, "id");
        super.z(str, new a(oae, this));
    }
}
