package com.oplus.gallery.albumsetpage.allalbum.viewmodel;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kh0;
import com.oplus.aiunit.vision.nd5;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.thc;
import com.oplus.aiunit.vision.vi0;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.ybf;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import com.oplus.gallery.albumsetpage.allalbum.ui.g;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MoreAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00016B\u000f\u0012\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0016\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0014J\u0006\u0010\u000e\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0014J\u0006\u0010\u0014\u001a\u00020\fJ\u0010\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u000fJ\b\u0010\u0017\u001a\u00020\fH\u0016J\u0016\u0010\u0019\u001a\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0014J\b\u0010\u001a\u001a\u00020\u0007H\u0016J\b\u0010\u001b\u001a\u00020\fH\u0002J\u0010\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0007H\u0002R\u001a\u0010\u001f\u001a\u00020\u00078\u0016XD¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010\u00078\u0016XD¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010&R\u001e\u0010(\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010,\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020\u000f8\u0014XD¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010+¨\u00067"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/viewmodel/MoreAlbumSetViewModel;", "Lcom/oplus/gallery/albumsetpage/allalbum/viewmodel/BaseFooterAlbumSetViewModel;", "Lcom/oplus/aiunit/vision/vi0;", "Lcom/oplus/aiunit/vision/yca;", "Landroid/os/Bundle;", "arguments", "onCreateModel", "", "getReloadTaskName", "", "Lcom/oplus/gallery/albumsetpage/albumset/entry/MediaAlbumViewData;", "mediaAlbums", "", "postAlbumViewData", "updatePhotoCleanRedDotAsyncIfNeed", "", "isEmpty", "updateRecycleBinAlbumVisibilityAsync", "currentShowRedDot", "showPhotoCleanRedDot", "updateSafeBoxEntryAsync", "needRefresh", "updateSafeBoxEntryAsyncIfChanged", "onResume", "newData", "updateVirtualAlbumData", "getTag", "updatePhotoCleanEntryIfFirstLoaded", "updatePhotoCleanEntry", "entrance", "buildViewData", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", TtmlNode.RUBY_CONTAINER, "getContainer", "currentSafeBoxViewData", "Lcom/oplus/gallery/albumsetpage/albumset/entry/MediaAlbumViewData;", "currentPhotoCleanViewData", "currentRecycleAlbum", "Ljava/util/List;", "isFirstLoaded", "Z", "needVerifyPassword", "Ljava/lang/Boolean;", "isSupportAlbumMovable", "()Z", "isPictureEmpty", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMoreAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/MoreAlbumSetViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,252:1\n1#2:253\n1864#3,3:254\n*S KotlinDebug\n*F\n+ 1 MoreAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/MoreAlbumSetViewModel\n*L\n225#1:254,3\n*E\n"})
/* loaded from: classes8.dex */
public class MoreAlbumSetViewModel extends BaseFooterAlbumSetViewModel<vi0> {
    public static final a Companion = new a();
    private static final String TAG = "MoreAlbumSetViewModel";
    private static final String TASK_NAME = "MoreAlbumLoadDataTask";
    private MediaAlbumViewData currentPhotoCleanViewData;
    private List<MediaAlbumViewData> currentRecycleAlbum;
    private MediaAlbumViewData currentSafeBoxViewData;
    private boolean isFirstLoaded;
    private boolean isPictureEmpty;
    private Boolean needVerifyPassword;
    private final String id = "moreAlbumSet";
    private final String container = "AlbumSetTab";
    private final boolean isSupportAlbumMovable = true;

    /* compiled from: MoreAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    /* compiled from: MoreAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MoreAlbumSetViewModel$onResume$1", f = "MoreAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MoreAlbumSetViewModel this$0;

        /* compiled from: MoreAlbumSetViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $currentNeedVerifyPassword;
            final /* synthetic */ MoreAlbumSetViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, MoreAlbumSetViewModel moreAlbumSetViewModel) {
                super(0);
                this.$currentNeedVerifyPassword = z;
                this.this$0 = moreAlbumSetViewModel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onResume: isChangePwd=" + this.$currentNeedVerifyPassword + " != " + this.this$0.needVerifyPassword;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MoreAlbumSetViewModel moreAlbumSetViewModel, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = moreAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                boolean d = kh0.d(this.this$0.getContext());
                kg8.c(MoreAlbumSetViewModel.TAG, 3, new a(d, this.this$0));
                if (!Intrinsics.areEqual(Boxing.boxBoolean(d), this.this$0.needVerifyPassword)) {
                    this.this$0.buildViewData("onResume");
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MoreAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MoreAlbumSetViewModel$postAlbumViewData$1", f = "MoreAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<MediaAlbumViewData> $mediaAlbums;
        int label;
        final /* synthetic */ MoreAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MoreAlbumSetViewModel moreAlbumSetViewModel, List<MediaAlbumViewData> list, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = moreAlbumSetViewModel;
            this.$mediaAlbums = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, this.$mediaAlbums, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.currentRecycleAlbum = this.$mediaAlbums;
                if (!this.this$0.isFirstLoaded) {
                    this.this$0.isFirstLoaded = true;
                    this.this$0.updateSafeBoxEntryAsyncIfChanged(false);
                    ybf ybf = ybf.f12484a;
                    Context context = this.this$0.getContext();
                    ybf.getClass();
                    if (ybf.c(context)) {
                        this.this$0.updatePhotoCleanEntryIfFirstLoaded();
                    } else {
                        this.this$0.buildViewData("postAlbumViewData");
                    }
                } else {
                    this.this$0.buildViewData("postAlbumViewData");
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MoreAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MoreAlbumSetViewModel$updatePhotoCleanRedDotAsyncIfNeed$1", f = "MoreAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MoreAlbumSetViewModel this$0;

        /* compiled from: MoreAlbumSetViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $currentShowRedDot;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$currentShowRedDot = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "updatePhotoCleanRedDotIfNeed, not need to update redDot " + this.$currentShowRedDot;
            }
        }

        /* compiled from: MoreAlbumSetViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $currentShowRedDot;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(boolean z) {
                super(0);
                this.$currentShowRedDot = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "updatePhotoCleanRedDotIfNeed, update redDot " + this.$currentShowRedDot;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(MoreAlbumSetViewModel moreAlbumSetViewModel, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = moreAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            thc mediaEntry;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ybf ybf = ybf.f12484a;
                Context context = this.this$0.getContext();
                ybf.getClass();
                if (ybf.c(context)) {
                    boolean b2 = ybf.b();
                    MediaAlbumViewData mediaAlbumViewData = this.this$0.currentPhotoCleanViewData;
                    if (mediaAlbumViewData == null || (mediaEntry = mediaAlbumViewData.getMediaEntry()) == null || b2 != mediaEntry.d) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        kg8.c(MoreAlbumSetViewModel.TAG, 3, new a(b2));
                        return Unit.INSTANCE;
                    }
                    kg8.c(MoreAlbumSetViewModel.TAG, 3, new b(b2));
                    MoreAlbumSetViewModel moreAlbumSetViewModel = this.this$0;
                    moreAlbumSetViewModel.updatePhotoCleanEntry(moreAlbumSetViewModel.showPhotoCleanRedDot(b2));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MoreAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MoreAlbumSetViewModel$updateRecycleBinAlbumVisibilityAsync$1", f = "MoreAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isEmpty;
        int label;
        final /* synthetic */ MoreAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MoreAlbumSetViewModel moreAlbumSetViewModel, boolean z, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = moreAlbumSetViewModel;
            this.$isEmpty = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, this.$isEmpty, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z = this.this$0.isPictureEmpty;
                boolean z2 = this.$isEmpty;
                if (z != z2) {
                    this.this$0.isPictureEmpty = z2;
                    if (this.this$0.isFirstLoaded) {
                        this.this$0.buildViewData("updateRecycleBinAlbumVisibilityAsync");
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MoreAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MoreAlbumSetViewModel$updateSafeBoxEntryAsync$1", f = "MoreAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MoreAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(MoreAlbumSetViewModel moreAlbumSetViewModel, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = moreAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.updateSafeBoxEntryAsyncIfChanged(true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MoreAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isShowSafeBoxAlbum;
        final /* synthetic */ boolean $isSupportSafeBoxAlbum;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z, boolean z2) {
            super(0);
            this.$isSupportSafeBoxAlbum = z;
            this.$isShowSafeBoxAlbum = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateSafeBoxEntryIfChanged, update " + this.$isSupportSafeBoxAlbum + ' ' + this.$isShowSafeBoxAlbum;
        }
    }

    /* compiled from: MoreAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ List<MediaAlbumViewData> $newData;
        final /* synthetic */ MoreAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(MoreAlbumSetViewModel moreAlbumSetViewModel, List<MediaAlbumViewData> list) {
            super(0);
            this.this$0 = moreAlbumSetViewModel;
            this.$newData = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("updateVirtualAlbumData:size:");
            List<MediaAlbumViewData> value = this.this$0.getInternalAlbumsLiveData().getValue();
            MediaAlbumViewData mediaAlbumViewData = null;
            sb.append(value != null ? Integer.valueOf(value.size()) : null);
            sb.append("->");
            nd5.a(this.$newData, sb, " needVerifyPassword=");
            sb.append(this.this$0.needVerifyPassword);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(this.this$0.currentSafeBoxViewData);
            sb.append(';');
            sb.append(this.this$0.currentPhotoCleanViewData);
            sb.append(';');
            List list = this.this$0.currentRecycleAlbum;
            if (list != null) {
                mediaAlbumViewData = (MediaAlbumViewData) CollectionsKt.firstOrNull((List<? extends Object>) list);
            }
            sb.append(mediaAlbumViewData);
            return sb.toString();
        }
    }

    /* compiled from: MoreAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ List<MediaAlbumViewData> $newData;
        final /* synthetic */ MoreAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(MoreAlbumSetViewModel moreAlbumSetViewModel, List<MediaAlbumViewData> list) {
            super(0);
            this.this$0 = moreAlbumSetViewModel;
            this.$newData = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.getInternalAlbumsLiveData().setValue(this.$newData);
            Integer value = this.this$0.getInternalTotalCountLiveData().getValue();
            int size = this.$newData.size();
            if (value == null || value.intValue() != size) {
                this.this$0.getInternalTotalCountLiveData().setValue(Integer.valueOf(this.$newData.size()));
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MoreAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    /* access modifiers changed from: private */
    public final void buildViewData(String str) {
        MediaAlbumViewData mediaAlbumViewData;
        boolean z;
        Object obj;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        MediaAlbumViewData mediaAlbumViewData2 = this.currentSafeBoxViewData;
        if (mediaAlbumViewData2 != null) {
            arrayList.add(mediaAlbumViewData2);
        }
        List<MediaAlbumViewData> list = this.currentRecycleAlbum;
        boolean z3 = false;
        List<MediaAlbumViewData> list2 = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((MediaAlbumViewData) obj).getAlbumId() == pr4.s()) {
                    z2 = true;
                    continue;
                } else {
                    z2 = false;
                    continue;
                }
                if (z2) {
                    break;
                }
            }
            mediaAlbumViewData = (MediaAlbumViewData) obj;
        } else {
            mediaAlbumViewData = null;
        }
        if (mediaAlbumViewData == null || mediaAlbumViewData.getTotalCount() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && this.isPictureEmpty) {
            z3 = true;
        }
        kg8.b(TAG, 3, "[buildViewData]  entrance:" + str + ", recycleAlbumIsHide:" + z3);
        MediaAlbumViewData mediaAlbumViewData3 = this.currentPhotoCleanViewData;
        if (mediaAlbumViewData3 != null) {
            if (!(!z3)) {
                mediaAlbumViewData3 = null;
            }
            if (mediaAlbumViewData3 != null) {
                arrayList.add(mediaAlbumViewData3);
            }
        }
        List<MediaAlbumViewData> list3 = this.currentRecycleAlbum;
        if (list3 != null) {
            if (!z3) {
                list2 = list3;
            }
            if (list2 != null) {
                arrayList.addAll(list2);
            }
        }
        updateVirtualAlbumData(arrayList);
    }

    /* access modifiers changed from: private */
    public final void updatePhotoCleanEntry(boolean z) {
        thc thc = com.oplus.gallery.albumsetpage.allalbum.ui.g.f;
        thc a2 = g.a.a(z);
        MediaAlbumViewData mediaAlbumViewData = new MediaAlbumViewData(pr4.v, "/PhotoClean/Model", getContext().getString(a2.b), 0, a2, 0, 32, null);
        mediaAlbumViewData.setAlbumId(pr4.f());
        onUpdateViewData(mediaAlbumViewData);
        this.currentPhotoCleanViewData = mediaAlbumViewData;
        buildViewData("updatePhotoCleanEntry");
    }

    /* access modifiers changed from: private */
    public final void updatePhotoCleanEntryIfFirstLoaded() {
        ybf.f12484a.getClass();
        updatePhotoCleanEntry(showPhotoCleanRedDot(ybf.b()));
    }

    public static /* synthetic */ void updateSafeBoxEntryAsyncIfChanged$default(MoreAlbumSetViewModel moreAlbumSetViewModel, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                z = true;
            }
            moreAlbumSetViewModel.updateSafeBoxEntryAsyncIfChanged(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSafeBoxEntryAsyncIfChanged");
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel, com.oplus.aiunit.vision.yca
    public String getContainer() {
        return this.container;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel, com.oplus.aiunit.vision.yca
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel
    public String getReloadTaskName() {
        return TASK_NAME;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel
    public boolean isSupportAlbumMovable() {
        return this.isSupportAlbumMovable;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onResume() {
        boolean isContentChange = isContentChange();
        super.onResume();
        if (this.needVerifyPassword != null && !isContentChange) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), getReloadTask(Dispatchers.INSTANCE), null, new b(this, null), 2, null);
        }
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel
    public void postAlbumViewData(List<MediaAlbumViewData> list) {
        Intrinsics.checkNotNullParameter(list, "mediaAlbums");
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), getReloadTask(Dispatchers.INSTANCE), null, new c(this, list, null), 2, null);
    }

    public final void updatePhotoCleanRedDotAsyncIfNeed() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), getReloadTask(Dispatchers.INSTANCE), null, new d(this, null), 2, null);
    }

    public final void updateRecycleBinAlbumVisibilityAsync(boolean z) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), getReloadTask(Dispatchers.INSTANCE), null, new e(this, z, null), 2, null);
    }

    public final void updateSafeBoxEntryAsync() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), getReloadTask(Dispatchers.INSTANCE), null, new f(this, null), 2, null);
    }

    public final void updateSafeBoxEntryAsyncIfChanged(boolean z) {
        boolean e2 = bq4.e("feature_is_support_safe_box_album", false, 6);
        boolean d2 = bq4.d("show_safe_box_album", true, true);
        kg8.c(TAG, 3, new g(e2, d2));
        if (!e2 || !d2) {
            this.currentSafeBoxViewData = null;
        } else {
            thc thc = com.oplus.gallery.albumsetpage.allalbum.ui.g.f;
            thc e3 = g.a.e(0);
            MediaAlbumViewData mediaAlbumViewData = new MediaAlbumViewData(pr4.s, "/SafeBox/Model", getContext().getString(e3.b), 0, e3, 0, 32, null);
            mediaAlbumViewData.setAlbumId(pr4.u());
            onUpdateViewData(mediaAlbumViewData);
            this.currentSafeBoxViewData = mediaAlbumViewData;
        }
        if (z) {
            buildViewData("updateSafeBoxEntryAsyncIfChanged");
        }
    }

    public void updateVirtualAlbumData(List<MediaAlbumViewData> list) {
        Intrinsics.checkNotNullParameter(list, "newData");
        this.needVerifyPassword = Boolean.valueOf(kh0.d(getContext()));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MediaAlbumViewData mediaAlbumViewData = (MediaAlbumViewData) obj;
            mediaAlbumViewData.setPosition(i2);
            if (mediaAlbumViewData.getAlbumId() == pr4.s()) {
                thc mediaEntry = mediaAlbumViewData.getMediaEntry();
                Boolean bool = this.needVerifyPassword;
                Boolean bool2 = Boolean.TRUE;
                mediaEntry.g = !Intrinsics.areEqual(bool, bool2);
                mediaAlbumViewData.getMediaEntry().i = Intrinsics.areEqual(this.needVerifyPassword, bool2);
            }
            i2 = i3;
        }
        kg8.c(TAG, 3, new h(this, list));
        fw4.b(this, new i(this, list));
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel
    public vi0 onCreateModel(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        com.oplus.gallery.framework.abilities.data.model.a d2 = y45.d(bundle, "/local/MoreAlbumSet");
        Intrinsics.checkNotNull(d2, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.model.AlbumSetModel");
        return (vi0) d2;
    }

    public boolean showPhotoCleanRedDot(boolean z) {
        return z;
    }
}
