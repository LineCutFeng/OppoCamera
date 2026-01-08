package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import com.oplus.aiunit.vision.r7h;
import com.oplus.aiunit.vision.t7h;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import com.oplus.gallery.framework.abilities.transform.TransformType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PickerSecurityShareHelper.kt */
@SourceDebugExtension({"SMAP\nPickerSecurityShareHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickerSecurityShareHelper.kt\ncom/oplus/gallery/openabilitypage/photopicker/securityshare/PickerSecurityShareHelper\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,350:1\n314#2,9:351\n323#2,2:361\n314#2,11:363\n1#3:360\n1#3:387\n1864#4,3:374\n1603#4,9:377\n1855#4:386\n1856#4:388\n1612#4:389\n*S KotlinDebug\n*F\n+ 1 PickerSecurityShareHelper.kt\ncom/oplus/gallery/openabilitypage/photopicker/securityshare/PickerSecurityShareHelper\n*L\n133#1:351,9\n133#1:361,2\n180#1:363,11\n253#1:387\n226#1:374,3\n253#1:377,9\n253#1:386\n253#1:388\n253#1:389\n*E\n"})
/* loaded from: classes9.dex */
public final class s7h {
    public static final a o = new a();
    public static volatile s7h p;

    /* renamed from: a  reason: collision with root package name */
    public iwh f9786a;
    public m6k b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public ArrayList j;
    public String m;
    public boolean n;
    public Bundle g = new Bundle();
    public final Lazy h = LazyKt.lazy(k.INSTANCE);
    public final Lazy i = LazyKt.lazy(j.INSTANCE);
    public final ArrayList k = new ArrayList();
    public final HashMap<String, Uri> l = new HashMap<>();

    /* compiled from: PickerSecurityShareHelper.kt */
    @SourceDebugExtension({"SMAP\nPickerSecurityShareHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickerSecurityShareHelper.kt\ncom/oplus/gallery/openabilitypage/photopicker/securityshare/PickerSecurityShareHelper$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,350:1\n1#2:351\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: PickerSecurityShareHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.openabilitypage.photopicker.securityshare.PickerSecurityShareHelper", f = "PickerSecurityShareHelper.kt", i = {0}, l = {351}, m = "executeConvertShare", n = {"this"}, s = {"L$0"})
    /* loaded from: classes9.dex */
    public static final class b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ s7h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(s7h s7h, Continuation<? super b> continuation) {
            super(continuation);
            this.this$0 = s7h;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.c(this);
        }
    }

    /* compiled from: PickerSecurityShareHelper.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ CancellableContinuation<Bundle> $continuation;
        final /* synthetic */ s7h this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super android.os.Bundle> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(s7h s7h, CancellableContinuation<? super Bundle> cancellableContinuation) {
            super(1);
            this.this$0 = s7h;
            this.$continuation = cancellableContinuation;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke(th);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th) {
            t7h t7h = (t7h) this.this$0.i.getValue();
            if (this.this$0.m == null) {
                Intrinsics.throwUninitializedPropertyAccessException("packageName");
            }
            t7h.a();
            this.this$0.g.putInt("security_share_status", -1);
            kg8.b("PickerSecurityShareHelper", 3, "Convert task cancelled ");
            CancellableContinuation<Bundle> cancellableContinuation = this.$continuation;
            Result.Companion companion = Result.Companion;
            cancellableContinuation.resumeWith(Result.m99constructorimpl(this.this$0.g));
        }
    }

    /* compiled from: PickerSecurityShareHelper.kt */
    /* loaded from: classes9.dex */
    public static final class d implements t7h.b {

        /* renamed from: a  reason: collision with root package name */
        public boolean f9787a;
        public final /* synthetic */ s7h b;
        public final /* synthetic */ CancellableContinuation<Bundle> c;

        public d(s7h s7h, CancellableContinuationImpl cancellableContinuationImpl) {
            this.b = s7h;
            this.c = cancellableContinuationImpl;
        }

        @Override // com.oplus.aiunit.vision.t7h.b
        public final void a(int i, Map<fue, Uri> map) {
            synchronized (this) {
                if (!this.f9787a) {
                    this.f9787a = true;
                    Unit unit = Unit.INSTANCE;
                    s7h.a(this.b, i, map);
                    try {
                        CancellableContinuation<Bundle> cancellableContinuation = this.c;
                        Result.Companion companion = Result.Companion;
                        cancellableContinuation.resumeWith(Result.m99constructorimpl(this.b.g));
                    } catch (IllegalStateException e) {
                        this.b.g.putInt("security_share_status", -1);
                        kg8.l("PickerSecurityShareHelper", 3, "Failed to resume continuation: " + e.getMessage(), null);
                    }
                }
            }
        }
    }

    /* compiled from: PickerSecurityShareHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.openabilitypage.photopicker.securityshare.PickerSecurityShareHelper", f = "PickerSecurityShareHelper.kt", i = {0}, l = {351}, m = "executeSecurityShare", n = {"this"}, s = {"L$0"})
    /* loaded from: classes9.dex */
    public static final class e extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ s7h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(s7h s7h, Continuation<? super e> continuation) {
            super(continuation);
            this.this$0 = s7h;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.d(this);
        }
    }

    /* compiled from: PickerSecurityShareHelper.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ CancellableContinuation<Bundle> $continuation;
        final /* synthetic */ s7h this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super android.os.Bundle> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(s7h s7h, CancellableContinuation<? super Bundle> cancellableContinuation) {
            super(1);
            this.this$0 = s7h;
            this.$continuation = cancellableContinuation;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke(th);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th) {
            this.this$0.f().d();
            this.this$0.g.putInt("security_share_status", -1);
            kg8.b("PickerSecurityShareHelper", 3, "Security share task cancelled due to timeout or interruption");
            CancellableContinuation<Bundle> cancellableContinuation = this.$continuation;
            Result.Companion companion = Result.Companion;
            cancellableContinuation.resumeWith(Result.m99constructorimpl(this.this$0.g));
        }
    }

    /* compiled from: PickerSecurityShareHelper.kt */
    /* loaded from: classes9.dex */
    public static final class g implements r7h.c {

        /* renamed from: a  reason: collision with root package name */
        public boolean f9788a;
        public final /* synthetic */ s7h b;
        public final /* synthetic */ CancellableContinuation<Bundle> c;

        public g(s7h s7h, CancellableContinuationImpl cancellableContinuationImpl) {
            this.b = s7h;
            this.c = cancellableContinuationImpl;
        }

        @Override // com.oplus.aiunit.vision.r7h.c
        public final void a(HashMap hashMap, int i) {
            synchronized (this) {
                if (!this.f9788a) {
                    this.f9788a = true;
                    Unit unit = Unit.INSTANCE;
                    s7h.a(this.b, i, hashMap);
                    try {
                        CancellableContinuation<Bundle> cancellableContinuation = this.c;
                        Result.Companion companion = Result.Companion;
                        cancellableContinuation.resumeWith(Result.m99constructorimpl(this.b.g));
                    } catch (IllegalStateException e) {
                        this.b.g.putInt("security_share_status", -1);
                        kg8.l("PickerSecurityShareHelper", 3, "Failed to resume continuation: " + e.getMessage(), null);
                    }
                }
            }
        }
    }

    /* compiled from: PickerSecurityShareHelper.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ String $mimeType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(0);
            this.$mimeType = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[fromMediaId] mimeType: " + this.$mimeType;
        }
    }

    /* compiled from: PickerSecurityShareHelper.kt */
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

    /* compiled from: PickerSecurityShareHelper.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<t7h> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final t7h invoke() {
            t7h.a aVar = t7h.i;
            t7h t7h = t7h.j;
            if (t7h == null) {
                synchronized (aVar) {
                    t7h = t7h.j;
                    if (t7h == null) {
                        t7h = new t7h();
                        t7h.j = t7h;
                    }
                }
            }
            return t7h;
        }
    }

    /* compiled from: PickerSecurityShareHelper.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<r7h> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final r7h invoke() {
            r7h.a aVar = r7h.n;
            r7h r7h = r7h.o;
            if (r7h == null) {
                synchronized (aVar) {
                    r7h = r7h.o;
                    if (r7h == null) {
                        r7h = new r7h();
                        r7h.o = r7h;
                    }
                }
            }
            return r7h;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: java.util.HashMap<java.lang.String, android.net.Uri> */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(s7h s7h, int i2, Map map) {
        if (!s7h.n) {
            kg8.b("PickerSecurityShareHelper", 3, "processResult: status:" + i2 + ", result: " + map);
            s7h.g.putInt("security_share_status", i2);
            if ((i2 == 1 || i2 == 9) && map != null) {
                ArrayList arrayList = s7h.j;
                HashMap<String, Uri> hashMap = s7h.l;
                if (arrayList != null) {
                    int i3 = 0;
                    for (Object obj : arrayList) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String str = (String) obj;
                        fue fue = (fue) CollectionsKt.getOrNull(s7h.k, i3);
                        if (fue != null) {
                            hashMap.put(str, map.get(fue));
                            kg8.b("PickerSecurityShareHelper", 3, "MediaID: " + str + ", Path: " + fue + ", Final URI: " + hashMap.get(str));
                        }
                        i3 = i4;
                    }
                }
                Bundle bundle = s7h.g;
                Intrinsics.checkNotNull(hashMap, "null cannot be cast to non-null type java.io.Serializable");
                bundle.putSerializable("security_share_results", hashMap);
            }
        }
    }

    public static Uri e(String str) {
        Object obj;
        String str2;
        ContentResolver contentResolver;
        Uri uri = null;
        try {
            Result.Companion companion = Result.Companion;
            long parseLong = Long.parseLong(str);
            Uri contentUri = MediaStore.Files.getContentUri("external", parseLong);
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            if (context == null || (contentResolver = context.getContentResolver()) == null) {
                str2 = null;
            } else {
                str2 = contentResolver.getType(contentUri);
            }
            kg8.s("PickerSecurityShareHelper", 3, null, new h(str2), 4);
            if (str2 != null && t0d.j(str2)) {
                contentUri = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong);
            } else if (str2 != null && t0d.n(str2)) {
                contentUri = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong);
            }
            obj = Result.m99constructorimpl(contentUri);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 == null) {
            uri = obj;
        } else {
            kg8.m("PickerSecurityShareHelper", 3, r4, new i(str));
        }
        return uri;
    }

    public final void b() {
        iwh iwh = this.f9786a;
        if (iwh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workerSession");
            iwh = null;
        }
        k8h k8h = new k8h(iwh, TransformMode.APP_CACHE);
        k8h.a(TransformType.HEIF);
        k8h.a(TransformType.HDR_VIDEO);
        k8h.a(TransformType.OLIVE);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new q7h(null), 2, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0040  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(kotlin.coroutines.Continuation<? super android.os.Bundle> r13) {
        /*
        // Method dump skipped, instructions count: 273
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.s7h.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(kotlin.coroutines.Continuation<? super android.os.Bundle> r12) {
        /*
        // Method dump skipped, instructions count: 243
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.s7h.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final r7h f() {
        return (r7h) this.h.getValue();
    }
}
