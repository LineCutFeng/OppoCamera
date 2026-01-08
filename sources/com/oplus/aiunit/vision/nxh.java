package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.x2b;
import com.oplus.gallery.foundation.database.helper.InsertFileNameContentType;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.codec.language.Soundex;

/* compiled from: PrivacyPersonalInfoTableHelper.kt */
@SourceDebugExtension({"SMAP\nPrivacyPersonalInfoTableHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyPersonalInfoTableHelper.kt\ncom/oplus/gallery/foundation/database/helper/PrivacyPersonalInfoTableHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,699:1\n1#2:700\n*E\n"})
/* loaded from: classes9.dex */
public final class nxh {
    public static String b;

    /* renamed from: a  reason: collision with root package name */
    public static final nxh f7828a = new nxh();
    public static final utl c = new utl();
    public static final ConcurrentHashMap<String, Integer> d = new ConcurrentHashMap<>();
    public static final ConcurrentLinkedQueue<String> e = new ConcurrentLinkedQueue<>();
    public static final Lazy f = LazyKt.lazy(b.INSTANCE);
    public static final Lazy g = LazyKt.lazy(f.INSTANCE);
    public static final Map<InsertFileNameContentType, String> h = MapsKt.mapOf(TuplesKt.to(InsertFileNameContentType.REMOTE_MODEL, "rom_version, os_version, app_version, language_and_regional_settings, duid, operator_information"), TuplesKt.to(InsertFileNameContentType.SONG_RESOURCE, "rom_version, os_version, app_version, language_and_regional_settings, duid, operator_information"), TuplesKt.to(InsertFileNameContentType.TEMPLATE_RESOURCE, "rom_version, os_version, app_version, language_and_regional_settings, duid, operator_information"), TuplesKt.to(InsertFileNameContentType.MUSIC_SOURCE, "rom_version, os_version, app_version, language_and_regional_settings, duid, operator_information"), TuplesKt.to(InsertFileNameContentType.THEME_SOURCE, "rom_version, os_version, app_version, language_and_regional_settings, duid, operator_information"));

    /* compiled from: PrivacyPersonalInfoTableHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[deleteLessThanOneYearData] date invalid, return";
        }
    }

    /* compiled from: PrivacyPersonalInfoTableHelper.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<HandlerThread> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerThread invoke() {
            return de3.a("PrivacyPersonalInfoTableHelperThread");
        }
    }

    /* compiled from: PrivacyPersonalInfoTableHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.database.helper.PrivacyPersonalInfoTableHelper$insertEncryptValueInIO$1", f = "PrivacyPersonalInfoTableHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $filedName;
        final /* synthetic */ String $value;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$filedName = str;
            this.$value = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$filedName, this.$value, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                nxh nxh = nxh.f7828a;
                String str = this.$filedName;
                String g = f87.g(this.$value);
                nxh.getClass();
                nxh.g(str, g, null, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PrivacyPersonalInfoTableHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.database.helper.PrivacyPersonalInfoTableHelper$insertPersonalInfoCollectionFileNameContentInIO$1", f = "PrivacyPersonalInfoTableHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $fileNameCn;
        final /* synthetic */ String $fileNameEn;
        final /* synthetic */ InsertFileNameContentType $insertFileNameContentType;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2, InsertFileNameContentType insertFileNameContentType, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$fileNameCn = str;
            this.$fileNameEn = str2;
            this.$insertFileNameContentType = insertFileNameContentType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.$fileNameCn, this.$fileNameEn, this.$insertFileNameContentType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                nxh.f7828a.getClass();
                nxh.g("information_share_with_function", this.$fileNameCn, this.$fileNameEn, nxh.h.get(this.$insertFileNameContentType));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PrivacyPersonalInfoTableHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.database.helper.PrivacyPersonalInfoTableHelper$insertValueInIO$1", f = "PrivacyPersonalInfoTableHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $filedName;
        final /* synthetic */ Function1<String, String> $mark;
        final /* synthetic */ String $value;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.String> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function1<? super String, String> function1, String str, String str2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$mark = function1;
            this.$value = str;
            this.$filedName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$mark, this.$value, this.$filedName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                nxh nxh = nxh.f7828a;
                String str = this.$filedName;
                nxh.getClass();
                nxh.g(str, this.$mark.invoke(this.$value), null, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PrivacyPersonalInfoTableHelper.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<a> {
        public static final f INSTANCE = new f();

        /* compiled from: PrivacyPersonalInfoTableHelper.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Handler {
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                if (message.what == 100) {
                    nxh.f7828a.getClass();
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    while (true) {
                        ConcurrentLinkedQueue<String> concurrentLinkedQueue = nxh.e;
                        if (!concurrentLinkedQueue.isEmpty()) {
                            String poll = concurrentLinkedQueue.poll();
                            if (poll != null) {
                                concurrentHashMap.put(poll, Integer.valueOf(((Number) concurrentHashMap.getOrDefault(poll, 0)).intValue() + 1));
                            }
                        } else {
                            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new pxh(concurrentHashMap, null), 2, null);
                            return;
                        }
                    }
                } else {
                    kg8.l("PrivacyPersonalInfoTableHelper", 3, "invalid msg", null);
                }
            }
        }

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            nxh.f7828a.getClass();
            return new a(((HandlerThread) nxh.f.getValue()).getLooper());
        }
    }

    public static void a(String str, boolean z) {
        if (!TextUtils.equals(str, b)) {
            String r = uam.r();
            if (!TextUtils.isEmpty(r)) {
                Pair pair = new Pair("date_ymd", r);
                b = str;
                ld5.a aVar = new ld5.a();
                aVar.f6623a = 2;
                aVar.b = 9;
                aVar.f = ((String) pair.getFirst()) + " < " + ((String) pair.getSecond());
                aVar.e.put("no-notify", "1");
                new ld5(aVar).a();
                if (z) {
                    u7n.b(null, 9, 2);
                    return;
                }
                return;
            }
            kg8.H("PrivacyPersonalInfoTableHelper", 3, a.INSTANCE);
        }
    }

    @JvmStatic
    public static final void b(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str2, "udid");
        Intrinsics.checkNotNullParameter(str3, "oaid");
        d("language_and_regional_settings");
        d("app_version");
        d(RequestData.TYPE_MODEL);
        d("os_version");
        d("duid");
        if (str != null) {
            c("token", str);
        }
        c("udid", str2);
        c("oaid", str3);
    }

    @JvmStatic
    public static final void c(String str, String str2) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "filedName");
        Intrinsics.checkNotNullParameter(str2, "value");
        if (str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new c(str, str2, null), 2, null);
        }
    }

    @JvmStatic
    public static final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "fieldName");
        e.add(mu4.b(new SimpleDateFormat("yyyyMMdd").format(new Date()), Soundex.SILENT_MARKER, str));
        f7828a.getClass();
        Lazy lazy = g;
        ((Handler) lazy.getValue()).removeMessages(100);
        Message obtainMessage = ((Handler) lazy.getValue()).obtainMessage(100);
        Intrinsics.checkNotNullExpressionValue(obtainMessage, "obtainMessage(...)");
        ((Handler) lazy.getValue()).sendMessageDelayed(obtainMessage, 500);
    }

    @JvmStatic
    public static final void e(String str, String str2, InsertFileNameContentType insertFileNameContentType) {
        Intrinsics.checkNotNullParameter(insertFileNameContentType, "insertFileNameContentType");
        if (str != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new d(str, str2, insertFileNameContentType, null), 2, null);
        }
    }

    @JvmStatic
    public static final void f(String str, String str2, Function1<? super String, String> function1) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "filedName");
        Intrinsics.checkNotNullParameter(str2, "value");
        Intrinsics.checkNotNullParameter(function1, "mark");
        if (str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new e(function1, str2, str, null), 2, null);
        }
    }

    public static void g(String str, String str2, String str3, String str4) {
        String format = new SimpleDateFormat("yyyyMMdd").format(new Date());
        x2b.a aVar = new x2b.a();
        aVar.f6623a = 2;
        aVar.b = 9;
        aVar.f = new s7a(str, format, str2, str3, str4) { // from class: com.oplus.aiunit.vision.mxh

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f7370a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ String e;

            {
                this.f7370a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // com.oplus.aiunit.vision.s7a
            public final Object convert(Object obj) {
                Void r3 = (Void) obj;
                String str5 = this.f7370a;
                Intrinsics.checkNotNullParameter(str5, "$fieldName");
                ContentValues contentValues = new ContentValues();
                contentValues.put("field_name", str5);
                String str6 = this.b;
                Intrinsics.checkNotNull(str6);
                contentValues.put("date_ymd", Integer.valueOf(Integer.parseInt(str6)));
                contentValues.put("date_millis", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("request_count", (Integer) 1);
                String str7 = this.c;
                if (str7 != null) {
                    contentValues.put("file_name_cn", str7);
                }
                String str8 = this.d;
                if (str8 != null) {
                    contentValues.put("file_name_en", str8);
                }
                String str9 = this.e;
                if (str9 != null) {
                    contentValues.put("field_name_list", str9);
                }
                return contentValues;
            }
        };
        new x2b(aVar).a();
        Intrinsics.checkNotNull(format);
        a(format, true);
    }

    public static List h(String str, Integer num, String str2) {
        Object obj;
        String str3;
        ArrayList arrayList;
        String b2 = k73.b("date_ymd >= ", str, " AND date_ymd <= ", uam.p(1), " AND field_name = ? ");
        String[] strArr = {str2};
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 2;
            aVar.b = 9;
            aVar.g = b2 + " AND (file_name_cn IS NOT NULL OR file_name_en IS NOT NULL)";
            aVar.h = strArr;
            aVar.m = new e93();
            if (num != null) {
                str3 = num.toString();
            } else {
                str3 = null;
            }
            aVar.l = str3;
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                ArrayList arrayList2 = new ArrayList();
                int columnIndex = cursor3.getColumnIndex("date_ymd");
                int columnIndex2 = cursor3.getColumnIndex("date_millis");
                int columnIndex3 = cursor3.getColumnIndex("request_count");
                int columnIndex4 = cursor3.getColumnIndex("field_name");
                int columnIndex5 = cursor3.getColumnIndex("file_name_cn");
                int columnIndex6 = cursor3.getColumnIndex("file_name_en");
                int columnIndex7 = cursor3.getColumnIndex("field_name_list");
                while (cursor3.moveToNext()) {
                    int i = cursor3.getInt(columnIndex);
                    int i2 = cursor3.getInt(columnIndex3);
                    String string = cursor3.getString(columnIndex4);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    arrayList2.add(new h3f(i, i2, string, cursor3.getString(columnIndex5), cursor3.getString(columnIndex6), cursor3.getLong(columnIndex2), cursor3.getString(columnIndex7)));
                }
                CloseableKt.closeFinally(cursor2, null);
                arrayList = arrayList2;
            } else {
                arrayList = CollectionsKt.emptyList();
            }
            obj = Result.m99constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.s("PrivacyPersonalInfoTableHelper", 3, null, new qxh(r1), 4);
        }
        List emptyList = CollectionsKt.emptyList();
        boolean r2 = Result.m105isFailureimpl(obj);
        List list = obj;
        if (r2) {
            list = emptyList;
        }
        List list2 = (List) list;
        String format = new SimpleDateFormat("yyyyMMdd").format(new Date());
        Intrinsics.checkNotNull(format);
        a(format, true);
        return list2;
    }
}
