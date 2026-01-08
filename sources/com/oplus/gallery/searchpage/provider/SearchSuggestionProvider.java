package com.oplus.gallery.searchpage.provider;

import android.content.Context;
import android.content.SearchRecentSuggestionsProvider;
import android.content.res.Configuration;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import com.oplus.aiunit.vision.amj;
import com.oplus.aiunit.vision.fbi;
import com.oplus.aiunit.vision.i75;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.s6o;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yij;
import com.oplus.aiunit.vision.yka;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: SearchSuggestionProvider.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J?\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\n\u001a\u00020\t2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014JQ\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\n\u001a\u00020\t2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0010\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/oplus/gallery/searchpage/provider/SearchSuggestionProvider;", "Landroid/content/SearchRecentSuggestionsProvider;", "", "onCreate", "Landroid/content/res/Configuration;", "newConfig", "", "onConfigurationChanged", "shutdown", "Landroid/net/Uri;", "uri", "", "", "projection", "Landroid/os/Bundle;", "queryArgs", "Landroid/os/CancellationSignal;", "cancellationSignal", "Landroid/database/Cursor;", AIAskManager.KEY_QUERY, "(Landroid/net/Uri;[Ljava/lang/String;Landroid/os/Bundle;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "selection", "selectionArgs", "sortOrder", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "searchpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSearchSuggestionProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchSuggestionProvider.kt\ncom/oplus/gallery/searchpage/provider/SearchSuggestionProvider\n+ 2 QueryRequest.kt\ncom/oplus/gallery/framework/abilities/search/QueryRequest$Companion\n*L\n1#1,122:1\n56#2:123\n56#2:124\n*S KotlinDebug\n*F\n+ 1 SearchSuggestionProvider.kt\ncom/oplus/gallery/searchpage/provider/SearchSuggestionProvider\n*L\n84#1:123\n107#1:124\n*E\n"})
/* loaded from: classes10.dex */
public final class SearchSuggestionProvider extends SearchRecentSuggestionsProvider {
    public static final a Companion = new a();
    private static final String SEARCH_INFO = "searchInfo";
    private static final String TAG = "Search.SuggestionProvider";

    /* compiled from: SearchSuggestionProvider.kt */
    /* loaded from: classes10.dex */
    public static final class a {
    }

    /* compiled from: SearchSuggestionProvider.kt */
    @DebugMetadata(c = "com.oplus.gallery.searchpage.provider.SearchSuggestionProvider$onConfigurationChanged$1", f = "SearchSuggestionProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Configuration $newConfig;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Configuration configuration, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$newConfig = configuration;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$newConfig, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = zt4.f13129a;
                th = 0;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
                yka yka = (yka) ((GalleryApplication) context).a(yka.class);
                if (yka != null) {
                    try {
                        yka.t4(this.$newConfig);
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SearchSuggestionProvider.kt */
    @DebugMetadata(c = "com.oplus.gallery.searchpage.provider.SearchSuggestionProvider$onCreate$1", f = "SearchSuggestionProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = zt4.f13129a;
                th = 0;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
                yka yka = (yka) ((GalleryApplication) context).a(yka.class);
                if (yka != null) {
                    try {
                        yka.h4();
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SearchSuggestionProvider.kt */
    @DebugMetadata(c = "com.oplus.gallery.searchpage.provider.SearchSuggestionProvider$shutdown$1", f = "SearchSuggestionProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = zt4.f13129a;
                th = 0;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
                yka yka = (yka) ((GalleryApplication) context).a(yka.class);
                if (yka != null) {
                    try {
                        yka.release();
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public SearchSuggestionProvider() {
        Uri uri = amj.f1993a;
        setupSuggestions(GalleryOpenProvider.SUGGESTION_PROVIDER_AUTHORITY, 1);
        yij.g.addURI(GalleryOpenProvider.SUGGESTION_PROVIDER_AUTHORITY, SEARCH_INFO, 1);
    }

    @Override // android.content.ComponentCallbacks, android.content.ContentProvider
    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        kg8.e(TAG, "[onConfigurationChanged]", null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new b(configuration, null), 3, null);
    }

    @Override // android.content.SearchRecentSuggestionsProvider, android.content.ContentProvider
    public boolean onCreate() {
        kg8.e(TAG, "[onCreate]", null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new c(null), 3, null);
        return super.onCreate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (yij.g.match(uri) == 1) {
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
            yka yka = (yka) ((GalleryApplication) context).a(yka.class);
            if (yka != null) {
                try {
                    fbi.a aVar = new fbi.a();
                    Intrinsics.checkNotNullParameter(uri, "<set-?>");
                    aVar.f4069a = uri;
                    aVar.b = strArr;
                    aVar.f = bundle;
                    return yka.o8(new fbi(aVar));
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        return super.query(uri, strArr, bundle, cancellationSignal);
    }

    @Override // android.content.ContentProvider
    public void shutdown() {
        super.shutdown();
        kg8.e(TAG, "[shutdown]", null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new d(null), 3, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable, android.database.Cursor] */
    @Override // android.content.SearchRecentSuggestionsProvider, android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (s6o.j()) {
            ynm.c(kom.b, "db_access_in_main_thread", "2006013", null, false, new i75("search", AIAskManager.KEY_QUERY, new Exception("db query in main thread.")), 12);
        }
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        yka yka = (yka) ((GalleryApplication) context).a(yka.class);
        if (yka == null) {
            return th;
        }
        try {
            fbi.a aVar = new fbi.a();
            Intrinsics.checkNotNullParameter(uri, "<set-?>");
            aVar.f4069a = uri;
            aVar.b = strArr;
            aVar.c = str;
            aVar.d = strArr2;
            aVar.e = str2;
            return yka.o8(new fbi(aVar));
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
