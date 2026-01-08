package com.oplus.gallery.openabilitypage.photopicker;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.provider.CloudMediaProvider;
import android.provider.CloudMediaProviderContract;
import android.provider.MediaStore;
import androidx.annotation.RequiresExtension;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.aq3;
import com.oplus.aiunit.vision.e8h;
import com.oplus.aiunit.vision.em8;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.f3b;
import com.oplus.aiunit.vision.f8h;
import com.oplus.aiunit.vision.hh2;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lm8;
import com.oplus.aiunit.vision.m6k;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.owe;
import com.oplus.aiunit.vision.rxi;
import com.oplus.aiunit.vision.s7h;
import com.oplus.aiunit.vision.sj4;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.t7h;
import com.oplus.aiunit.vision.tb5;
import com.oplus.aiunit.vision.tjd;
import com.oplus.aiunit.vision.uic;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.yxh;
import com.oplus.aiunit.vision.zt4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.cache.R$dimen;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import com.oplus.gallery.openabilitypage.photopicker.a;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GalleryCloudMediaProvider.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 52\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b3\u00104J\u001a\u0010\u0004\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H@¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\bH\u0017J\b\u0010\u0010\u001a\u00020\u000fH\u0017J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0017J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0017J\"\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0017J,\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0017J\"\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0017J$\u0010\u001e\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0017J\u0018\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0016J,\u0010)\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010'\u001a\u0004\u0018\u00010\u0016H\u0016J$\u0010+\u001a\u00020*2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010'\u001a\u0004\u0018\u00010\u0016H\u0016J.\u0010/\u001a\u0004\u0018\u00010\u00022\u0006\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n2\b\u0010.\u001a\u0004\u0018\u00010\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00067"}, d2 = {"Lcom/oplus/gallery/openabilitypage/photopicker/GalleryCloudMediaProvider;", "Landroid/provider/CloudMediaProvider;", "Landroid/os/Bundle;", "extras", "startSecurityShare", "(Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "", "isGalleryDbExist", "", "mediaId", "Landroid/net/Uri;", "fromMediaId", "onCreate", "Landroid/provider/CloudMediaProviderContract$Capabilities;", "onGetCapabilities", "onGetMediaCollectionInfo", "Landroid/database/Cursor;", "onQueryMedia", "onQueryDeletedMedia", "prefixText", "Landroid/os/CancellationSignal;", "cancellationSignal", "onQuerySearchSuggestions", "suggestedMediaSetId", "fallbackSearchText", "onSearchMedia", "searchText", "parentCategoryId", "onQueryMediaCategories", "onQueryAlbums", "config", "Landroid/provider/CloudMediaProvider$CloudMediaSurfaceStateChangedCallback;", Constants.METHOD_CALLBACK, "Landroid/provider/CloudMediaProvider$CloudMediaSurfaceController;", "onCreateCloudMediaSurfaceController", "Landroid/graphics/Point;", "size", "signal", "Landroid/content/res/AssetFileDescriptor;", "onOpenPreview", "Landroid/os/ParcelFileDescriptor;", "onOpenMedia", "authority", "method", BusinessConstants.PARAM_ARG, NotificationCompat.CATEGORY_CALL, "Lcom/oplus/aiunit/vision/aq3;", "cloudProviderSource", "Lcom/oplus/aiunit/vision/aq3;", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "openabilitypage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGalleryCloudMediaProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryCloudMediaProvider.kt\ncom/oplus/gallery/openabilitypage/photopicker/GalleryCloudMediaProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,403:1\n1#2:404\n*E\n"})
/* loaded from: classes9.dex */
public final class GalleryCloudMediaProvider extends CloudMediaProvider {
    private static final String AUTHORITY = "com.coloros.gallery3d.photopicker";
    private static final String CALL_METHOD_IS_GALLERY_DATA_VALID = "isGalleryDataValid";
    private static final String CALL_METHOD_IS_GALLERY_IS_POSITIVE_ORDER = "isPositiveOrder";
    public static final a Companion = new a();
    private static final String DATABASE_NAME = "databases";
    private static final String EXTRA_MEDIASTORE_THUMB = "android.provider.extra.MEDIASTORE_THUMB";
    private static final String EXTRA_PREVIEW_THUMBNAIL = "android.provider.extra.PREVIEW_THUMBNAIL";
    private static final String FILE_MODE_READ = "r";
    private static final String GALLERY_DB_NAME = "gallery.db";
    private static final int GALLERY_PICKER_PROVIDER_VERSION = 1;
    private static final String KEY_GALLERY_DATA_IS_AVAILABLE = "gallery_data_is_available";
    private static final String KEY_GALLERY_IS_POSITIVE_ORDER = "gallery_is_positive_order";
    private static final String KEY_GALLERY_PICKER_PROVIDER_VERSION = "gallery_picker_provider_version";
    private static final int MICRO_THUMBNAIL_TARGET_SIZE_118DP;
    private static final String TAG = "PhotoPicker.GalleryCloudMediaProvider";
    private aq3 cloudProviderSource;

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class a0 extends Lambda implements Function0<String> {
        public static final a0 INSTANCE = new a0();

        public a0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onOpenPreview] video preview.";
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $arg;
        final /* synthetic */ String $authority;
        final /* synthetic */ Bundle $extras;
        final /* synthetic */ String $method;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, String str3, Bundle bundle) {
            super(0);
            this.$authority = str;
            this.$method = str2;
            this.$arg = str3;
            this.$extras = bundle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[call] authority: " + this.$authority + ", method: " + this.$method + ", arg: " + this.$arg + ", extras:" + this.$extras;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class b0 extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(Throwable th) {
            super(0);
            this.$e = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onOpenPreview] onFailure: " + this.$e;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isAllowSyncMedia;
        final /* synthetic */ boolean $isGalleryDbExist;
        final /* synthetic */ String $method;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, boolean z, boolean z2) {
            super(0);
            this.$method = str;
            this.$isGalleryDbExist = z;
            this.$isAllowSyncMedia = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[call] method: " + this.$method + ", isGalleryDbExist: " + this.$isGalleryDbExist + ", isAllowSyncMedia: " + this.$isAllowSyncMedia;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class c0 extends Lambda implements Function0<String> {
        public static final c0 INSTANCE = new c0();

        public c0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onQueryAlbums]";
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isPositiveOrder;
        final /* synthetic */ String $method;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, boolean z) {
            super(0);
            this.$method = str;
            this.$isPositiveOrder = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[call] method: " + this.$method + ", isPositiveOrder: " + this.$isPositiveOrder;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class d0 extends Lambda implements Function0<String> {
        final /* synthetic */ a $queryExtra;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(a aVar) {
            super(0);
            this.$queryExtra = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onQueryAlbums]=" + this.$queryExtra;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ String $method;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.$method = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[call] method: " + this.$method;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class e0 extends Lambda implements Function0<String> {
        public static final e0 INSTANCE = new e0();

        public e0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onQueryDeletedMedia]";
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    @DebugMetadata(c = "com.oplus.gallery.openabilitypage.photopicker.GalleryCloudMediaProvider$call$7", f = "GalleryCloudMediaProvider.kt", i = {}, l = {Constant.CODE_PROCESS_ERROR}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bundle>, Object> {
        final /* synthetic */ Bundle $extras;
        int label;
        final /* synthetic */ GalleryCloudMediaProvider this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(GalleryCloudMediaProvider galleryCloudMediaProvider, Bundle bundle, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = galleryCloudMediaProvider;
            this.$extras = bundle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.this$0, this.$extras, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GalleryCloudMediaProvider galleryCloudMediaProvider = this.this$0;
                Bundle bundle = this.$extras;
                this.label = 1;
                obj = galleryCloudMediaProvider.startSecurityShare(bundle, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bundle> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class f0 extends Lambda implements Function0<String> {
        public static final f0 INSTANCE = new f0();

        public f0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onQueryMedia]";
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ String $mimeType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(0);
            this.$mimeType = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[fromMediaId] mimeType: " + this.$mimeType;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class g0 extends Lambda implements Function0<String> {
        final /* synthetic */ String $parentCategoryId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g0(String str) {
            super(0);
            this.$parentCategoryId = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onQueryMediaCategories] parentCategoryId:" + this.$parentCategoryId;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ String $mediaId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(0);
            this.$mediaId = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[fromMediaId] it's not image or video: " + this.$mediaId;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class h0 extends Lambda implements Function0<String> {
        final /* synthetic */ String $prefixText;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h0(String str) {
            super(0);
            this.$prefixText = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onQuerySearchSuggestions] prefixText:" + this.$prefixText;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ String $mediaId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(0);
            this.$mediaId = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[fromMediaId] Failed to convert mediaId: " + this.$mediaId;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class i0 extends Lambda implements Function0<String> {
        final /* synthetic */ String $fallbackSearchText;
        final /* synthetic */ String $suggestedMediaSetId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i0(String str, String str2) {
            super(0);
            this.$suggestedMediaSetId = str;
            this.$fallbackSearchText = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSearchMedia] suggestedMediaSetId:" + this.$suggestedMediaSetId + ", fallbackSearchText:" + this.$fallbackSearchText;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ String $galleryDbName;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str) {
            super(0);
            this.$galleryDbName = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isGalleryDbExist: galleryDbName: " + this.$galleryDbName;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class j0 extends Lambda implements Function0<String> {
        final /* synthetic */ String $searchText;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j0(String str) {
            super(0);
            this.$searchText = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSearchMedia] searchText:" + this.$searchText;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreateCloudMediaSurfaceController]";
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onGetCapabilities]";
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onGetMediaCollectionInfo]";
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ String $mediaId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str) {
            super(0);
            this.$mediaId = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onOpenMedia], mediaId:" + this.$mediaId;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(Throwable th) {
            super(0);
            this.$e = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onOpenMedia] onFailure: " + this.$e;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ String $mediaId;
        final /* synthetic */ Point $size;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(Point point, String str) {
            super(0);
            this.$size = point;
            this.$mediaId = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onOpenPreview] size:" + this.$size + ", mediaId:" + this.$mediaId;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ Boolean $extraMediaStoreThumb;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(Boolean bool) {
            super(0);
            this.$extraMediaStoreThumb = bool;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onOpenPreview] extraMediaStoreThumb:" + this.$extraMediaStoreThumb;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ Boolean $extraPreviewThumbnail;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(Boolean bool) {
            super(0);
            this.$extraPreviewThumbnail = bool;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onOpenPreview] extraPreviewThumbnail:" + this.$extraPreviewThumbnail;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $it;
        final /* synthetic */ Ref.ObjectRef<String> $mimeTypeFilter;
        final /* synthetic */ Point $size;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(Point point, Uri uri, Ref.ObjectRef<String> objectRef) {
            super(0);
            this.$size = point;
            this.$it = uri;
            this.$mimeTypeFilter = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onOpenPreview] size:" + this.$size + ", uri:" + this.$it + ", mimeTypeFilter:" + this.$mimeTypeFilter.element;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    @DebugMetadata(c = "com.oplus.gallery.openabilitypage.photopicker.GalleryCloudMediaProvider$onOpenPreview$4$1$2", f = "GalleryCloudMediaProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class t extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AssetFileDescriptor>, Object> {
        final /* synthetic */ Uri $it;
        final /* synthetic */ Point $size;
        int label;

        /* compiled from: GalleryCloudMediaProvider.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<rxi> {
            final /* synthetic */ Point $size;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Point point) {
                super(0);
                this.$size = point;
            }

            @Override // kotlin.jvm.functions.Function0
            public final rxi invoke() {
                rxi rxi = new rxi(0, 0, 0, null, null, null, 63);
                Point point = this.$size;
                rxi.f9686a = m6m.a(point.x, point.y);
                rxi.i = false;
                StorageQuality storageQuality = StorageQuality.HIGH_QUALITY;
                Intrinsics.checkNotNullParameter(storageQuality, "<set-?>");
                rxi.e = storageQuality;
                rxi.q = true;
                tjd tjd = tjd.f10378a;
                Intrinsics.checkNotNullParameter(tjd, "<set-?>");
                rxi.f = tjd;
                return rxi;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(Uri uri, Point point, Continuation<? super t> continuation) {
            super(2, continuation);
            this.$it = uri;
            this.$size = point;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new t(this.$it, this.$size, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                e8h e8h = e8h.f3582a;
                Uri uri = this.$it;
                a aVar = new a(this.$size);
                e8h.getClass();
                return e8h.a(uri, aVar);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AssetFileDescriptor> continuation) {
            return ((t) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class u extends Lambda implements Function0<String> {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onOpenPreview] decode micro thumbnail from gallery: long image.";
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class v extends Lambda implements Function0<rxi> {
        final /* synthetic */ Point $size;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(Point point) {
            super(0);
            this.$size = point;
        }

        @Override // kotlin.jvm.functions.Function0
        public final rxi invoke() {
            rxi rxi = new rxi(0, 0, 0, null, null, null, 63);
            int i = this.$size.x;
            return rxi;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class w extends Lambda implements Function0<rxi> {
        public static final w INSTANCE = new w();

        public w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final rxi invoke() {
            rxi rxi = new rxi(0, 0, 0, null, null, null, 63);
            rxi.f9686a = m6m.d(GalleryCloudMediaProvider.MICRO_THUMBNAIL_TARGET_SIZE_118DP);
            tjd tjd = tjd.f10378a;
            Intrinsics.checkNotNullParameter(tjd, "<set-?>");
            rxi.f = tjd;
            return rxi;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class x extends Lambda implements Function0<String> {
        public static final x INSTANCE = new x();

        public x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onOpenPreview] decode micro thumbnail from media store.";
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class y extends Lambda implements Function0<rxi> {
        public static final y INSTANCE = new y();

        public y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final rxi invoke() {
            rxi rxi = new rxi(0, 0, 0, null, null, null, 63);
            rxi.f9686a = m6m.b();
            tjd tjd = tjd.f10378a;
            Intrinsics.checkNotNullParameter(tjd, "<set-?>");
            rxi.f = tjd;
            return rxi;
        }
    }

    /* compiled from: GalleryCloudMediaProvider.kt */
    /* loaded from: classes9.dex */
    public static final class z extends Lambda implements Function0<String> {
        public static final z INSTANCE = new z();

        public z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onOpenPreview] decode full thumbnail.";
        }
    }

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        MICRO_THUMBNAIL_TARGET_SIZE_118DP = context.getResources().getDimensionPixelSize(R$dimen.common_microthumbnail_target_size_118dp);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.oplus.gallery.openabilitypage.photopicker.GalleryCloudMediaProvider */
    /* JADX WARN: Multi-variable type inference failed */
    private final Uri fromMediaId(String str) {
        Object obj;
        String str2;
        Uri uri;
        ContentResolver contentResolver;
        Uri uri2 = null;
        try {
            Result.Companion companion = Result.Companion;
            long parseLong = Long.parseLong(str);
            Uri contentUri = MediaStore.Files.getContentUri("external", parseLong);
            Context context = getContext();
            if (context == null || (contentResolver = context.getContentResolver()) == null) {
                str2 = null;
            } else {
                str2 = contentResolver.getType(contentUri);
            }
            kg8.c(TAG, 3, new g(str2));
            if (str2 != null && t0d.j(str2)) {
                uri = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong);
            } else if (str2 == null || !t0d.n(str2)) {
                kg8.s(TAG, 3, null, new h(str), 4);
                uri = null;
            } else {
                uri = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong);
            }
            obj = Result.m99constructorimpl(uri);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 == null) {
            uri2 = obj;
        } else {
            kg8.m(TAG, 3, r3, new i(str));
        }
        return uri2;
    }

    private final boolean isGalleryDbExist(Context context) {
        String a2 = vdo.a(new StringBuilder(), context.getApplicationInfo().dataDir, "/databases/gallery.db");
        kg8.c(TAG, 3, new j(a2));
        return new File(a2).exists();
    }

    /* access modifiers changed from: private */
    public final Object startSecurityShare(Bundle bundle, Continuation<? super Bundle> continuation) {
        String str;
        boolean z2;
        ArrayList<String> arrayList;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Object obj;
        Context context = zt4.f13129a;
        iwh iwh = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            str = packageManager.getNameForUid(Binder.getCallingUid());
        } else {
            str = null;
        }
        s7h.a aVar = s7h.o;
        s7h s7h = s7h.p;
        if (s7h == null) {
            synchronized (aVar) {
                s7h = s7h.p;
                if (s7h == null) {
                    s7h = new s7h();
                    s7h.p = s7h;
                }
            }
        }
        boolean z7 = true;
        if (str != null) {
            s7h.n = false;
            s7h.l.clear();
            ArrayList arrayList2 = s7h.k;
            arrayList2.clear();
            s7h.j = null;
            s7h.g = new Bundle();
            s7h.f9786a = tb5.f10271a.c(Integer.MAX_VALUE, "picker_security_share");
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            s7h.m = str;
            if (bundle != null) {
                arrayList = bundle.getStringArrayList("share_data");
            } else {
                arrayList = null;
            }
            s7h.j = arrayList;
            arrayList2.clear();
            if (arrayList != null) {
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : arrayList) {
                    try {
                        Uri e2 = s7h.e(str2);
                        if (e2 != null) {
                            obj = j45.c(e2, null);
                            if (obj != null) {
                                arrayList2.add(obj);
                            }
                        } else {
                            obj = null;
                        }
                    } catch (IOException e3) {
                        kg8.l("PickerSecurityShareHelper", 3, "IO error when accessing media: " + str2, e3);
                        obj = Unit.INSTANCE;
                    } catch (IllegalStateException e4) {
                        kg8.l("PickerSecurityShareHelper", 3, "Illegal state when processing media: " + str2, e4);
                        obj = Unit.INSTANCE;
                    } catch (NumberFormatException e5) {
                        kg8.l("PickerSecurityShareHelper", 3, "Invalid mediaId format: " + str2, e5);
                        obj = Unit.INSTANCE;
                    } catch (SecurityException e6) {
                        kg8.l("PickerSecurityShareHelper", 3, "Security exception when accessing media: " + str2, e6);
                        obj = Unit.INSTANCE;
                    }
                    if (obj != null) {
                        arrayList3.add(obj);
                    }
                }
            }
            m6k m6k = new m6k(0);
            if (bundle != null) {
                m6k.f7063a = bundle.getBoolean("erase_location_information", false);
                m6k.b = bundle.getBoolean("erase_shooting_data", false);
                m6k.c = bundle.getBoolean("image_format_conversion", false);
                m6k.d = bundle.getBoolean("video_format_conversion", false);
            }
            s7h.b = m6k;
            if (m6k.f7063a) {
                z3 = true;
            } else {
                z3 = false;
            }
            s7h.c = z3;
            if (m6k.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            s7h.d = z4;
            if (m6k.c) {
                z5 = true;
            } else {
                z5 = false;
            }
            s7h.e = z5;
            if (m6k.d) {
                z6 = true;
            } else {
                z6 = false;
            }
            s7h.f = z6;
        }
        if (bundle == null || !bundle.getBoolean("isCancel", false)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            s7h.n = true;
            kg8.b("PickerSecurityShareHelper", 3, "call: user cancel security share");
            if (!s7h.c && !s7h.d) {
                z7 = false;
            }
            if (z7) {
                s7h.f().d();
            } else {
                ((t7h) s7h.i.getValue()).a();
            }
            iwh iwh2 = s7h.f9786a;
            if (iwh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("workerSession");
            } else {
                iwh = iwh2;
            }
            iwh.f();
            s7h.b();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("security_share_status", 2);
            return bundle2;
        }
        s7h.b();
        if (s7h.n) {
            return uic.a("security_share_status", 2);
        }
        if (!s7h.c && !s7h.d) {
            z7 = false;
        }
        if (z7) {
            return s7h.d(continuation);
        }
        return s7h.c(continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.oplus.gallery.openabilitypage.photopicker.GalleryCloudMediaProvider */
    /* JADX WARN: Multi-variable type inference failed */
    public Bundle call(String str, String str2, String str3, Bundle bundle) {
        boolean z2;
        Intrinsics.checkNotNullParameter(str, "authority");
        Intrinsics.checkNotNullParameter(str2, "method");
        kg8.c(TAG, 3, new b(str, str2, str3, bundle));
        int hashCode = str2.hashCode();
        if (hashCode != -1887802230) {
            if (hashCode != -1084411407) {
                if (hashCode == 584689611 && str2.equals(CALL_METHOD_IS_GALLERY_IS_POSITIVE_ORDER)) {
                    boolean c2 = hh2.c();
                    kg8.c(TAG, 3, new d(str2, c2));
                    Bundle bundle2 = new Bundle();
                    if (getContext() != null) {
                        bundle2.putBoolean(KEY_GALLERY_IS_POSITIVE_ORDER, c2);
                    }
                    return bundle2;
                }
            } else if (str2.equals("picker_security_share")) {
                kg8.c(TAG, 3, new e(str2));
                return (Bundle) BuildersKt.runBlocking(Dispatchers.getIO(), new f(this, bundle, null));
            }
        } else if (str2.equals(CALL_METHOD_IS_GALLERY_DATA_VALID)) {
            boolean b2 = owe.b();
            Context context = getContext();
            boolean z3 = false;
            if (context == null || !isGalleryDbExist(context)) {
                z2 = false;
            } else {
                z2 = true;
            }
            kg8.c(TAG, 3, new c(str2, z2, b2));
            Bundle bundle3 = new Bundle();
            if (getContext() != null) {
                if (b2 && z2) {
                    z3 = true;
                }
                bundle3.putBoolean(KEY_GALLERY_DATA_IS_AVAILABLE, z3);
                bundle3.putInt(KEY_GALLERY_PICKER_PROVIDER_VERSION, 1);
            }
            return bundle3;
        }
        return GalleryCloudMediaProvider.super.call(str, str2, str3, bundle);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.gallery.openabilitypage.photopicker.GalleryCloudMediaProvider */
    /* JADX WARN: Multi-variable type inference failed */
    @RequiresExtension(extension = 30, version = 8)
    public boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            return false;
        }
        this.cloudProviderSource = new lm8(context);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.gallery.openabilitypage.photopicker.GalleryCloudMediaProvider */
    /* JADX WARN: Multi-variable type inference failed */
    public CloudMediaProvider.CloudMediaSurfaceController onCreateCloudMediaSurfaceController(Bundle bundle, CloudMediaProvider.CloudMediaSurfaceStateChangedCallback cloudMediaSurfaceStateChangedCallback) {
        Intrinsics.checkNotNullParameter(bundle, "config");
        Intrinsics.checkNotNullParameter(cloudMediaSurfaceStateChangedCallback, Constants.METHOD_CALLBACK);
        kg8.c(TAG, 3, k.INSTANCE);
        boolean z2 = bundle.getBoolean("android.provider.extra.LOOPING_PLAYBACK_ENABLED", false);
        boolean z3 = bundle.getBoolean("android.provider.extra.SURFACE_CONTROLLER_AUDIO_MUTE_ENABLED", false);
        Context context = getContext();
        if (context != null) {
            return new em8(context, z2, z3, cloudMediaSurfaceStateChangedCallback);
        }
        throw new IllegalArgumentException("Failed to get CloudMediaSurfaceController");
    }

    @RequiresExtension(extension = 30, version = 16)
    public CloudMediaProviderContract.Capabilities onGetCapabilities() {
        kg8.c(TAG, 3, l.INSTANCE);
        CloudMediaProviderContract.Capabilities build = new CloudMediaProviderContract.Capabilities.Builder().setSearchEnabled(true).setMediaCategoriesEnabled(true).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.gallery.openabilitypage.photopicker.GalleryCloudMediaProvider */
    /* JADX WARN: Multi-variable type inference failed */
    public Bundle onGetMediaCollectionInfo(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "extras");
        kg8.c(TAG, 3, m.INSTANCE);
        f8h f8h = f8h.f4037a;
        Context context = getContext();
        f8h.getClass();
        f8h.a(context);
        aq3 aq3 = this.cloudProviderSource;
        if (aq3 == null) {
            return new Bundle();
        }
        sj4 e2 = aq3.e(bundle);
        Bundle bundle2 = new Bundle();
        bundle2.putString("media_collection_id", e2.f9951a);
        bundle2.putLong("last_media_sync_generation", e2.b);
        bundle2.putString("account_name", e2.c);
        bundle2.putParcelable("account_configuration_intent", e2.d);
        return bundle2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.oplus.gallery.openabilitypage.photopicker.GalleryCloudMediaProvider */
    /* JADX WARN: Multi-variable type inference failed */
    public ParcelFileDescriptor onOpenMedia(String str, Bundle bundle, CancellationSignal cancellationSignal) {
        Object obj;
        Context context;
        ContentResolver contentResolver;
        ParcelFileDescriptor openFile;
        Intrinsics.checkNotNullParameter(str, "mediaId");
        kg8.c(TAG, 3, new n(str));
        long clearCallingIdentity = Binder.clearCallingIdentity();
        Uri fromMediaId = fromMediaId(str);
        if (fromMediaId != null) {
            try {
                Result.Companion companion = Result.Companion;
                context = getContext();
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (context == null || (contentResolver = context.getContentResolver()) == null || (openFile = contentResolver.openFile(fromMediaId, FILE_MODE_READ, cancellationSignal)) == null) {
                throw new IllegalArgumentException("Failed to openAssetFileDescriptor");
            }
            obj = Result.m99constructorimpl(openFile);
            if (Result.m106isSuccessimpl(obj)) {
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                Binder.restoreCallingIdentity(clearCallingIdentity);
                return parcelFileDescriptor;
            }
            Throwable r9 = Result.m102exceptionOrNullimpl(obj);
            if (r9 != null) {
                kg8.m(TAG, 3, r9, new o(r9));
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
            Result.m98boximpl(obj);
        } else {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
        StringBuilder a2 = yxh.a("Failed to onOpenMedia, mediaId:", str, ", uri:");
        a2.append(fromMediaId(str));
        throw new IllegalArgumentException(a2.toString());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r16v0, resolved type: com.oplus.gallery.openabilitypage.photopicker.GalleryCloudMediaProvider */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [T, java.lang.String] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.content.res.AssetFileDescriptor onOpenPreview(java.lang.String r17, android.graphics.Point r18, android.os.Bundle r19, android.os.CancellationSignal r20) {
        /*
        // Method dump skipped, instructions count: 452
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.openabilitypage.photopicker.GalleryCloudMediaProvider.onOpenPreview(java.lang.String, android.graphics.Point, android.os.Bundle, android.os.CancellationSignal):android.content.res.AssetFileDescriptor");
    }

    @RequiresExtension(extension = 30, version = 8)
    public Cursor onQueryAlbums(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "extras");
        kg8.c(TAG, 3, c0.INSTANCE);
        aq3 aq3 = this.cloudProviderSource;
        if (aq3 != null) {
            a a2 = a.C0831a.a(bundle);
            kg8.c(TAG, 3, new d0(a2));
            Cursor c2 = aq3.c(a2);
            if (c2 != null) {
                return c2;
            }
        }
        return new MatrixCursor(f3b.b);
    }

    @RequiresExtension(extension = 30, version = 8)
    public Cursor onQueryDeletedMedia(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "extras");
        kg8.c(TAG, 3, e0.INSTANCE);
        aq3 aq3 = this.cloudProviderSource;
        if (aq3 != null) {
            return aq3.b(a.C0831a.a(bundle));
        }
        return new MatrixCursor(f3b.f3946a);
    }

    @RequiresExtension(extension = 30, version = 8)
    public Cursor onQueryMedia(Bundle bundle) {
        Cursor d2;
        Intrinsics.checkNotNullParameter(bundle, "extras");
        kg8.c(TAG, 3, f0.INSTANCE);
        aq3 aq3 = this.cloudProviderSource;
        if (aq3 == null || (d2 = aq3.d(a.C0831a.a(bundle))) == null) {
            return new MatrixCursor(f3b.f3946a);
        }
        return d2;
    }

    public Cursor onQueryMediaCategories(String str, Bundle bundle, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(bundle, "extras");
        kg8.c(TAG, 3, new g0(str));
        Cursor onQueryMediaCategories = GalleryCloudMediaProvider.super.onQueryMediaCategories(str, bundle, cancellationSignal);
        Intrinsics.checkNotNullExpressionValue(onQueryMediaCategories, "onQueryMediaCategories(...)");
        return onQueryMediaCategories;
    }

    @RequiresExtension(extension = 30, version = 16)
    public Cursor onQuerySearchSuggestions(String str, Bundle bundle, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(str, "prefixText");
        Intrinsics.checkNotNullParameter(bundle, "extras");
        kg8.c(TAG, 3, new h0(str));
        MatrixCursor matrixCursor = new MatrixCursor(f3b.c);
        matrixCursor.addRow(new Object[]{-1, eq.a(str, "Suggestion"), "com.android.providers.media.SEARCH_SUGGESTION_TEXT", -1});
        return matrixCursor;
    }

    @RequiresExtension(extension = 30, version = 8)
    public Cursor onSearchMedia(String str, String str2, Bundle bundle, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(str, "suggestedMediaSetId");
        Intrinsics.checkNotNullParameter(bundle, "extras");
        kg8.c(TAG, 3, new i0(str, str2));
        aq3 aq3 = this.cloudProviderSource;
        if (aq3 != null) {
            return aq3.m46a(str, a.C0831a.a(bundle));
        }
        Cursor onSearchMedia = GalleryCloudMediaProvider.super.onSearchMedia(str, str2, bundle, cancellationSignal);
        Intrinsics.checkNotNullExpressionValue(onSearchMedia, "onSearchMedia(...)");
        return onSearchMedia;
    }

    @RequiresExtension(extension = 30, version = 8)
    public Cursor onSearchMedia(String str, Bundle bundle, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(str, "searchText");
        Intrinsics.checkNotNullParameter(bundle, "extras");
        kg8.c(TAG, 3, new j0(str));
        aq3 aq3 = this.cloudProviderSource;
        if (aq3 != null) {
            return aq3.mo53a(str, a.C0831a.a(bundle));
        }
        Cursor onSearchMedia = GalleryCloudMediaProvider.super.onSearchMedia(str, bundle, cancellationSignal);
        Intrinsics.checkNotNullExpressionValue(onSearchMedia, "onSearchMedia(...)");
        return onSearchMedia;
    }
}
