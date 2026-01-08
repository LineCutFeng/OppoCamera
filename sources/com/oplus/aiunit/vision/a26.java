package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditInfoObserver.kt */
@SourceDebugExtension({"SMAP\nEditInfoObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditInfoObserver.kt\ncom/oplus/gallery/photoeditor/dataprocess/EditInfoObserver\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,192:1\n29#2:193\n81#3:194\n1603#4,9:195\n1855#4:204\n1856#4:206\n1612#4:207\n1855#4,2:208\n1#5:205\n*S KotlinDebug\n*F\n+ 1 EditInfoObserver.kt\ncom/oplus/gallery/photoeditor/dataprocess/EditInfoObserver\n*L\n97#1:193\n97#1:194\n106#1:195,9\n106#1:204\n106#1:206\n106#1:207\n177#1:208,2\n106#1:205\n*E\n"})
/* loaded from: classes10.dex */
public final class a26 implements c8a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1759a;

    /* compiled from: EditInfoObserver.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.dataprocess.EditInfoObserver$onChanged$1", f = "EditInfoObserver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nEditInfoObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditInfoObserver.kt\ncom/oplus/gallery/photoeditor/dataprocess/EditInfoObserver$onChanged$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,192:1\n215#2,2:193\n*S KotlinDebug\n*F\n+ 1 EditInfoObserver.kt\ncom/oplus/gallery/photoeditor/dataprocess/EditInfoObserver$onChanged$1\n*L\n53#1:193,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<OperationType, List<Pair<ContentValues, ContentValues>>> $diffDataMap;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ a26 this$0;

        /* compiled from: EditInfoObserver.kt */
        /* renamed from: com.oplus.aiunit.vision.a26$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0079a extends Lambda implements Function0<String> {
            final /* synthetic */ List<Pair<ContentValues, ContentValues>> $contentValuePairList;
            final /* synthetic */ OperationType $operationType;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0079a(OperationType operationType, List<Pair<ContentValues, ContentValues>> list) {
                super(0);
                this.$operationType = operationType;
                this.$contentValuePairList = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("process, operationType=");
                sb.append(this.$operationType);
                sb.append(", size=");
                return dic.a(this.$contentValuePairList, sb);
            }
        }

        /* compiled from: EditInfoObserver.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class b {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f1760a;

            static {
                int[] iArr = new int[OperationType.values().length];
                try {
                    iArr[OperationType.UPDATE_LOCAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f1760a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Map<OperationType, List<Pair<ContentValues, ContentValues>>> map, a26 a26, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$diffDataMap = map;
            this.this$0 = a26;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$diffDataMap, this.this$0, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Map<OperationType, List<Pair<ContentValues, ContentValues>>> map = this.$diffDataMap;
                a26 a26 = this.this$0;
                try {
                    Result.Companion companion = Result.Companion;
                    for (Map.Entry<OperationType, List<Pair<ContentValues, ContentValues>>> entry : map.entrySet()) {
                        OperationType key = entry.getKey();
                        List<Pair<ContentValues, ContentValues>> value = entry.getValue();
                        kg8.i("EditInfoObserver", new C0079a(key, value), 2);
                        if (b.f1760a[key.ordinal()] == 1) {
                            a26.b(a26, value);
                        }
                    }
                    obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r5 = Result.m102exceptionOrNullimpl(obj2);
                if (r5 != null) {
                    kg8.o("EditInfoObserver", "onChanged, failed! error=", r5);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a26(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        this.f1759a = application;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r11v2. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.oplus.aiunit.vision.oz1[]] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x012a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0019 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void b(com.oplus.aiunit.vision.a26 r18, java.util.List r19) {
        /*
        // Method dump skipped, instructions count: 536
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a26.b(com.oplus.aiunit.vision.a26, java.util.List):void");
    }

    @Override // com.oplus.aiunit.vision.c8a
    public final void a(w35 w35) {
        Intrinsics.checkNotNullParameter(w35, "diffValuesSnapshot");
    }

    @Override // com.oplus.aiunit.vision.c8a
    public final void e(Map<OperationType, List<Pair<ContentValues, ContentValues>>> map, boolean z) {
        Intrinsics.checkNotNullParameter(map, "diffDataMap");
        if (bq4.e("feature_is_support_project_save", false, 4)) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new a(map, this, null), 2, null);
        }
    }
}
