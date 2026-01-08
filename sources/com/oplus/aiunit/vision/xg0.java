package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.collection.ArrayMap;
import com.oplus.aiunit.vision.ebi;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.util.function.BiFunction;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AlbumHideOnTimeLinePageHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.helper.AlbumHideOnTimeLinePageHelper$loadAllHideAlbumsAsyncIfNeed$1", f = "AlbumHideOnTimeLinePageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class xg0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: AlbumHideOnTimeLinePageHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<String, String, String> {
        public static final a INSTANCE = new a();

        public a() {
            super(2);
        }

        public final String invoke(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "oldPathStr");
            Intrinsics.checkNotNullParameter(str2, "newPathStr");
            return str + FileHighlighter.PARAMS_DIVIDER + str2;
        }
    }

    /* compiled from: AlbumHideOnTimeLinePageHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("getAlbumBucketPathsByAlbumId, query exception: "));
        }
    }

    /* compiled from: AlbumHideOnTimeLinePageHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getAlbumBucketPathsByAlbumId, ");
            ArrayMap<Integer, String> arrayMap = yg0.f12544a;
            return wr3.b(sb, arrayMap != null ? Integer.valueOf(arrayMap.size()) : null, ' ');
        }
    }

    public xg0(Continuation<? super xg0> continuation) {
        super(2, continuation);
    }

    /* access modifiers changed from: private */
    public static final String invokeSuspend$lambda$3$lambda$2$lambda$1(Function2 function2, Object obj, Object obj2) {
        return (String) function2.invoke(obj, obj2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        xg0 xg0 = new xg0(continuation);
        xg0.L$0 = obj;
        return xg0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            synchronized (yg0.b) {
                if (yg0.f12544a != null) {
                    return Unit.INSTANCE;
                }
                yg0.f12544a = new ArrayMap<>();
                Unit unit = Unit.INSTANCE;
                try {
                    Result.Companion companion = Result.Companion;
                    ebi.a aVar = new ebi.a();
                    aVar.f6623a = 0;
                    aVar.b = 49;
                    aVar.m = new e93();
                    Cursor cursor = (Cursor) new ebi(aVar).a();
                    Unit unit2 = null;
                    if (cursor != null) {
                        Intrinsics.checkNotNull(cursor);
                        Cursor cursor2 = cursor;
                        Cursor cursor3 = cursor2;
                        int columnIndex = cursor.getColumnIndex("album_id");
                        int columnIndex2 = cursor.getColumnIndex("relative_path");
                        while (cursor.moveToNext()) {
                            ArrayMap<Integer, String> arrayMap = yg0.f12544a;
                            if (arrayMap != null) {
                                arrayMap.merge(Boxing.boxInt(cursor.getInt(columnIndex)), cursor.getString(columnIndex2), new BiFunction(a.INSTANCE) { // from class: com.oplus.aiunit.vision.wg0

                                    /* renamed from: a  reason: collision with root package name */
                                    public final /* synthetic */ Function2 f11678a;

                                    {
                                        this.f11678a = r1;
                                    }

                                    @Override // java.util.function.BiFunction
                                    public final Object apply(Object obj3, Object obj4) {
                                        return xg0.invokeSuspend$lambda$3$lambda$2$lambda$1(this.f11678a, obj3, obj4);
                                    }
                                });
                            }
                        }
                        Unit unit3 = Unit.INSTANCE;
                        CloseableKt.closeFinally(cursor2, null);
                        unit2 = Unit.INSTANCE;
                    }
                    obj2 = Result.m99constructorimpl(unit2);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r8 = Result.m102exceptionOrNullimpl(obj2);
                if (r8 != null) {
                    kg8.m("AlbumHideOnTimeLinePageHelper", 3, r8, new b(r8));
                }
                kg8.c("AlbumHideOnTimeLinePageHelper", 3, c.INSTANCE);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xg0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
