package com.oplus.aiunit.vision;

import android.content.UriMatcher;
import android.net.Uri;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.j45;
import java.util.LinkedHashSet;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SearchContentObserver.kt */
@SourceDebugExtension({"SMAP\nSearchContentObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchContentObserver.kt\ncom/oplus/gallery/framework/abilities/search/cache/SearchContentObserver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,275:1\n1747#2,3:276\n*S KotlinDebug\n*F\n+ 1 SearchContentObserver.kt\ncom/oplus/gallery/framework/abilities/search/cache/SearchContentObserver\n*L\n203#1:276,3\n*E\n"})
/* loaded from: classes9.dex */
public final class bjj extends dn9 {
    public final qfb b;
    public final UriMatcher c;
    public final sgl d;
    public boolean e;
    public final LinkedHashSet f = new LinkedHashSet();

    /* compiled from: SearchContentObserver.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<String> $delayReason;
        final /* synthetic */ long $msgDelay;
        final /* synthetic */ int $msgWhat;
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, long j, Ref.ObjectRef<String> objectRef, Uri uri) {
            super(0);
            this.$msgWhat = i;
            this.$msgDelay = j;
            this.$delayReason = objectRef;
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onChange] schedule message: what=" + this.$msgWhat + ", delay=" + this.$msgDelay + "ms, delayReason=" + this.$delayReason.element + ", uri=" + this.$uri + ", isRunningForeground=" + nt.c();
        }
    }

    /* compiled from: SearchContentObserver.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.search.cache.SearchContentObserver$onDictionaryLoaded$1", f = "SearchContentObserver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ bjj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(bjj bjj, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = bjj;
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
                this.this$0.b.c(true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bjj(qfb qfb, xgi xgi) {
        super(null);
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
        Intrinsics.checkNotNullParameter(xgi, "searchRecommendCacheManager");
        this.b = qfb;
        UriMatcher uriMatcher = new UriMatcher(-1);
        this.c = uriMatcher;
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(mainLooper, "getMainLooper(...)");
        this.d = new sgl(qfb, xgi, mainLooper);
        Uri uri = amj.c;
        uriMatcher.addURI(uri.getAuthority(), uri.getPath(), 1);
        Uri uri2 = amj.d;
        uriMatcher.addURI(uri2.getAuthority(), uri2.getPath(), 3);
        Uri uri3 = amj.e;
        uriMatcher.addURI(uri3.getAuthority(), uri3.getPath(), 3);
        Uri uri4 = amj.b;
        uriMatcher.addURI(uri4.getAuthority(), uri4.getPath(), 2);
        Uri uri5 = amj.g;
        uriMatcher.addURI(uri5.getAuthority(), uri5.getPath(), 3);
        Uri uri6 = amj.h;
        uriMatcher.addURI(uri6.getAuthority(), uri6.getPath(), 4);
        Uri uri7 = amj.i;
        uriMatcher.addURI(uri7.getAuthority(), uri7.getPath(), 5);
        Uri uri8 = amj.n;
        uriMatcher.addURI(uri8.getAuthority(), uri8.getPath(), 6);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0190, code lost:
        if (r4 == false) goto L_0x0194;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x01d2  */
    @Override // android.database.ContentObserver
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onChange(boolean r14, android.net.Uri r15) {
        /*
        // Method dump skipped, instructions count: 477
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bjj.onChange(boolean, android.net.Uri):void");
    }

    @ogl
    public final void onDictionaryLoaded(j45.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, NotificationCompat.CATEGORY_MESSAGE);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b(this, null), 2, null);
        fh2.b.c(this);
    }
}
